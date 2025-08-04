/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MovementType;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChaseBoatGoal
/*    */   extends Goal
/*    */ {
/*    */   private int updateCountdownTicks;
/*    */   private final PathAwareEntity mob;
/*    */   
/*    */   public ChaseBoatGoal(PathAwareEntity mob) {
/* 23 */     this.mob = mob;
/*    */   }
/*    */   @Nullable
/*    */   private PlayerEntity passenger; private ChaseBoatState state;
/*    */   public boolean canStart() {
/* 28 */     List<AbstractBoatEntity> list = this.mob.getWorld().getNonSpectatingEntities(AbstractBoatEntity.class, this.mob.getBoundingBox().expand(5.0D));
/* 29 */     boolean bl = false;
/*    */     
/* 31 */     for (AbstractBoatEntity abstractBoatEntity : list) {
/* 32 */       LivingEntity livingEntity = abstractBoatEntity.getControllingPassenger();
/* 33 */       if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (MathHelper.abs(playerEntity.sidewaysSpeed) > 0.0F || MathHelper.abs(playerEntity.forwardSpeed) > 0.0F) {
/* 34 */           bl = true;
/*    */           break;
/*    */         }  }
/*    */     
/*    */     } 
/* 39 */     return ((this.passenger != null && (MathHelper.abs(this.passenger.sidewaysSpeed) > 0.0F || MathHelper.abs(this.passenger.forwardSpeed) > 0.0F)) || bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStop() {
/* 44 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 49 */     return (this.passenger != null && this.passenger.hasVehicle() && (MathHelper.abs(this.passenger.sidewaysSpeed) > 0.0F || MathHelper.abs(this.passenger.forwardSpeed) > 0.0F));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 56 */     List<AbstractBoatEntity> list = this.mob.getWorld().getNonSpectatingEntities(AbstractBoatEntity.class, this.mob.getBoundingBox().expand(5.0D)); for (AbstractBoatEntity abstractBoatEntity : list) {
/* 57 */       LivingEntity livingEntity = abstractBoatEntity.getControllingPassenger(); if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity;
/* 58 */         this.passenger = playerEntity;
/*    */         
/*    */         break; }
/*    */     
/*    */     } 
/* 63 */     this.updateCountdownTicks = 0;
/* 64 */     this.state = ChaseBoatState.GO_TO_BOAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 69 */     this.passenger = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 74 */     boolean bl = (MathHelper.abs(this.passenger.sidewaysSpeed) > 0.0F || MathHelper.abs(this.passenger.forwardSpeed) > 0.0F);
/* 75 */     float f = (this.state == ChaseBoatState.GO_IN_BOAT_DIRECTION) ? (bl ? 0.01F : 0.0F) : 0.015F;
/* 76 */     this.mob.updateVelocity(f, new Vec3d(this.mob.sidewaysSpeed, this.mob.upwardSpeed, this.mob.forwardSpeed));
/* 77 */     this.mob.move(MovementType.SELF, this.mob.getVelocity());
/* 78 */     if (--this.updateCountdownTicks > 0)
/* 79 */       return;  this.updateCountdownTicks = getTickCount(10);
/* 80 */     if (this.state == ChaseBoatState.GO_TO_BOAT) {
/* 81 */       BlockPos blockPos = this.passenger.getBlockPos().offset(this.passenger.getHorizontalFacing().getOpposite());
/* 82 */       blockPos = blockPos.add(0, -1, 0);
/* 83 */       this.mob.getNavigation().startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0D);
/* 84 */       if (this.mob.distanceTo((Entity)this.passenger) < 4.0F) {
/* 85 */         this.updateCountdownTicks = 0;
/* 86 */         this.state = ChaseBoatState.GO_IN_BOAT_DIRECTION;
/*    */       } 
/* 88 */     } else if (this.state == ChaseBoatState.GO_IN_BOAT_DIRECTION) {
/* 89 */       Direction direction = this.passenger.getMovementDirection();
/* 90 */       BlockPos blockPos2 = this.passenger.getBlockPos().offset(direction, 10);
/* 91 */       this.mob.getNavigation().startMovingTo(blockPos2.getX(), (blockPos2.getY() - 1), blockPos2.getZ(), 1.0D);
/* 92 */       if (this.mob.distanceTo((Entity)this.passenger) > 12.0F) {
/* 93 */         this.updateCountdownTicks = 0;
/* 94 */         this.state = ChaseBoatState.GO_TO_BOAT;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\ChaseBoatGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */