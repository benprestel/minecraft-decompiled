/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class ForgetAttackTargetTask {
/*    */   public static <E extends MobEntity> Task<E> create(ForgetCallback<E> callback) {
/* 13 */     return create((world, target) -> false, callback, true);
/*    */   }
/*    */   private static final int REMEMBER_TIME = 200;
/*    */   public static <E extends MobEntity> Task<E> create(AlternativeCondition condition) {
/* 17 */     return create(condition, (world, entity, target) -> {  }true);
/*    */   }
/*    */   
/*    */   public static <E extends MobEntity> Task<E> create() {
/* 21 */     return create((world, target) -> false, (world, entity, target) -> {  }true);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <E extends MobEntity> Task<E> create(AlternativeCondition condition, ForgetCallback<E> callback, boolean shouldForgetIfTargetUnreachable) {
/* 28 */     return (Task)TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.ATTACK_TARGET), context.queryMemoryOptional(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE)).apply(context, ()));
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean cannotReachTarget(LivingEntity target, Optional<Long> lastReachTime) {
/* 52 */     return (lastReachTime.isPresent() && target.getWorld().getTime() - ((Long)lastReachTime.get()).longValue() > 200L);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface AlternativeCondition {
/*    */     boolean test(ServerWorld param1ServerWorld, LivingEntity param1LivingEntity);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ForgetCallback<E> {
/*    */     void accept(ServerWorld param1ServerWorld, E param1E, LivingEntity param1LivingEntity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\ForgetAttackTargetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */