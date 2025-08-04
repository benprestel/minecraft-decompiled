/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class LookAroundTask extends MultiTickTask<MobEntity> {
/*    */   private final IntProvider cooldown;
/*    */   private final float maxYaw;
/*    */   
/*    */   public LookAroundTask(IntProvider cooldown, float maxYaw, float minPitch, float maxPitch) {
/* 21 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.GAZE_COOLDOWN_TICKS, MemoryModuleState.VALUE_ABSENT));
/* 22 */     if (minPitch > maxPitch) {
/* 23 */       throw new IllegalArgumentException("Minimum pitch is larger than maximum pitch! " + minPitch + " > " + maxPitch);
/*    */     }
/* 25 */     this.cooldown = cooldown;
/* 26 */     this.maxYaw = maxYaw;
/* 27 */     this.minPitch = minPitch;
/* 28 */     this.pitchRange = maxPitch - minPitch;
/*    */   }
/*    */   private final float minPitch; private final float pitchRange;
/*    */   
/*    */   protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 33 */     Random random = mobEntity.getRandom();
/* 34 */     float f = MathHelper.clamp(random.nextFloat() * this.pitchRange + this.minPitch, -90.0F, 90.0F);
/* 35 */     float g = MathHelper.wrapDegrees(mobEntity.getYaw() + 2.0F * random.nextFloat() * this.maxYaw - this.maxYaw);
/* 36 */     Vec3d vec3d = Vec3d.fromPolar(f, g);
/* 37 */     mobEntity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(mobEntity.getEyePos().add(vec3d)));
/* 38 */     mobEntity.getBrain().remember(MemoryModuleType.GAZE_COOLDOWN_TICKS, Integer.valueOf(this.cooldown.get(random)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LookAroundTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */