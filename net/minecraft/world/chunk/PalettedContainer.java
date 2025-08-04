/*     */ package net.minecraft.world.chunk;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntArraySet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.IntUnaryOperator;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.LongStream;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.util.collection.EmptyPaletteStorage;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.collection.PackedIntegerArray;
/*     */ import net.minecraft.util.collection.PaletteStorage;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.thread.LockHelper;
/*     */ 
/*     */ public class PalettedContainer<T> implements PaletteResizeListener<T>, ReadableContainer<T> {
/*     */   private static final int field_34557 = 0;
/*     */   private final PaletteResizeListener<T> dummyListener;
/*     */   private final IndexedIterable<T> idList;
/*     */   private volatile Data<T> data;
/*     */   private final PaletteProvider paletteProvider;
/*     */   private final LockHelper lockHelper;
/*     */   
/*     */   public PalettedContainer(IndexedIterable<T> idList, PaletteProvider paletteProvider, DataProvider<T> dataProvider, PaletteStorage storage, List<T> paletteEntries) {
/*  34 */     this.dummyListener = ((newSize, added) -> 0); this.lockHelper = new LockHelper("PalettedContainer");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     this.idList = idList;
/* 100 */     this.paletteProvider = paletteProvider;
/* 101 */     this.data = new Data<>(dataProvider, storage, dataProvider.factory().create(dataProvider.bits(), idList, this, paletteEntries));
/*     */   } private PalettedContainer(IndexedIterable<T> idList, PaletteProvider paletteProvider, Data<T> data) {
/*     */     this.dummyListener = ((newSize, added) -> 0);
/*     */     this.lockHelper = new LockHelper("PalettedContainer");
/* 105 */     this.idList = idList;
/* 106 */     this.paletteProvider = paletteProvider;
/* 107 */     this.data = data;
/*     */   } private PalettedContainer(PalettedContainer<T> container) {
/*     */     this.dummyListener = ((newSize, added) -> 0);
/*     */     this.lockHelper = new LockHelper("PalettedContainer");
/* 111 */     this.idList = container.idList;
/* 112 */     this.paletteProvider = container.paletteProvider;
/* 113 */     this.data = container.data.copy(this);
/*     */   }
/*     */   public PalettedContainer(IndexedIterable<T> idList, T object, PaletteProvider paletteProvider) { this.dummyListener = ((newSize, added) -> 0);
/*     */     this.lockHelper = new LockHelper("PalettedContainer");
/* 117 */     this.paletteProvider = paletteProvider;
/* 118 */     this.idList = idList;
/* 119 */     this.data = getCompatibleData(null, 0);
/* 120 */     this.data.palette.index(object); } public void lock() { this.lockHelper.lock(); } public void unlock() {
/*     */     this.lockHelper.unlock();
/*     */   } public static <T> Codec<PalettedContainer<T>> createPalettedContainerCodec(IndexedIterable<T> idList, Codec<T> entryCodec, PaletteProvider paletteProvider, T defaultValue) {
/*     */     ReadableContainer.Reader<T, PalettedContainer<T>> reader = PalettedContainer::read;
/*     */     return createCodec(idList, entryCodec, paletteProvider, defaultValue, reader);
/*     */   } public static <T> Codec<ReadableContainer<T>> createReadableContainerCodec(IndexedIterable<T> idList, Codec<T> entryCodec, PaletteProvider paletteProvider, T defaultValue) {
/*     */     ReadableContainer.Reader<T, ReadableContainer<T>> reader = (idListx, paletteProviderx, serialized) -> read(idListx, paletteProviderx, serialized).map(());
/*     */     return createCodec(idList, entryCodec, paletteProvider, defaultValue, reader);
/*     */   } private static <T, C extends ReadableContainer<T>> Codec<C> createCodec(IndexedIterable<T> idList, Codec<T> entryCodec, PaletteProvider provider, T defaultValue, ReadableContainer.Reader<T, C> reader) {
/*     */     return RecordCodecBuilder.create(instance -> instance.group((App)codec.mapResult(Codecs.orElsePartial(object)).listOf().fieldOf("palette").forGetter(ReadableContainer.Serialized::paletteEntries), (App)Codec.LONG_STREAM.lenientOptionalFieldOf("data").forGetter(ReadableContainer.Serialized::storage)).apply((Applicative)instance, Serialized::new)).comapFlatMap(serialized -> reader.read(indexedIterable, paletteProvider, serialized), container -> container.serialize(indexedIterable, paletteProvider));
/*     */   }
/*     */   private Data<T> getCompatibleData(@Nullable Data<T> previousData, int bits) {
/* 132 */     DataProvider<T> dataProvider = this.paletteProvider.createDataProvider(this.idList, bits);
/* 133 */     if (previousData != null && dataProvider.equals(previousData.configuration()))
/* 134 */       return previousData; 
/* 135 */     return dataProvider.createData(this.idList, this, this.paletteProvider.getContainerSize());
/*     */   }
/*     */ 
/*     */   
/*     */   public int onResize(int i, T object) {
/* 140 */     Data<T> data = this.data;
/* 141 */     Data<T> data2 = getCompatibleData(data, i);
/* 142 */     data2.importFrom(data.palette, data.storage);
/* 143 */     this.data = data2;
/* 144 */     return data2.palette.index(object);
/*     */   }
/*     */   
/*     */   public T swap(int x, int y, int z, T value) {
/* 148 */     lock();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 157 */       return swap(this.paletteProvider.computeIndex(x, y, z), value);
/*     */     } finally {
/*     */       unlock();
/*     */     }  } public T swapUnsafe(int x, int y, int z, T value) {
/* 161 */     return swap(this.paletteProvider.computeIndex(x, y, z), value);
/*     */   }
/*     */   
/*     */   private T swap(int index, T value) {
/* 165 */     int i = this.data.palette.index(value);
/* 166 */     int j = this.data.storage.swap(index, i);
/* 167 */     return this.data.palette.get(j);
/*     */   }
/*     */   
/*     */   public void set(int x, int y, int z, T value) {
/* 171 */     lock();
/*     */     
/*     */     try {
/* 174 */       set(this.paletteProvider.computeIndex(x, y, z), value);
/*     */     } finally {
/* 176 */       unlock();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void set(int index, T value) {
/* 181 */     int i = this.data.palette.index(value);
/* 182 */     this.data.storage.set(index, i);
/*     */   }
/*     */ 
/*     */   
/*     */   public T get(int x, int y, int z) {
/* 187 */     return get(this.paletteProvider.computeIndex(x, y, z));
/*     */   }
/*     */   
/*     */   protected T get(int index) {
/* 191 */     Data<T> data = this.data;
/* 192 */     return data.palette.get(data.storage.get(index));
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachValue(Consumer<T> action) {
/* 197 */     Palette<T> palette = this.data.palette();
/* 198 */     IntArraySet intArraySet = new IntArraySet();
/* 199 */     Objects.requireNonNull(intArraySet); this.data.storage.forEach(intArraySet::add);
/* 200 */     intArraySet.forEach(id -> consumer.accept(palette.get(id)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void readPacket(PacketByteBuf buf) {
/* 210 */     lock();
/*     */     
/*     */     try {
/* 213 */       int i = buf.readByte();
/* 214 */       Data<T> data = getCompatibleData(this.data, i);
/* 215 */       data.palette.readPacket(buf);
/* 216 */       buf.readFixedLengthLongArray(data.storage.getData());
/* 217 */       this.data = data;
/*     */     } finally {
/* 219 */       unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void writePacket(PacketByteBuf buf) {
/* 225 */     lock();
/*     */     
/*     */     try {
/* 228 */       this.data.writePacket(buf);
/*     */     } finally {
/* 230 */       unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T> DataResult<PalettedContainer<T>> read(IndexedIterable<T> idList, PaletteProvider paletteProvider, ReadableContainer.Serialized<T> serialized) {
/*     */     PackedIntegerArray packedIntegerArray;
/* 237 */     List<T> list = serialized.paletteEntries();
/* 238 */     int i = paletteProvider.getContainerSize();
/* 239 */     int j = paletteProvider.getBits(idList, list.size());
/* 240 */     DataProvider<T> dataProvider = paletteProvider.createDataProvider(idList, j);
/*     */     
/* 242 */     if (j == 0) {
/* 243 */       EmptyPaletteStorage emptyPaletteStorage = new EmptyPaletteStorage(i);
/*     */     } else {
/* 245 */       Optional<LongStream> optional = serialized.storage();
/* 246 */       if (optional.isEmpty()) {
/* 247 */         return DataResult.error(() -> "Missing values for non-zero storage");
/*     */       }
/*     */       
/* 250 */       long[] ls = ((LongStream)optional.get()).toArray();
/*     */       
/*     */       try {
/* 253 */         if (dataProvider.factory() == PaletteProvider.ID_LIST) {
/* 254 */           Palette<T> palette = new BiMapPalette<>(idList, j, (id, value) -> 0, list);
/* 255 */           PackedIntegerArray packedIntegerArray1 = new PackedIntegerArray(j, i, ls);
/* 256 */           int[] is = new int[i];
/* 257 */           packedIntegerArray1.writePaletteIndices(is);
/* 258 */           applyEach(is, id -> indexedIterable.getRawId(palette.get(id)));
/* 259 */           packedIntegerArray = new PackedIntegerArray(dataProvider.bits(), i, is);
/*     */         } else {
/* 261 */           packedIntegerArray = new PackedIntegerArray(dataProvider.bits(), i, ls);
/*     */         } 
/* 263 */       } catch (net.minecraft.util.collection.PackedIntegerArray.InvalidLengthException invalidLengthException) {
/* 264 */         return DataResult.error(() -> "Failed to read PalettedContainer: " + invalidLengthException.getMessage());
/*     */       } 
/*     */     } 
/*     */     
/* 268 */     return DataResult.success(new PalettedContainer<>(idList, paletteProvider, dataProvider, (PaletteStorage)packedIntegerArray, list));
/*     */   }
/*     */ 
/*     */   
/*     */   public ReadableContainer.Serialized<T> serialize(IndexedIterable<T> idList, PaletteProvider paletteProvider) {
/* 273 */     lock();
/*     */     
/*     */     try {
/*     */       Optional<LongStream> optional;
/* 277 */       BiMapPalette<T> biMapPalette = new BiMapPalette<>(idList, this.data.storage.getElementBits(), this.dummyListener);
/* 278 */       int i = paletteProvider.getContainerSize();
/* 279 */       int[] is = new int[i];
/* 280 */       this.data.storage.writePaletteIndices(is);
/* 281 */       applyEach(is, id -> biMapPalette.index(this.data.palette.get(id)));
/* 282 */       int j = paletteProvider.getBits(idList, biMapPalette.getSize());
/*     */       
/* 284 */       if (j != 0) {
/* 285 */         PackedIntegerArray packedIntegerArray = new PackedIntegerArray(j, i, is);
/* 286 */         optional = Optional.of(Arrays.stream(packedIntegerArray.getData()));
/*     */       } else {
/* 288 */         optional = Optional.empty();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 296 */       return new ReadableContainer.Serialized(biMapPalette.getElements(), optional);
/*     */     } finally {
/*     */       unlock();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> void applyEach(int[] is, IntUnaryOperator applier) {
/* 307 */     int i = -1;
/* 308 */     int j = -1;
/*     */     
/* 310 */     for (int k = 0; k < is.length; k++) {
/* 311 */       int l = is[k];
/* 312 */       if (l != i) {
/* 313 */         i = l;
/* 314 */         j = applier.applyAsInt(l);
/*     */       } 
/*     */       
/* 317 */       is[k] = j;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPacketSize() {
/* 323 */     return this.data.getPacketSize();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasAny(Predicate<T> predicate) {
/* 328 */     return this.data.palette.hasAny(predicate);
/*     */   }
/*     */ 
/*     */   
/*     */   public PalettedContainer<T> copy() {
/* 333 */     return new PalettedContainer(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public PalettedContainer<T> slice() {
/* 338 */     return new PalettedContainer(this.idList, this.data.palette.get(0), this.paletteProvider);
/*     */   }
/*     */ 
/*     */   
/*     */   public void count(Counter<T> counter) {
/* 343 */     if (this.data.palette.getSize() == 1) {
/* 344 */       counter.accept(this.data.palette.get(0), this.data.storage.getSize()); return;
/*     */     } 
/* 346 */     Int2IntOpenHashMap int2IntOpenHashMap = new Int2IntOpenHashMap();
/* 347 */     this.data.storage.forEach(key -> int2IntOpenHashMap.addTo(key, 1));
/* 348 */     int2IntOpenHashMap.int2IntEntrySet().forEach(entry -> counter.accept(this.data.palette.get(entry.getIntKey()), entry.getIntValue()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class Data<T>
/*     */     extends Record
/*     */   {
/*     */     private final PalettedContainer.DataProvider<T> configuration;
/*     */ 
/*     */     
/*     */     final PaletteStorage storage;
/*     */ 
/*     */     
/*     */     final Palette<T> palette;
/*     */ 
/*     */ 
/*     */     
/*     */     Data(PalettedContainer.DataProvider<T> configuration, PaletteStorage storage, Palette<T> palette) {
/*     */       this.configuration = configuration;
/*     */       this.storage = storage;
/*     */       this.palette = palette;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void importFrom(Palette<T> palette, PaletteStorage storage) {
/* 375 */       for (int i = 0; i < storage.getSize(); i++) {
/* 376 */         T object = palette.get(storage.get(i));
/* 377 */         this.storage.set(i, this.palette.index(object));
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getPacketSize() {
/* 387 */       return 1 + this.palette.getPacketSize() + (this.storage.getData()).length * 8;
/*     */     }
/*     */     
/*     */     public void writePacket(PacketByteBuf buf) {
/* 391 */       buf.writeByte(this.storage.getElementBits());
/* 392 */       this.palette.writePacket(buf);
/* 393 */       buf.writeFixedLengthLongArray(this.storage.getData());
/*     */     }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/PalettedContainer$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data<TT;>; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/PalettedContainer$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data<TT;>; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/PalettedContainer$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 397 */       //   0	8	0	this	Lnet/minecraft/world/chunk/PalettedContainer$Data<TT;>; } public Data<T> copy(PaletteResizeListener<T> resizeListener) { return new Data(this.configuration, this.storage.copy(), this.palette.copy(resizeListener)); } public PalettedContainer.DataProvider<T> configuration() {
/*     */       return this.configuration;
/*     */     } public PaletteStorage storage() {
/*     */       return this.storage;
/*     */     } public Palette<T> palette() {
/*     */       return this.palette;
/*     */     } } private static final class DataProvider<T> extends Record { private final Palette.Factory factory; private final int bits; DataProvider(Palette.Factory factory, int i) {
/*     */       this.factory = factory;
/*     */       this.bits = i;
/*     */     } public PalettedContainer.Data<T> createData(IndexedIterable<T> idList, PaletteResizeListener<T> listener, int size) {
/* 407 */       PaletteStorage paletteStorage = (this.bits == 0) ? (PaletteStorage)new EmptyPaletteStorage(size) : (PaletteStorage)new PackedIntegerArray(this.bits, size);
/* 408 */       Palette<T> palette = this.factory.create(this.bits, idList, listener, List.of());
/* 409 */       return new PalettedContainer.Data<>(this, paletteStorage, palette);
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider<TT;>;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider<TT;>;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/PalettedContainer$DataProvider<TT;>;
/*     */     }
/*     */     public Palette.Factory factory() {
/*     */       return this.factory;
/*     */     }
/*     */     public int bits() {
/*     */       return this.bits;
/*     */     } }
/*     */   public static abstract class PaletteProvider { public static final Palette.Factory SINGULAR = SingularPalette::create; public static final Palette.Factory ARRAY = ArrayPalette::create; public static final Palette.Factory BI_MAP = BiMapPalette::create;
/*     */     static final Palette.Factory ID_LIST = IdListPalette::create;
/*     */     
/*     */     public static final PaletteProvider BLOCK_STATE = new PaletteProvider(4) { public <A> PalettedContainer.DataProvider<A> createDataProvider(IndexedIterable<A> idList, int bits) {
/* 430 */           switch (bits) { case 0: case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8:  }  return 
/*     */ 
/*     */ 
/*     */             
/* 434 */             new PalettedContainer.DataProvider<>(PalettedContainer.PaletteProvider.ID_LIST, MathHelper.ceilLog2(idList.size()));
/*     */         } }
/*     */     ;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static final PaletteProvider BIOME = new PaletteProvider(2)
/*     */       {
/*     */         public <A> PalettedContainer.DataProvider<A> createDataProvider(IndexedIterable<A> idList, int bits) {
/* 445 */           switch (bits) { case 0: case 1: case 2: case 3:  }  return 
/*     */ 
/*     */             
/* 448 */             new PalettedContainer.DataProvider<>(PalettedContainer.PaletteProvider.ID_LIST, MathHelper.ceilLog2(idList.size()));
/*     */         }
/*     */       };
/*     */     
/*     */     private final int edgeBits;
/*     */     
/*     */     PaletteProvider(int edgeBits) {
/* 455 */       this.edgeBits = edgeBits;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getContainerSize() {
/* 462 */       return 1 << this.edgeBits * 3;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int computeIndex(int x, int y, int z) {
/* 473 */       return (y << this.edgeBits | z) << this.edgeBits | x;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract <A> PalettedContainer.DataProvider<A> createDataProvider(IndexedIterable<A> param1IndexedIterable, int param1Int);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     <A> int getBits(IndexedIterable<A> idList, int size) {
/* 488 */       int i = MathHelper.ceilLog2(size);
/* 489 */       PalettedContainer.DataProvider<A> dataProvider = createDataProvider(idList, i);
/* 490 */       return (dataProvider.factory() == ID_LIST) ? i : dataProvider.bits();
/*     */     } }
/*     */ 
/*     */   
/*     */   class null extends PaletteProvider {
/*     */     null(int i) {
/*     */       super(i);
/*     */     }
/*     */     
/*     */     public <A> PalettedContainer.DataProvider<A> createDataProvider(IndexedIterable<A> idList, int bits) {
/*     */       switch (bits) {
/*     */         case 0:
/*     */         
/*     */         case 1:
/*     */         case 2:
/*     */         case 3:
/*     */         case 4:
/*     */         
/*     */         case 5:
/*     */         case 6:
/*     */         case 7:
/*     */         case 8:
/*     */         
/*     */       } 
/*     */       return new PalettedContainer.DataProvider<>(PalettedContainer.PaletteProvider.ID_LIST, MathHelper.ceilLog2(idList.size()));
/*     */     }
/*     */   }
/*     */   
/*     */   class null extends PaletteProvider {
/*     */     null(int i) {
/*     */       super(i);
/*     */     }
/*     */     
/*     */     public <A> PalettedContainer.DataProvider<A> createDataProvider(IndexedIterable<A> idList, int bits) {
/*     */       switch (bits) {
/*     */         case 0:
/*     */         
/*     */         case 1:
/*     */         case 2:
/*     */         case 3:
/*     */         
/*     */       } 
/*     */       return new PalettedContainer.DataProvider<>(PalettedContainer.PaletteProvider.ID_LIST, MathHelper.ceilLog2(idList.size()));
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Counter<T> {
/*     */     void accept(T param1T, int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\PalettedContainer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */