/*    */ package net.minecraft.world.level;
/*    */ 
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicLike;
/*    */ import net.minecraft.resource.DataConfiguration;
/*    */ import net.minecraft.world.Difficulty;
/*    */ import net.minecraft.world.GameMode;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ public final class LevelInfo
/*    */ {
/*    */   private final String name;
/*    */   private final GameMode gameMode;
/*    */   private final boolean hardcore;
/*    */   private final Difficulty difficulty;
/*    */   private final boolean allowCommands;
/*    */   private final GameRules gameRules;
/*    */   private final DataConfiguration dataConfiguration;
/*    */   
/*    */   public LevelInfo(String name, GameMode gameMode, boolean hardcore, Difficulty difficulty, boolean allowCommands, GameRules gameRules, DataConfiguration dataConfiguration) {
/* 21 */     this.name = name;
/* 22 */     this.gameMode = gameMode;
/* 23 */     this.hardcore = hardcore;
/* 24 */     this.difficulty = difficulty;
/* 25 */     this.allowCommands = allowCommands;
/* 26 */     this.gameRules = gameRules;
/* 27 */     this.dataConfiguration = dataConfiguration;
/*    */   }
/*    */   
/*    */   public static LevelInfo fromDynamic(Dynamic<?> dynamic, DataConfiguration dataConfiguration) {
/* 31 */     GameMode gameMode = GameMode.byIndex(dynamic.get("GameType").asInt(0));
/* 32 */     return new LevelInfo(dynamic.get("LevelName").asString(""), gameMode, dynamic
/*    */ 
/*    */         
/* 35 */         .get("hardcore").asBoolean(false), dynamic
/* 36 */         .get("Difficulty").asNumber().map(difficulty -> Difficulty.byId(difficulty.byteValue())).result().orElse(Difficulty.NORMAL), dynamic
/* 37 */         .get("allowCommands").asBoolean((gameMode == GameMode.CREATIVE)), new GameRules(dataConfiguration
/* 38 */           .enabledFeatures(), (DynamicLike)dynamic.get("GameRules")), dataConfiguration);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getLevelName() {
/* 44 */     return this.name;
/*    */   }
/*    */   
/*    */   public GameMode getGameMode() {
/* 48 */     return this.gameMode;
/*    */   }
/*    */   
/*    */   public boolean isHardcore() {
/* 52 */     return this.hardcore;
/*    */   }
/*    */   
/*    */   public Difficulty getDifficulty() {
/* 56 */     return this.difficulty;
/*    */   }
/*    */   
/*    */   public boolean areCommandsAllowed() {
/* 60 */     return this.allowCommands;
/*    */   }
/*    */   
/*    */   public GameRules getGameRules() {
/* 64 */     return this.gameRules;
/*    */   }
/*    */   
/*    */   public DataConfiguration getDataConfiguration() {
/* 68 */     return this.dataConfiguration;
/*    */   }
/*    */   
/*    */   public LevelInfo withGameMode(GameMode mode) {
/* 72 */     return new LevelInfo(this.name, mode, this.hardcore, this.difficulty, this.allowCommands, this.gameRules, this.dataConfiguration);
/*    */   }
/*    */   
/*    */   public LevelInfo withDifficulty(Difficulty difficulty) {
/* 76 */     return new LevelInfo(this.name, this.gameMode, this.hardcore, difficulty, this.allowCommands, this.gameRules, this.dataConfiguration);
/*    */   }
/*    */   
/*    */   public LevelInfo withDataConfiguration(DataConfiguration dataConfiguration) {
/* 80 */     return new LevelInfo(this.name, this.gameMode, this.hardcore, this.difficulty, this.allowCommands, this.gameRules, dataConfiguration);
/*    */   }
/*    */ 
/*    */   
/*    */   public LevelInfo withCopiedGameRules() {
/* 85 */     return new LevelInfo(this.name, this.gameMode, this.hardcore, this.difficulty, this.allowCommands, this.gameRules.copy(this.dataConfiguration.enabledFeatures()), this.dataConfiguration);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\LevelInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */