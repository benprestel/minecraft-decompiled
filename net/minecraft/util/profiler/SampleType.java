/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ public enum SampleType
/*    */ {
/*    */   PATH_FINDING("pathfinding"),
/*    */   EVENT_LOOPS("event-loops"),
/*    */   CONSECUTIVE_EXECUTORS("consecutive-executors"),
/*    */   TICK_LOOP("ticking"),
/*    */   JVM("jvm"),
/*    */   CHUNK_RENDERING("chunk rendering"),
/*    */   CHUNK_RENDERING_DISPATCHING("chunk rendering dispatching"),
/*    */   CPU("cpu"),
/*    */   GPU("gpu");
/*    */   private final String name;
/*    */   
/*    */   SampleType(String name) {
/* 17 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 21 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\SampleType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */