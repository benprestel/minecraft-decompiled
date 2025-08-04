/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ public class InstantStatusEffect extends StatusEffect {
/*    */   public InstantStatusEffect(StatusEffectCategory statusEffectCategory, int i) {
/*  5 */     super(statusEffectCategory, i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInstant() {
/* 10 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canApplyUpdateEffect(int duration, int amplifier) {
/* 15 */     return (duration >= 1);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\InstantStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */