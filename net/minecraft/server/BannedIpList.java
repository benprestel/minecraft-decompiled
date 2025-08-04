/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import java.io.File;
/*    */ import java.net.SocketAddress;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BannedIpList extends ServerConfigList<String, BannedIpEntry> {
/*    */   public BannedIpList(File file) {
/* 10 */     super(file);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ServerConfigEntry<String> fromJson(JsonObject json) {
/* 15 */     return new BannedIpEntry(json);
/*    */   }
/*    */   
/*    */   public boolean isBanned(SocketAddress ip) {
/* 19 */     String string = stringifyAddress(ip);
/* 20 */     return contains(string);
/*    */   }
/*    */   
/*    */   public boolean isBanned(String ip) {
/* 24 */     return contains(ip);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public BannedIpEntry get(SocketAddress address) {
/* 29 */     String string = stringifyAddress(address);
/* 30 */     return get(string);
/*    */   }
/*    */   
/*    */   private String stringifyAddress(SocketAddress address) {
/* 34 */     String string = address.toString();
/* 35 */     if (string.contains("/")) {
/* 36 */       string = string.substring(string.indexOf('/') + 1);
/*    */     }
/*    */     
/* 39 */     if (string.contains(":")) {
/* 40 */       string = string.substring(0, string.indexOf(':'));
/*    */     }
/*    */     
/* 43 */     return string;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\BannedIpList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */