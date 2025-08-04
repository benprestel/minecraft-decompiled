/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Encoder;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.ListBuilder;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ 
/*     */ public abstract class ForwardingDynamicOps<T>
/*     */   implements DynamicOps<T>
/*     */ {
/*     */   protected final DynamicOps<T> delegate;
/*     */   
/*     */   protected ForwardingDynamicOps(DynamicOps<T> delegate) {
/*  29 */     this.delegate = delegate;
/*     */   }
/*     */ 
/*     */   
/*     */   public T empty() {
/*  34 */     return (T)this.delegate.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public T emptyMap() {
/*  39 */     return (T)this.delegate.emptyMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public T emptyList() {
/*  44 */     return (T)this.delegate.emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   public <U> U convertTo(DynamicOps<U> outputOps, T input) {
/*  49 */     return (U)(Objects.equals(outputOps, this.delegate) ? (Object)input : this.delegate.convertTo(outputOps, input));
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Number> getNumberValue(T input) {
/*  54 */     return this.delegate.getNumberValue(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createNumeric(Number number) {
/*  59 */     return (T)this.delegate.createNumeric(number);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createByte(byte b) {
/*  64 */     return (T)this.delegate.createByte(b);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createShort(short s) {
/*  69 */     return (T)this.delegate.createShort(s);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createInt(int i) {
/*  74 */     return (T)this.delegate.createInt(i);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createLong(long l) {
/*  79 */     return (T)this.delegate.createLong(l);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createFloat(float f) {
/*  84 */     return (T)this.delegate.createFloat(f);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createDouble(double d) {
/*  89 */     return (T)this.delegate.createDouble(d);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Boolean> getBooleanValue(T input) {
/*  94 */     return this.delegate.getBooleanValue(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createBoolean(boolean bl) {
/*  99 */     return (T)this.delegate.createBoolean(bl);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<String> getStringValue(T input) {
/* 104 */     return this.delegate.getStringValue(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createString(String string) {
/* 109 */     return (T)this.delegate.createString(string);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToList(T list, T value) {
/* 114 */     return this.delegate.mergeToList(list, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToList(T list, List<T> values) {
/* 119 */     return this.delegate.mergeToList(list, values);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToMap(T map, T key, T value) {
/* 124 */     return this.delegate.mergeToMap(map, key, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToMap(T map, MapLike<T> values) {
/* 129 */     return this.delegate.mergeToMap(map, values);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToMap(T map, Map<T, T> values) {
/* 134 */     return this.delegate.mergeToMap(map, values);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> mergeToPrimitive(T prefix, T value) {
/* 139 */     return this.delegate.mergeToPrimitive(prefix, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Stream<Pair<T, T>>> getMapValues(T input) {
/* 144 */     return this.delegate.getMapValues(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Consumer<BiConsumer<T, T>>> getMapEntries(T input) {
/* 149 */     return this.delegate.getMapEntries(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createMap(Map<T, T> map) {
/* 154 */     return (T)this.delegate.createMap(map);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createMap(Stream<Pair<T, T>> map) {
/* 159 */     return (T)this.delegate.createMap(map);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<MapLike<T>> getMap(T input) {
/* 164 */     return this.delegate.getMap(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Stream<T>> getStream(T input) {
/* 169 */     return this.delegate.getStream(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<Consumer<Consumer<T>>> getList(T input) {
/* 174 */     return this.delegate.getList(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createList(Stream<T> stream) {
/* 179 */     return (T)this.delegate.createList(stream);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<ByteBuffer> getByteBuffer(T input) {
/* 184 */     return this.delegate.getByteBuffer(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createByteList(ByteBuffer buf) {
/* 189 */     return (T)this.delegate.createByteList(buf);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<IntStream> getIntStream(T input) {
/* 194 */     return this.delegate.getIntStream(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createIntList(IntStream stream) {
/* 199 */     return (T)this.delegate.createIntList(stream);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<LongStream> getLongStream(T input) {
/* 204 */     return this.delegate.getLongStream(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public T createLongList(LongStream stream) {
/* 209 */     return (T)this.delegate.createLongList(stream);
/*     */   }
/*     */ 
/*     */   
/*     */   public T remove(T input, String key) {
/* 214 */     return (T)this.delegate.remove(input, key);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean compressMaps() {
/* 219 */     return this.delegate.compressMaps();
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<T> listBuilder() {
/* 224 */     return new ForwardingListBuilder(this, this.delegate.listBuilder());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected class ForwardingListBuilder
/*     */     implements ListBuilder<T>
/*     */   {
/*     */     private final ListBuilder<T> delegate;
/*     */ 
/*     */     
/*     */     protected ForwardingListBuilder(ForwardingDynamicOps forwardingDynamicOps, ListBuilder<T> delegate) {
/* 236 */       this.delegate = delegate;
/*     */     }
/*     */ 
/*     */     
/*     */     public DynamicOps<T> ops() {
/* 241 */       return this.field_58071;
/*     */     }
/*     */ 
/*     */     
/*     */     public DataResult<T> build(T prefix) {
/* 246 */       return this.delegate.build(prefix);
/*     */     }
/*     */ 
/*     */     
/*     */     public ListBuilder<T> add(T value) {
/* 251 */       this.delegate.add(value);
/* 252 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ListBuilder<T> add(DataResult<T> value) {
/* 257 */       this.delegate.add(value);
/* 258 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> ListBuilder<T> add(E value, Encoder<E> encoder) {
/* 263 */       this.delegate.add(encoder.encodeStart(ops(), value));
/* 264 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> ListBuilder<T> addAll(Iterable<E> values, Encoder<E> encoder) {
/* 269 */       values.forEach(value -> this.delegate.add(encoder.encode(value, ops(), ops().empty())));
/* 270 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ListBuilder<T> withErrorsFrom(DataResult<?> result) {
/* 275 */       this.delegate.withErrorsFrom(result);
/* 276 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ListBuilder<T> mapError(UnaryOperator<String> onError) {
/* 281 */       this.delegate.mapError(onError);
/* 282 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public DataResult<T> build(DataResult<T> prefix) {
/* 287 */       return this.delegate.build(prefix);
/*     */     }
/*     */   }
/*     */   
/*     */   protected class ForwardingRecordBuilder implements RecordBuilder<T> {
/*     */     private final RecordBuilder<T> delegate;
/*     */     
/*     */     protected ForwardingRecordBuilder(ForwardingDynamicOps forwardingDynamicOps, RecordBuilder<T> delegate) {
/* 295 */       this.delegate = delegate;
/*     */     }
/*     */ 
/*     */     
/*     */     public DynamicOps<T> ops() {
/* 300 */       return this.field_58073;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> add(T key, T value) {
/* 305 */       this.delegate.add(key, value);
/* 306 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> add(T key, DataResult<T> value) {
/* 311 */       this.delegate.add(key, value);
/* 312 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> add(DataResult<T> key, DataResult<T> value) {
/* 317 */       this.delegate.add(key, value);
/* 318 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> add(String key, T value) {
/* 323 */       this.delegate.add(key, value);
/* 324 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> add(String key, DataResult<T> value) {
/* 329 */       this.delegate.add(key, value);
/* 330 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> RecordBuilder<T> add(String key, E value, Encoder<E> encoder) {
/* 335 */       return this.delegate.add(key, encoder.encodeStart(ops(), value));
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> withErrorsFrom(DataResult<?> result) {
/* 340 */       this.delegate.withErrorsFrom(result);
/* 341 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> setLifecycle(Lifecycle lifecycle) {
/* 346 */       this.delegate.setLifecycle(lifecycle);
/* 347 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public RecordBuilder<T> mapError(UnaryOperator<String> onError) {
/* 352 */       this.delegate.mapError(onError);
/* 353 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public DataResult<T> build(T prefix) {
/* 358 */       return this.delegate.build(prefix);
/*     */     }
/*     */ 
/*     */     
/*     */     public DataResult<T> build(DataResult<T> prefix) {
/* 363 */       return this.delegate.build(prefix); } } public RecordBuilder<T> mapBuilder() { return new ForwardingRecordBuilder(this, this.delegate.mapBuilder()); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\ForwardingDynamicOps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */