/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.LinkOption;
/*    */ import java.nio.file.NoSuchFileException;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.attribute.BasicFileAttributes;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.path.SymlinkEntry;
/*    */ import net.minecraft.util.path.SymlinkFinder;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class ResourcePackOpener<T> {
/*    */   private final SymlinkFinder symlinkFinder;
/*    */   
/*    */   protected ResourcePackOpener(SymlinkFinder symlinkFinder) {
/* 18 */     this.symlinkFinder = symlinkFinder;
/*    */   }
/*    */   @Nullable
/*    */   public T open(Path path, List<SymlinkEntry> foundSymlinks) throws IOException {
/*    */     BasicFileAttributes basicFileAttributes;
/* 23 */     Path path2 = path;
/*    */ 
/*    */     
/*    */     try {
/* 27 */       basicFileAttributes = Files.readAttributes(path, BasicFileAttributes.class, new LinkOption[] { LinkOption.NOFOLLOW_LINKS });
/* 28 */     } catch (NoSuchFileException noSuchFileException) {
/* 29 */       return null;
/*    */     } 
/*    */     
/* 32 */     if (basicFileAttributes.isSymbolicLink()) {
/* 33 */       this.symlinkFinder.validate(path, foundSymlinks);
/* 34 */       if (!foundSymlinks.isEmpty()) {
/* 35 */         return null;
/*    */       }
/*    */       
/* 38 */       path2 = Files.readSymbolicLink(path);
/* 39 */       basicFileAttributes = Files.readAttributes(path2, BasicFileAttributes.class, new LinkOption[] { LinkOption.NOFOLLOW_LINKS });
/*    */     } 
/*    */     
/* 42 */     if (basicFileAttributes.isDirectory()) {
/* 43 */       this.symlinkFinder.validateRecursively(path2, foundSymlinks);
/* 44 */       if (!foundSymlinks.isEmpty()) {
/* 45 */         return null;
/*    */       }
/* 47 */       return !Files.isRegularFile(path2.resolve("pack.mcmeta"), new LinkOption[0]) ? null : openDirectory(path2);
/*    */     } 
/*    */     
/* 50 */     return (basicFileAttributes.isRegularFile() && path2.getFileName().toString().endsWith(".zip")) ? openZip(path2) : null;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   protected abstract T openZip(Path paramPath) throws IOException;
/*    */   
/*    */   @Nullable
/*    */   protected abstract T openDirectory(Path paramPath) throws IOException;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackOpener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */