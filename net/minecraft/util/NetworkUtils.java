/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.hash.Funnels;
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.google.common.hash.HashFunction;
/*     */ import com.google.common.hash.Hasher;
/*     */ import com.google.common.hash.PrimitiveSink;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.Proxy;
/*     */ import java.net.ServerSocket;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.OpenOption;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.StandardOpenOption;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.nio.file.attribute.FileTime;
/*     */ import java.time.Instant;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.OptionalLong;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.apache.commons.io.IOUtils;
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
/*     */ public class NetworkUtils
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public static Path download(Path path, URL url, Map<String, String> headers, HashFunction hashFunction, @Nullable HashCode hashCode, int maxBytes, Proxy proxy, DownloadListener listener) {
/*     */     Path path2;
/*  50 */     HttpURLConnection httpURLConnection = null;
/*  51 */     InputStream inputStream = null;
/*  52 */     listener.onStart();
/*     */     
/*  54 */     if (hashCode != null) {
/*  55 */       path2 = resolve(path, hashCode);
/*     */       
/*     */       try {
/*  58 */         if (validateHash(path2, hashFunction, hashCode)) {
/*  59 */           LOGGER.info("Returning cached file since actual hash matches requested");
/*  60 */           listener.onFinish(true);
/*  61 */           updateModificationTime(path2);
/*  62 */           return path2;
/*     */         } 
/*  64 */       } catch (IOException iOException) {
/*  65 */         LOGGER.warn("Failed to check cached file {}", path2, iOException);
/*     */       } 
/*     */       
/*     */       try {
/*  69 */         LOGGER.warn("Existing file {} not found or had mismatched hash", path2);
/*  70 */         Files.deleteIfExists(path2);
/*  71 */       } catch (IOException iOException) {
/*  72 */         listener.onFinish(false);
/*  73 */         throw new UncheckedIOException("Failed to remove existing file " + String.valueOf(path2), iOException);
/*     */       } 
/*     */     } else {
/*  76 */       path2 = null;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  81 */     try { httpURLConnection = (HttpURLConnection)url.openConnection(proxy);
/*  82 */       httpURLConnection.setInstanceFollowRedirects(true);
/*  83 */       Objects.requireNonNull(httpURLConnection); headers.forEach(httpURLConnection::setRequestProperty);
/*  84 */       inputStream = httpURLConnection.getInputStream();
/*  85 */       long l = httpURLConnection.getContentLengthLong();
/*  86 */       OptionalLong optionalLong = (l != -1L) ? OptionalLong.of(l) : OptionalLong.empty();
/*  87 */       PathUtil.createDirectories(path);
/*  88 */       listener.onContentLength(optionalLong);
/*  89 */       if (optionalLong.isPresent() && optionalLong.getAsLong() > maxBytes) {
/*  90 */         throw new IOException("Filesize is bigger than maximum allowed (file is " + String.valueOf(optionalLong) + ", limit is " + maxBytes + ")");
/*     */       }
/*     */       
/*  93 */       if (path2 != null)
/*     */       
/*     */       { 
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
/* 112 */         HashCode hashCode2 = write(hashFunction, maxBytes, listener, inputStream, path2);
/* 113 */         if (!hashCode2.equals(hashCode)) {
/* 114 */           throw new IOException("Hash of downloaded file (" + String.valueOf(hashCode2) + ") did not match requested (" + String.valueOf(hashCode) + ")");
/*     */         }
/*     */         
/* 117 */         listener.onFinish(true);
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
/* 137 */         return path2; }  Path path3 = Files.createTempFile(path, "download", ".tmp", (FileAttribute<?>[])new FileAttribute[0]); } catch (Throwable throwable) { if (httpURLConnection != null) { InputStream inputStream2 = httpURLConnection.getErrorStream(); if (inputStream2 != null)
/*     */           try { LOGGER.error("HTTP response error: {}", IOUtils.toString(inputStream2, StandardCharsets.UTF_8)); } catch (Exception exception) { LOGGER.error("Failed to read response from server"); }
/*     */             }
/*     */        listener.onFinish(false); throw new IllegalStateException("Failed to download file " + String.valueOf(url), throwable); }
/*     */     finally { IOUtils.closeQuietly(inputStream); }
/* 142 */      } private static void updateModificationTime(Path path) { try { Files.setLastModifiedTime(path, FileTime.from(Instant.now())); }
/* 143 */     catch (IOException iOException)
/* 144 */     { LOGGER.warn("Failed to update modification time of {}", path, iOException); }
/*     */      }
/*     */ 
/*     */   
/*     */   private static HashCode hash(Path path, HashFunction hashFunction) throws IOException {
/* 149 */     Hasher hasher = hashFunction.newHasher();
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
/* 172 */     OutputStream outputStream = Funnels.asOutputStream((PrimitiveSink)hasher);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);
/*     */ 
/*     */ 
/*     */       
/*     */       try { inputStream.transferTo(outputStream);
/*     */ 
/*     */         
/* 184 */         if (inputStream != null) inputStream.close();  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  if (outputStream != null) outputStream.close();  } catch (Throwable throwable) { if (outputStream != null)
/*     */         try { outputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 188 */      return hasher.hash();
/*     */   }
/*     */   
/*     */   private static boolean validateHash(Path path, HashFunction hashFunction, HashCode hashCode) throws IOException {
/* 192 */     if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 193 */       HashCode hashCode2 = hash(path, hashFunction);
/* 194 */       if (hashCode2.equals(hashCode)) {
/* 195 */         return true;
/*     */       }
/*     */       
/* 198 */       LOGGER.warn("Mismatched hash of file {}, expected {} but found {}", new Object[] { path, hashCode, hashCode2 });
/*     */     } 
/*     */     
/* 201 */     return false;
/*     */   }
/*     */   
/*     */   private static Path resolve(Path path, HashCode hashCode) {
/* 205 */     return path.resolve(hashCode.toString());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static HashCode write(HashFunction hashFunction, int maxBytes, DownloadListener listener, InputStream stream, Path path) throws IOException {
/* 235 */     OutputStream outputStream = Files.newOutputStream(path, new OpenOption[] { StandardOpenOption.CREATE }); 
/*     */     try { Hasher hasher = hashFunction.newHasher(); byte[] bs = new byte[8196];
/*     */       long l = 0L;
/*     */       int i;
/*     */       while ((i = stream.read(bs)) >= 0) {
/*     */         l += i;
/*     */         listener.onProgress(l);
/*     */         if (l > maxBytes)
/*     */           throw new IOException("Filesize was bigger than maximum allowed (got >= " + l + ", limit was " + maxBytes + ")"); 
/*     */         if (Thread.interrupted()) {
/*     */           LOGGER.error("INTERRUPTED");
/*     */           throw new IOException("Download interrupted");
/*     */         } 
/*     */         outputStream.write(bs, 0, i);
/*     */         hasher.putBytes(bs, 0, i);
/*     */       } 
/* 251 */       HashCode hashCode = hasher.hash(); if (outputStream != null) outputStream.close();  return hashCode; }
/*     */     catch (Throwable throwable) { if (outputStream != null)
/*     */         try { outputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 256 */      } public static int findLocalPort() { try { ServerSocket serverSocket = new ServerSocket(0);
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
/* 272 */       try { int i = serverSocket.getLocalPort();
/* 273 */         serverSocket.close(); return i; } catch (Throwable throwable) { try { serverSocket.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException iOException)
/* 274 */     { return 25564; }
/*     */      }
/*     */ 
/*     */   
/*     */   public static boolean isPortAvailable(int port) {
/* 279 */     if (port < 0 || port > 65535)
/*     */     {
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
/* 302 */       return false; }  try { ServerSocket serverSocket = new ServerSocket(port); try { boolean bool = (serverSocket.getLocalPort() == port) ? true : false; serverSocket.close(); return bool; } catch (Throwable throwable) { try { serverSocket.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException iOException) { return false; }
/*     */   
/*     */   }
/*     */   
/*     */   public static interface DownloadListener {
/*     */     void onStart();
/*     */     
/*     */     void onContentLength(OptionalLong param1OptionalLong);
/*     */     
/*     */     void onProgress(long param1Long);
/*     */     
/*     */     void onFinish(boolean param1Boolean);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\NetworkUtils.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */