/*    */ package net.minecraft.resource.metadata;
/*    */ 
/*    */ import java.util.Map;
/*    */ 
/*    */ public class ResourceMetadataMap {
/*    */   private static final ResourceMetadataMap EMPTY = new ResourceMetadataMap(Map.of());
/*    */   private final Map<ResourceMetadataSerializer<?>, ?> values;
/*    */   
/*    */   private ResourceMetadataMap(Map<ResourceMetadataSerializer<?>, ?> values) {
/* 10 */     this.values = values;
/*    */   }
/*    */   
/*    */   public <T> T get(ResourceMetadataSerializer<T> serializer) {
/* 14 */     return (T)this.values.get(serializer);
/*    */   }
/*    */   
/*    */   public static ResourceMetadataMap of() {
/* 18 */     return EMPTY;
/*    */   }
/*    */   
/*    */   public static <T> ResourceMetadataMap of(ResourceMetadataSerializer<T> serializer, T value) {
/* 22 */     return new ResourceMetadataMap(Map.of(serializer, value));
/*    */   }
/*    */   
/*    */   public static <T1, T2> ResourceMetadataMap of(ResourceMetadataSerializer<T1> serializer, T1 value, ResourceMetadataSerializer<T2> serializer2, T2 value2) {
/* 26 */     return new ResourceMetadataMap(Map.of(serializer, value, serializer2, value2));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\metadata\ResourceMetadataMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */