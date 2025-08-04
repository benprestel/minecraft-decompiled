/*     */ package net.minecraft.entity.passive;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.CompositeTask;
/*     */ import net.minecraft.entity.ai.brain.task.CroakTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LayFrogSpawnTask;
/*     */ import net.minecraft.entity.ai.brain.task.LongJumpTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsLandTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsWaterTask;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathContext;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class FrogBrain {
/*     */   private static final float FLEE_SPEED = 2.0F;
/*     */   private static final float field_37471 = 1.0F;
/*     */   private static final float field_37472 = 1.0F;
/*     */   private static final float field_37473 = 0.75F;
/*     */   private static final UniformIntProvider LONG_JUMP_COOLDOWN_RANGE = UniformIntProvider.create(100, 140);
/*     */   private static final int field_37475 = 2;
/*     */   private static final int field_37476 = 4;
/*     */   private static final float field_49092 = 3.5714288F;
/*     */   private static final float TEMPT_SPEED = 1.25F;
/*     */   
/*     */   protected static void coolDownLongJump(FrogEntity frog, Random random) {
/*  64 */     frog.getBrain().remember(MemoryModuleType.LONG_JUMP_COOLING_DOWN, Integer.valueOf(LONG_JUMP_COOLDOWN_RANGE.get(random)));
/*     */   }
/*     */   
/*     */   protected static Brain<?> create(Brain<FrogEntity> brain) {
/*  68 */     addCoreActivities(brain);
/*  69 */     addIdleActivities(brain);
/*  70 */     addSwimActivities(brain);
/*  71 */     addLaySpawnActivities(brain);
/*  72 */     addTongueActivities(brain);
/*  73 */     addLongJumpActivities(brain);
/*  74 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  75 */     brain.setDefaultActivity(Activity.IDLE);
/*  76 */     brain.resetPossibleActivities();
/*  77 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreActivities(Brain<FrogEntity> brain) {
/*  81 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new FleeTask(2.0F), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS), new TickCooldownTask(MemoryModuleType.LONG_JUMP_COOLING_DOWN)));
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
/*     */   private static void addIdleActivities(Brain<FrogEntity> brain) {
/*  95 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*     */ 
/*     */           
/*  98 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/*  99 */           Pair.of(Integer.valueOf(0), new BreedTask(EntityType.FROG)), 
/* 100 */           Pair.of(Integer.valueOf(1), new TemptTask(frog -> Float.valueOf(1.25F))), 
/*     */ 
/*     */ 
/*     */           
/* 104 */           Pair.of(Integer.valueOf(2), UpdateAttackTargetTask.create((world, frog) -> isNotBreeding(frog), (world, frog) -> frog.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE))), 
/*     */ 
/*     */           
/* 107 */           Pair.of(Integer.valueOf(3), WalkTowardsLandTask.create(6, 1.0F)), 
/* 108 */           Pair.of(Integer.valueOf(4), new RandomTask(
/*     */ 
/*     */               
/* 111 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 112 */               (List)ImmutableList.of(
/* 113 */                 Pair.of(StrollTask.create(1.0F), Integer.valueOf(1)), 
/* 114 */                 Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(1)), 
/* 115 */                 Pair.of(new CroakTask(), Integer.valueOf(3)), 
/* 116 */                 Pair.of(TaskTriggerer.predicate(Entity::isOnGround), Integer.valueOf(2)))))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 121 */         (Set)ImmutableSet.of(
/* 122 */           Pair.of(MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_ABSENT), Pair.of(MemoryModuleType.IS_IN_WATER, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addSwimActivities(Brain<FrogEntity> brain) {
/* 128 */     brain.setTaskList(Activity.SWIM, ImmutableList.of(
/*     */ 
/*     */           
/* 131 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 132 */           Pair.of(Integer.valueOf(1), new TemptTask(frog -> Float.valueOf(1.25F))), 
/*     */ 
/*     */ 
/*     */           
/* 136 */           Pair.of(Integer.valueOf(2), UpdateAttackTargetTask.create((world, frog) -> isNotBreeding(frog), (world, frog) -> frog.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE))), 
/*     */ 
/*     */           
/* 139 */           Pair.of(Integer.valueOf(3), WalkTowardsLandTask.create(8, 1.5F)), 
/* 140 */           Pair.of(Integer.valueOf(5), new CompositeTask(
/*     */ 
/*     */               
/* 143 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 144 */               (Set)ImmutableSet.of(), CompositeTask.Order.ORDERED, CompositeTask.RunMode.TRY_ALL, 
/*     */ 
/*     */               
/* 147 */               (List)ImmutableList.of(
/* 148 */                 Pair.of(StrollTask.createDynamicRadius(0.75F), Integer.valueOf(1)), 
/* 149 */                 Pair.of(StrollTask.create(1.0F, true), Integer.valueOf(1)), 
/* 150 */                 Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(1)), 
/* 151 */                 Pair.of(TaskTriggerer.predicate(Entity::isTouchingWater), Integer.valueOf(5)))))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 156 */         (Set)ImmutableSet.of(
/* 157 */           Pair.of(MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_ABSENT), Pair.of(MemoryModuleType.IS_IN_WATER, MemoryModuleState.VALUE_PRESENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addLaySpawnActivities(Brain<FrogEntity> brain) {
/* 163 */     brain.setTaskList(Activity.LAY_SPAWN, ImmutableList.of(
/*     */ 
/*     */           
/* 166 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/*     */ 
/*     */ 
/*     */           
/* 170 */           Pair.of(Integer.valueOf(1), UpdateAttackTargetTask.create((world, frog) -> isNotBreeding(frog), (world, frog) -> frog.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE))), 
/*     */ 
/*     */           
/* 173 */           Pair.of(Integer.valueOf(2), WalkTowardsWaterTask.create(8, 1.0F)), 
/* 174 */           Pair.of(Integer.valueOf(3), LayFrogSpawnTask.create(Blocks.FROGSPAWN)), 
/* 175 */           Pair.of(Integer.valueOf(4), new RandomTask(
/*     */ 
/*     */               
/* 178 */               (List)ImmutableList.of(
/* 179 */                 Pair.of(StrollTask.create(1.0F), Integer.valueOf(2)), 
/* 180 */                 Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(1)), 
/* 181 */                 Pair.of(new CroakTask(), Integer.valueOf(2)), 
/* 182 */                 Pair.of(TaskTriggerer.predicate(Entity::isOnGround), Integer.valueOf(1)))))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 187 */         (Set)ImmutableSet.of(
/* 188 */           Pair.of(MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_ABSENT), Pair.of(MemoryModuleType.IS_PREGNANT, MemoryModuleState.VALUE_PRESENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addLongJumpActivities(Brain<FrogEntity> brain) {
/* 194 */     brain.setTaskList(Activity.LONG_JUMP, ImmutableList.of(
/*     */ 
/*     */           
/* 197 */           Pair.of(Integer.valueOf(0), new LeapingChargeTask(LONG_JUMP_COOLDOWN_RANGE, SoundEvents.ENTITY_FROG_STEP)), 
/*     */           
/* 199 */           Pair.of(Integer.valueOf(1), new BiasedLongJumpTask(LONG_JUMP_COOLDOWN_RANGE, 2, 4, 3.5714288F, frog -> SoundEvents.ENTITY_FROG_LONG_JUMP, BlockTags.FROG_PREFER_JUMP_TO, 0.5F, FrogBrain::shouldJumpTo))), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 205 */         (Set)ImmutableSet.of(
/* 206 */           Pair.of(MemoryModuleType.TEMPTING_PLAYER, MemoryModuleState.VALUE_ABSENT), 
/* 207 */           Pair.of(MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 208 */           Pair.of(MemoryModuleType.LONG_JUMP_COOLING_DOWN, MemoryModuleState.VALUE_ABSENT), 
/* 209 */           Pair.of(MemoryModuleType.IS_IN_WATER, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addTongueActivities(Brain<FrogEntity> brain) {
/* 218 */     brain.setTaskList(Activity.TONGUE, 0, ImmutableList.of(ForgetAttackTargetTask.create(), new FrogEatEntityTask(SoundEvents.ENTITY_FROG_TONGUE, SoundEvents.ENTITY_FROG_EAT)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <E extends MobEntity> boolean shouldJumpTo(E frog, BlockPos pos) {
/* 224 */     World world = frog.getWorld();
/* 225 */     BlockPos blockPos = pos.down();
/* 226 */     if (!world.getFluidState(pos).isEmpty() || !world.getFluidState(blockPos).isEmpty() || !world.getFluidState(pos.up()).isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       return false; }  BlockState blockState = world.getBlockState(pos); BlockState blockState2 = world.getBlockState(blockPos); if (blockState.isIn(BlockTags.FROG_PREFER_JUMP_TO) || blockState2.isIn(BlockTags.FROG_PREFER_JUMP_TO))
/*     */       return true;  PathContext pathContext = new PathContext((CollisionView)frog.getWorld(), (MobEntity)frog); PathNodeType pathNodeType = LandPathNodeMaker.getLandNodeType(pathContext, pos.mutableCopy());
/*     */     PathNodeType pathNodeType2 = LandPathNodeMaker.getLandNodeType(pathContext, blockPos.mutableCopy());
/*     */     if (pathNodeType == PathNodeType.TRAPDOOR || (blockState.isAir() && pathNodeType2 == PathNodeType.TRAPDOOR))
/*     */       return true; 
/* 245 */     return LongJumpTask.shouldJumpTo((MobEntity)frog, pos); } private static boolean isNotBreeding(FrogEntity frog) { return !TargetUtil.hasBreedTarget((LivingEntity)frog); }
/*     */ 
/*     */   
/*     */   public static void updateActivities(FrogEntity frog) {
/* 249 */     frog.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.TONGUE, Activity.LAY_SPAWN, Activity.LONG_JUMP, Activity.SWIM, Activity.IDLE));
/*     */   }
/*     */   
/*     */   public static Predicate<ItemStack> getTemptItemPredicate() {
/* 253 */     return stack -> stack.isIn(ItemTags.FROG_FOOD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FrogBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */