/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.BreezeEntity;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.RaycastContext;
/*    */ 
/*    */ public class BreezeMovementUtil
/*    */ {
/*    */   public static Vec3d getRandomPosBehindTarget(LivingEntity target, Random random) {
/* 16 */     int i = 90;
/* 17 */     float f = target.headYaw + 180.0F + (float)random.nextGaussian() * 90.0F / 2.0F;
/* 18 */     float g = MathHelper.lerp(random.nextFloat(), 4.0F, 8.0F);
/* 19 */     Vec3d vec3d = Vec3d.fromPolar(0.0F, f).multiply(g);
/* 20 */     return target.getPos().add(vec3d);
/*    */   }
/*    */   private static final double MAX_MOVE_DISTANCE = 50.0D;
/*    */   public static boolean canMoveTo(BreezeEntity breeze, Vec3d pos) {
/* 24 */     Vec3d vec3d = new Vec3d(breeze.getX(), breeze.getY(), breeze.getZ());
/* 25 */     if (pos.distanceTo(vec3d) > getMaxMoveDistance(breeze))
/* 26 */       return false; 
/* 27 */     return (breeze.getWorld().raycast(new RaycastContext(vec3d, pos, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)breeze)).getType() == HitResult.Type.MISS);
/*    */   }
/*    */ 
/*    */   
/*    */   private static double getMaxMoveDistance(BreezeEntity breeze) {
/* 32 */     return Math.max(50.0D, breeze.getAttributeValue(EntityAttributes.FOLLOW_RANGE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreezeMovementUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */