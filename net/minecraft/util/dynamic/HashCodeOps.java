/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.google.common.hash.HashFunction;
/*     */ import com.google.common.hash.Hasher;
/*     */ import com.google.common.hash.Hashing;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HashCodeOps
/*     */   implements DynamicOps<HashCode>
/*     */ {
/*     */   private static final byte field_58094 = 1;
/*     */   private static final byte field_58095 = 2;
/*     */   private static final byte field_58096 = 3;
/*     */   private static final byte field_58097 = 4;
/*     */   private static final byte field_58098 = 5;
/*     */   private static final byte field_58099 = 6;
/*     */   private static final byte field_58100 = 7;
/*     */   private static final byte field_58101 = 8;
/*     */   private static final byte field_58102 = 9;
/*     */   private static final byte field_58103 = 10;
/*     */   private static final byte field_58104 = 11;
/*     */   private static final byte field_58105 = 12;
/*     */   private static final byte field_58106 = 13;
/*     */   private static final byte field_58107 = 14;
/*     */   private static final byte field_58108 = 15;
/*     */   private static final byte field_58109 = 16;
/*     */   private static final byte field_58110 = 17;
/*     */   private static final byte field_58111 = 18;
/*     */   private static final byte field_58112 = 19;
/*  51 */   private static final byte[] emptyByteArray = new byte[] { 1 }; private static final byte[] falseByteArray = new byte[] { 13, 0 }; private static final byte[] trueByteArray = new byte[] { 13, 1 }; public static final byte[] emptyMapByteArray = new byte[] { 2, 3 }; public static final byte[] emptyListByteArray = new byte[] { 4, 5 }; private static final DataResult<Object> ERROR = DataResult.error(() -> "Unsupported operation"); private static final Comparator<HashCode> HASH_CODE_COMPARATOR = Comparator.comparingLong(HashCode::padToLong); private static final Comparator<Map.Entry<HashCode, HashCode>> ENTRY_COMPARATOR = Map.Entry.<HashCode, HashCode>comparingByKey(HASH_CODE_COMPARATOR).thenComparing((Comparator)Map.Entry.comparingByValue(HASH_CODE_COMPARATOR)); private static final Comparator<Pair<HashCode, HashCode>> PAIR_COMPARATOR = Comparator.<Pair<HashCode, HashCode>, HashCode>comparing(Pair::getFirst, HASH_CODE_COMPARATOR).thenComparing(Pair::getSecond, HASH_CODE_COMPARATOR); public static final HashCodeOps INSTANCE = new HashCodeOps(Hashing.crc32c());
/*     */   
/*     */   final HashFunction function;
/*     */   
/*     */   final HashCode empty;
/*     */   
/*     */   private final HashCode emptyMap;
/*     */   
/*     */   private final HashCode emptyList;
/*     */   
/*     */   private final HashCode hashTrue;
/*     */   
/*     */   private final HashCode hashFalse;
/*     */   
/*     */   public HashCodeOps(HashFunction function) {
/*  66 */     this.function = function;
/*  67 */     this.empty = function.hashBytes(emptyByteArray);
/*  68 */     this.emptyMap = function.hashBytes(emptyMapByteArray);
/*  69 */     this.emptyList = function.hashBytes(emptyListByteArray);
/*  70 */     this.hashFalse = function.hashBytes(falseByteArray);
/*  71 */     this.hashTrue = function.hashBytes(trueByteArray);
/*     */   }
/*     */   
/*     */   public HashCode empty() {
/*  75 */     return this.empty;
/*     */   }
/*     */   
/*     */   public HashCode emptyMap() {
/*  79 */     return this.emptyMap;
/*     */   }
/*     */   
/*     */   public HashCode emptyList() {
/*  83 */     return this.emptyList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCode createNumeric(Number number) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: dup
/*     */     //   2: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   5: pop
/*     */     //   6: astore_2
/*     */     //   7: iconst_0
/*     */     //   8: istore_3
/*     */     //   9: aload_2
/*     */     //   10: iload_3
/*     */     //   11: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   16: tableswitch default -> 164, 0 -> 56, 1 -> 74, 2 -> 92, 3 -> 110, 4 -> 128, 5 -> 146
/*     */     //   56: aload_2
/*     */     //   57: checkcast java/lang/Byte
/*     */     //   60: astore #4
/*     */     //   62: aload_0
/*     */     //   63: aload #4
/*     */     //   65: invokevirtual byteValue : ()B
/*     */     //   68: invokevirtual createByte : (B)Lcom/google/common/hash/HashCode;
/*     */     //   71: goto -> 172
/*     */     //   74: aload_2
/*     */     //   75: checkcast java/lang/Short
/*     */     //   78: astore #5
/*     */     //   80: aload_0
/*     */     //   81: aload #5
/*     */     //   83: invokevirtual shortValue : ()S
/*     */     //   86: invokevirtual createShort : (S)Lcom/google/common/hash/HashCode;
/*     */     //   89: goto -> 172
/*     */     //   92: aload_2
/*     */     //   93: checkcast java/lang/Integer
/*     */     //   96: astore #6
/*     */     //   98: aload_0
/*     */     //   99: aload #6
/*     */     //   101: invokevirtual intValue : ()I
/*     */     //   104: invokevirtual createInt : (I)Lcom/google/common/hash/HashCode;
/*     */     //   107: goto -> 172
/*     */     //   110: aload_2
/*     */     //   111: checkcast java/lang/Long
/*     */     //   114: astore #7
/*     */     //   116: aload_0
/*     */     //   117: aload #7
/*     */     //   119: invokevirtual longValue : ()J
/*     */     //   122: invokevirtual createLong : (J)Lcom/google/common/hash/HashCode;
/*     */     //   125: goto -> 172
/*     */     //   128: aload_2
/*     */     //   129: checkcast java/lang/Double
/*     */     //   132: astore #8
/*     */     //   134: aload_0
/*     */     //   135: aload #8
/*     */     //   137: invokevirtual doubleValue : ()D
/*     */     //   140: invokevirtual createDouble : (D)Lcom/google/common/hash/HashCode;
/*     */     //   143: goto -> 172
/*     */     //   146: aload_2
/*     */     //   147: checkcast java/lang/Float
/*     */     //   150: astore #9
/*     */     //   152: aload_0
/*     */     //   153: aload #9
/*     */     //   155: invokevirtual floatValue : ()F
/*     */     //   158: invokevirtual createFloat : (F)Lcom/google/common/hash/HashCode;
/*     */     //   161: goto -> 172
/*     */     //   164: aload_0
/*     */     //   165: aload_1
/*     */     //   166: invokevirtual doubleValue : ()D
/*     */     //   169: invokevirtual createDouble : (D)Lcom/google/common/hash/HashCode;
/*     */     //   172: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #87	-> 0
/*     */     //   #88	-> 56
/*     */     //   #89	-> 74
/*     */     //   #90	-> 92
/*     */     //   #91	-> 110
/*     */     //   #92	-> 128
/*     */     //   #93	-> 146
/*     */     //   #94	-> 164
/*     */     //   #87	-> 172
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	173	0	this	Lnet/minecraft/util/dynamic/HashCodeOps;
/*     */     //   0	173	1	number	Ljava/lang/Number;
/*     */     //   62	12	4	byte_	Ljava/lang/Byte;
/*     */     //   80	12	5	short_	Ljava/lang/Short;
/*     */     //   98	12	6	integer	Ljava/lang/Integer;
/*     */     //   116	12	7	long_	Ljava/lang/Long;
/*     */     //   134	12	8	double_	Ljava/lang/Double;
/*     */     //   152	12	9	float_	Ljava/lang/Float;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HashCode createByte(byte b) {
/*  99 */     return this.function.newHasher(2).putByte((byte)6).putByte(b).hash();
/*     */   }
/*     */   
/*     */   public HashCode createShort(short s) {
/* 103 */     return this.function.newHasher(3).putByte((byte)7).putShort(s).hash();
/*     */   }
/*     */   
/*     */   public HashCode createInt(int i) {
/* 107 */     return this.function.newHasher(5).putByte((byte)8).putInt(i).hash();
/*     */   }
/*     */   
/*     */   public HashCode createLong(long l) {
/* 111 */     return this.function.newHasher(9).putByte((byte)9).putLong(l).hash();
/*     */   }
/*     */   
/*     */   public HashCode createFloat(float f) {
/* 115 */     return this.function.newHasher(5).putByte((byte)10).putFloat(f).hash();
/*     */   }
/*     */   
/*     */   public HashCode createDouble(double d) {
/* 119 */     return this.function.newHasher(9).putByte((byte)11).putDouble(d).hash();
/*     */   }
/*     */   
/*     */   public HashCode createString(String string) {
/* 123 */     return this.function.newHasher().putByte((byte)12).putInt(string.length()).putUnencodedChars(string).hash();
/*     */   }
/*     */   
/*     */   public HashCode createBoolean(boolean bl) {
/* 127 */     return bl ? this.hashTrue : this.hashFalse;
/*     */   }
/*     */   
/*     */   private static Hasher hash(Hasher hasher, Map<HashCode, HashCode> map) {
/* 131 */     hasher.putByte((byte)2);
/*     */ 
/*     */ 
/*     */     
/* 135 */     map.entrySet().stream().sorted(ENTRY_COMPARATOR).forEach(entry -> hasher.putBytes(((HashCode)entry.getKey()).asBytes()).putBytes(((HashCode)entry.getValue()).asBytes()));
/* 136 */     hasher.putByte((byte)3);
/* 137 */     return hasher;
/*     */   }
/*     */   
/*     */   static Hasher hash(Hasher hasher, Stream<Pair<HashCode, HashCode>> pairs) {
/* 141 */     hasher.putByte((byte)2);
/* 142 */     pairs.sorted(PAIR_COMPARATOR).forEach(pair -> hasher.putBytes(((HashCode)pair.getFirst()).asBytes()).putBytes(((HashCode)pair.getSecond()).asBytes()));
/* 143 */     hasher.putByte((byte)3);
/* 144 */     return hasher;
/*     */   }
/*     */   
/*     */   public HashCode createMap(Stream<Pair<HashCode, HashCode>> stream) {
/* 148 */     return hash(this.function.newHasher(), stream).hash();
/*     */   }
/*     */   
/*     */   public HashCode createMap(Map<HashCode, HashCode> map) {
/* 152 */     return hash(this.function.newHasher(), map).hash();
/*     */   }
/*     */   
/*     */   public HashCode createList(Stream<HashCode> stream) {
/* 156 */     Hasher hasher = this.function.newHasher();
/* 157 */     hasher.putByte((byte)4);
/* 158 */     stream.forEach(hashCode -> hasher.putBytes(hashCode.asBytes()));
/* 159 */     hasher.putByte((byte)5);
/* 160 */     return hasher.hash();
/*     */   }
/*     */   
/*     */   public HashCode createByteList(ByteBuffer byteBuffer) {
/* 164 */     Hasher hasher = this.function.newHasher();
/* 165 */     hasher.putByte((byte)14);
/* 166 */     hasher.putBytes(byteBuffer);
/* 167 */     hasher.putByte((byte)15);
/* 168 */     return hasher.hash();
/*     */   }
/*     */   
/*     */   public HashCode createIntList(IntStream intStream) {
/* 172 */     Hasher hasher = this.function.newHasher();
/* 173 */     hasher.putByte((byte)16);
/* 174 */     Objects.requireNonNull(hasher); intStream.forEach(hasher::putInt);
/* 175 */     hasher.putByte((byte)17);
/* 176 */     return hasher.hash();
/*     */   }
/*     */   
/*     */   public HashCode createLongList(LongStream longStream) {
/* 180 */     Hasher hasher = this.function.newHasher();
/* 181 */     hasher.putByte((byte)18);
/* 182 */     Objects.requireNonNull(hasher); longStream.forEach(hasher::putLong);
/* 183 */     hasher.putByte((byte)19);
/* 184 */     return hasher.hash();
/*     */   }
/*     */   
/*     */   public HashCode remove(HashCode hashCode, String string) {
/* 188 */     return hashCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<HashCode> mapBuilder() {
/* 193 */     return (RecordBuilder<HashCode>)new Builder(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public com.mojang.serialization.ListBuilder<HashCode> listBuilder() {
/* 198 */     return new ListBuilder(this);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 202 */     return "Hash " + String.valueOf(this.function);
/*     */   }
/*     */   
/*     */   public <U> U convertTo(DynamicOps<U> dynamicOps, HashCode hashCode) {
/* 206 */     throw new UnsupportedOperationException("Can't convert from this type");
/*     */   }
/*     */   
/*     */   public Number getNumberValue(HashCode hashCode, Number number) {
/* 210 */     return number;
/*     */   }
/*     */   
/*     */   public HashCode set(HashCode hashCode, String string, HashCode hashCode2) {
/* 214 */     return hashCode;
/*     */   }
/*     */   
/*     */   public HashCode update(HashCode hashCode, String string, Function<HashCode, HashCode> function) {
/* 218 */     return hashCode;
/*     */   }
/*     */   
/*     */   public HashCode updateGeneric(HashCode hashCode, HashCode hashCode2, Function<HashCode, HashCode> function) {
/* 222 */     return hashCode;
/*     */   }
/*     */   
/*     */   private static <T> DataResult<T> error() {
/* 226 */     return (DataResult)ERROR;
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> get(HashCode hashCode, String string) {
/* 230 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> getGeneric(HashCode hashCode, HashCode hashCode2) {
/* 234 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Number> getNumberValue(HashCode hashCode) {
/* 238 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Boolean> getBooleanValue(HashCode hashCode) {
/* 242 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<String> getStringValue(HashCode hashCode) {
/* 246 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> mergeToList(HashCode hashCode, HashCode hashCode2) {
/* 250 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> mergeToList(HashCode hashCode, List<HashCode> list) {
/* 254 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> mergeToMap(HashCode hashCode, HashCode hashCode2, HashCode hashCode3) {
/* 258 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> mergeToMap(HashCode hashCode, Map<HashCode, HashCode> map) {
/* 262 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<HashCode> mergeToMap(HashCode hashCode, MapLike<HashCode> mapLike) {
/* 266 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Stream<Pair<HashCode, HashCode>>> getMapValues(HashCode hashCode) {
/* 270 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<BiConsumer<HashCode, HashCode>>> getMapEntries(HashCode hashCode) {
/* 274 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Stream<HashCode>> getStream(HashCode hashCode) {
/* 278 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<Consumer<HashCode>>> getList(HashCode hashCode) {
/* 282 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<MapLike<HashCode>> getMap(HashCode hashCode) {
/* 286 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<ByteBuffer> getByteBuffer(HashCode hashCode) {
/* 290 */     return error();
/*     */   }
/*     */   
/*     */   public DataResult<IntStream> getIntStream(HashCode hashCode) {
/* 294 */     return error();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final class Builder
/*     */     extends RecordBuilder.AbstractUniversalBuilder<HashCode, List<Pair<HashCode, HashCode>>>
/*     */   {
/*     */     public Builder(HashCodeOps hashCodeOps) {
/* 303 */       super(hashCodeOps);
/*     */     }
/*     */     
/*     */     protected List<Pair<HashCode, HashCode>> initBuilder() {
/* 307 */       return new ArrayList<>();
/*     */     }
/*     */     
/*     */     protected List<Pair<HashCode, HashCode>> append(HashCode hashCode, HashCode hashCode2, List<Pair<HashCode, HashCode>> list) {
/* 311 */       list.add(Pair.of(hashCode, hashCode2));
/* 312 */       return list;
/*     */     }
/*     */     
/*     */     protected DataResult<HashCode> build(List<Pair<HashCode, HashCode>> list, HashCode hashCode) {
/* 316 */       if (!field_58119 && !hashCode.equals(this.field_58120.empty())) throw new AssertionError();
/*     */       
/* 318 */       return DataResult.success(HashCodeOps.hash(this.field_58120.function.newHasher(), list.stream()).hash());
/*     */     }
/*     */   }
/*     */   
/*     */   private class ListBuilder extends AbstractListBuilder<HashCode, Hasher> {
/*     */     public ListBuilder(HashCodeOps hashCodeOps) {
/* 324 */       super(hashCodeOps);
/*     */     }
/*     */     
/*     */     protected Hasher initBuilder() {
/* 328 */       return this.field_58118.function.newHasher().putByte((byte)4);
/*     */     }
/*     */     
/*     */     protected Hasher add(Hasher hasher, HashCode hashCode) {
/* 332 */       return hasher.putBytes(hashCode.asBytes());
/*     */     }
/*     */     
/*     */     protected DataResult<HashCode> build(Hasher hasher, HashCode hashCode) {
/* 336 */       if (!field_58117 && !hashCode.equals(this.field_58118.empty)) throw new AssertionError();
/*     */       
/* 338 */       hasher.putByte((byte)5);
/* 339 */       return DataResult.success(hasher.hash()); } } public DataResult<LongStream> getLongStream(HashCode hashCode) { return error(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\HashCodeOps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */