/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface OptionalChunk<T> {
/*     */   static <T> OptionalChunk<T> of(T chunk) {
/*  10 */     return new ActualChunk<>(chunk);
/*     */   }
/*     */   
/*     */   static <T> OptionalChunk<T> of(String error) {
/*  14 */     return of(() -> string);
/*     */   }
/*     */   
/*     */   static <T> OptionalChunk<T> of(Supplier<String> error) {
/*  18 */     return new LoadFailure<>(error);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   static <R> R orElse(OptionalChunk<? extends R> optionalChunk, @Nullable R other) {
/*  28 */     R object = optionalChunk.orElse(null);
/*  29 */     return (object != null) ? object : other;
/*     */   }
/*     */   boolean isPresent();
/*     */   @Nullable
/*     */   T orElse(@Nullable T paramT);
/*     */   @Nullable
/*     */   String getError();
/*     */   OptionalChunk<T> ifPresent(Consumer<T> paramConsumer);
/*     */   <R> OptionalChunk<R> map(Function<T, R> paramFunction);
/*     */   
/*     */   <E extends Throwable> T orElseThrow(Supplier<E> paramSupplier) throws E;
/*     */   
/*     */   public static final class ActualChunk<T> extends Record implements OptionalChunk<T> { private final T value;
/*     */     
/*     */     public boolean isPresent() {
/*  44 */       return true;
/*     */     } public ActualChunk(T object) {
/*     */       this.value = object;
/*     */     }
/*     */     public T orElse(@Nullable T other) {
/*  49 */       return this.value;
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public String getError() {
/*  55 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalChunk<T> ifPresent(Consumer<T> callback) {
/*  60 */       callback.accept(this.value);
/*  61 */       return this;
/*     */     }
/*     */     
/*     */     public <R> OptionalChunk<R> map(Function<T, R> mapper)
/*     */     {
/*  66 */       return new ActualChunk((T)mapper.apply(this.value)); } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/world/OptionalChunk$ActualChunk;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk<TT;>;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/world/OptionalChunk$ActualChunk;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk<TT;>;
/*     */     } public <E extends Throwable> T orElseThrow(Supplier<E> exceptionSupplier) throws E {
/*  71 */       return this.value;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/world/OptionalChunk$ActualChunk;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/server/world/OptionalChunk$ActualChunk<TT;>;
/*     */     } public T value() {
/*     */       return this.value;
/*     */     } }
/*     */   public static final class LoadFailure<T> extends Record implements OptionalChunk<T> { public boolean isPresent() {
/*  78 */       return false;
/*     */     } private final Supplier<String> error; public LoadFailure(Supplier<String> supplier) {
/*     */       this.error = supplier;
/*     */     }
/*     */     @Nullable
/*     */     public T orElse(@Nullable T other) {
/*  84 */       return other;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getError() {
/*  89 */       return this.error.get();
/*     */     }
/*     */ 
/*     */     
/*     */     public OptionalChunk<T> ifPresent(Consumer<T> callback) {
/*  94 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public <R> OptionalChunk<R> map(Function<T, R> mapper) {
/*  99 */       return new LoadFailure(this.error);
/*     */     }
/*     */ 
/*     */     
/*     */     public <E extends Throwable> T orElseThrow(Supplier<E> exceptionSupplier) throws E {
/* 104 */       throw (E)exceptionSupplier.get();
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/world/OptionalChunk$LoadFailure;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/world/OptionalChunk$LoadFailure;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/world/OptionalChunk$LoadFailure;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/server/world/OptionalChunk$LoadFailure<TT;>;
/*     */     }
/*     */     
/*     */     public Supplier<String> error() {
/*     */       return this.error;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\OptionalChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */