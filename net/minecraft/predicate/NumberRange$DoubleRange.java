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
/*     */ public final class DoubleRange
/*     */   extends Record
/*     */   implements NumberRange<Double>
/*     */ {
/*     */   private final Optional<Double> min;
/*     */   private final Optional<Double> max;
/*     */   private final Optional<Double> squaredMin;
/*     */   private final Optional<Double> squaredMax;
/*     */   public static final DoubleRange ANY = new DoubleRange(Optional.empty(), Optional.empty());
/*     */   public static final Codec<DoubleRange> CODEC = NumberRange.createCodec((Codec<Number>)Codec.DOUBLE, DoubleRange::new);
/*     */   public static final PacketCodec<ByteBuf, DoubleRange> PACKET_CODEC = NumberRange.createPacketCodec(PacketCodecs.DOUBLE, DoubleRange::new);
/*     */   
/*     */   private DoubleRange(Optional<Double> min, Optional<Double> max) {
/* 153 */     this(min, max, square(min), square(max));
/*     */   }
/*     */   
/*     */   private static DoubleRange create(StringReader reader, Optional<Double> min, Optional<Double> max) throws CommandSyntaxException {
/* 157 */     if (min.isPresent() && max.isPresent() && ((Double)min.get()).doubleValue() > ((Double)max.get()).doubleValue()) {
/* 158 */       throw EXCEPTION_SWAPPED.createWithContext(reader);
/*     */     }
/* 160 */     return new DoubleRange(min, max);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<Double> square(Optional<Double> value) {
/* 165 */     return value.map(d -> Double.valueOf(d.doubleValue() * d.doubleValue()));
/*     */   }
/*     */   
/*     */   public static DoubleRange exactly(double value) {
/* 169 */     return new DoubleRange(Optional.of(Double.valueOf(value)), Optional.of(Double.valueOf(value)));
/*     */   }
/*     */   
/*     */   public static DoubleRange between(double min, double max) {
/* 173 */     return new DoubleRange(Optional.of(Double.valueOf(min)), Optional.of(Double.valueOf(max)));
/*     */   }
/*     */   
/*     */   public static DoubleRange atLeast(double value) {
/* 177 */     return new DoubleRange(Optional.of(Double.valueOf(value)), Optional.empty());
/*     */   }
/*     */   
/*     */   public static DoubleRange atMost(double value) {
/* 181 */     return new DoubleRange(Optional.empty(), Optional.of(Double.valueOf(value)));
/*     */   }
/*     */   
/*     */   public boolean test(double value) {
/* 185 */     return (this.min.isPresent() && ((Double)this.min.get()).doubleValue() > value) ? false : ((this.max.isEmpty() || ((Double)this.max.get()).doubleValue() >= value));
/*     */   }
/*     */   
/*     */   public boolean testSqrt(double value) {
/* 189 */     return (this.squaredMin.isPresent() && ((Double)this.squaredMin.get()).doubleValue() > value) ? false : ((this.squaredMax.isEmpty() || ((Double)this.squaredMax.get()).doubleValue() >= value));
/*     */   }
/*     */   
/*     */   public static DoubleRange parse(StringReader reader) throws CommandSyntaxException {
/* 193 */     return parse(reader, value -> value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DoubleRange parse(StringReader reader, Function<Double, Double> mapper) throws CommandSyntaxException {
/* 198 */     Objects.requireNonNull(CommandSyntaxException.BUILT_IN_EXCEPTIONS); return NumberRange.<Double, DoubleRange>parse(reader, DoubleRange::create, Double::parseDouble, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidDouble, mapper);
/*     */   }
/*     */   
/*     */   public DoubleRange(Optional<Double> optional, Optional<Double> optional2, Optional<Double> optional3, Optional<Double> optional4) {
/*     */     this.min = optional;
/*     */     this.max = optional2;
/*     */     this.squaredMin = optional3;
/*     */     this.squaredMax = optional4;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/NumberRange$DoubleRange;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/NumberRange$DoubleRange;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/NumberRange$DoubleRange;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Optional<Double> min() {
/*     */     return this.min;
/*     */   }
/*     */   
/*     */   public Optional<Double> max() {
/*     */     return this.max;
/*     */   }
/*     */   
/*     */   public Optional<Double> squaredMin() {
/*     */     return this.squaredMin;
/*     */   }
/*     */   
/*     */   public Optional<Double> squaredMax() {
/*     */     return this.squaredMax;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NumberRange$DoubleRange.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */