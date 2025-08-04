/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.authlib.ProfileLookupCallback;
/*    */ import java.util.Date;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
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
/*    */ class null
/*    */   implements ProfileLookupCallback
/*    */ {
/*    */   null(MinecraftServer minecraftServer, Map map, BannedPlayerList bannedPlayerList) {}
/*    */   
/*    */   public void onProfileLookupSucceeded(GameProfile profile) {
/* 77 */     this.field_14331.getUserCache().add(profile);
/* 78 */     String[] strings = (String[])this.field_14330.get(profile.getName().toLowerCase(Locale.ROOT));
/* 79 */     if (strings == null) {
/* 80 */       ServerConfigHandler.LOGGER.warn("Could not convert user banlist entry for {}", profile.getName());
/* 81 */       throw new ServerConfigHandler.ServerConfigException("Profile not in the conversionlist");
/*    */     } 
/* 83 */     Date date = (strings.length > 1) ? ServerConfigHandler.parseDate(strings[1], null) : null;
/* 84 */     String string = (strings.length > 2) ? strings[2] : null;
/* 85 */     Date date2 = (strings.length > 3) ? ServerConfigHandler.parseDate(strings[3], null) : null;
/* 86 */     String string2 = (strings.length > 4) ? strings[4] : null;
/* 87 */     this.field_14329.add(new BannedPlayerEntry(profile, date, string, date2, string2));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onProfileLookupFailed(String string, Exception exception) {
/* 93 */     ServerConfigHandler.LOGGER.warn("Could not lookup user banlist entry for {}", string, exception);
/* 94 */     if (!(exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException))
/* 95 */       throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerConfigHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */