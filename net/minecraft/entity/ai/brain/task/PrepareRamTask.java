/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PrepareRamTask<E extends PathAwareEntity>
/*     */   extends MultiTickTask<E>
/*     */ {
/*     */   public static final int RUN_TIME = 160;
/*     */   private final ToIntFunction<E> cooldownFactory;
/*     */   private final int minRamDistance;
/*     */   private final int maxRamDistance;
/*     */   private final float speed;
/*     */   private final TargetPredicate targetPredicate;
/*     */   private final int prepareTime;
/*     */   private final Function<E, SoundEvent> soundFactory;
/*     */   private Optional<Long> prepareStartTime;
/*     */   private Optional<Ram> ram;
/*     */   
/*     */   public PrepareRamTask(ToIntFunction<E> cooldownFactory, int minDistance, int maxDistance, float speed, TargetPredicate targetPredicate, int prepareTime, Function<E, SoundEvent> soundFactory) {
/*  71 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.RAM_COOLDOWN_TICKS, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.VISIBLE_MOBS, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.RAM_TARGET, MemoryModuleState.VALUE_ABSENT), 160); this.prepareStartTime = Optional.empty(); this.ram = Optional.empty();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     this.cooldownFactory = cooldownFactory;
/*  83 */     this.minRamDistance = minDistance;
/*  84 */     this.maxRamDistance = maxDistance;
/*  85 */     this.speed = speed;
/*  86 */     this.targetPredicate = targetPredicate;
/*  87 */     this.prepareTime = prepareTime;
/*  88 */     this.soundFactory = soundFactory;
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/*  92 */     Brain<?> brain = pathAwareEntity.getBrain();
/*  93 */     brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS)
/*  94 */       .flatMap(mobs -> mobs.findFirst(()))
/*  95 */       .ifPresent(mob -> findRam(pathAwareEntity, mob));
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
/*  99 */     Brain<?> brain = pathAwareEntity.getBrain();
/* 100 */     if (!brain.hasMemoryModule(MemoryModuleType.RAM_TARGET)) {
/* 101 */       serverWorld.sendEntityStatus((Entity)pathAwareEntity, (byte)59);
/* 102 */       brain.remember(MemoryModuleType.RAM_COOLDOWN_TICKS, Integer.valueOf(this.cooldownFactory.applyAsInt(pathAwareEntity)));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 107 */     return (this.ram.isPresent() && ((Ram)this.ram.get()).getEntity().isAlive());
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
/* 111 */     if (this.ram.isEmpty())
/* 112 */       return;  pathAwareEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(((Ram)this.ram.get()).getStart(), this.speed, 0));
/* 113 */     pathAwareEntity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)((Ram)this.ram.get()).getEntity(), true));
/* 114 */     boolean bl = !((Ram)this.ram.get()).getEntity().getBlockPos().equals(((Ram)this.ram.get()).getEnd());
/* 115 */     if (bl) {
/* 116 */       serverWorld.sendEntityStatus((Entity)pathAwareEntity, (byte)59);
/* 117 */       pathAwareEntity.getNavigation().stop();
/* 118 */       findRam((PathAwareEntity)pathAwareEntity, ((Ram)this.ram.get()).entity);
/*     */     } else {
/* 120 */       BlockPos blockPos = pathAwareEntity.getBlockPos();
/* 121 */       if (blockPos.equals(((Ram)this.ram.get()).getStart())) {
/* 122 */         serverWorld.sendEntityStatus((Entity)pathAwareEntity, (byte)58);
/* 123 */         if (this.prepareStartTime.isEmpty()) {
/* 124 */           this.prepareStartTime = Optional.of(Long.valueOf(l));
/*     */         }
/*     */         
/* 127 */         if (l - ((Long)this.prepareStartTime.get()).longValue() >= this.prepareTime) {
/* 128 */           pathAwareEntity.getBrain().remember(MemoryModuleType.RAM_TARGET, calculateRamTarget(blockPos, ((Ram)this.ram.get()).getEnd()));
/* 129 */           serverWorld.playSoundFromEntity(null, (Entity)pathAwareEntity, this.soundFactory.apply(pathAwareEntity), SoundCategory.NEUTRAL, 1.0F, pathAwareEntity.getSoundPitch());
/*     */ 
/*     */           
/* 132 */           this.ram = Optional.empty();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private Vec3d calculateRamTarget(BlockPos start, BlockPos end) {
/* 140 */     double d = 0.5D;
/* 141 */     double e = 0.5D * MathHelper.sign((end.getX() - start.getX()));
/* 142 */     double f = 0.5D * MathHelper.sign((end.getZ() - start.getZ()));
/* 143 */     return Vec3d.ofBottomCenter((Vec3i)end).add(e, 0.0D, f);
/*     */   }
/*     */   
/*     */   private Optional<BlockPos> findRamStart(PathAwareEntity entity, LivingEntity target) {
/* 147 */     BlockPos blockPos = target.getBlockPos();
/* 148 */     if (!canReach(entity, blockPos)) {
/* 149 */       return Optional.empty();
/*     */     }
/* 151 */     List<BlockPos> list = Lists.newArrayList();
/* 152 */     BlockPos.Mutable mutable = blockPos.mutableCopy();
/*     */     
/* 154 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 155 */       mutable.set((Vec3i)blockPos);
/*     */       
/* 157 */       for (int i = 0; i < this.maxRamDistance; i++) {
/* 158 */         if (!canReach(entity, (BlockPos)mutable.move(direction))) {
/* 159 */           mutable.move(direction.getOpposite());
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 164 */       if (mutable.getManhattanDistance((Vec3i)blockPos) >= this.minRamDistance) {
/* 165 */         list.add(mutable.toImmutable());
/*     */       }
/*     */     } 
/*     */     
/* 169 */     EntityNavigation entityNavigation = entity.getNavigation();
/* 170 */     Objects.requireNonNull(entity.getBlockPos()); return list.stream().sorted(Comparator.comparingDouble(entity.getBlockPos()::getSquaredDistance)).filter(start -> {
/*     */           Path path = entityNavigation.findPathTo(start, 0);
/* 172 */           return (path != null && path.reachesTarget());
/* 173 */         }).findFirst();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canReach(PathAwareEntity entity, BlockPos target) {
/* 178 */     return (entity.getNavigation().isValidPosition(target) && entity.getPathfindingPenalty(LandPathNodeMaker.getLandNodeType((MobEntity)entity, target)) == 0.0F);
/*     */   }
/*     */   
/*     */   private void findRam(PathAwareEntity entity, LivingEntity target) {
/* 182 */     this.prepareStartTime = Optional.empty();
/* 183 */     this.ram = findRamStart(entity, target).map(start -> new Ram(start, livingEntity.getBlockPos(), livingEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Ram
/*     */   {
/*     */     private final BlockPos start;
/*     */     
/*     */     private final BlockPos end;
/*     */     final LivingEntity entity;
/*     */     
/*     */     public Ram(BlockPos start, BlockPos end, LivingEntity entity) {
/* 195 */       this.start = start;
/* 196 */       this.end = end;
/* 197 */       this.entity = entity;
/*     */     }
/*     */     
/*     */     public BlockPos getStart() {
/* 201 */       return this.start;
/*     */     }
/*     */     
/*     */     public BlockPos getEnd() {
/* 205 */       return this.end;
/*     */     }
/*     */     
/*     */     public LivingEntity getEntity() {
/* 209 */       return this.entity;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\PrepareRamTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */