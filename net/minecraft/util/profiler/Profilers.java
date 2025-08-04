/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import com.mojang.jtracy.TracyClient;
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ 
/*    */ public final class Profilers
/*    */ {
/*    */   private static final ThreadLocal<TracyProfiler> TRACY_PROFILER = ThreadLocal.withInitial(TracyProfiler::new);
/*    */   private static final ThreadLocal<Profiler> BUILTIN_PROFILER = new ThreadLocal<>();
/*    */   private static final AtomicInteger ACTIVE_BUILTIN_PROFILER_COUNT = new AtomicInteger();
/*    */   
/*    */   public static Scoped using(Profiler profiler) {
/* 16 */     activate(profiler);
/* 17 */     return Profilers::deactivate;
/*    */   }
/*    */   
/*    */   private static void activate(Profiler profiler) {
/* 21 */     if (BUILTIN_PROFILER.get() != null) {
/* 22 */       throw new IllegalStateException("Profiler is already active");
/*    */     }
/* 24 */     Profiler profiler2 = union(profiler);
/* 25 */     BUILTIN_PROFILER.set(profiler2);
/* 26 */     ACTIVE_BUILTIN_PROFILER_COUNT.incrementAndGet();
/* 27 */     profiler2.startTick();
/*    */   }
/*    */ 
/*    */   
/*    */   private static void deactivate() {
/* 32 */     Profiler profiler = BUILTIN_PROFILER.get();
/* 33 */     if (profiler == null) {
/* 34 */       throw new IllegalStateException("Profiler was not active");
/*    */     }
/* 36 */     BUILTIN_PROFILER.remove();
/* 37 */     ACTIVE_BUILTIN_PROFILER_COUNT.decrementAndGet();
/* 38 */     profiler.endTick();
/*    */   }
/*    */ 
/*    */   
/*    */   private static Profiler union(Profiler builtinProfiler) {
/* 43 */     return Profiler.union(getDefault(), builtinProfiler);
/*    */   }
/*    */   
/*    */   public static Profiler get() {
/* 47 */     if (ACTIVE_BUILTIN_PROFILER_COUNT.get() == 0)
/* 48 */       return getDefault(); 
/* 49 */     return Objects.<Profiler>requireNonNullElseGet(BUILTIN_PROFILER.get(), Profilers::getDefault);
/*    */   }
/*    */   
/*    */   private static Profiler getDefault() {
/* 53 */     return TracyClient.isAvailable() ? TRACY_PROFILER.get() : DummyProfiler.INSTANCE;
/*    */   }
/*    */   
/*    */   public static interface Scoped extends AutoCloseable {
/*    */     void close();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\Profilers.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */