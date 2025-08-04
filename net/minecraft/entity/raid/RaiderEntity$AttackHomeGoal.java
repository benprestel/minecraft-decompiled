/*     */ package net.minecraft.entity.raid;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class AttackHomeGoal
/*     */   extends Goal
/*     */ {
/*     */   private final RaiderEntity raider;
/*     */   private final double speed;
/*     */   private BlockPos home;
/*     */   private final List<BlockPos> lastHomes;
/*     */   private final int distance;
/*     */   private boolean finished;
/*     */   
/*     */   public AttackHomeGoal(RaiderEntity raider, double speed, int distance) {
/* 282 */     this.lastHomes = Lists.newArrayList(); this.raider = raider;
/* 283 */     this.speed = speed;
/* 284 */     this.distance = distance;
/* 285 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 290 */     purgeMemory();
/* 291 */     return (isRaiding() && tryFindHome() && this.raider.getTarget() == null);
/*     */   }
/*     */   
/*     */   private boolean isRaiding() {
/* 295 */     return (this.raider.hasActiveRaid() && !this.raider.getRaid().isFinished());
/*     */   }
/*     */   
/*     */   private boolean tryFindHome() {
/* 299 */     ServerWorld serverWorld = (ServerWorld)this.raider.getWorld();
/* 300 */     BlockPos blockPos = this.raider.getBlockPos();
/*     */ 
/*     */     
/* 303 */     Optional<BlockPos> optional = serverWorld.getPointOfInterestStorage().getPosition(poi -> poi.matchesKey(PointOfInterestTypes.HOME), this::canLootHome, PointOfInterestStorage.OccupationStatus.ANY, blockPos, 48, RaiderEntity.method_36668(this.raider));
/*     */     
/* 305 */     if (optional.isEmpty()) {
/* 306 */       return false;
/*     */     }
/* 308 */     this.home = ((BlockPos)optional.get()).toImmutable();
/* 309 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 315 */     if (this.raider.getNavigation().isIdle())
/* 316 */       return false; 
/* 317 */     return (this.raider.getTarget() == null && !this.home.isWithinDistance((Position)this.raider.getPos(), (this.raider.getWidth() + this.distance)) && !this.finished);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 322 */     if (this.home.isWithinDistance((Position)this.raider.getPos(), this.distance)) {
/* 323 */       this.lastHomes.add(this.home);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 329 */     super.start();
/* 330 */     this.raider.setDespawnCounter(0);
/* 331 */     this.raider.getNavigation().startMovingTo(this.home.getX(), this.home.getY(), this.home.getZ(), this.speed);
/* 332 */     this.finished = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 337 */     if (this.raider.getNavigation().isIdle()) {
/* 338 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.home);
/* 339 */       Vec3d vec3d2 = NoPenaltyTargeting.findTo((PathAwareEntity)this.raider, 16, 7, vec3d, 0.3141592741012573D);
/* 340 */       if (vec3d2 == null) {
/* 341 */         vec3d2 = NoPenaltyTargeting.findTo((PathAwareEntity)this.raider, 8, 7, vec3d, 1.5707963705062866D);
/*     */       }
/*     */       
/* 344 */       if (vec3d2 == null) {
/* 345 */         this.finished = true;
/*     */         
/*     */         return;
/*     */       } 
/* 349 */       this.raider.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean canLootHome(BlockPos pos) {
/* 354 */     for (BlockPos blockPos : this.lastHomes) {
/* 355 */       if (Objects.equals(pos, blockPos)) {
/* 356 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 360 */     return true;
/*     */   }
/*     */   
/*     */   private void purgeMemory() {
/* 364 */     if (this.lastHomes.size() > 2)
/* 365 */       this.lastHomes.remove(0); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\raid\RaiderEntity$AttackHomeGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */