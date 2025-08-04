/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumMap;
/*     */ import java.util.Enumeration;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.resource.metadata.ResourceMetadataMap;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.path.PathResolving;
/*     */ import org.slf4j.Logger;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefaultResourcePackBuilder
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static Consumer<DefaultResourcePackBuilder> callback = builder -> {
/*     */     
/*     */     };
/*     */   private static final Map<ResourceType, Path> RESOURCE_TYPE_TO_PATH;
/*     */   private final Set<Path> rootPaths = new LinkedHashSet<>();
/*     */   private final Map<ResourceType, Set<Path>> paths = new EnumMap<>(ResourceType.class);
/*     */   private ResourceMetadataMap metadataMap = ResourceMetadataMap.of();
/*     */   private final Set<String> namespaces = new HashSet<>();
/*     */   
/*     */   private boolean exists(Path path) {
/*  67 */     if (!Files.exists(path, new java.nio.file.LinkOption[0]))
/*  68 */       return false; 
/*  69 */     if (!Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/*  70 */       throw new IllegalArgumentException("Path " + String.valueOf(path.toAbsolutePath()) + " is not directory");
/*     */     }
/*  72 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addRootPath(Path path) {
/*  77 */     if (exists(path)) {
/*  78 */       this.rootPaths.add(path);
/*     */     }
/*     */   }
/*     */   
/*     */   private void addPath(ResourceType type, Path path) {
/*  83 */     if (exists(path)) {
/*  84 */       ((Set<Path>)this.paths.computeIfAbsent(type, type2 -> new LinkedHashSet())).add(path);
/*     */     }
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withDefaultPaths() {
/*  89 */     RESOURCE_TYPE_TO_PATH.forEach((type, path) -> {
/*     */           addRootPath(path.getParent());
/*     */           addPath(type, path);
/*     */         });
/*  93 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withPaths(ResourceType type, Class<?> clazz) {
/*  97 */     Enumeration<URL> enumeration = null;
/*     */     
/*     */     try {
/* 100 */       enumeration = clazz.getClassLoader().getResources(type.getDirectory() + "/");
/* 101 */     } catch (IOException iOException) {}
/*     */ 
/*     */     
/* 104 */     while (enumeration != null && enumeration.hasMoreElements()) {
/* 105 */       URL uRL = enumeration.nextElement();
/*     */       
/*     */       try {
/* 108 */         URI uRI = uRL.toURI();
/* 109 */         if ("file".equals(uRI.getScheme())) {
/* 110 */           Path path = Paths.get(uRI);
/* 111 */           addRootPath(path.getParent());
/* 112 */           addPath(type, path);
/*     */         } 
/* 114 */       } catch (Exception exception) {
/* 115 */         LOGGER.error("Failed to extract path from {}", uRL, exception);
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder runCallback() {
/* 123 */     callback.accept(this);
/* 124 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withRoot(Path root) {
/* 128 */     addRootPath(root);
/*     */     
/* 130 */     for (ResourceType resourceType : ResourceType.values()) {
/* 131 */       addPath(resourceType, root.resolve(resourceType.getDirectory()));
/*     */     }
/*     */     
/* 134 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withPath(ResourceType type, Path path) {
/* 138 */     addRootPath(path);
/* 139 */     addPath(type, path);
/* 140 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withMetadataMap(ResourceMetadataMap metadataMap) {
/* 144 */     this.metadataMap = metadataMap;
/* 145 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePackBuilder withNamespaces(String... namespaces) {
/* 149 */     this.namespaces.addAll(Arrays.asList(namespaces));
/* 150 */     return this;
/*     */   }
/*     */   
/*     */   public DefaultResourcePack build(ResourcePackInfo info) {
/* 154 */     return new DefaultResourcePack(info, this.metadataMap, 
/*     */ 
/*     */         
/* 157 */         Set.copyOf(this.namespaces), 
/* 158 */         reverse(this.rootPaths), 
/* 159 */         Util.mapEnum(ResourceType.class, type -> reverse(this.paths.getOrDefault(type, Set.of()))));
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<Path> reverse(Collection<Path> paths) {
/* 164 */     List<Path> list = new ArrayList<>(paths);
/* 165 */     Collections.reverse(list);
/* 166 */     return List.copyOf(list);
/*     */   }
/*     */   
/*     */   static {
/*     */     RESOURCE_TYPE_TO_PATH = (Map<ResourceType, Path>)Util.make(() -> {
/*     */           synchronized (DefaultResourcePack.class) {
/*     */             ImmutableMap.Builder<ResourceType, Path> builder = ImmutableMap.builder();
/*     */             for (ResourceType resourceType : ResourceType.values()) {
/*     */               String string = "/" + resourceType.getDirectory() + "/.mcassetsroot";
/*     */               URL uRL = DefaultResourcePack.class.getResource(string);
/*     */               if (uRL == null) {
/*     */                 LOGGER.error("File {} does not exist in classpath", string);
/*     */               } else {
/*     */                 try {
/*     */                   URI uRI = uRL.toURI();
/*     */                   String string2 = uRI.getScheme();
/*     */                   if (!"jar".equals(string2) && !"file".equals(string2))
/*     */                     LOGGER.warn("Assets URL '{}' uses unexpected schema", uRI); 
/*     */                   Path path = PathResolving.toPath(uRI);
/*     */                   builder.put(resourceType, path.getParent());
/*     */                 } catch (Exception exception) {
/*     */                   LOGGER.error("Couldn't resolve path to vanilla assets", exception);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */             return (Supplier)builder.build();
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DefaultResourcePackBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */