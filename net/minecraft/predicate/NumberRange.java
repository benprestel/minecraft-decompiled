/*     */ package net.minecraft.predicate;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public interface NumberRange<T extends Number> {
/*     */   public static final SimpleCommandExceptionType EXCEPTION_EMPTY = new SimpleCommandExceptionType((Message)Text.translatable("argument.range.empty"));
/*     */   public static final SimpleCommandExceptionType EXCEPTION_SWAPPED = new SimpleCommandExceptionType((Message)Text.translatable("argument.range.swapped"));
/*     */   
/*     */   default boolean isDummy() {
/*  27 */     return (min().isEmpty() && max().isEmpty());
/*     */   }
/*     */   
/*     */   default Optional<T> getConstantValue() {
/*  31 */     Optional<T> optional = min();
/*  32 */     Optional<T> optional2 = max();
/*  33 */     return optional.equals(optional2) ? optional : Optional.<T>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   static <T extends Number, R extends NumberRange<T>> Codec<R> createCodec(Codec<T> valueCodec, Factory<T, R> rangeFactory) {
/*  38 */     Codec<R> codec = RecordCodecBuilder.create(instance -> {
/*     */           Objects.requireNonNull(factory); return instance.group((App)codec.optionalFieldOf("min").forGetter(NumberRange::min), (App)codec.optionalFieldOf("max").forGetter(NumberRange::max)).apply((Applicative)instance, factory::create);
/*     */         });
/*  41 */     return Codec.either(codec, valueCodec).xmap(either -> (NumberRange)either.map((), ()), range -> {
/*     */           Optional<T> optional = range.getConstantValue();
/*     */           return optional.isPresent() ? Either.right((Number)optional.get()) : Either.left(range);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <B extends ByteBuf, T extends Number, R extends NumberRange<T>> PacketCodec<B, R> createPacketCodec(PacketCodec<B, T> valuePacketCodec, Factory<T, R> rangeFactory) {
/*  51 */     return new PacketCodec<B, R>(valuePacketCodec, rangeFactory) {
/*     */         private static final int field_56292 = 1;
/*     */         public static final int field_56289 = 2;
/*     */         
/*     */         public R decode(B byteBuf) {
/*  56 */           byte b = byteBuf.readByte();
/*  57 */           Optional<T> optional = ((b & 0x1) != 0) ? Optional.<T>of((T)this.field_56290.decode(byteBuf)) : Optional.<T>empty();
/*  58 */           Optional<T> optional2 = ((b & 0x2) != 0) ? Optional.<T>of((T)this.field_56290.decode(byteBuf)) : Optional.<T>empty();
/*  59 */           return (R)this.field_56291.create(optional, optional2);
/*     */         }
/*     */         
/*     */         public void encode(B byteBuf, R numberRange) {
/*  63 */           Optional<T> optional = numberRange.min();
/*  64 */           Optional<T> optional2 = numberRange.max();
/*  65 */           byteBuf.writeByte((optional.isPresent() ? 1 : 0) | (optional2.isPresent() ? 2 : 0));
/*  66 */           optional.ifPresent(number -> packetCodec.encode(byteBuf, number));
/*  67 */           optional2.ifPresent(number -> packetCodec.encode(byteBuf, number));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Factory<T extends Number, R extends NumberRange<T>>
/*     */   {
/*     */     R create(Optional<T> param1Optional1, Optional<T> param1Optional2);
/*     */   }
/*     */   
/*     */   static <T extends Number, R extends NumberRange<T>> R parse(StringReader commandReader, CommandFactory<T, R> commandFactory, Function<String, T> converter, Supplier<DynamicCommandExceptionType> exceptionTypeSupplier, Function<T, T> mapper) throws CommandSyntaxException {
/*  79 */     if (!commandReader.canRead()) {
/*  80 */       throw EXCEPTION_EMPTY.createWithContext(commandReader);
/*     */     }
/*  82 */     int i = commandReader.getCursor();
/*     */     
/*     */     try {
/*  85 */       Optional<T> optional2, optional = fromStringReader(commandReader, converter, exceptionTypeSupplier).map(mapper);
/*     */       
/*  87 */       if (commandReader.canRead(2) && commandReader.peek() == '.' && commandReader.peek(1) == '.') {
/*  88 */         commandReader.skip();
/*  89 */         commandReader.skip();
/*  90 */         optional2 = fromStringReader(commandReader, converter, exceptionTypeSupplier).map(mapper);
/*  91 */         if (optional.isEmpty() && optional2.isEmpty()) {
/*  92 */           throw EXCEPTION_EMPTY.createWithContext(commandReader);
/*     */         }
/*     */       } else {
/*  95 */         optional2 = optional;
/*     */       } 
/*     */       
/*  98 */       if (optional.isEmpty() && optional2.isEmpty()) {
/*  99 */         throw EXCEPTION_EMPTY.createWithContext(commandReader);
/*     */       }
/* 101 */       return commandFactory.create(commandReader, optional, optional2);
/*     */     }
/* 103 */     catch (CommandSyntaxException commandSyntaxException) {
/* 104 */       commandReader.setCursor(i);
/* 105 */       throw new CommandSyntaxException(commandSyntaxException.getType(), commandSyntaxException.getRawMessage(), commandSyntaxException.getInput(), i);
/*     */     } 
/*     */   }
/*     */   Optional<T> min();
/*     */   Optional<T> max();
/*     */   @FunctionalInterface
/*     */   public static interface CommandFactory<T extends Number, R extends NumberRange<T>> {
/*     */     R create(StringReader param1StringReader, Optional<T> param1Optional1, Optional<T> param1Optional2) throws CommandSyntaxException; }
/* 113 */   private static <T extends Number> Optional<T> fromStringReader(StringReader reader, Function<String, T> converter, Supplier<DynamicCommandExceptionType> exceptionTypeSupplier) throws CommandSyntaxException { int i = reader.getCursor();
/*     */     
/* 115 */     while (reader.canRead() && isNextCharValid(reader)) {
/* 116 */       reader.skip();
/*     */     }
/*     */     
/* 119 */     String string = reader.getString().substring(i, reader.getCursor());
/* 120 */     if (string.isEmpty()) {
/* 121 */       return Optional.empty();
/*     */     }
/*     */     
/* 124 */     try { return Optional.of(converter.apply(string)); }
/* 125 */     catch (NumberFormatException numberFormatException)
/* 126 */     { throw ((DynamicCommandExceptionType)exceptionTypeSupplier.get()).createWithContext(reader, string); }  }
/*     */   public static final class DoubleRange extends Record implements NumberRange<Double> {
/*     */     private final Optional<Double> min;
/*     */     private final Optional<Double> max;
/*     */     private final Optional<Double> squaredMin;
/*     */     private final Optional<Double> squaredMax;
/*     */     public static final DoubleRange ANY = new DoubleRange(Optional.empty(), Optional.empty()); public static final Codec<DoubleRange> CODEC = NumberRange.createCodec((Codec<Number>)Codec.DOUBLE, DoubleRange::new); public static final PacketCodec<ByteBuf, DoubleRange> PACKET_CODEC = NumberRange.createPacketCodec(PacketCodecs.DOUBLE, DoubleRange::new); private DoubleRange(Optional<Double> min, Optional<Double> max) { this(min, max, square(min), square(max)); } private static DoubleRange create(StringReader reader, Optional<Double> min, Optional<Double> max) throws CommandSyntaxException { if (min.isPresent() && max.isPresent() && ((Double)min.get()).doubleValue() > ((Double)max.get()).doubleValue()) throw EXCEPTION_SWAPPED.createWithContext(reader);  return new DoubleRange(min, max); } private static Optional<Double> square(Optional<Double> value) { return value.map(d -> Double.valueOf(d.doubleValue() * d.doubleValue())); } public static DoubleRange exactly(double value) { return new DoubleRange(Optional.of(Double.valueOf(value)), Optional.of(Double.valueOf(value))); } public static DoubleRange between(double min, double max) { return new DoubleRange(Optional.of(Double.valueOf(min)), Optional.of(Double.valueOf(max))); } public static DoubleRange atLeast(double value) { return new DoubleRange(Optional.of(Double.valueOf(value)), Optional.empty()); } public static DoubleRange atMost(double value) { return new DoubleRange(Optional.empty(), Optional.of(Double.valueOf(value))); } public boolean test(double value) { return (this.min.isPresent() && ((Double)this.min.get()).doubleValue() > value) ? false : ((this.max.isEmpty() || ((Double)this.max.get()).doubleValue() >= value)); } public boolean testSqrt(double value) { return (this.squaredMin.isPresent() && ((Double)this.squaredMin.get()).doubleValue() > value) ? false : ((this.squaredMax.isEmpty() || ((Double)this.squaredMax.get()).doubleValue() >= value)); } public static DoubleRange parse(StringReader reader) throws CommandSyntaxException { return parse(reader, value -> value); } public static DoubleRange parse(StringReader reader, Function<Double, Double> mapper) throws CommandSyntaxException { Objects.requireNonNull(CommandSyntaxException.BUILT_IN_EXCEPTIONS); return NumberRange.<Double, DoubleRange>parse(reader, DoubleRange::create, Double::parseDouble, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidDouble, mapper); } public DoubleRange(Optional<Double> optional, Optional<Double> optional2, Optional<Double> optional3, Optional<Double> optional4) { this.min = optional; this.max = optional2; this.squaredMin = optional3; this.squaredMax = optional4; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/NumberRange$DoubleRange;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/NumberRange$DoubleRange;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/NumberRange$DoubleRange;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/NumberRange$DoubleRange;
/* 132 */       //   0	8	1	object	Ljava/lang/Object; } public Optional<Double> min() { return this.min; } public Optional<Double> max() { return this.max; } public Optional<Double> squaredMin() { return this.squaredMin; } public Optional<Double> squaredMax() { return this.squaredMax; } } private static boolean isNextCharValid(StringReader reader) { char c = reader.peek();
/* 133 */     if ((c >= '0' && c <= '9') || c == '-')
/*     */     {
/*     */       
/* 136 */       return true;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     if (c == '.') {
/*     */       return (!reader.canRead(2) || reader.peek(1) != '.');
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 261 */     return false; } public static final class IntRange extends Record implements NumberRange<Integer> { public static IntRange fromStringReader(StringReader reader, Function<Integer, Integer> converter) throws CommandSyntaxException { Objects.requireNonNull(CommandSyntaxException.BUILT_IN_EXCEPTIONS); return NumberRange.<Integer, IntRange>parse(reader, IntRange::parse, Integer::parseInt, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidInt, converter); }
/*     */ 
/*     */     
/*     */     private final Optional<Integer> min;
/*     */     private final Optional<Integer> max;
/*     */     private final Optional<Long> minSquared;
/*     */     private final Optional<Long> maxSquared;
/*     */     public static final IntRange ANY = new IntRange(Optional.empty(), Optional.empty());
/*     */     public static final Codec<IntRange> CODEC = NumberRange.createCodec((Codec<Number>)Codec.INT, IntRange::new);
/*     */     public static final PacketCodec<ByteBuf, IntRange> PACKET_CODEC = NumberRange.createPacketCodec(PacketCodecs.INTEGER, IntRange::new);
/*     */     
/*     */     private IntRange(Optional<Integer> min, Optional<Integer> max) {
/*     */       this(min, max, min.map(i -> Long.valueOf(i.longValue() * i.longValue())), square(max));
/*     */     }
/*     */     
/*     */     private static IntRange parse(StringReader reader, Optional<Integer> min, Optional<Integer> max) throws CommandSyntaxException {
/*     */       if (min.isPresent() && max.isPresent() && ((Integer)min.get()).intValue() > ((Integer)max.get()).intValue())
/*     */         throw EXCEPTION_SWAPPED.createWithContext(reader); 
/*     */       return new IntRange(min, max);
/*     */     }
/*     */     
/*     */     private static Optional<Long> square(Optional<Integer> value) {
/*     */       return value.map(i -> Long.valueOf(i.longValue() * i.longValue()));
/*     */     }
/*     */     
/*     */     public static IntRange exactly(int value) {
/*     */       return new IntRange(Optional.of(Integer.valueOf(value)), Optional.of(Integer.valueOf(value)));
/*     */     }
/*     */     
/*     */     public static IntRange between(int min, int max) {
/*     */       return new IntRange(Optional.of(Integer.valueOf(min)), Optional.of(Integer.valueOf(max)));
/*     */     }
/*     */     
/*     */     public static IntRange atLeast(int value) {
/*     */       return new IntRange(Optional.of(Integer.valueOf(value)), Optional.empty());
/*     */     }
/*     */     
/*     */     public static IntRange atMost(int value) {
/*     */       return new IntRange(Optional.empty(), Optional.of(Integer.valueOf(value)));
/*     */     }
/*     */     
/*     */     public boolean test(int value) {
/*     */       return (this.min.isPresent() && ((Integer)this.min.get()).intValue() > value) ? false : ((this.max.isEmpty() || ((Integer)this.max.get()).intValue() >= value));
/*     */     }
/*     */     
/*     */     public boolean testSqrt(long value) {
/*     */       return (this.minSquared.isPresent() && ((Long)this.minSquared.get()).longValue() > value) ? false : ((this.maxSquared.isEmpty() || ((Long)this.maxSquared.get()).longValue() >= value));
/*     */     }
/*     */     
/*     */     public static IntRange parse(StringReader reader) throws CommandSyntaxException {
/*     */       return fromStringReader(reader, value -> value);
/*     */     }
/*     */     
/*     */     public IntRange(Optional<Integer> optional, Optional<Integer> optional2, Optional<Long> optional3, Optional<Long> optional4) {
/*     */       this.min = optional;
/*     */       this.max = optional2;
/*     */       this.minSquared = optional3;
/*     */       this.maxSquared = optional4;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/NumberRange$IntRange;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/NumberRange$IntRange;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/NumberRange$IntRange;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/NumberRange$IntRange;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Optional<Integer> min() {
/*     */       return this.min;
/*     */     }
/*     */     
/*     */     public Optional<Integer> max() {
/*     */       return this.max;
/*     */     }
/*     */     
/*     */     public Optional<Long> minSquared() {
/*     */       return this.minSquared;
/*     */     }
/*     */     
/*     */     public Optional<Long> maxSquared() {
/*     */       return this.maxSquared;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NumberRange.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */