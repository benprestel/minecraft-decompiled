/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class InstantHealthOrDamageStatusEffect extends InstantStatusEffect {
/*    */   private final boolean damage;
/*    */   
/*    */   public InstantHealthOrDamageStatusEffect(StatusEffectCategory category, int color, boolean damage) {
/* 12 */     super(category, color);
/* 13 */     this.damage = damage;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 18 */     if (this.damage == entity.hasInvertedHealingAndHarm()) {
/* 19 */       entity.heal(Math.max(4 << amplifier, 0));
/*    */     } else {
/* 21 */       entity.damage(world, entity.getDamageSources().magic(), (6 << amplifier));
/*    */     } 
/*    */     
/* 24 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void applyInstantEffect(ServerWorld world, @Nullable Entity effectEntity, @Nullable Entity attacker, LivingEntity target, int amplifier, double proximity) {
/* 31 */     if (this.damage == target.hasInvertedHealingAndHarm()) {
/* 32 */       int i = (int)(proximity * (4 << amplifier) + 0.5D);
/* 33 */       target.heal(i);
/*    */     } else {
/* 35 */       int i = (int)(proximity * (6 << amplifier) + 0.5D);
/* 36 */       if (effectEntity == null) {
/* 37 */         target.damage(world, target.getDamageSources().magic(), i);
/*    */       } else {
/* 39 */         target.damage(world, target.getDamageSources().indirectMagic(effectEntity, attacker), i);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\InstantHealthOrDamageStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */