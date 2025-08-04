/*     */ package net.minecraft.world.storage;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongListIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.IOException;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionException;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.server.world.ChunkErrorHandler;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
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
/*     */ public class SerializingRegionBasedStorage<R, P>
/*     */   implements AutoCloseable
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String SECTIONS_KEY = "Sections";
/*     */   private final ChunkPosKeyedStorage storageAccess;
/*     */   private final Long2ObjectMap<Optional<R>> loadedElements;
/*     */   private final LongLinkedOpenHashSet unsavedElements;
/*     */   private final Codec<P> codec;
/*     */   private final Function<R, P> serializer;
/*     */   private final BiFunction<P, Runnable, R> deserializer;
/*     */   private final Function<Runnable, R> factory;
/*     */   private final DynamicRegistryManager registryManager;
/*     */   private final ChunkErrorHandler errorHandler;
/*     */   protected final HeightLimitView world;
/*     */   private final LongSet loadedChunks;
/*     */   private final Long2ObjectMap<CompletableFuture<Optional<LoadResult<P>>>> pendingLoads;
/*     */   private final Object lock;
/*     */   
/*     */   public SerializingRegionBasedStorage(ChunkPosKeyedStorage storageAccess, Codec<P> codec, Function<R, P> serializer, BiFunction<P, Runnable, R> deserializer, Function<Runnable, R> factory, DynamicRegistryManager registryManager, ChunkErrorHandler errorHandler, HeightLimitView world) {
/*  72 */     this.loadedElements = (Long2ObjectMap<Optional<R>>)new Long2ObjectOpenHashMap(); this.unsavedElements = new LongLinkedOpenHashSet(); this.loadedChunks = (LongSet)new LongOpenHashSet(); this.pendingLoads = (Long2ObjectMap<CompletableFuture<Optional<LoadResult<P>>>>)new Long2ObjectOpenHashMap(); this.lock = new Object(); this.storageAccess = storageAccess;
/*  73 */     this.codec = codec;
/*  74 */     this.serializer = serializer;
/*  75 */     this.deserializer = deserializer;
/*  76 */     this.factory = factory;
/*  77 */     this.registryManager = registryManager;
/*  78 */     this.errorHandler = errorHandler;
/*  79 */     this.world = world;
/*     */   }
/*     */   
/*     */   protected void tick(BooleanSupplier shouldKeepTicking) {
/*  83 */     LongListIterator longListIterator = this.unsavedElements.iterator();
/*     */     
/*  85 */     while (longListIterator.hasNext() && shouldKeepTicking.getAsBoolean()) {
/*  86 */       ChunkPos chunkPos = new ChunkPos(longListIterator.nextLong());
/*  87 */       longListIterator.remove();
/*  88 */       save(chunkPos);
/*     */     } 
/*     */     
/*  91 */     tickPendingLoads();
/*     */   }
/*     */   
/*     */   private void tickPendingLoads() {
/*  95 */     synchronized (this.lock) {
/*  96 */       ObjectIterator<Long2ObjectMap.Entry<CompletableFuture<Optional<LoadResult<P>>>>> objectIterator = Long2ObjectMaps.fastIterator(this.pendingLoads);
/*     */       
/*  98 */       while (objectIterator.hasNext()) {
/*  99 */         Long2ObjectMap.Entry<CompletableFuture<Optional<LoadResult<P>>>> entry = objectIterator.next();
/* 100 */         Optional<LoadResult<P>> optional = ((CompletableFuture<Optional<LoadResult<P>>>)entry.getValue()).getNow(null);
/*     */         
/* 102 */         if (optional == null)
/* 103 */           continue;  long l = entry.getLongKey();
/* 104 */         onLoad(new ChunkPos(l), optional.orElse(null));
/* 105 */         objectIterator.remove();
/* 106 */         this.loadedChunks.add(l);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void save() {
/* 113 */     if (!this.unsavedElements.isEmpty()) {
/* 114 */       this.unsavedElements.forEach(chunkPos -> save(new ChunkPos(chunkPos)));
/* 115 */       this.unsavedElements.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasUnsavedElements() {
/* 120 */     return !this.unsavedElements.isEmpty();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Optional<R> getIfLoaded(long pos) {
/* 125 */     return (Optional<R>)this.loadedElements.get(pos);
/*     */   }
/*     */   
/*     */   protected Optional<R> get(long pos) {
/* 129 */     if (isPosInvalid(pos)) {
/* 130 */       return Optional.empty();
/*     */     }
/* 132 */     Optional<R> optional = getIfLoaded(pos);
/* 133 */     if (optional != null) {
/* 134 */       return optional;
/*     */     }
/* 136 */     loadAndWait(ChunkSectionPos.from(pos).toChunkPos());
/* 137 */     optional = getIfLoaded(pos);
/* 138 */     if (optional == null) {
/* 139 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException());
/*     */     }
/* 141 */     return optional;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isPosInvalid(long pos) {
/* 148 */     int i = ChunkSectionPos.getBlockCoord(ChunkSectionPos.unpackY(pos));
/* 149 */     return this.world.isOutOfHeightLimit(i);
/*     */   }
/*     */   
/*     */   protected R getOrCreate(long pos) {
/* 153 */     if (isPosInvalid(pos)) {
/* 154 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException("sectionPos out of bounds"));
/*     */     }
/* 156 */     Optional<R> optional = get(pos);
/* 157 */     if (optional.isPresent()) {
/* 158 */       return optional.get();
/*     */     }
/* 160 */     R object = this.factory.apply(() -> onUpdate(l));
/* 161 */     this.loadedElements.put(pos, Optional.of(object));
/* 162 */     return object;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> load(ChunkPos chunkPos) {
/* 168 */     synchronized (this.lock) {
/* 169 */       long l = chunkPos.toLong();
/* 170 */       if (this.loadedChunks.contains(l)) {
/* 171 */         return CompletableFuture.completedFuture(null);
/*     */       }
/*     */       
/* 174 */       return (CompletableFuture)this.pendingLoads.computeIfAbsent(l, pos -> loadNbt(chunkPos));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadAndWait(ChunkPos chunkPos) {
/*     */     CompletableFuture<Optional<LoadResult<P>>> completableFuture;
/* 180 */     long l = chunkPos.toLong();
/*     */     
/* 182 */     synchronized (this.lock) {
/* 183 */       if (!this.loadedChunks.add(l)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 189 */       completableFuture = (CompletableFuture<Optional<LoadResult<P>>>)this.pendingLoads.computeIfAbsent(l, pos -> loadNbt(chunkPos));
/*     */     } 
/*     */ 
/*     */     
/* 193 */     onLoad(chunkPos, ((Optional<LoadResult<P>>)completableFuture.join()).orElse(null));
/* 194 */     synchronized (this.lock) {
/* 195 */       this.pendingLoads.remove(l);
/*     */     } 
/*     */   }
/*     */   
/*     */   private CompletableFuture<Optional<LoadResult<P>>> loadNbt(ChunkPos chunkPos) {
/* 200 */     RegistryOps<NbtElement> registryOps = this.registryManager.getOps((DynamicOps)NbtOps.INSTANCE);
/* 201 */     return this.storageAccess.read(chunkPos)
/*     */ 
/*     */       
/* 204 */       .<Optional<LoadResult<P>>>thenApplyAsync(chunkNbt -> chunkNbt.map(()), 
/* 205 */         Util.getMainWorkerExecutor().named("parseSection"))
/*     */       
/* 207 */       .exceptionally(throwable -> {
/*     */           if (throwable instanceof CompletionException) {
/*     */             throwable = throwable.getCause();
/*     */           }
/*     */           if (throwable instanceof IOException) {
/*     */             IOException iOException = (IOException)throwable;
/*     */             LOGGER.error("Error reading chunk {} data from disk", chunkPos, iOException);
/*     */             this.errorHandler.onChunkLoadFailure(iOException, this.storageAccess.getStorageKey(), chunkPos);
/*     */             return Optional.empty();
/*     */           } 
/*     */           throw new CompletionException(throwable);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private void onLoad(ChunkPos chunkPos, @Nullable LoadResult<P> result) {
/* 223 */     if (result == null) {
/* 224 */       for (int i = this.world.getBottomSectionCoord(); i <= this.world.getTopSectionCoord(); i++) {
/* 225 */         this.loadedElements.put(chunkSectionPosAsLong(chunkPos, i), Optional.empty());
/*     */       }
/*     */     } else {
/* 228 */       boolean bl = result.versionChanged();
/*     */       
/* 230 */       for (int j = this.world.getBottomSectionCoord(); j <= this.world.getTopSectionCoord(); j++) {
/* 231 */         long l = chunkSectionPosAsLong(chunkPos, j);
/* 232 */         Optional<R> optional = Optional.<Object>ofNullable(result.sectionsByY.get(j)).map(section -> this.deserializer.apply((P)section, ()));
/* 233 */         this.loadedElements.put(l, optional);
/* 234 */         optional.ifPresent(object -> {
/*     */               onLoad(l);
/*     */               if (bl) {
/*     */                 onUpdate(l);
/*     */               }
/*     */             });
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void save(ChunkPos pos) {
/* 245 */     RegistryOps<NbtElement> registryOps = this.registryManager.getOps((DynamicOps)NbtOps.INSTANCE);
/* 246 */     Dynamic<NbtElement> dynamic = serialize(pos, (DynamicOps<NbtElement>)registryOps);
/* 247 */     NbtElement nbtElement = (NbtElement)dynamic.getValue();
/* 248 */     if (nbtElement instanceof NbtCompound) {
/* 249 */       this.storageAccess.set(pos, (NbtCompound)nbtElement).exceptionally(throwable -> {
/*     */             this.errorHandler.onChunkSaveFailure(throwable, this.storageAccess.getStorageKey(), chunkPos);
/*     */             return null;
/*     */           });
/*     */     } else {
/* 254 */       LOGGER.error("Expected compound tag, got {}", nbtElement);
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T> Dynamic<T> serialize(ChunkPos chunkPos, DynamicOps<T> ops) {
/* 259 */     Map<T, T> map = Maps.newHashMap();
/*     */     
/* 261 */     for (int i = this.world.getBottomSectionCoord(); i <= this.world.getTopSectionCoord(); i++) {
/* 262 */       long l = chunkSectionPosAsLong(chunkPos, i);
/* 263 */       Optional<R> optional = (Optional<R>)this.loadedElements.get(l);
/* 264 */       if (optional != null && !optional.isEmpty()) {
/* 265 */         DataResult<T> dataResult = this.codec.encodeStart(ops, this.serializer.apply(optional.get()));
/* 266 */         String string = Integer.toString(i);
/* 267 */         Objects.requireNonNull(LOGGER); dataResult.resultOrPartial(LOGGER::error).ifPresent(value -> map.put(dynamicOps.createString(string), value));
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 274 */     return new Dynamic(ops, ops.createMap((Map)ImmutableMap.of(ops
/* 275 */             .createString("Sections"), ops.createMap(map), ops.createString("DataVersion"), ops.createInt(SharedConstants.getGameVersion().dataVersion().id()))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static long chunkSectionPosAsLong(ChunkPos chunkPos, int y) {
/* 282 */     return ChunkSectionPos.asLong(chunkPos.x, y, chunkPos.z);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onLoad(long pos) {}
/*     */   
/*     */   protected void onUpdate(long pos) {
/* 289 */     Optional<R> optional = (Optional<R>)this.loadedElements.get(pos);
/* 290 */     if (optional == null || optional.isEmpty()) {
/*     */ 
/*     */       
/* 293 */       LOGGER.warn("No data for position: {}", ChunkSectionPos.from(pos));
/*     */       return;
/*     */     } 
/*     */     this.unsavedElements.add(ChunkPos.toLong(ChunkSectionPos.unpackX(pos), ChunkSectionPos.unpackZ(pos)));
/*     */   } static int getDataVersion(Dynamic<?> dynamic) {
/* 298 */     return dynamic.get("DataVersion").asInt(1945);
/*     */   }
/*     */   
/*     */   public void saveChunk(ChunkPos pos) {
/* 302 */     if (this.unsavedElements.remove(pos.toLong())) {
/* 303 */       save(pos);
/*     */     }
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 308 */     this.storageAccess.close();
/*     */   }
/*     */   
/*     */   private static final class LoadResult<T>
/*     */     extends Record {
/*     */     final Int2ObjectMap<T> sectionsByY;
/*     */     
/*     */     public static <T> LoadResult<T> fromNbt(Codec<T> sectionCodec, DynamicOps<NbtElement> ops, NbtElement nbt, ChunkPosKeyedStorage storage, HeightLimitView world) {
/* 316 */       Dynamic<NbtElement> dynamic = new Dynamic(ops, nbt);
/* 317 */       int i = SerializingRegionBasedStorage.getDataVersion(dynamic);
/* 318 */       int j = SharedConstants.getGameVersion().dataVersion().id();
/* 319 */       boolean bl = (i != j);
/* 320 */       Dynamic<NbtElement> dynamic2 = storage.update(dynamic, i);
/* 321 */       OptionalDynamic<NbtElement> optionalDynamic = dynamic2.get("Sections");
/* 322 */       Int2ObjectOpenHashMap int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
/*     */       
/* 324 */       for (int k = world.getBottomSectionCoord(); k <= world.getTopSectionCoord(); k++) {
/* 325 */         Optional<T> optional = optionalDynamic.get(Integer.toString(k)).result().flatMap(section -> {
/*     */               Objects.requireNonNull(SerializingRegionBasedStorage.LOGGER); return codec.parse(section).resultOrPartial(SerializingRegionBasedStorage.LOGGER::error);
/*     */             });
/* 328 */         if (optional.isPresent()) {
/* 329 */           int2ObjectOpenHashMap.put(k, optional.get());
/*     */         }
/*     */       } 
/*     */       
/* 333 */       return new LoadResult<>((Int2ObjectMap<T>)int2ObjectOpenHashMap, bl);
/*     */     }
/*     */     
/*     */     private final boolean versionChanged;
/*     */     
/*     */     private LoadResult(Int2ObjectMap<T> int2ObjectMap, boolean bl) {
/*     */       this.sectionsByY = int2ObjectMap;
/*     */       this.versionChanged = bl;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/world/storage/SerializingRegionBasedStorage$LoadResult<TT;>;
/*     */     }
/*     */     
/*     */     public Int2ObjectMap<T> sectionsByY() {
/*     */       return this.sectionsByY;
/*     */     }
/*     */     
/*     */     public boolean versionChanged() {
/*     */       return this.versionChanged;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\SerializingRegionBasedStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */