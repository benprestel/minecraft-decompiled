/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JumpInBedTask
/*     */   extends MultiTickTask<MobEntity>
/*     */ {
/*     */   private static final int MAX_TICKS_OUT_OF_BED = 100;
/*     */   private static final int MIN_JUMP_TICKS = 3;
/*     */   private static final int JUMP_TIME_VARIANCE = 6;
/*     */   private static final int TICKS_TO_NEXT_JUMP = 5;
/*     */   
/*     */   public JumpInBedTask(float walkSpeed) {
/*  27 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.NEAREST_BED, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT));
/*  28 */     this.walkSpeed = walkSpeed;
/*     */   } private final float walkSpeed; @Nullable
/*     */   private BlockPos bedPos; private int ticksOutOfBedUntilStopped; private int jumpsRemaining; private int ticksToNextJump;
/*     */   protected boolean shouldRun(ServerWorld serverWorld, MobEntity mobEntity) {
/*  32 */     return (mobEntity.isBaby() && shouldStartJumping(serverWorld, mobEntity));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  36 */     super.run(serverWorld, mobEntity, l);
/*  37 */     getNearestBed(mobEntity).ifPresent(pos -> {
/*     */           this.bedPos = pos;
/*     */           this.ticksOutOfBedUntilStopped = 100;
/*     */           this.jumpsRemaining = 3 + serverWorld.random.nextInt(4);
/*     */           this.ticksToNextJump = 0;
/*     */           setWalkTarget(mobEntity, pos);
/*     */         });
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  47 */     super.finishRunning(serverWorld, mobEntity, l);
/*  48 */     this.bedPos = null;
/*  49 */     this.ticksOutOfBedUntilStopped = 0;
/*  50 */     this.jumpsRemaining = 0;
/*  51 */     this.ticksToNextJump = 0;
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  55 */     return (mobEntity.isBaby() && this.bedPos != null && 
/*     */       
/*  57 */       isBedAt(serverWorld, this.bedPos) && 
/*  58 */       !isBedGoneTooLong(serverWorld, mobEntity) && 
/*  59 */       !isDoneJumping(serverWorld, mobEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTimeLimitExceeded(long time) {
/*  64 */     return false;
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/*  68 */     if (!isAboveBed(serverWorld, mobEntity)) {
/*  69 */       this.ticksOutOfBedUntilStopped--; return;
/*  70 */     }  if (this.ticksToNextJump > 0) {
/*  71 */       this.ticksToNextJump--; return;
/*     */     } 
/*  73 */     if (isOnBed(serverWorld, mobEntity)) {
/*  74 */       mobEntity.getJumpControl().setActive();
/*  75 */       this.jumpsRemaining--;
/*  76 */       this.ticksToNextJump = 5;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void setWalkTarget(MobEntity mob, BlockPos pos) {
/*  82 */     mob.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(pos, this.walkSpeed, 0));
/*     */   }
/*     */   
/*     */   private boolean shouldStartJumping(ServerWorld world, MobEntity mob) {
/*  86 */     return (isAboveBed(world, mob) || getNearestBed(mob).isPresent());
/*     */   }
/*     */   
/*     */   private boolean isAboveBed(ServerWorld world, MobEntity mob) {
/*  90 */     BlockPos blockPos = mob.getBlockPos();
/*  91 */     BlockPos blockPos2 = blockPos.down();
/*  92 */     return (isBedAt(world, blockPos) || isBedAt(world, blockPos2));
/*     */   }
/*     */   
/*     */   private boolean isOnBed(ServerWorld world, MobEntity mob) {
/*  96 */     return isBedAt(world, mob.getBlockPos());
/*     */   }
/*     */   
/*     */   private boolean isBedAt(ServerWorld world, BlockPos pos) {
/* 100 */     return world.getBlockState(pos).isIn(BlockTags.BEDS);
/*     */   }
/*     */   
/*     */   private Optional<BlockPos> getNearestBed(MobEntity mob) {
/* 104 */     return mob.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_BED);
/*     */   }
/*     */   
/*     */   private boolean isBedGoneTooLong(ServerWorld world, MobEntity mob) {
/* 108 */     return (!isAboveBed(world, mob) && this.ticksOutOfBedUntilStopped <= 0);
/*     */   }
/*     */   
/*     */   private boolean isDoneJumping(ServerWorld world, MobEntity mob) {
/* 112 */     return (isAboveBed(world, mob) && this.jumpsRemaining <= 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\JumpInBedTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */