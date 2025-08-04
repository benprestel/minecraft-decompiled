/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapDecoder;
/*     */ import com.mojang.serialization.MapEncoder;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class FuzzyCodec<T>
/*     */   extends MapCodec<T>
/*     */ {
/*     */   private final List<MapCodec<? extends T>> codecs;
/*     */   private final Function<T, MapEncoder<? extends T>> codecGetter;
/*     */   
/*     */   public FuzzyCodec(List<MapCodec<? extends T>> codecs, Function<T, MapEncoder<? extends T>> codecGetter) {
/* 141 */     this.codecs = codecs;
/* 142 */     this.codecGetter = codecGetter;
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> DataResult<T> decode(DynamicOps<S> ops, MapLike<S> input) {
/* 147 */     for (MapDecoder<? extends T> mapDecoder : this.codecs) {
/* 148 */       DataResult<? extends T> dataResult = mapDecoder.decode(ops, input);
/* 149 */       if (dataResult.result().isPresent()) {
/* 150 */         return (DataResult)dataResult;
/*     */       }
/*     */     } 
/*     */     
/* 154 */     return DataResult.error(() -> "No matching codec found");
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> RecordBuilder<S> encode(T input, DynamicOps<S> ops, RecordBuilder<S> prefix) {
/* 159 */     MapEncoder<T> mapEncoder = (MapEncoder<T>)this.codecGetter.apply(input);
/* 160 */     return mapEncoder.encode(input, ops, prefix);
/*     */   }
/*     */ 
/*     */   
/*     */   public <S> Stream<S> keys(DynamicOps<S> ops) {
/* 165 */     return this.codecs.stream().flatMap(codec -> codec.keys(dynamicOps)).distinct();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 169 */     return "FuzzyCodec[" + String.valueOf(this.codecs) + "]";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextCodecs$FuzzyCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */