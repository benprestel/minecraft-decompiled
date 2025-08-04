/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.mob.BreezeEntity;
/*     */ import net.minecraft.entity.projectile.BreezeWindChargeEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class BreezeShootTask extends MultiTickTask<BreezeEntity> {
/*     */   private static final int MAX_SQUARED_RANGE = 256;
/*     */   private static final int BASE_PROJECTILE_DIVERGENCY = 5;
/*     */   private static final int PROJECTILE_DIVERGENCY_DIFFICULTY_MODIFIER = 4;
/*     */   private static final float PROJECTILE_SPEED = 0.7F;
/*     */   private static final int SHOOT_CHARGING_EXPIRY = Math.round(15.0F);
/*     */   private static final int RECOVER_EXPIRY = Math.round(4.0F);
/*     */   private static final int SHOOT_COOLDOWN_EXPIRY = Math.round(10.0F);
/*     */   
/*     */   @VisibleForTesting
/*     */   public BreezeShootTask() {
/*  32 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.BREEZE_SHOOT_COOLDOWN, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_SHOOT_CHARGING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_SHOOT_RECOVER, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_SHOOT, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_JUMP_TARGET, MemoryModuleState.VALUE_ABSENT), SHOOT_CHARGING_EXPIRY + 1 + RECOVER_EXPIRY);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, BreezeEntity breezeEntity) {
/*  52 */     if (breezeEntity.getPose() != EntityPose.STANDING)
/*  53 */       return false; 
/*  54 */     return ((Boolean)breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET)
/*     */       
/*  56 */       .map(target -> Boolean.valueOf(isTargetWithinRange(breezeEntity, target)))
/*  57 */       .map(withinRange -> {
/*     */           if (!withinRange.booleanValue()) {
/*     */             breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_SHOOT);
/*     */           }
/*     */ 
/*     */           
/*     */           return withinRange;
/*  64 */         }).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/*  68 */     return (breezeEntity.getBrain().hasMemoryModule(MemoryModuleType.ATTACK_TARGET) && breezeEntity.getBrain().hasMemoryModule(MemoryModuleType.BREEZE_SHOOT));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/*  72 */     breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).ifPresent(target -> breezeEntity.setPose(EntityPose.SHOOTING));
/*  73 */     breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_SHOOT_CHARGING, Unit.INSTANCE, SHOOT_CHARGING_EXPIRY);
/*  74 */     breezeEntity.playSound(SoundEvents.ENTITY_BREEZE_INHALE, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/*  78 */     if (breezeEntity.getPose() == EntityPose.SHOOTING) {
/*  79 */       breezeEntity.setPose(EntityPose.STANDING);
/*     */     }
/*     */     
/*  82 */     breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_SHOOT_COOLDOWN, Unit.INSTANCE, SHOOT_COOLDOWN_EXPIRY);
/*  83 */     breezeEntity.getBrain().forget(MemoryModuleType.BREEZE_SHOOT);
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/*  87 */     Brain<BreezeEntity> brain = breezeEntity.getBrain();
/*  88 */     LivingEntity livingEntity = brain.getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
/*  89 */     if (livingEntity == null)
/*  90 */       return;  breezeEntity.lookAt(EntityAnchorArgumentType.EntityAnchor.EYES, livingEntity.getPos());
/*  91 */     if (brain.getOptionalRegisteredMemory(MemoryModuleType.BREEZE_SHOOT_CHARGING).isPresent() || brain.getOptionalRegisteredMemory(MemoryModuleType.BREEZE_SHOOT_RECOVER).isPresent())
/*     */       return; 
/*  93 */     brain.remember(MemoryModuleType.BREEZE_SHOOT_RECOVER, Unit.INSTANCE, RECOVER_EXPIRY);
/*  94 */     double d = livingEntity.getX() - breezeEntity.getX();
/*  95 */     double e = livingEntity.getBodyY(livingEntity.hasVehicle() ? 0.8D : 0.3D) - breezeEntity.getChargeY();
/*  96 */     double f = livingEntity.getZ() - breezeEntity.getZ();
/*  97 */     ProjectileEntity.spawnWithVelocity((ProjectileEntity)new BreezeWindChargeEntity(breezeEntity, (World)serverWorld), serverWorld, ItemStack.EMPTY, d, e, f, 0.7F, (5 - serverWorld
/*  98 */         .getDifficulty().getId() * 4));
/*     */     
/* 100 */     breezeEntity.playSound(SoundEvents.ENTITY_BREEZE_SHOOT, 1.5F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isTargetWithinRange(BreezeEntity breeze, LivingEntity target) {
/* 106 */     double d = breeze.getPos().squaredDistanceTo(target.getPos());
/* 107 */     return (d < 256.0D);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreezeShootTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */