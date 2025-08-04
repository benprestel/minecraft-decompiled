/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.util.zip.ZipEntry;
/*    */ import java.util.zip.ZipFile;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface InputSupplier<T> {
/*    */   static InputSupplier<InputStream> create(Path path) {
/* 13 */     return () -> Files.newInputStream(path, new java.nio.file.OpenOption[0]);
/*    */   }
/*    */   
/*    */   static InputSupplier<InputStream> create(ZipFile zipFile, ZipEntry zipEntry) {
/* 17 */     return () -> zipFile.getInputStream(zipEntry);
/*    */   }
/*    */   
/*    */   T get() throws IOException;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\InputSupplier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */