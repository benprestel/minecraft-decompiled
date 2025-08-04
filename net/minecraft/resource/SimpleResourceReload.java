/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SimpleResourceReload<S>
/*     */   implements ResourceReload
/*     */ {
/*     */   private static final int FIRST_PREPARE_APPLY_WEIGHT = 2;
/*     */   private static final int SECOND_PREPARE_APPLY_WEIGHT = 2;
/*     */   private static final int RELOADER_WEIGHT = 1;
/*     */   
/*     */   public static ResourceReload create(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage) {
/*  51 */     SimpleResourceReload<Void> simpleResourceReload = new SimpleResourceReload<>(reloaders);
/*  52 */     simpleResourceReload.start(prepareExecutor, applyExecutor, manager, reloaders, Factory.SIMPLE, initialStage);
/*  53 */     return simpleResourceReload;
/*     */   }
/*     */ 
/*     */   
/*  57 */   final CompletableFuture<Unit> prepareStageFuture = new CompletableFuture<>(); @Nullable private CompletableFuture<List<S>> applyStageFuture; final Set<ResourceReloader> waitingReloaders; private final int reloaderCount; private final AtomicInteger toPrepareCount = new AtomicInteger(), preparedCount = new AtomicInteger(), toApplyCount = new AtomicInteger(), appliedCount = new AtomicInteger(); protected SimpleResourceReload(List<ResourceReloader> waitingReloaders) { this.reloaderCount = waitingReloaders.size();
/*  58 */     this.waitingReloaders = new HashSet<>(waitingReloaders); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void start(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, Factory<S> factory, CompletableFuture<?> initialStage) {
/*  69 */     this.applyStageFuture = startAsync(prepareExecutor, applyExecutor, manager, reloaders, factory, initialStage);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected CompletableFuture<List<S>> startAsync(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, Factory<S> factory, CompletableFuture<?> initialStage) {
/*  80 */     Executor executor = runnable -> {
/*     */         this.toPrepareCount.incrementAndGet();
/*     */ 
/*     */         
/*     */         executor.execute(());
/*     */       };
/*     */     
/*  87 */     Executor executor2 = runnable -> {
/*     */         this.toApplyCount.incrementAndGet();
/*     */ 
/*     */         
/*     */         executor.execute(());
/*     */       };
/*     */     
/*  94 */     this.toPrepareCount.incrementAndGet();
/*  95 */     Objects.requireNonNull(this.preparedCount); initialStage.thenRun(this.preparedCount::incrementAndGet);
/*  96 */     CompletableFuture<?> completableFuture = initialStage;
/*  97 */     List<CompletableFuture<S>> list = new ArrayList<>();
/*     */     
/*  99 */     for (ResourceReloader resourceReloader : reloaders) {
/* 100 */       ResourceReloader.Synchronizer synchronizer = createSynchronizer(resourceReloader, completableFuture, applyExecutor);
/* 101 */       CompletableFuture<S> completableFuture2 = factory.create(synchronizer, manager, resourceReloader, executor, executor2);
/* 102 */       list.add(completableFuture2);
/* 103 */       completableFuture = completableFuture2;
/*     */     } 
/*     */     
/* 106 */     return Util.combine(list);
/*     */   }
/*     */   
/*     */   private ResourceReloader.Synchronizer createSynchronizer(ResourceReloader reloader, CompletableFuture<?> future, Executor applyExecutor) {
/* 110 */     return new ResourceReloader.Synchronizer(this, applyExecutor, reloader, future)
/*     */       {
/*     */         public <T> CompletableFuture<T> whenPrepared(T preparedObject) {
/* 113 */           this.field_18050.execute(() -> {
/*     */                 this.field_18053.waitingReloaders.remove(resourceReloader);
/*     */                 if (this.field_18053.waitingReloaders.isEmpty()) {
/*     */                   this.field_18053.prepareStageFuture.complete(Unit.INSTANCE);
/*     */                 }
/*     */               });
/* 119 */           return this.field_18053.prepareStageFuture.thenCombine(this.field_18052, (unit, object2) -> object);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<?> whenComplete() {
/* 126 */     return Objects.<CompletableFuture>requireNonNull(this.applyStageFuture, "not started");
/*     */   }
/*     */ 
/*     */   
/*     */   public float getProgress() {
/* 131 */     int i = this.reloaderCount - this.waitingReloaders.size();
/* 132 */     float f = toWeighted(this.preparedCount.get(), this.appliedCount.get(), i);
/* 133 */     float g = toWeighted(this.toPrepareCount.get(), this.toApplyCount.get(), this.reloaderCount);
/* 134 */     return f / g;
/*     */   }
/*     */   
/*     */   private static int toWeighted(int prepare, int apply, int total) {
/* 138 */     return prepare * 2 + apply * 2 + total * 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ResourceReload start(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage, boolean profiled)
/*     */   {
/* 163 */     if (profiled) {
/* 164 */       return ProfiledResourceReload.start(manager, reloaders, prepareExecutor, applyExecutor, initialStage);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 174 */     return create(manager, reloaders, prepareExecutor, applyExecutor, initialStage); } @FunctionalInterface protected static interface Factory<S> { static { SIMPLE = ((synchronizer, manager, reloader, prepareExecutor, applyExecutor) -> reloader.reload(synchronizer, manager, prepareExecutor, applyExecutor)); }
/*     */ 
/*     */     
/*     */     public static final Factory<Void> SIMPLE;
/*     */     
/*     */     CompletableFuture<S> create(ResourceReloader.Synchronizer param1Synchronizer, ResourceManager param1ResourceManager, ResourceReloader param1ResourceReloader, Executor param1Executor1, Executor param1Executor2); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\SimpleResourceReload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */