/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChestLidAnimator
/*    */ {
/*    */   private boolean open;
/*    */   private float progress;
/*    */   private float lastProgress;
/*    */   
/*    */   public void step() {
/* 14 */     this.lastProgress = this.progress;
/* 15 */     float f = 0.1F;
/* 16 */     if (!this.open && this.progress > 0.0F) {
/* 17 */       this.progress = Math.max(this.progress - 0.1F, 0.0F);
/* 18 */     } else if (this.open && this.progress < 1.0F) {
/* 19 */       this.progress = Math.min(this.progress + 0.1F, 1.0F);
/*    */     } 
/*    */   }
/*    */   
/*    */   public float getProgress(float tickProgress) {
/* 24 */     return MathHelper.lerp(tickProgress, this.lastProgress, this.progress);
/*    */   }
/*    */   
/*    */   public void setOpen(boolean open) {
/* 28 */     this.open = open;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ChestLidAnimator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */