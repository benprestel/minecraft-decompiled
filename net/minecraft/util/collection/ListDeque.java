/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Deque;
/*    */ import java.util.List;
/*    */ import java.util.RandomAccess;
/*    */ import java.util.SequencedCollection;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ListDeque<T>
/*    */   extends Serializable, Cloneable, Deque<T>, List<T>, RandomAccess
/*    */ {
/*    */   ListDeque<T> reversed();
/*    */   
/*    */   T getFirst();
/*    */   
/*    */   T getLast();
/*    */   
/*    */   default boolean offer(T object) {
/* 25 */     return offerLast(object);
/*    */   } void addFirst(T paramT); void addLast(T paramT); T removeFirst();
/*    */   T removeLast();
/*    */   default T remove() {
/* 29 */     return removeFirst();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default T poll() {
/* 34 */     return pollFirst();
/*    */   }
/*    */   
/*    */   default T element() {
/* 38 */     return getFirst();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default T peek() {
/* 43 */     return peekFirst();
/*    */   }
/*    */   
/*    */   default void push(T object) {
/* 47 */     addFirst(object);
/*    */   }
/*    */   
/*    */   default T pop() {
/* 51 */     return removeFirst();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListDeque.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */