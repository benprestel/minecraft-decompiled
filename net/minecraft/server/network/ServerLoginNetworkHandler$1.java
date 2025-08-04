/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
/*     */ import com.mojang.authlib.yggdrasil.ProfileResult;
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Uuids;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends Thread
/*     */ {
/*     */   null(ServerLoginNetworkHandler serverLoginNetworkHandler, String string, String string2) {
/* 202 */     super(string);
/*     */   } public void run() {
/* 204 */     String string = Objects.<String>requireNonNull(this.field_14176.profileName, "Player name not initialized");
/*     */     
/*     */     try {
/* 207 */       ProfileResult profileResult = this.field_14176.server.getSessionService().hasJoinedServer(string, this.field_26900, getClientAddress());
/* 208 */       if (profileResult != null) {
/* 209 */         GameProfile gameProfile = profileResult.profile();
/* 210 */         ServerLoginNetworkHandler.LOGGER.info("UUID of player {} is {}", gameProfile.getName(), gameProfile.getId());
/* 211 */         this.field_14176.startVerify(gameProfile);
/* 212 */       } else if (this.field_14176.server.isSingleplayer()) {
/* 213 */         ServerLoginNetworkHandler.LOGGER.warn("Failed to verify username but will let them in anyway!");
/* 214 */         this.field_14176.startVerify(Uuids.getOfflinePlayerProfile(string));
/*     */       } else {
/* 216 */         this.field_14176.disconnect((Text)Text.translatable("multiplayer.disconnect.unverified_username"));
/* 217 */         ServerLoginNetworkHandler.LOGGER.error("Username '{}' tried to join with an invalid session", string);
/*     */       } 
/* 219 */     } catch (AuthenticationUnavailableException authenticationUnavailableException) {
/* 220 */       if (this.field_14176.server.isSingleplayer()) {
/* 221 */         ServerLoginNetworkHandler.LOGGER.warn("Authentication servers are down but will let them in anyway!");
/* 222 */         this.field_14176.startVerify(Uuids.getOfflinePlayerProfile(string));
/*     */       } else {
/* 224 */         this.field_14176.disconnect((Text)Text.translatable("multiplayer.disconnect.authservers_down"));
/* 225 */         ServerLoginNetworkHandler.LOGGER.error("Couldn't verify username because servers are unavailable");
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private InetAddress getClientAddress() {
/* 232 */     SocketAddress socketAddress = this.field_14176.connection.getAddress();
/* 233 */     return (this.field_14176.server.shouldPreventProxyConnections() && socketAddress instanceof InetSocketAddress) ? ((InetSocketAddress)socketAddress).getAddress() : null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerLoginNetworkHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */