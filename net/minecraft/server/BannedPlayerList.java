/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import java.io.File;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class BannedPlayerList extends ServerConfigList<GameProfile, BannedPlayerEntry> {
/*    */   public BannedPlayerList(File file) {
/* 10 */     super(file);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ServerConfigEntry<GameProfile> fromJson(JsonObject json) {
/* 15 */     return new BannedPlayerEntry(json);
/*    */   }
/*    */   
/*    */   public boolean contains(GameProfile profile) {
/* 19 */     return contains(profile);
/*    */   }
/*    */ 
/*    */   
/*    */   public String[] getNames() {
/* 24 */     return (String[])values().stream().map(ServerConfigEntry::getKey).filter(Objects::nonNull).map(GameProfile::getName).toArray(i -> new String[i]);
/*    */   }
/*    */   
/*    */   protected String toString(GameProfile gameProfile) {
/* 28 */     return gameProfile.getId().toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\BannedPlayerList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */