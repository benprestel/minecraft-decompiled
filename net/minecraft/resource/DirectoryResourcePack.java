/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.base.Joiner;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.NoSuchFileException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DirectoryResourcePack
/*     */   extends AbstractFileResourcePack
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Joiner SEPARATOR_JOINER = Joiner.on("/");
/*     */   private final Path root;
/*     */   
/*     */   public DirectoryResourcePack(ResourcePackInfo info, Path root) {
/*  35 */     super(info);
/*  36 */     this.root = root;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InputSupplier<InputStream> openRoot(String... segments) {
/*  42 */     PathUtil.validatePath(segments);
/*  43 */     Path path = PathUtil.getPath(this.root, List.of(segments));
/*  44 */     return Files.exists(path, new java.nio.file.LinkOption[0]) ? InputSupplier.create(path) : null;
/*     */   }
/*     */   
/*     */   public static boolean isValidPath(Path path) {
/*  48 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public InputSupplier<InputStream> open(ResourceType type, Identifier id) {
/*  54 */     Path path = this.root.resolve(type.getDirectory()).resolve(id.getNamespace());
/*  55 */     return open(id, path);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static InputSupplier<InputStream> open(Identifier id, Path path) {
/*  60 */     return (InputSupplier<InputStream>)PathUtil.split(id.getPath()).mapOrElse(segments -> {
/*     */           Path path2 = PathUtil.getPath(path, segments);
/*     */           return open(path2);
/*     */         }error -> {
/*     */           LOGGER.error("Invalid path {}: {}", identifier, error.message());
/*     */           return null;
/*     */         });
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static InputSupplier<InputStream> open(Path path) {
/*  71 */     return (Files.exists(path, new java.nio.file.LinkOption[0]) && isValidPath(path)) ? InputSupplier.create(path) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void findResources(ResourceType type, String namespace, String prefix, ResourcePack.ResultConsumer consumer) {
/*  76 */     PathUtil.split(prefix).ifSuccess(prefixSegments -> {
/*     */           Path path = this.root.resolve(resourceType.getDirectory()).resolve(string);
/*     */           findResources(string, path, prefixSegments, resultConsumer);
/*  79 */         }).ifError(error -> LOGGER.error("Invalid path {}: {}", string, error.message()));
/*     */   }
/*     */   
/*     */   public static void findResources(String namespace, Path path, List<String> prefixSegments, ResourcePack.ResultConsumer consumer) {
/*  83 */     Path path2 = PathUtil.getPath(path, prefixSegments);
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
/*  98 */     try { Stream<Path> stream = Files.find(path2, 2147483647, DirectoryResourcePack::isRegularFile, new java.nio.file.FileVisitOption[0]);
/*     */ 
/*     */       
/*     */       try { stream.forEach(foundPath -> {
/*     */               String string2 = SEPARATOR_JOINER.join(path.relativize(foundPath));
/*     */               
/*     */               Identifier identifier = Identifier.tryParse(string, string2);
/*     */               
/*     */               if (identifier == null) {
/*     */                 Util.logErrorOrPause(String.format(Locale.ROOT, "Invalid path in pack: %s:%s, ignoring", new Object[] { string, string2 }));
/*     */               } else {
/*     */                 resultConsumer.accept(identifier, InputSupplier.create(foundPath));
/*     */               } 
/*     */             });
/*     */         
/* 113 */         if (stream != null) stream.close();  } catch (Throwable throwable) { if (stream != null) try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (NoSuchFileException|java.nio.file.NotDirectoryException noSuchFileException) {  }
/* 114 */     catch (IOException iOException)
/* 115 */     { LOGGER.error("Failed to list path {}", path2, iOException); }
/*     */   
/*     */   }
/*     */   
/*     */   private static boolean isRegularFile(Path path, BasicFileAttributes fileAttributes) {
/* 120 */     if (SharedConstants.isDevelopment)
/*     */     {
/* 122 */       return (fileAttributes.isRegularFile() && !StringUtils.equalsIgnoreCase(path.getFileName().toString(), ".ds_store")); } 
/*     */     return fileAttributes.isRegularFile();
/*     */   }
/*     */   
/*     */   public Set<String> getNamespaces(ResourceType type) {
/* 127 */     Set<String> set = Sets.newHashSet();
/* 128 */     Path path = this.root.resolve(type.getDirectory());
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
/* 142 */     try { DirectoryStream<Path> directoryStream = Files.newDirectoryStream(path);
/*     */ 
/*     */       
/*     */       try { for (Path path2 : directoryStream) {
/*     */           String string = path2.getFileName().toString();
/*     */           
/*     */           if (Identifier.isNamespaceValid(string)) {
/*     */             set.add(string);
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/*     */           LOGGER.warn("Non [a-z0-9_.-] character in namespace {} in pack {}, ignoring", string, this.root);
/*     */         } 
/*     */         
/* 157 */         if (directoryStream != null) directoryStream.close();  } catch (Throwable throwable) { if (directoryStream != null) try { directoryStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (NoSuchFileException|java.nio.file.NotDirectoryException noSuchFileException) {  }
/* 158 */     catch (IOException iOException)
/* 159 */     { LOGGER.error("Failed to list path {}", path, iOException); }
/*     */ 
/*     */     
/* 162 */     return set;
/*     */   }
/*     */   
/*     */   public void close() {}
/*     */   
/*     */   public static class DirectoryBackedFactory
/*     */     implements ResourcePackProfile.PackFactory
/*     */   {
/*     */     private final Path path;
/*     */     
/*     */     public DirectoryBackedFactory(Path path) {
/* 173 */       this.path = path;
/*     */     }
/*     */ 
/*     */     
/*     */     public ResourcePack open(ResourcePackInfo info) {
/* 178 */       return new DirectoryResourcePack(info, this.path);
/*     */     }
/*     */ 
/*     */     
/*     */     public ResourcePack openWithOverlays(ResourcePackInfo info, ResourcePackProfile.Metadata metadata) {
/* 183 */       ResourcePack resourcePack = open(info);
/* 184 */       List<String> list = metadata.overlays();
/* 185 */       if (list.isEmpty()) {
/* 186 */         return resourcePack;
/*     */       }
/* 188 */       List<ResourcePack> list2 = new ArrayList<>(list.size());
/*     */       
/* 190 */       for (String string : list) {
/* 191 */         Path path = this.path.resolve(string);
/* 192 */         list2.add(new DirectoryResourcePack(info, path));
/*     */       } 
/*     */       
/* 195 */       return new OverlayResourcePack(resourcePack, list2);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\DirectoryResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */