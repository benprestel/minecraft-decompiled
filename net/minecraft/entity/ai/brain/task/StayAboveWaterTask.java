/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class StayAboveWaterTask<T extends MobEntity> extends MultiTickTask<T> {
/*    */   public StayAboveWaterTask(float chance) {
/* 12 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of());
/* 13 */     this.chance = chance;
/*    */   }
/*    */   private final float chance;
/*    */   public static <T extends MobEntity> boolean isUnderwater(T entity) {
/* 17 */     return ((entity.isTouchingWater() && entity.getFluidHeight(FluidTags.WATER) > entity.getSwimHeight()) || entity.isInLava());
/*    */   }
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, MobEntity mobEntity) {
/* 21 */     return isUnderwater(mobEntity);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 25 */     return shouldRun(serverWorld, mobEntity);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 29 */     if (mobEntity.getRandom().nextFloat() < this.chance)
/* 30 */       mobEntity.getJumpControl().setActive(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\StayAboveWaterTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */