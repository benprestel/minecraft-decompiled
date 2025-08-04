/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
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
/*    */   private final ImmutableMap.Builder<ResourceMetadataSerializer<?>, Object> values = ImmutableMap.builder();
/*    */   
/*    */   public <T> Builder add(ResourceMetadataSerializer<T> serializer, T value) {
/* 78 */     this.values.put(serializer, value);
/* 79 */     return this;
/*    */   }
/*    */   
/*    */   public ResourceMetadata build() {
/* 83 */     ImmutableMap<ResourceMetadataSerializer<?>, Object> immutableMap = this.values.build();
/* 84 */     return immutableMap.isEmpty() ? ResourceMetadata.NONE : new ResourceMetadata(this, immutableMap)
/*    */       {
/*    */         public <T> Optional<T> decode(ResourceMetadataSerializer<T> serializer) {
/* 87 */           return Optional.ofNullable((T)this.field_45059.get(serializer));
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\ResourceMetadata$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */