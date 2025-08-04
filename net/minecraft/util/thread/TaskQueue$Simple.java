/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.Queue;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public final class Simple
/*    */   implements TaskQueue<Runnable>
/*    */ {
/*    */   private final Queue<Runnable> queue;
/*    */   
/*    */   public Simple(Queue<Runnable> queue) {
/* 78 */     this.queue = queue;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Runnable poll() {
/* 84 */     return this.queue.poll();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean add(Runnable runnable) {
/* 89 */     return this.queue.add(runnable);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 94 */     return this.queue.isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSize() {
/* 99 */     return this.queue.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\TaskQueue$Simple.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */