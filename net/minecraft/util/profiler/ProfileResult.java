/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.List;
/*    */ 
/*    */ public interface ProfileResult {
/*    */   public static final char SPLITTER_CHAR = '\036';
/*    */   
/*    */   List<ProfilerTiming> getTimings(String paramString);
/*    */   
/*    */   boolean save(Path paramPath);
/*    */   
/*    */   long getStartTime();
/*    */   
/*    */   int getStartTick();
/*    */   
/*    */   long getEndTime();
/*    */   
/*    */   int getEndTick();
/*    */   
/*    */   default long getTimeSpan() {
/* 22 */     return getEndTime() - getStartTime();
/*    */   }
/*    */   
/*    */   default int getTickSpan() {
/* 26 */     return getEndTick() - getStartTick();
/*    */   }
/*    */   
/*    */   String getRootTimings();
/*    */   
/*    */   static String getHumanReadableName(String path) {
/* 32 */     return path.replace('\036', '.');
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ProfileResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */