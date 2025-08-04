/*    */ package net.minecraft.predicate.collection;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ 
/*    */ public interface CollectionContainsPredicate<T, P extends Predicate<T>> extends Predicate<Iterable<T>> {
/*    */   List<P> getPredicates();
/*    */   
/*    */   static <T, P extends Predicate<T>> Codec<CollectionContainsPredicate<T, P>> createCodec(Codec<P> predicateCodec) {
/* 12 */     return predicateCodec.listOf().xmap(CollectionContainsPredicate::create, CollectionContainsPredicate::getPredicates);
/*    */   }
/*    */   
/*    */   @SafeVarargs
/*    */   static <T, P extends Predicate<T>> CollectionContainsPredicate<T, P> create(P... predicates) {
/* 17 */     return create(List.of(predicates));
/*    */   }
/*    */   
/*    */   static <T, P extends Predicate<T>> CollectionContainsPredicate<T, P> create(List<P> predicates) {
/* 21 */     switch (predicates.size()) { case 0: case 1:  }  return 
/*    */ 
/*    */       
/* 24 */       new Multiple<>(predicates);
/*    */   }
/*    */   
/*    */   public static class Empty<T, P extends Predicate<T>>
/*    */     implements CollectionContainsPredicate<T, P> {
/*    */     public boolean test(Iterable<T> iterable) {
/* 30 */       return true;
/*    */     }
/*    */ 
/*    */     
/*    */     public List<P> getPredicates() {
/* 35 */       return List.of();
/*    */     } }
/*    */   
/*    */   public static final class Multiple<T, P extends Predicate<T>> extends Record implements CollectionContainsPredicate<T, P> { private final List<P> tests;
/*    */     
/*    */     public boolean test(Iterable<T> iterable) {
/* 41 */       List<Predicate<T>> list = new ArrayList<>(this.tests);
/*    */       
/* 43 */       for (T object : iterable) {
/* 44 */         list.removeIf(predicate -> predicate.test(object));
/* 45 */         if (list.isEmpty()) {
/* 46 */           return true;
/*    */         }
/*    */       } 
/*    */       
/* 50 */       return false;
/*    */     }
/*    */     
/*    */     public Multiple(List<P> list) {
/*    */       this.tests = list;
/*    */     }
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Multiple<TT;TP;>;
/*    */     }
/*    */     
/*    */     public List<P> tests() {
/*    */       return this.tests;
/*    */     }
/*    */     
/* 72 */     public List<P> getPredicates() { return this.tests; } } public static final class Single<T, P extends Predicate<T>> extends Record implements CollectionContainsPredicate<T, P> { public List<P> getPredicates() { return List.of(this.test); }
/*    */ 
/*    */     
/*    */     private final P test;
/*    */     
/*    */     public Single(P predicate) {
/*    */       this.test = predicate;
/*    */     }
/*    */     
/*    */     public boolean test(Iterable<T> iterable) {
/*    */       for (T object : iterable) {
/*    */         if (this.test.test(object))
/*    */           return true; 
/*    */       } 
/*    */       return false;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public P test() {
/*    */       return this.test;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionContainsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */