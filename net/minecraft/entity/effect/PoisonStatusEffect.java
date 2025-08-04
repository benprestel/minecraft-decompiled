/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class PoisonStatusEffect extends StatusEffect {
/*    */   public static final int FLOWER_CONTACT_EFFECT_DURATION = 25;
/*    */   
/*    */   protected PoisonStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/* 10 */     super(statusEffectCategory, i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
/* 15 */     if (entity.getHealth() > 1.0F) {
/* 16 */       entity.damage(world, entity.getDamageSources().magic(), 1.0F);
/*    */     }
/*    */     
/* 19 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 24 */     int i = 25 >> amplifier;
/* 25 */     return (i > 0) ? ((duration % i == 0)) : true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\PoisonStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */