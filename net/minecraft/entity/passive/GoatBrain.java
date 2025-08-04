/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LeapingChargeTask;
/*     */ import net.minecraft.entity.ai.brain.task.LongJumpTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.PrepareRamTask;
/*     */ import net.minecraft.entity.ai.brain.task.RamImpactTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.GameRules;
/*     */ 
/*     */ public class GoatBrain {
/*     */   public static final int PREPARE_RAM_DURATION = 20;
/*     */   public static final int MAX_RAM_TARGET_DISTANCE = 7;
/*     */   private static final UniformIntProvider WALKING_SPEED = UniformIntProvider.create(5, 16);
/*     */   private static final float FOLLOWING_TARGET_WALK_SPEED = 1.0F;
/*     */   private static final float TEMPTED_WALK_SPEED = 1.25F;
/*     */   private static final float FOLLOW_ADULT_WALK_SPEED = 1.25F;
/*     */   private static final float NORMAL_WALK_SPEED = 2.0F;
/*     */   private static final float PREPARING_RAM_WALK_SPEED = 1.25F;
/*     */   private static final UniformIntProvider LONG_JUMP_COOLDOWN_RANGE = UniformIntProvider.create(600, 1200);
/*     */   public static final int LONG_JUMP_VERTICAL_RANGE = 5;
/*     */   public static final int LONG_JUMP_HORIZONTAL_RANGE = 5;
/*     */   public static final float field_49093 = 3.5714288F;
/*     */   private static final UniformIntProvider RAM_COOLDOWN_RANGE = UniformIntProvider.create(600, 6000);
/*     */   private static final UniformIntProvider SCREAMING_RAM_COOLDOWN_RANGE = UniformIntProvider.create(100, 300);
/*     */   private static final TargetPredicate RAM_TARGET_PREDICATE;
/*     */   private static final float RAM_SPEED = 3.0F;
/*     */   public static final int MIN_RAM_TARGET_DISTANCE = 4;
/*     */   public static final float ADULT_RAM_STRENGTH_MULTIPLIER = 2.5F;
/*     */   public static final float BABY_RAM_STRENGTH_MULTIPLIER = 1.0F;
/*     */   
/*     */   protected static void resetLongJumpCooldown(GoatEntity goat, Random random) {
/*  64 */     goat.getBrain().remember(MemoryModuleType.LONG_JUMP_COOLING_DOWN, Integer.valueOf(LONG_JUMP_COOLDOWN_RANGE.get(random)));
/*  65 */     goat.getBrain().remember(MemoryModuleType.RAM_COOLDOWN_TICKS, Integer.valueOf(RAM_COOLDOWN_RANGE.get(random)));
/*     */   }
/*     */   
/*     */   protected static Brain<?> create(Brain<GoatEntity> brain) {
/*  69 */     addCoreActivities(brain);
/*  70 */     addIdleActivities(brain);
/*  71 */     addLongJumpActivities(brain);
/*  72 */     addRamActivities(brain);
/*  73 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  74 */     brain.setDefaultActivity(Activity.IDLE);
/*  75 */     brain.resetPossibleActivities();
/*  76 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreActivities(Brain<GoatEntity> brain) {
/*  80 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new FleeTask(2.0F), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS), new TickCooldownTask(MemoryModuleType.LONG_JUMP_COOLING_DOWN), new TickCooldownTask(MemoryModuleType.RAM_COOLDOWN_TICKS)));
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
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<GoatEntity> brain) {
/*  96 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*     */ 
/*     */           
/*  99 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 100 */           Pair.of(Integer.valueOf(0), new BreedTask(EntityType.GOAT)), 
/* 101 */           Pair.of(Integer.valueOf(1), new TemptTask(goat -> Float.valueOf(1.25F))), 
/* 102 */           Pair.of(Integer.valueOf(2), WalkTowardsEntityTask.createNearestVisibleAdult(WALKING_SPEED, 1.25F)), 
/*     */ 
/*     */           
/* 105 */           Pair.of(Integer.valueOf(3), new RandomTask((List)ImmutableList.of(Pair.of(StrollTask.create(1.0F), Integer.valueOf(2)), Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1)))))), 
/*     */ 
/*     */         
/* 108 */         (Set)ImmutableSet.of(
/* 109 */           Pair.of(MemoryModuleType.RAM_TARGET, MemoryModuleState.VALUE_ABSENT), Pair.of(MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addLongJumpActivities(Brain<GoatEntity> brain) {
/* 115 */     brain.setTaskList(Activity.LONG_JUMP, ImmutableList.of(
/*     */ 
/*     */           
/* 118 */           Pair.of(Integer.valueOf(0), new LeapingChargeTask(LONG_JUMP_COOLDOWN_RANGE, SoundEvents.ENTITY_GOAT_STEP)), 
/*     */           
/* 120 */           Pair.of(Integer.valueOf(1), new LongJumpTask(LONG_JUMP_COOLDOWN_RANGE, 5, 5, 3.5714288F, goat -> goat.isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_LONG_JUMP : SoundEvents.ENTITY_GOAT_LONG_JUMP))), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 126 */         (Set)ImmutableSet.of(
/* 127 */           Pair.of(MemoryModuleType.TEMPTING_PLAYER, MemoryModuleState.VALUE_ABSENT), 
/* 128 */           Pair.of(MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 129 */           Pair.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 130 */           Pair.of(MemoryModuleType.LONG_JUMP_COOLING_DOWN, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addRamActivities(Brain<GoatEntity> brain) {
/* 136 */     brain.setTaskList(Activity.RAM, ImmutableList.of(
/*     */ 
/*     */ 
/*     */           
/* 140 */           Pair.of(Integer.valueOf(0), new RamImpactTask(goat -> goat.isScreaming() ? SCREAMING_RAM_COOLDOWN_RANGE : RAM_COOLDOWN_RANGE, RAM_TARGET_PREDICATE, 3.0F, goat -> goat.isBaby() ? 1.0D : 2.5D, goat -> goat.isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_RAM_IMPACT : SoundEvents.ENTITY_GOAT_RAM_IMPACT, goat -> SoundEvents.ENTITY_GOAT_HORN_BREAK)), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 151 */           Pair.of(Integer.valueOf(1), new PrepareRamTask(goat -> goat.isScreaming() ? SCREAMING_RAM_COOLDOWN_RANGE.getMin() : RAM_COOLDOWN_RANGE.getMin(), 4, 7, 1.25F, RAM_TARGET_PREDICATE, 20, goat -> goat.isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_PREPARE_RAM : SoundEvents.ENTITY_GOAT_PREPARE_RAM))), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 163 */         (Set)ImmutableSet.of(
/* 164 */           Pair.of(MemoryModuleType.TEMPTING_PLAYER, MemoryModuleState.VALUE_ABSENT), 
/* 165 */           Pair.of(MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 166 */           Pair.of(MemoryModuleType.RAM_COOLDOWN_TICKS, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateActivities(GoatEntity goat) {
/* 172 */     goat.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.RAM, Activity.LONG_JUMP, Activity.IDLE));
/*     */   }
/*     */   
/*     */   public static Predicate<ItemStack> getTemptItemPredicate() {
/* 176 */     return stack -> stack.isIn(ItemTags.GOAT_FOOD);
/*     */   }
/*     */   
/*     */   static {
/*     */     RAM_TARGET_PREDICATE = TargetPredicate.createAttackable().setPredicate((target, world) -> (!target.getType().equals(EntityType.GOAT) && (world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) || !target.getType().equals(EntityType.ARMOR_STAND)) && world.getWorldBorder().contains(target.getBoundingBox())));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\GoatBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */