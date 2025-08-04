/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class PersistentState
/*     */   extends PersistentState
/*     */ {
/*     */   public static final Codec<PersistentState> CODEC;
/*     */   private final Map<String, NbtCompound> map;
/*     */   
/*     */   static {
/*  70 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.unboundedMap(Codecs.IDENTIFIER_PATH, NbtCompound.CODEC).fieldOf("contents").forGetter(())).apply((Applicative)instance, PersistentState::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private PersistentState(Map<String, NbtCompound> map) {
/*  76 */     this.map = new HashMap<>(map);
/*     */   }
/*     */   
/*     */   private PersistentState() {
/*  80 */     this(new HashMap<>());
/*     */   }
/*     */   
/*     */   public static PersistentStateType<PersistentState> createStateType(String id) {
/*  84 */     return new PersistentStateType(DataCommandStorage.getSaveKey(id), PersistentState::new, CODEC, DataFixTypes.SAVED_DATA_COMMAND_STORAGE);
/*     */   }
/*     */   
/*     */   public NbtCompound get(String name) {
/*  88 */     NbtCompound nbtCompound = this.map.get(name);
/*  89 */     return (nbtCompound != null) ? nbtCompound : new NbtCompound();
/*     */   }
/*     */   
/*     */   public void set(String name, NbtCompound nbt) {
/*  93 */     if (nbt.isEmpty()) {
/*  94 */       this.map.remove(name);
/*     */     } else {
/*  96 */       this.map.put(name, nbt);
/*     */     } 
/*     */     
/*  99 */     markDirty();
/*     */   }
/*     */   
/*     */   public Stream<Identifier> getIds(String namespace) {
/* 103 */     return this.map.keySet().stream().map(key -> Identifier.of(string, key));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\DataCommandStorage$PersistentState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */