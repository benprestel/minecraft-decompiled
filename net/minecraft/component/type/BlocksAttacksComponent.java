/*     */ package net.minecraft.component.type;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public final class BlocksAttacksComponent extends Record {
/*     */   private final float blockDelaySeconds;
/*     */   private final float disableCooldownScale;
/*     */   private final List<DamageReduction> damageReductions;
/*     */   private final ItemDamage itemDamage;
/*     */   private final Optional<TagKey<DamageType>> bypassedBy;
/*     */   private final Optional<RegistryEntry<SoundEvent>> blockSound;
/*     */   private final Optional<RegistryEntry<SoundEvent>> disableSound;
/*     */   public static final Codec<BlocksAttacksComponent> CODEC;
/*  39 */   public static final PacketCodec<RegistryByteBuf, BlocksAttacksComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, BlocksAttacksComponent::blockDelaySeconds, PacketCodecs.FLOAT, BlocksAttacksComponent::disableCooldownScale, DamageReduction.PACKET_CODEC.collect(PacketCodecs.toList()), BlocksAttacksComponent::damageReductions, ItemDamage.PACKET_CODEC, BlocksAttacksComponent::itemDamage, TagKey.packetCodec(RegistryKeys.DAMAGE_TYPE).collect(PacketCodecs::optional), BlocksAttacksComponent::bypassedBy, SoundEvent.ENTRY_PACKET_CODEC.collect(PacketCodecs::optional), BlocksAttacksComponent::blockSound, SoundEvent.ENTRY_PACKET_CODEC.collect(PacketCodecs::optional), BlocksAttacksComponent::disableSound, BlocksAttacksComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_FLOAT.optionalFieldOf("block_delay_seconds", Float.valueOf(0.0F)).forGetter(BlocksAttacksComponent::blockDelaySeconds), (App)Codecs.NON_NEGATIVE_FLOAT.optionalFieldOf("disable_cooldown_scale", Float.valueOf(1.0F)).forGetter(BlocksAttacksComponent::disableCooldownScale), (App)DamageReduction.CODEC.listOf().optionalFieldOf("damage_reductions", List.of(new DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F))).forGetter(BlocksAttacksComponent::damageReductions), (App)ItemDamage.CODEC.optionalFieldOf("item_damage", ItemDamage.DEFAULT).forGetter(BlocksAttacksComponent::itemDamage), (App)TagKey.codec(RegistryKeys.DAMAGE_TYPE).optionalFieldOf("bypassed_by").forGetter(BlocksAttacksComponent::bypassedBy), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("block_sound").forGetter(BlocksAttacksComponent::blockSound), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("disabled_sound").forGetter(BlocksAttacksComponent::disableSound)).apply((Applicative)instance, BlocksAttacksComponent::new)); }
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
/*     */   public void playBlockSound(ServerWorld world, LivingEntity from) {
/*  74 */     this.blockSound.ifPresent(sound -> serverWorld.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), sound, livingEntity.getSoundCategory(), 1.0F, 0.8F + serverWorld.random.nextFloat() * 0.4F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyShieldCooldown(ServerWorld world, LivingEntity affectedEntity, float cooldownSeconds, ItemStack stack) {
/*  81 */     int i = convertCooldownToTicks(cooldownSeconds);
/*  82 */     if (i > 0) {
/*  83 */       if (affectedEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)affectedEntity;
/*  84 */         playerEntity.getItemCooldownManager().set(stack, i); }
/*     */ 
/*     */       
/*  87 */       affectedEntity.clearActiveItem();
/*  88 */       this.disableSound.ifPresent(sound -> serverWorld.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), sound, livingEntity.getSoundCategory(), 0.8F, 0.8F + serverWorld.random.nextFloat() * 0.4F));
/*     */     } 
/*     */   }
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
/*     */   public void onShieldHit(World world, ItemStack stack, LivingEntity entity, Hand hand, float itemDamage) {
/*     */     PlayerEntity playerEntity;
/* 105 */     if (entity instanceof PlayerEntity) { playerEntity = (PlayerEntity)entity; } else { return; }
/* 106 */      if (!world.isClient) {
/* 107 */       playerEntity.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/*     */     }
/*     */     
/* 110 */     int i = this.itemDamage.calculate(itemDamage);
/* 111 */     if (i > 0) {
/* 112 */       stack.damage(i, entity, LivingEntity.getSlotForHand(hand));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private int convertCooldownToTicks(float cooldownSeconds) {
/* 118 */     float f = cooldownSeconds * this.disableCooldownScale;
/* 119 */     return (f > 0.0F) ? Math.round(f * 20.0F) : 0;
/*     */   }
/*     */   
/*     */   public int getBlockDelayTicks() {
/* 123 */     return Math.round(this.blockDelaySeconds * 20.0F);
/*     */   }
/*     */   public BlocksAttacksComponent(float f, float g, List<DamageReduction> list, ItemDamage itemDamage, Optional<TagKey<DamageType>> optional, Optional<RegistryEntry<SoundEvent>> optional2, Optional<RegistryEntry<SoundEvent>> optional3) { this.blockDelaySeconds = f; this.disableCooldownScale = g; this.damageReductions = list; this.itemDamage = itemDamage; this.bypassedBy = optional; this.blockSound = optional2; this.disableSound = optional3; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BlocksAttacksComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BlocksAttacksComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent; } public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BlocksAttacksComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent;
/* 127 */     //   0	8	1	object	Ljava/lang/Object; } public float blockDelaySeconds() { return this.blockDelaySeconds; } public float disableCooldownScale() { return this.disableCooldownScale; } public float getDamageReductionAmount(DamageSource source, float damage, double angle) { float f = 0.0F;
/*     */     
/* 129 */     for (DamageReduction damageReduction : this.damageReductions) {
/* 130 */       f += damageReduction.getReductionAmount(source, damage, angle);
/*     */     }
/*     */     
/* 133 */     return MathHelper.clamp(f, 0.0F, damage); }
/*     */   public List<DamageReduction> damageReductions() { return this.damageReductions; }
/*     */   public ItemDamage itemDamage() { return this.itemDamage; }
/*     */   public Optional<TagKey<DamageType>> bypassedBy() { return this.bypassedBy; } public Optional<RegistryEntry<SoundEvent>> blockSound() { return this.blockSound; } public Optional<RegistryEntry<SoundEvent>> disableSound() { return this.disableSound; } public static final class DamageReduction extends Record
/*     */   {
/* 138 */     private final float horizontalBlockingAngle; private final Optional<RegistryEntryList<DamageType>> type; private final float base; private final float factor; public static final Codec<DamageReduction> CODEC; public static final PacketCodec<RegistryByteBuf, DamageReduction> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, DamageReduction::horizontalBlockingAngle, PacketCodecs.registryEntryList(RegistryKeys.DAMAGE_TYPE).collect(PacketCodecs::optional), DamageReduction::type, PacketCodecs.FLOAT, DamageReduction::base, PacketCodecs.FLOAT, DamageReduction::factor, DamageReduction::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_FLOAT.optionalFieldOf("horizontal_blocking_angle", Float.valueOf(90.0F)).forGetter(DamageReduction::horizontalBlockingAngle), (App)RegistryCodecs.entryList(RegistryKeys.DAMAGE_TYPE).optionalFieldOf("type").forGetter(DamageReduction::type), (App)Codec.FLOAT.fieldOf("base").forGetter(DamageReduction::base), (App)Codec.FLOAT.fieldOf("factor").forGetter(DamageReduction::factor)).apply((Applicative)instance, DamageReduction::new)); }
/*     */      public float factor() {
/*     */       return this.factor;
/*     */     } public float base() {
/*     */       return this.base;
/*     */     } public Optional<RegistryEntryList<DamageType>> type() {
/*     */       return this.type;
/*     */     }
/*     */     public float horizontalBlockingAngle() {
/*     */       return this.horizontalBlockingAngle;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$DamageReduction;
/*     */     }
/*     */     public float getReductionAmount(DamageSource source, float damage, double angle) {
/* 159 */       if (angle > (0.017453292F * this.horizontalBlockingAngle)) {
/* 160 */         return 0.0F;
/*     */       }
/* 162 */       if (this.type.isPresent() && !((RegistryEntryList)this.type.get()).contains(source.getTypeRegistryEntry()))
/* 163 */         return 0.0F; 
/* 164 */       return MathHelper.clamp(this.base + this.factor * damage, 0.0F, damage);
/*     */     } public DamageReduction(float f, Optional<RegistryEntryList<DamageType>> optional, float g, float h) {
/*     */       this.horizontalBlockingAngle = f;
/*     */       this.type = optional;
/*     */       this.base = g;
/*     */       this.factor = h;
/*     */     } }
/* 171 */   public static final class ItemDamage extends Record { private final float threshold; private final float base; private final float factor; public static final Codec<ItemDamage> CODEC; public static final PacketCodec<ByteBuf, ItemDamage> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, ItemDamage::threshold, PacketCodecs.FLOAT, ItemDamage::base, PacketCodecs.FLOAT, ItemDamage::factor, ItemDamage::new); public static final ItemDamage DEFAULT = new ItemDamage(1.0F, 0.0F, 1.0F); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_FLOAT.fieldOf("threshold").forGetter(ItemDamage::threshold), (App)Codec.FLOAT.fieldOf("base").forGetter(ItemDamage::base), (App)Codec.FLOAT.fieldOf("factor").forGetter(ItemDamage::factor)).apply((Applicative)instance, ItemDamage::new)); }
/*     */      public float factor() {
/*     */       return this.factor;
/*     */     } public float base() {
/*     */       return this.base;
/*     */     }
/*     */     public float threshold() {
/*     */       return this.threshold;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/BlocksAttacksComponent$ItemDamage;
/*     */     }
/*     */     public int calculate(float itemDamage) {
/* 190 */       return (itemDamage < this.threshold) ? 0 : MathHelper.floor(this.base + this.factor * itemDamage);
/*     */     }
/*     */     
/*     */     public ItemDamage(float f, float g, float h) {
/*     */       this.threshold = f;
/*     */       this.base = g;
/*     */       this.factor = h;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BlocksAttacksComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */