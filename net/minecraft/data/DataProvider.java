/*     */ package net.minecraft.data;
/*     */ 
/*     */ import com.google.common.hash.Hashing;
/*     */ import com.google.common.hash.HashingOutputStream;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.stream.JsonWriter;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Comparator;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public interface DataProvider
/*     */ {
/*     */   public static final ToIntFunction<String> JSON_KEY_SORT_ORDER;
/*     */   public static final Comparator<String> JSON_KEY_SORTING_COMPARATOR;
/*  35 */   public static final Logger LOGGER = LogUtils.getLogger(); static { JSON_KEY_SORT_ORDER = (ToIntFunction<String>)Util.make(new Object2IntOpenHashMap(), map -> { map.put("type", 0); map.put("parent", 1); map.defaultReturnValue(2); }); JSON_KEY_SORTING_COMPARATOR = Comparator.<String>comparingInt(JSON_KEY_SORT_ORDER).thenComparing(key -> key); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> CompletableFuture<?> writeAllToPath(DataWriter writer, Codec<T> codec, DataOutput.PathResolver pathResolver, Map<Identifier, T> idsToValues) {
/*  43 */     Objects.requireNonNull(pathResolver); return writeAllToPath(writer, codec, pathResolver::resolveJson, idsToValues);
/*     */   }
/*     */   
/*     */   static <T, E> CompletableFuture<?> writeAllToPath(DataWriter writer, Codec<E> codec, Function<T, Path> pathResolver, Map<T, E> idsToValues) {
/*  47 */     return writeAllToPath(writer, value -> (JsonElement)codec.encodeStart((DynamicOps)JsonOps.INSTANCE, value).getOrThrow(), pathResolver, idsToValues);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <T, E> CompletableFuture<?> writeAllToPath(DataWriter writer, Function<E, JsonElement> serializer, Function<T, Path> pathResolver, Map<T, E> idsToValues) {
/*  53 */     return CompletableFuture.allOf((CompletableFuture<?>[])idsToValues.entrySet().stream().map(entry -> {
/*     */             Path path = (Path)function.apply(entry.getKey());
/*     */             JsonElement jsonElement = (JsonElement)function2.apply(entry.getValue());
/*     */             return writeToPath(dataWriter, jsonElement, path);
/*  57 */           }).toArray(i -> new CompletableFuture[i]));
/*     */   }
/*     */   
/*     */   static <T> CompletableFuture<?> writeCodecToPath(DataWriter writer, RegistryWrapper.WrapperLookup registries, Codec<T> codec, T value, Path path) {
/*  61 */     RegistryOps<JsonElement> registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/*  62 */     return writeCodecToPath(writer, (DynamicOps<JsonElement>)registryOps, codec, value, path);
/*     */   }
/*     */   
/*     */   static <T> CompletableFuture<?> writeCodecToPath(DataWriter writer, Codec<T> codec, T value, Path path) {
/*  66 */     return writeCodecToPath(writer, (DynamicOps<JsonElement>)JsonOps.INSTANCE, codec, value, path);
/*     */   }
/*     */   
/*     */   private static <T> CompletableFuture<?> writeCodecToPath(DataWriter writer, DynamicOps<JsonElement> ops, Codec<T> codec, T value, Path path) {
/*  70 */     JsonElement jsonElement = (JsonElement)codec.encodeStart(ops, value).getOrThrow();
/*  71 */     return writeToPath(writer, jsonElement, path);
/*     */   }
/*     */   
/*     */   static CompletableFuture<?> writeToPath(DataWriter writer, JsonElement json, Path path) {
/*  75 */     return CompletableFuture.runAsync(() -> {
/*     */           try {
/*     */             ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(); HashingOutputStream hashingOutputStream = new HashingOutputStream(Hashing.sha1(), byteArrayOutputStream); JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter((OutputStream)hashingOutputStream, StandardCharsets.UTF_8)); 
/*     */             try { jsonWriter.setSerializeNulls(false); jsonWriter.setIndent("  "); JsonHelper.writeSorted(jsonWriter, jsonElement, JSON_KEY_SORTING_COMPARATOR); jsonWriter.close(); }
/*  79 */             catch (Throwable throwable) { try { jsonWriter.close(); } catch (Throwable throwable1)
/*     */               { throwable.addSuppressed(throwable1); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               throw throwable; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             dataWriter.write(path, byteArrayOutputStream.toByteArray(), hashingOutputStream.hash());
/*  97 */           } catch (IOException iOException) {
/*     */             LOGGER.error("Failed to save file to {}", path, iOException);
/*     */           } 
/* 100 */         }Util.getMainWorkerExecutor().named("saveStable"));
/*     */   }
/*     */   
/*     */   CompletableFuture<?> run(DataWriter paramDataWriter);
/*     */   
/*     */   String getName();
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Factory<T extends DataProvider> {
/*     */     T create(DataOutput param1DataOutput);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */