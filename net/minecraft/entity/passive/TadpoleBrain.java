/*    */ package net.minecraft.entity.passive;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.task.CompositeTask;
/*    */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*    */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*    */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*    */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*    */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*    */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*    */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*    */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*    */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class TadpoleBrain {
/*    */   private static final float FLEE_SPEED = 2.0F;
/*    */   
/*    */   protected static Brain<?> create(Brain<TadpoleEntity> brain) {
/* 31 */     addCoreActivities(brain);
/* 32 */     addIdleActivities(brain);
/* 33 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 34 */     brain.setDefaultActivity(Activity.IDLE);
/* 35 */     brain.resetPossibleActivities();
/* 36 */     return brain;
/*    */   }
/*    */   private static final float field_37502 = 0.5F; private static final float TEMPT_SPEED = 1.25F;
/*    */   private static void addCoreActivities(Brain<TadpoleEntity> brain) {
/* 40 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new FleeTask(2.0F), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void addIdleActivities(Brain<TadpoleEntity> brain) {
/* 52 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/* 53 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 54 */           Pair.of(Integer.valueOf(1), new TemptTask(livingEntity -> Float.valueOf(1.25F))), 
/* 55 */           Pair.of(Integer.valueOf(2), new CompositeTask(
/*    */ 
/*    */               
/* 58 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 59 */               (Set)ImmutableSet.of(), CompositeTask.Order.ORDERED, CompositeTask.RunMode.TRY_ALL, 
/*    */ 
/*    */               
/* 62 */               (List)ImmutableList.of(
/* 63 */                 Pair.of(StrollTask.createDynamicRadius(0.5F), Integer.valueOf(2)), 
/* 64 */                 Pair.of(GoToLookTargetTask.create(0.5F, 3), Integer.valueOf(3)), 
/* 65 */                 Pair.of(TaskTriggerer.predicate(Entity::isTouchingWater), Integer.valueOf(5)))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void updateActivities(TadpoleEntity tadpole) {
/* 74 */     tadpole.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.IDLE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TadpoleBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */