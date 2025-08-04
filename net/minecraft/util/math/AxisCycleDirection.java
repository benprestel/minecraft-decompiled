/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ public enum AxisCycleDirection
/*    */ {
/*    */   NONE {
/*    */     public int choose(int x, int y, int z, Direction.Axis axis) {
/*  7 */       return axis.choose(x, y, z);
/*    */     }
/*    */ 
/*    */     
/*    */     public double choose(double x, double y, double z, Direction.Axis axis) {
/* 12 */       return axis.choose(x, y, z);
/*    */     }
/*    */ 
/*    */     
/*    */     public Direction.Axis cycle(Direction.Axis axis) {
/* 17 */       return axis;
/*    */     }
/*    */ 
/*    */     
/*    */     public AxisCycleDirection opposite() {
/* 22 */       return this;
/*    */     }
/*    */   },
/*    */   FORWARD
/*    */   {
/*    */     public int choose(int x, int y, int z, Direction.Axis axis) {
/* 28 */       return axis.choose(z, x, y);
/*    */     }
/*    */ 
/*    */     
/*    */     public double choose(double x, double y, double z, Direction.Axis axis) {
/* 33 */       return axis.choose(z, x, y);
/*    */     }
/*    */ 
/*    */     
/*    */     public Direction.Axis cycle(Direction.Axis axis) {
/* 38 */       return AXES[Math.floorMod(axis.ordinal() + 1, 3)];
/*    */     }
/*    */ 
/*    */     
/*    */     public AxisCycleDirection opposite() {
/* 43 */       return BACKWARD;
/*    */     }
/*    */   },
/*    */   BACKWARD
/*    */   {
/*    */     public int choose(int x, int y, int z, Direction.Axis axis) {
/* 49 */       return axis.choose(y, z, x);
/*    */     }
/*    */ 
/*    */     
/*    */     public double choose(double x, double y, double z, Direction.Axis axis) {
/* 54 */       return axis.choose(y, z, x);
/*    */     }
/*    */ 
/*    */     
/*    */     public Direction.Axis cycle(Direction.Axis axis) {
/* 59 */       return AXES[Math.floorMod(axis.ordinal() - 1, 3)];
/*    */     }
/*    */ 
/*    */     
/*    */     public AxisCycleDirection opposite() {
/* 64 */       return FORWARD;
/*    */     }
/*    */   };
/*    */   
/*    */   public static final Direction.Axis[] AXES;
/*    */   public static final AxisCycleDirection[] VALUES;
/*    */   
/*    */   public abstract int choose(int paramInt1, int paramInt2, int paramInt3, Direction.Axis paramAxis);
/*    */   
/*    */   public abstract double choose(double paramDouble1, double paramDouble2, double paramDouble3, Direction.Axis paramAxis);
/*    */   
/*    */   public abstract Direction.Axis cycle(Direction.Axis paramAxis);
/*    */   
/*    */   public abstract AxisCycleDirection opposite();
/*    */   
/*    */   public static AxisCycleDirection between(Direction.Axis from, Direction.Axis to) {
/* 80 */     return VALUES[Math.floorMod(to.ordinal() - from.ordinal(), 3)];
/*    */   }
/*    */   
/*    */   static {
/*    */     AXES = Direction.Axis.values();
/*    */     VALUES = values();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AxisCycleDirection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */