/*     */ package net.minecraft.util;
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.google.common.hash.HashFunction;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.io.IOException;
/*     */ import java.net.Proxy;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.time.Instant;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.logging.LogWriter;
/*     */ import net.minecraft.util.path.CacheFiles;
/*     */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class Downloader implements AutoCloseable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int MAX_RETAINED_CACHE_FILES = 20;
/*     */   private final Path directory;
/*     */   private final LogWriter<LogEntry> logWriter;
/*     */   private final SimpleConsecutiveExecutor executor;
/*     */   
/*     */   public Downloader(Path directory) throws IOException {
/*  38 */     this.executor = new SimpleConsecutiveExecutor((Executor)Util.getDownloadWorkerExecutor(), "download-queue"); this.directory = directory;
/*  39 */     PathUtil.createDirectories(directory);
/*  40 */     this.logWriter = LogWriter.create(LogEntry.CODEC, directory.resolve("log.json"));
/*  41 */     CacheFiles.clear(directory, 20);
/*     */   }
/*     */   
/*     */   private DownloadResult download(Config config, Map<UUID, DownloadEntry> entries) {
/*  45 */     DownloadResult downloadResult = new DownloadResult();
/*  46 */     entries.forEach((id, entry) -> {
/*     */           Path path = this.directory.resolve(id.toString());
/*     */           
/*     */           Path path2 = null;
/*     */           
/*     */           try {
/*     */             path2 = NetworkUtils.download(path, entry.url, config.headers, config.hashFunction, entry.hash, config.maxSize, config.proxy, config.listener);
/*     */             downloadResult.downloaded.put(id, path2);
/*  54 */           } catch (Exception exception) {
/*     */             LOGGER.error("Failed to download {}", entry.url, exception);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             downloadResult.failed.add(id);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           try {
/*     */             this.logWriter.write(new LogEntry(id, entry.url.toString(), Instant.now(), Optional.<HashCode>ofNullable(entry.hash).map(HashCode::toString), (path2 != null) ? getFileInfo(path2) : Either.left("download_failed")));
/*  70 */           } catch (Exception exception) {
/*     */             LOGGER.error("Failed to log download of {}", entry.url, exception);
/*     */           } 
/*     */         });
/*     */     
/*  75 */     return downloadResult;
/*     */   }
/*     */   
/*     */   private Either<String, FileInfo> getFileInfo(Path path) {
/*     */     try {
/*  80 */       long l = Files.size(path);
/*  81 */       Path path2 = this.directory.relativize(path);
/*  82 */       return Either.right(new FileInfo(path2.toString(), l));
/*  83 */     } catch (IOException iOException) {
/*  84 */       LOGGER.error("Failed to get file size of {}", path, iOException);
/*  85 */       return Either.left("no_access");
/*     */     } 
/*     */   }
/*     */   
/*     */   public CompletableFuture<DownloadResult> downloadAsync(Config config, Map<UUID, DownloadEntry> entries) {
/*  90 */     Objects.requireNonNull(this.executor); return CompletableFuture.supplyAsync(() -> download(config, map), this.executor::send);
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/*  94 */     this.executor.close();
/*  95 */     this.logWriter.close();
/*     */   } public static final class DownloadResult extends Record { final Map<UUID, Path> downloaded; final Set<UUID> failed; public DownloadResult(Map<UUID, Path> map, Set<UUID> set) {
/*     */       this.downloaded = map;
/*     */       this.failed = set;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$DownloadResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadResult;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$DownloadResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadResult;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$DownloadResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/Downloader$DownloadResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public Map<UUID, Path> downloaded() {
/*     */       return this.downloaded;
/* 107 */     } public DownloadResult() { this(new HashMap<>(), new HashSet<>()); }
/*     */     public Set<UUID> failed() { return this.failed; } }
/*     */   
/*     */   private static final class FileInfo extends Record
/*     */   {
/*     */     private final String name;
/*     */     private final long size; public static final Codec<FileInfo> CODEC; FileInfo(String string, long l) { this.name = string; this.size = l; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$FileInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$FileInfo; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$FileInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$FileInfo; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$FileInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/Downloader$FileInfo;
/* 113 */       //   0	8	1	object	Ljava/lang/Object; } public String name() { return this.name; } public long size() { return this.size; } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("name").forGetter(FileInfo::name), (App)Codec.LONG.fieldOf("size").forGetter(FileInfo::size)).apply((Applicative)instance, FileInfo::new)); }
/*     */      } private static final class LogEntry extends Record { private final UUID id; private final String url; private final Instant time; private final Optional<String> hash; private final Either<String, Downloader.FileInfo> errorOrFileInfo; public static final Codec<LogEntry> CODEC; LogEntry(UUID uUID, String string, Instant instant, Optional<String> optional, Either<String, Downloader.FileInfo> either) {
/*     */       this.id = uUID;
/*     */       this.url = string;
/*     */       this.time = instant;
/*     */       this.hash = optional;
/*     */       this.errorOrFileInfo = either;
/*     */     }
/*     */     static {
/* 122 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.STRING_CODEC.fieldOf("id").forGetter(LogEntry::id), (App)Codec.STRING.fieldOf("url").forGetter(LogEntry::url), (App)Codecs.INSTANT.fieldOf("time").forGetter(LogEntry::time), (App)Codec.STRING.optionalFieldOf("hash").forGetter(LogEntry::hash), (App)Codec.mapEither(Codec.STRING.fieldOf("error"), Downloader.FileInfo.CODEC.fieldOf("file")).forGetter(LogEntry::errorOrFileInfo)).apply((Applicative)instance, LogEntry::new));
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$LogEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$LogEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$LogEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$LogEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$LogEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/Downloader$LogEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public UUID id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     public String url() {
/*     */       return this.url;
/*     */     }
/*     */     
/*     */     public Instant time() {
/*     */       return this.time;
/*     */     }
/*     */     
/*     */     public Optional<String> hash() {
/*     */       return this.hash;
/*     */     }
/*     */     
/*     */     public Either<String, Downloader.FileInfo> errorOrFileInfo() {
/*     */       return this.errorOrFileInfo;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class Config extends Record {
/*     */     final HashFunction hashFunction;
/*     */     final int maxSize;
/*     */     final Map<String, String> headers;
/*     */     final Proxy proxy;
/*     */     final NetworkUtils.DownloadListener listener;
/*     */     
/*     */     public Config(HashFunction hashFunction, int i, Map<String, String> map, Proxy proxy, NetworkUtils.DownloadListener downloadListener) {
/*     */       this.hashFunction = hashFunction;
/*     */       this.maxSize = i;
/*     */       this.headers = map;
/*     */       this.proxy = proxy;
/*     */       this.listener = downloadListener;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$Config;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$Config;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$Config;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$Config;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$Config;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/Downloader$Config;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public HashFunction hashFunction() {
/*     */       return this.hashFunction;
/*     */     }
/*     */     
/*     */     public int maxSize() {
/*     */       return this.maxSize;
/*     */     }
/*     */     
/*     */     public Map<String, String> headers() {
/*     */       return this.headers;
/*     */     }
/*     */     
/*     */     public Proxy proxy() {
/*     */       return this.proxy;
/*     */     }
/*     */     
/*     */     public NetworkUtils.DownloadListener listener() {
/*     */       return this.listener;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class DownloadEntry extends Record {
/*     */     final URL url;
/*     */     @Nullable
/*     */     final HashCode hash;
/*     */     
/*     */     public DownloadEntry(URL uRL, @Nullable HashCode hashCode) {
/*     */       this.url = uRL;
/*     */       this.hash = hashCode;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$DownloadEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$DownloadEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$DownloadEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public URL url() {
/*     */       return this.url;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public HashCode hash() {
/*     */       return this.hash;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Downloader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */