/*    */ package net.minecraft.util.function;
/*    */ import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public interface ToFloatFunction<C> {
/*    */   static {
/*  7 */     IDENTITY = fromFloat(value -> value);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final ToFloatFunction<Float> IDENTITY;
/*    */ 
/*    */   
/*    */   static ToFloatFunction<Float> fromFloat(Float2FloatFunction delegate) {
/* 16 */     return new ToFloatFunction<Float>(delegate) {
/*    */         public float apply(Float float_) {
/* 18 */           return ((Float)this.field_37410.apply(float_)).floatValue();
/*    */         }
/*    */ 
/*    */         
/*    */         public float min() {
/* 23 */           return Float.NEGATIVE_INFINITY;
/*    */         }
/*    */ 
/*    */         
/*    */         public float max() {
/* 28 */           return Float.POSITIVE_INFINITY;
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default <C2> ToFloatFunction<C2> compose(Function<C2, C> before) {
/* 40 */     ToFloatFunction<C> toFloatFunction = this;
/* 41 */     return new ToFloatFunction<C2>(this, toFloatFunction, before)
/*    */       {
/*    */         public float apply(C2 x) {
/* 44 */           return this.field_37411.apply(this.field_37412.apply(x));
/*    */         }
/*    */ 
/*    */         
/*    */         public float min() {
/* 49 */           return this.field_37411.min();
/*    */         }
/*    */ 
/*    */         
/*    */         public float max() {
/* 54 */           return this.field_37411.max();
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   float apply(C paramC);
/*    */   
/*    */   float min();
/*    */   
/*    */   float max();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\function\ToFloatFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */