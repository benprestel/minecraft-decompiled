/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class HorseBondWithPlayerGoal extends Goal {
/*    */   private final AbstractHorseEntity horse;
/*    */   private final double speed;
/*    */   private double targetX;
/*    */   private double targetY;
/*    */   private double targetZ;
/*    */   
/*    */   public HorseBondWithPlayerGoal(AbstractHorseEntity horse, double speed) {
/* 19 */     this.horse = horse;
/* 20 */     this.speed = speed;
/* 21 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 26 */     if (this.horse.isTame() || !this.horse.hasPassengers())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 37 */       return false; }  Vec3d vec3d = NoPenaltyTargeting.find((PathAwareEntity)this.horse, 5, 4);
/*    */     if (vec3d == null)
/*    */       return false; 
/*    */     this.targetX = vec3d.x;
/*    */     this.targetY = vec3d.y;
/*    */     this.targetZ = vec3d.z;
/* 43 */     return true; } public void start() { this.horse.getNavigation().startMovingTo(this.targetX, this.targetY, this.targetZ, this.speed); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 48 */     return (!this.horse.isTame() && !this.horse.getNavigation().isIdle() && this.horse.hasPassengers());
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 53 */     if (!this.horse.isTame() && this.horse.getRandom().nextInt(getTickCount(50)) == 0) {
/* 54 */       Entity entity = this.horse.getFirstPassenger();
/* 55 */       if (entity == null) {
/*    */         return;
/*    */       }
/*    */       
/* 59 */       if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 60 */         int i = this.horse.getTemper();
/* 61 */         int j = this.horse.getMaxTemper();
/* 62 */         if (j > 0 && this.horse.getRandom().nextInt(j) < i) {
/* 63 */           this.horse.bondWithPlayer(playerEntity);
/*    */           
/*    */           return;
/*    */         } 
/* 67 */         this.horse.addTemper(5); }
/*    */ 
/*    */       
/* 70 */       this.horse.removeAllPassengers();
/* 71 */       this.horse.playAngrySound();
/* 72 */       this.horse.getWorld().sendEntityStatus((Entity)this.horse, (byte)6);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\HorseBondWithPlayerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */