/*    */ package net.minecraft.resource.fs;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.file.DirectoryIteratorException;
/*    */ import java.nio.file.DirectoryStream;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Iterator;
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
/*    */   implements DirectoryStream<Path>
/*    */ {
/*    */   null(ResourceFileSystemProvider resourceFileSystemProvider, ResourceFile.Directory directory, DirectoryStream.Filter filter) {}
/*    */   
/*    */   public Iterator<Path> iterator() {
/* 75 */     return this.field_40024.children().values().stream().filter(child -> {
/*    */           try {
/*    */             return filter.accept(child);
/* 78 */           } catch (IOException iOException) {
/*    */             throw new DirectoryIteratorException(iOException);
/*    */           } 
/* 81 */         }).map(child -> child).iterator();
/*    */   }
/*    */   
/*    */   public void close() {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFileSystemProvider$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */