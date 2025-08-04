/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ import net.minecraft.resource.metadata.ResourceMetadataSerializer;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ResourcePack
/*    */   extends AutoCloseable
/*    */ {
/*    */   public static final String METADATA_PATH_SUFFIX = ".mcmeta";
/*    */   public static final String PACK_METADATA_NAME = "pack.mcmeta";
/*    */   
/*    */   @Nullable
/*    */   InputSupplier<InputStream> openRoot(String... paramVarArgs);
/*    */   
/*    */   @Nullable
/*    */   InputSupplier<InputStream> open(ResourceType paramResourceType, Identifier paramIdentifier);
/*    */   
/*    */   void findResources(ResourceType paramResourceType, String paramString1, String paramString2, ResultConsumer paramResultConsumer);
/*    */   
/*    */   Set<String> getNamespaces(ResourceType paramResourceType);
/*    */   
/*    */   @Nullable
/*    */   <T> T parseMetadata(ResourceMetadataSerializer<T> paramResourceMetadataSerializer) throws IOException;
/*    */   
/*    */   ResourcePackInfo getInfo();
/*    */   
/*    */   default String getId() {
/* 41 */     return getInfo().id();
/*    */   }
/*    */   
/*    */   default Optional<VersionedIdentifier> getKnownPackInfo() {
/* 45 */     return getInfo().knownPackInfo();
/*    */   }
/*    */   
/*    */   void close();
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface ResultConsumer extends BiConsumer<Identifier, InputSupplier<InputStream>> {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */