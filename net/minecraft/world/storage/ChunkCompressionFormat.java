/*     */ package net.minecraft.world.storage;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.util.zip.DeflaterOutputStream;
/*     */ import java.util.zip.GZIPInputStream;
/*     */ import java.util.zip.GZIPOutputStream;
/*     */ import java.util.zip.InflaterInputStream;
/*     */ import net.jpountz.lz4.LZ4BlockInputStream;
/*     */ import net.jpountz.lz4.LZ4BlockOutputStream;
/*     */ import net.minecraft.util.FixedBufferInputStream;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkCompressionFormat
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Int2ObjectMap<ChunkCompressionFormat> FORMATS = (Int2ObjectMap<ChunkCompressionFormat>)new Int2ObjectOpenHashMap();
/*     */   private static final Object2ObjectMap<String, ChunkCompressionFormat> FORMAT_BY_NAME = (Object2ObjectMap<String, ChunkCompressionFormat>)new Object2ObjectOpenHashMap();
/*     */   public static final ChunkCompressionFormat GZIP;
/*     */   public static final ChunkCompressionFormat DEFLATE;
/*     */   public static final ChunkCompressionFormat UNCOMPRESSED = add(new ChunkCompressionFormat(3, "none", FixedBufferInputStream::new, BufferedOutputStream::new));
/*     */   public static final ChunkCompressionFormat LZ4;
/*     */   public static final ChunkCompressionFormat CUSTOM = add(new ChunkCompressionFormat(127, null, stream -> {
/*     */           throw new UnsupportedOperationException();
/*     */         }stream -> {
/*     */           throw new UnsupportedOperationException();
/*     */         }));
/*     */   public static final ChunkCompressionFormat DEFAULT_FORMAT = DEFLATE;
/*     */   private static volatile ChunkCompressionFormat currentFormat = DEFAULT_FORMAT;
/*     */   private final int id;
/*     */   @Nullable
/*     */   private final String name;
/*     */   private final Wrapper<InputStream> inputStreamWrapper;
/*     */   private final Wrapper<OutputStream> outputStreamWrapper;
/*     */   
/*     */   private ChunkCompressionFormat(int id, @Nullable String name, Wrapper<InputStream> inputStreamWrapper, Wrapper<OutputStream> outputStreamWrapper) {
/*  61 */     this.id = id;
/*  62 */     this.name = name;
/*  63 */     this.inputStreamWrapper = inputStreamWrapper;
/*  64 */     this.outputStreamWrapper = outputStreamWrapper;
/*     */   }
/*     */   
/*     */   private static ChunkCompressionFormat add(ChunkCompressionFormat version) {
/*  68 */     FORMATS.put(version.id, version);
/*  69 */     if (version.name != null) {
/*  70 */       FORMAT_BY_NAME.put(version.name, version);
/*     */     }
/*     */     
/*  73 */     return version;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static ChunkCompressionFormat get(int id) {
/*  78 */     return (ChunkCompressionFormat)FORMATS.get(id);
/*     */   }
/*     */   
/*     */   public static void setCurrentFormat(String name) {
/*  82 */     ChunkCompressionFormat chunkCompressionFormat = (ChunkCompressionFormat)FORMAT_BY_NAME.get(name);
/*  83 */     if (chunkCompressionFormat != null) {
/*  84 */       currentFormat = chunkCompressionFormat;
/*     */     } else {
/*  86 */       LOGGER.error("Invalid `region-file-compression` value `{}` in server.properties. Please use one of: {}", name, String.join(", ", (Iterable<? extends CharSequence>)FORMAT_BY_NAME.keySet()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ChunkCompressionFormat getCurrentFormat() {
/*  91 */     return currentFormat;
/*     */   }
/*     */   
/*     */   public static boolean exists(int id) {
/*  95 */     return FORMATS.containsKey(id);
/*     */   }
/*     */   
/*     */   public int getId() {
/*  99 */     return this.id;
/*     */   }
/*     */   
/*     */   public OutputStream wrap(OutputStream outputStream) throws IOException {
/* 103 */     return this.outputStreamWrapper.wrap(outputStream);
/*     */   }
/*     */   
/*     */   public InputStream wrap(InputStream inputStream) throws IOException {
/* 107 */     return this.inputStreamWrapper.wrap(inputStream);
/*     */   }
/*     */   
/*     */   static {
/*     */     GZIP = add(new ChunkCompressionFormat(1, null, stream -> new FixedBufferInputStream(new GZIPInputStream(stream)), stream -> new BufferedOutputStream(new GZIPOutputStream(stream))));
/*     */     DEFLATE = add(new ChunkCompressionFormat(2, "deflate", stream -> new FixedBufferInputStream(new InflaterInputStream(stream)), stream -> new BufferedOutputStream(new DeflaterOutputStream(stream))));
/*     */   }
/*     */   
/*     */   static {
/*     */     LZ4 = add(new ChunkCompressionFormat(4, "lz4", stream -> new FixedBufferInputStream((InputStream)new LZ4BlockInputStream(stream)), stream -> new BufferedOutputStream((OutputStream)new LZ4BlockOutputStream(stream))));
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Wrapper<O> {
/*     */     O wrap(O param1O) throws IOException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\ChunkCompressionFormat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */