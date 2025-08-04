/*     */ package net.minecraft.server.filter;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.internal.Streams;
/*     */ import com.google.gson.stream.JsonWriter;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.network.message.FilterMask;
/*     */ import net.minecraft.server.dedicated.ServerPropertiesHandler;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.LenientJsonParser;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class AbstractTextFilterer
/*     */   implements AutoCloseable
/*     */ {
/*     */   protected static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final AtomicInteger WORKER_ID = new AtomicInteger(1);
/*     */   private static final ThreadFactory THREAD_FACTORY;
/*     */   private final URL url;
/*     */   private final MessageEncoder messageEncoder;
/*     */   final HashIgnorer hashIgnorer;
/*     */   final ExecutorService threadPool;
/*     */   
/*     */   protected static ExecutorService newThreadPool(int threadCount) {
/*  51 */     return Executors.newFixedThreadPool(threadCount, THREAD_FACTORY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AbstractTextFilterer(URL url, MessageEncoder messageEncoder, HashIgnorer hashIgnorer, ExecutorService threadPool) {
/*  57 */     this.hashIgnorer = hashIgnorer;
/*  58 */     this.threadPool = threadPool;
/*  59 */     this.url = url;
/*  60 */     this.messageEncoder = messageEncoder;
/*     */   }
/*     */   
/*     */   protected static URL resolveEndpoint(URI uri, @Nullable JsonObject endpoints, String key, String defaultPath) throws MalformedURLException {
/*  64 */     String string = getEndpointPath(endpoints, key, defaultPath);
/*  65 */     return uri.resolve("/" + string).toURL();
/*     */   }
/*     */   
/*     */   protected static String getEndpointPath(@Nullable JsonObject endpoints, String key, String defaultPath) {
/*  69 */     return (endpoints != null) ? JsonHelper.getString(endpoints, key, defaultPath) : defaultPath;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static AbstractTextFilterer createTextFilter(ServerPropertiesHandler properties) {
/*  74 */     String string = properties.textFilteringConfig;
/*  75 */     if (StringHelper.isBlank(string)) {
/*  76 */       return null;
/*     */     }
/*  78 */     switch (properties.textFilteringVersion) { case 0:
/*     */       
/*     */       case 1:
/*     */        }
/*  82 */      LOGGER.warn("Could not create text filter - unsupported text filtering version used");
/*  83 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected CompletableFuture<FilteredMessage> filter(GameProfile profile, String raw, HashIgnorer hashIgnorer, Executor executor) {
/*  90 */     if (raw.isEmpty()) return CompletableFuture.completedFuture(FilteredMessage.EMPTY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     return CompletableFuture.supplyAsync(() -> { JsonObject jsonObject = this.messageEncoder.encode(gameProfile, string); try { JsonObject jsonObject2 = request(jsonObject, this.url); return filter(string, hashIgnorer, jsonObject2); } catch (Exception exception) { LOGGER.warn("Failed to validate message '{}'", string, exception); return FilteredMessage.censored(string); }  }executor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FilterMask createFilterMask(String raw, JsonArray redactedTextIndex, HashIgnorer hashIgnorer) {
/* 106 */     if (redactedTextIndex.isEmpty())
/* 107 */       return FilterMask.PASS_THROUGH; 
/* 108 */     if (hashIgnorer.shouldIgnore(raw, redactedTextIndex.size())) {
/* 109 */       return FilterMask.FULLY_FILTERED;
/*     */     }
/* 111 */     FilterMask filterMask = new FilterMask(raw.length());
/*     */     
/* 113 */     for (int i = 0; i < redactedTextIndex.size(); i++) {
/* 114 */       filterMask.markFiltered(redactedTextIndex.get(i).getAsInt());
/*     */     }
/*     */     
/* 117 */     return filterMask;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 122 */     this.threadPool.shutdownNow();
/*     */   }
/*     */   
/*     */   protected void discardRestOfInput(InputStream stream) throws IOException {
/* 126 */     byte[] bs = new byte[1024];
/*     */     
/* 128 */     while (stream.read(bs) != -1);
/*     */   }
/*     */   
/*     */   private JsonObject request(JsonObject request, URL url) throws IOException
/*     */   {
/* 133 */     HttpURLConnection httpURLConnection = openConnection(request, url);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     InputStream inputStream = httpURLConnection.getInputStream();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { if (httpURLConnection.getResponseCode() == 204)
/* 172 */       { JsonObject jsonObject = new JsonObject(); if (inputStream != null) inputStream.close();  return jsonObject; }  try { JsonObject jsonObject = LenientJsonParser.parse(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).getAsJsonObject(); discardRestOfInput(inputStream); return jsonObject; } finally { discardRestOfInput(inputStream); }  } catch (Throwable throwable) { if (inputStream != null)
/*     */         try { inputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 176 */      } protected HttpURLConnection openConnection(JsonObject request, URL url) throws IOException { HttpURLConnection httpURLConnection = openConnection(url);
/* 177 */     addAuthentication(httpURLConnection);
/* 178 */     OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), StandardCharsets.UTF_8);
/*     */ 
/*     */     
/* 181 */     try { JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
/*     */       
/*     */       try {
/* 184 */         Streams.write((JsonElement)request, jsonWriter);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 195 */         jsonWriter.close();
/*     */       } catch (Throwable throwable) {
/*     */         try {
/*     */           jsonWriter.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */         
/*     */         throw throwable;
/*     */       } 
/*     */       
/* 206 */       outputStreamWriter.close(); } catch (Throwable throwable) { try { outputStreamWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 207 */      int i = httpURLConnection.getResponseCode();
/* 208 */     if (i < 200 || i >= 300)
/*     */     {
/*     */       
/* 211 */       throw new FailedHttpRequestException("" + i + " " + i);
/*     */     }
/*     */     return httpURLConnection; }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getReadTimeout() {
/* 218 */     return 2000;
/*     */   }
/*     */   
/*     */   protected HttpURLConnection openConnection(URL url) throws IOException {
/* 222 */     HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
/* 223 */     httpURLConnection.setConnectTimeout(15000);
/* 224 */     httpURLConnection.setReadTimeout(getReadTimeout());
/* 225 */     httpURLConnection.setUseCaches(false);
/* 226 */     httpURLConnection.setDoOutput(true);
/* 227 */     httpURLConnection.setDoInput(true);
/* 228 */     httpURLConnection.setRequestMethod("POST");
/* 229 */     httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
/* 230 */     httpURLConnection.setRequestProperty("Accept", "application/json");
/* 231 */     httpURLConnection.setRequestProperty("User-Agent", "Minecraft server" + SharedConstants.getGameVersion().name());
/* 232 */     return httpURLConnection;
/*     */   }
/*     */   
/*     */   public TextStream createFilterer(GameProfile profile) {
/* 236 */     return new StreamImpl(this, profile);
/*     */   } protected abstract FilteredMessage filter(String paramString, HashIgnorer paramHashIgnorer, JsonObject paramJsonObject); protected abstract void addAuthentication(HttpURLConnection paramHttpURLConnection); static { THREAD_FACTORY = (runnable -> {
/*     */         Thread thread = new Thread(runnable);
/*     */         thread.setName("Chat-Filter-Worker-" + WORKER_ID.getAndIncrement());
/*     */         return (ThreadFactory)thread;
/* 241 */       }); } protected static class FailedHttpRequestException extends RuntimeException { protected FailedHttpRequestException(String message) { super(message); }
/*     */      }
/*     */   @FunctionalInterface
/*     */   public static interface HashIgnorer { public static final HashIgnorer NEVER_IGNORE = (hashes, hashesSize) -> false;
/*     */     public static final HashIgnorer IGNORE_IF_MATCHES_ALL;
/*     */     
/*     */     static {
/* 248 */       IGNORE_IF_MATCHES_ALL = ((hashes, hashesSize) -> (hashes.length() == hashesSize));
/*     */     }
/*     */     static HashIgnorer internalDropHashes(int hashesToDrop) {
/* 251 */       return (hashes, hashesSize) -> (hashesSize >= i);
/*     */     }
/*     */     
/*     */     static HashIgnorer dropHashes(int hashesToDrop) {
/* 255 */       switch (hashesToDrop) { case -1: case 0:  }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 292 */         internalDropHashes(hashesToDrop); } boolean shouldIgnore(String param1String, int param1Int); } protected class StreamImpl implements TextStream { protected final GameProfile gameProfile; protected final Executor executor; public CompletableFuture<FilteredMessage> filterText(String text) { return this.field_26836.filter(this.gameProfile, text, this.field_26836.hashIgnorer, this.executor); }
/*     */ 
/*     */     
/*     */     protected StreamImpl(AbstractTextFilterer abstractTextFilterer, GameProfile gameProfile) {
/*     */       this.gameProfile = gameProfile;
/*     */       SimpleConsecutiveExecutor simpleConsecutiveExecutor = new SimpleConsecutiveExecutor(abstractTextFilterer.threadPool, "chat stream for " + gameProfile.getName());
/*     */       Objects.requireNonNull(simpleConsecutiveExecutor);
/*     */       this.executor = simpleConsecutiveExecutor::send;
/*     */     }
/*     */     
/*     */     public CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts) {
/*     */       List<CompletableFuture<FilteredMessage>> list = (List<CompletableFuture<FilteredMessage>>)texts.stream().map(text -> this.field_26836.filter(this.gameProfile, text, this.field_26836.hashIgnorer, this.executor)).collect(ImmutableList.toImmutableList());
/*     */       return Util.combine(list).exceptionally(throwable -> ImmutableList.of());
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   protected static interface MessageEncoder {
/*     */     JsonObject encode(GameProfile param1GameProfile, String param1String);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\filter\AbstractTextFilterer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */