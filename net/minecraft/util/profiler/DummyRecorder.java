/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DummyRecorder
/*    */   implements Recorder
/*    */ {
/*    */   public static final Recorder INSTANCE = new DummyRecorder();
/*    */   
/*    */   public void stop() {}
/*    */   
/*    */   public void forceStop() {}
/*    */   
/*    */   public void startTick() {}
/*    */   
/*    */   public boolean isActive() {
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public Profiler getProfiler() {
/* 25 */     return DummyProfiler.INSTANCE;
/*    */   }
/*    */   
/*    */   public void endTick() {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\DummyRecorder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */