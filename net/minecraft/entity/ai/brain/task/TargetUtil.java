/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.RangedWeaponItem;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TargetUtil {
/*     */   public static void lookAtAndWalkTowardsEachOther(LivingEntity first, LivingEntity second, float speed, int walkCompletionRange) {
/*  35 */     lookAtEachOther(first, second);
/*  36 */     walkTowardsEachOther(first, second, speed, walkCompletionRange);
/*     */   }
/*     */   
/*     */   public static boolean canSee(Brain<?> brain, LivingEntity target) {
/*  40 */     Optional<LivingTargetCache> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS);
/*  41 */     return (optional.isPresent() && ((LivingTargetCache)optional.get()).contains(target));
/*     */   }
/*     */   
/*     */   public static boolean canSee(Brain<?> brain, MemoryModuleType<? extends LivingEntity> memoryModuleType, EntityType<?> entityType) {
/*  45 */     return canSee(brain, memoryModuleType, entity -> (entity.getType() == entityType));
/*     */   }
/*     */   
/*     */   private static boolean canSee(Brain<?> brain, MemoryModuleType<? extends LivingEntity> memoryType, Predicate<LivingEntity> filter) {
/*  49 */     return brain.getOptionalRegisteredMemory(memoryType).filter(filter).filter(LivingEntity::isAlive).filter(target -> canSee(brain, target)).isPresent();
/*     */   }
/*     */   
/*     */   private static void lookAtEachOther(LivingEntity first, LivingEntity second) {
/*  53 */     lookAt(first, second);
/*  54 */     lookAt(second, first);
/*     */   }
/*     */   
/*     */   public static void lookAt(LivingEntity entity, LivingEntity target) {
/*  58 */     entity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)target, true));
/*     */   }
/*     */   
/*     */   private static void walkTowardsEachOther(LivingEntity first, LivingEntity second, float speed, int completionRange) {
/*  62 */     walkTowards(first, (Entity)second, speed, completionRange);
/*  63 */     walkTowards(second, (Entity)first, speed, completionRange);
/*     */   }
/*     */   
/*     */   public static void walkTowards(LivingEntity entity, Entity target, float speed, int completionRange) {
/*  67 */     walkTowards(entity, (LookTarget)new EntityLookTarget(target, true), speed, completionRange);
/*     */   }
/*     */   
/*     */   public static void walkTowards(LivingEntity entity, BlockPos target, float speed, int completionRange) {
/*  71 */     walkTowards(entity, (LookTarget)new BlockPosLookTarget(target), speed, completionRange);
/*     */   }
/*     */   
/*     */   public static void walkTowards(LivingEntity entity, LookTarget target, float speed, int completionRange) {
/*  75 */     WalkTarget walkTarget = new WalkTarget(target, speed, completionRange);
/*  76 */     entity.getBrain().remember(MemoryModuleType.LOOK_TARGET, target);
/*  77 */     entity.getBrain().remember(MemoryModuleType.WALK_TARGET, walkTarget);
/*     */   }
/*     */   
/*     */   public static void give(LivingEntity entity, ItemStack stack, Vec3d targetLocation) {
/*  81 */     Vec3d vec3d = new Vec3d(0.30000001192092896D, 0.30000001192092896D, 0.30000001192092896D);
/*  82 */     give(entity, stack, targetLocation, vec3d, 0.3F);
/*     */   }
/*     */   
/*     */   public static void give(LivingEntity entity, ItemStack stack, Vec3d targetLocation, Vec3d velocityFactor, float yOffset) {
/*  86 */     double d = entity.getEyeY() - yOffset;
/*  87 */     ItemEntity itemEntity = new ItemEntity(entity.getWorld(), entity.getX(), d, entity.getZ(), stack);
/*  88 */     itemEntity.setThrower((Entity)entity);
/*  89 */     Vec3d vec3d = targetLocation.subtract(entity.getPos());
/*  90 */     vec3d = vec3d.normalize().multiply(velocityFactor.x, velocityFactor.y, velocityFactor.z);
/*  91 */     itemEntity.setVelocity(vec3d);
/*  92 */     itemEntity.setToDefaultPickupDelay();
/*  93 */     entity.getWorld().spawnEntity((Entity)itemEntity);
/*     */   }
/*     */   
/*     */   public static ChunkSectionPos getPosClosestToOccupiedPointOfInterest(ServerWorld world, ChunkSectionPos center, int radius) {
/*  97 */     int i = world.getOccupiedPointOfInterestDistance(center);
/*     */ 
/*     */     
/* 100 */     Objects.requireNonNull(world); return ChunkSectionPos.stream(center, radius).filter(sectionPos -> (serverWorld.getOccupiedPointOfInterestDistance(sectionPos) < i)).min(Comparator.comparingInt(world::getOccupiedPointOfInterestDistance))
/* 101 */       .orElse(center);
/*     */   }
/*     */   
/*     */   public static boolean isTargetWithinAttackRange(MobEntity mob, LivingEntity target, int rangedWeaponReachReduction) {
/* 105 */     Item item = mob.getMainHandStack().getItem(); if (item instanceof RangedWeaponItem) { RangedWeaponItem rangedWeaponItem = (RangedWeaponItem)item; if (mob.canUseRangedWeapon(rangedWeaponItem)) {
/* 106 */         int i = rangedWeaponItem.getRange() - rangedWeaponReachReduction;
/* 107 */         return mob.isInRange((Entity)target, i);
/*     */       }  }
/* 109 */      return mob.isInAttackRange(target);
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
/*     */   public static boolean isNewTargetTooFar(LivingEntity source, LivingEntity target, double extraDistance) {
/* 121 */     Optional<LivingEntity> optional = source.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET);
/* 122 */     if (optional.isEmpty()) {
/* 123 */       return false;
/*     */     }
/* 125 */     double d = source.squaredDistanceTo(((LivingEntity)optional.get()).getPos());
/* 126 */     double e = source.squaredDistanceTo(target.getPos());
/* 127 */     return (e > d + extraDistance * extraDistance);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isVisibleInMemory(LivingEntity source, LivingEntity target) {
/* 132 */     Brain<?> brain = source.getBrain();
/* 133 */     if (!brain.hasMemoryModule(MemoryModuleType.VISIBLE_MOBS))
/* 134 */       return false; 
/* 135 */     return ((LivingTargetCache)brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).get()).contains(target);
/*     */   }
/*     */   
/*     */   public static LivingEntity getCloserEntity(LivingEntity source, Optional<LivingEntity> first, LivingEntity second) {
/* 139 */     return first.isEmpty() ? second : getCloserEntity(source, first.get(), second);
/*     */   }
/*     */   
/*     */   public static LivingEntity getCloserEntity(LivingEntity source, LivingEntity first, LivingEntity second) {
/* 143 */     Vec3d vec3d = first.getPos();
/* 144 */     Vec3d vec3d2 = second.getPos();
/* 145 */     return (source.squaredDistanceTo(vec3d) < source.squaredDistanceTo(vec3d2)) ? first : second;
/*     */   }
/*     */   
/*     */   public static Optional<LivingEntity> getEntity(LivingEntity entity, MemoryModuleType<UUID> uuidMemoryModule) {
/* 149 */     Optional<UUID> optional = entity.getBrain().getOptionalRegisteredMemory(uuidMemoryModule);
/*     */     
/* 151 */     return optional.map(uuid -> ((ServerWorld)livingEntity.getWorld()).getEntity(uuid)).map(target -> {
/*     */           LivingEntity livingEntity = (LivingEntity)target;
/*     */           return (target instanceof LivingEntity) ? livingEntity : null;
/*     */         }); } @Nullable
/*     */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) {
/* 156 */     Vec3d vec3d = NoPenaltyTargeting.find(entity, horizontalRange, verticalRange);
/* 157 */     int i = 0;
/*     */     
/* 159 */     while (vec3d != null && !entity.getWorld().getBlockState(BlockPos.ofFloored((Position)vec3d)).canPathfindThrough(NavigationType.WATER) && i++ < 10) {
/* 160 */       vec3d = NoPenaltyTargeting.find(entity, horizontalRange, verticalRange);
/*     */     }
/*     */     
/* 163 */     return vec3d;
/*     */   }
/*     */   
/*     */   public static boolean hasBreedTarget(LivingEntity entity) {
/* 167 */     return entity.getBrain().hasMemoryModule(MemoryModuleType.BREED_TARGET);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TargetUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */