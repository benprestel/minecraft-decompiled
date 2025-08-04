/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import net.minecraft.resource.metadata.ResourceMetadataSerializer;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class OverlayResourcePack implements ResourcePack {
/*    */   private final ResourcePack base;
/*    */   
/*    */   public OverlayResourcePack(ResourcePack base, List<ResourcePack> overlays) {
/* 21 */     this.base = base;
/* 22 */     List<ResourcePack> list = new ArrayList<>(overlays.size() + 1);
/* 23 */     list.addAll(Lists.reverse(overlays));
/* 24 */     list.add(base);
/* 25 */     this.overlaysAndBase = List.copyOf(list);
/*    */   }
/*    */   private final List<ResourcePack> overlaysAndBase;
/*    */   
/*    */   @Nullable
/*    */   public InputSupplier<InputStream> openRoot(String... segments) {
/* 31 */     return this.base.openRoot(segments);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public InputSupplier<InputStream> open(ResourceType type, Identifier id) {
/* 37 */     for (ResourcePack resourcePack : this.overlaysAndBase) {
/* 38 */       InputSupplier<InputStream> inputSupplier = resourcePack.open(type, id);
/* 39 */       if (inputSupplier != null) {
/* 40 */         return inputSupplier;
/*    */       }
/*    */     } 
/*    */     
/* 44 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) {
/* 49 */     Map<Identifier, InputSupplier<InputStream>> map = new HashMap<>();
/*    */     
/* 51 */     for (ResourcePack resourcePack : this.overlaysAndBase) {
/* 52 */       Objects.requireNonNull(map); resourcePack.findResources(type, namespace, prefix, map::putIfAbsent);
/*    */     } 
/*    */     
/* 55 */     map.forEach(consumer);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<String> getNamespaces(ResourceType type) {
/* 60 */     Set<String> set = new HashSet<>();
/*    */     
/* 62 */     for (ResourcePack resourcePack : this.overlaysAndBase) {
/* 63 */       set.addAll(resourcePack.getNamespaces(type));
/*    */     }
/*    */     
/* 66 */     return set;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T> T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) throws IOException {
/* 72 */     return this.base.parseMetadata(metadataSerializer);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourcePackInfo getInfo() {
/* 77 */     return this.base.getInfo();
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() {
/* 82 */     this.overlaysAndBase.forEach(ResourcePack::close);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\OverlayResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */