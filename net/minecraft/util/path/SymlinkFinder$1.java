/*    */ package net.minecraft.util.path;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.file.FileVisitResult;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.SimpleFileVisitor;
/*    */ import java.nio.file.attribute.BasicFileAttributes;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends SimpleFileVisitor<Path>
/*    */ {
/*    */   null(SymlinkFinder symlinkFinder, List list) {}
/*    */   
/*    */   private void validate(Path path, BasicFileAttributes attributes) throws IOException {
/* 65 */     if (attributes.isSymbolicLink()) {
/* 66 */       this.field_44957.validate(path, this.field_44956);
/*    */     }
/*    */   }
/*    */   
/*    */   public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 71 */     validate(path, basicFileAttributes);
/* 72 */     return super.preVisitDirectory(path, basicFileAttributes);
/*    */   }
/*    */   
/*    */   public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 76 */     validate(path, basicFileAttributes);
/* 77 */     return super.visitFile(path, basicFileAttributes);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\SymlinkFinder$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */