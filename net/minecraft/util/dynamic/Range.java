/*    */ package net.minecraft.util.dynamic;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ 
/*    */ public final class Range<T extends Comparable<T>> extends Record {
/*    */   private final T minInclusive;
/*    */   
/*    */   public Range(T minInclusive, T maxInclusive) {
/* 10 */     if (minInclusive.compareTo(maxInclusive) > 0) {
/* 11 */       throw new IllegalArgumentException("min_inclusive must be less than or equal to max_inclusive");
/*    */     }
/* 13 */     this.minInclusive = minInclusive; this.maxInclusive = maxInclusive;
/*    */   }
/*    */   private final T maxInclusive;
/*    */   public static final Codec<Range<Integer>> CODEC = createCodec((Codec<Integer>)Codec.INT);
/*    */   
/*    */   public Range(T value) {
/* 19 */     this(value, value);
/*    */   }
/*    */   
/*    */   public static <T extends Comparable<T>> Codec<Range<T>> createCodec(Codec<T> elementCodec) {
/* 23 */     return Codecs.createCodecForPairObject(elementCodec, "min_inclusive", "max_inclusive", Range::validate, Range::minInclusive, Range::maxInclusive);
/*    */   }
/*    */   
/*    */   public static <T extends Comparable<T>> Codec<Range<T>> createRangedCodec(Codec<T> codec, T minInclusive, T maxInclusive) {
/* 27 */     return createCodec(codec).validate(range -> (range.minInclusive().compareTo(comparable) < 0) ? DataResult.error(()) : ((range.maxInclusive().compareTo(comparable2) > 0) ? DataResult.error(()) : DataResult.success(range)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T extends Comparable<T>> DataResult<Range<T>> validate(T minInclusive, T maxInclusive) {
/* 42 */     if (minInclusive.compareTo(maxInclusive) <= 0)
/* 43 */       return DataResult.success(new Range<>(minInclusive, maxInclusive)); 
/* 44 */     return DataResult.error(() -> "min_inclusive must be less than or equal to max_inclusive");
/*    */   }
/*    */   
/*    */   public boolean contains(T value) {
/* 48 */     return (value.compareTo(this.minInclusive) >= 0 && value.compareTo(this.maxInclusive) <= 0);
/*    */   }
/*    */   
/*    */   public boolean contains(Range<T> other) {
/* 52 */     return (other.minInclusive().compareTo(this.minInclusive) >= 0 && other.maxInclusive.compareTo(this.maxInclusive) <= 0);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return "[" + String.valueOf(this.minInclusive) + ", " + String.valueOf(this.maxInclusive) + "]";
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/dynamic/Range;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/dynamic/Range;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/dynamic/Range<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/dynamic/Range;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/dynamic/Range;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/dynamic/Range<TT;>;
/*    */   }
/*    */   
/*    */   public T minInclusive() {
/*    */     return this.minInclusive;
/*    */   }
/*    */   
/*    */   public T maxInclusive() {
/*    */     return this.maxInclusive;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\Range.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */