/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.channel.ChannelFutureListener;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.DisconnectionInfo;
/*     */ import net.minecraft.network.NetworkThreadUtils;
/*     */ import net.minecraft.network.PacketCallbacks;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.CustomClickActionC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
/*     */ import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.util.thread.ThreadExecutor;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ServerCommonNetworkHandler
/*     */   implements ServerCommonPacketListener
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final int KEEP_ALIVE_INTERVAL = 15000;
/*     */   private static final int TRANSITION_TIMEOUT = 15000;
/*     */   private static final Text TIMEOUT_TEXT = (Text)Text.translatable("disconnect.timeout");
/*     */   static final Text UNEXPECTED_QUERY_RESPONSE_TEXT = (Text)Text.translatable("multiplayer.disconnect.unexpected_query_response");
/*     */   protected final MinecraftServer server;
/*     */   protected final ClientConnection connection;
/*     */   
/*     */   public ServerCommonNetworkHandler(MinecraftServer server, ClientConnection connection, ConnectedClientData clientData) {
/*  51 */     this.transitioning = false; this.flushDisabled = false; this.server = server;
/*  52 */     this.connection = connection;
/*  53 */     this.lastKeepAliveTime = Util.getMeasuringTimeMs();
/*  54 */     this.latency = clientData.latency();
/*  55 */     this.transferred = clientData.transferred();
/*     */   }
/*     */   private final boolean transferred; private long lastKeepAliveTime; private boolean waitingForKeepAlive; private long keepAliveId; private long transitionStartTime; private boolean transitioning; private int latency; private volatile boolean flushDisabled;
/*     */   private void markTransitionTime() {
/*  59 */     if (!this.transitioning) {
/*  60 */       this.transitionStartTime = Util.getMeasuringTimeMs();
/*  61 */       this.transitioning = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDisconnected(DisconnectionInfo info) {
/*  67 */     if (isHost()) {
/*  68 */       LOGGER.info("Stopping singleplayer server as player logged out");
/*  69 */       this.server.stop(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPacketException(Packet packet, Exception exception) throws CrashException {
/*  75 */     super.onPacketException(packet, exception);
/*  76 */     this.server.onPacketException(exception, packet.getPacketType());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onKeepAlive(KeepAliveC2SPacket packet) {
/*  81 */     if (this.waitingForKeepAlive && packet.getId() == this.keepAliveId) {
/*  82 */       int i = (int)(Util.getMeasuringTimeMs() - this.lastKeepAliveTime);
/*  83 */       this.latency = (this.latency * 3 + i) / 4;
/*  84 */       this.waitingForKeepAlive = false;
/*  85 */     } else if (!isHost()) {
/*  86 */       disconnect(TIMEOUT_TEXT);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPong(CommonPongC2SPacket packet) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void onCustomPayload(CustomPayloadC2SPacket packet) {}
/*     */ 
/*     */   
/*     */   public void onCustomClickAction(CustomClickActionC2SPacket packet) {
/* 100 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, (ThreadExecutor)this.server);
/* 101 */     this.server.handleCustomClickAction(packet.id(), packet.payload());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onResourcePackStatus(ResourcePackStatusC2SPacket packet) {
/* 106 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, (ThreadExecutor)this.server);
/* 107 */     if (packet.status() == ResourcePackStatusC2SPacket.Status.DECLINED && this.server.requireResourcePack()) {
/* 108 */       LOGGER.info("Disconnecting {} due to resource pack {} rejection", getProfile().getName(), packet.id());
/* 109 */       disconnect((Text)Text.translatable("multiplayer.requiredTexturePrompt.disconnect"));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onCookieResponse(CookieResponseC2SPacket packet) {
/* 115 */     disconnect(UNEXPECTED_QUERY_RESPONSE_TEXT);
/*     */   }
/*     */   
/*     */   protected void baseTick() {
/* 119 */     Profilers.get().push("keepAlive");
/* 120 */     long l = Util.getMeasuringTimeMs();
/* 121 */     if (!isHost() && l - this.lastKeepAliveTime >= 15000L) {
/* 122 */       if (this.waitingForKeepAlive) {
/* 123 */         disconnect(TIMEOUT_TEXT);
/* 124 */       } else if (checkTransitionTimeout(l)) {
/* 125 */         this.waitingForKeepAlive = true;
/* 126 */         this.lastKeepAliveTime = l;
/* 127 */         this.keepAliveId = l;
/* 128 */         sendPacket((Packet<?>)new KeepAliveS2CPacket(this.keepAliveId));
/*     */       } 
/*     */     }
/*     */     
/* 132 */     Profilers.get().pop();
/*     */   }
/*     */   
/*     */   private boolean checkTransitionTimeout(long time) {
/* 136 */     if (this.transitioning) {
/* 137 */       if (time - this.transitionStartTime >= 15000L) {
/* 138 */         disconnect(TIMEOUT_TEXT);
/*     */       }
/*     */       
/* 141 */       return false;
/*     */     } 
/* 143 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void disableFlush() {
/* 148 */     this.flushDisabled = true;
/*     */   }
/*     */   
/*     */   public void enableFlush() {
/* 152 */     this.flushDisabled = false;
/* 153 */     this.connection.flush();
/*     */   }
/*     */   
/*     */   public void sendPacket(Packet<?> packet) {
/* 157 */     send(packet, null);
/*     */   }
/*     */   
/*     */   public void send(Packet<?> packet, @Nullable ChannelFutureListener channelFutureListener) {
/* 161 */     if (packet.transitionsNetworkState()) {
/* 162 */       markTransitionTime();
/*     */     }
/*     */     
/* 165 */     boolean bl = (!this.flushDisabled || !this.server.isOnThread());
/*     */     
/*     */     try {
/* 168 */       this.connection.send(packet, channelFutureListener, bl);
/* 169 */     } catch (Throwable throwable) {
/* 170 */       CrashReport crashReport = CrashReport.create(throwable, "Sending packet");
/* 171 */       CrashReportSection crashReportSection = crashReport.addElement("Packet being sent");
/* 172 */       crashReportSection.add("Packet class", () -> packet.getClass().getCanonicalName());
/* 173 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void disconnect(Text reason) {
/* 178 */     disconnect(new DisconnectionInfo(reason));
/*     */   }
/*     */   
/*     */   public void disconnect(DisconnectionInfo disconnectionInfo) {
/* 182 */     this.connection.send((Packet)new DisconnectS2CPacket(disconnectionInfo.reason()), PacketCallbacks.always(() -> this.connection.disconnect(disconnectionInfo)));
/* 183 */     this.connection.tryDisableAutoRead();
/* 184 */     Objects.requireNonNull(this.connection); this.server.submitAndJoin(this.connection::handleDisconnection);
/*     */   }
/*     */   
/*     */   protected boolean isHost() {
/* 188 */     return this.server.isHost(getProfile());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public GameProfile getDebugProfile() {
/* 195 */     return getProfile();
/*     */   }
/*     */   
/*     */   public int getLatency() {
/* 199 */     return this.latency;
/*     */   }
/*     */   
/*     */   protected ConnectedClientData createClientData(SyncedClientOptions syncedOptions) {
/* 203 */     return new ConnectedClientData(getProfile(), this.latency, syncedOptions, this.transferred);
/*     */   }
/*     */   
/*     */   protected abstract GameProfile getProfile();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerCommonNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */