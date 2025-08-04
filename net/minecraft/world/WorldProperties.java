/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import net.minecraft.util.math.BlockPos;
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
/*    */ public interface WorldProperties
/*    */ {
/*    */   default void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) {
/* 30 */     reportSection.add("Level spawn location", () -> CrashReportSection.createPositionString(heightLimitView, getSpawnPos()));
/* 31 */     reportSection.add("Level time", () -> String.format(Locale.ROOT, "%d game time, %d day time", new Object[] { Long.valueOf(getTime()), Long.valueOf(getTimeOfDay()) }));
/*    */   }
/*    */   
/*    */   BlockPos getSpawnPos();
/*    */   
/*    */   float getSpawnAngle();
/*    */   
/*    */   long getTime();
/*    */   
/*    */   long getTimeOfDay();
/*    */   
/*    */   boolean isThundering();
/*    */   
/*    */   boolean isRaining();
/*    */   
/*    */   void setRaining(boolean paramBoolean);
/*    */   
/*    */   boolean isHardcore();
/*    */   
/*    */   Difficulty getDifficulty();
/*    */   
/*    */   boolean isDifficultyLocked();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\WorldProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */