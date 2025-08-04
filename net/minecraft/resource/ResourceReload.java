/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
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
/*    */ public interface ResourceReload
/*    */ {
/*    */   CompletableFuture<?> whenComplete();
/*    */   
/*    */   float getProgress();
/*    */   
/*    */   default boolean isComplete() {
/* 27 */     return whenComplete().isDone();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default void throwException() {
/* 35 */     CompletableFuture<?> completableFuture = whenComplete();
/* 36 */     if (completableFuture.isCompletedExceptionally())
/* 37 */       completableFuture.join(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceReload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */