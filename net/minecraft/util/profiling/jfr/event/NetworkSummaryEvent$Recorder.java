/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import java.util.concurrent.atomic.AtomicLong;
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
/*    */ public final class Recorder
/*    */ {
/*    */   private final AtomicLong sentBytes;
/*    */   private final AtomicInteger sentPackets;
/*    */   private final AtomicLong receivedBytes;
/*    */   private final AtomicInteger receivedPackets;
/*    */   private final NetworkSummaryEvent event;
/*    */   
/*    */   public Recorder(String remoteAddress) {
/* 65 */     this.sentBytes = new AtomicLong(); this.sentPackets = new AtomicInteger(); this.receivedBytes = new AtomicLong(); this.receivedPackets = new AtomicInteger(); this.event = new NetworkSummaryEvent(remoteAddress);
/* 66 */     this.event.begin();
/*    */   }
/*    */   
/*    */   public void addSentPacket(int bytes) {
/* 70 */     this.sentPackets.incrementAndGet();
/* 71 */     this.sentBytes.addAndGet(bytes);
/*    */   }
/*    */   
/*    */   public void addReceivedPacket(int bytes) {
/* 75 */     this.receivedPackets.incrementAndGet();
/* 76 */     this.receivedBytes.addAndGet(bytes);
/*    */   }
/*    */   
/*    */   public void commit() {
/* 80 */     this.event.sentBytes = this.sentBytes.get();
/* 81 */     this.event.sentPackets = this.sentPackets.get();
/* 82 */     this.event.receivedBytes = this.receivedBytes.get();
/* 83 */     this.event.receivedPackets = this.receivedPackets.get();
/* 84 */     this.event.commit();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\NetworkSummaryEvent$Recorder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */