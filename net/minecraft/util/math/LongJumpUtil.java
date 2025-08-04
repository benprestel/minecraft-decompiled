/*    */ package net.minecraft.util.math;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public final class LongJumpUtil {
/*    */   public static Optional<Vec3d> getJumpingVelocity(MobEntity entity, Vec3d jumpTarget, float maxVelocity, int angle, boolean requireClearPath) {
/* 10 */     Vec3d vec3d = entity.getPos();
/* 11 */     Vec3d vec3d2 = (new Vec3d(jumpTarget.x - vec3d.x, 0.0D, jumpTarget.z - vec3d.z)).normalize().multiply(0.5D);
/* 12 */     Vec3d vec3d3 = jumpTarget.subtract(vec3d2);
/* 13 */     Vec3d vec3d4 = vec3d3.subtract(vec3d);
/* 14 */     float f = angle * 3.1415927F / 180.0F;
/* 15 */     double d = Math.atan2(vec3d4.z, vec3d4.x);
/* 16 */     double e = vec3d4.subtract(0.0D, vec3d4.y, 0.0D).lengthSquared();
/* 17 */     double g = Math.sqrt(e);
/* 18 */     double h = vec3d4.y;
/* 19 */     double i = entity.getFinalGravity();
/* 20 */     double j = Math.sin((2.0F * f));
/* 21 */     double k = Math.pow(Math.cos(f), 2.0D);
/* 22 */     double l = Math.sin(f);
/* 23 */     double m = Math.cos(f);
/* 24 */     double n = Math.sin(d);
/* 25 */     double o = Math.cos(d);
/* 26 */     double p = e * i / (g * j - 2.0D * h * k);
/* 27 */     if (p < 0.0D) {
/* 28 */       return Optional.empty();
/*    */     }
/* 30 */     double q = Math.sqrt(p);
/* 31 */     if (q > maxVelocity) {
/* 32 */       return Optional.empty();
/*    */     }
/* 34 */     double r = q * m;
/* 35 */     double s = q * l;
/* 36 */     if (requireClearPath) {
/* 37 */       int t = MathHelper.ceil(g / r) * 2;
/* 38 */       double u = 0.0D;
/* 39 */       Vec3d vec3d5 = null;
/* 40 */       EntityDimensions entityDimensions = entity.getDimensions(EntityPose.LONG_JUMPING);
/*    */       
/* 42 */       for (int v = 0; v < t - 1; v++) {
/* 43 */         u += g / t;
/* 44 */         double w = l / m * u - Math.pow(u, 2.0D) * i / 2.0D * p * Math.pow(m, 2.0D);
/* 45 */         double x = u * o;
/* 46 */         double y = u * n;
/* 47 */         Vec3d vec3d6 = new Vec3d(vec3d.x + x, vec3d.y + w, vec3d.z + y);
/* 48 */         if (vec3d5 != null && !isPathClear(entity, entityDimensions, vec3d5, vec3d6)) {
/* 49 */           return Optional.empty();
/*    */         }
/*    */         
/* 52 */         vec3d5 = vec3d6;
/*    */       } 
/*    */     } 
/*    */     
/* 56 */     return Optional.of((new Vec3d(r * o, s, r * n)).multiply(0.949999988079071D));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean isPathClear(MobEntity entity, EntityDimensions dimensions, Vec3d lastPos, Vec3d nextPos) {
/* 62 */     Vec3d vec3d = nextPos.subtract(lastPos);
/* 63 */     double d = Math.min(dimensions.width(), dimensions.height());
/* 64 */     int i = MathHelper.ceil(vec3d.length() / d);
/* 65 */     Vec3d vec3d2 = vec3d.normalize();
/* 66 */     Vec3d vec3d3 = lastPos;
/*    */     
/* 68 */     for (int j = 0; j < i; j++) {
/* 69 */       vec3d3 = (j == i - 1) ? nextPos : vec3d3.add(vec3d2.multiply(d * 0.8999999761581421D));
/* 70 */       if (!entity.getWorld().isSpaceEmpty((Entity)entity, dimensions.getBoxAt(vec3d3))) {
/* 71 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 75 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\LongJumpUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */