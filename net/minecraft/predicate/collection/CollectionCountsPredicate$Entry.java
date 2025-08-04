/*    */ package net.minecraft.predicate.collection;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.predicate.NumberRange;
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
/*    */ public final class Entry<T, P extends Predicate<T>>
/*    */   extends Record
/*    */ {
/*    */   private final P test;
/*    */   private final NumberRange.IntRange count;
/*    */   
/*    */   public static <T, P extends Predicate<T>> Codec<Entry<T, P>> createCodec(Codec<P> predicateCodec) {
/* 45 */     return RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("test").forGetter(Entry::test), (App)NumberRange.IntRange.CODEC.fieldOf("count").forGetter(Entry::count)).apply((Applicative)instance, Entry::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(Iterable<T> collection) {
/* 54 */     int i = 0;
/*    */     
/* 56 */     for (T object : collection) {
/* 57 */       if (this.test.test(object)) {
/* 58 */         i++;
/*    */       }
/*    */     } 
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
/* 90 */     return this.count.test(i);
/*    */   }
/*    */   
/*    */   public Entry(P predicate, NumberRange.IntRange intRange) {
/*    */     this.test = predicate;
/*    */     this.count = intRange;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>;
/*    */   }
/*    */   
/*    */   public P test() {
/*    */     return this.test;
/*    */   }
/*    */   
/*    */   public NumberRange.IntRange count() {
/*    */     return this.count;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionCountsPredicate$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */