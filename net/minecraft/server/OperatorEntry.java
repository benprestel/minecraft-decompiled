/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import java.util.UUID;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class OperatorEntry extends ServerConfigEntry<GameProfile> {
/*    */   private final int permissionLevel;
/*    */   private final boolean bypassPlayerLimit;
/*    */   
/*    */   public OperatorEntry(GameProfile profile, int permissionLevel, boolean bypassPlayerLimit) {
/* 13 */     super(profile);
/* 14 */     this.permissionLevel = permissionLevel;
/* 15 */     this.bypassPlayerLimit = bypassPlayerLimit;
/*    */   }
/*    */   
/*    */   public OperatorEntry(JsonObject json) {
/* 19 */     super(getProfileFromJson(json));
/* 20 */     this.permissionLevel = json.has("level") ? json.get("level").getAsInt() : 0;
/* 21 */     this.bypassPlayerLimit = (json.has("bypassesPlayerLimit") && json.get("bypassesPlayerLimit").getAsBoolean());
/*    */   }
/*    */   
/*    */   public int getPermissionLevel() {
/* 25 */     return this.permissionLevel;
/*    */   }
/*    */   
/*    */   public boolean canBypassPlayerLimit() {
/* 29 */     return this.bypassPlayerLimit;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void write(JsonObject json) {
/* 34 */     if (getKey() == null)
/* 35 */       return;  json.addProperty("uuid", getKey().getId().toString());
/* 36 */     json.addProperty("name", getKey().getName());
/* 37 */     json.addProperty("level", Integer.valueOf(this.permissionLevel));
/* 38 */     json.addProperty("bypassesPlayerLimit", Boolean.valueOf(this.bypassPlayerLimit));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static GameProfile getProfileFromJson(JsonObject json) {
/*    */     UUID uUID;
/* 44 */     if (!json.has("uuid") || !json.has("name"))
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
/* 56 */       return null; }  String string = json.get("uuid").getAsString(); try { uUID = UUID.fromString(string); } catch (Throwable throwable) { return null; }  return new GameProfile(uUID, json.get("name").getAsString());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\OperatorEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */