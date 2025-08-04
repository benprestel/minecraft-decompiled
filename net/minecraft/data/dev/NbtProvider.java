/*     */ package net.minecraft.data.dev;
/*     */ import com.google.common.hash.Hashing;
/*     */ import com.google.common.hash.HashingOutputStream;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.util.FixedBufferInputStream;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class NbtProvider implements DataProvider {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Iterable<Path> paths;
/*     */   private final DataOutput output;
/*     */   
/*     */   public NbtProvider(DataOutput output, Collection<Path> paths) {
/*  34 */     this.paths = paths;
/*  35 */     this.output = output;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  40 */     Path path = this.output.getPath();
/*  41 */     List<CompletableFuture<?>> list = new ArrayList<>();
/*     */     
/*  43 */     for (Iterator<Path> iterator = this.paths.iterator(); iterator.hasNext(); ) { Path path2 = iterator.next();
/*  44 */       list.add(CompletableFuture.supplyAsync(() -> {
/*     */               try {
/*     */                 Stream<Path> stream = Files.walk(path, new java.nio.file.FileVisitOption[0]);
/*     */ 
/*     */ 
/*     */                 
/*     */                 try { CompletableFuture<Void> completableFuture = CompletableFuture.allOf((CompletableFuture<?>[])stream.filter(()).map(()).toArray(()));
/*     */                   
/*     */                   if (stream != null) {
/*     */                     stream.close();
/*     */                   }
/*     */                   
/*     */                   return completableFuture; }
/*  57 */                 catch (Throwable throwable) { if (stream != null) try { stream.close(); } catch (Throwable throwable1)
/*     */                     { throwable.addSuppressed(throwable1); }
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
/*     */                   throw throwable; }
/*     */               
/*  74 */               } catch (IOException iOException) {
/*     */                 LOGGER.error("Failed to read structure input directory", iOException);
/*     */ 
/*     */ 
/*     */                 
/*     */                 return CompletableFuture.completedFuture(null);
/*     */               } 
/*  81 */             }Util.getMainWorkerExecutor().named("NbtToSnbt")).thenCompose(future -> future)); }
/*     */ 
/*     */ 
/*     */     
/*  85 */     return CompletableFuture.allOf((CompletableFuture<?>[])list.toArray(i -> new CompletableFuture[i]));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  90 */     return "NBT -> SNBT";
/*     */   }
/*     */   
/*     */   private static String getLocation(Path inputPath, Path filePath) {
/*  94 */     String string = inputPath.relativize(filePath).toString().replaceAll("\\\\", "/");
/*  95 */     return string.substring(0, string.length() - ".nbt".length());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Path convertNbtToSnbt(DataWriter writer, Path inputPath, String filename, Path outputPath) {
/*     */     
/* 101 */     try { InputStream inputStream = Files.newInputStream(inputPath, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */       
/* 105 */       try { FixedBufferInputStream fixedBufferInputStream = new FixedBufferInputStream(inputStream);
/*     */ 
/*     */         
/* 108 */         try { Path path = outputPath.resolve(filename + ".snbt");
/* 109 */           writeTo(writer, path, NbtHelper.toNbtProviderString(NbtIo.readCompressed((InputStream)fixedBufferInputStream, NbtSizeTracker.ofUnlimitedBytes())));
/* 110 */           LOGGER.info("Converted {} from NBT to SNBT", filename);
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
/* 139 */           Path path1 = path;
/* 140 */           fixedBufferInputStream.close(); if (inputStream != null) inputStream.close();  return path1; } catch (Throwable throwable) { try { fixedBufferInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 141 */     { LOGGER.error("Couldn't convert {} from NBT to SNBT at {}", new Object[] { filename, inputPath, iOException });
/* 142 */       return null; }
/*     */   
/*     */   }
/*     */   
/*     */   public static void writeTo(DataWriter writer, Path path, String content) throws IOException {
/* 147 */     ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 148 */     HashingOutputStream hashingOutputStream = new HashingOutputStream(Hashing.sha1(), byteArrayOutputStream);
/* 149 */     hashingOutputStream.write(content.getBytes(StandardCharsets.UTF_8));
/* 150 */     hashingOutputStream.write(10);
/* 151 */     writer.write(path, byteArrayOutputStream.toByteArray(), hashingOutputStream.hash());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\dev\NbtProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */