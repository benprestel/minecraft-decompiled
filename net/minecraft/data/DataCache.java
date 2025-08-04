/*     */ package net.minecraft.data;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.google.common.hash.Hashing;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.FileVisitResult;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.SimpleFileVisitor;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.time.LocalDateTime;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import net.minecraft.GameVersion;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DataCache
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String HEADER = "// ";
/*     */   private final Path root;
/*     */   private final Path cachePath;
/*     */   private final String versionName;
/*     */   private final Map<String, CachedData> cachedDatas;
/*     */   
/*     */   private Path getPath(String providerName) {
/*  50 */     return this.cachePath.resolve(Hashing.sha1().hashString(providerName, StandardCharsets.UTF_8).toString());
/*     */   }
/*     */ 
/*     */   
/*  54 */   private final Set<String> dataWriters = new HashSet<>(); final Set<Path> paths = new HashSet<>(); private final int totalSize; private int totalCacheMissCount; public DataCache(Path root, Collection<String> providerNames, GameVersion gameVersion) throws IOException { this.versionName = gameVersion.name();
/*  55 */     this.root = root;
/*  56 */     this.cachePath = root.resolve(".cache");
/*  57 */     Files.createDirectories(this.cachePath, (FileAttribute<?>[])new FileAttribute[0]);
/*  58 */     Map<String, CachedData> map = new HashMap<>();
/*  59 */     int i = 0;
/*     */     
/*  61 */     for (String string : providerNames) {
/*  62 */       Path path = getPath(string);
/*  63 */       this.paths.add(path);
/*  64 */       CachedData cachedData = parseOrCreateCache(root, path);
/*  65 */       map.put(string, cachedData);
/*  66 */       i += cachedData.size();
/*     */     } 
/*     */     
/*  69 */     this.cachedDatas = map;
/*  70 */     this.totalSize = i; }
/*     */ 
/*     */   
/*     */   private static CachedData parseOrCreateCache(Path root, Path dataProviderPath) {
/*  74 */     if (Files.isReadable(dataProviderPath)) {
/*     */       try {
/*  76 */         return CachedData.parseCache(root, dataProviderPath);
/*  77 */       } catch (Exception exception) {
/*  78 */         LOGGER.warn("Failed to parse cache {}, discarding", dataProviderPath, exception);
/*     */       } 
/*     */     }
/*     */     
/*  82 */     return new CachedData("unknown", ImmutableMap.of());
/*     */   }
/*     */   
/*     */   public boolean isVersionDifferent(String providerName) {
/*  86 */     CachedData cachedData = this.cachedDatas.get(providerName);
/*  87 */     return (cachedData == null || !cachedData.version.equals(this.versionName));
/*     */   }
/*     */   
/*     */   public CompletableFuture<RunResult> run(String providerName, Runner runner) {
/*  91 */     CachedData cachedData = this.cachedDatas.get(providerName);
/*  92 */     if (cachedData == null) {
/*  93 */       throw new IllegalStateException("Provider not registered: " + providerName);
/*     */     }
/*  95 */     CachedDataWriter cachedDataWriter = new CachedDataWriter(providerName, this.versionName, cachedData);
/*  96 */     return runner.update(cachedDataWriter).thenApply(void_ -> cachedDataWriter.finish());
/*     */   }
/*     */ 
/*     */   
/*     */   public void store(RunResult runResult) {
/* 101 */     this.cachedDatas.put(runResult.providerName(), runResult.cache());
/* 102 */     this.dataWriters.add(runResult.providerName());
/* 103 */     this.totalCacheMissCount += runResult.cacheMissCount();
/*     */   }
/*     */   
/*     */   public void write() throws IOException {
/* 107 */     Set<Path> set = new HashSet<>();
/* 108 */     this.cachedDatas.forEach((providerName, cachedData) -> {
/*     */           if (this.dataWriters.contains(providerName)) {
/*     */             Path path = getPath(providerName);
/*     */             
/*     */             cachedData.write(this.root, path, DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(LocalDateTime.now()) + "\t" + DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(LocalDateTime.now()));
/*     */           } 
/*     */           set.addAll((Collection)cachedData.data().keySet());
/*     */         });
/* 116 */     set.add(this.root.resolve("version.json"));
/* 117 */     MutableInt mutableInt = new MutableInt();
/* 118 */     MutableInt mutableInt2 = new MutableInt();
/* 119 */     Files.walkFileTree(this.root, new SimpleFileVisitor<Path>(this, mutableInt, set, mutableInt2) {
/*     */           public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
/* 121 */             if (this.field_48465.paths.contains(path)) {
/* 122 */               return FileVisitResult.CONTINUE;
/*     */             }
/* 124 */             this.field_48462.increment();
/* 125 */             if (this.field_48463.contains(path)) {
/* 126 */               return FileVisitResult.CONTINUE;
/*     */             }
/*     */             try {
/* 129 */               Files.delete(path);
/* 130 */             } catch (IOException iOException) {
/* 131 */               DataCache.LOGGER.warn("Failed to delete file {}", path, iOException);
/*     */             } 
/*     */             
/* 134 */             this.field_48464.increment();
/* 135 */             return FileVisitResult.CONTINUE;
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 140 */     LOGGER.info("Caching: total files: {}, old count: {}, new count: {}, removed stale: {}, written: {}", new Object[] { mutableInt, Integer.valueOf(this.totalSize), Integer.valueOf(set.size()), mutableInt2, Integer.valueOf(this.totalCacheMissCount) });
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class CachedData
/*     */     extends Record
/*     */   {
/*     */     final String version;
/*     */     
/*     */     private final ImmutableMap<Path, HashCode> data;
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public HashCode get(Path path) {
/* 154 */       return (HashCode)this.data.get(path);
/*     */     }
/*     */     
/*     */     public int size() {
/* 158 */       return this.data.size();
/*     */     }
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
/*     */     public static CachedData parseCache(Path root, Path dataProviderPath) throws IOException {
/* 179 */       BufferedReader bufferedReader = Files.newBufferedReader(dataProviderPath, StandardCharsets.UTF_8);
/*     */       
/*     */       try {
/*     */         String string = bufferedReader.readLine();
/*     */         
/*     */         if (!string.startsWith("// ")) {
/*     */           throw new IllegalStateException("Missing cache file header");
/*     */         }
/*     */         
/*     */         String[] strings = string.substring("// ".length()).split("\t", 2);
/*     */         String string2 = strings[0];
/*     */         ImmutableMap.Builder<Path, HashCode> builder = ImmutableMap.builder();
/*     */         bufferedReader.lines().forEach(line -> {
/*     */               int i = line.indexOf(' ');
/*     */               builder.put(path.resolve(line.substring(i + 1)), HashCode.fromString(line.substring(0, i)));
/*     */             });
/* 195 */         CachedData cachedData = new CachedData(string2, builder.build()); if (bufferedReader != null) bufferedReader.close();  return cachedData;
/*     */       } catch (Throwable throwable) {
/*     */         if (bufferedReader != null)
/*     */           try {
/*     */             bufferedReader.close();
/*     */           } catch (Throwable throwable1) {
/*     */             throwable.addSuppressed(throwable1);
/*     */           }  
/*     */         throw throwable;
/*     */       } 
/*     */     } CachedData(String string, ImmutableMap<Path, HashCode> immutableMap) {
/*     */       this.version = string;
/*     */       this.data = immutableMap;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/DataCache$CachedData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/DataCache$CachedData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */     }
/*     */     public void write(Path root, Path dataProviderPath, String description) {
/*     */       
/* 215 */       try { BufferedWriter bufferedWriter = Files.newBufferedWriter(dataProviderPath, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */         
/*     */         try { bufferedWriter.write("// ");
/*     */           bufferedWriter.write(this.version);
/*     */           bufferedWriter.write(9);
/*     */           bufferedWriter.write(description);
/*     */           bufferedWriter.newLine();
/*     */           for (UnmodifiableIterator<Map.Entry<Path, HashCode>> unmodifiableIterator = this.data.entrySet().iterator(); unmodifiableIterator.hasNext(); ) {
/*     */             Map.Entry<Path, HashCode> entry = unmodifiableIterator.next();
/*     */             bufferedWriter.write(((HashCode)entry.getValue()).toString());
/*     */             bufferedWriter.write(32);
/*     */             bufferedWriter.write(root.relativize(entry.getKey()).toString());
/*     */             bufferedWriter.newLine();
/*     */           } 
/* 230 */           if (bufferedWriter != null) bufferedWriter.close();  } catch (Throwable throwable) { if (bufferedWriter != null) try { bufferedWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 231 */       { DataCache.LOGGER.warn("Unable write cachefile {}: {}", dataProviderPath, iOException); }
/*     */     
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/DataCache$CachedData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/DataCache$CachedData;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public String version() {
/*     */       return this.version;
/*     */     }
/*     */     public ImmutableMap<Path, HashCode> data() {
/*     */       return this.data;
/*     */     } }
/*     */   private static class CachedDataWriter implements DataWriter { private final String providerName; private final DataCache.CachedData oldCache; private final DataCache.IntermediaryCache newCache;
/* 244 */     private final AtomicInteger cacheMissCount = new AtomicInteger(); private volatile boolean closed; CachedDataWriter(String providerName, String version, DataCache.CachedData oldCache) { this.providerName = providerName;
/* 245 */       this.oldCache = oldCache;
/* 246 */       this.newCache = new DataCache.IntermediaryCache(version); }
/*     */ 
/*     */     
/*     */     private boolean isCacheInvalid(Path path, HashCode hashCode) {
/* 250 */       return (!Objects.equals(this.oldCache.get(path), hashCode) || !Files.exists(path, new java.nio.file.LinkOption[0]));
/*     */     }
/*     */ 
/*     */     
/*     */     public void write(Path path, byte[] data, HashCode hashCode) throws IOException {
/* 255 */       if (this.closed) {
/* 256 */         throw new IllegalStateException("Cannot write to cache as it has already been closed");
/*     */       }
/* 258 */       if (isCacheInvalid(path, hashCode)) {
/* 259 */         this.cacheMissCount.incrementAndGet();
/* 260 */         Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 261 */         Files.write(path, data, new java.nio.file.OpenOption[0]);
/*     */       } 
/*     */       
/* 264 */       this.newCache.put(path, hashCode);
/*     */     }
/*     */ 
/*     */     
/*     */     public DataCache.RunResult finish() {
/* 269 */       this.closed = true;
/* 270 */       return new DataCache.RunResult(this.providerName, this.newCache.toCachedData(), this.cacheMissCount.get());
/*     */     } }
/*     */   
/*     */   private static final class IntermediaryCache extends Record { private final String version;
/*     */     private final ConcurrentMap<Path, HashCode> data;
/*     */     
/* 276 */     IntermediaryCache(String version) { this(version, new ConcurrentHashMap<>()); } private IntermediaryCache(String string, ConcurrentMap<Path, HashCode> concurrentMap) {
/*     */       this.version = string;
/*     */       this.data = concurrentMap;
/*     */     } public void put(Path path, HashCode hashCode) {
/* 280 */       this.data.put(path, hashCode);
/*     */     }
/*     */     
/*     */     public DataCache.CachedData toCachedData() {
/* 284 */       return new DataCache.CachedData(this.version, ImmutableMap.copyOf(this.data));
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/DataCache$IntermediaryCache;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$IntermediaryCache;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/DataCache$IntermediaryCache;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$IntermediaryCache;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/DataCache$IntermediaryCache;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/DataCache$IntermediaryCache;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String version() {
/*     */       return this.version;
/*     */     }
/*     */     
/*     */     public ConcurrentMap<Path, HashCode> data() {
/*     */       return this.data;
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Runner {
/*     */     CompletableFuture<?> update(DataWriter param1DataWriter);
/*     */   }
/*     */   
/*     */   public static final class RunResult extends Record {
/*     */     private final String providerName;
/*     */     private final DataCache.CachedData cache;
/*     */     private final int cacheMissCount;
/*     */     
/*     */     public RunResult(String string, DataCache.CachedData cachedData, int i) {
/*     */       this.providerName = string;
/*     */       this.cache = cachedData;
/*     */       this.cacheMissCount = i;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/DataCache$RunResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$RunResult;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/DataCache$RunResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/data/DataCache$RunResult;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/DataCache$RunResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/data/DataCache$RunResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String providerName() {
/*     */       return this.providerName;
/*     */     }
/*     */     
/*     */     public DataCache.CachedData cache() {
/*     */       return this.cache;
/*     */     }
/*     */     
/*     */     public int cacheMissCount() {
/*     */       return this.cacheMissCount;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */