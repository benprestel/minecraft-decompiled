/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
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
/*    */ @FunctionalInterface
/*    */ public interface ResourceReloader
/*    */ {
/*    */   CompletableFuture<Void> reload(Synchronizer paramSynchronizer, ResourceManager paramResourceManager, Executor paramExecutor1, Executor paramExecutor2);
/*    */   
/*    */   default String getName() {
/* 48 */     return getClass().getSimpleName();
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Synchronizer {
/*    */     <T> CompletableFuture<T> whenPrepared(T param1T);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceReloader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */