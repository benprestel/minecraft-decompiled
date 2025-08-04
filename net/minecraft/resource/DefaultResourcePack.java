/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.resource.metadata.ResourceMetadataMap;
/*     */ import net.minecraft.resource.metadata.ResourceMetadataSerializer;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DefaultResourcePack
/*     */   implements ResourcePack {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final ResourcePackInfo info;
/*     */   private final ResourceMetadataMap metadata;
/*     */   private final Set<String> namespaces;
/*     */   private final List<Path> rootPaths;
/*     */   private final Map<ResourceType, List<Path>> namespacePaths;
/*     */   
/*     */   DefaultResourcePack(ResourcePackInfo info, ResourceMetadataMap metadata, Set<String> namespaces, List<Path> rootPaths, Map<ResourceType, List<Path>> namespacePaths) {
/*  33 */     this.info = info;
/*  34 */     this.metadata = metadata;
/*  35 */     this.namespaces = namespaces;
/*  36 */     this.rootPaths = rootPaths;
/*  37 */     this.namespacePaths = namespacePaths;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InputSupplier<InputStream> openRoot(String... segments) {
/*  43 */     PathUtil.validatePath(segments);
/*  44 */     List<String> list = List.of(segments);
/*     */     
/*  46 */     for (Path path : this.rootPaths) {
/*  47 */       Path path2 = PathUtil.getPath(path, list);
/*  48 */       if (Files.exists(path2, new java.nio.file.LinkOption[0]) && DirectoryResourcePack.isValidPath(path2)) {
/*  49 */         return InputSupplier.create(path2);
/*     */       }
/*     */     } 
/*     */     
/*  53 */     return null;
/*     */   }
/*     */   
/*     */   public void forEachNamespacedPath(ResourceType type, Identifier path, Consumer<Path> consumer) {
/*  57 */     PathUtil.split(path.getPath()).ifSuccess(segments -> {
/*     */           String string = identifier.getNamespace();
/*     */           
/*     */           for (Path path : this.namespacePaths.get(resourceType)) {
/*     */             Path path2 = path.resolve(string);
/*     */             consumer.accept(PathUtil.getPath(path2, segments));
/*     */           } 
/*  64 */         }).ifError(error -> LOGGER.error("Invalid path {}: {}", identifier, error.message()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) {
/*  69 */     PathUtil.split(prefix).ifSuccess(segments -> {
/*     */           List<Path> list = this.namespacePaths.get(resourceType);
/*     */           int i = list.size();
/*     */           if (i == 1) {
/*     */             collectIdentifiers(resultConsumer, string, list.get(0), segments);
/*     */           } else if (i > 1) {
/*     */             Map<Identifier, InputSupplier<InputStream>> map = new HashMap<>();
/*     */             for (int j = 0; j < i - 1; j++) {
/*     */               Objects.requireNonNull(map);
/*     */               collectIdentifiers(map::putIfAbsent, string, list.get(j), segments);
/*     */             } 
/*     */             Path path = list.get(i - 1);
/*     */             if (map.isEmpty()) {
/*     */               collectIdentifiers(resultConsumer, string, path, segments);
/*     */             } else {
/*     */               Objects.requireNonNull(map);
/*     */               collectIdentifiers(map::putIfAbsent, string, path, segments);
/*     */               map.forEach(resultConsumer);
/*     */             } 
/*     */           } 
/*  89 */         }).ifError(error -> LOGGER.error("Invalid path {}: {}", string, error.message()));
/*     */   }
/*     */   
/*     */   private static void collectIdentifiers(ResourcePack.ResultConsumer consumer, String namespace, Path root, List<String> prefixSegments) {
/*  93 */     Path path = root.resolve(namespace);
/*  94 */     DirectoryResourcePack.findResources(namespace, path, prefixSegments, consumer);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InputSupplier<InputStream> open(ResourceType type, Identifier id) {
/* 100 */     return (InputSupplier<InputStream>)PathUtil.split(id.getPath()).mapOrElse(segments -> {
/*     */           String string = identifier.getNamespace();
/*     */           for (Path path : this.namespacePaths.get(resourceType)) {
/*     */             Path path2 = PathUtil.getPath(path.resolve(string), segments);
/*     */             if (Files.exists(path2, new java.nio.file.LinkOption[0]) && DirectoryResourcePack.isValidPath(path2)) {
/*     */               return InputSupplier.create(path2);
/*     */             }
/*     */           } 
/*     */           return null;
/*     */         }error -> {
/*     */           LOGGER.error("Invalid path {}: {}", identifier, error.message());
/*     */           return null;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<String> getNamespaces(ResourceType type) {
/* 119 */     return this.namespaces;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) {
/* 125 */     InputSupplier<InputStream> inputSupplier = openRoot(new String[] { "pack.mcmeta" });
/* 126 */     if (inputSupplier != null) {
/*     */ 
/*     */       
/*     */       try { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 138 */         InputStream inputStream = inputSupplier.get();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try { T object = AbstractFileResourcePack.parseMetadata(metadataSerializer, inputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (object != null)
/* 161 */           { T t = object;
/* 162 */             if (inputStream != null) inputStream.close();  return t; }  if (inputStream != null) inputStream.close();  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException) {}
/*     */     }
/*     */     return (T)this.metadata.get(metadataSerializer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ResourcePackInfo getInfo() {
/* 171 */     return this.info;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {}
/*     */ 
/*     */   
/*     */   public ResourceFactory getFactory() {
/* 179 */     return id -> Optional.<InputSupplier<InputStream>>ofNullable(open(ResourceType.CLIENT_RESOURCES, id)).map(());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DefaultResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */