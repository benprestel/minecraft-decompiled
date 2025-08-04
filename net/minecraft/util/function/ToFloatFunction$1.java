/*    */ package net.minecraft.util.function;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ToFloatFunction<Float>
/*    */ {
/*    */   null(Float2FloatFunction float2FloatFunction) {}
/*    */   
/*    */   public float apply(Float float_) {
/* 18 */     return ((Float)this.field_37410.apply(float_)).floatValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public float min() {
/* 23 */     return Float.NEGATIVE_INFINITY;
/*    */   }
/*    */ 
/*    */   
/*    */   public float max() {
/* 28 */     return Float.POSITIVE_INFINITY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\ToFloatFunction$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */