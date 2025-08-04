/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private final ImmutableMap.Builder<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData> effects = ImmutableMap.builder();
/*    */   
/*    */   public static Builder create() {
/* 44 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder addEffect(RegistryEntry<StatusEffect> effect) {
/* 48 */     this.effects.put(effect, new EntityEffectPredicate.EffectData());
/* 49 */     return this;
/*    */   }
/*    */   
/*    */   public Builder addEffect(RegistryEntry<StatusEffect> effect, EntityEffectPredicate.EffectData effectData) {
/* 53 */     this.effects.put(effect, effectData);
/* 54 */     return this;
/*    */   }
/*    */   
/*    */   public Optional<EntityEffectPredicate> build() {
/* 58 */     return Optional.of(new EntityEffectPredicate((Map<RegistryEntry<StatusEffect>, EntityEffectPredicate.EffectData>)this.effects.build()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityEffectPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */