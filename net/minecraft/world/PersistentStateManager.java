/*     */ package net.minecraft.world;
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.PushbackInputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.FixedBufferInputStream;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class PersistentStateManager implements AutoCloseable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final PersistentState.Context context;
/*     */   private final Map<PersistentStateType<?>, Optional<PersistentState>> loadedStates;
/*     */   private final DataFixer dataFixer;
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   private final Path directory;
/*     */   private CompletableFuture<?> savingFuture;
/*     */   
/*     */   public PersistentStateManager(PersistentState.Context context, Path directory, DataFixer dataFixer, RegistryWrapper.WrapperLookup registries) {
/*  48 */     this.loadedStates = new HashMap<>(); this.savingFuture = CompletableFuture.completedFuture(null); this.context = context;
/*  49 */     this.dataFixer = dataFixer;
/*  50 */     this.directory = directory;
/*  51 */     this.registries = registries;
/*     */   }
/*     */   
/*     */   private Path getFile(String id) {
/*  55 */     return this.directory.resolve(id + ".dat");
/*     */   }
/*     */   
/*     */   public <T extends PersistentState> T getOrCreate(PersistentStateType<T> type) {
/*  59 */     T persistentState = get(type);
/*  60 */     if (persistentState != null) {
/*  61 */       return persistentState;
/*     */     }
/*  63 */     PersistentState persistentState1 = type.constructor().apply(this.context);
/*  64 */     set(type, (T)persistentState1);
/*  65 */     return (T)persistentState1;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends PersistentState> T get(PersistentStateType<T> type) {
/*  71 */     Optional<PersistentState> optional = this.loadedStates.get(type);
/*  72 */     if (optional == null) {
/*  73 */       optional = Optional.ofNullable(readFromFile(type));
/*  74 */       this.loadedStates.put(type, optional);
/*     */     } 
/*     */     
/*  77 */     return (T)optional.orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private <T extends PersistentState> T readFromFile(PersistentStateType<T> type) {
/*     */     try {
/*  83 */       Path path = getFile(type.id());
/*  84 */       if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/*  85 */         NbtCompound nbtCompound = readNbt(type.id(), type.dataFixType(), SharedConstants.getGameVersion().dataVersion().id());
/*  86 */         RegistryOps<NbtElement> registryOps = this.registries.getOps((DynamicOps)NbtOps.INSTANCE);
/*  87 */         return (T)((Codec)type.codec().apply(this.context)).parse((DynamicOps)registryOps, nbtCompound.get("data"))
/*     */           
/*  89 */           .resultOrPartial(string -> LOGGER.error("Failed to parse saved data for '{}': {}", persistentStateType, string))
/*  90 */           .orElse(null);
/*     */       } 
/*  92 */     } catch (Exception exception) {
/*  93 */       LOGGER.error("Error loading saved data: {}", type, exception);
/*     */     } 
/*     */     
/*  96 */     return null;
/*     */   }
/*     */   
/*     */   public <T extends PersistentState> void set(PersistentStateType<T> type, T state) {
/* 100 */     this.loadedStates.put(type, Optional.of((PersistentState)state));
/* 101 */     state.markDirty();
/*     */   }
/*     */   
/*     */   public NbtCompound readNbt(String id, DataFixTypes dataFixTypes, int currentSaveVersion) throws IOException {
/* 105 */     InputStream inputStream = Files.newInputStream(getFile(id), new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */     
/* 109 */     try { PushbackInputStream pushbackInputStream = new PushbackInputStream((InputStream)new FixedBufferInputStream(inputStream), 2);
/*     */ 
/*     */       
/*     */       try { NbtCompound nbtCompound;
/* 113 */         if (isCompressed(pushbackInputStream)) {
/* 114 */           nbtCompound = NbtIo.readCompressed(pushbackInputStream, NbtSizeTracker.ofUnlimitedBytes());
/*     */         } else {
/* 116 */           DataInputStream dataInputStream = new DataInputStream(pushbackInputStream);
/*     */ 
/*     */           
/* 119 */           try { nbtCompound = NbtIo.readCompound(dataInputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 130 */             dataInputStream.close(); } catch (Throwable throwable) { try { dataInputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */              throw throwable; }
/*     */         
/* 133 */         }  int i = NbtHelper.getDataVersion(nbtCompound, 1343);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 162 */         NbtCompound nbtCompound1 = dataFixTypes.update(this.dataFixer, nbtCompound, i, currentSaveVersion); pushbackInputStream.close(); if (inputStream != null) inputStream.close();  return nbtCompound1; } catch (Throwable nbtCompound) { try { pushbackInputStream.close(); } catch (Throwable throwable) { nbtCompound.addSuppressed(throwable); }  throw nbtCompound; }  } catch (Throwable throwable) { if (inputStream != null)
/*     */         try { inputStream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 166 */      } private boolean isCompressed(PushbackInputStream stream) throws IOException { byte[] bs = new byte[2];
/* 167 */     boolean bl = false;
/* 168 */     int i = stream.read(bs, 0, 2);
/* 169 */     if (i == 2) {
/* 170 */       int j = (bs[1] & 0xFF) << 8 | bs[0] & 0xFF;
/* 171 */       if (j == 35615) {
/* 172 */         bl = true;
/*     */       }
/*     */     } 
/*     */     
/* 176 */     if (i != 0) {
/* 177 */       stream.unread(bs, 0, i);
/*     */     }
/*     */     
/* 180 */     return bl; }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> startSaving() {
/* 184 */     Map<PersistentStateType<?>, NbtCompound> map = collectStatesToSave();
/* 185 */     if (map.isEmpty()) {
/* 186 */       return CompletableFuture.completedFuture(null);
/*     */     }
/* 188 */     int i = Util.getAvailableBackgroundThreads();
/* 189 */     int j = map.size();
/* 190 */     if (j > i) {
/* 191 */       this.savingFuture = this.savingFuture.thenCompose(object -> {
/*     */             List<CompletableFuture<?>> list = new ArrayList<>(i);
/*     */ 
/*     */             
/*     */             int k = MathHelper.ceilDiv(j, i);
/*     */ 
/*     */             
/*     */             for (List<Map.Entry<PersistentStateType<?>, NbtCompound>> list2 : (Iterable<List<Map.Entry<PersistentStateType<?>, NbtCompound>>>)Iterables.partition(map.entrySet(), k)) {
/*     */               list.add(CompletableFuture.runAsync((), (Executor)Util.getIoWorkerExecutor()));
/*     */             }
/*     */ 
/*     */             
/*     */             return CompletableFuture.allOf((CompletableFuture<?>[])list.toArray(()));
/*     */           });
/*     */     } else {
/* 206 */       this.savingFuture = this.savingFuture.thenCompose(object -> CompletableFuture.allOf((CompletableFuture<?>[])map.entrySet().stream().map(()).toArray(())));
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
/* 219 */     return this.savingFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   private Map<PersistentStateType<?>, NbtCompound> collectStatesToSave() {
/* 224 */     Object2ObjectArrayMap object2ObjectArrayMap = new Object2ObjectArrayMap();
/* 225 */     RegistryOps<NbtElement> registryOps = this.registries.getOps((DynamicOps)NbtOps.INSTANCE);
/* 226 */     this.loadedStates.forEach((type, optionalState) -> optionalState.filter(PersistentState::isDirty).ifPresent(()));
/*     */ 
/*     */ 
/*     */     
/* 230 */     return (Map<PersistentStateType<?>, NbtCompound>)object2ObjectArrayMap;
/*     */   }
/*     */   
/*     */   private <T extends PersistentState> NbtCompound encode(PersistentStateType<T> type, PersistentState state, RegistryOps<NbtElement> ops) {
/* 234 */     Codec<T> codec = type.codec().apply(this.context);
/* 235 */     NbtCompound nbtCompound = new NbtCompound();
/* 236 */     nbtCompound.put("data", (NbtElement)codec.encodeStart((DynamicOps)ops, state).getOrThrow());
/* 237 */     NbtHelper.putDataVersion(nbtCompound);
/* 238 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private void save(PersistentStateType<?> type, NbtCompound nbt) {
/* 242 */     Path path = getFile(type.id());
/*     */     
/*     */     try {
/* 245 */       NbtIo.writeCompressed(nbt, path);
/* 246 */     } catch (IOException iOException) {
/* 247 */       LOGGER.error("Could not save data to {}", path.getFileName(), iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void save() {
/* 252 */     startSaving().join();
/*     */   }
/*     */   
/*     */   public void close() {
/* 256 */     save();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\PersistentStateManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */