/*    */ package net.minecraft.util;
/*    */ 
/*    */ public class Cooldown {
/*    */   private final int increment;
/*    */   private final int threshold;
/*    */   private int current;
/*    */   
/*    */   public Cooldown(int increment, int threshold) {
/*  9 */     this.increment = increment;
/* 10 */     this.threshold = threshold;
/*    */   }
/*    */   
/*    */   public void increment() {
/* 14 */     this.current += this.increment;
/*    */   }
/*    */   
/*    */   public void tick() {
/* 18 */     if (this.current > 0) {
/* 19 */       this.current--;
/*    */     }
/*    */   }
/*    */   
/*    */   public boolean canUse() {
/* 24 */     return (this.current < this.threshold);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Cooldown.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */