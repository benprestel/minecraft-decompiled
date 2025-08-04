/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.function.BiFunction;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Future<K, U, V>
/*     */   extends Record
/*     */ {
/*     */   private final BiFunction<K, U, V> operation;
/*     */   private final Object[] keys;
/*     */   private final Object[] values;
/*     */   
/*     */   public Future(BiFunction<K, U, V> function, int size) {
/* 135 */     this(function, new Object[size], new Object[size]);
/*     */   }
/*     */   
/*     */   public void put(int index, K key, U value) {
/* 139 */     this.keys[index] = key;
/* 140 */     this.values[index] = value;
/*     */   } private Future(BiFunction<K, U, V> biFunction, Object[] objects, Object[] objects2) { this.operation = biFunction;
/*     */     this.keys = objects;
/*     */     this.values = objects2; } @Nullable
/*     */   private K getKey(int index) {
/* 145 */     return (K)this.keys[index];
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private V getValue(int index) {
/* 150 */     return (V)this.values[index];
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private U getUValue(int index) {
/* 155 */     return (U)this.values[index];
/*     */   }
/*     */   
/*     */   public void apply(int index) {
/* 159 */     this.values[index] = this.operation.apply(getKey(index), getUValue(index));
/*     */   }
/*     */   
/*     */   public void copy(int index, Map<K, V> futures) {
/* 163 */     V object = getValue(index);
/* 164 */     if (object != null) {
/* 165 */       K object2 = getKey(index);
/* 166 */       futures.put(object2, object);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int keySize() {
/* 171 */     return this.keys.length;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/thread/AsyncHelper$Future;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/thread/AsyncHelper$Future;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/thread/AsyncHelper$Future;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */   }
/*     */   
/*     */   public BiFunction<K, U, V> operation() {
/*     */     return this.operation;
/*     */   }
/*     */   
/*     */   public Object[] keys() {
/*     */     return this.keys;
/*     */   }
/*     */   
/*     */   public Object[] values() {
/*     */     return this.values;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\AsyncHelper$Future.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */