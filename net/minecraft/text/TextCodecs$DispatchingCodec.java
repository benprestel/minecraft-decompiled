/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.RecordBuilder;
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
/*     */ class DispatchingCodec<T>
/*     */   extends MapCodec<T>
/*     */ {
/*     */   private final String dispatchingKey;
/*     */   private final MapCodec<T> withKeyCodec;
/*     */   private final MapCodec<T> withoutKeyCodec;
/*     */   
/*     */   public DispatchingCodec(String dispatchingKey, MapCodec<T> withKeyCodec, MapCodec<T> withoutKeyCodec) {
/* 115 */     this.dispatchingKey = dispatchingKey;
/* 116 */     this.withKeyCodec = withKeyCodec;
/* 117 */     this.withoutKeyCodec = withoutKeyCodec;
/*     */   }
/*     */ 
/*     */   
/*     */   public <O> DataResult<T> decode(DynamicOps<O> ops, MapLike<O> input) {
/* 122 */     return (input.get(this.dispatchingKey) != null) ? this.withKeyCodec.decode(ops, input) : this.withoutKeyCodec.decode(ops, input);
/*     */   }
/*     */ 
/*     */   
/*     */   public <O> RecordBuilder<O> encode(T input, DynamicOps<O> ops, RecordBuilder<O> prefix) {
/* 127 */     return this.withoutKeyCodec.encode(input, ops, prefix);
/*     */   }
/*     */ 
/*     */   
/*     */   public <T1> Stream<T1> keys(DynamicOps<T1> ops) {
/* 132 */     return Stream.<T1>concat(this.withKeyCodec.keys(ops), this.withoutKeyCodec.keys(ops)).distinct();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextCodecs$DispatchingCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */