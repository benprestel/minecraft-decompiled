/*     */ package net.minecraft.server;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.ProfileLookupCallback;
/*     */ import java.io.File;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.server.dedicated.MinecraftDedicatedServer;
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
/*     */ class null
/*     */   implements ProfileLookupCallback
/*     */ {
/*     */   null(MinecraftDedicatedServer minecraftDedicatedServer, File file, File file2, File file3, String[] strings) {}
/*     */   
/*     */   public void onProfileLookupSucceeded(GameProfile gameProfile) {
/* 296 */     this.field_14341.getUserCache().add(gameProfile);
/* 297 */     UUID uUID = gameProfile.getId();
/* 298 */     convertPlayerFile(this.field_14342, getPlayerFileName(gameProfile.getName()), uUID.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onProfileLookupFailed(String string, Exception exception) {
/* 303 */     ServerConfigHandler.LOGGER.warn("Could not lookup user uuid for {}", string, exception);
/* 304 */     if (exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException) {
/* 305 */       String string2 = getPlayerFileName(string);
/* 306 */       convertPlayerFile(this.field_14339, string2, string2);
/*     */     } else {
/* 308 */       throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void convertPlayerFile(File playerDataFolder, String fileName, String uuid) {
/* 313 */     File file = new File(this.field_14338, fileName + ".dat");
/* 314 */     File file2 = new File(playerDataFolder, uuid + ".dat");
/* 315 */     ServerConfigHandler.createDirectory(playerDataFolder);
/* 316 */     if (!file.renameTo(file2)) {
/* 317 */       throw new ServerConfigHandler.ServerConfigException("Could not convert file for " + fileName);
/*     */     }
/*     */   }
/*     */   
/*     */   private String getPlayerFileName(String string) {
/* 322 */     String string2 = null;
/*     */     
/* 324 */     for (String string3 : this.field_14340) {
/* 325 */       if (string3 != null && string3.equalsIgnoreCase(string)) {
/* 326 */         string2 = string3;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 331 */     if (string2 == null) {
/* 332 */       throw new ServerConfigHandler.ServerConfigException("Could not find the filename for " + string + " anymore");
/*     */     }
/* 334 */     return string2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerConfigHandler$5.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */