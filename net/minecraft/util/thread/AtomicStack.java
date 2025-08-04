/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import java.util.concurrent.atomic.AtomicReferenceArray;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AtomicStack<T>
/*    */ {
/*    */   private final AtomicReferenceArray<T> contents;
/*    */   private final AtomicInteger size;
/*    */   
/*    */   public AtomicStack(int maxSize) {
/* 22 */     this.contents = new AtomicReferenceArray<>(maxSize);
/* 23 */     this.size = new AtomicInteger(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void push(T value) {
/* 35 */     int j, k, i = this.contents.length();
/*    */ 
/*    */ 
/*    */     
/*    */     do {
/* 40 */       j = this.size.get();
/* 41 */       k = (j + 1) % i;
/* 42 */     } while (!this.size.compareAndSet(j, k));
/*    */     
/* 44 */     this.contents.set(k, value);
/*    */   }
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
/*    */   public List<T> toList() {
/* 57 */     int i = this.size.get();
/* 58 */     ImmutableList.Builder<T> builder = ImmutableList.builder();
/*    */     
/* 60 */     for (int j = 0; j < this.contents.length(); j++) {
/* 61 */       int k = Math.floorMod(i - j, this.contents.length());
/* 62 */       T object = this.contents.get(k);
/* 63 */       if (object != null) {
/* 64 */         builder.add(object);
/*    */       }
/*    */     } 
/*    */     
/* 68 */     return (List<T>)builder.build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\AtomicStack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */