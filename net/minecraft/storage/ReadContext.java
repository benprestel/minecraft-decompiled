/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.registry.RegistryWrapper;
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
/*     */ 
/*     */ 
/*     */ public class ReadContext
/*     */ {
/*     */   final RegistryWrapper.WrapperLookup registries;
/*     */   private final DynamicOps<NbtElement> ops;
/*     */   
/* 154 */   final ReadView.ListReadView emptyListReadView = new ReadView.ListReadView(this) { public boolean isEmpty() { return true; } public Stream<ReadView> stream() { return Stream.empty(); } public Iterator<ReadView> iterator() { return Collections.emptyIterator(); } }; private final ReadView.TypedListReadView<Object> emptyTypedListReadView = new ReadView.TypedListReadView(this) { public boolean isEmpty() { return true; } public Stream<Object> stream() { return Stream.empty(); } public Iterator<Object> iterator() { return Collections.emptyIterator(); } }; private final ReadView emptyReadView = new ReadView(this) { public <T> Optional<T> read(String key, Codec<T> codec) { return Optional.empty(); } public <T> Optional<T> read(MapCodec<T> mapCodec) { return Optional.empty(); } public Optional<ReadView> getOptionalReadView(String key) { return Optional.empty(); } public ReadView getReadView(String key) { return this; } public Optional<ReadView.ListReadView> getOptionalListReadView(String key) { return Optional.empty(); } public ReadView.ListReadView getListReadView(String key) { return this.field_60419.emptyListReadView; } public <T> Optional<ReadView.TypedListReadView<T>> getOptionalTypedListView(String key, Codec<T> typeCodec) { return Optional.empty(); } public <T> ReadView.TypedListReadView<T> getTypedListView(String key, Codec<T> typeCodec) { return this.field_60419.getEmptyTypedListReadView(); } public boolean getBoolean(String key, boolean fallback) { return fallback; } public byte getByte(String key, byte fallback) { return fallback; } public int getShort(String key, short fallback) { return fallback; } public Optional<Integer> getOptionalInt(String key) { return Optional.empty(); } public int getInt(String key, int fallback) { return fallback; } public long getLong(String key, long fallback) { return fallback; } public Optional<Long> getOptionalLong(String key) { return Optional.empty(); } public float getFloat(String key, float fallback) { return fallback; } public double getDouble(String key, double fallback) { return fallback; } public Optional<String> getOptionalString(String key) { return Optional.empty(); } public String getString(String key, String fallback) { return fallback; } public RegistryWrapper.WrapperLookup getRegistries() { return this.field_60419.registries; } public Optional<int[]> getOptionalIntArray(String key) { return (Optional)Optional.empty(); } }; public ReadContext(RegistryWrapper.WrapperLookup registries, DynamicOps<NbtElement> ops) { this.registries = registries;
/* 155 */     this.ops = (DynamicOps<NbtElement>)registries.getOps(ops); }
/*     */ 
/*     */   
/*     */   public DynamicOps<NbtElement> getOps() {
/* 159 */     return this.ops;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup getRegistries() {
/* 163 */     return this.registries;
/*     */   }
/*     */   
/*     */   public ReadView getEmptyReadView() {
/* 167 */     return this.emptyReadView;
/*     */   }
/*     */   
/*     */   public ReadView.ListReadView getEmptyListReadView() {
/* 171 */     return this.emptyListReadView;
/*     */   }
/*     */   
/*     */   public <T> ReadView.TypedListReadView<T> getEmptyTypedListReadView() {
/* 175 */     return (ReadView.TypedListReadView)this.emptyTypedListReadView;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\ReadContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */