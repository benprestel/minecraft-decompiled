/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class PlayWithVillagerBabiesTask
/*     */ {
/*     */   private static final int HORIZONTAL_RANGE = 20;
/*     */   private static final int VERTICAL_RANGE = 8;
/*     */   private static final float WALK_SPEED = 0.6F;
/*     */   
/*     */   public static Task<PathAwareEntity> create() {
/*  30 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.VISIBLE_VILLAGER_BABIES), context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET), context.queryMemoryOptional(MemoryModuleType.INTERACTION_TARGET)).apply(context, ()));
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
/*     */   private static final float PLAYING_WALK_SPEED = 0.6F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_BABY_INTERACTION_COUNT = 5;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int RUN_CHANCE = 10;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setPlayTarget(MemoryQueryResult<?, LivingEntity> interactionTarget, MemoryQueryResult<?, LookTarget> lookTarget, MemoryQueryResult<?, WalkTarget> walkTarget, LivingEntity baby) {
/*  73 */     interactionTarget.remember(baby);
/*  74 */     lookTarget.remember(new EntityLookTarget((Entity)baby, true));
/*  75 */     walkTarget.remember(new WalkTarget((LookTarget)new EntityLookTarget((Entity)baby, false), 0.6F, 1));
/*     */   }
/*     */   
/*     */   private static Optional<LivingEntity> getLeastPopularBabyInteractionTarget(List<LivingEntity> babies) {
/*  79 */     Map<LivingEntity, Integer> map = getBabyInteractionTargetCounts(babies);
/*  80 */     return map.entrySet().stream()
/*     */       
/*  82 */       .sorted(Comparator.comparingInt(Map.Entry::getValue))
/*  83 */       .filter(entry -> (((Integer)entry.getValue()).intValue() > 0 && ((Integer)entry.getValue()).intValue() <= 5))
/*  84 */       .map(Map.Entry::getKey)
/*  85 */       .findFirst();
/*     */   }
/*     */   
/*     */   private static Map<LivingEntity, Integer> getBabyInteractionTargetCounts(List<LivingEntity> babies) {
/*  89 */     Map<LivingEntity, Integer> map = Maps.newHashMap();
/*  90 */     babies.stream()
/*  91 */       .filter(PlayWithVillagerBabiesTask::hasInteractionTarget)
/*  92 */       .forEach(baby -> map.compute(getInteractionTarget(baby), ()));
/*  93 */     return map;
/*     */   }
/*     */   
/*     */   private static LivingEntity getInteractionTarget(LivingEntity baby) {
/*  97 */     return baby.getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).get();
/*     */   }
/*     */   
/*     */   private static boolean hasInteractionTarget(LivingEntity baby) {
/* 101 */     return baby.getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).isPresent();
/*     */   }
/*     */   
/*     */   private static boolean isInteractionTargetOf(LivingEntity entity, LivingEntity baby) {
/* 105 */     return baby.getBrain().getOptionalRegisteredMemory(MemoryModuleType.INTERACTION_TARGET).filter(target -> (target == livingEntity)).isPresent();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\PlayWithVillagerBabiesTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */