/*    */ package net.minecraft.util.profiler.log;
/*    */ 
/*    */ import net.minecraft.network.packet.s2c.play.DebugSampleS2CPacket;
/*    */ import net.minecraft.server.SampleSubscriptionTracker;
/*    */ 
/*    */ public class SubscribableDebugSampleLog extends ArrayDebugSampleLog {
/*    */   private final SampleSubscriptionTracker tracker;
/*    */   private final DebugSampleType type;
/*    */   
/*    */   public SubscribableDebugSampleLog(int size, SampleSubscriptionTracker tracker, DebugSampleType type) {
/* 11 */     this(size, tracker, type, new long[size]);
/*    */   }
/*    */   
/*    */   public SubscribableDebugSampleLog(int size, SampleSubscriptionTracker tracker, DebugSampleType type, long[] defaults) {
/* 15 */     super(size, defaults);
/* 16 */     this.tracker = tracker;
/* 17 */     this.type = type;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onPush() {
/* 22 */     this.tracker.sendPacket(new DebugSampleS2CPacket((long[])this.values.clone(), this.type));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\log\SubscribableDebugSampleLog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */