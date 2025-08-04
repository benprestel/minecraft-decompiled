/*     */ package net.minecraft.data;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.google.common.hash.HashingOutputStream;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class SnbtProvider implements DataProvider {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final DataOutput output;
/*     */   private final Iterable<Path> paths;
/*     */   private final List<Tweaker> write;
/*     */   
/*     */   public SnbtProvider(DataOutput output, Iterable<Path> paths) {
/*  30 */     this.write = Lists.newArrayList(); this.output = output;
/*  31 */     this.paths = paths;
/*     */   }
/*     */   
/*     */   public SnbtProvider addWriter(Tweaker tweaker) {
/*  35 */     this.write.add(tweaker);
/*  36 */     return this;
/*     */   }
/*     */   
/*     */   private NbtCompound write(String key, NbtCompound compound) {
/*  40 */     NbtCompound nbtCompound = compound;
/*     */     
/*  42 */     for (Tweaker tweaker : this.write) {
/*  43 */       nbtCompound = tweaker.write(key, nbtCompound);
/*     */     }
/*     */     
/*  46 */     return nbtCompound;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  51 */     Path path = this.output.getPath();
/*  52 */     List<CompletableFuture<?>> list = Lists.newArrayList();
/*     */     
/*  54 */     for (Iterator<Path> iterator = this.paths.iterator(); iterator.hasNext(); ) { Path path2 = iterator.next();
/*  55 */       list.add(CompletableFuture.supplyAsync(() -> {
/*     */               try {
/*     */                 Stream<Path> stream = Files.walk(path, new java.nio.file.FileVisitOption[0]);
/*     */ 
/*     */ 
/*     */                 
/*     */                 try { CompletableFuture<Void> completableFuture = CompletableFuture.allOf((CompletableFuture<?>[])stream.filter(()).map(()).toArray(()));
/*     */ 
/*     */                   
/*     */                   if (stream != null) {
/*     */                     stream.close();
/*     */                   }
/*     */                   
/*     */                   return completableFuture; }
/*  69 */                 catch (Throwable throwable) { if (stream != null) try { stream.close(); } catch (Throwable throwable1)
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
/*  86 */               } catch (Exception exception) {
/*     */                 
/*     */                 throw new RuntimeException("Failed to read structure input directory, aborting", exception);
/*     */               }
/*     */ 
/*     */             
/*  92 */             }Util.getMainWorkerExecutor().named("SnbtToNbt")).thenCompose(future -> future)); }
/*     */ 
/*     */ 
/*     */     
/*  96 */     return Util.combine(list);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 101 */     return "SNBT -> NBT";
/*     */   }
/*     */   
/*     */   private String getFileName(Path root, Path file) {
/* 105 */     String string = root.relativize(file).toString().replaceAll("\\\\", "/");
/* 106 */     return string.substring(0, string.length() - ".snbt".length());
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
/*     */ 
/*     */   
/*     */   private CompressedData toCompressedNbt(Path path, String name) {
/*     */     
/* 123 */     try { BufferedReader bufferedReader = Files.newBufferedReader(path);
/*     */ 
/*     */       
/*     */       try { String string = IOUtils.toString(bufferedReader);
/*     */         
/*     */         NbtCompound nbtCompound = write(name, NbtHelper.fromNbtProviderString(string));
/*     */         
/*     */         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*     */         
/*     */         HashingOutputStream hashingOutputStream = new HashingOutputStream(Hashing.sha1(), byteArrayOutputStream);
/*     */         
/*     */         NbtIo.writeCompressed(nbtCompound, (OutputStream)hashingOutputStream);
/*     */         
/*     */         byte[] bs = byteArrayOutputStream.toByteArray();
/*     */         
/*     */         HashCode hashCode = hashingOutputStream.hash();
/* 139 */         CompressedData compressedData = new CompressedData(name, bs, hashCode);
/* 140 */         if (bufferedReader != null) bufferedReader.close();  return compressedData; } catch (Throwable throwable) { if (bufferedReader != null) try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Throwable throwable)
/* 141 */     { throw new CompressionException(path, throwable); } 
/*     */   }
/*     */   @FunctionalInterface public static interface Tweaker {
/*     */     NbtCompound write(String param1String, NbtCompound param1NbtCompound); }
/*     */   private static final class CompressedData extends Record {
/*     */     final String name; final byte[] bytes; final HashCode sha1; CompressedData(String name, byte[] bytes, HashCode hashCode) { this.name = name; this.bytes = bytes; this.sha1 = hashCode; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/SnbtProvider$CompressedData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/SnbtProvider$CompressedData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/SnbtProvider$CompressedData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData;
/* 146 */       //   0	8	1	object	Ljava/lang/Object; } public String name() { return this.name; } public byte[] bytes() { return this.bytes; } public HashCode sha1() { return this.sha1; } } private void write(DataWriter cache, CompressedData data, Path root) { Path path = root.resolve(data.name + ".nbt");
/*     */     
/*     */     try {
/* 149 */       cache.write(path, data.bytes, data.sha1);
/* 150 */     } catch (IOException iOException) {
/* 151 */       LOGGER.error("Couldn't write structure {} at {}", new Object[] { data.name, path, iOException });
/*     */     }  }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class CompressionException
/*     */     extends RuntimeException
/*     */   {
/*     */     public CompressionException(Path path, Throwable cause) {
/* 160 */       super(path.toAbsolutePath().toString(), cause);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\SnbtProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */