/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonFight;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.world.gen.GeneratorOptions;
/*     */ import net.minecraft.world.level.LevelInfo;
/*     */ import net.minecraft.world.level.ServerWorldProperties;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface SaveProperties
/*     */ {
/*     */   public static final int ANVIL_FORMAT_ID = 19133;
/*     */   public static final int MCREGION_FORMAT_ID = 19132;
/*     */   
/*     */   default void populateCrashReport(CrashReportSection section) {
/*  35 */     section.add("Known server brands", () -> String.join(", ", (Iterable)getServerBrands()));
/*  36 */     section.add("Removed feature flags", () -> String.join(", ", (Iterable)getRemovedFeatures()));
/*  37 */     section.add("Level was modded", () -> Boolean.toString(isModded()));
/*  38 */     section.add("Level storage version", () -> {
/*     */           int i = getVersion();
/*     */           return String.format(Locale.ROOT, "0x%05X - %s", new Object[] { Integer.valueOf(i), getFormatName(i) });
/*     */         });
/*     */   }
/*     */   
/*     */   default String getFormatName(int id) {
/*  45 */     switch (id)
/*     */     
/*     */     { 
/*     */       case 19133:
/*  49 */         return "Anvil";
/*     */       case 19132:
/*  51 */         return "McRegion"; }  return "Unknown?";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default FeatureSet getEnabledFeatures() {
/* 104 */     return getDataConfiguration().enabledFeatures();
/*     */   }
/*     */   
/*     */   DataConfiguration getDataConfiguration();
/*     */   
/*     */   void updateLevelInfo(DataConfiguration paramDataConfiguration);
/*     */   
/*     */   boolean isModded();
/*     */   
/*     */   Set<String> getServerBrands();
/*     */   
/*     */   Set<String> getRemovedFeatures();
/*     */   
/*     */   void addServerBrand(String paramString, boolean paramBoolean);
/*     */   
/*     */   @Nullable
/*     */   NbtCompound getCustomBossEvents();
/*     */   
/*     */   void setCustomBossEvents(@Nullable NbtCompound paramNbtCompound);
/*     */   
/*     */   ServerWorldProperties getMainWorldProperties();
/*     */   
/*     */   LevelInfo getLevelInfo();
/*     */   
/*     */   NbtCompound cloneWorldNbt(DynamicRegistryManager paramDynamicRegistryManager, @Nullable NbtCompound paramNbtCompound);
/*     */   
/*     */   boolean isHardcore();
/*     */   
/*     */   int getVersion();
/*     */   
/*     */   String getLevelName();
/*     */   
/*     */   GameMode getGameMode();
/*     */   
/*     */   void setGameMode(GameMode paramGameMode);
/*     */   
/*     */   boolean areCommandsAllowed();
/*     */   
/*     */   Difficulty getDifficulty();
/*     */   
/*     */   void setDifficulty(Difficulty paramDifficulty);
/*     */   
/*     */   boolean isDifficultyLocked();
/*     */   
/*     */   void setDifficultyLocked(boolean paramBoolean);
/*     */   
/*     */   GameRules getGameRules();
/*     */   
/*     */   @Nullable
/*     */   NbtCompound getPlayerData();
/*     */   
/*     */   EnderDragonFight.Data getDragonFight();
/*     */   
/*     */   void setDragonFight(EnderDragonFight.Data paramData);
/*     */   
/*     */   GeneratorOptions getGeneratorOptions();
/*     */   
/*     */   boolean isFlatWorld();
/*     */   
/*     */   boolean isDebugWorld();
/*     */   
/*     */   Lifecycle getLifecycle();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SaveProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */