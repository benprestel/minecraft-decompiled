/*    */ package net.minecraft.world.level;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import net.minecraft.world.GameMode;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.MutableWorldProperties;
/*    */ import net.minecraft.world.border.WorldBorder;
/*    */ import net.minecraft.world.timer.Timer;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public interface ServerWorldProperties
/*    */   extends MutableWorldProperties
/*    */ {
/*    */   default void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) {
/* 31 */     super.populateCrashReport(reportSection, world);
/* 32 */     reportSection.add("Level name", this::getLevelName);
/*    */ 
/*    */ 
/*    */     
/* 36 */     reportSection.add("Level game mode", () -> String.format(Locale.ROOT, "Game mode: %s (ID %d). Hardcore: %b. Commands: %b", new Object[] { getGameMode().getId(), Integer.valueOf(getGameMode().getIndex()), Boolean.valueOf(isHardcore()), Boolean.valueOf(areCommandsAllowed()) }));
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
/* 47 */     reportSection.add("Level weather", () -> String.format(Locale.ROOT, "Rain time: %d (now: %b), thunder time: %d (now: %b)", new Object[] { Integer.valueOf(getRainTime()), Boolean.valueOf(isRaining()), Integer.valueOf(getThunderTime()), Boolean.valueOf(isThundering()) }));
/*    */   }
/*    */   
/*    */   String getLevelName();
/*    */   
/*    */   void setThundering(boolean paramBoolean);
/*    */   
/*    */   int getRainTime();
/*    */   
/*    */   void setRainTime(int paramInt);
/*    */   
/*    */   void setThunderTime(int paramInt);
/*    */   
/*    */   int getThunderTime();
/*    */   
/*    */   int getClearWeatherTime();
/*    */   
/*    */   void setClearWeatherTime(int paramInt);
/*    */   
/*    */   int getWanderingTraderSpawnDelay();
/*    */   
/*    */   void setWanderingTraderSpawnDelay(int paramInt);
/*    */   
/*    */   int getWanderingTraderSpawnChance();
/*    */   
/*    */   void setWanderingTraderSpawnChance(int paramInt);
/*    */   
/*    */   @Nullable
/*    */   UUID getWanderingTraderId();
/*    */   
/*    */   void setWanderingTraderId(UUID paramUUID);
/*    */   
/*    */   GameMode getGameMode();
/*    */   
/*    */   void setWorldBorder(WorldBorder.Properties paramProperties);
/*    */   
/*    */   WorldBorder.Properties getWorldBorder();
/*    */   
/*    */   boolean isInitialized();
/*    */   
/*    */   void setInitialized(boolean paramBoolean);
/*    */   
/*    */   boolean areCommandsAllowed();
/*    */   
/*    */   void setGameMode(GameMode paramGameMode);
/*    */   
/*    */   Timer<MinecraftServer> getScheduledEvents();
/*    */   
/*    */   void setTime(long paramLong);
/*    */   
/*    */   void setTimeOfDay(long paramLong);
/*    */   
/*    */   GameRules getGameRules();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\ServerWorldProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */