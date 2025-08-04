/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.base.Stopwatch;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProfiledResourceReload
/*     */   extends SimpleResourceReload<ProfiledResourceReload.Summary>
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Stopwatch reloadTimer;
/*     */   
/*     */   public static ResourceReload start(ResourceManager manager, List<ResourceReloader> reloaders, Executor prepareExecutor, Executor applyExecutor, CompletableFuture<Unit> initialStage) {
/*  27 */     ProfiledResourceReload profiledResourceReload = new ProfiledResourceReload(reloaders);
/*  28 */     profiledResourceReload.start(prepareExecutor, applyExecutor, manager, reloaders, (synchronizer, manager, reloader, prepare, apply) -> { AtomicLong atomicLong = new AtomicLong(); AtomicLong atomicLong2 = new AtomicLong(); AtomicLong atomicLong3 = new AtomicLong(); AtomicLong atomicLong4 = new AtomicLong(); CompletableFuture<Void> completableFuture = reloader.reload(synchronizer, manager, getProfiledExecutor(prepare, atomicLong, atomicLong2, reloader.getName()), getProfiledExecutor(apply, atomicLong3, atomicLong4, reloader.getName())); return completableFuture.thenApplyAsync((), executor); }initialStage);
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
/*  51 */     return profiledResourceReload;
/*     */   }
/*     */   
/*     */   private ProfiledResourceReload(List<ResourceReloader> waitingReloaders) {
/*  55 */     super(waitingReloaders); this.reloadTimer = Stopwatch.createUnstarted();
/*  56 */     this.reloadTimer.start();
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
/*     */   protected CompletableFuture<List<Summary>> startAsync(Executor prepareExecutor, Executor applyExecutor, ResourceManager manager, List<ResourceReloader> reloaders, SimpleResourceReload.Factory<Summary> factory, CompletableFuture<?> initialStage) {
/*  68 */     return super.startAsync(prepareExecutor, applyExecutor, manager, reloaders, factory, initialStage).thenApplyAsync(this::finish, applyExecutor);
/*     */   }
/*     */   
/*     */   private static Executor getProfiledExecutor(Executor executor, AtomicLong output, AtomicLong counter, String name) {
/*  72 */     return runnable -> executor.execute(());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Summary> finish(List<Summary> summaries)
/*     */   {
/*  84 */     this.reloadTimer.stop();
/*  85 */     long l = 0L;
/*  86 */     LOGGER.info("Resource reload finished after {} ms", Long.valueOf(this.reloadTimer.elapsed(TimeUnit.MILLISECONDS)));
/*     */     
/*  88 */     for (Summary summary : summaries) {
/*  89 */       long m = TimeUnit.NANOSECONDS.toMillis(summary.prepareTimeMs.get());
/*  90 */       long n = summary.preparationCount.get();
/*  91 */       long o = TimeUnit.NANOSECONDS.toMillis(summary.applyTimeMs.get());
/*  92 */       long p = summary.reloadCount.get();
/*  93 */       long q = m + o;
/*  94 */       long r = n + p;
/*  95 */       String string = summary.name;
/*  96 */       LOGGER.info("{} took approximately {} tasks/{} ms ({} tasks/{} ms preparing, {} tasks/{} ms applying)", new Object[] { string, Long.valueOf(r), Long.valueOf(q), Long.valueOf(n), Long.valueOf(m), Long.valueOf(p), Long.valueOf(o) });
/*  97 */       l += o;
/*     */     } 
/*     */     
/* 100 */     LOGGER.info("Total blocking time: {} ms", Long.valueOf(l));
/* 101 */     return summaries; } public static final class Summary extends Record { final String name; final AtomicLong prepareTimeMs; final AtomicLong preparationCount; final AtomicLong applyTimeMs; final AtomicLong reloadCount; public Summary(String name, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicLong atomicLong3, AtomicLong atomicLong4) { this.name = name; this.prepareTimeMs = atomicLong; this.preparationCount = atomicLong2; this.applyTimeMs = atomicLong3; this.reloadCount = atomicLong4; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/ProfiledResourceReload$Summary;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 101 */       //   0	7	0	this	Lnet/minecraft/resource/ProfiledResourceReload$Summary; } public String name() { return this.name; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/ProfiledResourceReload$Summary;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/resource/ProfiledResourceReload$Summary; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/ProfiledResourceReload$Summary;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #101	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/resource/ProfiledResourceReload$Summary;
/* 101 */       //   0	8	1	object	Ljava/lang/Object; } public AtomicLong prepareTimeMs() { return this.prepareTimeMs; } public AtomicLong preparationCount() { return this.preparationCount; } public AtomicLong applyTimeMs() { return this.applyTimeMs; } public AtomicLong reloadCount() { return this.reloadCount; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ProfiledResourceReload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */