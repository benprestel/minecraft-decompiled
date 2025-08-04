/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.util.JsonHelper;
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
/*    */ class null
/*    */   implements Codec<Text>
/*    */ {
/*    */   null(int i) {}
/*    */   
/*    */   public <T> DataResult<Pair<Text, T>> decode(DynamicOps<T> ops, T value) {
/* 43 */     return TextCodecs.CODEC.decode(ops, value).flatMap(pair -> isTooLarge(dynamicOps, (Text)pair.getFirst()) ? DataResult.error(()) : DataResult.success(pair));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> DataResult<T> encode(Text text, DynamicOps<T> dynamicOps, T object) {
/* 53 */     return TextCodecs.CODEC.encodeStart(dynamicOps, text);
/*    */   }
/*    */   
/*    */   private <T> boolean isTooLarge(DynamicOps<T> ops, Text text) {
/* 57 */     DataResult<JsonElement> dataResult = TextCodecs.CODEC.encodeStart(toJsonOps(ops), text);
/* 58 */     return (dataResult.isSuccess() && JsonHelper.isTooLarge((JsonElement)dataResult.getOrThrow(), this.field_55909));
/*    */   }
/*    */   
/*    */   private static <T> DynamicOps<JsonElement> toJsonOps(DynamicOps<T> ops) {
/* 62 */     if (ops instanceof RegistryOps) { RegistryOps<T> registryOps = (RegistryOps<T>)ops; return (DynamicOps<JsonElement>)registryOps.withDelegate((DynamicOps)JsonOps.INSTANCE); }  return (DynamicOps<JsonElement>)JsonOps.INSTANCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextCodecs$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */