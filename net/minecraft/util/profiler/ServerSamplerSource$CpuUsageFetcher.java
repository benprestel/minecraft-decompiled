/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import oshi.SystemInfo;
/*    */ import oshi.hardware.CentralProcessor;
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
/*    */ class CpuUsageFetcher
/*    */ {
/*    */   private final SystemInfo systemInfo = new SystemInfo();
/*    */   private final CentralProcessor processor = this.systemInfo.getHardware().getProcessor();
/*    */   public final int logicalProcessorCount = this.processor.getLogicalProcessorCount();
/*    */   private long[][] loadTicks = this.processor.getProcessorCpuLoadTicks();
/*    */   private double[] loadBetweenTicks = this.processor.getProcessorCpuLoadBetweenTicks(this.loadTicks);
/*    */   private long lastCheckTime;
/*    */   
/*    */   public double getCpuUsage(int index) {
/* 90 */     long l = System.currentTimeMillis();
/* 91 */     if (this.lastCheckTime == 0L || this.lastCheckTime + 501L < l) {
/* 92 */       this.loadBetweenTicks = this.processor.getProcessorCpuLoadBetweenTicks(this.loadTicks);
/* 93 */       this.loadTicks = this.processor.getProcessorCpuLoadTicks();
/* 94 */       this.lastCheckTime = l;
/*    */     } 
/*    */     
/* 97 */     return this.loadBetweenTicks[index] * 100.0D;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ServerSamplerSource$CpuUsageFetcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */