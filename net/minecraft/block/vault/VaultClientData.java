/*    */ package net.minecraft.block.vault;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VaultClientData
/*    */ {
/*    */   public static final float DISPLAY_ROTATION_SPEED = 10.0F;
/*    */   private float displayRotation;
/*    */   private float lastDisplayRotation;
/*    */   
/*    */   public float getDisplayRotation() {
/* 14 */     return this.displayRotation;
/*    */   }
/*    */   
/*    */   public float getLastDisplayRotation() {
/* 18 */     return this.lastDisplayRotation;
/*    */   }
/*    */   
/*    */   void rotateDisplay() {
/* 22 */     this.lastDisplayRotation = this.displayRotation;
/* 23 */     this.displayRotation = MathHelper.wrapDegrees(this.displayRotation + 10.0F);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\vault\VaultClientData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */