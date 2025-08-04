/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MoveToTargetTask
/*     */   extends MultiTickTask<MobEntity> {
/*     */   private static final int MAX_UPDATE_COUNTDOWN = 40;
/*     */   private int pathUpdateCountdownTicks;
/*     */   
/*     */   public MoveToTargetTask() {
/*  30 */     this(150, 250);
/*     */   } @Nullable
/*     */   private Path path; @Nullable
/*     */   private BlockPos lookTargetPos; private float speed; public MoveToTargetTask(int minRunTime, int maxRunTime) {
/*  34 */     super(
/*  35 */         (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleState.REGISTERED, MemoryModuleType.PATH, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_PRESENT), minRunTime, maxRunTime);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, MobEntity mobEntity) {
/*  49 */     if (this.pathUpdateCountdownTicks > 0) {
/*  50 */       this.pathUpdateCountdownTicks--;
/*  51 */       return false;
/*     */     } 
/*  53 */     Brain<?> brain = mobEntity.getBrain();
/*  54 */     WalkTarget walkTarget = brain.getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET).get();
/*  55 */     boolean bl = hasReached(mobEntity, walkTarget);
/*  56 */     if (!bl && hasFinishedPath(mobEntity, walkTarget, serverWorld.getTime())) {
/*  57 */       this.lookTargetPos = walkTarget.getLookTarget().getBlockPos();
/*  58 */       return true;
/*     */     } 
/*  60 */     brain.forget(MemoryModuleType.WALK_TARGET);
/*  61 */     if (bl) {
/*  62 */       brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/*     */     }
/*     */     
/*  65 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l)
/*     */   {
/*  71 */     if (this.path == null || this.lookTargetPos == null)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  77 */       return false; } 
/*     */     Optional<WalkTarget> optional = mobEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET);
/*     */     boolean bl = ((Boolean)optional.<Boolean>map(MoveToTargetTask::isTargetSpectator).orElse(Boolean.valueOf(false))).booleanValue();
/*     */     EntityNavigation entityNavigation = mobEntity.getNavigation();
/*     */     return (!entityNavigation.isIdle() && optional.isPresent() && !hasReached(mobEntity, optional.get()) && !bl); } protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  82 */     if (mobEntity.getBrain().hasMemoryModule(MemoryModuleType.WALK_TARGET) && !hasReached(mobEntity, mobEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET).get()) && mobEntity.getNavigation().isNearPathStartPos())
/*     */     {
/*     */       
/*  85 */       this.pathUpdateCountdownTicks = serverWorld.getRandom().nextInt(40);
/*     */     }
/*     */     
/*  88 */     mobEntity.getNavigation().stop();
/*  89 */     mobEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/*  90 */     mobEntity.getBrain().forget(MemoryModuleType.PATH);
/*  91 */     this.path = null;
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  95 */     mobEntity.getBrain().remember(MemoryModuleType.PATH, this.path);
/*  96 */     mobEntity.getNavigation().startMovingAlong(this.path, this.speed);
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 100 */     Path path = mobEntity.getNavigation().getCurrentPath();
/* 101 */     Brain<?> brain = mobEntity.getBrain();
/* 102 */     if (this.path != path) {
/* 103 */       this.path = path;
/* 104 */       brain.remember(MemoryModuleType.PATH, path);
/*     */     } 
/*     */     
/* 107 */     if (path == null || this.lookTargetPos == null)
/* 108 */       return;  WalkTarget walkTarget = brain.getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET).get();
/* 109 */     if (walkTarget.getLookTarget().getBlockPos().getSquaredDistance((Vec3i)this.lookTargetPos) > 4.0D && 
/* 110 */       hasFinishedPath(mobEntity, walkTarget, serverWorld.getTime())) {
/* 111 */       this.lookTargetPos = walkTarget.getLookTarget().getBlockPos();
/* 112 */       run(serverWorld, mobEntity, l);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasFinishedPath(MobEntity entity, WalkTarget walkTarget, long time) {
/* 118 */     BlockPos blockPos = walkTarget.getLookTarget().getBlockPos();
/* 119 */     this.path = entity.getNavigation().findPathTo(blockPos, 0);
/* 120 */     this.speed = walkTarget.getSpeed();
/* 121 */     Brain<?> brain = entity.getBrain();
/* 122 */     if (hasReached(entity, walkTarget)) {
/* 123 */       brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/*     */     } else {
/* 125 */       boolean bl = (this.path != null && this.path.reachesTarget());
/* 126 */       if (bl) {
/* 127 */         brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 128 */       } else if (!brain.hasMemoryModule(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE)) {
/* 129 */         brain.remember(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, Long.valueOf(time));
/*     */       } 
/*     */       
/* 132 */       if (this.path != null) {
/* 133 */         return true;
/*     */       }
/*     */       
/* 136 */       Vec3d vec3d = NoPenaltyTargeting.findTo((PathAwareEntity)entity, 10, 7, Vec3d.ofBottomCenter((Vec3i)blockPos), 1.5707963705062866D);
/* 137 */       if (vec3d != null) {
/* 138 */         this.path = entity.getNavigation().findPathTo(vec3d.x, vec3d.y, vec3d.z, 0);
/* 139 */         return (this.path != null);
/*     */       } 
/*     */     } 
/*     */     
/* 143 */     return false;
/*     */   }
/*     */   
/*     */   private boolean hasReached(MobEntity entity, WalkTarget walkTarget) {
/* 147 */     return (walkTarget.getLookTarget().getBlockPos().getManhattanDistance((Vec3i)entity.getBlockPos()) <= walkTarget.getCompletionRange());
/*     */   }
/*     */   
/*     */   private static boolean isTargetSpectator(WalkTarget target) {
/* 151 */     LookTarget lookTarget = target.getLookTarget(); if (lookTarget instanceof EntityLookTarget) { EntityLookTarget entityLookTarget = (EntityLookTarget)lookTarget; return entityLookTarget.getEntity().isSpectator(); }  return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\MoveToTargetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */