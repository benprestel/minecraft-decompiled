/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import java.util.AbstractList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NbtList
/*     */   extends AbstractList<NbtElement>
/*     */   implements AbstractNbtList
/*     */ {
/*     */   private static final String HOMOGENIZED_ENTRY_KEY = "";
/*     */   private static final int SIZE = 36;
/*     */   
/*     */   public static final NbtType<NbtList> TYPE = new NbtType.OfVariableSize<NbtList>()
/*     */     {
/*     */       public NbtList read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  36 */         nbtSizeTracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/*  45 */           return readList(dataInput, nbtSizeTracker);
/*     */         } finally {
/*     */           nbtSizeTracker.popStack();
/*     */         }  } private static NbtList readList(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  49 */         tracker.add(36L);
/*  50 */         byte b = input.readByte();
/*  51 */         int i = method_72224(input);
/*  52 */         if (b == 0 && i > 0) {
/*  53 */           throw new InvalidNbtException("Missing type on ListTag");
/*     */         }
/*  55 */         tracker.add(4L, i);
/*  56 */         NbtType<?> nbtType = NbtTypes.byId(b);
/*  57 */         NbtList nbtList = new NbtList(new ArrayList<>(i));
/*     */         
/*  59 */         for (int j = 0; j < i; j++) {
/*  60 */           nbtList.unwrapAndAdd((NbtElement)nbtType.read(input, tracker));
/*     */         }
/*     */         
/*  63 */         return nbtList;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  69 */         tracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/*  78 */           return scanList(input, visitor, tracker);
/*     */         } finally {
/*     */           tracker.popStack();
/*     */         } 
/*  82 */       } private static NbtScanner.Result scanList(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException { tracker.add(36L);
/*  83 */         NbtType<?> nbtType = NbtTypes.byId(input.readByte());
/*  84 */         int i = method_72224(input);
/*  85 */         switch (NbtList.null.field_36245[visitor.visitListMeta(nbtType, i).ordinal()]) {
/*     */           case 1:
/*  87 */             return NbtScanner.Result.HALT;
/*     */           case 2:
/*  89 */             nbtType.skip(input, i, tracker);
/*  90 */             return visitor.endNested();
/*     */         } 
/*  92 */         tracker.add(4L, i);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         int j;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 127 */         for (j = 0; j < i; ) { switch (NbtList.null.field_36246[visitor.startListItem(nbtType, j).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 2: nbtType.skip(input, tracker); break;case 3: nbtType.skip(input, tracker); break;default: switch (NbtList.null.field_36245[nbtType.doAccept(input, visitor, tracker).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 2: break; }  break; }  j++; }
/*     */         
/*     */         int k = i - 1 - j;
/*     */         if (k > 0)
/*     */           nbtType.skip(input, k, tracker); 
/*     */         return visitor.endNested(); } private static int method_72224(DataInput dataInput) throws IOException {
/* 133 */         int i = dataInput.readInt();
/* 134 */         if (i < 0) {
/* 135 */           throw new InvalidNbtException("ListTag length cannot be negative: " + i);
/*     */         }
/* 137 */         return i;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 143 */         tracker.pushStack();
/*     */         
/*     */         try {
/* 146 */           NbtType<?> nbtType = NbtTypes.byId(input.readByte());
/* 147 */           int i = input.readInt();
/* 148 */           nbtType.skip(input, i, tracker);
/*     */         } finally {
/* 150 */           tracker.popStack();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/* 156 */         return "LIST";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/* 161 */         return "TAG_List";
/*     */       }
/*     */     };
/*     */   private final List<NbtElement> value;
/*     */   
/*     */   public NbtList() {
/* 167 */     this(new ArrayList<>());
/*     */   }
/*     */   
/*     */   NbtList(List<NbtElement> value) {
/* 171 */     this.value = value;
/*     */   }
/*     */   
/*     */   private static NbtElement unwrap(NbtCompound nbt) {
/* 175 */     if (nbt.getSize() == 1) {
/* 176 */       NbtElement nbtElement = nbt.get("");
/* 177 */       if (nbtElement != null) {
/* 178 */         return nbtElement;
/*     */       }
/*     */     } 
/*     */     
/* 182 */     return nbt;
/*     */   }
/*     */   
/*     */   private static boolean isConvertedEntry(NbtCompound nbt) {
/* 186 */     return (nbt.getSize() == 1 && nbt.contains(""));
/*     */   }
/*     */   
/*     */   private static NbtElement wrapIfNeeded(byte type, NbtElement value) {
/* 190 */     if (type != 10) {
/* 191 */       return value;
/*     */     }
/* 193 */     if (value instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)value; if (!isConvertedEntry(nbtCompound)) return nbtCompound;  }  return convertToCompound(value);
/*     */   }
/*     */ 
/*     */   
/*     */   private static NbtCompound convertToCompound(NbtElement nbt) {
/* 198 */     return new NbtCompound(Map.of("", nbt));
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/* 203 */     byte b = getValueType();
/* 204 */     output.writeByte(b);
/* 205 */     output.writeInt(this.value.size());
/*     */     
/* 207 */     for (NbtElement nbtElement : this.value) {
/* 208 */       wrapIfNeeded(b, nbtElement).write(output);
/*     */     }
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   byte getValueType() {
/* 214 */     byte b = 0;
/*     */     
/* 216 */     for (NbtElement nbtElement : this.value) {
/* 217 */       byte c = nbtElement.getType();
/* 218 */       if (b == 0) {
/* 219 */         b = c; continue;
/* 220 */       }  if (b != c) {
/* 221 */         return 10;
/*     */       }
/*     */     } 
/*     */     
/* 225 */     return b;
/*     */   }
/*     */   
/*     */   public void unwrapAndAdd(NbtElement nbt) {
/* 229 */     if (nbt instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbt;
/* 230 */       add(unwrap(nbtCompound)); }
/*     */     else
/* 232 */     { add(nbt); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/* 238 */     int i = 36;
/* 239 */     i += 4 * this.value.size();
/*     */     
/* 241 */     for (NbtElement nbtElement : this.value) {
/* 242 */       i += nbtElement.getSizeInBytes();
/*     */     }
/*     */     
/* 245 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/* 250 */     return 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtList> getNbtType() {
/* 255 */     return TYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 260 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 261 */     stringNbtWriter.visitList(this);
/* 262 */     return stringNbtWriter.getString();
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement method_10536(int i) {
/* 267 */     return this.value.remove(i);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 272 */     return this.value.isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<NbtCompound> getCompound(int index) {
/* 280 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement; return Optional.of(nbtCompound); }  return Optional.empty();
/*     */   }
/*     */   
/*     */   public NbtCompound getCompoundOrEmpty(int index) {
/* 284 */     return getCompound(index).orElseGet(NbtCompound::new);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<NbtList> getList(int index) {
/* 292 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof NbtList) { NbtList nbtList = (NbtList)nbtElement; return Optional.of(nbtList); }  return Optional.empty();
/*     */   }
/*     */   
/*     */   public NbtList getListOrEmpty(int index) {
/* 296 */     return getList(index).orElseGet(NbtList::new);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Short> getShort(int index) {
/* 304 */     return getOptional(index).flatMap(NbtElement::asShort);
/*     */   }
/*     */   
/*     */   public short getShort(int index, short fallback) {
/* 308 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)nbtElement; return abstractNbtNumber.shortValue(); }  return fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Integer> getInt(int index) {
/* 316 */     return getOptional(index).flatMap(NbtElement::asInt);
/*     */   }
/*     */   
/*     */   public int getInt(int index, int fallback) {
/* 320 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)nbtElement; return abstractNbtNumber.intValue(); }  return fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<int[]> getIntArray(int index) {
/* 330 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof NbtIntArray) { NbtIntArray nbtIntArray = (NbtIntArray)nbtElement; return (Optional)Optional.of(nbtIntArray.getIntArray()); }  return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<long[]> getLongArray(int index) {
/* 340 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof NbtLongArray) { NbtLongArray nbtLongArray = (NbtLongArray)nbtElement; return (Optional)Optional.of(nbtLongArray.getLongArray()); }  return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Double> getDouble(int index) {
/* 348 */     return getOptional(index).flatMap(NbtElement::asDouble);
/*     */   }
/*     */   
/*     */   public double getDouble(int index, double fallback) {
/* 352 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)nbtElement; return abstractNbtNumber.doubleValue(); }  return fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Float> getFloat(int index) {
/* 360 */     return getOptional(index).flatMap(NbtElement::asFloat);
/*     */   }
/*     */   
/*     */   public float getFloat(int index, float fallback) {
/* 364 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)nbtElement; return abstractNbtNumber.floatValue(); }  return fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<String> getString(int index) {
/* 374 */     return getOptional(index).flatMap(NbtElement::asString);
/*     */   }
/*     */   
/*     */   public String getString(int index, String fallback) {
/* 378 */     NbtElement nbtElement = getNullable(index); if (nbtElement instanceof NbtString) { NbtString nbtString = (NbtString)nbtElement; try { String str; return str = nbtString.value(); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }  }  return fallback;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private NbtElement getNullable(int index) {
/* 383 */     return (index >= 0 && index < this.value.size()) ? this.value.get(index) : null;
/*     */   }
/*     */   
/*     */   private Optional<NbtElement> getOptional(int index) {
/* 387 */     return Optional.ofNullable(getNullable(index));
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 392 */     return this.value.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement method_10534(int i) {
/* 397 */     return this.value.get(i);
/*     */   }
/*     */   
/*     */   public NbtElement set(int i, NbtElement nbtElement) {
/* 401 */     return this.value.set(i, nbtElement);
/*     */   }
/*     */   
/*     */   public void add(int i, NbtElement nbtElement) {
/* 405 */     this.value.add(i, nbtElement);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setElement(int index, NbtElement element) {
/* 410 */     this.value.set(index, element);
/* 411 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addElement(int index, NbtElement element) {
/* 416 */     this.value.add(index, element);
/* 417 */     return true;
/*     */   }
/*     */   
/*     */   public NbtList copy() {
/* 421 */     List<NbtElement> list = new ArrayList<>(this.value.size());
/*     */     
/* 423 */     for (NbtElement nbtElement : this.value) {
/* 424 */       list.add(nbtElement.copy());
/*     */     }
/*     */     
/* 427 */     return new NbtList(list);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<NbtList> asNbtList() {
/* 432 */     return Optional.of(this);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 436 */     return (this == o) ? true : ((o instanceof NbtList && Objects.equals(this.value, ((NbtList)o).value)));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 440 */     return this.value.hashCode();
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<NbtElement> stream() {
/* 445 */     return super.stream();
/*     */   }
/*     */   
/*     */   public Stream<NbtCompound> streamCompounds() {
/* 449 */     return stream().mapMulti((nbt, callback) -> {
/*     */           if (nbt instanceof NbtCompound) {
/*     */             NbtCompound nbtCompound = (NbtCompound)nbt;
/*     */             callback.accept(nbtCompound);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 458 */     visitor.visitList(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 463 */     this.value.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 468 */     byte b = getValueType();
/* 469 */     switch (null.field_36245[visitor.visitListMeta(NbtTypes.byId(b), this.value.size()).ordinal()]) {
/*     */       case 1:
/* 471 */         return NbtScanner.Result.HALT;
/*     */       case 2:
/* 473 */         return visitor.endNested();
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
/* 492 */     for (int i = 0; i < this.value.size(); ) { NbtElement nbtElement = wrapIfNeeded(b, this.value.get(i)); switch (null.field_36246[visitor.startListItem(nbtElement.getNbtType(), i).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 3: break;case 2: return visitor.endNested();default: switch (null.field_36245[nbtElement.doAccept(visitor).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 2: return visitor.endNested(); }  break; }  i++; }
/*     */ 
/*     */ 
/*     */     
/* 496 */     return visitor.endNested();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */