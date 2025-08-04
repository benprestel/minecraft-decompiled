/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import net.minecraft.entity.player.HungerConstants;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private int nutrition;
/*    */   private float saturationModifier;
/*    */   private boolean canAlwaysEat;
/*    */   
/*    */   public Builder nutrition(int nutrition) {
/* 73 */     this.nutrition = nutrition;
/* 74 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Builder saturationModifier(float saturationModifier) {
/* 85 */     this.saturationModifier = saturationModifier;
/* 86 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Builder alwaysEdible() {
/* 93 */     this.canAlwaysEat = true;
/* 94 */     return this;
/*    */   }
/*    */   
/*    */   public FoodComponent build() {
/* 98 */     float f = HungerConstants.calculateSaturation(this.nutrition, this.saturationModifier);
/* 99 */     return new FoodComponent(this.nutrition, f, this.canAlwaysEat);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\FoodComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */