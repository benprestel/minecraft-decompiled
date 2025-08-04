/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.Closeable;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.FileSystem;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Collector;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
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
/*     */ public class ZipCompressor
/*     */   implements Closeable
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Path file;
/*     */   private final Path temp;
/*     */   private final FileSystem zip;
/*     */   
/*     */   public ZipCompressor(Path file) {
/*  42 */     this.file = file;
/*  43 */     this.temp = file.resolveSibling(file.getFileName().toString() + "_tmp");
/*     */     
/*     */     try {
/*  46 */       this.zip = Util.JAR_FILE_SYSTEM_PROVIDER.newFileSystem(this.temp, (Map<String, ?>)ImmutableMap.of("create", "true"));
/*  47 */     } catch (IOException iOException) {
/*  48 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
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
/*     */   public void write(Path target, String content) {
/*     */     try {
/*  64 */       Path path = this.zip.getPath(File.separator, new String[0]);
/*  65 */       Path path2 = path.resolve(target.toString());
/*  66 */       Files.createDirectories(path2.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/*  67 */       Files.write(path2, content.getBytes(StandardCharsets.UTF_8), new java.nio.file.OpenOption[0]);
/*  68 */     } catch (IOException iOException) {
/*  69 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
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
/*     */   public void copy(Path target, File source) {
/*     */     try {
/*  85 */       Path path = this.zip.getPath(File.separator, new String[0]);
/*  86 */       Path path2 = path.resolve(target.toString());
/*  87 */       Files.createDirectories(path2.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/*  88 */       Files.copy(source.toPath(), path2, new java.nio.file.CopyOption[0]);
/*  89 */     } catch (IOException iOException) {
/*  90 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyAll(Path source) {
/*     */     try {
/* 101 */       Path path = this.zip.getPath(File.separator, new String[0]);
/* 102 */       if (Files.isRegularFile(source, new java.nio.file.LinkOption[0])) {
/* 103 */         Path path2 = path.resolve(source.getParent().relativize(source).toString());
/* 104 */         Files.copy(path2, source, new java.nio.file.CopyOption[0]); return;
/*     */       } 
/* 106 */       Stream<Path> stream = Files.find(source, 2147483647, (path, attributes) -> attributes.isRegularFile(), new java.nio.file.FileVisitOption[0]);
/*     */ 
/*     */       
/* 109 */       try { for (Path path3 : stream.collect((Collector)Collectors.toList())) {
/* 110 */           Path path4 = path.resolve(source.relativize(path3).toString());
/* 111 */           Files.createDirectories(path4.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 112 */           Files.copy(path3, path4, new java.nio.file.CopyOption[0]);
/*     */         } 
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
/* 126 */         if (stream != null) stream.close();  } catch (Throwable throwable) { if (stream != null)
/*     */           try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */             throw throwable; }
/*     */     
/* 130 */     } catch (IOException iOException) {
/* 131 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void close() {
/*     */     try {
/* 137 */       this.zip.close();
/* 138 */       Files.move(this.temp, this.file, new java.nio.file.CopyOption[0]);
/* 139 */       LOGGER.info("Compressed to {}", this.file);
/* 140 */     } catch (IOException iOException) {
/* 141 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ZipCompressor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */