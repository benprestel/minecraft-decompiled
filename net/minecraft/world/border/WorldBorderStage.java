/*    */ package net.minecraft.world.border;
/*    */ 
/*    */ public enum WorldBorderStage
/*    */ {
/*    */   GROWING(4259712),
/*    */   SHRINKING(16724016),
/*    */   STATIONARY(2138367);
/*    */   private final int color;
/*    */   
/*    */   WorldBorderStage(int color) {
/* 11 */     this.color = color;
/*    */   }
/*    */   
/*    */   public int getColor() {
/* 15 */     return this.color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorderStage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */