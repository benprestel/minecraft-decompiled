/*    */ package net.minecraft.predicate.collection;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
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
/*    */ public final class Single<T, P extends Predicate<T>>
/*    */   extends Record
/*    */   implements CollectionContainsPredicate<T, P>
/*    */ {
/*    */   private final P test;
/*    */   
/*    */   public Single(P predicate) {
/*    */     this.test = predicate;
/*    */   }
/*    */   
/*    */   public boolean test(Iterable<T> iterable) {
/* 61 */     for (T object : iterable) {
/* 62 */       if (this.test.test(object)) {
/* 63 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 67 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<P> getPredicates() {
/* 72 */     return List.of(this.test);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionContainsPredicate$Single<TT;TP;>;
/*    */   }
/*    */   
/*    */   public P test() {
/*    */     return this.test;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionContainsPredicate$Single.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */