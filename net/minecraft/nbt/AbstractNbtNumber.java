/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import java.util.Optional;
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
/*    */ public interface AbstractNbtNumber
/*    */   extends NbtPrimitive
/*    */ {
/*    */   byte byteValue();
/*    */   
/*    */   short shortValue();
/*    */   
/*    */   int intValue();
/*    */   
/*    */   long longValue();
/*    */   
/*    */   float floatValue();
/*    */   
/*    */   double doubleValue();
/*    */   
/*    */   Number numberValue();
/*    */   
/*    */   default Optional<Number> asNumber() {
/* 60 */     return Optional.of(numberValue());
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Byte> asByte() {
/* 65 */     return Optional.of(Byte.valueOf(byteValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Short> asShort() {
/* 70 */     return Optional.of(Short.valueOf(shortValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Integer> asInt() {
/* 75 */     return Optional.of(Integer.valueOf(intValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Long> asLong() {
/* 80 */     return Optional.of(Long.valueOf(longValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Float> asFloat() {
/* 85 */     return Optional.of(Float.valueOf(floatValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Double> asDouble() {
/* 90 */     return Optional.of(Double.valueOf(doubleValue()));
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<Boolean> asBoolean() {
/* 95 */     return Optional.of(Boolean.valueOf((byteValue() != 0)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\AbstractNbtNumber.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */