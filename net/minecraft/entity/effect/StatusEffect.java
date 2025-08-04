/*     */ package net.minecraft.entity.effect;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.attribute.AttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StatusEffect
/*     */   implements ToggleableFeature {
/*     */   public static final Codec<RegistryEntry<StatusEffect>> ENTRY_CODEC = Registries.STATUS_EFFECT.getEntryCodec();
/*     */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<StatusEffect>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.STATUS_EFFECT);
/*     */   private static final int AMBIENT_PARTICLE_ALPHA = MathHelper.floor(38.25F);
/*     */   private final Map<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator> attributeModifiers;
/*     */   private final StatusEffectCategory category;
/*     */   private final int color;
/*     */   private final Function<StatusEffectInstance, ParticleEffect> particleFactory;
/*     */   @Nullable
/*     */   private String translationKey;
/*     */   private int fadeInTicks;
/*     */   private int fadeOutTicks;
/*     */   private int fadeOutThresholdTicks;
/*     */   private Optional<SoundEvent> applySound;
/*     */   private FeatureSet requiredFeatures;
/*     */   
/*     */   protected StatusEffect(StatusEffectCategory category, int color) {
/*  56 */     this.attributeModifiers = (Map<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator>)new Object2ObjectOpenHashMap(); this.applySound = Optional.empty(); this.requiredFeatures = FeatureFlags.VANILLA_FEATURES; this.category = category;
/*  57 */     this.color = color;
/*  58 */     this.particleFactory = (effect -> {
/*     */         int j = effect.isAmbient() ? AMBIENT_PARTICLE_ALPHA : 255;
/*     */         return (ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, ColorHelper.withAlpha(j, i));
/*     */       });
/*     */   }
/*     */   
/*     */   protected StatusEffect(StatusEffectCategory category, int color, ParticleEffect particleEffect) {
/*  65 */     this.attributeModifiers = (Map<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator>)new Object2ObjectOpenHashMap(); this.applySound = Optional.empty(); this.requiredFeatures = FeatureFlags.VANILLA_FEATURES; this.category = category;
/*  66 */     this.color = color;
/*  67 */     this.particleFactory = (effect -> particleEffect);
/*     */   }
/*     */   
/*     */   public int getFadeInTicks() {
/*  71 */     return this.fadeInTicks;
/*     */   }
/*     */   
/*     */   public int getFadeOutTicks() {
/*  75 */     return this.fadeOutTicks;
/*     */   }
/*     */   
/*     */   public int getFadeOutThresholdTicks() {
/*  79 */     return this.fadeOutThresholdTicks;
/*     */   }
/*     */   
/*     */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/*  83 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void applyInstantEffect(ServerWorld world, @Nullable Entity effectEntity, @Nullable Entity attacker, LivingEntity target, int amplifier, double proximity) {
/*  89 */     applyUpdateEffect(world, target, amplifier);
/*     */   }
/*     */   
/*     */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/*  93 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onApplied(LivingEntity entity, int amplifier) {}
/*     */ 
/*     */   
/*     */   public void playApplySound(LivingEntity entity, int amplifier) {
/* 101 */     this.applySound.ifPresent(sound -> livingEntity.getWorld().playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), sound, livingEntity.getSoundCategory(), 1.0F, 1.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) {}
/*     */ 
/*     */   
/*     */   public void onEntityDamage(ServerWorld world, LivingEntity entity, int amplifier, DamageSource source, float amount) {}
/*     */   
/*     */   public boolean isInstant() {
/* 111 */     return false;
/*     */   }
/*     */   
/*     */   protected String loadTranslationKey() {
/* 115 */     if (this.translationKey == null) {
/* 116 */       this.translationKey = Util.createTranslationKey("effect", Registries.STATUS_EFFECT.getId(this));
/*     */     }
/*     */     
/* 119 */     return this.translationKey;
/*     */   }
/*     */   
/*     */   public String getTranslationKey() {
/* 123 */     return loadTranslationKey();
/*     */   }
/*     */   
/*     */   public Text getName() {
/* 127 */     return (Text)Text.translatable(getTranslationKey());
/*     */   }
/*     */   
/*     */   public StatusEffectCategory getCategory() {
/* 131 */     return this.category;
/*     */   }
/*     */   
/*     */   public int getColor() {
/* 135 */     return this.color;
/*     */   }
/*     */   
/*     */   public StatusEffect addAttributeModifier(RegistryEntry<EntityAttribute> attribute, Identifier id, double amount, EntityAttributeModifier.Operation operation) {
/* 139 */     this.attributeModifiers.put(attribute, new EffectAttributeModifierCreator(id, amount, operation));
/* 140 */     return this;
/*     */   }
/*     */   
/*     */   public StatusEffect fadeTicks(int fadeTicks) {
/* 144 */     return fadeTicks(fadeTicks, fadeTicks, fadeTicks);
/*     */   }
/*     */   
/*     */   public StatusEffect fadeTicks(int fadeInTicks, int fadeOutTicks, int fadeOutThresholdTicks) {
/* 148 */     this.fadeInTicks = fadeInTicks;
/* 149 */     this.fadeOutTicks = fadeOutTicks;
/* 150 */     this.fadeOutThresholdTicks = fadeOutThresholdTicks;
/* 151 */     return this;
/*     */   }
/*     */   
/*     */   public void forEachAttributeModifier(int amplifier, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> consumer) {
/* 155 */     this.attributeModifiers.forEach((attribute, attributeModifierCreator) -> biConsumer.accept(attribute, attributeModifierCreator.createAttributeModifier(i)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onRemoved(AttributeContainer attributeContainer) {
/* 160 */     for (Map.Entry<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator> entry : this.attributeModifiers.entrySet()) {
/* 161 */       EntityAttributeInstance entityAttributeInstance = attributeContainer.getCustomInstance(entry.getKey());
/* 162 */       if (entityAttributeInstance != null) {
/* 163 */         entityAttributeInstance.removeModifier(((EffectAttributeModifierCreator)entry.getValue()).id());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void onApplied(AttributeContainer attributeContainer, int amplifier) {
/* 169 */     for (Map.Entry<RegistryEntry<EntityAttribute>, EffectAttributeModifierCreator> entry : this.attributeModifiers.entrySet()) {
/* 170 */       EntityAttributeInstance entityAttributeInstance = attributeContainer.getCustomInstance(entry.getKey());
/* 171 */       if (entityAttributeInstance != null) {
/* 172 */         entityAttributeInstance.removeModifier(((EffectAttributeModifierCreator)entry.getValue()).id());
/* 173 */         entityAttributeInstance.addPersistentModifier(((EffectAttributeModifierCreator)entry.getValue()).createAttributeModifier(amplifier));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isBeneficial() {
/* 179 */     return (this.category == StatusEffectCategory.BENEFICIAL);
/*     */   }
/*     */   
/*     */   public ParticleEffect createParticle(StatusEffectInstance effect) {
/* 183 */     return this.particleFactory.apply(effect);
/*     */   }
/*     */   
/*     */   public StatusEffect applySound(SoundEvent sound) {
/* 187 */     this.applySound = Optional.of(sound);
/* 188 */     return this;
/*     */   }
/*     */   
/*     */   public StatusEffect requires(FeatureFlag... requiredFeatures) {
/* 192 */     this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(requiredFeatures);
/* 193 */     return this;
/*     */   }
/*     */   
/*     */   public FeatureSet getRequiredFeatures()
/*     */   {
/* 198 */     return this.requiredFeatures;
/*     */   }
/*     */   
/*     */   private static final class EffectAttributeModifierCreator extends Record {
/*     */     public EntityAttributeModifier createAttributeModifier(int amplifier) {
/* 203 */       return new EntityAttributeModifier(this.id, this.baseValue * (amplifier + 1), this.operation);
/*     */     }
/*     */     
/*     */     private final Identifier id;
/*     */     private final double baseValue;
/*     */     private final EntityAttributeModifier.Operation operation;
/*     */     
/*     */     EffectAttributeModifierCreator(Identifier identifier, double d, EntityAttributeModifier.Operation operation) {
/*     */       this.id = identifier;
/*     */       this.baseValue = d;
/*     */       this.operation = operation;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/effect/StatusEffect$EffectAttributeModifierCreator;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Identifier id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     public double baseValue() {
/*     */       return this.baseValue;
/*     */     }
/*     */     
/*     */     public EntityAttributeModifier.Operation operation() {
/*     */       return this.operation;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\StatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */