/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.entity.data.TrackedData;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class SaddledComponent {
/*    */   private static final int MIN_BOOST_TIME = 140;
/*    */   private static final int field_30061 = 700;
/*    */   private final DataTracker dataTracker;
/*    */   private final TrackedData<Integer> boostTime;
/*    */   private boolean boosted;
/*    */   private int boostedTime;
/*    */   
/*    */   public SaddledComponent(DataTracker dataTracker, TrackedData<Integer> boostTime) {
/* 17 */     this.dataTracker = dataTracker;
/* 18 */     this.boostTime = boostTime;
/*    */   }
/*    */   
/*    */   public void boost() {
/* 22 */     this.boosted = true;
/* 23 */     this.boostedTime = 0;
/*    */   }
/*    */   
/*    */   public boolean boost(Random random) {
/* 27 */     if (this.boosted) {
/* 28 */       return false;
/*    */     }
/* 30 */     this.boosted = true;
/* 31 */     this.boostedTime = 0;
/* 32 */     this.dataTracker.set(this.boostTime, Integer.valueOf(random.nextInt(841) + 140));
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tickBoost() {
/* 38 */     if (this.boosted && this.boostedTime++ > getBoostTime()) {
/* 39 */       this.boosted = false;
/*    */     }
/*    */   }
/*    */   
/*    */   public float getMovementSpeedMultiplier() {
/* 44 */     return this.boosted ? (1.0F + 1.15F * MathHelper.sin(this.boostedTime / getBoostTime() * 3.1415927F)) : 1.0F;
/*    */   }
/*    */   
/*    */   private int getBoostTime() {
/* 48 */     return ((Integer)this.dataTracker.get(this.boostTime)).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\SaddledComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */