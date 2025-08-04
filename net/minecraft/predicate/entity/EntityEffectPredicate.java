/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class EntityEffectPredicate extends Record {
/*    */   private final Map<RegistryEntry<StatusEffect>, EffectData> effects;
/*    */   public static final Codec<EntityEffectPredicate> CODEC = Codec.unboundedMap(StatusEffect.ENTRY_CODEC, EffectData.CODEC).xmap(EntityEffectPredicate::new, EntityEffectPredicate::effects);
/*    */   
/*    */   public EntityEffectPredicate(Map<RegistryEntry<StatusEffect>, EffectData> effects) {
/*    */     this.effects = effects;
/*    */   }
/*    */   
/*    */   public boolean test(Entity entity) {
/* 22 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (test(livingEntity.getActiveStatusEffects())); }  return false;
/*    */   }
/*    */   
/*    */   public boolean test(LivingEntity livingEntity) {
/* 26 */     return test(livingEntity.getActiveStatusEffects());
/*    */   }
/*    */   
/*    */   public boolean test(Map<RegistryEntry<StatusEffect>, StatusEffectInstance> effects) {
/* 30 */     for (Map.Entry<RegistryEntry<StatusEffect>, EffectData> entry : this.effects.entrySet()) {
/* 31 */       StatusEffectInstance statusEffectInstance = effects.get(entry.getKey());
/* 32 */       if (!((EffectData)entry.getValue()).test(statusEffectInstance)) {
/* 33 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 37 */     return true;
/*    */   } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityEffectPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityEffectPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate; } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityEffectPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public Map<RegistryEntry<StatusEffect>, EffectData> effects() {
/*    */     return this.effects;
/*    */   } public static class Builder {
/*    */     public static Builder create() {
/* 44 */       return new Builder();
/*    */     }
/*    */     private final ImmutableMap.Builder<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData> effects = ImmutableMap.builder();
/*    */     public Builder addEffect(RegistryEntry<StatusEffect> effect) {
/* 48 */       this.effects.put(effect, new EntityEffectPredicate.EffectData());
/* 49 */       return this;
/*    */     }
/*    */     
/*    */     public Builder addEffect(RegistryEntry<StatusEffect> effect, EntityEffectPredicate.EffectData effectData) {
/* 53 */       this.effects.put(effect, effectData);
/* 54 */       return this;
/*    */     }
/*    */     
/*    */     public Optional<EntityEffectPredicate> build() {
/* 58 */       return Optional.of(new EntityEffectPredicate((Map<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData>)this.effects.build()));
/*    */     } }
/*    */   public static final class EffectData extends Record { private final NumberRange.IntRange amplifier; private final NumberRange.IntRange duration; private final Optional<Boolean> ambient; private final Optional<Boolean> visible;
/*    */     public static final Codec<EffectData> CODEC;
/*    */     
/*    */     static {
/* 64 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("amplifier", NumberRange.IntRange.ANY).forGetter(EffectData::amplifier), (App)NumberRange.IntRange.CODEC.optionalFieldOf("duration", NumberRange.IntRange.ANY).forGetter(EffectData::duration), (App)Codec.BOOL.optionalFieldOf("ambient").forGetter(EffectData::ambient), (App)Codec.BOOL.optionalFieldOf("visible").forGetter(EffectData::visible)).apply((Applicative)instance, EffectData::new));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public EffectData() {
/* 74 */       this(NumberRange.IntRange.ANY, NumberRange.IntRange.ANY, Optional.empty(), Optional.empty());
/*    */     }
/*    */     
/*    */     public boolean test(@Nullable StatusEffectInstance statusEffectInstance) {
/* 78 */       if (statusEffectInstance == null)
/* 79 */         return false; 
/* 80 */       if (!this.amplifier.test(statusEffectInstance.getAmplifier()))
/* 81 */         return false; 
/* 82 */       if (!this.duration.test(statusEffectInstance.getDuration())) {
/* 83 */         return false;
/*    */       }
/* 85 */       if (this.ambient.isPresent() && ((Boolean)this.ambient.get()).booleanValue() != statusEffectInstance.isAmbient())
/* 86 */         return false; 
/* 87 */       return !(this.visible.isPresent() && ((Boolean)this.visible.get()).booleanValue() != statusEffectInstance.shouldShowParticles());
/*    */     }
/*    */     
/*    */     public EffectData(NumberRange.IntRange amplifier, NumberRange.IntRange duration, Optional<Boolean> optional, Optional<Boolean> optional2) {
/*    */       this.amplifier = amplifier;
/*    */       this.duration = duration;
/*    */       this.ambient = optional;
/*    */       this.visible = optional2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityEffectPredicate$EffectData;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange amplifier() {
/*    */       return this.amplifier;
/*    */     }
/*    */     
/*    */     public NumberRange.IntRange duration() {
/*    */       return this.duration;
/*    */     }
/*    */     
/*    */     public Optional<Boolean> ambient() {
/*    */       return this.ambient;
/*    */     }
/*    */     
/*    */     public Optional<Boolean> visible() {
/*    */       return this.visible;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityEffectPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */