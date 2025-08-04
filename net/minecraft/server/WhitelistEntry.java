/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import java.util.UUID;
/*    */ 
/*    */ public class WhitelistEntry extends ServerConfigEntry<GameProfile> {
/*    */   public WhitelistEntry(GameProfile profile) {
/*  9 */     super(profile);
/*    */   }
/*    */   
/*    */   public WhitelistEntry(JsonObject json) {
/* 13 */     super(profileFromJson(json));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void write(JsonObject json) {
/* 18 */     if (getKey() == null)
/* 19 */       return;  json.addProperty("uuid", (getKey().getId() == null) ? "" : getKey().getId().toString());
/* 20 */     json.addProperty("name", getKey().getName());
/*    */   }
/*    */   
/*    */   private static GameProfile profileFromJson(JsonObject json) {
/*    */     UUID uUID;
/* 25 */     if (!json.has("uuid") || !json.has("name"))
/*    */     {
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
/* 37 */       return null; }  String string = json.get("uuid").getAsString(); try { uUID = UUID.fromString(string); } catch (Throwable throwable) { return null; }  return new GameProfile(uUID, json.get("name").getAsString());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\WhitelistEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */