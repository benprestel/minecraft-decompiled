/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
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
/*    */ public abstract class SinglePreparationResourceReloader<T>
/*    */   implements ResourceReloader
/*    */ {
/*    */   public final CompletableFuture<Void> reload(ResourceReloader.Synchronizer synchronizer, ResourceManager resourceManager, Executor executor, Executor executor2) {
/* 20 */     Objects.requireNonNull(synchronizer); return CompletableFuture.supplyAsync(() -> prepare(resourceManager, Profilers.get()), executor).thenCompose(synchronizer::whenPrepared).thenAcceptAsync(prepared -> apply((T)prepared, resourceManager, Profilers.get()), executor2);
/*    */   }
/*    */   
/*    */   protected abstract T prepare(ResourceManager paramResourceManager, Profiler paramProfiler);
/*    */   
/*    */   protected abstract void apply(T paramT, ResourceManager paramResourceManager, Profiler paramProfiler);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\SinglePreparationResourceReloader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */