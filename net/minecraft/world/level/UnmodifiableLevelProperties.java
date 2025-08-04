/*     */ package net.minecraft.world.level;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.timer.Timer;
/*     */ 
/*     */ public class UnmodifiableLevelProperties implements ServerWorldProperties {
/*     */   private final SaveProperties saveProperties;
/*     */   private final ServerWorldProperties worldProperties;
/*     */   
/*     */   public UnmodifiableLevelProperties(SaveProperties saveProperties, ServerWorldProperties worldProperties) {
/*  20 */     this.saveProperties = saveProperties;
/*  21 */     this.worldProperties = worldProperties;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos getSpawnPos() {
/*  26 */     return this.worldProperties.getSpawnPos();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSpawnAngle() {
/*  31 */     return this.worldProperties.getSpawnAngle();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getTime() {
/*  36 */     return this.worldProperties.getTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getTimeOfDay() {
/*  41 */     return this.worldProperties.getTimeOfDay();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLevelName() {
/*  46 */     return this.saveProperties.getLevelName();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getClearWeatherTime() {
/*  51 */     return this.worldProperties.getClearWeatherTime();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClearWeatherTime(int clearWeatherTime) {}
/*     */ 
/*     */   
/*     */   public boolean isThundering() {
/*  60 */     return this.worldProperties.isThundering();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getThunderTime() {
/*  65 */     return this.worldProperties.getThunderTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRaining() {
/*  70 */     return this.worldProperties.isRaining();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRainTime() {
/*  75 */     return this.worldProperties.getRainTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public GameMode getGameMode() {
/*  80 */     return this.saveProperties.getGameMode();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTime(long time) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTimeOfDay(long timeOfDay) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSpawnPos(BlockPos pos, float angle) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setThundering(boolean thundering) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setThunderTime(int thunderTime) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRaining(boolean raining) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRainTime(int rainTime) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setGameMode(GameMode gameMode) {}
/*     */ 
/*     */   
/*     */   public boolean isHardcore() {
/* 117 */     return this.saveProperties.isHardcore();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean areCommandsAllowed() {
/* 122 */     return this.saveProperties.areCommandsAllowed();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInitialized() {
/* 127 */     return this.worldProperties.isInitialized();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialized(boolean initialized) {}
/*     */ 
/*     */   
/*     */   public GameRules getGameRules() {
/* 136 */     return this.saveProperties.getGameRules();
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldBorder.Properties getWorldBorder() {
/* 141 */     return this.worldProperties.getWorldBorder();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWorldBorder(WorldBorder.Properties worldBorder) {}
/*     */ 
/*     */   
/*     */   public Difficulty getDifficulty() {
/* 150 */     return this.saveProperties.getDifficulty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDifficultyLocked() {
/* 155 */     return this.saveProperties.isDifficultyLocked();
/*     */   }
/*     */ 
/*     */   
/*     */   public Timer<MinecraftServer> getScheduledEvents() {
/* 160 */     return this.worldProperties.getScheduledEvents();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWanderingTraderSpawnDelay() {
/* 165 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWanderingTraderSpawnDelay(int wanderingTraderSpawnDelay) {}
/*     */ 
/*     */   
/*     */   public int getWanderingTraderSpawnChance() {
/* 174 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWanderingTraderSpawnChance(int wanderingTraderSpawnChance) {}
/*     */ 
/*     */   
/*     */   public UUID getWanderingTraderId() {
/* 183 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWanderingTraderId(UUID wanderingTraderId) {}
/*     */ 
/*     */   
/*     */   public void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) {
/* 192 */     reportSection.add("Derived", Boolean.valueOf(true));
/* 193 */     this.worldProperties.populateCrashReport(reportSection, world);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\UnmodifiableLevelProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */