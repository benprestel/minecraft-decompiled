/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityAttachmentType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.Unit;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class SonicBoomTask extends MultiTickTask<WardenEntity> {
/*    */   private static final int HORIZONTAL_RANGE = 15;
/*    */   private static final int VERTICAL_RANGE = 20;
/*    */   private static final double field_38852 = 0.5D;
/*    */   private static final double field_38853 = 2.5D;
/*    */   public static final int COOLDOWN = 40;
/*    */   private static final int SOUND_DELAY = MathHelper.ceil(34.0D);
/*    */   private static final int RUN_TIME = MathHelper.ceil(60.0F);
/*    */   
/*    */   public SonicBoomTask() {
/* 31 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.SONIC_BOOM_COOLDOWN, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SONIC_BOOM_SOUND_COOLDOWN, MemoryModuleState.REGISTERED, MemoryModuleType.SONIC_BOOM_SOUND_DELAY, MemoryModuleState.REGISTERED), RUN_TIME);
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
/*    */   protected boolean shouldRun(ServerWorld serverWorld, WardenEntity wardenEntity) {
/* 45 */     return wardenEntity.isInRange(wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).get(), 15.0D, 20.0D);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 49 */     return true;
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 53 */     wardenEntity.getBrain().remember(MemoryModuleType.ATTACK_COOLING_DOWN, Boolean.valueOf(true), RUN_TIME);
/* 54 */     wardenEntity.getBrain().remember(MemoryModuleType.SONIC_BOOM_SOUND_DELAY, Unit.INSTANCE, SOUND_DELAY);
/* 55 */     serverWorld.sendEntityStatus((Entity)wardenEntity, (byte)62);
/* 56 */     wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_SONIC_CHARGE, 3.0F, 1.0F);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 60 */     wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).ifPresent(target -> wardenEntity.getLookControl().lookAt(target.getPos()));
/*    */ 
/*    */     
/* 63 */     if (wardenEntity.getBrain().hasMemoryModule(MemoryModuleType.SONIC_BOOM_SOUND_DELAY) || wardenEntity.getBrain().hasMemoryModule(MemoryModuleType.SONIC_BOOM_SOUND_COOLDOWN))
/*    */       return; 
/* 65 */     wardenEntity.getBrain().remember(MemoryModuleType.SONIC_BOOM_SOUND_COOLDOWN, Unit.INSTANCE, (RUN_TIME - SOUND_DELAY));
/*    */ 
/*    */     
/* 68 */     Objects.requireNonNull(wardenEntity); wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).filter(wardenEntity::isValidTarget)
/* 69 */       .filter(target -> wardenEntity.isInRange((Entity)target, 15.0D, 20.0D))
/* 70 */       .ifPresent(target -> {
/*    */           Vec3d vec3d = wardenEntity.getPos().add(wardenEntity.getAttachments().getPoint(EntityAttachmentType.WARDEN_CHEST, 0, wardenEntity.getYaw()));
/*    */           Vec3d vec3d2 = target.getEyePos().subtract(vec3d);
/*    */           Vec3d vec3d3 = vec3d2.normalize();
/*    */           int i = MathHelper.floor(vec3d2.length()) + 7;
/*    */           for (int j = 1; j < i; j++) {
/*    */             Vec3d vec3d4 = vec3d.add(vec3d3.multiply(j));
/*    */             serverWorld.spawnParticles((ParticleEffect)ParticleTypes.SONIC_BOOM, vec3d4.x, vec3d4.y, vec3d4.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*    */           } 
/*    */           wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 3.0F, 1.0F);
/*    */           if (target.damage(serverWorld, serverWorld.getDamageSources().sonicBoom((Entity)wardenEntity), 10.0F)) {
/*    */             double d = 0.5D * (1.0D - target.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE));
/*    */             double e = 2.5D * (1.0D - target.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE));
/*    */             target.addVelocity(vec3d3.getX() * e, vec3d3.getY() * d, vec3d3.getZ() * e);
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 92 */     cooldown((LivingEntity)wardenEntity, 40);
/*    */   }
/*    */   
/*    */   public static void cooldown(LivingEntity warden, int cooldown) {
/* 96 */     warden.getBrain().remember(MemoryModuleType.SONIC_BOOM_COOLDOWN, Unit.INSTANCE, cooldown);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\SonicBoomTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */