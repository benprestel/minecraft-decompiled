/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.CompositeTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.PlayDeadTask;
/*     */ import net.minecraft.entity.ai.brain.task.PlayDeadTimerTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.SeekWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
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
/*     */ public class AxolotlBrain
/*     */ {
/*     */   private static final UniformIntProvider WALK_TOWARD_ADULT_RANGE = UniformIntProvider.create(5, 16);
/*     */   private static final float BREEDING_SPEED = 0.2F;
/*     */   private static final float ON_LAND_SPEED = 0.15F;
/*     */   private static final float IDLE_SPEED = 0.5F;
/*     */   private static final float TARGET_APPROACHING_SPEED = 0.6F;
/*     */   private static final float ADULT_FOLLOWING_SPEED = 0.6F;
/*     */   
/*     */   protected static Brain<?> create(Brain<AxolotlEntity> brain) {
/* 103 */     addCoreActivities(brain);
/* 104 */     addIdleActivities(brain);
/* 105 */     addFightActivities(brain);
/* 106 */     addPlayDeadActivities(brain);
/* 107 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 108 */     brain.setDefaultActivity(Activity.IDLE);
/* 109 */     brain.resetPossibleActivities();
/* 110 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addPlayDeadActivities(Brain<AxolotlEntity> brain) {
/* 114 */     brain.setTaskList(Activity.PLAY_DEAD, 
/*     */         
/* 116 */         ImmutableList.of(Pair.of(Integer.valueOf(0), new PlayDeadTask()), Pair.of(Integer.valueOf(1), ForgetTask.create(TargetUtil::hasBreedTarget, MemoryModuleType.PLAY_DEAD_TICKS))), 
/* 117 */         (Set)ImmutableSet.of(Pair.of(MemoryModuleType.PLAY_DEAD_TICKS, MemoryModuleState.VALUE_PRESENT)), 
/* 118 */         (Set)ImmutableSet.of(MemoryModuleType.PLAY_DEAD_TICKS));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightActivities(Brain<AxolotlEntity> brain) {
/* 126 */     brain.setTaskList(Activity.FIGHT, 0, ImmutableList.of(
/* 127 */           ForgetAttackTargetTask.create(AxolotlEntity::appreciatePlayer), 
/* 128 */           RangedApproachTask.create(AxolotlBrain::getTargetApproachingSpeed), 
/* 129 */           MeleeAttackTask.create(20), 
/* 130 */           ForgetTask.create(TargetUtil::hasBreedTarget, MemoryModuleType.ATTACK_TARGET)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addCoreActivities(Brain<AxolotlEntity> brain) {
/* 140 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new UpdateLookControlTask(45, 90), new MoveToTargetTask(), 
/* 141 */           PlayDeadTimerTask.create(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<AxolotlEntity> brain) {
/* 149 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/* 150 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 151 */           Pair.of(Integer.valueOf(1), new BreedTask(EntityType.AXOLOTL, 0.2F, 2)), 
/*     */ 
/*     */ 
/*     */           
/* 155 */           Pair.of(Integer.valueOf(2), new RandomTask((List)ImmutableList.of(
/* 156 */                 Pair.of(new TemptTask(AxolotlBrain::getTemptedSpeed), Integer.valueOf(1)), 
/* 157 */                 Pair.of(WalkTowardsEntityTask.create(WALK_TOWARD_ADULT_RANGE, AxolotlBrain::getAdultFollowingSpeed, MemoryModuleType.NEAREST_VISIBLE_ADULT, false), Integer.valueOf(1))))), 
/*     */ 
/*     */ 
/*     */           
/* 161 */           Pair.of(Integer.valueOf(3), UpdateAttackTargetTask.create(AxolotlBrain::getAttackTarget)), 
/* 162 */           Pair.of(Integer.valueOf(3), SeekWaterTask.create(6, 0.15F)), 
/* 163 */           Pair.of(Integer.valueOf(4), new CompositeTask(
/*     */ 
/*     */               
/* 166 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 167 */               (Set)ImmutableSet.of(), CompositeTask.Order.ORDERED, CompositeTask.RunMode.TRY_ALL, 
/*     */ 
/*     */               
/* 170 */               (List)ImmutableList.of(
/* 171 */                 Pair.of(StrollTask.createDynamicRadius(0.5F), Integer.valueOf(2)), 
/* 172 */                 Pair.of(StrollTask.create(0.15F, false), Integer.valueOf(2)), 
/* 173 */                 Pair.of(GoToLookTargetTask.create(AxolotlBrain::canGoToLookTarget, AxolotlBrain::getTemptedSpeed, 3), Integer.valueOf(3)), 
/* 174 */                 Pair.of(TaskTriggerer.predicate(Entity::isTouchingWater), Integer.valueOf(5)), 
/* 175 */                 Pair.of(TaskTriggerer.predicate(Entity::isOnGround), Integer.valueOf(5)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canGoToLookTarget(LivingEntity entity) {
/* 184 */     World world = entity.getWorld();
/* 185 */     Optional<LookTarget> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LOOK_TARGET);
/* 186 */     if (optional.isPresent()) {
/* 187 */       BlockPos blockPos = ((LookTarget)optional.get()).getBlockPos();
/* 188 */       return (world.isWater(blockPos) == entity.isTouchingWater());
/*     */     } 
/* 190 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void updateActivities(AxolotlEntity axolotl) {
/* 195 */     Brain<AxolotlEntity> brain = axolotl.getBrain();
/* 196 */     Activity activity = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 197 */     if (activity != Activity.PLAY_DEAD) {
/* 198 */       brain.resetPossibleActivities((List)ImmutableList.of(Activity.PLAY_DEAD, Activity.FIGHT, Activity.IDLE));
/* 199 */       if (activity == Activity.FIGHT && brain.getFirstPossibleNonCoreActivity().orElse(null) != Activity.FIGHT) {
/* 200 */         brain.remember(MemoryModuleType.HAS_HUNTING_COOLDOWN, Boolean.valueOf(true), 2400L);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getTargetApproachingSpeed(LivingEntity entity) {
/* 209 */     return entity.isTouchingWater() ? 0.6F : 0.15F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getAdultFollowingSpeed(LivingEntity entity) {
/* 216 */     return entity.isTouchingWater() ? 0.6F : 0.15F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getTemptedSpeed(LivingEntity entity) {
/* 223 */     return entity.isTouchingWater() ? 0.5F : 0.15F;
/*     */   }
/*     */   
/*     */   private static Optional<? extends LivingEntity> getAttackTarget(ServerWorld world, AxolotlEntity axolotl) {
/* 227 */     return TargetUtil.hasBreedTarget((LivingEntity)axolotl) ? Optional.empty() : axolotl.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE);
/*     */   }
/*     */   
/*     */   public static Predicate<ItemStack> getTemptItemPredicate() {
/* 231 */     return stack -> stack.isIn(ItemTags.AXOLOTL_FOOD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AxolotlBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */