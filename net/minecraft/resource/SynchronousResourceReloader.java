/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import net.minecraft.util.Unit;
/*    */ import net.minecraft.util.profiler.Profiler;
/*    */ import net.minecraft.util.profiler.Profilers;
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
/*    */ public interface SynchronousResourceReloader
/*    */   extends ResourceReloader
/*    */ {
/*    */   default CompletableFuture<Void> reload(ResourceReloader.Synchronizer synchronizer, ResourceManager resourceManager, Executor executor, Executor executor2) {
/* 22 */     return synchronizer.<Unit>whenPrepared(Unit.INSTANCE).thenRunAsync(() -> { Profiler profiler = Profilers.get(); profiler.push("listener"); reload(resourceManager); profiler.pop(); }executor2);
/*    */   }
/*    */   
/*    */   void reload(ResourceManager paramResourceManager);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\SynchronousResourceReloader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */