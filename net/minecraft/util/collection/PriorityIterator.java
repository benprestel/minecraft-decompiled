/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import com.google.common.collect.AbstractIterator;
/*    */ import com.google.common.collect.Queues;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*    */ import java.util.Deque;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class PriorityIterator<T>
/*    */   extends AbstractIterator<T>
/*    */ {
/*    */   private static final int LOWEST_PRIORITY = -2147483648;
/*    */   @Nullable
/*    */   private Deque<T> maxPriorityQueue = null;
/*    */   private int maxPriority = Integer.MIN_VALUE;
/*    */   private final Int2ObjectMap<Deque<T>> queuesByPriority = (Int2ObjectMap<Deque<T>>)new Int2ObjectOpenHashMap();
/*    */   
/*    */   public void enqueue(T value, int priority) {
/* 28 */     if (priority == this.maxPriority && this.maxPriorityQueue != null) {
/* 29 */       this.maxPriorityQueue.addLast(value); return;
/*    */     } 
/* 31 */     Deque<T> deque = (Deque<T>)this.queuesByPriority.computeIfAbsent(priority, p -> Queues.newArrayDeque());
/* 32 */     deque.addLast(value);
/* 33 */     if (priority >= this.maxPriority) {
/* 34 */       this.maxPriorityQueue = deque;
/* 35 */       this.maxPriority = priority;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected T computeNext() {
/* 43 */     if (this.maxPriorityQueue == null) {
/* 44 */       return (T)endOfData();
/*    */     }
/* 46 */     T object = this.maxPriorityQueue.removeFirst();
/* 47 */     if (object == null) {
/* 48 */       return (T)endOfData();
/*    */     }
/* 50 */     if (this.maxPriorityQueue.isEmpty()) {
/* 51 */       refreshMaxPriority();
/*    */     }
/*    */     
/* 54 */     return object;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void refreshMaxPriority() {
/* 60 */     int i = Integer.MIN_VALUE;
/* 61 */     Deque<T> deque = null;
/*    */     
/* 63 */     for (ObjectIterator<Int2ObjectMap.Entry<Deque<T>>> objectIterator = Int2ObjectMaps.fastIterable(this.queuesByPriority).iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<Deque<T>> entry = objectIterator.next();
/* 64 */       Deque<T> deque2 = (Deque<T>)entry.getValue();
/* 65 */       int j = entry.getIntKey();
/* 66 */       if (j > i && !deque2.isEmpty()) {
/* 67 */         i = j;
/* 68 */         deque = deque2;
/* 69 */         if (j == this.maxPriority - 1) {
/*    */           break;
/*    */         }
/*    */       }  }
/*    */ 
/*    */     
/* 75 */     this.maxPriority = i;
/* 76 */     this.maxPriorityQueue = deque;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\PriorityIterator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */