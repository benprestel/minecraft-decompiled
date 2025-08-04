/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.mob.BreezeEntity;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class BreezeSlideTowardsTargetTask extends MultiTickTask<BreezeEntity> {
/*    */   public BreezeSlideTowardsTargetTask() {
/* 20 */     super(Map.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_JUMP_COOLDOWN, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_SHOOT, MemoryModuleState.VALUE_ABSENT));
/*    */   }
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
/*    */   protected boolean shouldRun(ServerWorld serverWorld, BreezeEntity breezeEntity) {
/* 33 */     return (breezeEntity.isOnGround() && !breezeEntity.isTouchingWater() && breezeEntity.getPose() == EntityPose.STANDING);
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 37 */     LivingEntity livingEntity = breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
/* 38 */     if (livingEntity == null)
/* 39 */       return;  boolean bl = breezeEntity.isWithinShortRange(livingEntity.getPos());
/* 40 */     Vec3d vec3d = null;
/* 41 */     if (bl) {
/* 42 */       Vec3d vec3d2 = NoPenaltyTargeting.findFrom((PathAwareEntity)breezeEntity, 5, 5, livingEntity.getPos());
/* 43 */       if (vec3d2 != null && BreezeMovementUtil.canMoveTo(breezeEntity, vec3d2) && livingEntity.squaredDistanceTo(vec3d2.x, vec3d2.y, vec3d2.z) > livingEntity.squaredDistanceTo((Entity)breezeEntity))
/*    */       {
/*    */         
/* 46 */         vec3d = vec3d2;
/*    */       }
/*    */     } 
/*    */     
/* 50 */     if (vec3d == null) {
/* 51 */       vec3d = breezeEntity.getRandom().nextBoolean() ? BreezeMovementUtil.getRandomPosBehindTarget(livingEntity, breezeEntity.getRandom()) : getRandomPosInMediumRange(breezeEntity, livingEntity);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 56 */     breezeEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(BlockPos.ofFloored((Position)vec3d), 0.6F, 1));
/*    */   }
/*    */ 
/*    */   
/*    */   private static Vec3d getRandomPosInMediumRange(BreezeEntity breeze, LivingEntity target) {
/* 61 */     Vec3d vec3d = target.getPos().subtract(breeze.getPos());
/* 62 */     double d = vec3d.length() - MathHelper.lerp(breeze.getRandom().nextDouble(), 8.0D, 4.0D);
/* 63 */     Vec3d vec3d2 = vec3d.normalize().multiply(d, d, d);
/* 64 */     return breeze.getPos().add(vec3d2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreezeSlideTowardsTargetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */