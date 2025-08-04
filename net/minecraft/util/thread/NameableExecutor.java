/*    */ package net.minecraft.util.thread;
/*    */ import com.mojang.jtracy.TracyClient;
/*    */ import com.mojang.jtracy.Zone;
/*    */ import java.util.concurrent.ExecutorService;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import net.minecraft.SharedConstants;
/*    */ 
/*    */ public final class NameableExecutor extends Record implements Executor {
/*    */   private final ExecutorService service;
/*    */   
/*    */   public Executor named(String name) {
/* 12 */     if (SharedConstants.isDevelopment) {
/* 13 */       return runnable -> this.service.execute(());
/*    */     }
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
/* 25 */     if (TracyClient.isAvailable()) return runnable -> this.service.execute(());
/*    */ 
/*    */ 
/*    */     
/* 29 */     return this.service;
/*    */   }
/*    */ 
/*    */   
/*    */   public void execute(Runnable runnable) {
/* 34 */     this.service.execute(wrapForTracy(runnable));
/*    */   }
/*    */   public void shutdown(long time, TimeUnit unit) {
/*    */     boolean bl;
/* 38 */     this.service.shutdown();
/*    */ 
/*    */     
/*    */     try {
/* 42 */       bl = this.service.awaitTermination(time, unit);
/* 43 */     } catch (InterruptedException interruptedException) {
/* 44 */       bl = false;
/*    */     } 
/*    */     
/* 47 */     if (!bl) {
/* 48 */       this.service.shutdownNow();
/*    */     }
/*    */   }
/*    */   
/*    */   private static Runnable wrapForTracy(Runnable runnable) {
/* 53 */     return !TracyClient.isAvailable() ? runnable : (() -> { Zone zone = TracyClient.beginZone("task", SharedConstants.isDevelopment); try { runnable.run(); if (zone != null)
/* 54 */             zone.close();  } catch (Throwable throwable) { if (zone != null) try { zone.close(); } catch (Throwable throwable1)
/*    */             { throwable.addSuppressed(throwable1); }
/*    */              
/*    */           throw throwable; }
/*    */       
/*    */       });
/*    */   }
/*    */   
/*    */   public NameableExecutor(ExecutorService executorService) {
/*    */     this.service = executorService;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/thread/NameableExecutor;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/thread/NameableExecutor;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/thread/NameableExecutor;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/thread/NameableExecutor;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/thread/NameableExecutor;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/thread/NameableExecutor;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ExecutorService service() {
/*    */     return this.service;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\NameableExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */