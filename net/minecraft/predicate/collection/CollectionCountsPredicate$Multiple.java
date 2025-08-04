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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Multiple<T, P extends Predicate<T>>
/*    */   extends Record
/*    */   implements CollectionCountsPredicate<T, P>
/*    */ {
/*    */   private final List<CollectionCountsPredicate.Entry<T, P>> entries;
/*    */   
/*    */   public Multiple(List<CollectionCountsPredicate.Entry<T, P>> list) {
/*    */     this.entries = list;
/*    */   }
/*    */   
/*    */   public boolean test(Iterable<T> iterable) {
/* 68 */     for (CollectionCountsPredicate.Entry<T, P> entry : this.entries) {
/* 69 */       if (!entry.test(iterable)) {
/* 70 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 74 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<CollectionCountsPredicate.Entry<T, P>> getEntries() {
/* 79 */     return this.entries;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>;
/*    */   }
/*    */   
/*    */   public List<CollectionCountsPredicate.Entry<T, P>> entries() {
/*    */     return this.entries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionCountsPredicate$Multiple.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */