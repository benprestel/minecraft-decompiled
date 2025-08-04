/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.StructureTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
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
/*     */ class LeadToNearbyTreasureGoal
/*     */   extends Goal
/*     */ {
/*     */   private final DolphinEntity dolphin;
/*     */   private boolean noPathToStructure;
/*     */   
/*     */   LeadToNearbyTreasureGoal(DolphinEntity dolphin) {
/* 362 */     this.dolphin = dolphin;
/* 363 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStop() {
/* 368 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 373 */     return (this.dolphin.hasFish() && this.dolphin.getAir() >= 100);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 378 */     BlockPos blockPos = this.dolphin.treasurePos;
/* 379 */     if (blockPos == null)
/* 380 */       return false; 
/* 381 */     return (!BlockPos.ofFloored(blockPos.getX(), this.dolphin.getY(), blockPos.getZ()).isWithinDistance((Position)this.dolphin.getPos(), 4.0D) && !this.noPathToStructure && this.dolphin.getAir() >= 100);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 388 */     if (!(this.dolphin.getWorld() instanceof ServerWorld))
/* 389 */       return;  ServerWorld serverWorld = (ServerWorld)this.dolphin.getWorld();
/* 390 */     this.noPathToStructure = false;
/* 391 */     this.dolphin.getNavigation().stop();
/* 392 */     BlockPos blockPos = this.dolphin.getBlockPos();
/* 393 */     BlockPos blockPos2 = serverWorld.locateStructure(StructureTags.DOLPHIN_LOCATED, blockPos, 50, false);
/* 394 */     if (blockPos2 != null) {
/* 395 */       this.dolphin.treasurePos = blockPos2;
/*     */     } else {
/*     */       
/* 398 */       this.noPathToStructure = true;
/*     */       return;
/*     */     } 
/*     */     serverWorld.sendEntityStatus((Entity)this.dolphin, (byte)38);
/*     */   }
/*     */   
/*     */   public void stop() {
/* 405 */     BlockPos blockPos = this.dolphin.treasurePos;
/* 406 */     if (blockPos == null || BlockPos.ofFloored(blockPos.getX(), this.dolphin.getY(), blockPos.getZ()).isWithinDistance((Position)this.dolphin.getPos(), 4.0D) || this.noPathToStructure)
/*     */     {
/*     */       
/* 409 */       this.dolphin.setHasFish(false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 415 */     if (this.dolphin.treasurePos == null)
/* 416 */       return;  World world = this.dolphin.getWorld();
/* 417 */     if (this.dolphin.isNearTarget() || this.dolphin.getNavigation().isIdle()) {
/* 418 */       Vec3d vec3d = Vec3d.ofCenter((Vec3i)this.dolphin.treasurePos);
/* 419 */       Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 16, 1, vec3d, 0.39269909262657166D);
/* 420 */       if (vec3d2 == null) {
/* 421 */         vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 8, 4, vec3d, 1.5707963705062866D);
/*     */       }
/*     */       
/* 424 */       if (vec3d2 != null) {
/* 425 */         BlockPos blockPos = BlockPos.ofFloored((Position)vec3d2);
/* 426 */         if (!world.getFluidState(blockPos).isIn(FluidTags.WATER) || !world.getBlockState(blockPos).canPathfindThrough(NavigationType.WATER)) {
/* 427 */           vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 8, 5, vec3d, 1.5707963705062866D);
/*     */         }
/*     */       } 
/*     */       
/* 431 */       if (vec3d2 == null) {
/* 432 */         this.noPathToStructure = true;
/*     */         
/*     */         return;
/*     */       } 
/* 436 */       this.dolphin.getLookControl().lookAt(vec3d2.x, vec3d2.y, vec3d2.z, (this.dolphin.getMaxHeadRotation() + 20), this.dolphin.getMaxLookPitchChange());
/* 437 */       this.dolphin.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, 1.3D);
/* 438 */       if (world.random.nextInt(getTickCount(80)) == 0)
/* 439 */         world.sendEntityStatus((Entity)this.dolphin, (byte)38); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\DolphinEntity$LeadToNearbyTreasureGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */