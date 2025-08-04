/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public class Cracks {
/*    */   public static final Cracks IRON_GOLEM = new Cracks(0.75F, 0.5F, 0.25F);
/*    */   public static final Cracks WOLF_ARMOR = new Cracks(0.95F, 0.69F, 0.32F);
/*    */   private final float lowCrackThreshold;
/*    */   private final float mediumCrackThreshold;
/*    */   private final float highCrackThreshold;
/*    */   
/*    */   private Cracks(float lowCrackThreshold, float mediumCrackThreshold, float highCrackThreshold) {
/* 13 */     this.lowCrackThreshold = lowCrackThreshold;
/* 14 */     this.mediumCrackThreshold = mediumCrackThreshold;
/* 15 */     this.highCrackThreshold = highCrackThreshold;
/*    */   }
/*    */   
/*    */   public CrackLevel getCrackLevel(float health) {
/* 19 */     if (health < this.highCrackThreshold)
/* 20 */       return CrackLevel.HIGH; 
/* 21 */     if (health < this.mediumCrackThreshold) {
/* 22 */       return CrackLevel.MEDIUM;
/*    */     }
/* 24 */     return (health < this.lowCrackThreshold) ? CrackLevel.LOW : CrackLevel.NONE;
/*    */   }
/*    */ 
/*    */   
/*    */   public CrackLevel getCrackLevel(ItemStack stack) {
/* 29 */     return !stack.isDamageable() ? CrackLevel.NONE : getCrackLevel(stack.getDamage(), stack.getMaxDamage());
/*    */   }
/*    */   
/*    */   public CrackLevel getCrackLevel(int currentDamage, int maxDamage) {
/* 33 */     return getCrackLevel((maxDamage - currentDamage) / maxDamage);
/*    */   }
/*    */   
/*    */   public enum CrackLevel {
/*    */     NONE, LOW, MEDIUM, HIGH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\Cracks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */