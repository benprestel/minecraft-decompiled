/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.DirectoryStream;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.FileSystems;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.util.path.SymlinkEntry;
/*     */ import net.minecraft.util.path.SymlinkFinder;
/*     */ import net.minecraft.util.path.SymlinkValidationException;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class FileResourcePackProvider
/*     */   implements ResourcePackProvider {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final ResourcePackPosition POSITION = new ResourcePackPosition(false, ResourcePackProfile.InsertionPosition.TOP, false);
/*     */   private final Path packsDir;
/*     */   private final ResourceType type;
/*     */   private final ResourcePackSource source;
/*     */   private final SymlinkFinder symlinkFinder;
/*     */   
/*     */   public FileResourcePackProvider(Path packsDir, ResourceType type, ResourcePackSource source, SymlinkFinder symlinkFinder) {
/*  33 */     this.packsDir = packsDir;
/*  34 */     this.type = type;
/*  35 */     this.source = source;
/*  36 */     this.symlinkFinder = symlinkFinder;
/*     */   }
/*     */   
/*     */   private static String getFileName(Path path) {
/*  40 */     return path.getFileName().toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void register(Consumer<ResourcePackProfile> profileAdder) {
/*     */     try {
/*  46 */       PathUtil.createDirectories(this.packsDir);
/*  47 */       forEachProfile(this.packsDir, this.symlinkFinder, (path, packFactory) -> {
/*     */             ResourcePackInfo resourcePackInfo = createPackInfo(path);
/*     */             ResourcePackProfile resourcePackProfile = ResourcePackProfile.create(resourcePackInfo, packFactory, this.type, POSITION);
/*     */             if (resourcePackProfile != null) {
/*     */               consumer.accept(resourcePackProfile);
/*     */             }
/*     */           });
/*  54 */     } catch (IOException iOException) {
/*  55 */       LOGGER.warn("Failed to list packs in {}", this.packsDir, iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private ResourcePackInfo createPackInfo(Path path) {
/*  60 */     String string = getFileName(path);
/*  61 */     return new ResourcePackInfo("file/" + string, (Text)Text.literal(string), this.source, Optional.empty());
/*     */   }
/*     */   
/*     */   public static void forEachProfile(Path path, SymlinkFinder symlinkFinder, BiConsumer<Path, ResourcePackProfile.PackFactory> callback) throws IOException {
/*  65 */     PackOpenerImpl packOpenerImpl = new PackOpenerImpl(symlinkFinder);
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
/*  84 */     DirectoryStream<Path> directoryStream = Files.newDirectoryStream(path); 
/*     */     try { for (Path path2 : directoryStream) {
/*     */         try {
/*     */           List<SymlinkEntry> list = new ArrayList<>(); ResourcePackProfile.PackFactory packFactory = packOpenerImpl.open(path2, list); if (!list.isEmpty()) {
/*     */             LOGGER.warn("Ignoring potential pack entry: {}", SymlinkValidationException.getMessage(path2, list)); continue;
/*     */           }  if (packFactory != null) {
/*     */             callback.accept(path2, packFactory); continue;
/*     */           }  LOGGER.info("Found non-pack entry '{}', ignoring", path2);
/*     */         } catch (IOException iOException) {
/*     */           LOGGER.warn("Failed to read properties of '{}', ignoring", path2, iOException);
/*     */         } 
/*     */       } 
/*  96 */       if (directoryStream != null) directoryStream.close();  }
/*     */     catch (Throwable throwable) { if (directoryStream != null)
/*     */         try {
/*     */           directoryStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }   throw throwable; }
/* 103 */      } private static class PackOpenerImpl extends ResourcePackOpener<ResourcePackProfile.PackFactory> { protected PackOpenerImpl(SymlinkFinder symlinkFinder) { super(symlinkFinder); }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     protected ResourcePackProfile.PackFactory openZip(Path path) {
/* 108 */       FileSystem fileSystem = path.getFileSystem();
/* 109 */       if (fileSystem == FileSystems.getDefault() || fileSystem instanceof net.minecraft.resource.fs.ResourceFileSystem)
/*     */       {
/*     */ 
/*     */         
/* 113 */         return new ZipResourcePack.ZipBackedFactory(path); } 
/*     */       FileResourcePackProvider.LOGGER.info("Can't open pack archive at {}", path);
/*     */       return null;
/*     */     }
/*     */     protected ResourcePackProfile.PackFactory openDirectory(Path path) {
/* 118 */       return new DirectoryResourcePack.DirectoryBackedFactory(path);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\FileResourcePackProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */