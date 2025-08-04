/*    */ package net.minecraft.text;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.server.filter.FilteredMessage;
/*    */ 
/*    */ public final class RawFilteredPair<T> extends Record {
/*    */   private final T raw;
/*    */   
/*    */   public static <T> Codec<RawFilteredPair<T>> createCodec(Codec<T> baseCodec) {
/* 15 */     Codec<RawFilteredPair<T>> codec = RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("raw").forGetter(RawFilteredPair::raw), (App)codec.optionalFieldOf("filtered").forGetter(RawFilteredPair::filtered)).apply((Applicative)instance, RawFilteredPair::new));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 20 */     Codec<RawFilteredPair<T>> codec2 = baseCodec.xmap(RawFilteredPair::of, RawFilteredPair::raw);
/* 21 */     return Codec.withAlternative(codec, codec2);
/*    */   }
/*    */   private final Optional<T> filtered;
/*    */   public static <B extends io.netty.buffer.ByteBuf, T> PacketCodec<B, RawFilteredPair<T>> createPacketCodec(PacketCodec<B, T> basePacketCodec) {
/* 25 */     return PacketCodec.tuple(basePacketCodec, RawFilteredPair::raw, basePacketCodec
/* 26 */         .collect(PacketCodecs::optional), RawFilteredPair::filtered, RawFilteredPair::new);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T> RawFilteredPair<T> of(T raw) {
/* 31 */     return new RawFilteredPair<>(raw, Optional.empty());
/*    */   }
/*    */   
/*    */   public static RawFilteredPair<String> of(FilteredMessage message) {
/* 35 */     return new RawFilteredPair<>(message.raw(), message.isFiltered() ? Optional.<String>of(message.getString()) : Optional.<String>empty());
/*    */   }
/*    */   
/*    */   public T get(boolean shouldFilter) {
/* 39 */     return shouldFilter ? this.filtered.orElse(this.raw) : this.raw;
/*    */   }
/*    */   
/*    */   public <U> RawFilteredPair<U> map(Function<T, U> mapper) {
/* 43 */     return new RawFilteredPair((T)mapper.apply(this.raw), this.filtered.map(mapper));
/*    */   }
/*    */   
/*    */   public <U> Optional<RawFilteredPair<U>> resolve(Function<T, Optional<U>> resolver) {
/* 47 */     Optional<U> optional = resolver.apply(this.raw);
/* 48 */     if (optional.isEmpty())
/* 49 */       return Optional.empty(); 
/* 50 */     if (this.filtered.isPresent()) {
/* 51 */       Optional<U> optional2 = resolver.apply(this.filtered.get());
/* 52 */       return optional2.isEmpty() ? Optional.empty() : Optional.of(new RawFilteredPair((T)optional.get(), optional2));
/*    */     } 
/* 54 */     return Optional.of(new RawFilteredPair((T)optional.get(), Optional.empty()));
/*    */   }
/*    */   
/*    */   public RawFilteredPair(T object, Optional<T> optional) {
/*    */     this.raw = object;
/*    */     this.filtered = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/text/RawFilteredPair;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/RawFilteredPair;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/text/RawFilteredPair<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/RawFilteredPair;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/RawFilteredPair;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/text/RawFilteredPair<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/RawFilteredPair;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/text/RawFilteredPair;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/text/RawFilteredPair<TT;>;
/*    */   }
/*    */   
/*    */   public T raw() {
/*    */     return this.raw;
/*    */   }
/*    */   
/*    */   public Optional<T> filtered() {
/*    */     return this.filtered;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\RawFilteredPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */