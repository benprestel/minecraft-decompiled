/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*     */ import net.minecraft.entity.ai.brain.task.GiveInventoryToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsNearestVisibleWantedItemTask;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllayBrain
/*     */ {
/*     */   private static final float field_38406 = 1.0F;
/*     */   private static final float field_38407 = 2.25F;
/*     */   private static final float WALK_TO_ITEM_SPEED = 1.75F;
/*     */   private static final float FLEE_SPEED = 2.5F;
/*     */   private static final int field_38938 = 4;
/*     */   private static final int field_38939 = 16;
/*     */   
/*     */   protected static Brain<?> create(Brain<AllayEntity> brain) {
/*  52 */     addCoreActivities(brain);
/*  53 */     addIdleActivities(brain);
/*  54 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  55 */     brain.setDefaultActivity(Activity.IDLE);
/*  56 */     brain.resetPossibleActivities();
/*  57 */     return brain;
/*     */   }
/*     */   private static final int field_38410 = 6; private static final int field_38411 = 30; private static final int field_38412 = 60; private static final int LIKED_NOTEBLOCK_COOLDOWN_TICKS_EXPIRY = 600; private static final int WALK_TO_ITEM_RADIUS = 32; private static final int GIVE_INVENTORY_RUN_TIME = 20;
/*     */   private static void addCoreActivities(Brain<AllayEntity> brain) {
/*  61 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new FleeTask(2.5F), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.LIKED_NOTEBLOCK_COOLDOWN_TICKS), new TickCooldownTask(MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS)));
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
/*     */   private static void addIdleActivities(Brain<AllayEntity> brain) {
/*  76 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*     */ 
/*     */           
/*  79 */           Pair.of(Integer.valueOf(0), WalkTowardsNearestVisibleWantedItemTask.create(allay -> true, 1.75F, true, 32)), 
/*  80 */           Pair.of(Integer.valueOf(1), new GiveInventoryToLookTargetTask(AllayBrain::getLookTarget, 2.25F, 20)), 
/*  81 */           Pair.of(Integer.valueOf(2), WalkTowardsLookTargetTask.create(AllayBrain::getLookTarget, Predicate.not(AllayBrain::hasNearestVisibleWantedItem), 4, 16, 2.25F)), 
/*  82 */           Pair.of(Integer.valueOf(3), LookAtMobWithIntervalTask.follow(6.0F, UniformIntProvider.create(30, 60))), 
/*     */ 
/*     */ 
/*     */           
/*  86 */           Pair.of(Integer.valueOf(4), new RandomTask((List)ImmutableList.of(Pair.of(StrollTask.createSolidTargeting(1.0F), Integer.valueOf(2)), Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1)))))), 
/*     */ 
/*     */ 
/*     */         
/*  90 */         (Set)ImmutableSet.of());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void updateActivities(AllayEntity allay) {
/*  95 */     allay.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.IDLE));
/*     */   }
/*     */   
/*     */   public static void rememberNoteBlock(LivingEntity allay, BlockPos pos) {
/*  99 */     Brain<?> brain = allay.getBrain();
/* 100 */     GlobalPos globalPos = GlobalPos.create(allay.getWorld().getRegistryKey(), pos);
/* 101 */     Optional<GlobalPos> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.LIKED_NOTEBLOCK);
/* 102 */     if (optional.isEmpty()) {
/* 103 */       brain.remember(MemoryModuleType.LIKED_NOTEBLOCK, globalPos);
/* 104 */       brain.remember(MemoryModuleType.LIKED_NOTEBLOCK_COOLDOWN_TICKS, Integer.valueOf(600));
/* 105 */     } else if (((GlobalPos)optional.get()).equals(globalPos)) {
/* 106 */       brain.remember(MemoryModuleType.LIKED_NOTEBLOCK_COOLDOWN_TICKS, Integer.valueOf(600));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Optional<LookTarget> getLookTarget(LivingEntity allay) {
/* 111 */     Brain<?> brain = allay.getBrain();
/* 112 */     Optional<GlobalPos> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.LIKED_NOTEBLOCK);
/* 113 */     if (optional.isPresent()) {
/* 114 */       GlobalPos globalPos = optional.get();
/* 115 */       if (shouldGoTowardsNoteBlock(allay, brain, globalPos)) {
/* 116 */         return (Optional)Optional.of(new BlockPosLookTarget(globalPos.pos().up()));
/*     */       }
/*     */       
/* 119 */       brain.forget(MemoryModuleType.LIKED_NOTEBLOCK);
/*     */     } 
/*     */     
/* 122 */     return getLikedLookTarget(allay);
/*     */   }
/*     */   
/*     */   private static boolean hasNearestVisibleWantedItem(LivingEntity entity) {
/* 126 */     Brain<?> brain = entity.getBrain();
/* 127 */     return brain.hasMemoryModule(MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM);
/*     */   }
/*     */   
/*     */   private static boolean shouldGoTowardsNoteBlock(LivingEntity allay, Brain<?> brain, GlobalPos pos) {
/* 131 */     Optional<Integer> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.LIKED_NOTEBLOCK_COOLDOWN_TICKS);
/* 132 */     World world = allay.getWorld();
/* 133 */     return (pos.isWithinRange(world.getRegistryKey(), allay.getBlockPos(), 1024) && world.getBlockState(pos.pos()).isOf(Blocks.NOTE_BLOCK) && optional.isPresent());
/*     */   }
/*     */   
/*     */   private static Optional<LookTarget> getLikedLookTarget(LivingEntity allay) {
/* 137 */     return getLikedPlayer(allay).map(player -> new EntityLookTarget((Entity)player, true));
/*     */   }
/*     */   
/*     */   public static Optional<ServerPlayerEntity> getLikedPlayer(LivingEntity allay) {
/* 141 */     World world = allay.getWorld();
/* 142 */     if (!world.isClient() && world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 143 */       Optional<UUID> optional = allay.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LIKED_PLAYER);
/* 144 */       if (optional.isPresent()) {
/* 145 */         Entity entity = serverWorld.getEntity(optional.get()); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if ((serverPlayerEntity.interactionManager
/* 146 */             .isSurvivalLike() || serverPlayerEntity.interactionManager.isCreative()) && serverPlayerEntity
/* 147 */             .isInRange((Entity)allay, 64.0D)) {
/* 148 */             return Optional.of(serverPlayerEntity);
/*     */           } }
/*     */         
/* 151 */         return Optional.empty();
/*     */       }  }
/*     */ 
/*     */     
/* 155 */     return Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AllayBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */