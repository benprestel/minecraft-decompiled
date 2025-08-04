/*    */ package net.minecraft.predicate.collection;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ 
/*    */ public interface CollectionCountsPredicate<T, P extends Predicate<T>> extends Predicate<Iterable<T>> {
/*    */   List<Entry<T, P>> getEntries();
/*    */   
/*    */   static <T, P extends Predicate<T>> Codec<CollectionCountsPredicate<T, P>> createCodec(Codec<P> predicateCodec) {
/* 13 */     return Entry.<T, P>createCodec(predicateCodec).listOf().xmap(CollectionCountsPredicate::create, CollectionCountsPredicate::getEntries);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @SafeVarargs
/*    */   static <T, P extends Predicate<T>> CollectionCountsPredicate<T, P> create(Entry<T, P>... entries) {
/* 20 */     return create(List.of(entries));
/*    */   }
/*    */   
/*    */   static <T, P extends Predicate<T>> CollectionCountsPredicate<T, P> create(List<Entry<T, P>> entries) {
/* 24 */     switch (entries.size()) { case 0: case 1:  }  return 
/*    */ 
/*    */       
/* 27 */       new Multiple<>(entries);
/*    */   }
/*    */   
/*    */   public static class Empty<T, P extends Predicate<T>>
/*    */     implements CollectionCountsPredicate<T, P> {
/*    */     public boolean test(Iterable<T> iterable) {
/* 33 */       return true;
/*    */     }
/*    */ 
/*    */     
/*    */     public List<CollectionCountsPredicate.Entry<T, P>> getEntries() {
/* 38 */       return List.of();
/*    */     }
/*    */   }
/*    */   
/*    */   public static final class Entry<T, P extends Predicate<T>> extends Record { private final P test;
/*    */     private final NumberRange.IntRange count;
/*    */     
/* 45 */     public static <T, P extends Predicate<T>> Codec<Entry<T, P>> createCodec(Codec<P> predicateCodec) { return RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("test").forGetter(Entry::test), (App)NumberRange.IntRange.CODEC.fieldOf("count").forGetter(Entry::count)).apply((Applicative)instance, Entry::new)); }
/*    */     public Entry(P predicate, NumberRange.IntRange intRange) { this.test = predicate;
/*    */       this.count = intRange; }
/*    */     public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>; }
/*    */     public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Entry<TT;TP;>; }
/*    */     public P test() { return this.test; }
/*    */     public NumberRange.IntRange count() {
/*    */       return this.count;
/* 54 */     } public boolean test(Iterable<T> collection) { int i = 0;
/*    */       
/* 56 */       for (T object : collection) {
/* 57 */         if (this.test.test(object)) {
/* 58 */           i++;
/*    */         }
/*    */       } 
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
/* 90 */       return this.count.test(i); } } public static final class Multiple<T, P extends Predicate<T>> extends Record implements CollectionCountsPredicate<T, P> { private final List<CollectionCountsPredicate.Entry<T, P>> entries; public Multiple(List<CollectionCountsPredicate.Entry<T, P>> list) { this.entries = list; } public boolean test(Iterable<T> iterable) { for (CollectionCountsPredicate.Entry<T, P> entry : this.entries) { if (!entry.test(iterable)) return false;  }  return true; } public List<CollectionCountsPredicate.Entry<T, P>> getEntries() { return this.entries; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 90 */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Multiple<TT;TP;>; } public List<CollectionCountsPredicate.Entry<T, P>> entries() { return this.entries; } } public static final class Single<T, P extends Predicate<T>> extends Record implements CollectionCountsPredicate<T, P> { public List<CollectionCountsPredicate.Entry<T, P>> getEntries() { return List.of(this.entry); }
/*    */ 
/*    */     
/*    */     private final CollectionCountsPredicate.Entry<T, P> entry;
/*    */     
/*    */     public Single(CollectionCountsPredicate.Entry<T, P> entry) {
/*    */       this.entry = entry;
/*    */     }
/*    */     
/*    */     public boolean test(Iterable<T> iterable) {
/*    */       return this.entry.test(iterable);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/collection/CollectionCountsPredicate$Single<TT;TP;>;
/*    */     }
/*    */     
/*    */     public CollectionCountsPredicate.Entry<T, P> entry() {
/*    */       return this.entry;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\collection\CollectionCountsPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */