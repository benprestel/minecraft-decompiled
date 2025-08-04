/*    */ package net.minecraft.util.path;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.file.FileVisitResult;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.LinkOption;
/*    */ import java.nio.file.NoSuchFileException;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.PathMatcher;
/*    */ import java.nio.file.SimpleFileVisitor;
/*    */ import java.nio.file.attribute.BasicFileAttributes;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class SymlinkFinder {
/*    */   private final PathMatcher matcher;
/*    */   
/*    */   public SymlinkFinder(PathMatcher matcher) {
/* 19 */     this.matcher = matcher;
/*    */   }
/*    */   
/*    */   public void validate(Path path, List<SymlinkEntry> results) throws IOException {
/* 23 */     Path path2 = Files.readSymbolicLink(path);
/* 24 */     if (!this.matcher.matches(path2)) {
/* 25 */       results.add(new SymlinkEntry(path, path2));
/*    */     }
/*    */   }
/*    */   
/*    */   public List<SymlinkEntry> validate(Path path) throws IOException {
/* 30 */     List<SymlinkEntry> list = new ArrayList<>();
/* 31 */     validate(path, list);
/* 32 */     return list;
/*    */   }
/*    */   public List<SymlinkEntry> collect(Path path, boolean resolveSymlink) throws IOException {
/*    */     BasicFileAttributes basicFileAttributes;
/* 36 */     List<SymlinkEntry> list = new ArrayList<>();
/*    */ 
/*    */     
/*    */     try {
/* 40 */       basicFileAttributes = Files.readAttributes(path, BasicFileAttributes.class, new LinkOption[] { LinkOption.NOFOLLOW_LINKS });
/* 41 */     } catch (NoSuchFileException noSuchFileException) {
/* 42 */       return list;
/*    */     } 
/*    */     
/* 45 */     if (basicFileAttributes.isRegularFile()) {
/* 46 */       throw new IOException("Path " + String.valueOf(path) + " is not a directory");
/*    */     }
/* 48 */     if (basicFileAttributes.isSymbolicLink())
/* 49 */       if (resolveSymlink) {
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 54 */         path = Files.readSymbolicLink(path);
/*    */       } else {
/*    */         validate(path, list); return list;
/* 57 */       }   validateRecursively(path, list);
/* 58 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public void validateRecursively(Path path, List<SymlinkEntry> results) throws IOException {
/* 63 */     Files.walkFileTree(path, new SimpleFileVisitor<Path>(this, results) {
/*    */           private void validate(Path path, BasicFileAttributes attributes) throws IOException {
/* 65 */             if (attributes.isSymbolicLink()) {
/* 66 */               this.field_44957.validate(path, this.field_44956);
/*    */             }
/*    */           }
/*    */           
/*    */           public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 71 */             validate(path, basicFileAttributes);
/* 72 */             return super.preVisitDirectory(path, basicFileAttributes);
/*    */           }
/*    */           
/*    */           public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 76 */             validate(path, basicFileAttributes);
/* 77 */             return super.visitFile(path, basicFileAttributes);
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\SymlinkFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */