/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.task.MultiTickTask;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SitOrStandTask
/*     */   extends MultiTickTask<CamelEntity>
/*     */ {
/*     */   private final int lastTimeSinceLastPoseTick;
/*     */   
/*     */   public SitOrStandTask(int lastPoseSecondsDelta) {
/* 150 */     super((Map)ImmutableMap.of());
/* 151 */     this.lastTimeSinceLastPoseTick = lastPoseSecondsDelta * 20;
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, CamelEntity camelEntity) {
/* 155 */     return (!camelEntity.isTouchingWater() && camelEntity
/* 156 */       .getTimeSinceLastPoseTick() >= this.lastTimeSinceLastPoseTick && 
/* 157 */       !camelEntity.isLeashed() && camelEntity
/* 158 */       .isOnGround() && 
/* 159 */       !camelEntity.hasControllingPassenger() && camelEntity
/* 160 */       .canChangePose());
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, CamelEntity camelEntity, long l) {
/* 164 */     if (camelEntity.isSitting()) {
/* 165 */       camelEntity.startStanding();
/* 166 */     } else if (!camelEntity.isPanicking()) {
/* 167 */       camelEntity.startSitting();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CamelBrain$SitOrStandTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */