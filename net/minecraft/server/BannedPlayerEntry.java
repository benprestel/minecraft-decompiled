/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import java.util.Date;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BannedPlayerEntry extends BanEntry<GameProfile> {
/*    */   public BannedPlayerEntry(@Nullable GameProfile profile) {
/* 12 */     this(profile, null, null, null, null);
/*    */   }
/*    */   
/*    */   public BannedPlayerEntry(@Nullable GameProfile profile, @Nullable Date created, @Nullable String source, @Nullable Date expiry, @Nullable String reason) {
/* 16 */     super(profile, created, source, expiry, reason);
/*    */   }
/*    */   
/*    */   public BannedPlayerEntry(JsonObject json) {
/* 20 */     super(profileFromJson(json), json);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void write(JsonObject json) {
/* 25 */     if (getKey() == null)
/* 26 */       return;  json.addProperty("uuid", getKey().getId().toString());
/* 27 */     json.addProperty("name", getKey().getName());
/* 28 */     super.write(json);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text toText() {
/* 34 */     GameProfile gameProfile = getKey();
/* 35 */     return (gameProfile != null) ? (Text)Text.literal(gameProfile.getName()) : (Text)Text.translatable("commands.banlist.entry.unknown");
/*    */   }
/*    */   @Nullable
/*    */   private static GameProfile profileFromJson(JsonObject json) {
/*    */     UUID uUID;
/* 40 */     if (!json.has("uuid") || !json.has("name"))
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
/* 52 */       return null; }  String string = json.get("uuid").getAsString(); try { uUID = UUID.fromString(string); } catch (Throwable throwable) { return null; }  return new GameProfile(uUID, json.get("name").getAsString());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\BannedPlayerEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */