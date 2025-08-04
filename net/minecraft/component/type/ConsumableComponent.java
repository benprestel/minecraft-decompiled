/*     */ package net.minecraft.component.type;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.consume.ConsumeEffect;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public final class ConsumableComponent extends Record {
/*     */   private final float consumeSeconds;
/*     */   private final UseAction useAction;
/*     */   private final RegistryEntry<SoundEvent> sound;
/*     */   private final boolean hasConsumeParticles;
/*     */   private final List<ConsumeEffect> onConsumeEffects;
/*     */   public static final float DEFAULT_CONSUME_SECONDS = 1.6F;
/*     */   private static final int PARTICLES_AND_SOUND_TICK_INTERVAL = 4;
/*     */   private static final float PARTICLES_AND_SOUND_TICK_THRESHOLD = 0.21875F;
/*     */   public static final Codec<ConsumableComponent> CODEC;
/*  38 */   public static final PacketCodec<RegistryByteBuf, ConsumableComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, ConsumableComponent::consumeSeconds, UseAction.PACKET_CODEC, ConsumableComponent::useAction, SoundEvent.ENTRY_PACKET_CODEC, ConsumableComponent::sound, PacketCodecs.BOOLEAN, ConsumableComponent::hasConsumeParticles, ConsumeEffect.PACKET_CODEC.collect(PacketCodecs.toList()), ConsumableComponent::onConsumeEffects, ConsumableComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_FLOAT.optionalFieldOf("consume_seconds", Float.valueOf(1.6F)).forGetter(ConsumableComponent::consumeSeconds), (App)UseAction.CODEC.optionalFieldOf("animation", UseAction.EAT).forGetter(ConsumableComponent::useAction), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("sound", SoundEvents.ENTITY_GENERIC_EAT).forGetter(ConsumableComponent::sound), (App)Codec.BOOL.optionalFieldOf("has_consume_particles", Boolean.valueOf(true)).forGetter(ConsumableComponent::hasConsumeParticles), (App)ConsumeEffect.CODEC.listOf().optionalFieldOf("on_consume_effects", List.of()).forGetter(ConsumableComponent::onConsumeEffects)).apply((Applicative)instance, ConsumableComponent::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult consume(LivingEntity user, ItemStack stack, Hand hand) {
/*  62 */     if (!canConsume(user, stack)) {
/*  63 */       return (ActionResult)ActionResult.FAIL;
/*     */     }
/*  65 */     boolean bl = (getConsumeTicks() > 0);
/*  66 */     if (bl) {
/*  67 */       user.setCurrentHand(hand);
/*  68 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*  70 */     ItemStack itemStack = finishConsumption(user.getWorld(), user, stack);
/*  71 */     return (ActionResult)ActionResult.CONSUME.withNewHandStack(itemStack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack finishConsumption(World world, LivingEntity user, ItemStack stack) {
/*  77 */     Random random = user.getRandom();
/*  78 */     spawnParticlesAndPlaySound(random, user, stack, 16);
/*  79 */     if (user instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)user;
/*  80 */       serverPlayerEntity.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/*  81 */       Criteria.CONSUME_ITEM.trigger(serverPlayerEntity, stack); }
/*     */ 
/*     */     
/*  84 */     stack.streamAll(Consumable.class).forEach(consumable -> consumable.onConsume(world, livingEntity, itemStack, this));
/*  85 */     if (!world.isClient) {
/*  86 */       this.onConsumeEffects.forEach(effect -> effect.onConsume(world, itemStack, livingEntity));
/*     */     }
/*     */     
/*  89 */     user.emitGameEvent((this.useAction == UseAction.DRINK) ? (RegistryEntry)GameEvent.DRINK : (RegistryEntry)GameEvent.EAT);
/*  90 */     stack.decrementUnlessCreative(1, user);
/*  91 */     return stack;
/*     */   }
/*     */   
/*     */   public boolean canConsume(LivingEntity user, ItemStack stack) {
/*  95 */     FoodComponent foodComponent = (FoodComponent)stack.get(DataComponentTypes.FOOD);
/*  96 */     if (foodComponent != null && user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user; return playerEntity.canConsume(foodComponent.canAlwaysEat()); }  return true;
/*     */   }
/*     */   
/*     */   public int getConsumeTicks() {
/* 100 */     return (int)(this.consumeSeconds * 20.0F);
/*     */   }
/*     */   
/*     */   public void spawnParticlesAndPlaySound(Random random, LivingEntity user, ItemStack stack, int particleCount) {
/* 104 */     float f = random.nextBoolean() ? 0.5F : 1.0F;
/* 105 */     float g = random.nextTriangular(1.0F, 0.2F);
/* 106 */     float h = 0.5F;
/* 107 */     float i = MathHelper.nextBetween(random, 0.9F, 1.0F);
/* 108 */     float j = (this.useAction == UseAction.DRINK) ? 0.5F : f;
/* 109 */     float k = (this.useAction == UseAction.DRINK) ? i : g;
/* 110 */     if (this.hasConsumeParticles) {
/* 111 */       user.spawnItemParticles(stack, particleCount);
/*     */     }
/*     */     
/* 114 */     ConsumableSoundProvider consumableSoundProvider = (ConsumableSoundProvider)user; SoundEvent soundEvent = (user instanceof ConsumableSoundProvider) ? consumableSoundProvider.getConsumeSound(stack) : (SoundEvent)this.sound.value();
/*     */ 
/*     */     
/* 117 */     user.playSound(soundEvent, j, k);
/*     */   }
/*     */   public ConsumableComponent(float f, UseAction useAction, RegistryEntry<SoundEvent> registryEntry, boolean bl, List<ConsumeEffect> list) { this.consumeSeconds = f; this.useAction = useAction; this.sound = registryEntry; this.hasConsumeParticles = bl;
/*     */     this.onConsumeEffects = list; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ConsumableComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/ConsumableComponent; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ConsumableComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/* 121 */     //   0	7	0	this	Lnet/minecraft/component/type/ConsumableComponent; } public boolean shouldSpawnParticlesAndPlaySounds(int remainingUseTicks) { int i = getConsumeTicks() - remainingUseTicks;
/* 122 */     int j = (int)(getConsumeTicks() * 0.21875F);
/* 123 */     boolean bl = (i > j);
/* 124 */     return (bl && remainingUseTicks % 4 == 0); }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ConsumableComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/ConsumableComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object; } public float consumeSeconds() {
/*     */     return this.consumeSeconds;
/*     */   } public static Builder builder() {
/* 128 */     return new Builder();
/*     */   } public UseAction useAction() {
/*     */     return this.useAction;
/*     */   } public RegistryEntry<SoundEvent> sound() {
/*     */     return this.sound;
/*     */   } public boolean hasConsumeParticles() {
/*     */     return this.hasConsumeParticles;
/*     */   } public List<ConsumeEffect> onConsumeEffects() {
/*     */     return this.onConsumeEffects;
/*     */   } public static interface ConsumableSoundProvider {
/*     */     SoundEvent getConsumeSound(ItemStack param1ItemStack); }
/* 139 */   public static class Builder { private float consumeSeconds = 1.6F; private UseAction useAction = UseAction.EAT; private RegistryEntry<SoundEvent> sound = (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EAT; private boolean consumeParticles = true; private final List<ConsumeEffect> consumeEffects = new ArrayList<>();
/*     */     
/*     */     public Builder consumeSeconds(float consumeSeconds) {
/* 142 */       this.consumeSeconds = consumeSeconds;
/* 143 */       return this;
/*     */     }
/*     */     
/*     */     public Builder useAction(UseAction useAction) {
/* 147 */       this.useAction = useAction;
/* 148 */       return this;
/*     */     }
/*     */     
/*     */     public Builder sound(RegistryEntry<SoundEvent> sound) {
/* 152 */       this.sound = sound;
/* 153 */       return this;
/*     */     }
/*     */     
/*     */     public Builder finishSound(RegistryEntry<SoundEvent> finishSound) {
/* 157 */       return consumeEffect((ConsumeEffect)new PlaySoundConsumeEffect(finishSound));
/*     */     }
/*     */     
/*     */     public Builder consumeParticles(boolean consumeParticles) {
/* 161 */       this.consumeParticles = consumeParticles;
/* 162 */       return this;
/*     */     }
/*     */     
/*     */     public Builder consumeEffect(ConsumeEffect consumeEffect) {
/* 166 */       this.consumeEffects.add(consumeEffect);
/* 167 */       return this;
/*     */     }
/*     */     
/*     */     public ConsumableComponent build() {
/* 171 */       return new ConsumableComponent(this.consumeSeconds, this.useAction, this.sound, this.consumeParticles, this.consumeEffects);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ConsumableComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */