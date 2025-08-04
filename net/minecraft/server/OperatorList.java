/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import java.io.File;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class OperatorList extends ServerConfigList<GameProfile, OperatorEntry> {
/*    */   public OperatorList(File file) {
/* 10 */     super(file);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ServerConfigEntry<GameProfile> fromJson(JsonObject json) {
/* 15 */     return new OperatorEntry(json);
/*    */   }
/*    */ 
/*    */   
/*    */   public String[] getNames() {
/* 20 */     return (String[])values().stream().map(ServerConfigEntry::getKey).filter(Objects::nonNull).map(GameProfile::getName).toArray(i -> new String[i]);
/*    */   }
/*    */   
/*    */   public boolean canBypassPlayerLimit(GameProfile profile) {
/* 24 */     OperatorEntry operatorEntry = get(profile);
/* 25 */     return (operatorEntry != null) ? operatorEntry.canBypassPlayerLimit() : false;
/*    */   }
/*    */   
/*    */   protected String toString(GameProfile gameProfile) {
/* 29 */     return gameProfile.getId().toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\OperatorList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */