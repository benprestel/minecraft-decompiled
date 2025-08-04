/*    */ package net.minecraft.predicate.collection;
/*    */ 
/*    */ import com.google.common.collect.Iterables;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public final class CollectionPredicate<T, P extends Predicate<T>> extends Record implements Predicate<Iterable<T>> {
/*    */   public static <T, P extends Predicate<T>> Codec<CollectionPredicate<T, P>> createCodec(Codec<P> predicateCodec) {
/* 15 */     return RecordCodecBuilder.create(instance -> instance.group((App)CollectionContainsPredicate.<T, Predicate<T>>createCodec(codec).optionalFieldOf("contains").forGetter(CollectionPredicate::contains), (App)CollectionCountsPredicate.<T, Predicate<T>>createCodec(codec).optionalFieldOf("count").forGetter(CollectionPredicate::counts), (App)NumberRange.IntRange.CODEC.optionalFieldOf("size").forGetter(CollectionPredicate::size)).apply((Applicative)instance, CollectionPredicate::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<CollectionContainsPredicate<T, P>> contains;
/*    */   
/*    */   private final Optional<CollectionCountsPredicate<T, P>> counts;
/*    */   private final Optional<NumberRange.IntRange> size;
/*    */   
/*    */   public boolean test(Iterable<T> iterable) {
/* 25 */     if (this.contains.isPresent() && !((CollectionContainsPredicate)this.contains.get()).test(iterable)) {
/* 26 */       return false;
/*    */     }
/* 28 */     if (this.counts.isPresent() && !((CollectionCountsPredicate)this.counts.get()).test(iterable))
/* 29 */       return false; 
/* 30 */     return !(this.size.isPresent() && !((NumberRange.IntRange)this.size.get()).test(Iterables.size(iterable)));
/*    */   }
/*    */   
/*    */   public CollectionPredicate(Optional<CollectionContainsPredicate<T, P>> optional, Optional<CollectionCountsPredicate<T, P>> optional2, Optional<NumberRange.IntRange> optional3) {
/*    */     this.contains = optional;
/*    */     this.counts = optional2;
/*    */     this.size = optional3;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionPredicate<TT;TP;>;
/*    */   }
/*    */   
/*    */   public Optional<CollectionContainsPredicate<T, P>> contains() {
/*    */     return this.contains;
/*    */   }
/*    */   
/*    */   public Optional<CollectionCountsPredicate<T, P>> counts() {
/*    */     return this.counts;
/*    */   }
/*    */   
/*    */   public Optional<NumberRange.IntRange> size() {
/*    */     return this.size;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */