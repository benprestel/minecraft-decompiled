/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.collection.Int2ObjectBiMap;
/*     */ 
/*     */ public class BiMapPalette<T>
/*     */   implements Palette<T>
/*     */ {
/*     */   private final IndexedIterable<T> idList;
/*     */   private final Int2ObjectBiMap<T> map;
/*     */   private final PaletteResizeListener<T> listener;
/*     */   private final int indexBits;
/*     */   
/*     */   public BiMapPalette(IndexedIterable<T> idList, int bits, PaletteResizeListener<T> listener, List<T> entries) {
/*  21 */     this(idList, bits, listener);
/*  22 */     Objects.requireNonNull(this.map); entries.forEach(this.map::add);
/*     */   }
/*     */   
/*     */   public BiMapPalette(IndexedIterable<T> idList, int indexBits, PaletteResizeListener<T> listener) {
/*  26 */     this(idList, indexBits, listener, Int2ObjectBiMap.create(1 << indexBits));
/*     */   }
/*     */   
/*     */   private BiMapPalette(IndexedIterable<T> idList, int indexBits, PaletteResizeListener<T> listener, Int2ObjectBiMap<T> map) {
/*  30 */     this.idList = idList;
/*  31 */     this.indexBits = indexBits;
/*  32 */     this.listener = listener;
/*  33 */     this.map = map;
/*     */   }
/*     */   
/*     */   public static <A> Palette<A> create(int bits, IndexedIterable<A> idList, PaletteResizeListener<A> listener, List<A> entries) {
/*  37 */     return new BiMapPalette<>(idList, bits, listener, entries);
/*     */   }
/*     */ 
/*     */   
/*     */   public int index(T object) {
/*  42 */     int i = this.map.getRawId(object);
/*  43 */     if (i == -1) {
/*  44 */       i = this.map.add(object);
/*  45 */       if (i >= 1 << this.indexBits) {
/*  46 */         i = this.listener.onResize(this.indexBits + 1, object);
/*     */       }
/*     */     } 
/*     */     
/*  50 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasAny(Predicate<T> predicate) {
/*  55 */     for (int i = 0; i < getSize(); i++) {
/*  56 */       if (predicate.test((T)this.map.get(i))) {
/*  57 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  61 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public T get(int id) {
/*  66 */     T object = (T)this.map.get(id);
/*  67 */     if (object == null) {
/*  68 */       throw new EntryMissingException(id);
/*     */     }
/*  70 */     return object;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void readPacket(PacketByteBuf buf) {
/*  76 */     this.map.clear();
/*  77 */     int i = buf.readVarInt();
/*     */     
/*  79 */     for (int j = 0; j < i; j++) {
/*  80 */       this.map.add(this.idList.getOrThrow(buf.readVarInt()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void writePacket(PacketByteBuf buf) {
/*  86 */     int i = getSize();
/*  87 */     buf.writeVarInt(i);
/*     */     
/*  89 */     for (int j = 0; j < i; j++) {
/*  90 */       buf.writeVarInt(this.idList.getRawId(this.map.get(j)));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPacketSize() {
/*  96 */     int i = VarInts.getSizeInBytes(getSize());
/*     */     
/*  98 */     for (int j = 0; j < getSize(); j++) {
/*  99 */       i += VarInts.getSizeInBytes(this.idList.getRawId(this.map.get(j)));
/*     */     }
/*     */     
/* 102 */     return i;
/*     */   }
/*     */   
/*     */   public List<T> getElements() {
/* 106 */     ArrayList<T> arrayList = new ArrayList<>();
/* 107 */     Objects.requireNonNull(arrayList); this.map.iterator().forEachRemaining(arrayList::add);
/* 108 */     return arrayList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 113 */     return this.map.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public Palette<T> copy(PaletteResizeListener<T> resizeListener) {
/* 118 */     return new BiMapPalette(this.idList, this.indexBits, resizeListener, this.map.copy());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\BiMapPalette.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */