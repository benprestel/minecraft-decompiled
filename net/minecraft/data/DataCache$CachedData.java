/*     */ package net.minecraft.data;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.google.common.hash.HashCode;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Map;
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
/*     */ final class CachedData
/*     */   extends Record
/*     */ {
/*     */   final String version;
/*     */   private final ImmutableMap<Path, HashCode> data;
/*     */   
/*     */   @Nullable
/*     */   public HashCode get(Path path) {
/* 154 */     return (HashCode)this.data.get(path);
/*     */   }
/*     */   
/*     */   public int size() {
/* 158 */     return this.data.size();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CachedData parseCache(Path root, Path dataProviderPath) throws IOException {
/* 179 */     BufferedReader bufferedReader = Files.newBufferedReader(dataProviderPath, StandardCharsets.UTF_8);
/*     */     
/*     */     try {
/*     */       String string = bufferedReader.readLine();
/*     */       
/*     */       if (!string.startsWith("// ")) {
/*     */         throw new IllegalStateException("Missing cache file header");
/*     */       }
/*     */       
/*     */       String[] strings = string.substring("// ".length()).split("\t", 2);
/*     */       String string2 = strings[0];
/*     */       ImmutableMap.Builder<Path, HashCode> builder = ImmutableMap.builder();
/*     */       bufferedReader.lines().forEach(line -> {
/*     */             int i = line.indexOf(' ');
/*     */             builder.put(path.resolve(line.substring(i + 1)), HashCode.fromString(line.substring(0, i)));
/*     */           });
/* 195 */       CachedData cachedData = new CachedData(string2, builder.build()); if (bufferedReader != null) bufferedReader.close();  return cachedData;
/*     */     } catch (Throwable throwable) {
/*     */       if (bufferedReader != null) {
/*     */         try {
/*     */           bufferedReader.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */       }
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void write(Path root, Path dataProviderPath, String description) {
/*     */     
/* 215 */     try { BufferedWriter bufferedWriter = Files.newBufferedWriter(dataProviderPath, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */       
/*     */       try { bufferedWriter.write("// ");
/*     */         bufferedWriter.write(this.version);
/*     */         bufferedWriter.write(9);
/*     */         bufferedWriter.write(description);
/*     */         bufferedWriter.newLine();
/*     */         for (UnmodifiableIterator<Map.Entry<Path, HashCode>> unmodifiableIterator = this.data.entrySet().iterator(); unmodifiableIterator.hasNext(); ) {
/*     */           Map.Entry<Path, HashCode> entry = unmodifiableIterator.next();
/*     */           bufferedWriter.write(((HashCode)entry.getValue()).toString());
/*     */           bufferedWriter.write(32);
/*     */           bufferedWriter.write(root.relativize(entry.getKey()).toString());
/*     */           bufferedWriter.newLine();
/*     */         } 
/* 230 */         if (bufferedWriter != null) bufferedWriter.close();  } catch (Throwable throwable) { if (bufferedWriter != null) try { bufferedWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 231 */     { DataCache.LOGGER.warn("Unable write cachefile {}: {}", dataProviderPath, iOException); }
/*     */   
/*     */   }
/*     */   
/*     */   CachedData(String string, ImmutableMap<Path, HashCode> immutableMap) {
/*     */     this.version = string;
/*     */     this.data = immutableMap;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/DataCache$CachedData;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/DataCache$CachedData;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/DataCache$CachedData;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String version() {
/*     */     return this.version;
/*     */   }
/*     */   
/*     */   public ImmutableMap<Path, HashCode> data() {
/*     */     return this.data;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataCache$CachedData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */