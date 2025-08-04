/*     */ package net.minecraft.util.logging;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.Reader;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.channels.FileLock;
/*     */ import java.nio.channels.ReadableByteChannel;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.time.LocalDate;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.zip.GZIPInputStream;
/*     */ import java.util.zip.GZIPOutputStream;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class LogFileCompressor {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int COMPRESSION_BUFFER_SIZE = 4096;
/*     */   private static final String GZ_EXTENSION = ".gz";
/*     */   private final Path directory;
/*     */   private final String extension;
/*     */   
/*     */   private LogFileCompressor(Path directory, String extension) {
/*  41 */     this.directory = directory;
/*  42 */     this.extension = extension;
/*     */   }
/*     */   
/*     */   public static LogFileCompressor create(Path directory, String extension) throws IOException {
/*  46 */     Files.createDirectories(directory, (FileAttribute<?>[])new FileAttribute[0]);
/*  47 */     return new LogFileCompressor(directory, extension);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LogFileIterable getAll() throws IOException
/*     */   {
/*  58 */     Stream<Path> stream = Files.list(this.directory);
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
/*  74 */     try { LogFileIterable logFileIterable = new LogFileIterable(stream.filter(path -> Files.isRegularFile(path, new java.nio.file.LinkOption[0])).map(this::get).filter(Objects::nonNull).toList()); if (stream != null) stream.close();  return logFileIterable; }
/*     */     catch (Throwable throwable) { if (stream != null)
/*     */         try { stream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/*  79 */      } @Nullable private LogFile get(Path path) { String string = path.getFileName().toString();
/*  80 */     int i = string.indexOf('.');
/*  81 */     if (i == -1) {
/*  82 */       return null;
/*     */     }
/*  84 */     LogId logId = LogId.fromFileName(string.substring(0, i));
/*  85 */     if (logId != null) {
/*  86 */       String string2 = string.substring(i);
/*  87 */       if (string2.equals(this.extension)) {
/*  88 */         return new Uncompressed(path, logId);
/*     */       }
/*     */       
/*  91 */       if (string2.equals(this.extension + ".gz")) {
/*  92 */         return new Compressed(path, logId);
/*     */       }
/*     */     } 
/*     */     
/*  96 */     return null; }
/*     */ 
/*     */ 
/*     */   
/*     */   static void compress(Path from, Path to) throws IOException {
/* 101 */     if (Files.exists(to, new java.nio.file.LinkOption[0])) {
/* 102 */       throw new IOException("Compressed target file already exists: " + String.valueOf(to));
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
/* 114 */     FileChannel fileChannel = FileChannel.open(from, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.READ });
/*     */ 
/*     */     
/*     */     try { FileLock fileLock = fileChannel.tryLock();
/*     */       
/*     */       if (fileLock == null) {
/*     */         throw new IOException("Raw log file is already locked, cannot compress: " + String.valueOf(from));
/*     */       }
/*     */       
/*     */       compress(fileChannel, to);
/*     */       
/*     */       fileChannel.truncate(0L);
/* 126 */       if (fileChannel != null) fileChannel.close();  } catch (Throwable throwable) { if (fileChannel != null)
/*     */         try { fileChannel.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 130 */      Files.delete(from);
/*     */   }
/*     */   
/*     */   private static void compress(ReadableByteChannel source, Path outputPath) throws IOException
/*     */   {
/* 135 */     OutputStream outputStream = new GZIPOutputStream(Files.newOutputStream(outputPath, new OpenOption[0]));
/*     */ 
/*     */     
/* 138 */     try { byte[] bs = new byte[4096];
/* 139 */       ByteBuffer byteBuffer = ByteBuffer.wrap(bs);
/*     */       
/* 141 */       while (source.read(byteBuffer) >= 0) {
/* 142 */         byteBuffer.flip();
/* 143 */         outputStream.write(bs, 0, byteBuffer.limit());
/* 144 */         byteBuffer.clear();
/*     */       } 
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
/* 156 */       outputStream.close(); }
/*     */     catch (Throwable throwable) { try { outputStream.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 160 */      } public Uncompressed createLogFile(LocalDate date) throws IOException { LogId logId; int i = 1;
/* 161 */     Set<LogId> set = getAll().toIdSet();
/*     */ 
/*     */     
/*     */     do {
/* 165 */       logId = new LogId(date, i++);
/* 166 */     } while (set.contains(logId));
/*     */     
/* 168 */     Uncompressed uncompressed = new Uncompressed(this.directory.resolve(logId.getFileName(this.extension)), logId);
/* 169 */     Files.createFile(uncompressed.path(), (FileAttribute<?>[])new FileAttribute[0]);
/* 170 */     return uncompressed; }
/*     */    public static final class Compressed extends Record implements LogFile { private final Path path; private final LogFileCompressor.LogId id; public Compressed(Path path, LogFileCompressor.LogId logId) {
/*     */       this.path = path;
/*     */       this.id = logId;
/*     */     }
/*     */     @Nullable
/*     */     public Reader getReader() throws IOException {
/* 177 */       return !Files.exists(this.path, new java.nio.file.LinkOption[0]) ? null : new BufferedReader(new InputStreamReader(new GZIPInputStream(Files.newInputStream(this.path, new OpenOption[0]))));
/*     */     }
/*     */ 
/*     */     
/*     */     public Compressed compress() {
/* 182 */       return this;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/logging/LogFileCompressor$Compressed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Compressed;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/logging/LogFileCompressor$Compressed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Compressed;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/logging/LogFileCompressor$Compressed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Compressed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public Path path() {
/*     */       return this.path;
/*     */     }
/*     */     public LogFileCompressor.LogId id() {
/*     */       return this.id;
/*     */     } }
/*     */   public static class LogFileIterable implements Iterable<LogFile> { private final List<LogFileCompressor.LogFile> logs;
/*     */     LogFileIterable(List<LogFileCompressor.LogFile> logs) {
/* 201 */       this.logs = new ArrayList<>(logs);
/*     */     }
/*     */     
/*     */     public LogFileIterable removeExpired(LocalDate currentDate, int retentionDays) {
/* 205 */       this.logs.removeIf(log -> {
/*     */             LogFileCompressor.LogId logId = log.id();
/*     */             LocalDate localDate2 = logId.date().plusDays(i);
/*     */             if (!localDate.isBefore(localDate2)) {
/*     */               try {
/*     */                 Files.delete(log.path());
/*     */                 return true;
/* 212 */               } catch (IOException iOException) {
/*     */                 LogFileCompressor.LOGGER.warn("Failed to delete expired event log file: {}", log.path(), iOException);
/*     */               } 
/*     */             }
/*     */             
/*     */             return false;
/*     */           });
/* 219 */       return this;
/*     */     }
/*     */     
/*     */     public LogFileIterable compressAll() {
/* 223 */       ListIterator<LogFileCompressor.LogFile> listIterator = this.logs.listIterator();
/*     */       
/* 225 */       while (listIterator.hasNext()) {
/* 226 */         LogFileCompressor.LogFile logFile = listIterator.next();
/*     */         
/*     */         try {
/* 229 */           listIterator.set(logFile.compress());
/* 230 */         } catch (IOException iOException) {
/* 231 */           LogFileCompressor.LOGGER.warn("Failed to compress event log file: {}", logFile.path(), iOException);
/*     */         } 
/*     */       } 
/*     */       
/* 235 */       return this;
/*     */     }
/*     */     
/*     */     public Iterator<LogFileCompressor.LogFile> iterator() {
/* 239 */       return this.logs.iterator();
/*     */     }
/*     */     
/*     */     public Stream<LogFileCompressor.LogFile> stream() {
/* 243 */       return this.logs.stream();
/*     */     }
/*     */     
/*     */     public Set<LogFileCompressor.LogId> toIdSet() {
/* 247 */       return (Set<LogFileCompressor.LogId>)this.logs.stream().map(LogFileCompressor.LogFile::id).collect(Collectors.toSet());
/*     */     } }
/*     */   public static final class LogId extends Record { private final LocalDate date; private final int index; private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.BASIC_ISO_DATE;
/*     */     public LogId(LocalDate localDate, int i) {
/*     */       this.date = localDate;
/*     */       this.index = i;
/*     */     }
/*     */     @Nullable
/*     */     public static LogId fromFileName(String fileName) {
/* 256 */       int i = fileName.indexOf("-");
/* 257 */       if (i == -1) {
/* 258 */         return null;
/*     */       }
/* 260 */       String string = fileName.substring(0, i);
/* 261 */       String string2 = fileName.substring(i + 1);
/*     */       
/*     */       try {
/* 264 */         return new LogId(LocalDate.parse(string, DATE_TIME_FORMATTER), Integer.parseInt(string2));
/* 265 */       } catch (NumberFormatException|java.time.format.DateTimeParseException runtimeException) {
/* 266 */         return null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 272 */       return DATE_TIME_FORMATTER.format(this.date) + "-" + DATE_TIME_FORMATTER.format(this.date);
/*     */     }
/*     */ 
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/logging/LogFileCompressor$LogId;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/logging/LogFileCompressor$LogId;
/*     */     }
/*     */ 
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/logging/LogFileCompressor$LogId;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/logging/LogFileCompressor$LogId;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */ 
/*     */     
/*     */     public LocalDate date() {
/*     */       return this.date;
/*     */     }
/*     */     
/*     */     public int index() {
/*     */       return this.index;
/*     */     }
/*     */     
/*     */     public String getFileName(String extension) {
/* 295 */       return String.valueOf(this) + String.valueOf(this); } } public static final class Uncompressed extends Record implements LogFile { public LogFileCompressor.Compressed compress() throws IOException { Path path = this.path.resolveSibling(this.path.getFileName().toString() + ".gz"); LogFileCompressor.compress(this.path, path); return new LogFileCompressor.Compressed(path, this.id); }
/*     */ 
/*     */     
/*     */     private final Path path;
/*     */     private final LogFileCompressor.LogId id;
/*     */     
/*     */     public Uncompressed(Path path, LogFileCompressor.LogId logId) {
/*     */       this.path = path;
/*     */       this.id = logId;
/*     */     }
/*     */     
/*     */     public FileChannel open() throws IOException {
/*     */       return FileChannel.open(this.path, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.READ });
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Reader getReader() throws IOException {
/*     */       return Files.exists(this.path, new java.nio.file.LinkOption[0]) ? Files.newBufferedReader(this.path) : null;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/logging/LogFileCompressor$Uncompressed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Path path() {
/*     */       return this.path;
/*     */     }
/*     */     
/*     */     public LogFileCompressor.LogId id() {
/*     */       return this.id;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface LogFile {
/*     */     Path path();
/*     */     
/*     */     LogFileCompressor.LogId id();
/*     */     
/*     */     @Nullable
/*     */     Reader getReader() throws IOException;
/*     */     
/*     */     LogFileCompressor.Compressed compress() throws IOException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogFileCompressor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */