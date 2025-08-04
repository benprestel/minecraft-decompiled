/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.FileSystems;
/*     */ import java.nio.file.Path;
/*     */ import net.minecraft.util.path.SymlinkFinder;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ class PackOpenerImpl
/*     */   extends ResourcePackOpener<ResourcePackProfile.PackFactory>
/*     */ {
/*     */   protected PackOpenerImpl(SymlinkFinder symlinkFinder) {
/* 103 */     super(symlinkFinder);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected ResourcePackProfile.PackFactory openZip(Path path) {
/* 108 */     FileSystem fileSystem = path.getFileSystem();
/* 109 */     if (fileSystem == FileSystems.getDefault() || fileSystem instanceof net.minecraft.resource.fs.ResourceFileSystem)
/*     */     {
/*     */ 
/*     */       
/* 113 */       return new ZipResourcePack.ZipBackedFactory(path); } 
/*     */     FileResourcePackProvider.LOGGER.info("Can't open pack archive at {}", path);
/*     */     return null;
/*     */   }
/*     */   protected ResourcePackProfile.PackFactory openDirectory(Path path) {
/* 118 */     return new DirectoryResourcePack.DirectoryBackedFactory(path);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\FileResourcePackProvider$PackOpenerImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */