/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.BreezeEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.LongJumpUtil;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BreezeJumpTask
/*     */   extends MultiTickTask<BreezeEntity> {
/*     */   private static final int REQUIRED_SPACE_ABOVE = 4;
/*     */   private static final int JUMP_COOLDOWN_EXPIRY = 10;
/*     */   
/*     */   @VisibleForTesting
/*     */   public BreezeJumpTask() {
/*  47 */     super(Map.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.BREEZE_JUMP_COOLDOWN, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_JUMP_INHALING, MemoryModuleState.REGISTERED, MemoryModuleType.BREEZE_JUMP_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.BREEZE_SHOOT, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_LEAVING_WATER, MemoryModuleState.REGISTERED), 200);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int JUMP_COOLDOWN_EXPIRY_WHEN_HURT = 2;
/*     */ 
/*     */   
/*     */   private static final int JUMP_INHALING_EXPIRY = Math.round(10.0F);
/*     */   
/*     */   private static final float field_52499 = 24.0F;
/*     */   
/*     */   private static final float MAX_JUMP_VELOCITY = 1.4F;
/*     */   
/*     */   private static final float FOLLOW_RANGE_MULTIPLIER_FOR_VELOCITY = 0.058333334F;
/*     */   
/*     */   private static final ObjectArrayList<Integer> POSSIBLE_JUMP_ANGLES = new ObjectArrayList(Lists.newArrayList((Object[])new Integer[] { Integer.valueOf(40), Integer.valueOf(55), Integer.valueOf(60), Integer.valueOf(75), Integer.valueOf(80) }));
/*     */ 
/*     */   
/*     */   public static boolean shouldJump(ServerWorld world, BreezeEntity breeze) {
/*  67 */     if (!breeze.isOnGround() && !breeze.isTouchingWater())
/*  68 */       return false; 
/*  69 */     if (StayAboveWaterTask.isUnderwater(breeze))
/*  70 */       return false; 
/*  71 */     if (breeze.getBrain().isMemoryInState(MemoryModuleType.BREEZE_JUMP_TARGET, MemoryModuleState.VALUE_PRESENT)) {
/*  72 */       return true;
/*     */     }
/*  74 */     LivingEntity livingEntity = breeze.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
/*  75 */     if (livingEntity == null)
/*  76 */       return false; 
/*  77 */     if (isTargetOutOfRange(breeze, livingEntity)) {
/*  78 */       breeze.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/*  79 */       return false;
/*  80 */     }  if (isTargetTooClose(breeze, livingEntity))
/*  81 */       return false; 
/*  82 */     if (!hasRoomToJump(world, breeze)) {
/*  83 */       return false;
/*     */     }
/*  85 */     BlockPos blockPos = getPosToJumpTo((LivingEntity)breeze, BreezeMovementUtil.getRandomPosBehindTarget(livingEntity, breeze.getRandom()));
/*  86 */     if (blockPos == null) {
/*  87 */       return false;
/*     */     }
/*  89 */     BlockState blockState = world.getBlockState(blockPos.down());
/*  90 */     if (breeze.getType().isInvalidSpawn(blockState))
/*  91 */       return false; 
/*  92 */     if (!BreezeMovementUtil.canMoveTo(breeze, blockPos.toCenterPos()) && !BreezeMovementUtil.canMoveTo(breeze, blockPos.up(4).toCenterPos())) {
/*  93 */       return false;
/*     */     }
/*  95 */     breeze.getBrain().remember(MemoryModuleType.BREEZE_JUMP_TARGET, blockPos);
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, BreezeEntity breezeEntity) {
/* 104 */     return shouldJump(serverWorld, breezeEntity);
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 108 */     return (breezeEntity.getPose() != EntityPose.STANDING && !breezeEntity.getBrain().hasMemoryModule(MemoryModuleType.BREEZE_JUMP_COOLDOWN));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 112 */     if (breezeEntity.getBrain().isMemoryInState(MemoryModuleType.BREEZE_JUMP_INHALING, MemoryModuleState.VALUE_ABSENT)) {
/* 113 */       breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_JUMP_INHALING, Unit.INSTANCE, JUMP_INHALING_EXPIRY);
/*     */     }
/*     */     
/* 116 */     breezeEntity.setPose(EntityPose.INHALING);
/* 117 */     serverWorld.playSoundFromEntity(null, (Entity)breezeEntity, SoundEvents.ENTITY_BREEZE_CHARGE, SoundCategory.HOSTILE, 1.0F, 1.0F);
/* 118 */     breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREEZE_JUMP_TARGET)
/*     */       
/* 120 */       .ifPresent(jumpTarget -> breezeEntity.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES, jumpTarget.toCenterPos()));
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 124 */     boolean bl = breezeEntity.isTouchingWater();
/* 125 */     if (!bl && breezeEntity.getBrain().isMemoryInState(MemoryModuleType.BREEZE_LEAVING_WATER, MemoryModuleState.VALUE_PRESENT)) {
/* 126 */       breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_LEAVING_WATER);
/*     */     }
/*     */     
/* 129 */     if (shouldStopInhalingPose(breezeEntity)) {
/*     */ 
/*     */ 
/*     */       
/* 133 */       Vec3d vec3d = breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREEZE_JUMP_TARGET).flatMap(jumpTarget -> getJumpingVelocity(breezeEntity, breezeEntity.getRandom(), Vec3d.ofBottomCenter((Vec3i)jumpTarget))).orElse(null);
/* 134 */       if (vec3d == null) {
/* 135 */         breezeEntity.setPose(EntityPose.STANDING);
/*     */         
/*     */         return;
/*     */       } 
/* 139 */       if (bl) {
/* 140 */         breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_LEAVING_WATER, Unit.INSTANCE);
/*     */       }
/*     */       
/* 143 */       breezeEntity.playSound(SoundEvents.ENTITY_BREEZE_JUMP, 1.0F, 1.0F);
/* 144 */       breezeEntity.setPose(EntityPose.LONG_JUMPING);
/* 145 */       breezeEntity.setYaw(breezeEntity.bodyYaw);
/* 146 */       breezeEntity.setNoDrag(true);
/* 147 */       breezeEntity.setVelocity(vec3d);
/* 148 */     } else if (shouldStopLongJumpingPose(breezeEntity)) {
/* 149 */       breezeEntity.playSound(SoundEvents.ENTITY_BREEZE_LAND, 1.0F, 1.0F);
/* 150 */       breezeEntity.setPose(EntityPose.STANDING);
/* 151 */       breezeEntity.setNoDrag(false);
/* 152 */       boolean bl2 = breezeEntity.getBrain().hasMemoryModule(MemoryModuleType.HURT_BY);
/* 153 */       breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_JUMP_COOLDOWN, Unit.INSTANCE, bl2 ? 2L : 10L);
/* 154 */       breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_SHOOT, Unit.INSTANCE, 100L);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 159 */     if (breezeEntity.getPose() == EntityPose.LONG_JUMPING || breezeEntity.getPose() == EntityPose.INHALING) {
/* 160 */       breezeEntity.setPose(EntityPose.STANDING);
/*     */     }
/*     */     
/* 163 */     breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_JUMP_TARGET);
/* 164 */     breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_JUMP_INHALING);
/* 165 */     breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_LEAVING_WATER);
/*     */   }
/*     */   
/*     */   private static boolean shouldStopInhalingPose(BreezeEntity breeze) {
/* 169 */     return (breeze.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREEZE_JUMP_INHALING).isEmpty() && breeze.getPose() == EntityPose.INHALING);
/*     */   }
/*     */   
/*     */   private static boolean shouldStopLongJumpingPose(BreezeEntity breeze) {
/* 173 */     boolean bl = (breeze.getPose() == EntityPose.LONG_JUMPING);
/* 174 */     boolean bl2 = breeze.isOnGround();
/* 175 */     boolean bl3 = (breeze.isTouchingWater() && breeze.getBrain().isMemoryInState(MemoryModuleType.BREEZE_LEAVING_WATER, MemoryModuleState.VALUE_ABSENT));
/* 176 */     return (bl && (bl2 || bl3));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos getPosToJumpTo(LivingEntity breeze, Vec3d pos) {
/* 182 */     RaycastContext raycastContext = new RaycastContext(pos, pos.offset(Direction.DOWN, 10.0D), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)breeze);
/*     */     
/* 184 */     BlockHitResult blockHitResult1 = breeze.getWorld().raycast(raycastContext);
/* 185 */     if (blockHitResult1.getType() == HitResult.Type.BLOCK) {
/* 186 */       return BlockPos.ofFloored((Position)blockHitResult1.getPos()).up();
/*     */     }
/*     */     
/* 189 */     RaycastContext raycastContext2 = new RaycastContext(pos, pos.offset(Direction.UP, 10.0D), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)breeze);
/*     */     
/* 191 */     BlockHitResult blockHitResult2 = breeze.getWorld().raycast(raycastContext2);
/* 192 */     return (blockHitResult2.getType() == HitResult.Type.BLOCK) ? BlockPos.ofFloored((Position)blockHitResult2.getPos()).up() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isTargetOutOfRange(BreezeEntity breeze, LivingEntity target) {
/* 197 */     return !target.isInRange((Entity)breeze, breeze.getAttributeValue(EntityAttributes.FOLLOW_RANGE));
/*     */   }
/*     */   
/*     */   private static boolean isTargetTooClose(BreezeEntity breeze, LivingEntity target) {
/* 201 */     return (target.distanceTo((Entity)breeze) - 4.0F <= 0.0F);
/*     */   }
/*     */   
/*     */   private static boolean hasRoomToJump(ServerWorld world, BreezeEntity breeze) {
/* 205 */     BlockPos blockPos = breeze.getBlockPos();
/* 206 */     if (world.getBlockState(blockPos).isOf(Blocks.HONEY_BLOCK)) {
/* 207 */       return false;
/*     */     }
/* 209 */     for (int i = 1; i <= 4; i++) {
/* 210 */       BlockPos blockPos2 = blockPos.offset(Direction.UP, i);
/* 211 */       if (!world.getBlockState(blockPos2).isAir() && !world.getFluidState(blockPos2).isIn(FluidTags.WATER)) {
/* 212 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 216 */     return true;
/*     */   }
/*     */   private static Optional<Vec3d> getJumpingVelocity(BreezeEntity breeze, Random random, Vec3d jumpTarget) {
/*     */     List<Integer> list;
/*     */     Iterator<Integer> iterator;
/* 221 */     for (list = Util.copyShuffled(POSSIBLE_JUMP_ANGLES, random), iterator = list.iterator(); iterator.hasNext(); ) { int i = ((Integer)iterator.next()).intValue();
/* 222 */       float f = 0.058333334F * (float)breeze.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/* 223 */       Optional<Vec3d> optional = LongJumpUtil.getJumpingVelocity((MobEntity)breeze, jumpTarget, f, i, false);
/* 224 */       if (optional.isPresent()) {
/* 225 */         if (breeze.hasStatusEffect(StatusEffects.JUMP_BOOST)) {
/* 226 */           double d = (((Vec3d)optional.get()).normalize()).y * breeze.getJumpBoostVelocityModifier();
/* 227 */           return optional.map(vec3d -> vec3d.add(0.0D, d, 0.0D));
/*     */         } 
/*     */         
/* 230 */         return optional;
/*     */       }  }
/*     */ 
/*     */     
/* 234 */     return Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreezeJumpTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */