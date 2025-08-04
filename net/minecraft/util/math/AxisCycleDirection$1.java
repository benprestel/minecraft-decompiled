/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ 
/*    */ enum null
/*    */ {
/*    */   public int choose(int x, int y, int z, Direction.Axis axis) {
/*  7 */     return axis.choose(x, y, z);
/*    */   }
/*    */ 
/*    */   
/*    */   public double choose(double x, double y, double z, Direction.Axis axis) {
/* 12 */     return axis.choose(x, y, z);
/*    */   }
/*    */ 
/*    */   
/*    */   public Direction.Axis cycle(Direction.Axis axis) {
/* 17 */     return axis;
/*    */   }
/*    */ 
/*    */   
/*    */   public AxisCycleDirection opposite() {
/* 22 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AxisCycleDirection$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */