/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public final class NbtCompound
/*     */   implements NbtElement
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final Codec<NbtCompound> CODEC;
/*     */   private static final int SIZE = 48;
/*     */   private static final int field_41719 = 32;
/*     */   
/*     */   public static final NbtType<NbtCompound> TYPE = new NbtType.OfVariableSize<NbtCompound>()
/*     */     {
/*     */       public NbtCompound read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  61 */         nbtSizeTracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/*  70 */           return readCompound(dataInput, nbtSizeTracker);
/*     */         } finally {
/*     */           nbtSizeTracker.popStack();
/*     */         }  } private static NbtCompound readCompound(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  74 */         tracker.add(48L);
/*  75 */         Map<String, NbtElement> map = Maps.newHashMap();
/*     */         
/*     */         byte b;
/*  78 */         while ((b = input.readByte()) != 0) {
/*  79 */           String string = readString(input, tracker);
/*  80 */           NbtElement nbtElement = NbtCompound.read(NbtTypes.byId(b), string, input, tracker);
/*  81 */           if (map.put(string, nbtElement) == null) {
/*  82 */             tracker.add(36L);
/*     */           }
/*     */         } 
/*     */         
/*  86 */         return new NbtCompound(map);
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  91 */         tracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try {
/* 100 */           return scanCompound(input, visitor, tracker);
/*     */         } finally {
/*     */           tracker.popStack();
/*     */         }  } private static NbtScanner.Result scanCompound(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 104 */         tracker.add(48L);
/*     */         
/*     */         byte b;
/*     */         
/* 108 */         while ((b = input.readByte()) != 0) {
/* 109 */           NbtType<?> nbtType = NbtTypes.byId(b);
/* 110 */           switch (NbtCompound.null.field_36243[visitor.visitSubNbtType(nbtType).ordinal()]) {
/*     */             case 1:
/* 112 */               return NbtScanner.Result.HALT;
/*     */             case 2:
/* 114 */               NbtString.skip(input);
/* 115 */               nbtType.skip(input, tracker);
/*     */               break;
/*     */             case 3:
/* 118 */               NbtString.skip(input);
/* 119 */               nbtType.skip(input, tracker);
/*     */               continue;
/*     */           } 
/* 122 */           String string = readString(input, tracker);
/* 123 */           switch (NbtCompound.null.field_36243[visitor.startSubNbt(nbtType, string).ordinal()]) {
/*     */             case 1:
/* 125 */               return NbtScanner.Result.HALT;
/*     */             case 2:
/* 127 */               nbtType.skip(input, tracker);
/*     */               break;
/*     */             case 3:
/* 130 */               nbtType.skip(input, tracker);
/*     */               continue;
/*     */           } 
/* 133 */           tracker.add(36L);
/* 134 */           switch (NbtCompound.null.field_36244[nbtType.doAccept(input, visitor, tracker).ordinal()]) {
/*     */             case 1:
/* 136 */               return NbtScanner.Result.HALT;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         } 
/* 143 */         if (b != 0) {
/* 144 */           while ((b = input.readByte()) != 0) {
/* 145 */             NbtString.skip(input);
/* 146 */             NbtTypes.byId(b).skip(input, tracker);
/*     */           } 
/*     */         }
/*     */         
/* 150 */         return visitor.endNested();
/*     */       }
/*     */       
/*     */       private static String readString(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 154 */         String string = input.readUTF();
/* 155 */         tracker.add(28L);
/* 156 */         tracker.add(2L, string.length());
/* 157 */         return string;
/*     */       }
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 162 */         tracker.pushStack();
/*     */         
/*     */         try {
/*     */           byte b;
/* 166 */           while ((b = input.readByte()) != 0) {
/* 167 */             NbtString.skip(input);
/* 168 */             NbtTypes.byId(b).skip(input, tracker);
/*     */           } 
/*     */         } finally {
/* 171 */           tracker.popStack();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/* 177 */         return "COMPOUND";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/* 182 */         return "TAG_Compound";
/*     */       }
/*     */     };
/*     */   private final Map<String, NbtElement> entries;
/*     */   
/*     */   NbtCompound(Map<String, NbtElement> entries) {
/* 188 */     this.entries = entries;
/*     */   }
/*     */   
/*     */   public NbtCompound() {
/* 192 */     this(new HashMap<>());
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/* 197 */     for (String string : this.entries.keySet()) {
/* 198 */       NbtElement nbtElement = this.entries.get(string);
/* 199 */       write(string, nbtElement, output);
/*     */     } 
/*     */     
/* 202 */     output.writeByte(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/* 207 */     int i = 48;
/*     */     
/* 209 */     for (Map.Entry<String, NbtElement> entry : this.entries.entrySet()) {
/* 210 */       i += 28 + 2 * ((String)entry.getKey()).length();
/* 211 */       i += 36;
/* 212 */       i += ((NbtElement)entry.getValue()).getSizeInBytes();
/*     */     } 
/*     */     
/* 215 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<String> getKeys() {
/* 222 */     return this.entries.keySet();
/*     */   }
/*     */   
/*     */   public Set<Map.Entry<String, NbtElement>> entrySet() {
/* 226 */     return this.entries.entrySet();
/*     */   }
/*     */   
/*     */   public Collection<NbtElement> values() {
/* 230 */     return this.entries.values();
/*     */   }
/*     */   
/*     */   public void forEach(BiConsumer<String, NbtElement> entryConsumer) {
/* 234 */     this.entries.forEach(entryConsumer);
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/* 239 */     return 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtCompound> getNbtType() {
/* 244 */     return TYPE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 251 */     return this.entries.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtElement put(String key, NbtElement element) {
/* 262 */     return this.entries.put(key, element);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putByte(String key, byte value) {
/* 271 */     this.entries.put(key, NbtByte.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putShort(String key, short value) {
/* 280 */     this.entries.put(key, NbtShort.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putInt(String key, int value) {
/* 289 */     this.entries.put(key, NbtInt.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putLong(String key, long value) {
/* 298 */     this.entries.put(key, NbtLong.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putFloat(String key, float value) {
/* 307 */     this.entries.put(key, NbtFloat.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putDouble(String key, double value) {
/* 316 */     this.entries.put(key, NbtDouble.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putString(String key, String value) {
/* 325 */     this.entries.put(key, NbtString.of(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putByteArray(String key, byte[] value) {
/* 335 */     this.entries.put(key, new NbtByteArray(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putIntArray(String key, int[] value) {
/* 345 */     this.entries.put(key, new NbtIntArray(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putLongArray(String key, long[] value) {
/* 355 */     this.entries.put(key, new NbtLongArray(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void putBoolean(String key, boolean value) {
/* 364 */     this.entries.put(key, NbtByte.of(value));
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
/*     */   
/*     */   @Nullable
/*     */   public NbtElement get(String key) {
/* 378 */     return this.entries.get(key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(String key) {
/* 387 */     return this.entries.containsKey(key);
/*     */   }
/*     */   
/*     */   private Optional<NbtElement> getOptional(String key) {
/* 391 */     return Optional.ofNullable(this.entries.get(key));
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
/*     */   
/*     */   public Optional<Byte> getByte(String key) {
/* 404 */     return getOptional(key).flatMap(NbtElement::asByte);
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
/*     */   
/*     */   public byte getByte(String key, byte fallback) {
/* 417 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.byteValue(); }  return fallback;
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
/*     */   
/*     */   public Optional<Short> getShort(String key) {
/* 430 */     return getOptional(key).flatMap(NbtElement::asShort);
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
/*     */   
/*     */   public short getShort(String key, short fallback) {
/* 443 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.shortValue(); }  return fallback;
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
/*     */   
/*     */   public Optional<Integer> getInt(String key) {
/* 456 */     return getOptional(key).flatMap(NbtElement::asInt);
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
/*     */   
/*     */   public int getInt(String key, int fallback) {
/* 469 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.intValue(); }  return fallback;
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
/*     */   
/*     */   public Optional<Long> getLong(String key) {
/* 482 */     return getOptional(key).flatMap(NbtElement::asLong);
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
/*     */   
/*     */   public long getLong(String key, long fallback) {
/* 495 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.longValue(); }  return fallback;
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
/*     */   
/*     */   public Optional<Float> getFloat(String key) {
/* 508 */     return getOptional(key).flatMap(NbtElement::asFloat);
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
/*     */   
/*     */   public float getFloat(String key, float fallback) {
/* 521 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.floatValue(); }  return fallback;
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
/*     */   
/*     */   public Optional<Double> getDouble(String key) {
/* 534 */     return getOptional(key).flatMap(NbtElement::asDouble);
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
/*     */   
/*     */   public double getDouble(String key, double fallback) {
/* 547 */     AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)this.entries.get(key); if (abstractNbtNumber instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber1 = abstractNbtNumber; return abstractNbtNumber1.doubleValue(); }  return fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<String> getString(String key) {
/* 558 */     return getOptional(key).flatMap(NbtElement::asString);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getString(String key, String fallback) {
/* 569 */     NbtString nbtString = (NbtString)this.entries.get(key); if (nbtString instanceof NbtString) { NbtString nbtString1 = nbtString; try { String str; return str = nbtString1.value(); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }  }  return fallback;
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
/*     */   
/*     */   public Optional<byte[]> getByteArray(String key) {
/* 582 */     NbtByteArray nbtByteArray = (NbtByteArray)this.entries.get(key); if (nbtByteArray instanceof NbtByteArray) { NbtByteArray nbtByteArray1 = nbtByteArray; return (Optional)Optional.of(nbtByteArray1.getByteArray()); }  return (Optional)Optional.empty();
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
/*     */   
/*     */   public Optional<int[]> getIntArray(String key) {
/* 595 */     NbtIntArray nbtIntArray = (NbtIntArray)this.entries.get(key); if (nbtIntArray instanceof NbtIntArray) { NbtIntArray nbtIntArray1 = nbtIntArray; return (Optional)Optional.of(nbtIntArray1.getIntArray()); }  return (Optional)Optional.empty();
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
/*     */   
/*     */   public Optional<long[]> getLongArray(String key) {
/* 608 */     NbtLongArray nbtLongArray = (NbtLongArray)this.entries.get(key); if (nbtLongArray instanceof NbtLongArray) { NbtLongArray nbtLongArray1 = nbtLongArray; return (Optional)Optional.of(nbtLongArray1.getLongArray()); }  return (Optional)Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<NbtCompound> getCompound(String key) {
/* 618 */     NbtCompound nbtCompound = (NbtCompound)this.entries.get(key); if (nbtCompound instanceof NbtCompound) { NbtCompound nbtCompound1 = nbtCompound; return Optional.of(nbtCompound1); }  return Optional.empty();
/*     */   }
/*     */   
/*     */   public NbtCompound getCompoundOrEmpty(String key) {
/* 622 */     return getCompound(key).orElseGet(NbtCompound::new);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<NbtList> getList(String key) {
/* 632 */     NbtList nbtList = (NbtList)this.entries.get(key); if (nbtList instanceof NbtList) { NbtList nbtList1 = nbtList; return Optional.of(nbtList1); }  return Optional.empty();
/*     */   }
/*     */   
/*     */   public NbtList getListOrEmpty(String key) {
/* 636 */     return getList(key).orElseGet(NbtList::new);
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
/*     */ 
/*     */   
/*     */   public Optional<Boolean> getBoolean(String key) {
/* 650 */     return getOptional(key).flatMap(NbtElement::asBoolean);
/*     */   }
/*     */   
/*     */   public boolean getBoolean(String key, boolean fallback) {
/* 654 */     return (getByte(key, fallback ? 1 : 0) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(String key) {
/* 661 */     this.entries.remove(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 666 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 667 */     stringNbtWriter.visitCompound(this);
/* 668 */     return stringNbtWriter.getString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 675 */     return this.entries.isEmpty();
/*     */   }
/*     */   
/*     */   protected NbtCompound shallowCopy() {
/* 679 */     return new NbtCompound(new HashMap<>(this.entries));
/*     */   }
/*     */   
/*     */   public NbtCompound copy() {
/* 683 */     HashMap<String, NbtElement> hashMap = new HashMap<>();
/* 684 */     this.entries.forEach((key, value) -> hashMap.put(key, value.copy()));
/* 685 */     return new NbtCompound(hashMap);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<NbtCompound> asCompound() {
/* 690 */     return Optional.of(this);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 694 */     return (this == o) ? true : ((o instanceof NbtCompound && Objects.equals(this.entries, ((NbtCompound)o).entries)));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 698 */     return this.entries.hashCode();
/*     */   }
/*     */   
/*     */   private static void write(String key, NbtElement element, DataOutput output) throws IOException {
/* 702 */     output.writeByte(element.getType());
/* 703 */     if (element.getType() == 0)
/* 704 */       return;  output.writeUTF(key);
/* 705 */     element.write(output);
/*     */   }
/*     */ 
/*     */   
/*     */   static NbtElement read(NbtType<?> reader, String key, DataInput input, NbtSizeTracker tracker) {
/*     */     try {
/* 711 */       return (NbtElement)reader.read(input, tracker);
/* 712 */     } catch (IOException iOException) {
/* 713 */       CrashReport crashReport = CrashReport.create(iOException, "Loading NBT data");
/* 714 */       CrashReportSection crashReportSection = crashReport.addElement("NBT Tag");
/* 715 */       crashReportSection.add("Tag name", key);
/* 716 */       crashReportSection.add("Tag type", reader.getCrashReportName());
/* 717 */       throw new NbtCrashException(crashReport);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound copyFrom(NbtCompound source) {
/* 729 */     for (String string : source.entries.keySet()) {
/* 730 */       NbtElement nbtElement = source.entries.get(string);
/* 731 */       if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement, nbtCompound1 = (NbtCompound)this.entries.get(string); if (nbtCompound1 instanceof NbtCompound) { NbtCompound nbtCompound2 = nbtCompound1;
/* 732 */           nbtCompound2.copyFrom(nbtCompound); continue; }
/*     */          }
/* 734 */        put(string, nbtElement.copy());
/*     */     } 
/*     */ 
/*     */     
/* 738 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 743 */     visitor.visitCompound(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 748 */     for (Map.Entry<String, NbtElement> entry : this.entries.entrySet()) {
/* 749 */       NbtElement nbtElement = entry.getValue();
/* 750 */       NbtType<?> nbtType = nbtElement.getNbtType();
/* 751 */       NbtScanner.NestedResult nestedResult = visitor.visitSubNbtType(nbtType);
/* 752 */       switch (null.field_36243[nestedResult.ordinal()]) {
/*     */         case 1:
/* 754 */           return NbtScanner.Result.HALT;
/*     */         case 2:
/* 756 */           return visitor.endNested();
/*     */         case 3:
/*     */           continue;
/*     */       } 
/* 760 */       nestedResult = visitor.startSubNbt(nbtType, entry.getKey());
/* 761 */       switch (null.field_36243[nestedResult.ordinal()]) {
/*     */         case 1:
/* 763 */           return NbtScanner.Result.HALT;
/*     */         case 2:
/* 765 */           return visitor.endNested();
/*     */         case 3:
/*     */           continue;
/*     */       } 
/* 769 */       NbtScanner.Result result = nbtElement.doAccept(visitor);
/* 770 */       switch (null.field_36244[result.ordinal()]) {
/*     */         case 1:
/* 772 */           return NbtScanner.Result.HALT;
/*     */         case 2:
/* 774 */           return visitor.endNested();
/*     */       } 
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 780 */     return visitor.endNested();
/*     */   }
/*     */   
/*     */   public <T> void put(String key, Codec<T> codec, T value) {
/* 784 */     put(key, codec, NbtOps.INSTANCE, value);
/*     */   }
/*     */   
/*     */   public <T> void putNullable(String key, Codec<T> codec, @Nullable T value) {
/* 788 */     if (value != null) {
/* 789 */       put(key, codec, value);
/*     */     }
/*     */   }
/*     */   
/*     */   public <T> void put(String key, Codec<T> codec, DynamicOps<NbtElement> ops, T value) {
/* 794 */     put(key, (NbtElement)codec.encodeStart(ops, value).getOrThrow());
/*     */   }
/*     */   
/*     */   public <T> void putNullable(String key, Codec<T> codec, DynamicOps<NbtElement> ops, @Nullable T value) {
/* 798 */     if (value != null) {
/* 799 */       put(key, codec, ops, value);
/*     */     }
/*     */   }
/*     */   
/*     */   public <T> void copyFromCodec(MapCodec<T> codec, T value) {
/* 804 */     copyFromCodec(codec, NbtOps.INSTANCE, value);
/*     */   }
/*     */   
/*     */   public <T> void copyFromCodec(MapCodec<T> codec, DynamicOps<NbtElement> ops, T value) {
/* 808 */     copyFrom((NbtCompound)codec.encoder().encodeStart(ops, value).getOrThrow());
/*     */   }
/*     */   
/*     */   public <T> Optional<T> get(String key, Codec<T> codec) {
/* 812 */     return get(key, codec, NbtOps.INSTANCE);
/*     */   }
/*     */   
/*     */   public <T> Optional<T> get(String key, Codec<T> codec, DynamicOps<NbtElement> ops) {
/* 816 */     NbtElement nbtElement = get(key);
/* 817 */     if (nbtElement == null)
/* 818 */       return Optional.empty(); 
/* 819 */     return codec.parse(ops, nbtElement).resultOrPartial(error -> LOGGER.error("Failed to read field ({}={}): {}", new Object[] { string, nbtElement, error }));
/*     */   }
/*     */   
/*     */   public <T> Optional<T> decode(MapCodec<T> codec) {
/* 823 */     return decode(codec, NbtOps.INSTANCE);
/*     */   }
/*     */   
/*     */   public <T> Optional<T> decode(MapCodec<T> codec, DynamicOps<NbtElement> ops) {
/* 827 */     return codec.decode(ops, (MapLike)ops.getMap(this).getOrThrow()).resultOrPartial(error -> LOGGER.error("Failed to read value ({}): {}", this, error));
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.PASSTHROUGH.comapFlatMap(dynamic -> {
/*     */           NbtElement nbtElement = (NbtElement)dynamic.convert(NbtOps.INSTANCE).getValue();
/*     */           if (nbtElement instanceof NbtCompound) {
/*     */             NbtCompound nbtCompound = (NbtCompound)nbtElement;
/*     */             return (Function)DataResult.success((nbtCompound == dynamic.getValue()) ? nbtCompound.copy() : nbtCompound);
/*     */           } 
/*     */           return (Function)DataResult.error(());
/*     */         }nbt -> new Dynamic(NbtOps.INSTANCE, nbt.copy()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtCompound.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */