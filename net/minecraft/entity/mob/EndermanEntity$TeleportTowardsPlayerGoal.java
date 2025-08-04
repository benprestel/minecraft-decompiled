/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ class TeleportTowardsPlayerGoal
/*     */   extends ActiveTargetGoal<PlayerEntity>
/*     */ {
/*     */   private final EndermanEntity enderman;
/*     */   @Nullable
/*     */   private PlayerEntity targetPlayer;
/*     */   private int lookAtPlayerWarmup;
/*     */   private int ticksSinceUnseenTeleport;
/*     */   private final TargetPredicate staringPlayerPredicate;
/*     */   private final TargetPredicate validTargetPredicate;
/*     */   private final TargetPredicate.EntityPredicate angerPredicate;
/*     */   
/*     */   public TeleportTowardsPlayerGoal(EndermanEntity enderman, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 529 */     super(enderman, PlayerEntity.class, 10, false, false, targetPredicate); this.validTargetPredicate = TargetPredicate.createAttackable().ignoreVisibility();
/* 530 */     this.enderman = enderman;
/* 531 */     this.angerPredicate = ((playerEntity, world) -> ((endermanEntity.isPlayerStaring((PlayerEntity)playerEntity) || endermanEntity.shouldAngerAt(playerEntity, world)) && !endermanEntity.hasPassengerDeep((Entity)playerEntity)));
/*     */     
/* 533 */     this.staringPlayerPredicate = TargetPredicate.createAttackable().setBaseMaxDistance(getFollowRange()).setPredicate(this.angerPredicate);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 538 */     this.targetPlayer = getServerWorld((Entity)this.enderman).getClosestPlayer(this.staringPlayerPredicate.setBaseMaxDistance(getFollowRange()), this.enderman);
/* 539 */     return (this.targetPlayer != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 544 */     this.lookAtPlayerWarmup = getTickCount(5);
/* 545 */     this.ticksSinceUnseenTeleport = 0;
/* 546 */     this.enderman.setProvoked();
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 551 */     this.targetPlayer = null;
/* 552 */     super.stop();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 557 */     if (this.targetPlayer != null) {
/* 558 */       if (!this.angerPredicate.test((LivingEntity)this.targetPlayer, getServerWorld((Entity)this.enderman))) {
/* 559 */         return false;
/*     */       }
/* 561 */       this.enderman.lookAtEntity((Entity)this.targetPlayer, 10.0F, 10.0F);
/* 562 */       return true;
/*     */     } 
/*     */     
/* 565 */     if (this.targetEntity != null) {
/* 566 */       if (this.enderman.hasPassengerDeep((Entity)this.targetEntity)) {
/* 567 */         return false;
/*     */       }
/*     */       
/* 570 */       if (this.validTargetPredicate.test(getServerWorld((Entity)this.enderman), this.enderman, this.targetEntity)) {
/* 571 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 575 */     return super.shouldContinue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 581 */     if (this.enderman.getTarget() == null) {
/* 582 */       setTargetEntity(null);
/*     */     }
/*     */     
/* 585 */     if (this.targetPlayer != null) {
/* 586 */       if (--this.lookAtPlayerWarmup <= 0) {
/* 587 */         this.targetEntity = (LivingEntity)this.targetPlayer;
/* 588 */         this.targetPlayer = null;
/* 589 */         super.start();
/*     */       } 
/*     */     } else {
/* 592 */       if (this.targetEntity != null && !this.enderman.hasVehicle()) {
/* 593 */         if (this.enderman.isPlayerStaring((PlayerEntity)this.targetEntity)) {
/* 594 */           if (this.targetEntity.squaredDistanceTo((Entity)this.enderman) < 16.0D) {
/* 595 */             this.enderman.teleportRandomly();
/*     */           }
/*     */           
/* 598 */           this.ticksSinceUnseenTeleport = 0;
/* 599 */         } else if (this.targetEntity.squaredDistanceTo((Entity)this.enderman) > 256.0D && 
/* 600 */           this.ticksSinceUnseenTeleport++ >= getTickCount(30) && 
/* 601 */           this.enderman.teleportTo((Entity)this.targetEntity)) {
/* 602 */           this.ticksSinceUnseenTeleport = 0;
/*     */         } 
/*     */       }
/*     */       
/* 606 */       super.tick();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EndermanEntity$TeleportTowardsPlayerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */