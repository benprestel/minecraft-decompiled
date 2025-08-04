/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Encoder;
/*     */ import com.mojang.serialization.ListBuilder;
/*     */ import java.util.function.UnaryOperator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ForwardingListBuilder
/*     */   implements ListBuilder<T>
/*     */ {
/*     */   private final ListBuilder<T> delegate;
/*     */   
/*     */   protected ForwardingListBuilder(ForwardingDynamicOps forwardingDynamicOps, ListBuilder<T> delegate) {
/* 236 */     this.delegate = delegate;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicOps<T> ops() {
/* 241 */     return this.field_58071;
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> build(T prefix) {
/* 246 */     return this.delegate.build(prefix);
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<T> add(T value) {
/* 251 */     this.delegate.add(value);
/* 252 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<T> add(DataResult<T> value) {
/* 257 */     this.delegate.add(value);
/* 258 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public <E> ListBuilder<T> add(E value, Encoder<E> encoder) {
/* 263 */     this.delegate.add(encoder.encodeStart(ops(), value));
/* 264 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public <E> ListBuilder<T> addAll(Iterable<E> values, Encoder<E> encoder) {
/* 269 */     values.forEach(value -> this.delegate.add(encoder.encode(value, ops(), ops().empty())));
/* 270 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<T> withErrorsFrom(DataResult<?> result) {
/* 275 */     this.delegate.withErrorsFrom(result);
/* 276 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ListBuilder<T> mapError(UnaryOperator<String> onError) {
/* 281 */     this.delegate.mapError(onError);
/* 282 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> build(DataResult<T> prefix) {
/* 287 */     return this.delegate.build(prefix);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\ForwardingDynamicOps$ForwardingListBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */