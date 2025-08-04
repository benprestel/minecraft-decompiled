/*     */ package net.minecraft.predicate;
/*     */ 
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class IntRange
/*     */   extends Record
/*     */   implements NumberRange<Integer>
/*     */ {
/*     */   private final Optional<Integer> min;
/*     */   private final Optional<Integer> max;
/*     */   private final Optional<Long> minSquared;
/*     */   private final Optional<Long> maxSquared;
/*     */   public static final IntRange ANY = new IntRange(Optional.empty(), Optional.empty());
/*     */   public static final Codec<IntRange> CODEC = NumberRange.createCodec((Codec<Number>)Codec.INT, IntRange::new);
/*     */   public static final PacketCodec<ByteBuf, IntRange> PACKET_CODEC = NumberRange.createPacketCodec(PacketCodecs.INTEGER, IntRange::new);
/*     */   
/*     */   private IntRange(Optional<Integer> min, Optional<Integer> max) {
/* 216 */     this(min, max, min.map(i -> Long.valueOf(i.longValue() * i.longValue())), square(max));
/*     */   }
/*     */   
/*     */   private static IntRange parse(StringReader reader, Optional<Integer> min, Optional<Integer> max) throws CommandSyntaxException {
/* 220 */     if (min.isPresent() && max.isPresent() && ((Integer)min.get()).intValue() > ((Integer)max.get()).intValue()) {
/* 221 */       throw EXCEPTION_SWAPPED.createWithContext(reader);
/*     */     }
/* 223 */     return new IntRange(min, max);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<Long> square(Optional<Integer> value) {
/* 228 */     return value.map(i -> Long.valueOf(i.longValue() * i.longValue()));
/*     */   }
/*     */   
/*     */   public static IntRange exactly(int value) {
/* 232 */     return new IntRange(Optional.of(Integer.valueOf(value)), Optional.of(Integer.valueOf(value)));
/*     */   }
/*     */   
/*     */   public static IntRange between(int min, int max) {
/* 236 */     return new IntRange(Optional.of(Integer.valueOf(min)), Optional.of(Integer.valueOf(max)));
/*     */   }
/*     */   
/*     */   public static IntRange atLeast(int value) {
/* 240 */     return new IntRange(Optional.of(Integer.valueOf(value)), Optional.empty());
/*     */   }
/*     */   
/*     */   public static IntRange atMost(int value) {
/* 244 */     return new IntRange(Optional.empty(), Optional.of(Integer.valueOf(value)));
/*     */   }
/*     */   
/*     */   public boolean test(int value) {
/* 248 */     return (this.min.isPresent() && ((Integer)this.min.get()).intValue() > value) ? false : ((this.max.isEmpty() || ((Integer)this.max.get()).intValue() >= value));
/*     */   }
/*     */   
/*     */   public boolean testSqrt(long value) {
/* 252 */     return (this.minSquared.isPresent() && ((Long)this.minSquared.get()).longValue() > value) ? false : ((this.maxSquared.isEmpty() || ((Long)this.maxSquared.get()).longValue() >= value));
/*     */   }
/*     */   
/*     */   public static IntRange parse(StringReader reader) throws CommandSyntaxException {
/* 256 */     return fromStringReader(reader, value -> value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static IntRange fromStringReader(StringReader reader, Function<Integer, Integer> converter) throws CommandSyntaxException {
/* 261 */     Objects.requireNonNull(CommandSyntaxException.BUILT_IN_EXCEPTIONS); return NumberRange.<Integer, IntRange>parse(reader, IntRange::parse, Integer::parseInt, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidInt, converter);
/*     */   }
/*     */   
/*     */   public IntRange(Optional<Integer> optional, Optional<Integer> optional2, Optional<Long> optional3, Optional<Long> optional4) {
/*     */     this.min = optional;
/*     */     this.max = optional2;
/*     */     this.minSquared = optional3;
/*     */     this.maxSquared = optional4;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/NumberRange$IntRange;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/NumberRange$IntRange;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/NumberRange$IntRange;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Optional<Integer> min() {
/*     */     return this.min;
/*     */   }
/*     */   
/*     */   public Optional<Integer> max() {
/*     */     return this.max;
/*     */   }
/*     */   
/*     */   public Optional<Long> minSquared() {
/*     */     return this.minSquared;
/*     */   }
/*     */   
/*     */   public Optional<Long> maxSquared() {
/*     */     return this.maxSquared;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NumberRange$IntRange.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */