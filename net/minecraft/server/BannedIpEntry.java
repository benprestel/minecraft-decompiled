/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import java.util.Date;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BannedIpEntry extends BanEntry<String> {
/*    */   public BannedIpEntry(String ip) {
/* 10 */     this(ip, null, null, null, null);
/*    */   }
/*    */   
/*    */   public BannedIpEntry(String ip, @Nullable Date created, @Nullable String source, @Nullable Date expiry, @Nullable String reason) {
/* 14 */     super(ip, created, source, expiry, reason);
/*    */   }
/*    */ 
/*    */   
/*    */   public Text toText() {
/* 19 */     return (Text)Text.literal(String.valueOf(getKey()));
/*    */   }
/*    */   
/*    */   public BannedIpEntry(JsonObject json) {
/* 23 */     super(getIp(json), json);
/*    */   }
/*    */   
/*    */   private static String getIp(JsonObject json) {
/* 27 */     return json.has("ip") ? json.get("ip").getAsString() : null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void write(JsonObject json) {
/* 32 */     if (getKey() == null)
/* 33 */       return;  json.addProperty("ip", getKey());
/* 34 */     super.write(json);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\BannedIpEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */