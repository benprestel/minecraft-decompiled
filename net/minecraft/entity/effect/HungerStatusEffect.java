/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ class HungerStatusEffect extends StatusEffect {
/*    */   protected HungerStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/*  9 */     super(statusEffectCategory, i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 14 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 15 */       playerEntity.addExhaustion(0.005F * (amplifier + 1)); }
/*    */ 
/*    */     
/* 18 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 23 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\HungerStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */