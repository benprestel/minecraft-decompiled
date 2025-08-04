/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.VisibleForTesting;
/*    */ 
/*    */ public class TrackedPosition {
/*    */   private static final double COORDINATE_SCALE = 4096.0D;
/*    */   private Vec3d pos = Vec3d.ZERO;
/*    */   
/*    */   @VisibleForTesting
/*    */   static long pack(double value) {
/* 12 */     return Math.round(value * 4096.0D);
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   static double unpack(long value) {
/* 17 */     return value / 4096.0D;
/*    */   }
/*    */   
/*    */   public Vec3d withDelta(long x, long y, long z) {
/* 21 */     if (x == 0L && y == 0L && z == 0L) {
/* 22 */       return this.pos;
/*    */     }
/* 24 */     double d = (x == 0L) ? this.pos.x : unpack(pack(this.pos.x) + x);
/* 25 */     double e = (y == 0L) ? this.pos.y : unpack(pack(this.pos.y) + y);
/* 26 */     double f = (z == 0L) ? this.pos.z : unpack(pack(this.pos.z) + z);
/* 27 */     return new Vec3d(d, e, f);
/*    */   }
/*    */ 
/*    */   
/*    */   public long getDeltaX(Vec3d pos) {
/* 32 */     return pack(pos.x) - pack(this.pos.x);
/*    */   }
/*    */   
/*    */   public long getDeltaY(Vec3d pos) {
/* 36 */     return pack(pos.y) - pack(this.pos.y);
/*    */   }
/*    */   
/*    */   public long getDeltaZ(Vec3d pos) {
/* 40 */     return pack(pos.z) - pack(this.pos.z);
/*    */   }
/*    */   
/*    */   public Vec3d subtract(Vec3d pos) {
/* 44 */     return pos.subtract(this.pos);
/*    */   }
/*    */   
/*    */   public void setPos(Vec3d pos) {
/* 48 */     this.pos = pos;
/*    */   }
/*    */   
/*    */   public Vec3d getPos() {
/* 52 */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\TrackedPosition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */