/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ 
/*    */ public class AmbientStandGoal extends Goal {
/*    */   private final AbstractHorseEntity entity;
/*    */   private int cooldown;
/*    */   
/*    */   public AmbientStandGoal(AbstractHorseEntity entity) {
/* 11 */     this.entity = entity;
/* 12 */     resetCooldown(entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 17 */     this.entity.updateAnger();
/* 18 */     playAmbientStandSound();
/*    */   }
/*    */   
/*    */   private void playAmbientStandSound() {
/* 22 */     SoundEvent soundEvent = this.entity.getAmbientStandSound();
/* 23 */     if (soundEvent != null) {
/* 24 */       this.entity.playSoundIfNotSilent(soundEvent);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 30 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 35 */     this.cooldown++;
/* 36 */     if (this.cooldown > 0 && this.entity.getRandom().nextInt(1000) < this.cooldown) {
/* 37 */       resetCooldown(this.entity);
/* 38 */       return (!this.entity.isImmobile() && this.entity.getRandom().nextInt(10) == 0);
/*    */     } 
/* 40 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   private void resetCooldown(AbstractHorseEntity entity) {
/* 45 */     this.cooldown = -entity.getMinAmbientStandDelay();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 50 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\AmbientStandGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */