/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.task.FindEntityTask;
/*     */ import net.minecraft.entity.ai.brain.task.FindInteractionTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAngryAtTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoAroundTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToPosTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.OpenDoorsTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PiglinBruteBrain
/*     */ {
/*     */   private static final int ANGRY_AT_EXPIRY = 600;
/*     */   private static final int MELEE_ATTACK_COOLDOWN = 20;
/*     */   private static final double field_30591 = 0.0125D;
/*     */   private static final int field_30592 = 8;
/*     */   
/*     */   protected static Brain<?> create(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) {
/*  45 */     addCoreActivities(piglinBrute, brain);
/*  46 */     addIdleActivities(piglinBrute, brain);
/*  47 */     addFightActivities(piglinBrute, brain);
/*  48 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  49 */     brain.setDefaultActivity(Activity.IDLE);
/*  50 */     brain.resetPossibleActivities();
/*  51 */     return brain;
/*     */   }
/*     */   private static final int field_30593 = 8; private static final float field_30595 = 0.6F; private static final int field_30596 = 2; private static final int field_30597 = 100; private static final int field_30598 = 5;
/*     */   protected static void setCurrentPosAsHome(PiglinBruteEntity piglinBrute) {
/*  55 */     GlobalPos globalPos = GlobalPos.create(piglinBrute.getWorld().getRegistryKey(), piglinBrute.getBlockPos());
/*  56 */     piglinBrute.getBrain().remember(MemoryModuleType.HOME, globalPos);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addCoreActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) {
/*  61 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new UpdateLookControlTask(45, 90), new MoveToTargetTask(), OpenDoorsTask.create(), ForgetAngryAtTargetTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) {
/*  69 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/*  70 */           UpdateAttackTargetTask.create(PiglinBruteBrain::getTarget), 
/*  71 */           getFollowTasks(), 
/*  72 */           getIdleTasks(), 
/*  73 */           FindInteractionTargetTask.create(EntityType.PLAYER, 4)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightActivities(PiglinBruteEntity piglinBrute, Brain<PiglinBruteEntity> brain) {
/*  82 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(
/*  83 */           ForgetAttackTargetTask.create((world, target) -> !isTarget(world, piglinBruteEntity, target)), RangedApproachTask.create(1.0F), MeleeAttackTask.create(20)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static RandomTask<PiglinBruteEntity> getFollowTasks() {
/*  91 */     return new RandomTask((List)ImmutableList.of(
/*  92 */           Pair.of(LookAtMobTask.create(EntityType.PLAYER, 8.0F), Integer.valueOf(1)), 
/*  93 */           Pair.of(LookAtMobTask.create(EntityType.PIGLIN, 8.0F), Integer.valueOf(1)), 
/*  94 */           Pair.of(LookAtMobTask.create(EntityType.PIGLIN_BRUTE, 8.0F), Integer.valueOf(1)), 
/*  95 */           Pair.of(LookAtMobTask.create(8.0F), Integer.valueOf(1)), 
/*  96 */           Pair.of(new WaitTask(30, 60), Integer.valueOf(1))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static RandomTask<PiglinBruteEntity> getIdleTasks() {
/* 103 */     return new RandomTask((List)ImmutableList.of(
/* 104 */           Pair.of(StrollTask.create(0.6F), Integer.valueOf(2)), 
/* 105 */           Pair.of(FindEntityTask.create(EntityType.PIGLIN, 8, MemoryModuleType.INTERACTION_TARGET, 0.6F, 2), Integer.valueOf(2)), 
/* 106 */           Pair.of(FindEntityTask.create(EntityType.PIGLIN_BRUTE, 8, MemoryModuleType.INTERACTION_TARGET, 0.6F, 2), Integer.valueOf(2)), 
/* 107 */           Pair.of(GoToPosTask.create(MemoryModuleType.HOME, 0.6F, 2, 100), Integer.valueOf(2)), 
/* 108 */           Pair.of(GoAroundTask.create(MemoryModuleType.HOME, 0.6F, 5), Integer.valueOf(2)), 
/* 109 */           Pair.of(new WaitTask(30, 60), Integer.valueOf(1))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void tick(PiglinBruteEntity piglinBrute) {
/* 115 */     Brain<PiglinBruteEntity> brain = piglinBrute.getBrain();
/* 116 */     Activity activity = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 117 */     brain.resetPossibleActivities((List)ImmutableList.of(Activity.FIGHT, Activity.IDLE));
/* 118 */     Activity activity2 = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 119 */     if (activity != activity2) {
/* 120 */       playSoundIfAngry(piglinBrute);
/*     */     }
/*     */     
/* 123 */     piglinBrute.setAttacking(brain.hasMemoryModule(MemoryModuleType.ATTACK_TARGET));
/*     */   }
/*     */   
/*     */   private static boolean isTarget(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 127 */     return getTarget(world, piglin).filter(target -> (target == livingEntity)).isPresent();
/*     */   }
/*     */   
/*     */   private static Optional<? extends LivingEntity> getTarget(ServerWorld world, AbstractPiglinEntity piglin) {
/* 131 */     Optional<LivingEntity> optional = TargetUtil.getEntity(piglin, MemoryModuleType.ANGRY_AT);
/* 132 */     if (optional.isPresent() && Sensor.testAttackableTargetPredicateIgnoreVisibility(world, piglin, optional.get())) {
/* 133 */       return optional;
/*     */     }
/* 135 */     Optional<? extends LivingEntity> optional2 = piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER);
/* 136 */     return optional2.isPresent() ? optional2 : piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_NEMESIS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void tryRevenge(ServerWorld world, PiglinBruteEntity piglinBrute, LivingEntity target) {
/* 141 */     if (target instanceof AbstractPiglinEntity)
/* 142 */       return;  PiglinBrain.tryRevenge(world, piglinBrute, target);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void setTarget(PiglinBruteEntity piglinBrute, LivingEntity target) {
/* 147 */     piglinBrute.getBrain().forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 148 */     piglinBrute.getBrain().remember(MemoryModuleType.ANGRY_AT, target.getUuid(), 600L);
/*     */   }
/*     */   
/*     */   protected static void playSoundRandomly(PiglinBruteEntity piglinBrute) {
/* 152 */     if ((piglinBrute.getWorld()).random.nextFloat() < 0.0125D) {
/* 153 */       playSoundIfAngry(piglinBrute);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void playSoundIfAngry(PiglinBruteEntity piglinBrute) {
/* 158 */     piglinBrute.getBrain().getFirstPossibleNonCoreActivity().ifPresent(activity -> {
/*     */           if (activity == Activity.FIGHT)
/*     */             piglinBruteEntity.playAngrySound(); 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PiglinBruteBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */