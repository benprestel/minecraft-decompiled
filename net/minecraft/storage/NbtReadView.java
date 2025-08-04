/*     */ package net.minecraft.storage;
/*     */ 
/*     */ import com.google.common.collect.AbstractIterator;
/*     */ import com.google.common.collect.Streams;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.AbstractNbtNumber;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtIntArray;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ import net.minecraft.nbt.NbtType;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class NbtReadView implements ReadView {
/*     */   private final ErrorReporter reporter;
/*     */   private final ReadContext context;
/*     */   private final NbtCompound nbt;
/*     */   
/*     */   private NbtReadView(ErrorReporter reporter, ReadContext context, NbtCompound nbt) {
/*  34 */     this.reporter = reporter;
/*  35 */     this.context = context;
/*  36 */     this.nbt = nbt;
/*     */   }
/*     */   
/*     */   public static ReadView create(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries, NbtCompound nbt) {
/*  40 */     return new NbtReadView(reporter, new ReadContext(registries, (DynamicOps<NbtElement>)NbtOps.INSTANCE), nbt);
/*     */   }
/*     */   
/*     */   public static ReadView.ListReadView createList(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries, List<NbtCompound> elements) {
/*  44 */     return new NbtListReadView(reporter, new ReadContext(registries, (DynamicOps<NbtElement>)NbtOps.INSTANCE), elements);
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
/*     */   public <T> Optional<T> read(String key, Codec<T> codec) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield nbt : Lnet/minecraft/nbt/NbtCompound;
/*     */     //   4: aload_1
/*     */     //   5: invokevirtual get : (Ljava/lang/String;)Lnet/minecraft/nbt/NbtElement;
/*     */     //   8: astore_3
/*     */     //   9: aload_3
/*     */     //   10: ifnonnull -> 17
/*     */     //   13: invokestatic empty : ()Ljava/util/Optional;
/*     */     //   16: areturn
/*     */     //   17: aload_2
/*     */     //   18: aload_0
/*     */     //   19: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */     //   22: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */     //   25: aload_3
/*     */     //   26: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */     //   31: dup
/*     */     //   32: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   35: pop
/*     */     //   36: astore #4
/*     */     //   38: iconst_0
/*     */     //   39: istore #5
/*     */     //   41: aload #4
/*     */     //   43: iload #5
/*     */     //   45: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   50: lookupswitch default -> 76, 0 -> 86, 1 -> 104
/*     */     //   76: new java/lang/MatchException
/*     */     //   79: dup
/*     */     //   80: aconst_null
/*     */     //   81: aconst_null
/*     */     //   82: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   85: athrow
/*     */     //   86: aload #4
/*     */     //   88: checkcast com/mojang/serialization/DataResult$Success
/*     */     //   91: astore #6
/*     */     //   93: aload #6
/*     */     //   95: invokevirtual value : ()Ljava/lang/Object;
/*     */     //   98: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   101: goto -> 136
/*     */     //   104: aload #4
/*     */     //   106: checkcast com/mojang/serialization/DataResult$Error
/*     */     //   109: astore #7
/*     */     //   111: aload_0
/*     */     //   112: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */     //   115: new net/minecraft/storage/NbtReadView$DecodeError
/*     */     //   118: dup
/*     */     //   119: aload_1
/*     */     //   120: aload_3
/*     */     //   121: aload #7
/*     */     //   123: invokespecial <init> : (Ljava/lang/String;Lnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */     //   126: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */     //   131: aload #7
/*     */     //   133: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */     //   136: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #49	-> 0
/*     */     //   #50	-> 9
/*     */     //   #51	-> 13
/*     */     //   #53	-> 17
/*     */     //   #54	-> 86
/*     */     //   #55	-> 104
/*     */     //   #56	-> 111
/*     */     //   #57	-> 131
/*     */     //   #53	-> 136
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	137	0	this	Lnet/minecraft/storage/NbtReadView;
/*     */     //   0	137	1	key	Ljava/lang/String;
/*     */     //   0	137	2	codec	Lcom/mojang/serialization/Codec;
/*     */     //   9	128	3	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */     //   93	11	6	success	Lcom/mojang/serialization/DataResult$Success;
/*     */     //   111	25	7	error	Lcom/mojang/serialization/DataResult$Error;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	137	2	codec	Lcom/mojang/serialization/Codec<TT;>;
/*     */     //   93	11	6	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */     //   111	25	7	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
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
/*     */   public <T> Optional<T> read(MapCodec<T> mapCodec) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */     //   4: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */     //   7: astore_2
/*     */     //   8: aload_2
/*     */     //   9: aload_0
/*     */     //   10: getfield nbt : Lnet/minecraft/nbt/NbtCompound;
/*     */     //   13: invokeinterface getMap : (Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */     //   18: aload_1
/*     */     //   19: aload_2
/*     */     //   20: <illegal opcode> apply : (Lcom/mojang/serialization/MapCodec;Lcom/mojang/serialization/DynamicOps;)Ljava/util/function/Function;
/*     */     //   25: invokeinterface flatMap : (Ljava/util/function/Function;)Lcom/mojang/serialization/DataResult;
/*     */     //   30: dup
/*     */     //   31: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   34: pop
/*     */     //   35: astore_3
/*     */     //   36: iconst_0
/*     */     //   37: istore #4
/*     */     //   39: aload_3
/*     */     //   40: iload #4
/*     */     //   42: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   47: lookupswitch default -> 72, 0 -> 82, 1 -> 99
/*     */     //   72: new java/lang/MatchException
/*     */     //   75: dup
/*     */     //   76: aconst_null
/*     */     //   77: aconst_null
/*     */     //   78: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */     //   81: athrow
/*     */     //   82: aload_3
/*     */     //   83: checkcast com/mojang/serialization/DataResult$Success
/*     */     //   86: astore #5
/*     */     //   88: aload #5
/*     */     //   90: invokevirtual value : ()Ljava/lang/Object;
/*     */     //   93: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */     //   96: goto -> 128
/*     */     //   99: aload_3
/*     */     //   100: checkcast com/mojang/serialization/DataResult$Error
/*     */     //   103: astore #6
/*     */     //   105: aload_0
/*     */     //   106: getfield reporter : Lnet/minecraft/util/ErrorReporter;
/*     */     //   109: new net/minecraft/storage/NbtReadView$DecodeMapError
/*     */     //   112: dup
/*     */     //   113: aload #6
/*     */     //   115: invokespecial <init> : (Lcom/mojang/serialization/DataResult$Error;)V
/*     */     //   118: invokeinterface report : (Lnet/minecraft/util/ErrorReporter$Error;)V
/*     */     //   123: aload #6
/*     */     //   125: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */     //   128: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #66	-> 0
/*     */     //   #68	-> 8
/*     */     //   #69	-> 82
/*     */     //   #70	-> 99
/*     */     //   #71	-> 105
/*     */     //   #72	-> 123
/*     */     //   #68	-> 128
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	129	0	this	Lnet/minecraft/storage/NbtReadView;
/*     */     //   0	129	1	mapCodec	Lcom/mojang/serialization/MapCodec;
/*     */     //   8	121	2	dynamicOps	Lcom/mojang/serialization/DynamicOps;
/*     */     //   88	11	5	success	Lcom/mojang/serialization/DataResult$Success;
/*     */     //   105	23	6	error	Lcom/mojang/serialization/DataResult$Error;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	129	1	mapCodec	Lcom/mojang/serialization/MapCodec<TT;>;
/*     */     //   8	121	2	dynamicOps	Lcom/mojang/serialization/DynamicOps<Lnet/minecraft/nbt/NbtElement;>;
/*     */     //   88	11	5	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */     //   105	23	6	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private <T extends NbtElement> T get(String key, NbtType<T> type) {
/*  80 */     NbtElement nbtElement = this.nbt.get(key);
/*  81 */     if (nbtElement == null) {
/*  82 */       return null;
/*     */     }
/*  84 */     NbtType<?> nbtType = nbtElement.getNbtType();
/*  85 */     if (nbtType != type) {
/*  86 */       this.reporter.report(new ExpectedTypeError(key, type, nbtType));
/*  87 */       return null;
/*     */     } 
/*  89 */     return (T)nbtElement;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private AbstractNbtNumber get(String key) {
/*  96 */     NbtElement nbtElement = this.nbt.get(key);
/*  97 */     if (nbtElement == null)
/*  98 */       return null; 
/*  99 */     if (nbtElement instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)nbtElement;
/* 100 */       return abstractNbtNumber; }
/*     */     
/* 102 */     this.reporter.report(new ExpectedNumberError(key, nbtElement.getNbtType()));
/* 103 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<ReadView> getOptionalReadView(String key) {
/* 109 */     NbtCompound nbtCompound = get(key, NbtCompound.TYPE);
/* 110 */     return (nbtCompound != null) ? Optional.<ReadView>of(createChildReadView(key, nbtCompound)) : Optional.<ReadView>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public ReadView getReadView(String key) {
/* 115 */     NbtCompound nbtCompound = get(key, NbtCompound.TYPE);
/* 116 */     return (nbtCompound != null) ? createChildReadView(key, nbtCompound) : this.context.getEmptyReadView();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<ReadView.ListReadView> getOptionalListReadView(String key) {
/* 121 */     NbtList nbtList = get(key, NbtList.TYPE);
/* 122 */     return (nbtList != null) ? Optional.<ReadView.ListReadView>of(createChildListReadView(key, this.context, nbtList)) : Optional.<ReadView.ListReadView>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public ReadView.ListReadView getListReadView(String key) {
/* 127 */     NbtList nbtList = get(key, NbtList.TYPE);
/* 128 */     return (nbtList != null) ? createChildListReadView(key, this.context, nbtList) : this.context.getEmptyListReadView();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<ReadView.TypedListReadView<T>> getOptionalTypedListView(String key, Codec<T> typeCodec) {
/* 133 */     NbtList nbtList = get(key, NbtList.TYPE);
/* 134 */     return (nbtList != null) ? Optional.<ReadView.TypedListReadView<T>>of(createTypedListReadView(key, nbtList, typeCodec)) : Optional.<ReadView.TypedListReadView<T>>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> ReadView.TypedListReadView<T> getTypedListView(String key, Codec<T> typeCodec) {
/* 139 */     NbtList nbtList = get(key, NbtList.TYPE);
/* 140 */     return (nbtList != null) ? createTypedListReadView(key, nbtList, typeCodec) : this.context.<T>getEmptyTypedListReadView();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(String key, boolean fallback) {
/* 145 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 146 */     return (abstractNbtNumber != null) ? ((abstractNbtNumber.byteValue() != 0)) : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getByte(String key, byte fallback) {
/* 151 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 152 */     return (abstractNbtNumber != null) ? abstractNbtNumber.byteValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getShort(String key, short fallback) {
/* 157 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 158 */     return (abstractNbtNumber != null) ? abstractNbtNumber.shortValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Integer> getOptionalInt(String key) {
/* 163 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 164 */     return (abstractNbtNumber != null) ? Optional.<Integer>of(Integer.valueOf(abstractNbtNumber.intValue())) : Optional.<Integer>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(String key, int fallback) {
/* 169 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 170 */     return (abstractNbtNumber != null) ? abstractNbtNumber.intValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(String key, long fallback) {
/* 175 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 176 */     return (abstractNbtNumber != null) ? abstractNbtNumber.longValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<Long> getOptionalLong(String key) {
/* 181 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 182 */     return (abstractNbtNumber != null) ? Optional.<Long>of(Long.valueOf(abstractNbtNumber.longValue())) : Optional.<Long>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getFloat(String key, float fallback) {
/* 187 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 188 */     return (abstractNbtNumber != null) ? abstractNbtNumber.floatValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(String key, double fallback) {
/* 193 */     AbstractNbtNumber abstractNbtNumber = get(key);
/* 194 */     return (abstractNbtNumber != null) ? abstractNbtNumber.doubleValue() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<String> getOptionalString(String key) {
/* 199 */     NbtString nbtString = get(key, NbtString.TYPE);
/* 200 */     return (nbtString != null) ? Optional.<String>of(nbtString.value()) : Optional.<String>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getString(String key, String fallback) {
/* 205 */     NbtString nbtString = get(key, NbtString.TYPE);
/* 206 */     return (nbtString != null) ? nbtString.value() : fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<int[]> getOptionalIntArray(String key) {
/* 211 */     NbtIntArray nbtIntArray = get(key, NbtIntArray.TYPE);
/* 212 */     return (nbtIntArray != null) ? (Optional)Optional.<int[]>of(nbtIntArray.getIntArray()) : (Optional)Optional.<int[]>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryWrapper.WrapperLookup getRegistries() {
/* 217 */     return this.context.getRegistries();
/*     */   }
/*     */   
/*     */   private ReadView createChildReadView(String key, NbtCompound nbt) {
/* 221 */     return nbt.isEmpty() ? 
/* 222 */       this.context.getEmptyReadView() : 
/* 223 */       new NbtReadView(this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext(key)), this.context, nbt);
/*     */   }
/*     */   
/*     */   static ReadView createReadView(ErrorReporter reporter, ReadContext context, NbtCompound nbt) {
/* 227 */     return nbt.isEmpty() ? context.getEmptyReadView() : new NbtReadView(reporter, context, nbt);
/*     */   }
/*     */   
/*     */   private ReadView.ListReadView createChildListReadView(String key, ReadContext context, NbtList list) {
/* 231 */     return list.isEmpty() ? context.getEmptyListReadView() : new ChildListReadView(this.reporter, key, context, list);
/*     */   }
/*     */   
/*     */   private <T> ReadView.TypedListReadView<T> createTypedListReadView(String key, NbtList list, Codec<T> typeCodec) {
/* 235 */     return list.isEmpty() ? this.context.<T>getEmptyTypedListReadView() : new NbtTypedListReadView<>(this.reporter, key, this.context, typeCodec, list);
/*     */   }
/*     */   
/*     */   private static class ChildListReadView
/*     */     implements ReadView.ListReadView
/*     */   {
/*     */     private final ErrorReporter reporter;
/*     */     private final String name;
/*     */     final ReadContext context;
/*     */     private final NbtList list;
/*     */     
/*     */     ChildListReadView(ErrorReporter reporter, String name, ReadContext context, NbtList list) {
/* 247 */       this.reporter = reporter;
/* 248 */       this.name = name;
/* 249 */       this.context = context;
/* 250 */       this.list = list;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/* 255 */       return this.list.isEmpty();
/*     */     }
/*     */     
/*     */     ErrorReporter createErrorReporter(int index) {
/* 259 */       return this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext(this.name, index));
/*     */     }
/*     */     
/*     */     void reportExpectedTypeAtIndexError(int index, NbtElement element) {
/* 263 */       this.reporter.report(new NbtReadView.ExpectedTypeAtIndexError(this.name, index, NbtCompound.TYPE, element.getNbtType()));
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<ReadView> stream() {
/* 268 */       return Streams.mapWithIndex(this.list.stream(), (element, index) -> {
/*     */             if (element instanceof NbtCompound) {
/*     */               NbtCompound nbtCompound = (NbtCompound)element;
/*     */               return NbtReadView.createReadView(createErrorReporter((int)index), this.context, nbtCompound);
/*     */             } 
/*     */             reportExpectedTypeAtIndexError((int)index, element);
/*     */             return null;
/* 275 */           }).filter(Objects::nonNull);
/*     */     }
/*     */     
/*     */     public Iterator<ReadView> iterator() {
/* 279 */       Iterator<NbtElement> iterator = this.list.iterator();
/* 280 */       return (Iterator<ReadView>)new AbstractIterator<ReadView>(this, iterator)
/*     */         {
/*     */           private int index;
/*     */           
/*     */           @Nullable
/* 285 */           protected ReadView computeNext() { while (this.field_60392.hasNext()) {
/* 286 */               NbtElement nbtElement = this.field_60392.next();
/* 287 */               int i = this.index++;
/* 288 */               if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 289 */                 return NbtReadView.createReadView(this.field_60393.createErrorReporter(i), this.field_60393.context, nbtCompound); }
/*     */ 
/*     */               
/* 292 */               this.field_60393.reportExpectedTypeAtIndexError(i, nbtElement);
/*     */             } 
/*     */             
/* 295 */             return (ReadView)endOfData(); } }; } } class null extends AbstractIterator<ReadView> { private int index; null(NbtReadView.ChildListReadView childListReadView, Iterator iterator) {} @Nullable protected ReadView computeNext() { while (this.field_60392.hasNext()) { NbtElement nbtElement = this.field_60392.next(); int i = this.index++; if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement; return NbtReadView.createReadView(this.field_60393.createErrorReporter(i), this.field_60393.context, nbtCompound); }  this.field_60393.reportExpectedTypeAtIndexError(i, nbtElement); }  return (ReadView)endOfData(); } } public static final class DecodeAtIndexError extends Record implements ErrorReporter.Error { private final String name; private final int index; private final NbtElement element; private final DataResult.Error<?> error;
/*     */     public DecodeAtIndexError(String string, int i, NbtElement nbtElement, DataResult.Error<?> error) { this.name = string;
/*     */       this.index = i;
/*     */       this.element = nbtElement;
/*     */       this.error = error; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$DecodeAtIndexError;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public String name() { return this.name; }
/* 304 */     public String getMessage() { return "Failed to decode value '" + String.valueOf(this.element) + "' from field '" + this.name + "' at index " + this.index + "': " + this.error.message(); }
/*     */     public int index() { return this.index; }
/*     */     public NbtElement element() { return this.element; }
/*     */     public DataResult.Error<?> error() { return this.error; } }
/*     */   
/*     */   public static final class DecodeError extends Record implements ErrorReporter.Error
/*     */   {
/*     */     private final String name; private final NbtElement element; private final DataResult.Error<?> error; public DecodeError(String string, NbtElement nbtElement, DataResult.Error<?> error) { this.name = string; this.element = nbtElement; this.error = error; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$DecodeError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$DecodeError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeError; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$DecodeError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$DecodeError;
/* 311 */       //   0	8	1	object	Ljava/lang/Object; } public String getMessage() { return "Failed to decode value '" + String.valueOf(this.element) + "' from field '" + this.name + "': " + this.error.message(); } public String name() { return this.name; } public NbtElement element() { return this.element; } public DataResult.Error<?> error() {
/*     */       return this.error;
/*     */     }
/*     */   } public static final class DecodeMapError extends Record implements ErrorReporter.Error {
/*     */     private final DataResult.Error<?> error; public DecodeMapError(DataResult.Error<?> error) {
/*     */       this.error = error;
/*     */     } public String getMessage() {
/* 318 */       return "Failed to decode from map: " + this.error.message(); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$DecodeMapError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeMapError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$DecodeMapError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$DecodeMapError; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$DecodeMapError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$DecodeMapError;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public DataResult.Error<?> error() { return this.error; } }
/*     */   public static final class ExpectedNumberError extends Record implements ErrorReporter.Error { private final String name; private final NbtType<?> actual;
/*     */     public ExpectedNumberError(String string, NbtType<?> nbtType) { this.name = string;
/*     */       this.actual = nbtType; }
/*     */     public String getMessage() {
/* 325 */       return "Expected field '" + this.name + "' to contain number, but got " + this.actual.getCrashReportName();
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedNumberError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     public NbtType<?> actual() {
/*     */       return this.actual;
/*     */     } }
/*     */   public static final class ExpectedTypeError extends Record implements ErrorReporter.Error { private final String name; private final NbtType<?> expected; private final NbtType<?> actual;
/*     */     public ExpectedTypeError(String string, NbtType<?> nbtType, NbtType<?> nbtType2) {
/*     */       this.name = string;
/*     */       this.expected = nbtType;
/*     */       this.actual = nbtType2;
/*     */     }
/* 346 */     public String getMessage() { return "Expected field '" + this.name + "' to contain value of type " + this.expected.getCrashReportName() + ", but got " + this.actual.getCrashReportName(); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeError; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeError; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeError;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public String name() {
/*     */       return this.name;
/*     */     } public NbtType<?> expected() {
/*     */       return this.expected;
/*     */     }
/*     */     public NbtType<?> actual() {
/*     */       return this.actual;
/*     */     } }
/*     */   private static class NbtListReadView implements ReadView.ListReadView { private final ErrorReporter reporter; private final ReadContext context; private final List<NbtCompound> nbts;
/*     */     public NbtListReadView(ErrorReporter reporter, ReadContext context, List<NbtCompound> nbts) {
/* 356 */       this.reporter = reporter;
/* 357 */       this.context = context;
/* 358 */       this.nbts = nbts;
/*     */     }
/*     */     
/*     */     ReadView createReadView(int index, NbtCompound nbt) {
/* 362 */       return NbtReadView.createReadView(this.reporter.makeChild((ErrorReporter.Context)new ErrorReporter.ListElementContext(index)), this.context, nbt);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/* 367 */       return this.nbts.isEmpty();
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<ReadView> stream() {
/* 372 */       return Streams.mapWithIndex(this.nbts.stream(), (nbt, index) -> createReadView((int)index, nbt));
/*     */     }
/*     */     
/*     */     public Iterator<ReadView> iterator() {
/* 376 */       ListIterator<NbtCompound> listIterator = this.nbts.listIterator();
/* 377 */       return (Iterator<ReadView>)new AbstractIterator<ReadView>(this, listIterator)
/*     */         {
/*     */           @Nullable
/* 380 */           protected ReadView computeNext() { if (this.field_60386.hasNext()) {
/* 381 */               int i = this.field_60386.nextIndex();
/* 382 */               NbtCompound nbtCompound = this.field_60386.next();
/* 383 */               return this.field_60387.createReadView(i, nbtCompound);
/*     */             } 
/* 385 */             return (ReadView)endOfData(); } }; } } class null extends AbstractIterator<ReadView> { null(NbtReadView.NbtListReadView nbtListReadView, ListIterator listIterator) {} @Nullable protected ReadView computeNext() { if (this.field_60386.hasNext()) { int i = this.field_60386.nextIndex(); NbtCompound nbtCompound = this.field_60386.next(); return this.field_60387.createReadView(i, nbtCompound); }  return (ReadView)endOfData(); }
/*     */      }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class NbtTypedListReadView<T>
/*     */     implements ReadView.TypedListReadView<T>
/*     */   {
/*     */     private final ErrorReporter reporter;
/*     */     private final String name;
/*     */     final ReadContext context;
/*     */     final Codec<T> typeCodec;
/*     */     private final NbtList list;
/*     */     
/*     */     NbtTypedListReadView(ErrorReporter reporter, String name, ReadContext context, Codec<T> typeCodec, NbtList list) {
/* 400 */       this.reporter = reporter;
/* 401 */       this.name = name;
/* 402 */       this.context = context;
/* 403 */       this.typeCodec = typeCodec;
/* 404 */       this.list = list;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/* 409 */       return this.list.isEmpty();
/*     */     }
/*     */     
/*     */     void reportDecodeAtIndexError(int index, NbtElement element, DataResult.Error<?> error) {
/* 413 */       this.reporter.report(new NbtReadView.DecodeAtIndexError(this.name, index, element, error));
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<T> stream() {
/* 418 */       return Streams.mapWithIndex(this.list.stream(), (element, index) -> {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             // Byte code:
/*     */             //   0: aload_0
/*     */             //   1: getfield typeCodec : Lcom/mojang/serialization/Codec;
/*     */             //   4: aload_0
/*     */             //   5: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */             //   8: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */             //   11: aload_1
/*     */             //   12: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */             //   17: dup
/*     */             //   18: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */             //   21: pop
/*     */             //   22: astore #4
/*     */             //   24: iconst_0
/*     */             //   25: istore #5
/*     */             //   27: aload #4
/*     */             //   29: iload #5
/*     */             //   31: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */             //   36: lookupswitch default -> 64, 0 -> 74, 1 -> 92
/*     */             //   64: new java/lang/MatchException
/*     */             //   67: dup
/*     */             //   68: aconst_null
/*     */             //   69: aconst_null
/*     */             //   70: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */             //   73: athrow
/*     */             //   74: aload #4
/*     */             //   76: checkcast com/mojang/serialization/DataResult$Success
/*     */             //   79: astore #6
/*     */             //   81: aload #6
/*     */             //   83: invokevirtual value : ()Ljava/lang/Object;
/*     */             //   86: checkcast java/lang/Object
/*     */             //   89: goto -> 120
/*     */             //   92: aload #4
/*     */             //   94: checkcast com/mojang/serialization/DataResult$Error
/*     */             //   97: astore #7
/*     */             //   99: aload_0
/*     */             //   100: lload_2
/*     */             //   101: l2i
/*     */             //   102: aload_1
/*     */             //   103: aload #7
/*     */             //   105: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */             //   108: aload #7
/*     */             //   110: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */             //   113: aconst_null
/*     */             //   114: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */             //   117: checkcast java/lang/Object
/*     */             //   120: areturn
/*     */             // Line number table:
/*     */             //   Java source line number -> byte code offset
/*     */             //   #419	-> 0
/*     */             //   #420	-> 74
/*     */             //   #419	-> 92
/*     */             //   #422	-> 99
/*     */             //   #423	-> 108
/*     */             //   #419	-> 120
/*     */             // Local variable table:
/*     */             //   start	length	slot	name	descriptor
/*     */             //   0	121	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */             //   0	121	1	element	Lnet/minecraft/nbt/NbtElement;
/*     */             //   0	121	2	index	J
/*     */             //   24	96	4	dataResult	Lcom/mojang/serialization/DataResult;
/*     */             //   27	93	5	i	I
/*     */             //   81	11	6	success	Lcom/mojang/serialization/DataResult$Success;
/*     */             //   99	21	7	error	Lcom/mojang/serialization/DataResult$Error;
/*     */             // Local variable type table:
/*     */             //   start	length	slot	name	signature
/*     */             //   0	121	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView<TT;>;
/*     */             //   81	11	6	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */             //   99	21	7	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/* 427 */           }).filter(Objects::nonNull);
/*     */     }
/*     */     
/*     */     public Iterator<T> iterator() {
/* 431 */       ListIterator<NbtElement> listIterator = this.list.listIterator();
/* 432 */       return (Iterator<T>)new AbstractIterator<T>(this, listIterator) { @Nullable
/*     */           protected T computeNext() {
/*     */             // Byte code:
/*     */             //   0: aload_0
/*     */             //   1: getfield field_60400 : Ljava/util/ListIterator;
/*     */             //   4: invokeinterface hasNext : ()Z
/*     */             //   9: ifeq -> 162
/*     */             //   12: aload_0
/*     */             //   13: getfield field_60400 : Ljava/util/ListIterator;
/*     */             //   16: invokeinterface nextIndex : ()I
/*     */             //   21: istore_1
/*     */             //   22: aload_0
/*     */             //   23: getfield field_60400 : Ljava/util/ListIterator;
/*     */             //   26: invokeinterface next : ()Ljava/lang/Object;
/*     */             //   31: checkcast net/minecraft/nbt/NbtElement
/*     */             //   34: astore_2
/*     */             //   35: aload_0
/*     */             //   36: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */             //   39: getfield typeCodec : Lcom/mojang/serialization/Codec;
/*     */             //   42: aload_0
/*     */             //   43: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */             //   46: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */             //   49: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */             //   52: aload_2
/*     */             //   53: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */             //   58: dup
/*     */             //   59: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */             //   62: pop
/*     */             //   63: astore_3
/*     */             //   64: iconst_0
/*     */             //   65: istore #4
/*     */             //   67: aload_3
/*     */             //   68: iload #4
/*     */             //   70: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */             //   75: lookupswitch default -> 100, 0 -> 110, 1 -> 122
/*     */             //   100: new java/lang/MatchException
/*     */             //   103: dup
/*     */             //   104: aconst_null
/*     */             //   105: aconst_null
/*     */             //   106: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */             //   109: athrow
/*     */             //   110: aload_3
/*     */             //   111: checkcast com/mojang/serialization/DataResult$Success
/*     */             //   114: astore #5
/*     */             //   116: aload #5
/*     */             //   118: invokevirtual value : ()Ljava/lang/Object;
/*     */             //   121: areturn
/*     */             //   122: aload_3
/*     */             //   123: checkcast com/mojang/serialization/DataResult$Error
/*     */             //   126: astore #6
/*     */             //   128: aload_0
/*     */             //   129: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */             //   132: iload_1
/*     */             //   133: aload_2
/*     */             //   134: aload #6
/*     */             //   136: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */             //   139: aload #6
/*     */             //   141: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */             //   144: invokevirtual isPresent : ()Z
/*     */             //   147: ifeq -> 159
/*     */             //   150: aload #6
/*     */             //   152: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */             //   155: invokevirtual get : ()Ljava/lang/Object;
/*     */             //   158: areturn
/*     */             //   159: goto -> 0
/*     */             //   162: aload_0
/*     */             //   163: invokevirtual endOfData : ()Ljava/lang/Object;
/*     */             //   166: areturn
/*     */             // Line number table:
/*     */             //   Java source line number -> byte code offset
/*     */             //   #436	-> 0
/*     */             //   #437	-> 12
/*     */             //   #438	-> 22
/*     */             //   #439	-> 35
/*     */             //   #440	-> 110
/*     */             //   #441	-> 116
/*     */             //   #442	-> 122
/*     */             //   #443	-> 128
/*     */             //   #444	-> 139
/*     */             //   #448	-> 150
/*     */             //   #454	-> 162
/*     */             // Local variable table:
/*     */             //   start	length	slot	name	descriptor
/*     */             //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */             //   22	137	1	i	I
/*     */             //   35	124	2	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */             //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success;
/*     */             //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error;
/*     */             // Local variable type table:
/*     */             //   start	length	slot	name	signature
/*     */             //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */             //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */             //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/*     */           } }
/*     */         ;
/*     */     } }
/*     */   class null extends AbstractIterator<T> { null(NbtReadView.NbtTypedListReadView nbtTypedListReadView, ListIterator listIterator) {}
/*     */     @Nullable
/*     */     protected T computeNext() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: getfield field_60400 : Ljava/util/ListIterator;
/*     */       //   4: invokeinterface hasNext : ()Z
/*     */       //   9: ifeq -> 162
/*     */       //   12: aload_0
/*     */       //   13: getfield field_60400 : Ljava/util/ListIterator;
/*     */       //   16: invokeinterface nextIndex : ()I
/*     */       //   21: istore_1
/*     */       //   22: aload_0
/*     */       //   23: getfield field_60400 : Ljava/util/ListIterator;
/*     */       //   26: invokeinterface next : ()Ljava/lang/Object;
/*     */       //   31: checkcast net/minecraft/nbt/NbtElement
/*     */       //   34: astore_2
/*     */       //   35: aload_0
/*     */       //   36: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */       //   39: getfield typeCodec : Lcom/mojang/serialization/Codec;
/*     */       //   42: aload_0
/*     */       //   43: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */       //   46: getfield context : Lnet/minecraft/storage/ReadContext;
/*     */       //   49: invokevirtual getOps : ()Lcom/mojang/serialization/DynamicOps;
/*     */       //   52: aload_2
/*     */       //   53: invokeinterface parse : (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
/*     */       //   58: dup
/*     */       //   59: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */       //   62: pop
/*     */       //   63: astore_3
/*     */       //   64: iconst_0
/*     */       //   65: istore #4
/*     */       //   67: aload_3
/*     */       //   68: iload #4
/*     */       //   70: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */       //   75: lookupswitch default -> 100, 0 -> 110, 1 -> 122
/*     */       //   100: new java/lang/MatchException
/*     */       //   103: dup
/*     */       //   104: aconst_null
/*     */       //   105: aconst_null
/*     */       //   106: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
/*     */       //   109: athrow
/*     */       //   110: aload_3
/*     */       //   111: checkcast com/mojang/serialization/DataResult$Success
/*     */       //   114: astore #5
/*     */       //   116: aload #5
/*     */       //   118: invokevirtual value : ()Ljava/lang/Object;
/*     */       //   121: areturn
/*     */       //   122: aload_3
/*     */       //   123: checkcast com/mojang/serialization/DataResult$Error
/*     */       //   126: astore #6
/*     */       //   128: aload_0
/*     */       //   129: getfield field_60401 : Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView;
/*     */       //   132: iload_1
/*     */       //   133: aload_2
/*     */       //   134: aload #6
/*     */       //   136: invokevirtual reportDecodeAtIndexError : (ILnet/minecraft/nbt/NbtElement;Lcom/mojang/serialization/DataResult$Error;)V
/*     */       //   139: aload #6
/*     */       //   141: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */       //   144: invokevirtual isPresent : ()Z
/*     */       //   147: ifeq -> 159
/*     */       //   150: aload #6
/*     */       //   152: invokevirtual partialValue : ()Ljava/util/Optional;
/*     */       //   155: invokevirtual get : ()Ljava/lang/Object;
/*     */       //   158: areturn
/*     */       //   159: goto -> 0
/*     */       //   162: aload_0
/*     */       //   163: invokevirtual endOfData : ()Ljava/lang/Object;
/*     */       //   166: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #436	-> 0
/*     */       //   #437	-> 12
/*     */       //   #438	-> 22
/*     */       //   #439	-> 35
/*     */       //   #440	-> 110
/*     */       //   #441	-> 116
/*     */       //   #442	-> 122
/*     */       //   #443	-> 128
/*     */       //   #444	-> 139
/*     */       //   #448	-> 150
/*     */       //   #454	-> 162
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */       //   22	137	1	i	I
/*     */       //   35	124	2	nbtElement	Lnet/minecraft/nbt/NbtElement;
/*     */       //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success;
/*     */       //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	167	0	this	Lnet/minecraft/storage/NbtReadView$NbtTypedListReadView$1;
/*     */       //   116	6	5	success	Lcom/mojang/serialization/DataResult$Success<TT;>;
/*     */       //   128	31	6	error	Lcom/mojang/serialization/DataResult$Error<TT;>;
/*     */     } }
/*     */   public static final class ExpectedTypeAtIndexError extends Record implements ErrorReporter.Error { private final String name; private final int index; private final NbtType<?> expected;
/*     */     private final NbtType<?> actual;
/*     */     
/*     */     public ExpectedTypeAtIndexError(String string, int i, NbtType<?> nbtType, NbtType<?> nbtType2) {
/*     */       this.name = string;
/*     */       this.index = i;
/*     */       this.expected = nbtType;
/*     */       this.actual = nbtType2;
/*     */     }
/*     */     
/*     */     public String getMessage() {
/* 454 */       return "Expected list '" + this.name + "' to contain at index " + this.index + " value of type " + this.expected.getCrashReportName() + ", but got " + this.actual.getCrashReportName();
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/storage/NbtReadView$ExpectedTypeAtIndexError;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public int index() {
/*     */       return this.index;
/*     */     }
/*     */     
/*     */     public NbtType<?> expected() {
/*     */       return this.expected;
/*     */     }
/*     */     
/*     */     public NbtType<?> actual() {
/*     */       return this.actual;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\NbtReadView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */