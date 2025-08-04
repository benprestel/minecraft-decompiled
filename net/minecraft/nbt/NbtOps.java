/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import it.unimi.dsi.fastutil.bytes.ByteArrayList;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class NbtOps
/*     */   implements DynamicOps<NbtElement>
/*     */ {
/*     */   public static final NbtOps INSTANCE = new NbtOps();
/*     */   
/*     */   public NbtElement empty() {
/*  56 */     return NbtEnd.INSTANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <U> U convertTo(DynamicOps<U> dynamicOps, NbtElement nbtElement) {
/*     */     // Byte code:
/*     */     //   0: aload_2
/*     */     //   1: dup
/*     */     //   2: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   5: pop
/*     */     //   6: astore_3
/*     */     //   7: iconst_0
/*     */     //   8: istore #4
/*     */     //   10: aload_3
/*     */     //   11: iload #4
/*     */     //   13: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   18: tableswitch default -> 84, 0 -> 94, 1 -> 112, 2 -> 143, 3 -> 174, 4 -> 205, 5 -> 236, 6 -> 267, 7 -> 298, 8 -> 324, 9 -> 355, 10 -> 374, 11 -> 393, 12 -> 419
/*     */     //   84: new java/lang/MatchException
/*     */     //   87: dup
/*     */     //   88: aconst_null
/*     */     //   89: aconst_null
/*     */     //   90: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   93: athrow
/*     */     //   94: aload_3
/*     */     //   95: checkcast net/minecraft/nbt/NbtEnd
/*     */     //   98: astore #5
/*     */     //   100: aload_1
/*     */     //   101: invokeinterface empty : ()Ljava/lang/Object;
/*     */     //   106: checkcast java/lang/Object
/*     */     //   109: goto -> 442
/*     */     //   112: aload_3
/*     */     //   113: checkcast net/minecraft/nbt/NbtByte
/*     */     //   116: astore #6
/*     */     //   118: aload #6
/*     */     //   120: invokevirtual value : ()B
/*     */     //   123: istore #8
/*     */     //   125: iload #8
/*     */     //   127: istore #7
/*     */     //   129: aload_1
/*     */     //   130: iload #7
/*     */     //   132: invokeinterface createByte : (B)Ljava/lang/Object;
/*     */     //   137: checkcast java/lang/Object
/*     */     //   140: goto -> 442
/*     */     //   143: aload_3
/*     */     //   144: checkcast net/minecraft/nbt/NbtShort
/*     */     //   147: astore #8
/*     */     //   149: aload #8
/*     */     //   151: invokevirtual value : ()S
/*     */     //   154: istore #10
/*     */     //   156: iload #10
/*     */     //   158: istore #9
/*     */     //   160: aload_1
/*     */     //   161: iload #9
/*     */     //   163: invokeinterface createShort : (S)Ljava/lang/Object;
/*     */     //   168: checkcast java/lang/Object
/*     */     //   171: goto -> 442
/*     */     //   174: aload_3
/*     */     //   175: checkcast net/minecraft/nbt/NbtInt
/*     */     //   178: astore #10
/*     */     //   180: aload #10
/*     */     //   182: invokevirtual value : ()I
/*     */     //   185: istore #12
/*     */     //   187: iload #12
/*     */     //   189: istore #11
/*     */     //   191: aload_1
/*     */     //   192: iload #11
/*     */     //   194: invokeinterface createInt : (I)Ljava/lang/Object;
/*     */     //   199: checkcast java/lang/Object
/*     */     //   202: goto -> 442
/*     */     //   205: aload_3
/*     */     //   206: checkcast net/minecraft/nbt/NbtLong
/*     */     //   209: astore #12
/*     */     //   211: aload #12
/*     */     //   213: invokevirtual value : ()J
/*     */     //   216: lstore #15
/*     */     //   218: lload #15
/*     */     //   220: lstore #13
/*     */     //   222: aload_1
/*     */     //   223: lload #13
/*     */     //   225: invokeinterface createLong : (J)Ljava/lang/Object;
/*     */     //   230: checkcast java/lang/Object
/*     */     //   233: goto -> 442
/*     */     //   236: aload_3
/*     */     //   237: checkcast net/minecraft/nbt/NbtFloat
/*     */     //   240: astore #15
/*     */     //   242: aload #15
/*     */     //   244: invokevirtual value : ()F
/*     */     //   247: fstore #17
/*     */     //   249: fload #17
/*     */     //   251: fstore #16
/*     */     //   253: aload_1
/*     */     //   254: fload #16
/*     */     //   256: invokeinterface createFloat : (F)Ljava/lang/Object;
/*     */     //   261: checkcast java/lang/Object
/*     */     //   264: goto -> 442
/*     */     //   267: aload_3
/*     */     //   268: checkcast net/minecraft/nbt/NbtDouble
/*     */     //   271: astore #17
/*     */     //   273: aload #17
/*     */     //   275: invokevirtual value : ()D
/*     */     //   278: dstore #20
/*     */     //   280: dload #20
/*     */     //   282: dstore #18
/*     */     //   284: aload_1
/*     */     //   285: dload #18
/*     */     //   287: invokeinterface createDouble : (D)Ljava/lang/Object;
/*     */     //   292: checkcast java/lang/Object
/*     */     //   295: goto -> 442
/*     */     //   298: aload_3
/*     */     //   299: checkcast net/minecraft/nbt/NbtByteArray
/*     */     //   302: astore #20
/*     */     //   304: aload_1
/*     */     //   305: aload #20
/*     */     //   307: invokevirtual getByteArray : ()[B
/*     */     //   310: invokestatic wrap : ([B)Ljava/nio/ByteBuffer;
/*     */     //   313: invokeinterface createByteList : (Ljava/nio/ByteBuffer;)Ljava/lang/Object;
/*     */     //   318: checkcast java/lang/Object
/*     */     //   321: goto -> 442
/*     */     //   324: aload_3
/*     */     //   325: checkcast net/minecraft/nbt/NbtString
/*     */     //   328: astore #21
/*     */     //   330: aload #21
/*     */     //   332: invokevirtual value : ()Ljava/lang/String;
/*     */     //   335: astore #23
/*     */     //   337: aload #23
/*     */     //   339: astore #22
/*     */     //   341: aload_1
/*     */     //   342: aload #22
/*     */     //   344: invokeinterface createString : (Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   349: checkcast java/lang/Object
/*     */     //   352: goto -> 442
/*     */     //   355: aload_3
/*     */     //   356: checkcast net/minecraft/nbt/NbtList
/*     */     //   359: astore #23
/*     */     //   361: aload_0
/*     */     //   362: aload_1
/*     */     //   363: aload #23
/*     */     //   365: invokevirtual convertList : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   368: checkcast java/lang/Object
/*     */     //   371: goto -> 442
/*     */     //   374: aload_3
/*     */     //   375: checkcast net/minecraft/nbt/NbtCompound
/*     */     //   378: astore #24
/*     */     //   380: aload_0
/*     */     //   381: aload_1
/*     */     //   382: aload #24
/*     */     //   384: invokevirtual convertMap : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   387: checkcast java/lang/Object
/*     */     //   390: goto -> 442
/*     */     //   393: aload_3
/*     */     //   394: checkcast net/minecraft/nbt/NbtIntArray
/*     */     //   397: astore #25
/*     */     //   399: aload_1
/*     */     //   400: aload #25
/*     */     //   402: invokevirtual getIntArray : ()[I
/*     */     //   405: invokestatic stream : ([I)Ljava/util/stream/IntStream;
/*     */     //   408: invokeinterface createIntList : (Ljava/util/stream/IntStream;)Ljava/lang/Object;
/*     */     //   413: checkcast java/lang/Object
/*     */     //   416: goto -> 442
/*     */     //   419: aload_3
/*     */     //   420: checkcast net/minecraft/nbt/NbtLongArray
/*     */     //   423: astore #26
/*     */     //   425: aload_1
/*     */     //   426: aload #26
/*     */     //   428: invokevirtual getLongArray : ()[J
/*     */     //   431: invokestatic stream : ([J)Ljava/util/stream/LongStream;
/*     */     //   434: invokeinterface createLongList : (Ljava/util/stream/LongStream;)Ljava/lang/Object;
/*     */     //   439: checkcast java/lang/Object
/*     */     //   442: areturn
/*     */     //   443: astore_3
/*     */     //   444: new java/lang/MatchException
/*     */     //   447: dup
/*     */     //   448: aload_3
/*     */     //   449: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   452: aload_3
/*     */     //   453: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   456: athrow
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #60	-> 0
/*     */     //   #61	-> 94
/*     */     //   #62	-> 112
/*     */     //   #63	-> 143
/*     */     //   #64	-> 174
/*     */     //   #65	-> 205
/*     */     //   #66	-> 236
/*     */     //   #67	-> 267
/*     */     //   #68	-> 298
/*     */     //   #69	-> 324
/*     */     //   #70	-> 355
/*     */     //   #71	-> 374
/*     */     //   #72	-> 393
/*     */     //   #73	-> 419
/*     */     //   #60	-> 442
/*     */     //   #73	-> 443
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	457	0	this	Lnet/minecraft/nbt/NbtOps;
/*     */     //   0	457	1	dynamicOps	Lcom/mojang/serialization/DynamicOps;
/*     */     //   0	457	2	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */     //   100	12	5	nbtEnd	Lnet/minecraft/nbt/NbtEnd;
/*     */     //   129	14	7	b	B
/*     */     //   160	14	9	s	S
/*     */     //   191	14	11	i	I
/*     */     //   222	14	13	l	J
/*     */     //   253	14	16	f	F
/*     */     //   284	14	18	d	D
/*     */     //   304	20	20	nbtByteArray	Lnet/minecraft/nbt/NbtByteArray;
/*     */     //   341	14	22	string	Ljava/lang/String;
/*     */     //   361	13	23	nbtList	Lnet/minecraft/nbt/NbtList;
/*     */     //   380	13	24	nbtCompound	Lnet/minecraft/nbt/NbtCompound;
/*     */     //   399	20	25	nbtIntArray	Lnet/minecraft/nbt/NbtIntArray;
/*     */     //   425	17	26	nbtLongArray	Lnet/minecraft/nbt/NbtLongArray;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	457	1	dynamicOps	Lcom/mojang/serialization/DynamicOps<TU;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   120	123	443	java/lang/Throwable
/*     */     //   151	154	443	java/lang/Throwable
/*     */     //   182	185	443	java/lang/Throwable
/*     */     //   213	216	443	java/lang/Throwable
/*     */     //   244	247	443	java/lang/Throwable
/*     */     //   275	278	443	java/lang/Throwable
/*     */     //   332	335	443	java/lang/Throwable
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DataResult<Number> getNumberValue(NbtElement nbtElement) {
/*  79 */     return nbtElement.asNumber().<DataResult<Number>>map(DataResult::success).orElseGet(() -> DataResult.error(()));
/*     */   }
/*     */   
/*     */   public NbtElement createNumeric(Number number) {
/*  83 */     return NbtDouble.of(number.doubleValue());
/*     */   }
/*     */   
/*     */   public NbtElement createByte(byte b) {
/*  87 */     return NbtByte.of(b);
/*     */   }
/*     */   
/*     */   public NbtElement createShort(short s) {
/*  91 */     return NbtShort.of(s);
/*     */   }
/*     */   
/*     */   public NbtElement createInt(int i) {
/*  95 */     return NbtInt.of(i);
/*     */   }
/*     */   
/*     */   public NbtElement createLong(long l) {
/*  99 */     return NbtLong.of(l);
/*     */   }
/*     */   
/*     */   public NbtElement createFloat(float f) {
/* 103 */     return NbtFloat.of(f);
/*     */   }
/*     */   
/*     */   public NbtElement createDouble(double d) {
/* 107 */     return NbtDouble.of(d);
/*     */   }
/*     */   
/*     */   public NbtElement createBoolean(boolean bl) {
/* 111 */     return NbtByte.of(bl);
/*     */   }
/*     */   
/*     */   public DataResult<String> getStringValue(NbtElement nbtElement) {
/* 115 */     if (nbtElement instanceof NbtString) { NbtString nbtString = (NbtString)nbtElement; try { String str1 = nbtString.value(), string = str1; return DataResult.success(string); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }  }  return DataResult.error(() -> "Not a string");
/*     */   }
/*     */   
/*     */   public NbtElement createString(String string) {
/* 119 */     return NbtString.of(string);
/*     */   }
/*     */   
/*     */   public DataResult<NbtElement> mergeToList(NbtElement nbtElement, NbtElement nbtElement2) {
/* 123 */     return createMerger(nbtElement)
/* 124 */       .<DataResult<NbtElement>>map(merger -> DataResult.success(merger.merge(nbtElement).getResult()))
/* 125 */       .orElseGet(() -> DataResult.error((), nbtElement));
/*     */   }
/*     */   
/*     */   public DataResult<NbtElement> mergeToList(NbtElement nbtElement, List<NbtElement> list) {
/* 129 */     return createMerger(nbtElement)
/* 130 */       .<DataResult<NbtElement>>map(merger -> DataResult.success(merger.merge(list).getResult()))
/* 131 */       .orElseGet(() -> DataResult.error((), nbtElement));
/*     */   }
/*     */   
/*     */   public DataResult<NbtElement> mergeToMap(NbtElement nbtElement, NbtElement nbtElement2, NbtElement nbtElement3) {
/* 135 */     if (!(nbtElement instanceof NbtCompound) && !(nbtElement instanceof NbtEnd))
/* 136 */       return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(nbtElement), nbtElement); 
/* 137 */     if (nbtElement2 instanceof NbtString) { NbtString nbtString = (NbtString)nbtElement2; try { String str1 = nbtString.value(), string = str1;
/*     */         
/* 139 */         NbtCompound nbtCompound = (NbtCompound)nbtElement, nbtCompound2 = (nbtElement instanceof NbtCompound) ? nbtCompound.shallowCopy() : new NbtCompound();
/* 140 */         nbtCompound2.put(string, nbtElement3);
/* 141 */         return DataResult.success(nbtCompound2); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }
/*     */        }
/* 143 */      return DataResult.error(() -> "key is not a string: " + String.valueOf(nbtElement), nbtElement);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<NbtElement> mergeToMap(NbtElement nbtElement, MapLike<NbtElement> mapLike) {
/* 148 */     if (!(nbtElement instanceof NbtCompound) && !(nbtElement instanceof NbtEnd)) {
/* 149 */       return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(nbtElement), nbtElement);
/*     */     }
/* 151 */     NbtCompound nbtCompound = (NbtCompound)nbtElement, nbtCompound2 = (nbtElement instanceof NbtCompound) ? nbtCompound.shallowCopy() : new NbtCompound();
/* 152 */     List<NbtElement> list = new ArrayList<>();
/* 153 */     mapLike.entries().forEach(pair -> { NbtElement nbtElement = (NbtElement)pair.getFirst(); if (nbtElement instanceof NbtString) {
/*     */             NbtString nbtString = (NbtString)nbtElement; 
/*     */             try { String string = nbtString.value(); String string2 = string; nbtCompound.put(string2, (NbtElement)pair.getSecond()); }
/* 156 */             catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }
/*     */           
/*     */           } else {
/*     */             entry.add(nbtElement); return;
/*     */           } 
/* 161 */         }); return !list.isEmpty() ? DataResult.error(() -> "some keys are not strings: " + String.valueOf(list), nbtCompound2) : DataResult.success(nbtCompound2);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<NbtElement> mergeToMap(NbtElement nbtElement, Map<NbtElement, NbtElement> map) {
/* 166 */     if (!(nbtElement instanceof NbtCompound) && !(nbtElement instanceof NbtEnd)) {
/* 167 */       return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(nbtElement), nbtElement);
/*     */     }
/* 169 */     NbtCompound nbtCompound = (NbtCompound)nbtElement, nbtCompound2 = (nbtElement instanceof NbtCompound) ? nbtCompound.shallowCopy() : new NbtCompound();
/* 170 */     List<NbtElement> list = new ArrayList<>();
/*     */     
/* 172 */     Iterator<Map.Entry<NbtElement, NbtElement>> iterator = map.entrySet().iterator(); while (true) { if (iterator.hasNext()) { Map.Entry<NbtElement, NbtElement> entry = iterator.next();
/* 173 */         NbtElement nbtElement2 = entry.getKey();
/* 174 */         if (nbtElement2 instanceof NbtString) { NbtString nbtString = (NbtString)nbtElement2; try { String str1 = nbtString.value(), string = str1;
/* 175 */             nbtCompound2.put(string, entry.getValue()); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }
/*     */            continue; }
/* 177 */          list.add(nbtElement2);
/*     */         
/*     */         continue; }
/*     */       
/* 181 */       return !list.isEmpty() ? DataResult.error(() -> "some keys are not strings: " + String.valueOf(list), nbtCompound2) : DataResult.success(nbtCompound2); }
/*     */   
/*     */   }
/*     */   
/*     */   public DataResult<Stream<Pair<NbtElement, NbtElement>>> getMapValues(NbtElement nbtElement) {
/* 186 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 187 */       return DataResult.success(nbtCompound.entrySet().stream().map(entry -> Pair.of(createString((String)entry.getKey()), entry.getValue()))); }
/* 188 */      return DataResult.error(() -> "Not a map: " + String.valueOf(nbtElement));
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<BiConsumer<NbtElement, NbtElement>>> getMapEntries(NbtElement nbtElement) {
/* 192 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement; return DataResult.success(biConsumer -> {
/*     */             for (Map.Entry<String, NbtElement> entry : nbtCompound.entrySet())
/*     */               biConsumer.accept(createString(entry.getKey()), entry.getValue()); 
/*     */           }); }
/* 196 */      return DataResult.error(() -> "Not a map: " + String.valueOf(nbtElement));
/*     */   }
/*     */   
/*     */   public DataResult<MapLike<NbtElement>> getMap(NbtElement nbtElement) {
/* 200 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement; return DataResult.success(new MapLike<NbtElement>(this, nbtCompound) {
/*     */             @Nullable
/*     */             public NbtElement get(NbtElement nbtElement) {
/* 203 */               if (nbtElement instanceof NbtString) { NbtString nbtString = (NbtString)nbtElement; try { String str1 = nbtString.value(), string = str1;
/* 204 */                   return this.field_25129.get(string); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }
/*     */                  }
/* 206 */                throw new UnsupportedOperationException("Cannot get map entry with non-string key: " + String.valueOf(nbtElement));
/*     */             }
/*     */ 
/*     */             
/*     */             @Nullable
/*     */             public NbtElement get(String string) {
/* 212 */               return this.field_25129.get(string);
/*     */             }
/*     */ 
/*     */             
/*     */             public Stream<Pair<NbtElement, NbtElement>> entries() {
/* 217 */               return this.field_25129.entrySet().stream().map(entry -> Pair.of(this.field_25130.createString((String)entry.getKey()), entry.getValue()));
/*     */             }
/*     */             
/*     */             public String toString() {
/* 221 */               return "MapLike[" + String.valueOf(this.field_25129) + "]"; } }); }
/*     */     
/* 223 */     return DataResult.error(() -> "Not a map: " + String.valueOf(nbtElement));
/*     */   }
/*     */   
/*     */   public NbtElement createMap(Stream<Pair<NbtElement, NbtElement>> stream) {
/* 227 */     NbtCompound nbtCompound = new NbtCompound();
/* 228 */     stream.forEach(entry -> { NbtElement nbtElement = (NbtElement)entry.getFirst(); NbtElement nbtElement2 = (NbtElement)entry.getSecond(); if (nbtElement instanceof NbtString) {
/*     */             NbtString nbtString = (NbtString)nbtElement; try {
/*     */               String string = nbtString.value(); String string2 = string; nbtCompound.put(string2, nbtElement2);
/* 231 */             } catch (Throwable throwable) {
/*     */               throw new MatchException(throwable.toString(), throwable);
/*     */             } 
/*     */           } else {
/*     */             throw new UnsupportedOperationException("Cannot create map with non-string key: " + String.valueOf(nbtElement));
/*     */           } 
/* 237 */         }); return nbtCompound;
/*     */   }
/*     */   
/*     */   public DataResult<Stream<NbtElement>> getStream(NbtElement nbtElement) {
/* 241 */     if (nbtElement instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)nbtElement; return DataResult.success(abstractNbtList.stream()); }  return DataResult.error(() -> "Not a list");
/*     */   }
/*     */   
/*     */   public DataResult<Consumer<Consumer<NbtElement>>> getList(NbtElement nbtElement) {
/* 245 */     if (nbtElement instanceof AbstractNbtList) { AbstractNbtList abstractNbtList = (AbstractNbtList)nbtElement;
/* 246 */       Objects.requireNonNull(abstractNbtList); return DataResult.success(abstractNbtList::forEach); }
/* 247 */      return DataResult.error(() -> "Not a list: " + String.valueOf(nbtElement));
/*     */   }
/*     */   
/*     */   public DataResult<ByteBuffer> getByteBuffer(NbtElement nbtElement) {
/* 251 */     if (nbtElement instanceof NbtByteArray) { NbtByteArray nbtByteArray = (NbtByteArray)nbtElement;
/* 252 */       return DataResult.success(ByteBuffer.wrap(nbtByteArray.getByteArray())); }
/* 253 */      return super.getByteBuffer(nbtElement);
/*     */   }
/*     */   
/*     */   public NbtElement createByteList(ByteBuffer byteBuffer) {
/* 257 */     ByteBuffer byteBuffer2 = byteBuffer.duplicate().clear();
/* 258 */     byte[] bs = new byte[byteBuffer.capacity()];
/* 259 */     byteBuffer2.get(0, bs, 0, bs.length);
/* 260 */     return new NbtByteArray(bs);
/*     */   }
/*     */   
/*     */   public DataResult<IntStream> getIntStream(NbtElement nbtElement) {
/* 264 */     if (nbtElement instanceof NbtIntArray) { NbtIntArray nbtIntArray = (NbtIntArray)nbtElement;
/* 265 */       return DataResult.success(Arrays.stream(nbtIntArray.getIntArray())); }
/* 266 */      return super.getIntStream(nbtElement);
/*     */   }
/*     */   
/*     */   public NbtElement createIntList(IntStream intStream) {
/* 270 */     return new NbtIntArray(intStream.toArray());
/*     */   }
/*     */   
/*     */   public DataResult<LongStream> getLongStream(NbtElement nbtElement) {
/* 274 */     if (nbtElement instanceof NbtLongArray) { NbtLongArray nbtLongArray = (NbtLongArray)nbtElement;
/* 275 */       return DataResult.success(Arrays.stream(nbtLongArray.getLongArray())); }
/* 276 */      return super.getLongStream(nbtElement);
/*     */   }
/*     */   
/*     */   public NbtElement createLongList(LongStream longStream) {
/* 280 */     return new NbtLongArray(longStream.toArray());
/*     */   }
/*     */   
/*     */   public NbtElement createList(Stream<NbtElement> stream) {
/* 284 */     return new NbtList(stream.collect(Util.toArrayList()));
/*     */   }
/*     */   
/*     */   public NbtElement remove(NbtElement nbtElement, String string) {
/* 288 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 289 */       NbtCompound nbtCompound2 = nbtCompound.shallowCopy();
/* 290 */       nbtCompound2.remove(string);
/* 291 */       return nbtCompound2; }
/*     */     
/* 293 */     return nbtElement;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 298 */     return "NBT";
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<NbtElement> mapBuilder() {
/* 303 */     return (RecordBuilder<NbtElement>)new MapBuilder(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Merger> createMerger(NbtElement nbt) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: instanceof net/minecraft/nbt/NbtEnd
/*     */     //   4: ifeq -> 18
/*     */     //   7: new net/minecraft/nbt/NbtOps$CompoundListMerger
/*     */     //   10: dup
/*     */     //   11: invokespecial <init> : ()V
/*     */     //   14: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   17: areturn
/*     */     //   18: aload_0
/*     */     //   19: instanceof net/minecraft/nbt/AbstractNbtList
/*     */     //   22: ifeq -> 197
/*     */     //   25: aload_0
/*     */     //   26: checkcast net/minecraft/nbt/AbstractNbtList
/*     */     //   29: astore_1
/*     */     //   30: aload_1
/*     */     //   31: invokeinterface isEmpty : ()Z
/*     */     //   36: ifeq -> 50
/*     */     //   39: new net/minecraft/nbt/NbtOps$CompoundListMerger
/*     */     //   42: dup
/*     */     //   43: invokespecial <init> : ()V
/*     */     //   46: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   49: areturn
/*     */     //   50: aload_1
/*     */     //   51: dup
/*     */     //   52: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   55: pop
/*     */     //   56: astore_2
/*     */     //   57: iconst_0
/*     */     //   58: istore_3
/*     */     //   59: aload_2
/*     */     //   60: iload_3
/*     */     //   61: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   66: tableswitch default -> 96, 0 -> 106, 1 -> 127, 2 -> 151, 3 -> 175
/*     */     //   96: new java/lang/MatchException
/*     */     //   99: dup
/*     */     //   100: aconst_null
/*     */     //   101: aconst_null
/*     */     //   102: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   105: athrow
/*     */     //   106: aload_2
/*     */     //   107: checkcast net/minecraft/nbt/NbtList
/*     */     //   110: astore #4
/*     */     //   112: new net/minecraft/nbt/NbtOps$CompoundListMerger
/*     */     //   115: dup
/*     */     //   116: aload #4
/*     */     //   118: invokespecial <init> : (Lnet/minecraft/nbt/NbtList;)V
/*     */     //   121: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   124: goto -> 196
/*     */     //   127: aload_2
/*     */     //   128: checkcast net/minecraft/nbt/NbtByteArray
/*     */     //   131: astore #5
/*     */     //   133: new net/minecraft/nbt/NbtOps$ByteArrayMerger
/*     */     //   136: dup
/*     */     //   137: aload #5
/*     */     //   139: invokevirtual getByteArray : ()[B
/*     */     //   142: invokespecial <init> : ([B)V
/*     */     //   145: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   148: goto -> 196
/*     */     //   151: aload_2
/*     */     //   152: checkcast net/minecraft/nbt/NbtIntArray
/*     */     //   155: astore #6
/*     */     //   157: new net/minecraft/nbt/NbtOps$IntArrayMerger
/*     */     //   160: dup
/*     */     //   161: aload #6
/*     */     //   163: invokevirtual getIntArray : ()[I
/*     */     //   166: invokespecial <init> : ([I)V
/*     */     //   169: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   172: goto -> 196
/*     */     //   175: aload_2
/*     */     //   176: checkcast net/minecraft/nbt/NbtLongArray
/*     */     //   179: astore #7
/*     */     //   181: new net/minecraft/nbt/NbtOps$LongArrayMerger
/*     */     //   184: dup
/*     */     //   185: aload #7
/*     */     //   187: invokevirtual getLongArray : ()[J
/*     */     //   190: invokespecial <init> : ([J)V
/*     */     //   193: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   196: areturn
/*     */     //   197: invokestatic empty : ()Ljava/util/Optional;
/*     */     //   200: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #307	-> 0
/*     */     //   #308	-> 7
/*     */     //   #309	-> 18
/*     */     //   #310	-> 30
/*     */     //   #311	-> 39
/*     */     //   #313	-> 50
/*     */     //   #314	-> 106
/*     */     //   #315	-> 127
/*     */     //   #316	-> 151
/*     */     //   #317	-> 175
/*     */     //   #313	-> 196
/*     */     //   #322	-> 197
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	201	0	nbt	Lnet/minecraft/nbt/NbtElement;
/*     */     //   30	167	1	abstractNbtList	Lnet/minecraft/nbt/AbstractNbtList;
/*     */     //   112	15	4	nbtList	Lnet/minecraft/nbt/NbtList;
/*     */     //   133	18	5	nbtByteArray	Lnet/minecraft/nbt/NbtByteArray;
/*     */     //   157	18	6	nbtIntArray	Lnet/minecraft/nbt/NbtIntArray;
/*     */     //   181	15	7	nbtLongArray	Lnet/minecraft/nbt/NbtLongArray;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class ByteArrayMerger
/*     */     implements Merger
/*     */   {
/*     */     private final ByteArrayList list;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ByteArrayMerger(byte[] values) {
/* 330 */       this.list = new ByteArrayList(); this.list.addElements(0, values);
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtOps.Merger merge(NbtElement nbt) {
/* 335 */       if (nbt instanceof NbtByte) { NbtByte nbtByte = (NbtByte)nbt;
/* 336 */         this.list.add(nbtByte.byteValue());
/* 337 */         return this; }
/*     */       
/* 339 */       return (new NbtOps.CompoundListMerger(this.list)).merge(nbt);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public NbtElement getResult() {
/* 345 */       return new NbtByteArray(this.list.toByteArray());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class CompoundListMerger implements Merger {
/*     */     private final NbtList list;
/*     */     
/*     */     CompoundListMerger() {
/* 353 */       this.list = new NbtList();
/*     */     }
/*     */     CompoundListMerger(NbtList nbtList) {
/* 356 */       this.list = new NbtList(); this.list.addAll(nbtList);
/*     */     }
/*     */     
/*     */     public CompoundListMerger(IntArrayList list) {
/* 360 */       this.list = new NbtList(); list.forEach(value -> this.list.add(NbtInt.of(value)));
/*     */     }
/*     */     
/*     */     public CompoundListMerger(ByteArrayList list) {
/* 364 */       this.list = new NbtList(); list.forEach(value -> this.list.add(NbtByte.of(value)));
/*     */     }
/*     */     
/*     */     public CompoundListMerger(LongArrayList list) {
/* 368 */       this.list = new NbtList(); list.forEach(value -> this.list.add(NbtLong.of(value)));
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtOps.Merger merge(NbtElement nbt) {
/* 373 */       this.list.add(nbt);
/* 374 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public NbtElement getResult() {
/* 379 */       return this.list;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class IntArrayMerger
/*     */     implements Merger
/*     */   {
/* 387 */     private final IntArrayList list = new IntArrayList(); public IntArrayMerger(int[] values) { this.list.addElements(0, values); }
/*     */ 
/*     */ 
/*     */     
/*     */     public NbtOps.Merger merge(NbtElement nbt) {
/* 392 */       if (nbt instanceof NbtInt) { NbtInt nbtInt = (NbtInt)nbt;
/* 393 */         this.list.add(nbtInt.intValue());
/* 394 */         return this; }
/*     */       
/* 396 */       return (new NbtOps.CompoundListMerger(this.list)).merge(nbt);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public NbtElement getResult() {
/* 402 */       return new NbtIntArray(this.list.toIntArray());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class LongArrayMerger
/*     */     implements Merger
/*     */   {
/* 410 */     private final LongArrayList list = new LongArrayList(); public LongArrayMerger(long[] values) { this.list.addElements(0, values); }
/*     */ 
/*     */ 
/*     */     
/*     */     public NbtOps.Merger merge(NbtElement nbt) {
/* 415 */       if (nbt instanceof NbtLong) { NbtLong nbtLong = (NbtLong)nbt;
/* 416 */         this.list.add(nbtLong.longValue());
/* 417 */         return this; }
/*     */       
/* 419 */       return (new NbtOps.CompoundListMerger(this.list)).merge(nbt);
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
/*     */     public NbtElement getResult()
/*     */     {
/* 474 */       return new NbtLongArray(this.list.toLongArray()); } } private class MapBuilder extends RecordBuilder.AbstractStringBuilder<NbtElement, NbtCompound> { protected MapBuilder(NbtOps ops) { super(ops); } protected NbtCompound initBuilder() { return new NbtCompound(); } protected NbtCompound append(String string, NbtElement nbtElement, NbtCompound nbtCompound) { nbtCompound.put(string, nbtElement); return nbtCompound; } protected DataResult<NbtElement> build(NbtCompound nbtCompound, NbtElement nbtElement) { if (nbtElement == null || nbtElement == NbtEnd.INSTANCE) return DataResult.success(nbtCompound);  if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound2 = (NbtCompound)nbtElement; NbtCompound nbtCompound3 = nbtCompound2.shallowCopy(); for (Map.Entry<String, NbtElement> entry : nbtCompound.entrySet()) nbtCompound3.put(entry.getKey(), entry.getValue());  return DataResult.success(nbtCompound3); }  return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(nbtElement), nbtElement); } } private static interface Merger { default Merger merge(Stream<NbtElement> nbts) { Objects.requireNonNull(nbts); return merge(nbts::iterator); }
/*     */ 
/*     */     
/*     */     Merger merge(NbtElement param1NbtElement);
/*     */     
/*     */     default Merger merge(Iterable<NbtElement> nbts) {
/*     */       Merger merger = this;
/*     */       for (NbtElement nbtElement : nbts)
/*     */         merger = merger.merge(nbtElement); 
/*     */       return merger;
/*     */     }
/*     */     
/*     */     NbtElement getResult(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtOps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */