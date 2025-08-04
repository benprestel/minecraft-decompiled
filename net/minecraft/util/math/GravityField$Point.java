/*    */ package net.minecraft.util.math;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class Point
/*    */ {
/*    */   private final BlockPos pos;
/*    */   private final double mass;
/*    */   
/*    */   public Point(BlockPos pos, double mass) {
/* 44 */     this.pos = pos;
/* 45 */     this.mass = mass;
/*    */   }
/*    */   
/*    */   public double getGravityFactor(BlockPos pos) {
/* 49 */     double d = this.pos.getSquaredDistance(pos);
/* 50 */     return (d == 0.0D) ? Double.POSITIVE_INFINITY : (this.mass / Math.sqrt(d));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\GravityField$Point.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */