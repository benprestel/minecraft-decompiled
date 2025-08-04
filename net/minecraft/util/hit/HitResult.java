/*    */ package net.minecraft.util.hit;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public abstract class HitResult {
/*    */   protected final Vec3d pos;
/*    */   
/*    */   protected HitResult(Vec3d pos) {
/* 10 */     this.pos = pos;
/*    */   }
/*    */   
/*    */   public double squaredDistanceTo(Entity entity) {
/* 14 */     double d = this.pos.x - entity.getX();
/* 15 */     double e = this.pos.y - entity.getY();
/* 16 */     double f = this.pos.z - entity.getZ();
/* 17 */     return d * d + e * e + f * f;
/*    */   }
/*    */   
/*    */   public abstract Type getType();
/*    */   
/*    */   public Vec3d getPos() {
/* 23 */     return this.pos;
/*    */   }
/*    */   
/*    */   public enum Type {
/*    */     MISS, BLOCK, ENTITY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\hit\HitResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */