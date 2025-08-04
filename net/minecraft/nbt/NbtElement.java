/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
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
/*     */ public interface NbtElement
/*     */ {
/*     */   public static final int field_33246 = 8;
/*     */   public static final int field_33247 = 12;
/*     */   public static final int field_33248 = 4;
/*     */   public static final int field_33249 = 28;
/*     */   public static final byte END_TYPE = 0;
/*     */   public static final byte BYTE_TYPE = 1;
/*     */   public static final byte SHORT_TYPE = 2;
/*     */   public static final byte INT_TYPE = 3;
/*     */   public static final byte LONG_TYPE = 4;
/*     */   public static final byte FLOAT_TYPE = 5;
/*     */   public static final byte DOUBLE_TYPE = 6;
/*     */   public static final byte BYTE_ARRAY_TYPE = 7;
/*     */   public static final byte STRING_TYPE = 8;
/*     */   public static final byte LIST_TYPE = 9;
/*     */   public static final byte COMPOUND_TYPE = 10;
/*     */   public static final byte INT_ARRAY_TYPE = 11;
/*     */   public static final byte LONG_ARRAY_TYPE = 12;
/*     */   public static final int MAX_DEPTH = 512;
/*     */   
/*     */   default void accept(NbtScanner visitor) {
/* 130 */     NbtScanner.Result result = visitor.start(getNbtType());
/* 131 */     if (result == NbtScanner.Result.CONTINUE) {
/* 132 */       doAccept(visitor);
/*     */     }
/*     */   }
/*     */   
/*     */   default Optional<String> asString() {
/* 137 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<Number> asNumber() {
/* 141 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<Byte> asByte() {
/* 145 */     return asNumber().map(Number::byteValue);
/*     */   }
/*     */   
/*     */   default Optional<Short> asShort() {
/* 149 */     return asNumber().map(Number::shortValue);
/*     */   }
/*     */   
/*     */   default Optional<Integer> asInt() {
/* 153 */     return asNumber().map(Number::intValue);
/*     */   }
/*     */   
/*     */   default Optional<Long> asLong() {
/* 157 */     return asNumber().map(Number::longValue);
/*     */   }
/*     */   
/*     */   default Optional<Float> asFloat() {
/* 161 */     return asNumber().map(Number::floatValue);
/*     */   }
/*     */   
/*     */   default Optional<Double> asDouble() {
/* 165 */     return asNumber().map(Number::doubleValue);
/*     */   }
/*     */   
/*     */   default Optional<Boolean> asBoolean() {
/* 169 */     return asByte().map(b -> Boolean.valueOf((b.byteValue() != 0)));
/*     */   }
/*     */   
/*     */   default Optional<byte[]> asByteArray() {
/* 173 */     return (Optional)Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<int[]> asIntArray() {
/* 177 */     return (Optional)Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<long[]> asLongArray() {
/* 181 */     return (Optional)Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<NbtCompound> asCompound() {
/* 185 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   default Optional<NbtList> asNbtList() {
/* 189 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   void write(DataOutput paramDataOutput) throws IOException;
/*     */   
/*     */   String toString();
/*     */   
/*     */   byte getType();
/*     */   
/*     */   NbtType<?> getNbtType();
/*     */   
/*     */   NbtElement copy();
/*     */   
/*     */   int getSizeInBytes();
/*     */   
/*     */   void accept(NbtElementVisitor paramNbtElementVisitor);
/*     */   
/*     */   NbtScanner.Result doAccept(NbtScanner paramNbtScanner);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */