/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.resource.metadata.ResourceFilter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LifecycledResourceManagerImpl
/*     */   implements LifecycledResourceManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Map<String, NamespaceResourceManager> subManagers;
/*     */   private final List<ResourcePack> packs;
/*     */   
/*     */   public LifecycledResourceManagerImpl(ResourceType type, List<ResourcePack> packs) {
/*  32 */     this.packs = List.copyOf(packs);
/*  33 */     Map<String, NamespaceResourceManager> map = new HashMap<>();
/*  34 */     List<String> list = packs.stream().flatMap(pack -> pack.getNamespaces(resourceType).stream()).distinct().toList();
/*     */     
/*  36 */     for (ResourcePack resourcePack : packs) {
/*  37 */       ResourceFilter resourceFilter = parseResourceFilter(resourcePack);
/*  38 */       Set<String> set = resourcePack.getNamespaces(type);
/*  39 */       Predicate<Identifier> predicate = (resourceFilter != null) ? (id -> resourceFilter.isPathBlocked(id.getPath())) : null;
/*     */       
/*  41 */       for (String string : list) {
/*  42 */         boolean bl = set.contains(string);
/*  43 */         boolean bl2 = (resourceFilter != null && resourceFilter.isNamespaceBlocked(string));
/*  44 */         if (bl || bl2) {
/*  45 */           NamespaceResourceManager namespaceResourceManager = map.get(string);
/*  46 */           if (namespaceResourceManager == null) {
/*  47 */             namespaceResourceManager = new NamespaceResourceManager(type, string);
/*  48 */             map.put(string, namespaceResourceManager);
/*     */           } 
/*     */           
/*  51 */           if (bl && bl2) {
/*  52 */             namespaceResourceManager.addPack(resourcePack, predicate); continue;
/*  53 */           }  if (bl) {
/*  54 */             namespaceResourceManager.addPack(resourcePack); continue;
/*     */           } 
/*  56 */           namespaceResourceManager.addPack(resourcePack.getId(), predicate);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  62 */     this.subManagers = map;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private ResourceFilter parseResourceFilter(ResourcePack pack) {
/*     */     try {
/*  68 */       return pack.<ResourceFilter>parseMetadata(ResourceFilter.SERIALIZER);
/*  69 */     } catch (IOException iOException) {
/*  70 */       LOGGER.error("Failed to get filter section from pack {}", pack.getId());
/*  71 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> getAllNamespaces() {
/*  77 */     return this.subManagers.keySet();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Resource> getResource(Identifier identifier) {
/*  82 */     ResourceManager resourceManager = this.subManagers.get(identifier.getNamespace());
/*  83 */     return (resourceManager != null) ? resourceManager.getResource(identifier) : Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Resource> getAllResources(Identifier id) {
/*  88 */     ResourceManager resourceManager = this.subManagers.get(id.getNamespace());
/*  89 */     return (resourceManager != null) ? resourceManager.getAllResources(id) : List.of();
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/*  94 */     validateStartingPath(startingPath);
/*  95 */     Map<Identifier, Resource> map = new TreeMap<>();
/*     */     
/*  97 */     for (NamespaceResourceManager namespaceResourceManager : this.subManagers.values()) {
/*  98 */       map.putAll(namespaceResourceManager.findResources(startingPath, allowedPathPredicate));
/*     */     }
/*     */     
/* 101 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 106 */     validateStartingPath(startingPath);
/* 107 */     Map<Identifier, List<Resource>> map = new TreeMap<>();
/*     */     
/* 109 */     for (NamespaceResourceManager namespaceResourceManager : this.subManagers.values()) {
/* 110 */       map.putAll(namespaceResourceManager.findAllResources(startingPath, allowedPathPredicate));
/*     */     }
/*     */     
/* 113 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void validateStartingPath(String startingPath) {
/* 122 */     if (startingPath.endsWith("/")) {
/* 123 */       throw new IllegalArgumentException("Trailing slash in path " + startingPath);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<ResourcePack> streamResourcePacks() {
/* 129 */     return this.packs.stream();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 134 */     this.packs.forEach(ResourcePack::close);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\LifecycledResourceManagerImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */