/*    */ package net.minecraft.util.collection;
/*    */ 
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Entry<T>
/*    */ {
/*    */   final T data;
/*    */   final int weight;
/*    */   private double shuffledOrder;
/*    */   
/*    */   Entry(T data, int weight) {
/* 61 */     this.weight = weight;
/* 62 */     this.data = data;
/*    */   }
/*    */   
/*    */   private double getShuffledOrder() {
/* 66 */     return this.shuffledOrder;
/*    */   }
/*    */   
/*    */   void setShuffledOrder(float random) {
/* 70 */     this.shuffledOrder = -Math.pow(random, (1.0F / this.weight));
/*    */   }
/*    */   
/*    */   public T getElement() {
/* 74 */     return this.data;
/*    */   }
/*    */   
/*    */   public int getWeight() {
/* 78 */     return this.weight;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 82 */     return "" + this.weight + ":" + this.weight;
/*    */   }
/*    */   
/*    */   public static <E> Codec<Entry<E>> createCodec(Codec<E> codec) {
/* 86 */     return new Codec<Entry<E>>(codec)
/*    */       {
/*    */         public <T> DataResult<Pair<WeightedList.Entry<E>, T>> decode(DynamicOps<T> ops, T data) {
/* 89 */           Dynamic<T> dynamic = new Dynamic(ops, data);
/*    */           
/* 91 */           Objects.requireNonNull(this.field_30174); return dynamic.get("data").flatMap(this.field_30174::parse)
/* 92 */             .map(data -> new WeightedList.Entry(data, dynamic.get("weight").asInt(1)))
/* 93 */             .map(entry -> Pair.of(entry, dynamicOps.empty()));
/*    */         }
/*    */         
/*    */         public <T> DataResult<T> encode(WeightedList.Entry<E> entry, DynamicOps<T> dynamicOps, T object) {
/* 97 */           return dynamicOps.mapBuilder().add("weight", dynamicOps.createInt(entry.weight)).add("data", this.field_30174.encodeStart(dynamicOps, entry.data)).build(object);
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\WeightedList$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */