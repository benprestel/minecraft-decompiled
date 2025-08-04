/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.ListBuilder;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.Unit;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NullOps
/*     */   implements DynamicOps<Unit>
/*     */ {
/*     */   public static final NullOps INSTANCE = new NullOps();
/*     */   
/*     */   public <U> U convertTo(DynamicOps<U> dynamicOps, Unit unit) {
/*  27 */     return (U)dynamicOps.empty();
/*     */   }
/*     */   
/*     */   public Unit empty() {
/*  31 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit emptyMap() {
/*  35 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit emptyList() {
/*  39 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createNumeric(Number number) {
/*  43 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createByte(byte b) {
/*  47 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createShort(short s) {
/*  51 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createInt(int i) {
/*  55 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createLong(long l) {
/*  59 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createFloat(float f) {
/*  63 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createDouble(double d) {
/*  67 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createBoolean(boolean bl) {
/*  71 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createString(String string) {
/*  75 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public DataResult<Number> getNumberValue(Unit unit) {
/*  79 */     return DataResult.error(() -> "Not a number");
/*     */   }
/*     */   
/*     */   public DataResult<Boolean> getBooleanValue(Unit unit) {
/*  83 */     return DataResult.error(() -> "Not a boolean");
/*     */   }
/*     */   
/*     */   public DataResult<String> getStringValue(Unit unit) {
/*  87 */     return DataResult.error(() -> "Not a string");
/*     */   }
/*     */   
/*     */   public DataResult<Unit> mergeToList(Unit unit, Unit unit2) {
/*  91 */     return DataResult.success(Unit.INSTANCE);
/*     */   }
/*     */   
/*     */   public DataResult<Unit> mergeToList(Unit unit, List<Unit> list) {
/*  95 */     return DataResult.success(Unit.INSTANCE);
/*     */   }
/*     */   
/*     */   public DataResult<Unit> mergeToMap(Unit unit, Unit unit2, Unit unit3) {
/*  99 */     return DataResult.success(Unit.INSTANCE);
/*     */   }
/*     */   
/*     */   public DataResult<Unit> mergeToMap(Unit unit, Map<Unit, Unit> map) {
/* 103 */     return DataResult.success(Unit.INSTANCE);
/*     */   }
/*     */   
/*     */   public DataResult<Unit> mergeToMap(Unit unit, MapLike<Unit> mapLike) {
/* 107 */     return DataResult.success(Unit.INSTANCE);
/*     */   }
/*     */   
/*     */   public DataResult<Stream<Pair<Unit, Unit>>> getMapValues(Unit unit) {
/* 111 */     return DataResult.error(() -> "Not a map");
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<BiConsumer<Unit, Unit>>> getMapEntries(Unit unit) {
/* 115 */     return DataResult.error(() -> "Not a map");
/*     */   }
/*     */   
/*     */   public DataResult<MapLike<Unit>> getMap(Unit unit) {
/* 119 */     return DataResult.error(() -> "Not a map");
/*     */   }
/*     */   
/*     */   public DataResult<Stream<Unit>> getStream(Unit unit) {
/* 123 */     return DataResult.error(() -> "Not a list");
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<Consumer<Unit>>> getList(Unit unit) {
/* 127 */     return DataResult.error(() -> "Not a list");
/*     */   }
/*     */   
/*     */   public DataResult<ByteBuffer> getByteBuffer(Unit unit) {
/* 131 */     return DataResult.error(() -> "Not a byte list");
/*     */   }
/*     */   
/*     */   public DataResult<IntStream> getIntStream(Unit unit) {
/* 135 */     return DataResult.error(() -> "Not an int list");
/*     */   }
/*     */   
/*     */   public DataResult<LongStream> getLongStream(Unit unit) {
/* 139 */     return DataResult.error(() -> "Not a long list");
/*     */   }
/*     */   
/*     */   public Unit createMap(Stream<Pair<Unit, Unit>> stream) {
/* 143 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createMap(Map<Unit, Unit> map) {
/* 147 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createList(Stream<Unit> stream) {
/* 151 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createByteList(ByteBuffer byteBuffer) {
/* 155 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createIntList(IntStream intStream) {
/* 159 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit createLongList(LongStream longStream) {
/* 163 */     return Unit.INSTANCE;
/*     */   }
/*     */   
/*     */   public Unit remove(Unit unit, String string) {
/* 167 */     return unit;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<Unit> mapBuilder() {
/* 172 */     return (RecordBuilder<Unit>)new NullMapBuilder(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<Unit> listBuilder() {
/* 177 */     return new NullListBuilder(this);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 181 */     return "Null";
/*     */   }
/*     */   
/*     */   private static final class NullListBuilder extends AbstractListBuilder<Unit, Unit> {
/*     */     public NullListBuilder(DynamicOps<Unit> dynamicOps) {
/* 186 */       super(dynamicOps);
/*     */     }
/*     */     
/*     */     protected Unit initBuilder() {
/* 190 */       return Unit.INSTANCE;
/*     */     }
/*     */     
/*     */     protected Unit add(Unit unit, Unit unit2) {
/* 194 */       return unit;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected DataResult<Unit> build(Unit unit, Unit unit2)
/*     */     {
/* 216 */       return DataResult.success(unit); } } private static final class NullMapBuilder extends RecordBuilder.AbstractUniversalBuilder<Unit, Unit> { protected DataResult<Unit> build(Unit unit, Unit unit2) { return DataResult.success(unit2); }
/*     */ 
/*     */     
/*     */     public NullMapBuilder(DynamicOps<Unit> ops) {
/*     */       super(ops);
/*     */     }
/*     */     
/*     */     protected Unit initBuilder() {
/*     */       return Unit.INSTANCE;
/*     */     }
/*     */     
/*     */     protected Unit append(Unit unit, Unit unit2, Unit unit3) {
/*     */       return unit3;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\NullOps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */