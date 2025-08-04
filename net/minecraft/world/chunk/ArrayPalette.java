/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArrayPalette<T>
/*     */   implements Palette<T>
/*     */ {
/*     */   private final IndexedIterable<T> idList;
/*     */   private final T[] array;
/*     */   private final PaletteResizeListener<T> listener;
/*     */   private final int indexBits;
/*     */   private int size;
/*     */   
/*     */   private ArrayPalette(IndexedIterable<T> idList, int bits, PaletteResizeListener<T> listener, List<T> list) {
/*  22 */     this.idList = idList;
/*  23 */     this.array = (T[])new Object[1 << bits];
/*  24 */     this.indexBits = bits;
/*  25 */     this.listener = listener;
/*  26 */     Validate.isTrue((list.size() <= this.array.length), "Can't initialize LinearPalette of size %d with %d entries", new Object[] { Integer.valueOf(this.array.length), Integer.valueOf(list.size()) });
/*     */     
/*  28 */     for (int i = 0; i < list.size(); i++) {
/*  29 */       this.array[i] = list.get(i);
/*     */     }
/*     */     
/*  32 */     this.size = list.size();
/*     */   }
/*     */   
/*     */   private ArrayPalette(IndexedIterable<T> idList, T[] array, PaletteResizeListener<T> listener, int indexBits, int size) {
/*  36 */     this.idList = idList;
/*  37 */     this.array = array;
/*  38 */     this.listener = listener;
/*  39 */     this.indexBits = indexBits;
/*  40 */     this.size = size;
/*     */   }
/*     */   
/*     */   public static <A> Palette<A> create(int bits, IndexedIterable<A> idList, PaletteResizeListener<A> listener, List<A> list) {
/*  44 */     return new ArrayPalette<>(idList, bits, listener, list);
/*     */   }
/*     */   
/*     */   public int index(T object) {
/*     */     int i;
/*  49 */     for (i = 0; i < this.size; i++) {
/*  50 */       if (this.array[i] == object) {
/*  51 */         return i;
/*     */       }
/*     */     } 
/*     */     
/*  55 */     i = this.size;
/*  56 */     if (i < this.array.length) {
/*  57 */       this.array[i] = object;
/*  58 */       this.size++;
/*  59 */       return i;
/*     */     } 
/*  61 */     return this.listener.onResize(this.indexBits + 1, object);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasAny(Predicate<T> predicate) {
/*  67 */     for (int i = 0; i < this.size; i++) {
/*  68 */       if (predicate.test(this.array[i])) {
/*  69 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  73 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public T get(int id) {
/*  78 */     if (id >= 0 && id < this.size) {
/*  79 */       return this.array[id];
/*     */     }
/*  81 */     throw new EntryMissingException(id);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void readPacket(PacketByteBuf buf) {
/*  87 */     this.size = buf.readVarInt();
/*     */     
/*  89 */     for (int i = 0; i < this.size; i++) {
/*  90 */       this.array[i] = (T)this.idList.getOrThrow(buf.readVarInt());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void writePacket(PacketByteBuf buf) {
/*  96 */     buf.writeVarInt(this.size);
/*     */     
/*  98 */     for (int i = 0; i < this.size; i++) {
/*  99 */       buf.writeVarInt(this.idList.getRawId(this.array[i]));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPacketSize() {
/* 105 */     int i = VarInts.getSizeInBytes(getSize());
/*     */     
/* 107 */     for (int j = 0; j < getSize(); j++) {
/* 108 */       i += VarInts.getSizeInBytes(this.idList.getRawId(this.array[j]));
/*     */     }
/*     */     
/* 111 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 116 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public Palette<T> copy(PaletteResizeListener<T> resizeListener) {
/* 121 */     return new ArrayPalette(this.idList, (T[])this.array.clone(), resizeListener, this.indexBits, this.size);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ArrayPalette.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */