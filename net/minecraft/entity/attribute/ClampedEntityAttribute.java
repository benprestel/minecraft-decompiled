/*    */ package net.minecraft.entity.attribute;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ public class ClampedEntityAttribute
/*    */   extends EntityAttribute
/*    */ {
/*    */   private final double minValue;
/*    */   private final double maxValue;
/*    */   
/*    */   public ClampedEntityAttribute(String translationKey, double fallback, double min, double max) {
/* 13 */     super(translationKey, fallback);
/* 14 */     this.minValue = min;
/* 15 */     this.maxValue = max;
/* 16 */     if (min > max)
/* 17 */       throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!"); 
/* 18 */     if (fallback < min)
/* 19 */       throw new IllegalArgumentException("Default value cannot be lower than minimum value!"); 
/* 20 */     if (fallback > max) {
/* 21 */       throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
/*    */     }
/*    */   }
/*    */   
/*    */   public double getMinValue() {
/* 26 */     return this.minValue;
/*    */   }
/*    */   
/*    */   public double getMaxValue() {
/* 30 */     return this.maxValue;
/*    */   }
/*    */ 
/*    */   
/*    */   public double clamp(double value) {
/* 35 */     return Double.isNaN(value) ? this.minValue : MathHelper.clamp(value, this.minValue, this.maxValue);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\ClampedEntityAttribute.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */