/*    */ package net.minecraft.util.dynamic;
/*    */ 
/*    */ import com.google.common.cache.CacheBuilder;
/*    */ import com.google.common.cache.CacheLoader;
/*    */ import com.google.common.cache.LoadingCache;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ 
/*    */ public class CodecCache {
/*    */   final LoadingCache<Key<?, ?>, DataResult<?>> cache;
/*    */   
/*    */   public CodecCache(int size) {
/* 16 */     this.cache = CacheBuilder.newBuilder().maximumSize(size).concurrencyLevel(1).softValues().build(new CacheLoader<Key<?, ?>, DataResult<?>>(this) {
/*    */           public DataResult<?> load(CodecCache.Key<?, ?> key) {
/* 18 */             return key.encode();
/*    */           }
/*    */         });
/*    */   }
/*    */   
/*    */   public <A> Codec<A> wrap(Codec<A> codec) {
/* 24 */     return new Codec<A>(this, codec)
/*    */       {
/*    */         public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> ops, T input) {
/* 27 */           return this.field_51505.decode(ops, input);
/*    */         }
/*    */         
/*    */         public <T> DataResult<T> encode(A value, DynamicOps<T> ops, T prefix)
/*    */         {
/* 32 */           return ((DataResult)this.field_51506.cache.getUnchecked(new CodecCache.Key<>(this.field_51505, value, ops))).map(object -> {
/*    */                 if (object instanceof NbtElement) {
/*    */                   NbtElement nbtElement = (NbtElement)object;
/*    */                   return nbtElement.copy();
/*    */                 } 
/*    */                 return object;
/*    */               }); }
/*    */       };
/*    */   } private static final class Key<A, T> extends Record {
/* 41 */     private final Codec<A> codec; private final A value; public DataResult<T> encode() { return this.codec.encodeStart(this.ops, this.value); }
/*    */     private final DynamicOps<T> ops; Key(Codec<A> codec, A object, DynamicOps<T> dynamicOps) { this.codec = codec;
/*    */       this.value = object;
/*    */       this.ops = dynamicOps; } public boolean equals(Object o) {
/* 45 */       if (this == o) {
/* 46 */         return true;
/*    */       }
/* 48 */       if (o instanceof Key) { Key<?, ?> key = (Key<?, ?>)o; return (this.codec == key.codec && this.value.equals(key.value) && this.ops.equals(key.ops)); }  return false;
/*    */     }
/*    */ 
/*    */     
/*    */     public int hashCode() {
/* 53 */       i = System.identityHashCode(this.codec);
/* 54 */       i = 31 * i + this.value.hashCode();
/* 55 */       return 31 * i + this.ops.hashCode();
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/dynamic/CodecCache$Key;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecCache$Key;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/util/dynamic/CodecCache$Key<TA;TT;>;
/*    */     }
/*    */     
/*    */     public Codec<A> codec() {
/*    */       return this.codec;
/*    */     }
/*    */     
/*    */     public A value() {
/*    */       return this.value;
/*    */     }
/*    */     
/*    */     public DynamicOps<T> ops() {
/*    */       return this.ops;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\CodecCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */