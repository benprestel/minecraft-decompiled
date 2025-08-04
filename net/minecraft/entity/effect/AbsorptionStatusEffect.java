/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ class AbsorptionStatusEffect extends StatusEffect {
/*    */   protected AbsorptionStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/*  8 */     super(statusEffectCategory, i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 13 */     return (entity.getAbsorptionAmount() > 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 18 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onApplied(LivingEntity entity, int amplifier) {
/* 23 */     super.onApplied(entity, amplifier);
/* 24 */     entity.setAbsorptionAmount(Math.max(entity.getAbsorptionAmount(), (4 * (1 + amplifier))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\AbsorptionStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */