/*     */ package net.minecraft.util.dynamic;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Encoder;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.RecordBuilder;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ForwardingRecordBuilder
/*     */   implements RecordBuilder<T>
/*     */ {
/*     */   private final RecordBuilder<T> delegate;
/*     */   
/*     */   protected ForwardingRecordBuilder(ForwardingDynamicOps forwardingDynamicOps, RecordBuilder<T> delegate) {
/* 295 */     this.delegate = delegate;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicOps<T> ops() {
/* 300 */     return this.field_58073;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> add(T key, T value) {
/* 305 */     this.delegate.add(key, value);
/* 306 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> add(T key, DataResult<T> value) {
/* 311 */     this.delegate.add(key, value);
/* 312 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> add(DataResult<T> key, DataResult<T> value) {
/* 317 */     this.delegate.add(key, value);
/* 318 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> add(String key, T value) {
/* 323 */     this.delegate.add(key, value);
/* 324 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> add(String key, DataResult<T> value) {
/* 329 */     this.delegate.add(key, value);
/* 330 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public <E> RecordBuilder<T> add(String key, E value, Encoder<E> encoder) {
/* 335 */     return this.delegate.add(key, encoder.encodeStart(ops(), value));
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> withErrorsFrom(DataResult<?> result) {
/* 340 */     this.delegate.withErrorsFrom(result);
/* 341 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> setLifecycle(Lifecycle lifecycle) {
/* 346 */     this.delegate.setLifecycle(lifecycle);
/* 347 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecordBuilder<T> mapError(UnaryOperator<String> onError) {
/* 352 */     this.delegate.mapError(onError);
/* 353 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> build(T prefix) {
/* 358 */     return this.delegate.build(prefix);
/*     */   }
/*     */ 
/*     */   
/*     */   public DataResult<T> build(DataResult<T> prefix) {
/* 363 */     return this.delegate.build(prefix);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\ForwardingDynamicOps$ForwardingRecordBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */