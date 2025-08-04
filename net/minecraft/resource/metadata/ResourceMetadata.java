/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.Collection;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.resource.InputSupplier;
/*    */ import net.minecraft.util.JsonHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ResourceMetadata
/*    */ {
/* 24 */   public static final ResourceMetadata NONE = new ResourceMetadata()
/*    */     {
/*    */       public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) { return Optional.empty(); }
/* 27 */     }; public static final InputSupplier<ResourceMetadata> NONE_SUPPLIER = () -> NONE; static ResourceMetadata create(InputStream stream) throws IOException { BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
/*    */ 
/*    */ 
/*    */     
/* 31 */     try { JsonObject jsonObject = JsonHelper.deserialize(bufferedReader);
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
/* 55 */       ResourceMetadata resourceMetadata = new ResourceMetadata(jsonObject) { public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) { String string = serializer.name(); if (this.field_38689.has(string)) { T object = (T)serializer.codec().parse((DynamicOps)JsonOps.INSTANCE, this.field_38689.get(string)).getOrThrow(com.google.gson.JsonParseException::new); return Optional.of(object); }  return Optional.empty(); } }; bufferedReader.close(); return resourceMetadata; }
/*    */     catch (Throwable throwable) { try {
/*    */         bufferedReader.close();
/*    */       } catch (Throwable throwable1) {
/*    */         throwable.addSuppressed(throwable1);
/*    */       }  throw throwable; }
/* 61 */      } default ResourceMetadata copy(Collection<ResourceMetadataSerializer<?>> serializers) { Builder builder = new Builder();
/*    */     
/* 63 */     for (ResourceMetadataSerializer<?> resourceMetadataSerializer : serializers) {
/* 64 */       decodeAndAdd(builder, resourceMetadataSerializer);
/*    */     }
/*    */     
/* 67 */     return builder.build(); }
/*    */ 
/*    */   
/*    */   private <T> void decodeAndAdd(Builder builder, ResourceMetadataSerializer<T> serializer) {
/* 71 */     decode(serializer).ifPresent(value -> builder.add(resourceMetadataSerializer, value));
/*    */   }
/*    */   <T> Optional<T> decode(ResourceMetadataSerializer<T> paramResourceMetadataSerializer);
/*    */   
/*    */   public static class Builder { private final ImmutableMap.Builder<ResourceMetadataSerializer<?>, Object> values = ImmutableMap.builder();
/*    */     
/*    */     public <T> Builder add(ResourceMetadataSerializer<T> serializer, T value) {
/* 78 */       this.values.put(serializer, value);
/* 79 */       return this;
/*    */     }
/*    */     
/*    */     public ResourceMetadata build() {
/* 83 */       ImmutableMap<ResourceMetadataSerializer<?>, Object> immutableMap = this.values.build();
/* 84 */       return immutableMap.isEmpty() ? ResourceMetadata.NONE : new ResourceMetadata(this, immutableMap)
/*    */         {
/*    */           public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) {
/* 87 */             return Optional.ofNullable((T)this.field_45059.get(serializer)); } }; } } class null implements ResourceMetadata { null(ResourceMetadata.Builder builder, ImmutableMap immutableMap) {} public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) { return Optional.ofNullable((T)this.field_45059.get(serializer)); }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\ResourceMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */