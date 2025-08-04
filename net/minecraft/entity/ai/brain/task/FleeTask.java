/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.NoPenaltySolidTargeting;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.BlockView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FleeTask<E extends PathAwareEntity>
/*     */   extends MultiTickTask<E>
/*     */ {
/*     */   private static final int MIN_RUN_TIME = 100;
/*     */   private static final int MAX_RUN_TIME = 120;
/*     */   private static final int HORIZONTAL_RANGE = 5;
/*     */   
/*     */   public FleeTask(float speed) {
/*  36 */     this(speed, entity -> DamageTypeTags.PANIC_CAUSES, entity -> FuzzyTargeting.find(entity, 5, 4));
/*     */   }
/*     */   private static final int VERTICAL_RANGE = 4; private final float speed;
/*     */   private final Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes;
/*     */   private final Function<E, Vec3d> pathFinder;
/*     */   
/*     */   public FleeTask(float speed, int startHeight) {
/*  43 */     this(speed, entity -> DamageTypeTags.PANIC_CAUSES, entity -> NoPenaltySolidTargeting.find(entity, 5, 4, i, (entity.getRotationVec(0.0F)).x, (entity.getRotationVec(0.0F)).z, 1.5707963705062866D));
/*     */   }
/*     */ 
/*     */   
/*     */   public FleeTask(float speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes) {
/*  48 */     this(speed, entityToDangerousDamageTypes, entity -> FuzzyTargeting.find(entity, 5, 4));
/*     */   }
/*     */   
/*     */   public FleeTask(float speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes, Function<E, Vec3d> pathFinder) {
/*  52 */     super(Map.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.REGISTERED, MemoryModuleType.HURT_BY, MemoryModuleState.REGISTERED), 100, 120);
/*  53 */     this.speed = speed;
/*  54 */     this.entityToDangerousDamageTypes = entityToDangerousDamageTypes;
/*  55 */     this.pathFinder = pathFinder;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, E pathAwareEntity) {
/*  61 */     return (((Boolean)pathAwareEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.HURT_BY).map(hurtBy -> Boolean.valueOf(hurtBy.isIn(this.entityToDangerousDamageTypes.apply(pathAwareEntity)))).orElse(Boolean.valueOf(false))).booleanValue() || pathAwareEntity
/*     */       
/*  63 */       .getBrain().hasMemoryModule(MemoryModuleType.IS_PANICKING));
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
/*  67 */     return true;
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, E pathAwareEntity, long l) {
/*  71 */     pathAwareEntity.getBrain().remember(MemoryModuleType.IS_PANICKING, Boolean.valueOf(true));
/*  72 */     pathAwareEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/*  73 */     pathAwareEntity.getNavigation().stop();
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
/*  77 */     Brain<?> brain = pathAwareEntity.getBrain();
/*  78 */     brain.forget(MemoryModuleType.IS_PANICKING);
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, E pathAwareEntity, long l) {
/*  82 */     if (pathAwareEntity.getNavigation().isIdle()) {
/*  83 */       Vec3d vec3d = findTarget(pathAwareEntity, serverWorld);
/*  84 */       if (vec3d != null) {
/*  85 */         pathAwareEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(vec3d, this.speed, 0));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Vec3d findTarget(E entity, ServerWorld world) {
/*  92 */     if (entity.isOnFire()) {
/*  93 */       Optional<Vec3d> optional = findClosestWater((BlockView)world, (Entity)entity).map(Vec3d::ofBottomCenter);
/*  94 */       if (optional.isPresent()) {
/*  95 */         return optional.get();
/*     */       }
/*     */     } 
/*     */     
/*  99 */     return this.pathFinder.apply(entity);
/*     */   }
/*     */   private Optional<BlockPos> findClosestWater(BlockView world, Entity entity) {
/*     */     Predicate<BlockPos> predicate;
/* 103 */     BlockPos blockPos = entity.getBlockPos();
/* 104 */     if (!world.getBlockState(blockPos).getCollisionShape(world, blockPos).isEmpty()) {
/* 105 */       return Optional.empty();
/*     */     }
/*     */     
/* 108 */     if (MathHelper.ceil(entity.getWidth()) == 2) {
/* 109 */       predicate = (pos -> BlockPos.streamSouthEastSquare(pos).allMatch(()));
/*     */     } else {
/* 111 */       predicate = (pos -> blockView.getFluidState(pos).isIn(FluidTags.WATER));
/*     */     } 
/*     */     
/* 114 */     return BlockPos.findClosest(blockPos, 5, 1, predicate);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FleeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */