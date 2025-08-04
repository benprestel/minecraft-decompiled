/*    */ package net.minecraft.util.dynamic;
/*    */ 
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements Codec<A>
/*    */ {
/*    */   null(CodecCache codecCache, Codec codec) {}
/*    */   
/*    */   public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> ops, T input) {
/* 27 */     return this.field_51505.decode(ops, input);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> DataResult<T> encode(A value, DynamicOps<T> ops, T prefix) {
/* 32 */     return ((DataResult)this.field_51506.cache.getUnchecked(new CodecCache.Key<>(this.field_51505, value, ops))).map(object -> {
/*    */           if (object instanceof NbtElement) {
/*    */             NbtElement nbtElement = (NbtElement)object;
/*    */             return nbtElement.copy();
/*    */           } 
/*    */           return object;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\CodecCache$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */