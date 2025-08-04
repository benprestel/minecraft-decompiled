/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.primitives.Ints;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
/*     */ import com.mojang.authlib.yggdrasil.ProfileResult;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.math.BigInteger;
/*     */ import java.net.InetAddress;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.security.PrivateKey;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import javax.crypto.Cipher;
/*     */ import javax.crypto.SecretKey;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.DisconnectionInfo;
/*     */ import net.minecraft.network.PacketCallbacks;
/*     */ import net.minecraft.network.encryption.NetworkEncryptionException;
/*     */ import net.minecraft.network.encryption.NetworkEncryptionUtils;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*     */ import net.minecraft.network.listener.TickablePacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
/*     */ import net.minecraft.network.packet.s2c.login.LoginCompressionS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.login.LoginHelloS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.login.LoginSuccessS2CPacket;
/*     */ import net.minecraft.network.state.ConfigurationStates;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.logging.UncaughtExceptionLogger;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class ServerLoginNetworkHandler
/*     */   implements ServerLoginPacketListener, TickablePacketListener
/*     */ {
/*     */   private static final AtomicInteger NEXT_AUTHENTICATOR_THREAD_ID = new AtomicInteger(0);
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int TIMEOUT_TICKS = 600;
/*     */   private final byte[] nonce;
/*     */   final MinecraftServer server;
/*     */   final ClientConnection connection;
/*     */   private volatile State state;
/*     */   private int loginTicks;
/*     */   @Nullable
/*     */   String profileName;
/*     */   @Nullable
/*     */   private GameProfile profile;
/*     */   private final String serverId = "";
/*     */   private final boolean transferred;
/*     */   
/*     */   public ServerLoginNetworkHandler(MinecraftServer server, ClientConnection connection, boolean transferred) {
/*  80 */     this.state = State.HELLO; this.serverId = ""; this.server = server;
/*  81 */     this.connection = connection;
/*  82 */     this.nonce = Ints.toByteArray(Random.create().nextInt());
/*  83 */     this.transferred = transferred;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  88 */     if (this.state == State.VERIFYING) {
/*  89 */       tickVerify(Objects.<GameProfile>requireNonNull(this.profile));
/*     */     }
/*     */     
/*  92 */     if (this.state == State.WAITING_FOR_DUPE_DISCONNECT && !hasPlayerWithId(Objects.<GameProfile>requireNonNull(this.profile))) {
/*  93 */       sendSuccessPacket(this.profile);
/*     */     }
/*     */     
/*  96 */     if (this.loginTicks++ == 600) {
/*  97 */       disconnect((Text)Text.translatable("multiplayer.disconnect.slow_login"));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isConnectionOpen() {
/* 103 */     return this.connection.isOpen();
/*     */   }
/*     */   
/*     */   public void disconnect(Text reason) {
/*     */     try {
/* 108 */       LOGGER.info("Disconnecting {}: {}", getConnectionInfo(), reason.getString());
/* 109 */       this.connection.send((Packet)new LoginDisconnectS2CPacket(reason));
/* 110 */       this.connection.disconnect(reason);
/* 111 */     } catch (Exception exception) {
/* 112 */       LOGGER.error("Error whilst disconnecting player", exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean hasPlayerWithId(GameProfile profile) {
/* 117 */     return (this.server.getPlayerManager().getPlayer(profile.getId()) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDisconnected(DisconnectionInfo info) {
/* 122 */     LOGGER.info("{} lost connection: {}", getConnectionInfo(), info.reason().getString());
/*     */   }
/*     */   
/*     */   public String getConnectionInfo() {
/* 126 */     String string = this.connection.getAddressAsString(this.server.shouldLogIps());
/* 127 */     return (this.profileName != null) ? (this.profileName + " (" + this.profileName + ")") : string;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHello(LoginHelloC2SPacket packet) {
/* 132 */     Validate.validState((this.state == State.HELLO), "Unexpected hello packet", new Object[0]);
/* 133 */     Validate.validState(StringHelper.isValidPlayerName(packet.name()), "Invalid characters in username", new Object[0]);
/* 134 */     this.profileName = packet.name();
/* 135 */     GameProfile gameProfile = this.server.getHostProfile();
/* 136 */     if (gameProfile != null && this.profileName.equalsIgnoreCase(gameProfile.getName())) {
/* 137 */       startVerify(gameProfile); return;
/*     */     } 
/* 139 */     if (this.server.isOnlineMode() && !this.connection.isLocal()) {
/* 140 */       this.state = State.KEY;
/* 141 */       this.connection.send((Packet)new LoginHelloS2CPacket("", this.server.getKeyPair().getPublic().getEncoded(), this.nonce, true));
/*     */     } else {
/* 143 */       startVerify(Uuids.getOfflinePlayerProfile(this.profileName));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void startVerify(GameProfile profile) {
/* 149 */     this.profile = profile;
/* 150 */     this.state = State.VERIFYING;
/*     */   }
/*     */   
/*     */   private void tickVerify(GameProfile profile) {
/* 154 */     PlayerManager playerManager = this.server.getPlayerManager();
/* 155 */     Text text = playerManager.checkCanJoin(this.connection.getAddress(), profile);
/* 156 */     if (text != null) {
/* 157 */       disconnect(text);
/*     */     } else {
/* 159 */       if (this.server.getNetworkCompressionThreshold() >= 0 && !this.connection.isLocal())
/*     */       {
/*     */ 
/*     */         
/* 163 */         this.connection.send((Packet)new LoginCompressionS2CPacket(this.server.getNetworkCompressionThreshold()), PacketCallbacks.always(() -> this.connection.setCompressionThreshold(this.server.getNetworkCompressionThreshold(), true)));
/*     */       }
/*     */ 
/*     */       
/* 167 */       boolean bl = playerManager.disconnectDuplicateLogins(profile);
/* 168 */       if (bl) {
/* 169 */         this.state = State.WAITING_FOR_DUPE_DISCONNECT;
/*     */       } else {
/* 171 */         sendSuccessPacket(profile);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendSuccessPacket(GameProfile profile) {
/* 177 */     this.state = State.PROTOCOL_SWITCHING;
/* 178 */     this.connection.send((Packet)new LoginSuccessS2CPacket(profile));
/*     */   }
/*     */   
/*     */   public void onKey(LoginKeyC2SPacket packet) {
/*     */     String string;
/* 183 */     Validate.validState((this.state == State.KEY), "Unexpected key packet", new Object[0]);
/*     */ 
/*     */     
/*     */     try {
/* 187 */       PrivateKey privateKey = this.server.getKeyPair().getPrivate();
/* 188 */       if (!packet.verifySignedNonce(this.nonce, privateKey)) {
/* 189 */         throw new IllegalStateException("Protocol error");
/*     */       }
/*     */       
/* 192 */       SecretKey secretKey = packet.decryptSecretKey(privateKey);
/* 193 */       Cipher cipher = NetworkEncryptionUtils.cipherFromKey(2, secretKey);
/* 194 */       Cipher cipher2 = NetworkEncryptionUtils.cipherFromKey(1, secretKey);
/* 195 */       string = (new BigInteger(NetworkEncryptionUtils.computeServerId("", this.server.getKeyPair().getPublic(), secretKey))).toString(16);
/* 196 */       this.state = State.AUTHENTICATING;
/* 197 */       this.connection.setupEncryption(cipher, cipher2);
/* 198 */     } catch (NetworkEncryptionException networkEncryptionException) {
/* 199 */       throw new IllegalStateException("Protocol error", networkEncryptionException);
/*     */     } 
/*     */     
/* 202 */     Thread thread = new Thread(this, "User Authenticator #" + NEXT_AUTHENTICATOR_THREAD_ID.incrementAndGet(), string) {
/*     */         public void run() {
/* 204 */           String string = Objects.<String>requireNonNull(this.field_14176.profileName, "Player name not initialized");
/*     */           
/*     */           try {
/* 207 */             ProfileResult profileResult = this.field_14176.server.getSessionService().hasJoinedServer(string, this.field_26900, getClientAddress());
/* 208 */             if (profileResult != null) {
/* 209 */               GameProfile gameProfile = profileResult.profile();
/* 210 */               ServerLoginNetworkHandler.LOGGER.info("UUID of player {} is {}", gameProfile.getName(), gameProfile.getId());
/* 211 */               this.field_14176.startVerify(gameProfile);
/* 212 */             } else if (this.field_14176.server.isSingleplayer()) {
/* 213 */               ServerLoginNetworkHandler.LOGGER.warn("Failed to verify username but will let them in anyway!");
/* 214 */               this.field_14176.startVerify(Uuids.getOfflinePlayerProfile(string));
/*     */             } else {
/* 216 */               this.field_14176.disconnect((Text)Text.translatable("multiplayer.disconnect.unverified_username"));
/* 217 */               ServerLoginNetworkHandler.LOGGER.error("Username '{}' tried to join with an invalid session", string);
/*     */             } 
/* 219 */           } catch (AuthenticationUnavailableException authenticationUnavailableException) {
/* 220 */             if (this.field_14176.server.isSingleplayer()) {
/* 221 */               ServerLoginNetworkHandler.LOGGER.warn("Authentication servers are down but will let them in anyway!");
/* 222 */               this.field_14176.startVerify(Uuids.getOfflinePlayerProfile(string));
/*     */             } else {
/* 224 */               this.field_14176.disconnect((Text)Text.translatable("multiplayer.disconnect.authservers_down"));
/* 225 */               ServerLoginNetworkHandler.LOGGER.error("Couldn't verify username because servers are unavailable");
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/*     */         @Nullable
/*     */         private InetAddress getClientAddress() {
/* 232 */           SocketAddress socketAddress = this.field_14176.connection.getAddress();
/* 233 */           return (this.field_14176.server.shouldPreventProxyConnections() && socketAddress instanceof InetSocketAddress) ? ((InetSocketAddress)socketAddress).getAddress() : null;
/*     */         }
/*     */       };
/*     */ 
/*     */     
/* 238 */     thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionLogger(LOGGER));
/* 239 */     thread.start();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onQueryResponse(LoginQueryResponseC2SPacket packet) {
/* 244 */     disconnect(ServerCommonNetworkHandler.UNEXPECTED_QUERY_RESPONSE_TEXT);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEnterConfiguration(EnterConfigurationC2SPacket packet) {
/* 249 */     Validate.validState((this.state == State.PROTOCOL_SWITCHING), "Unexpected login acknowledgement packet", new Object[0]);
/* 250 */     this.connection.transitionOutbound(ConfigurationStates.S2C);
/* 251 */     ConnectedClientData connectedClientData = ConnectedClientData.createDefault(Objects.<GameProfile>requireNonNull(this.profile), this.transferred);
/* 252 */     ServerConfigurationNetworkHandler serverConfigurationNetworkHandler = new ServerConfigurationNetworkHandler(this.server, this.connection, connectedClientData);
/* 253 */     this.connection.transitionInbound(ConfigurationStates.C2S, (PacketListener)serverConfigurationNetworkHandler);
/* 254 */     serverConfigurationNetworkHandler.sendConfigurations();
/* 255 */     this.state = State.ACCEPTED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) {
/* 260 */     section.add("Login phase", () -> this.state.toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onCookieResponse(CookieResponseC2SPacket packet) {
/* 265 */     disconnect(ServerCommonNetworkHandler.UNEXPECTED_QUERY_RESPONSE_TEXT);
/* 266 */   } private enum State { HELLO, KEY, AUTHENTICATING, NEGOTIATING, VERIFYING, WAITING_FOR_DUPE_DISCONNECT, PROTOCOL_SWITCHING, ACCEPTED; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerLoginNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */