/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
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
/*    */   implements ResourceMetadata
/*    */ {
/*    */   public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) {
/* 35 */     String string = serializer.name();
/* 36 */     if (this.field_38689.has(string)) {
/* 37 */       T object = (T)serializer.codec().parse((DynamicOps)JsonOps.INSTANCE, this.field_38689.get(string)).getOrThrow(com.google.gson.JsonParseException::new);
/* 38 */       return Optional.of(object);
/*    */     } 
/* 40 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   null(JsonObject jsonObject) {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\ResourceMetadata$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */