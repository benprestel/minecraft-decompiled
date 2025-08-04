/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GravityField
/*    */ {
/*    */   private final List<Point> points = Lists.newArrayList();
/*    */   
/*    */   public void addPoint(BlockPos pos, double mass) {
/* 17 */     if (mass != 0.0D) {
/* 18 */       this.points.add(new Point(pos, mass));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double calculate(BlockPos pos, double mass)
/*    */   {
/* 26 */     if (mass == 0.0D) {
/* 27 */       return 0.0D;
/*    */     }
/* 29 */     double d = 0.0D;
/*    */     
/* 31 */     for (Point point : this.points) {
/* 32 */       d += point.getGravityFactor(pos);
/*    */     }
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
/* 50 */     return d * mass; } private static class Point { public double getGravityFactor(BlockPos pos) { double d = this.pos.getSquaredDistance(pos); return (d == 0.0D) ? Double.POSITIVE_INFINITY : (this.mass / Math.sqrt(d)); }
/*    */ 
/*    */     
/*    */     private final BlockPos pos;
/*    */     private final double mass;
/*    */     
/*    */     public Point(BlockPos pos, double mass) {
/*    */       this.pos = pos;
/*    */       this.mass = mass;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\GravityField.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */