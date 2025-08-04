/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.TrackTargetGoal;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefendTraderGoal
/*     */   extends TrackTargetGoal
/*     */ {
/*     */   private final LlamaEntity llama;
/*     */   private LivingEntity offender;
/*     */   private int traderLastAttackedTime;
/*     */   
/*     */   public DefendTraderGoal(LlamaEntity llama) {
/* 126 */     super((MobEntity)llama, false);
/* 127 */     this.llama = llama;
/* 128 */     setControls(EnumSet.of(Goal.Control.TARGET));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 133 */     if (!this.llama.isLeashed())
/* 134 */       return false; 
/* 135 */     Entity entity = this.llama.getLeashHolder(); if (!(entity instanceof WanderingTraderEntity))
/* 136 */       return false; 
/*     */     WanderingTraderEntity wanderingTraderEntity = (WanderingTraderEntity)entity;
/* 138 */     this.offender = wanderingTraderEntity.getAttacker();
/* 139 */     int i = wanderingTraderEntity.getLastAttackedTime();
/* 140 */     return (i != this.traderLastAttackedTime && canTrack(this.offender, TargetPredicate.DEFAULT));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 146 */     this.mob.setTarget(this.offender);
/* 147 */     Entity entity = this.llama.getLeashHolder();
/* 148 */     if (entity instanceof WanderingTraderEntity) {
/* 149 */       this.traderLastAttackedTime = ((WanderingTraderEntity)entity).getLastAttackedTime();
/*     */     }
/*     */     
/* 152 */     super.start();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TraderLlamaEntity$DefendTraderGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */