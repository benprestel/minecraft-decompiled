/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
/*    */ 
/*    */ public class PacketSizeLogger {
/*    */   private final AtomicInteger packetSizeInBytes;
/*    */   private final MultiValueDebugSampleLogImpl log;
/*    */   
/*    */   public PacketSizeLogger(MultiValueDebugSampleLogImpl log) {
/* 11 */     this.packetSizeInBytes = new AtomicInteger(); this.log = log;
/*    */   }
/*    */   
/*    */   public void increment(int bytes) {
/* 15 */     this.packetSizeInBytes.getAndAdd(bytes);
/*    */   }
/*    */   
/*    */   public void push() {
/* 19 */     this.log.push(this.packetSizeInBytes.getAndSet(0));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketSizeLogger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */