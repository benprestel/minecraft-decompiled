/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Optional;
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
/*     */ class null
/*     */   implements ReadView
/*     */ {
/*     */   null(ReadContext readContext) {}
/*     */   
/*     */   public <T> Optional<T> read(String key, Codec<T> codec) {
/*  49 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<T> read(MapCodec<T> mapCodec) {
/*  54 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<ReadView> getOptionalReadView(String key) {
/*  59 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public ReadView getReadView(String key) {
/*  64 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<ReadView.ListReadView> getOptionalListReadView(String key) {
/*  69 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public ReadView.ListReadView getListReadView(String key) {
/*  74 */     return this.field_60419.emptyListReadView;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<ReadView.TypedListReadView<T>> getOptionalTypedListView(String key, Codec<T> typeCodec) {
/*  79 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> ReadView.TypedListReadView<T> getTypedListView(String key, Codec<T> typeCodec) {
/*  84 */     return this.field_60419.getEmptyTypedListReadView();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(String key, boolean fallback) {
/*  89 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getByte(String key, byte fallback) {
/*  94 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getShort(String key, short fallback) {
/*  99 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Integer> getOptionalInt(String key) {
/* 104 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(String key, int fallback) {
/* 109 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(String key, long fallback) {
/* 114 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Long> getOptionalLong(String key) {
/* 119 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getFloat(String key, float fallback) {
/* 124 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(String key, double fallback) {
/* 129 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<String> getOptionalString(String key) {
/* 134 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getString(String key, String fallback) {
/* 139 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryWrapper.WrapperLookup getRegistries() {
/* 144 */     return this.field_60419.registries;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<int[]> getOptionalIntArray(String key) {
/* 149 */     return (Optional)Optional.empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\ReadContext$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */