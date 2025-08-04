/*     */ package net.minecraft.server;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.io.Files;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.ProfileLookupCallback;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.text.ParseException;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.server.dedicated.MinecraftDedicatedServer;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ServerConfigHandler
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final File BANNED_IPS_FILE = new File("banned-ips.txt");
/*     */   public static final File BANNED_PLAYERS_FILE = new File("banned-players.txt");
/*     */   public static final File OPERATORS_FILE = new File("ops.txt");
/*     */   public static final File WHITE_LIST_FILE = new File("white-list.txt");
/*     */   
/*     */   static List<String> processSimpleListFile(File file, Map<String, String[]> valueMap) throws IOException {
/*  36 */     List<String> list = Files.readLines(file, StandardCharsets.UTF_8);
/*     */     
/*  38 */     for (String string : list) {
/*  39 */       string = string.trim();
/*  40 */       if (string.startsWith("#") || string.length() < 1)
/*  41 */         continue;  String[] strings = string.split("\\|");
/*  42 */       valueMap.put(strings[0].toLowerCase(Locale.ROOT), strings);
/*     */     } 
/*     */ 
/*     */     
/*  46 */     return list;
/*     */   }
/*     */   
/*     */   private static void lookupProfile(MinecraftServer server, Collection<String> bannedPlayers, ProfileLookupCallback callback) {
/*  50 */     String[] strings = (String[])bannedPlayers.stream().filter(playerName -> !StringHelper.isEmpty(playerName)).toArray(i -> new String[i]);
/*  51 */     if (server.isOnlineMode()) {
/*  52 */       server.getGameProfileRepo().findProfilesByNames(strings, callback);
/*     */     } else {
/*  54 */       for (String string : strings) {
/*  55 */         callback.onProfileLookupSucceeded(Uuids.getOfflinePlayerProfile(string));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean convertBannedPlayers(MinecraftServer server) {
/*  61 */     BannedPlayerList bannedPlayerList = new BannedPlayerList(PlayerManager.BANNED_PLAYERS_FILE);
/*  62 */     if (BANNED_PLAYERS_FILE.exists() && BANNED_PLAYERS_FILE.isFile()) {
/*  63 */       if (bannedPlayerList.getFile().exists()) {
/*     */         try {
/*  65 */           bannedPlayerList.load();
/*  66 */         } catch (IOException iOException) {
/*  67 */           LOGGER.warn("Could not load existing file {}", bannedPlayerList.getFile().getName(), iOException);
/*     */         } 
/*     */       }
/*     */       
/*     */       try {
/*  72 */         Map<String, String[]> map = Maps.newHashMap();
/*  73 */         processSimpleListFile(BANNED_PLAYERS_FILE, map);
/*  74 */         ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(server, map, bannedPlayerList)
/*     */           {
/*     */             public void onProfileLookupSucceeded(GameProfile profile) {
/*  77 */               this.field_14331.getUserCache().add(profile);
/*  78 */               String[] strings = (String[])this.field_14330.get(profile.getName().toLowerCase(Locale.ROOT));
/*  79 */               if (strings == null) {
/*  80 */                 ServerConfigHandler.LOGGER.warn("Could not convert user banlist entry for {}", profile.getName());
/*  81 */                 throw new ServerConfigHandler.ServerConfigException("Profile not in the conversionlist");
/*     */               } 
/*  83 */               Date date = (strings.length > 1) ? ServerConfigHandler.parseDate(strings[1], null) : null;
/*  84 */               String string = (strings.length > 2) ? strings[2] : null;
/*  85 */               Date date2 = (strings.length > 3) ? ServerConfigHandler.parseDate(strings[3], null) : null;
/*  86 */               String string2 = (strings.length > 4) ? strings[4] : null;
/*  87 */               this.field_14329.add(new BannedPlayerEntry(profile, date, string, date2, string2));
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void onProfileLookupFailed(String string, Exception exception) {
/*  93 */               ServerConfigHandler.LOGGER.warn("Could not lookup user banlist entry for {}", string, exception);
/*  94 */               if (!(exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException)) {
/*  95 */                 throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception);
/*     */               }
/*     */             }
/*     */           };
/*  99 */         lookupProfile(server, map.keySet(), profileLookupCallback);
/* 100 */         bannedPlayerList.save();
/* 101 */         markFileConverted(BANNED_PLAYERS_FILE);
/*     */       }
/* 103 */       catch (IOException iOException) {
/* 104 */         LOGGER.warn("Could not read old user banlist to convert it!", iOException);
/* 105 */         return false;
/* 106 */       } catch (ServerConfigException serverConfigException) {
/* 107 */         LOGGER.error("Conversion failed, please try again later", serverConfigException);
/* 108 */         return false;
/*     */       }  return true;
/*     */     } 
/* 111 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean convertBannedIps(MinecraftServer server) {
/* 116 */     BannedIpList bannedIpList = new BannedIpList(PlayerManager.BANNED_IPS_FILE);
/* 117 */     if (BANNED_IPS_FILE.exists() && BANNED_IPS_FILE.isFile()) {
/* 118 */       if (bannedIpList.getFile().exists()) {
/*     */         try {
/* 120 */           bannedIpList.load();
/* 121 */         } catch (IOException iOException) {
/* 122 */           LOGGER.warn("Could not load existing file {}", bannedIpList.getFile().getName(), iOException);
/*     */         } 
/*     */       }
/*     */       
/*     */       try {
/* 127 */         Map<String, String[]> map = Maps.newHashMap();
/* 128 */         processSimpleListFile(BANNED_IPS_FILE, map);
/*     */         
/* 130 */         for (String string : map.keySet()) {
/* 131 */           String[] strings = map.get(string);
/* 132 */           Date date = (strings.length > 1) ? parseDate(strings[1], null) : null;
/* 133 */           String string2 = (strings.length > 2) ? strings[2] : null;
/* 134 */           Date date2 = (strings.length > 3) ? parseDate(strings[3], null) : null;
/* 135 */           String string3 = (strings.length > 4) ? strings[4] : null;
/* 136 */           bannedIpList.add(new BannedIpEntry(string, date, string2, date2, string3));
/*     */         } 
/*     */         
/* 139 */         bannedIpList.save();
/* 140 */         markFileConverted(BANNED_IPS_FILE);
/*     */       }
/* 142 */       catch (IOException iOException) {
/* 143 */         LOGGER.warn("Could not parse old ip banlist to convert it!", iOException);
/* 144 */         return false;
/*     */       }  return true;
/*     */     } 
/* 147 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean convertOperators(MinecraftServer server) {
/* 152 */     OperatorList operatorList = new OperatorList(PlayerManager.OPERATORS_FILE);
/* 153 */     if (OPERATORS_FILE.exists() && OPERATORS_FILE.isFile()) {
/* 154 */       if (operatorList.getFile().exists()) {
/*     */         try {
/* 156 */           operatorList.load();
/* 157 */         } catch (IOException iOException) {
/* 158 */           LOGGER.warn("Could not load existing file {}", operatorList.getFile().getName(), iOException);
/*     */         } 
/*     */       }
/*     */       
/*     */       try {
/* 163 */         List<String> list = Files.readLines(OPERATORS_FILE, StandardCharsets.UTF_8);
/* 164 */         ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(server, operatorList)
/*     */           {
/*     */             public void onProfileLookupSucceeded(GameProfile profile) {
/* 167 */               this.field_14332.getUserCache().add(profile);
/* 168 */               this.field_14333.add(new OperatorEntry(profile, this.field_14332.getOpPermissionLevel(), false));
/*     */             }
/*     */ 
/*     */             
/*     */             public void onProfileLookupFailed(String string, Exception exception) {
/* 173 */               ServerConfigHandler.LOGGER.warn("Could not lookup oplist entry for {}", string, exception);
/* 174 */               if (!(exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException)) {
/* 175 */                 throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception);
/*     */               }
/*     */             }
/*     */           };
/* 179 */         lookupProfile(server, list, profileLookupCallback);
/* 180 */         operatorList.save();
/* 181 */         markFileConverted(OPERATORS_FILE);
/*     */       }
/* 183 */       catch (IOException iOException) {
/* 184 */         LOGGER.warn("Could not read old oplist to convert it!", iOException);
/* 185 */         return false;
/* 186 */       } catch (ServerConfigException serverConfigException) {
/* 187 */         LOGGER.error("Conversion failed, please try again later", serverConfigException);
/* 188 */         return false;
/*     */       }  return true;
/*     */     } 
/* 191 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean convertWhitelist(MinecraftServer server) {
/* 196 */     Whitelist whitelist = new Whitelist(PlayerManager.WHITELIST_FILE);
/* 197 */     if (WHITE_LIST_FILE.exists() && WHITE_LIST_FILE.isFile()) {
/* 198 */       if (whitelist.getFile().exists()) {
/*     */         try {
/* 200 */           whitelist.load();
/* 201 */         } catch (IOException iOException) {
/* 202 */           LOGGER.warn("Could not load existing file {}", whitelist.getFile().getName(), iOException);
/*     */         } 
/*     */       }
/*     */       
/*     */       try {
/* 207 */         List<String> list = Files.readLines(WHITE_LIST_FILE, StandardCharsets.UTF_8);
/* 208 */         ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(server, whitelist)
/*     */           {
/*     */             public void onProfileLookupSucceeded(GameProfile profile) {
/* 211 */               this.field_14335.getUserCache().add(profile);
/* 212 */               this.field_14334.add(new WhitelistEntry(profile));
/*     */             }
/*     */ 
/*     */             
/*     */             public void onProfileLookupFailed(String string, Exception exception) {
/* 217 */               ServerConfigHandler.LOGGER.warn("Could not lookup user whitelist entry for {}", string, exception);
/* 218 */               if (!(exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException)) {
/* 219 */                 throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception);
/*     */               }
/*     */             }
/*     */           };
/* 223 */         lookupProfile(server, list, profileLookupCallback);
/* 224 */         whitelist.save();
/* 225 */         markFileConverted(WHITE_LIST_FILE);
/*     */       }
/* 227 */       catch (IOException iOException) {
/* 228 */         LOGGER.warn("Could not read old whitelist to convert it!", iOException);
/* 229 */         return false;
/* 230 */       } catch (ServerConfigException serverConfigException) {
/* 231 */         LOGGER.error("Conversion failed, please try again later", serverConfigException);
/* 232 */         return false;
/*     */       }  return true;
/*     */     } 
/* 235 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static UUID getPlayerUuidByName(MinecraftServer server, String name) {
/* 241 */     if (StringHelper.isEmpty(name) || name.length() > 16)
/*     */       
/*     */       try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 266 */         return UUID.fromString(name);
/* 267 */       } catch (IllegalArgumentException illegalArgumentException) {
/* 268 */         return null;
/*     */       }   Optional<UUID> optional = server.getUserCache().findByName(name).map(GameProfile::getId); if (optional.isPresent())
/*     */       return optional.get();  if (server.isSingleplayer() || !server.isOnlineMode())
/*     */       return Uuids.getOfflinePlayerUuid(name);  List<GameProfile> list = Lists.newArrayList(); ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(server, list) {
/*     */         public void onProfileLookupSucceeded(GameProfile profile) { this.field_14336.getUserCache().add(profile); this.field_14337.add(profile); } public void onProfileLookupFailed(String string, Exception exception) { ServerConfigHandler.LOGGER.warn("Could not lookup user whitelist entry for {}", string, exception); }
/*     */       }; lookupProfile(server, Lists.newArrayList((Object[])new String[] { name }, ), profileLookupCallback);
/* 274 */     return !list.isEmpty() ? ((GameProfile)list.get(0)).getId() : null; } public static boolean convertPlayerFiles(MinecraftDedicatedServer minecraftServer) { File file = getLevelPlayersFolder((MinecraftServer)minecraftServer);
/* 275 */     File file2 = new File(file.getParentFile(), "playerdata");
/* 276 */     File file3 = new File(file.getParentFile(), "unknownplayers");
/* 277 */     if (!file.exists() || !file.isDirectory())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 345 */       return true;
/*     */     } File[] files = file.listFiles(); List<String> list = Lists.newArrayList(); for (File file4 : files) { String string = file4.getName(); if (string.toLowerCase(Locale.ROOT).endsWith(".dat")) { String string2 = string.substring(0, string.length() - ".dat".length()); if (!string2.isEmpty()) list.add(string2);  }  }  try { String[] strings = list.<String>toArray(new String[list.size()]); ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(minecraftServer, file2, file3, file, strings) {
/*     */           public void onProfileLookupSucceeded(GameProfile gameProfile) { this.field_14341.getUserCache().add(gameProfile); UUID uUID = gameProfile.getId(); convertPlayerFile(this.field_14342, getPlayerFileName(gameProfile.getName()), uUID.toString()); }
/*     */           public void onProfileLookupFailed(String string, Exception exception) { ServerConfigHandler.LOGGER.warn("Could not lookup user uuid for {}", string, exception); if (exception instanceof com.mojang.authlib.yggdrasil.ProfileNotFoundException) { String string2 = getPlayerFileName(string); convertPlayerFile(this.field_14339, string2, string2); } else { throw new ServerConfigHandler.ServerConfigException("Could not request user " + string + " from backend systems", exception); }  } private void convertPlayerFile(File playerDataFolder, String fileName, String uuid) { File file = new File(this.field_14338, fileName + ".dat"); File file2 = new File(playerDataFolder, uuid + ".dat"); ServerConfigHandler.createDirectory(playerDataFolder); if (!file.renameTo(file2)) throw new ServerConfigHandler.ServerConfigException("Could not convert file for " + fileName);  } private String getPlayerFileName(String string) { String string2 = null; for (String string3 : this.field_14340) { if (string3 != null && string3.equalsIgnoreCase(string)) { string2 = string3; break; }  }  if (string2 == null)
/*     */               throw new ServerConfigHandler.ServerConfigException("Could not find the filename for " + string + " anymore");  return string2; }
/* 350 */         }; lookupProfile((MinecraftServer)minecraftServer, Lists.newArrayList((Object[])strings), profileLookupCallback); } catch (ServerConfigException serverConfigException) { LOGGER.error("Conversion failed, please try again later", serverConfigException); return false; }  return true; } static void createDirectory(File directory) { if (directory.exists()) {
/* 351 */       if (directory.isDirectory())
/* 352 */         return;  throw new ServerConfigException("Can't create directory " + directory.getName() + " in world save directory.");
/*     */     } 
/* 354 */     if (!directory.mkdirs()) {
/* 355 */       throw new ServerConfigException("Can't create directory " + directory.getName() + " in world save directory.");
/*     */     } }
/*     */ 
/*     */   
/*     */   public static boolean checkSuccess(MinecraftServer server) {
/* 360 */     bl = checkListConversionSuccess();
/* 361 */     return (bl && checkPlayerConversionSuccess(server));
/*     */   }
/*     */   
/*     */   private static boolean checkListConversionSuccess() {
/* 365 */     boolean bl = false;
/* 366 */     if (BANNED_PLAYERS_FILE.exists() && BANNED_PLAYERS_FILE.isFile()) {
/* 367 */       bl = true;
/*     */     }
/*     */     
/* 370 */     boolean bl2 = false;
/* 371 */     if (BANNED_IPS_FILE.exists() && BANNED_IPS_FILE.isFile()) {
/* 372 */       bl2 = true;
/*     */     }
/*     */     
/* 375 */     boolean bl3 = false;
/* 376 */     if (OPERATORS_FILE.exists() && OPERATORS_FILE.isFile()) {
/* 377 */       bl3 = true;
/*     */     }
/*     */     
/* 380 */     boolean bl4 = false;
/* 381 */     if (WHITE_LIST_FILE.exists() && WHITE_LIST_FILE.isFile()) {
/* 382 */       bl4 = true;
/*     */     }
/*     */     
/* 385 */     if (bl || bl2 || bl3 || bl4) {
/*     */ 
/*     */       
/* 388 */       LOGGER.warn("**** FAILED TO START THE SERVER AFTER ACCOUNT CONVERSION!");
/* 389 */       LOGGER.warn("** please remove the following files and restart the server:");
/* 390 */       if (bl) {
/* 391 */         LOGGER.warn("* {}", BANNED_PLAYERS_FILE.getName());
/*     */       }
/*     */       
/* 394 */       if (bl2) {
/* 395 */         LOGGER.warn("* {}", BANNED_IPS_FILE.getName());
/*     */       }
/*     */       
/* 398 */       if (bl3) {
/* 399 */         LOGGER.warn("* {}", OPERATORS_FILE.getName());
/*     */       }
/*     */       
/* 402 */       if (bl4) {
/* 403 */         LOGGER.warn("* {}", WHITE_LIST_FILE.getName());
/*     */       }
/*     */       
/* 406 */       return false;
/*     */     } 
/*     */     return true;
/*     */   }
/*     */   private static boolean checkPlayerConversionSuccess(MinecraftServer server) {
/* 411 */     File file = getLevelPlayersFolder(server);
/* 412 */     if (file.exists() && file.isDirectory() && ((file.list()).length > 0 || !file.delete())) {
/*     */ 
/*     */       
/* 415 */       LOGGER.warn("**** DETECTED OLD PLAYER DIRECTORY IN THE WORLD SAVE");
/* 416 */       LOGGER.warn("**** THIS USUALLY HAPPENS WHEN THE AUTOMATIC CONVERSION FAILED IN SOME WAY");
/* 417 */       LOGGER.warn("** please restart the server and if the problem persists, remove the directory '{}'", file.getPath());
/* 418 */       return false;
/*     */     } 
/*     */     return true;
/*     */   }
/*     */   private static File getLevelPlayersFolder(MinecraftServer server) {
/* 423 */     return server.getSavePath(WorldSavePath.PLAYERS).toFile();
/*     */   }
/*     */   
/*     */   private static void markFileConverted(File file) {
/* 427 */     File file2 = new File(file.getName() + ".converted");
/* 428 */     file.renameTo(file2);
/*     */   }
/*     */   
/*     */   static Date parseDate(String dateString, Date fallback) {
/*     */     Date date;
/*     */     try {
/* 434 */       date = BanEntry.DATE_FORMAT.parse(dateString);
/* 435 */     } catch (ParseException parseException) {
/* 436 */       date = fallback;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 449 */     return date;
/*     */   }
/*     */   
/*     */   private static class ServerConfigException extends RuntimeException {
/*     */     ServerConfigException(String message, Throwable cause) {
/*     */       super(message, cause);
/*     */     }
/*     */     
/*     */     ServerConfigException(String message) {
/*     */       super(message);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerConfigHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */