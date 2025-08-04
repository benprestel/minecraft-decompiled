/*     */ package net.minecraft.command;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.world.PersistentStateManager;
/*     */ import net.minecraft.world.PersistentStateType;
/*     */ 
/*     */ public class DataCommandStorage {
/*     */   private static final String COMMAND_STORAGE_PREFIX = "command_storage_";
/*     */   private final Map<String, PersistentState> storages;
/*     */   private final PersistentStateManager stateManager;
/*     */   
/*     */   public DataCommandStorage(PersistentStateManager stateManager) {
/*  22 */     this.storages = new HashMap<>(); this.stateManager = stateManager;
/*     */   }
/*     */   
/*     */   public NbtCompound get(Identifier id) {
/*  26 */     PersistentState persistentState = getStorage(id.getNamespace());
/*  27 */     return (persistentState != null) ? persistentState.get(id.getPath()) : new NbtCompound();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private PersistentState getStorage(String namespace) {
/*  32 */     PersistentState persistentState = this.storages.get(namespace);
/*  33 */     if (persistentState != null) {
/*  34 */       return persistentState;
/*     */     }
/*  36 */     PersistentState persistentState2 = (PersistentState)this.stateManager.get(PersistentState.createStateType(namespace));
/*  37 */     if (persistentState2 != null) {
/*  38 */       this.storages.put(namespace, persistentState2);
/*     */     }
/*     */     
/*  41 */     return persistentState2;
/*     */   }
/*     */ 
/*     */   
/*     */   private PersistentState getOrCreateStorage(String namespace) {
/*  46 */     PersistentState persistentState = this.storages.get(namespace);
/*  47 */     if (persistentState != null) {
/*  48 */       return persistentState;
/*     */     }
/*  50 */     PersistentState persistentState2 = (PersistentState)this.stateManager.getOrCreate(PersistentState.createStateType(namespace));
/*  51 */     this.storages.put(namespace, persistentState2);
/*  52 */     return persistentState2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Identifier id, NbtCompound nbt) {
/*  57 */     getOrCreateStorage(id.getNamespace()).set(id.getPath(), nbt);
/*     */   }
/*     */   
/*     */   public Stream<Identifier> getIds() {
/*  61 */     return this.storages.entrySet().stream().flatMap(entry -> ((PersistentState)entry.getValue()).getIds((String)entry.getKey()));
/*     */   }
/*     */   
/*     */   private static class PersistentState
/*     */     extends net.minecraft.world.PersistentState {
/*     */     public static final Codec<PersistentState> CODEC;
/*     */     private final Map<String, NbtCompound> map;
/*     */     
/*     */     static {
/*  70 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.unboundedMap(Codecs.IDENTIFIER_PATH, NbtCompound.CODEC).fieldOf("contents").forGetter(())).apply((Applicative)instance, PersistentState::new));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private PersistentState(Map<String, NbtCompound> map) {
/*  76 */       this.map = new HashMap<>(map);
/*     */     }
/*     */     
/*     */     private PersistentState() {
/*  80 */       this(new HashMap<>());
/*     */     }
/*     */     
/*     */     public static PersistentStateType<PersistentState> createStateType(String id) {
/*  84 */       return new PersistentStateType(DataCommandStorage.getSaveKey(id), PersistentState::new, CODEC, DataFixTypes.SAVED_DATA_COMMAND_STORAGE);
/*     */     }
/*     */     
/*     */     public NbtCompound get(String name) {
/*  88 */       NbtCompound nbtCompound = this.map.get(name);
/*  89 */       return (nbtCompound != null) ? nbtCompound : new NbtCompound();
/*     */     }
/*     */     
/*     */     public void set(String name, NbtCompound nbt) {
/*  93 */       if (nbt.isEmpty()) {
/*  94 */         this.map.remove(name);
/*     */       } else {
/*  96 */         this.map.put(name, nbt);
/*     */       } 
/*     */       
/*  99 */       markDirty();
/*     */     }
/*     */     
/*     */     public Stream<Identifier> getIds(String namespace) {
/* 103 */       return this.map.keySet().stream().map(key -> Identifier.of(string, key)); } } static String getSaveKey(String namespace) { return "command_storage_" + namespace; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\DataCommandStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */