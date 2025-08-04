/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.passive.FrogEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class FrogEatEntityTask
/*     */   extends MultiTickTask<FrogEntity> {
/*     */   public static final int RUN_TIME = 100;
/*     */   public static final int CATCH_DURATION = 6;
/*     */   public static final int EAT_DURATION = 10;
/*     */   private static final float MAX_DISTANCE = 1.75F;
/*     */   private static final float VELOCITY_MULTIPLIER = 0.75F;
/*     */   public static final int UNREACHABLE_TONGUE_TARGETS_START_TIME = 100;
/*     */   public static final int MAX_UNREACHABLE_TONGUE_TARGETS = 5;
/*     */   private int eatTick;
/*     */   private int moveToTargetTick;
/*     */   private final SoundEvent tongueSound;
/*     */   private final SoundEvent eatSound;
/*     */   private Vec3d targetPos;
/*     */   private Phase phase;
/*     */   
/*     */   public FrogEatEntityTask(SoundEvent tongueSound, SoundEvent eatSound) {
/*  39 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT), 100); this.phase = Phase.DONE;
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
/*  50 */     this.tongueSound = tongueSound;
/*  51 */     this.eatSound = eatSound;
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, FrogEntity frogEntity) {
/*  55 */     LivingEntity livingEntity = frogEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).get();
/*  56 */     boolean bl = isTargetReachable(frogEntity, livingEntity);
/*  57 */     if (!bl) {
/*  58 */       frogEntity.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/*  59 */       markTargetAsUnreachable(frogEntity, livingEntity);
/*     */     } 
/*     */     
/*  62 */     return (bl && frogEntity.getPose() != EntityPose.CROAKING && FrogEntity.isValidFrogFood(livingEntity));
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/*  66 */     return (frogEntity.getBrain().hasMemoryModule(MemoryModuleType.ATTACK_TARGET) && this.phase != Phase.DONE && 
/*     */       
/*  68 */       !frogEntity.getBrain().hasMemoryModule(MemoryModuleType.IS_PANICKING));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/*  72 */     LivingEntity livingEntity = frogEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).get();
/*  73 */     TargetUtil.lookAt((LivingEntity)frogEntity, livingEntity);
/*  74 */     frogEntity.setFrogTarget((Entity)livingEntity);
/*  75 */     frogEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(livingEntity.getPos(), 2.0F, 0));
/*  76 */     this.moveToTargetTick = 10;
/*  77 */     this.phase = Phase.MOVE_TO_TARGET;
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/*  81 */     frogEntity.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/*  82 */     frogEntity.clearFrogTarget();
/*  83 */     frogEntity.setPose(EntityPose.STANDING);
/*     */   }
/*     */   
/*     */   private void eat(ServerWorld world, FrogEntity frog) {
/*  87 */     world.playSoundFromEntity(null, (Entity)frog, this.eatSound, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/*  88 */     Optional<Entity> optional = frog.getFrogTarget();
/*  89 */     if (optional.isPresent()) {
/*  90 */       Entity entity = optional.get();
/*  91 */       if (entity.isAlive()) {
/*  92 */         frog.tryAttack(world, entity);
/*  93 */         if (!entity.isAlive()) {
/*  94 */           entity.remove(Entity.RemovalReason.KILLED);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/* 101 */     LivingEntity livingEntity = frogEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).get();
/* 102 */     frogEntity.setFrogTarget((Entity)livingEntity);
/* 103 */     switch (this.phase.ordinal()) {
/*     */       case 0:
/* 105 */         if (livingEntity.distanceTo((Entity)frogEntity) < 1.75F) {
/* 106 */           serverWorld.playSoundFromEntity(null, (Entity)frogEntity, this.tongueSound, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/* 107 */           frogEntity.setPose(EntityPose.USING_TONGUE);
/* 108 */           livingEntity.setVelocity(livingEntity.getPos().relativize(frogEntity.getPos()).normalize().multiply(0.75D));
/* 109 */           this.targetPos = livingEntity.getPos();
/* 110 */           this.eatTick = 0;
/* 111 */           this.phase = Phase.CATCH_ANIMATION; break;
/* 112 */         }  if (this.moveToTargetTick <= 0) {
/* 113 */           frogEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(livingEntity.getPos(), 2.0F, 0));
/* 114 */           this.moveToTargetTick = 10; break;
/*     */         } 
/* 116 */         this.moveToTargetTick--;
/*     */         break;
/*     */       
/*     */       case 1:
/* 120 */         if (this.eatTick++ >= 6) {
/* 121 */           this.phase = Phase.EAT_ANIMATION;
/* 122 */           eat(serverWorld, frogEntity);
/*     */         } 
/*     */         break;
/*     */       case 2:
/* 126 */         if (this.eatTick >= 10) {
/* 127 */           this.phase = Phase.DONE; break;
/*     */         } 
/* 129 */         this.eatTick++;
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isTargetReachable(FrogEntity entity, LivingEntity target) {
/* 136 */     Path path = entity.getNavigation().findPathTo((Entity)target, 0);
/* 137 */     return (path != null && path.getManhattanDistanceFromTarget() < 1.75F);
/*     */   }
/*     */   
/*     */   private void markTargetAsUnreachable(FrogEntity entity, LivingEntity target) {
/* 141 */     List<UUID> list = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.UNREACHABLE_TONGUE_TARGETS).orElseGet(java.util.ArrayList::new);
/* 142 */     boolean bl = !list.contains(target.getUuid());
/* 143 */     if (list.size() == 5 && bl) {
/* 144 */       list.remove(0);
/*     */     }
/*     */     
/* 147 */     if (bl) {
/* 148 */       list.add(target.getUuid());
/*     */     }
/*     */     
/* 151 */     entity.getBrain().remember(MemoryModuleType.UNREACHABLE_TONGUE_TARGETS, list, 100L);
/*     */   }
/*     */   
/*     */   private enum Phase {
/*     */     MOVE_TO_TARGET, CATCH_ANIMATION, EAT_ANIMATION, DONE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FrogEatEntityTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */