/*     */ package net.minecraft.world.storage;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardCopyOption;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class RegionFile implements AutoCloseable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_31418 = 4096;
/*     */   @VisibleForTesting
/*     */   protected static final int SECTOR_DATA_LIMIT = 1024;
/*     */   private static final int field_31419 = 5;
/*     */   private static final int field_31420 = 0;
/*     */   private static final ByteBuffer ZERO = ByteBuffer.allocateDirect(1);
/*     */   private static final String FILE_EXTENSION = ".mcc";
/*     */   private static final int field_31422 = 128;
/*     */   private static final int field_31423 = 256;
/*     */   private static final int field_31424 = 0;
/*     */   final StorageKey storageKey;
/*     */   private final Path path;
/*     */   private final FileChannel channel;
/*     */   private final Path directory;
/*     */   final ChunkCompressionFormat compressionFormat;
/*     */   private final ByteBuffer header;
/*     */   private final IntBuffer sectorData;
/*     */   private final IntBuffer saveTimes;
/*     */   @VisibleForTesting
/*     */   protected final SectorMap sectors;
/*     */   
/*     */   public RegionFile(StorageKey storageKey, Path directory, Path path, boolean dsync) throws IOException {
/*  50 */     this(storageKey, directory, path, ChunkCompressionFormat.getCurrentFormat(), dsync);
/*     */   }
/*     */   
/*     */   public RegionFile(StorageKey storageKey, Path path, Path directory, ChunkCompressionFormat compressionFormat, boolean dsync) throws IOException {
/*  54 */     this.header = ByteBuffer.allocateDirect(8192); this.sectors = new SectorMap(); this.storageKey = storageKey;
/*  55 */     this.path = path;
/*  56 */     this.compressionFormat = compressionFormat;
/*  57 */     if (!Files.isDirectory(directory, new java.nio.file.LinkOption[0])) {
/*  58 */       throw new IllegalArgumentException("Expected directory, got " + String.valueOf(directory.toAbsolutePath()));
/*     */     }
/*  60 */     this.directory = directory;
/*  61 */     this.sectorData = this.header.asIntBuffer();
/*  62 */     this.sectorData.limit(1024);
/*  63 */     this.header.position(4096);
/*  64 */     this.saveTimes = this.header.asIntBuffer();
/*  65 */     if (dsync) {
/*  66 */       this.channel = FileChannel.open(path, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.DSYNC });
/*     */     } else {
/*  68 */       this.channel = FileChannel.open(path, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.READ, StandardOpenOption.WRITE });
/*     */     } 
/*     */     
/*  71 */     this.sectors.allocate(0, 2);
/*  72 */     this.header.position(0);
/*  73 */     int i = this.channel.read(this.header, 0L);
/*  74 */     if (i != -1) {
/*  75 */       if (i != 8192) {
/*  76 */         LOGGER.warn("Region file {} has truncated header: {}", path, Integer.valueOf(i));
/*     */       }
/*     */       
/*  79 */       long l = Files.size(path);
/*     */       
/*  81 */       for (int j = 0; j < 1024; j++) {
/*  82 */         int k = this.sectorData.get(j);
/*  83 */         if (k != 0) {
/*  84 */           int m = getOffset(k);
/*  85 */           int n = getSize(k);
/*  86 */           if (m < 2) {
/*  87 */             LOGGER.warn("Region file {} has invalid sector at index: {}; sector {} overlaps with header", new Object[] { path, Integer.valueOf(j), Integer.valueOf(m) });
/*  88 */             this.sectorData.put(j, 0);
/*  89 */           } else if (n == 0) {
/*  90 */             LOGGER.warn("Region file {} has an invalid sector at index: {}; size has to be > 0", path, Integer.valueOf(j));
/*  91 */             this.sectorData.put(j, 0);
/*  92 */           } else if (m * 4096L > l) {
/*  93 */             LOGGER.warn("Region file {} has an invalid sector at index: {}; sector {} is out of bounds", new Object[] { path, Integer.valueOf(j), Integer.valueOf(m) });
/*  94 */             this.sectorData.put(j, 0);
/*     */           } else {
/*  96 */             this.sectors.allocate(m, n);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Path getPath() {
/* 105 */     return this.path;
/*     */   }
/*     */   
/*     */   private Path getExternalChunkPath(ChunkPos chunkPos) {
/* 109 */     String string = "c." + chunkPos.x + "." + chunkPos.z + ".mcc";
/* 110 */     return this.directory.resolve(string);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public synchronized DataInputStream getChunkInputStream(ChunkPos pos) throws IOException {
/* 115 */     int i = getSectorData(pos);
/* 116 */     if (i == 0) {
/* 117 */       return null;
/*     */     }
/* 119 */     int j = getOffset(i);
/* 120 */     int k = getSize(i);
/* 121 */     int l = k * 4096;
/* 122 */     ByteBuffer byteBuffer = ByteBuffer.allocate(l);
/* 123 */     this.channel.read(byteBuffer, (j * 4096));
/* 124 */     byteBuffer.flip();
/* 125 */     if (byteBuffer.remaining() < 5) {
/* 126 */       LOGGER.error("Chunk {} header is truncated: expected {} but read {}", new Object[] { pos, Integer.valueOf(l), Integer.valueOf(byteBuffer.remaining()) });
/* 127 */       return null;
/*     */     } 
/* 129 */     int m = byteBuffer.getInt();
/* 130 */     byte b = byteBuffer.get();
/* 131 */     if (m == 0) {
/* 132 */       LOGGER.warn("Chunk {} is allocated, but stream is missing", pos);
/* 133 */       return null;
/*     */     } 
/* 135 */     int n = m - 1;
/* 136 */     if (hasChunkStreamVersionId(b)) {
/* 137 */       if (n != 0) {
/* 138 */         LOGGER.warn("Chunk has both internal and external streams");
/*     */       }
/*     */       
/* 141 */       return getInputStream(pos, getChunkStreamVersionId(b));
/* 142 */     }  if (n > byteBuffer.remaining()) {
/* 143 */       LOGGER.error("Chunk {} stream is truncated: expected {} but read {}", new Object[] { pos, Integer.valueOf(n), Integer.valueOf(byteBuffer.remaining()) });
/* 144 */       return null;
/* 145 */     }  if (n < 0) {
/* 146 */       LOGGER.error("Declared size {} of chunk {} is negative", Integer.valueOf(m), pos);
/* 147 */       return null;
/*     */     } 
/* 149 */     FlightProfiler.INSTANCE.onChunkRegionRead(this.storageKey, pos, this.compressionFormat, n);
/* 150 */     return decompress(pos, b, getInputStream(byteBuffer, n));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getEpochTimeSeconds() {
/* 158 */     return (int)(Util.getEpochTimeMs() / 1000L);
/*     */   }
/*     */   
/*     */   private static boolean hasChunkStreamVersionId(byte flags) {
/* 162 */     return ((flags & 0x80) != 0);
/*     */   }
/*     */   
/*     */   private static byte getChunkStreamVersionId(byte flags) {
/* 166 */     return (byte)(flags & 0xFFFFFF7F);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private DataInputStream decompress(ChunkPos pos, byte flags, InputStream stream) throws IOException {
/* 171 */     ChunkCompressionFormat chunkCompressionFormat = ChunkCompressionFormat.get(flags);
/* 172 */     if (chunkCompressionFormat == ChunkCompressionFormat.CUSTOM) {
/* 173 */       String string = (new DataInputStream(stream)).readUTF();
/* 174 */       Identifier identifier = Identifier.tryParse(string);
/* 175 */       if (identifier != null) {
/* 176 */         LOGGER.error("Unrecognized custom compression {}", identifier);
/* 177 */         return null;
/*     */       } 
/* 179 */       LOGGER.error("Invalid custom compression id {}", string);
/* 180 */       return null;
/*     */     } 
/* 182 */     if (chunkCompressionFormat == null) {
/* 183 */       LOGGER.error("Chunk {} has invalid chunk stream version {}", pos, Byte.valueOf(flags));
/* 184 */       return null;
/*     */     } 
/* 186 */     return new DataInputStream(chunkCompressionFormat.wrap(stream));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private DataInputStream getInputStream(ChunkPos pos, byte flags) throws IOException {
/* 192 */     Path path = getExternalChunkPath(pos);
/* 193 */     if (!Files.isRegularFile(path, new java.nio.file.LinkOption[0])) {
/* 194 */       LOGGER.error("External chunk path {} is not file", path);
/* 195 */       return null;
/*     */     } 
/* 197 */     return decompress(pos, flags, Files.newInputStream(path, new OpenOption[0]));
/*     */   }
/*     */ 
/*     */   
/*     */   private static ByteArrayInputStream getInputStream(ByteBuffer buffer, int length) {
/* 202 */     return new ByteArrayInputStream(buffer.array(), buffer.position(), length);
/*     */   }
/*     */   
/*     */   private int packSectorData(int offset, int size) {
/* 206 */     return offset << 8 | size;
/*     */   }
/*     */   
/*     */   private static int getSize(int sectorData) {
/* 210 */     return sectorData & 0xFF;
/*     */   }
/*     */   
/*     */   private static int getOffset(int sectorData) {
/* 214 */     return sectorData >> 8 & 0xFFFFFF;
/*     */   }
/*     */   
/*     */   private static int getSectorCount(int byteCount) {
/* 218 */     return (byteCount + 4096 - 1) / 4096;
/*     */   }
/*     */   
/*     */   public boolean isChunkValid(ChunkPos pos) {
/* 222 */     int i = getSectorData(pos);
/* 223 */     if (i == 0) {
/* 224 */       return false;
/*     */     }
/* 226 */     int j = getOffset(i);
/* 227 */     int k = getSize(i);
/* 228 */     ByteBuffer byteBuffer = ByteBuffer.allocate(5);
/*     */     
/*     */     try {
/* 231 */       this.channel.read(byteBuffer, (j * 4096));
/* 232 */       byteBuffer.flip();
/* 233 */       if (byteBuffer.remaining() != 5) {
/* 234 */         return false;
/*     */       }
/* 236 */       int l = byteBuffer.getInt();
/* 237 */       byte b = byteBuffer.get();
/* 238 */       if (hasChunkStreamVersionId(b)) {
/* 239 */         if (!ChunkCompressionFormat.exists(getChunkStreamVersionId(b))) {
/* 240 */           return false;
/*     */         }
/*     */         
/* 243 */         if (!Files.isRegularFile(getExternalChunkPath(pos), new java.nio.file.LinkOption[0])) {
/* 244 */           return false;
/*     */         }
/*     */       } else {
/* 247 */         if (!ChunkCompressionFormat.exists(b)) {
/* 248 */           return false;
/*     */         }
/*     */         
/* 251 */         if (l == 0) {
/* 252 */           return false;
/*     */         }
/*     */         
/* 255 */         int m = l - 1;
/* 256 */         if (m < 0 || m > 4096 * k) {
/* 257 */           return false;
/*     */         
/*     */         }
/*     */       }
/*     */     
/*     */     }
/* 263 */     catch (IOException iOException) {
/* 264 */       return false;
/*     */     } 
/*     */     return true;
/*     */   }
/*     */   
/*     */   public DataOutputStream getChunkOutputStream(ChunkPos pos) throws IOException {
/* 270 */     return new DataOutputStream(this.compressionFormat.wrap(new ChunkBuffer(this, pos)));
/*     */   }
/*     */   
/*     */   public void sync() throws IOException {
/* 274 */     this.channel.force(true);
/*     */   }
/*     */   
/*     */   public void delete(ChunkPos pos) throws IOException {
/* 278 */     int i = getIndex(pos);
/* 279 */     int j = this.sectorData.get(i);
/* 280 */     if (j == 0)
/* 281 */       return;  this.sectorData.put(i, 0);
/* 282 */     this.saveTimes.put(i, getEpochTimeSeconds());
/* 283 */     writeHeader();
/* 284 */     Files.deleteIfExists(getExternalChunkPath(pos));
/* 285 */     this.sectors.free(getOffset(j), getSize(j));
/*     */   }
/*     */   protected synchronized void writeChunk(ChunkPos pos, ByteBuffer buf) throws IOException {
/*     */     int o;
/*     */     OutputAction outputAction;
/* 290 */     int i = getIndex(pos);
/* 291 */     int j = this.sectorData.get(i);
/* 292 */     int k = getOffset(j);
/* 293 */     int l = getSize(j);
/* 294 */     int m = buf.remaining();
/* 295 */     int n = getSectorCount(m);
/*     */ 
/*     */     
/* 298 */     if (n >= 256) {
/* 299 */       Path path = getExternalChunkPath(pos);
/* 300 */       LOGGER.warn("Saving oversized chunk {} ({} bytes} to external file {}", new Object[] { pos, Integer.valueOf(m), path });
/* 301 */       n = 1;
/* 302 */       o = this.sectors.allocate(n);
/* 303 */       outputAction = writeSafely(path, buf);
/* 304 */       ByteBuffer byteBuffer = getHeaderBuf();
/* 305 */       this.channel.write(byteBuffer, (o * 4096));
/*     */     } else {
/* 307 */       o = this.sectors.allocate(n);
/* 308 */       outputAction = (() -> Files.deleteIfExists(getExternalChunkPath(chunkPos)));
/* 309 */       this.channel.write(buf, (o * 4096));
/*     */     } 
/*     */     
/* 312 */     this.sectorData.put(i, packSectorData(o, n));
/* 313 */     this.saveTimes.put(i, getEpochTimeSeconds());
/* 314 */     writeHeader();
/* 315 */     outputAction.run();
/* 316 */     if (k != 0) {
/* 317 */       this.sectors.free(k, l);
/*     */     }
/*     */   }
/*     */   
/*     */   private ByteBuffer getHeaderBuf() {
/* 322 */     ByteBuffer byteBuffer = ByteBuffer.allocate(5);
/* 323 */     byteBuffer.putInt(1);
/* 324 */     byteBuffer.put((byte)(this.compressionFormat.getId() | 0x80));
/* 325 */     byteBuffer.flip();
/* 326 */     return byteBuffer;
/*     */   }
/*     */   
/*     */   private OutputAction writeSafely(Path path, ByteBuffer buf) throws IOException {
/* 330 */     Path path2 = Files.createTempFile(this.directory, "tmp", null, (FileAttribute<?>[])new FileAttribute[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     FileChannel fileChannel = FileChannel.open(path2, new OpenOption[] { StandardOpenOption.CREATE, StandardOpenOption.WRITE });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { buf.position(5);
/*     */ 
/*     */ 
/*     */       
/*     */       fileChannel.write(buf);
/*     */ 
/*     */       
/* 348 */       if (fileChannel != null) fileChannel.close();  } catch (Throwable throwable) { if (fileChannel != null)
/*     */         try { fileChannel.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 352 */      return () -> Files.move(path, path2, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/*     */   }
/*     */   
/*     */   private void writeHeader() throws IOException {
/* 356 */     this.header.position(0);
/* 357 */     this.channel.write(this.header, 0L);
/*     */   }
/*     */   
/*     */   private int getSectorData(ChunkPos pos) {
/* 361 */     return this.sectorData.get(getIndex(pos));
/*     */   }
/*     */   
/*     */   public boolean hasChunk(ChunkPos pos) {
/* 365 */     return (getSectorData(pos) != 0);
/*     */   }
/*     */   
/*     */   private static int getIndex(ChunkPos pos) {
/* 369 */     return pos.getRegionRelativeX() + pos.getRegionRelativeZ() * 32;
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/*     */     try {
/* 374 */       fillLastSector();
/*     */     } finally {
/*     */       try {
/* 377 */         this.channel.force(true);
/*     */       } finally {
/* 379 */         this.channel.close();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void fillLastSector() throws IOException {
/* 385 */     int i = (int)this.channel.size();
/* 386 */     int j = getSectorCount(i) * 4096;
/* 387 */     if (i != j) {
/* 388 */       ByteBuffer byteBuffer = ZERO.duplicate();
/* 389 */       byteBuffer.position(0);
/* 390 */       this.channel.write(byteBuffer, (j - 1));
/*     */     } 
/*     */   }
/*     */   
/*     */   private class ChunkBuffer extends ByteArrayOutputStream {
/*     */     private final ChunkPos pos;
/*     */     
/*     */     public ChunkBuffer(RegionFile regionFile, ChunkPos pos) {
/* 398 */       super(8096);
/* 399 */       write(0);
/* 400 */       write(0);
/* 401 */       write(0);
/* 402 */       write(0);
/* 403 */       write(regionFile.compressionFormat.getId());
/* 404 */       this.pos = pos;
/*     */     }
/*     */     
/*     */     public void close() throws IOException {
/* 408 */       ByteBuffer byteBuffer = ByteBuffer.wrap(this.buf, 0, this.count);
/* 409 */       int i = this.count - 5 + 1;
/* 410 */       FlightProfiler.INSTANCE.onChunkRegionWrite(this.field_13035.storageKey, this.pos, this.field_13035.compressionFormat, i);
/* 411 */       byteBuffer.putInt(0, i);
/* 412 */       this.field_13035.writeChunk(this.pos, byteBuffer);
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface OutputAction {
/*     */     void run() throws IOException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\RegionFile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */