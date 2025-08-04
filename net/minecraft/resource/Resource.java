/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.io.BufferedReader;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ import net.minecraft.resource.metadata.ResourceMetadata;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Resource
/*    */ {
/*    */   private final ResourcePack pack;
/*    */   private final InputSupplier<InputStream> inputSupplier;
/*    */   private final InputSupplier<ResourceMetadata> metadataSupplier;
/*    */   @Nullable
/*    */   private ResourceMetadata metadata;
/*    */   
/*    */   public Resource(ResourcePack pack, InputSupplier<InputStream> inputSupplier, InputSupplier<ResourceMetadata> metadataSupplier) {
/* 29 */     this.pack = pack;
/* 30 */     this.inputSupplier = inputSupplier;
/* 31 */     this.metadataSupplier = metadataSupplier;
/*    */   }
/*    */   
/*    */   public Resource(ResourcePack pack, InputSupplier<InputStream> inputSupplier) {
/* 35 */     this.pack = pack;
/* 36 */     this.inputSupplier = inputSupplier;
/* 37 */     this.metadataSupplier = ResourceMetadata.NONE_SUPPLIER;
/* 38 */     this.metadata = ResourceMetadata.NONE;
/*    */   }
/*    */   
/*    */   public ResourcePack getPack() {
/* 42 */     return this.pack;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getPackId() {
/* 49 */     return this.pack.getId();
/*    */   }
/*    */   
/*    */   public Optional<VersionedIdentifier> getKnownPackInfo() {
/* 53 */     return this.pack.getKnownPackInfo();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InputStream getInputStream() throws IOException {
/* 62 */     return this.inputSupplier.get();
/*    */   }
/*    */   
/*    */   public BufferedReader getReader() throws IOException {
/* 66 */     return new BufferedReader(new InputStreamReader(getInputStream(), StandardCharsets.UTF_8));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceMetadata getMetadata() throws IOException {
/* 76 */     if (this.metadata == null) {
/* 77 */       this.metadata = this.metadataSupplier.get();
/*    */     }
/*    */     
/* 80 */     return this.metadata;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\Resource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */