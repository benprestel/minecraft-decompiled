/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.codecs.PrimitiveCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements PrimitiveCodec<String>
/*    */ {
/*    */   public <T> DataResult<String> read(DynamicOps<T> ops, T input) {
/* 16 */     return ops.getStringValue(input).map(IdentifierNormalizingSchema::normalize);
/*    */   }
/*    */   
/*    */   public <T> T write(DynamicOps<T> dynamicOps, String string) {
/* 20 */     return (T)dynamicOps.createString(string);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 24 */     return "NamespacedString";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\IdentifierNormalizingSchema$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */