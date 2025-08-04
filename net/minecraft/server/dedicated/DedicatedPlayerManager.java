/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.registry.CombinedDynamicRegistries;
/*     */ import net.minecraft.registry.ServerDynamicRegistryType;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.world.PlayerSaveHandler;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DedicatedPlayerManager
/*     */   extends PlayerManager {
/*     */   public DedicatedPlayerManager(MinecraftDedicatedServer server, CombinedDynamicRegistries<ServerDynamicRegistryType> tracker, PlayerSaveHandler saveHandler) {
/*  16 */     super(server, tracker, saveHandler, (server.getProperties()).maxPlayers);
/*  17 */     ServerPropertiesHandler serverPropertiesHandler = server.getProperties();
/*  18 */     setViewDistance(serverPropertiesHandler.viewDistance);
/*  19 */     setSimulationDistance(serverPropertiesHandler.simulationDistance);
/*  20 */     super.setWhitelistEnabled(((Boolean)serverPropertiesHandler.whiteList.get()).booleanValue());
/*  21 */     loadUserBanList();
/*  22 */     saveUserBanList();
/*  23 */     loadIpBanList();
/*  24 */     saveIpBanList();
/*  25 */     loadOpList();
/*  26 */     loadWhitelist();
/*  27 */     saveOpList();
/*  28 */     if (!getWhitelist().getFile().exists())
/*  29 */       saveWhitelist(); 
/*     */   }
/*     */   
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public void setWhitelistEnabled(boolean whitelistEnabled) {
/*  35 */     super.setWhitelistEnabled(whitelistEnabled);
/*  36 */     getServer().setUseWhitelist(whitelistEnabled);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addToOperators(GameProfile profile) {
/*  41 */     super.addToOperators(profile);
/*  42 */     saveOpList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromOperators(GameProfile profile) {
/*  47 */     super.removeFromOperators(profile);
/*  48 */     saveOpList();
/*     */   }
/*     */ 
/*     */   
/*     */   public void reloadWhitelist() {
/*  53 */     loadWhitelist();
/*     */   }
/*     */   
/*     */   private void saveIpBanList() {
/*     */     try {
/*  58 */       getIpBanList().save();
/*  59 */     } catch (IOException iOException) {
/*  60 */       LOGGER.warn("Failed to save ip banlist: ", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void saveUserBanList() {
/*     */     try {
/*  66 */       getUserBanList().save();
/*  67 */     } catch (IOException iOException) {
/*  68 */       LOGGER.warn("Failed to save user banlist: ", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadIpBanList() {
/*     */     try {
/*  74 */       getIpBanList().load();
/*  75 */     } catch (IOException iOException) {
/*  76 */       LOGGER.warn("Failed to load ip banlist: ", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadUserBanList() {
/*     */     try {
/*  82 */       getUserBanList().load();
/*  83 */     } catch (IOException iOException) {
/*  84 */       LOGGER.warn("Failed to load user banlist: ", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadOpList() {
/*     */     try {
/*  90 */       getOpList().load();
/*  91 */     } catch (Exception exception) {
/*  92 */       LOGGER.warn("Failed to load operators list: ", exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void saveOpList() {
/*     */     try {
/*  98 */       getOpList().save();
/*  99 */     } catch (Exception exception) {
/* 100 */       LOGGER.warn("Failed to save operators list: ", exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadWhitelist() {
/*     */     try {
/* 106 */       getWhitelist().load();
/* 107 */     } catch (Exception exception) {
/* 108 */       LOGGER.warn("Failed to load white-list: ", exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void saveWhitelist() {
/*     */     try {
/* 114 */       getWhitelist().save();
/* 115 */     } catch (Exception exception) {
/* 116 */       LOGGER.warn("Failed to save white-list: ", exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWhitelisted(GameProfile profile) {
/* 122 */     return (!isWhitelistEnabled() || isOperator(profile) || getWhitelist().isAllowed(profile));
/*     */   }
/*     */   
/*     */   public MinecraftDedicatedServer getServer() {
/* 126 */     return (MinecraftDedicatedServer)super.getServer();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBypassPlayerLimit(GameProfile profile) {
/* 131 */     return getOpList().canBypassPlayerLimit(profile);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\DedicatedPlayerManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */