/*    */ package net.minecraft.datafixer;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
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
/*    */   null(DataFixTypes dataFixTypes, Codec codec, int i, DataFixer dataFixer) {}
/*    */   
/*    */   public <T> DataResult<T> encode(A input, DynamicOps<T> ops, T prefix) {
/* 53 */     return this.field_46087.encode(input, ops, prefix).flatMap(encoded -> dynamicOps.mergeToMap(encoded, dynamicOps.createString("DataVersion"), dynamicOps.createInt(DataFixTypes.getSaveVersionId())));
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> ops, T input) {
/* 58 */     Objects.requireNonNull(ops); int i = ((Integer)ops.get(input, "DataVersion").flatMap(ops::getNumberValue).map(Number::intValue).result().orElse(Integer.valueOf(this.field_46088))).intValue();
/* 59 */     Dynamic<T> dynamic = new Dynamic(ops, ops.remove(input, "DataVersion"));
/* 60 */     Dynamic<T> dynamic2 = this.field_46090.update(this.field_46089, dynamic, i);
/* 61 */     return this.field_46087.decode(dynamic2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\DataFixTypes$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */