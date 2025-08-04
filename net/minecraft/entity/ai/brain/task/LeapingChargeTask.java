/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class LeapingChargeTask extends MultiTickTask<MobEntity> {
/*    */   public static final int RUN_TIME = 100;
/*    */   
/*    */   public LeapingChargeTask(UniformIntProvider cooldownRange, SoundEvent sound) {
/* 19 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_PRESENT), 100);
/* 20 */     this.cooldownRange = cooldownRange;
/* 21 */     this.sound = sound;
/*    */   }
/*    */   private final UniformIntProvider cooldownRange; private final SoundEvent sound;
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 25 */     return !mobEntity.isOnGround();
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 29 */     mobEntity.setNoDrag(true);
/* 30 */     mobEntity.setPose(EntityPose.LONG_JUMPING);
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 34 */     if (mobEntity.isOnGround()) {
/* 35 */       mobEntity.setVelocity(mobEntity.getVelocity().multiply(0.10000000149011612D, 1.0D, 0.10000000149011612D));
/* 36 */       serverWorld.playSoundFromEntity(null, (Entity)mobEntity, this.sound, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/*    */     } 
/*    */     
/* 39 */     mobEntity.setNoDrag(false);
/* 40 */     mobEntity.setPose(EntityPose.STANDING);
/* 41 */     mobEntity.getBrain().forget(MemoryModuleType.LONG_JUMP_MID_JUMP);
/* 42 */     mobEntity.getBrain().remember(MemoryModuleType.LONG_JUMP_COOLING_DOWN, Integer.valueOf(this.cooldownRange.get(serverWorld.random)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LeapingChargeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */