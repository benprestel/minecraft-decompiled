/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.Queue;
/*     */ import java.util.concurrent.ConcurrentLinkedQueue;
/*     */ import java.util.stream.Stream;
/*     */ import net.fabricmc.fabric.api.networking.v1.FabricServerConfigurationNetworkHandler;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.DisconnectionInfo;
/*     */ import net.minecraft.network.NetworkThreadUtils;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerConfigurationPacketListener;
/*     */ import net.minecraft.network.listener.TickablePacketListener;
/*     */ import net.minecraft.network.packet.BrandCustomPayload;
/*     */ import net.minecraft.network.packet.CustomPayload;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
/*     */ import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
/*     */ import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
/*     */ import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.common.ServerLinksS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.config.FeaturesS2CPacket;
/*     */ import net.minecraft.network.state.PlayStateFactories;
/*     */ import net.minecraft.registry.CombinedDynamicRegistries;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.ServerDynamicRegistryType;
/*     */ import net.minecraft.registry.VersionedIdentifier;
/*     */ import net.minecraft.resource.ResourcePack;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.ServerLinks;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.thread.ThreadExecutor;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ServerConfigurationNetworkHandler
/*     */   extends ServerCommonNetworkHandler
/*     */   implements ServerConfigurationPacketListener, TickablePacketListener, FabricServerConfigurationNetworkHandler
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Text INVALID_PLAYER_DATA_TEXT = (Text)Text.translatable("multiplayer.disconnect.invalid_player_data");
/*     */   private final GameProfile profile;
/*     */   
/*     */   public ServerConfigurationNetworkHandler(MinecraftServer minecraftServer, ClientConnection clientConnection, ConnectedClientData connectedClientData) {
/*  53 */     super(minecraftServer, clientConnection, connectedClientData); this.tasks = new ConcurrentLinkedQueue<>();
/*  54 */     this.profile = connectedClientData.gameProfile();
/*  55 */     this.syncedOptions = connectedClientData.syncedOptions();
/*     */   } private final Queue<ServerPlayerConfigurationTask> tasks; @Nullable
/*     */   private ServerPlayerConfigurationTask currentTask; private SyncedClientOptions syncedOptions; @Nullable
/*     */   private SynchronizeRegistriesTask synchronizedRegistriesTask;
/*     */   protected GameProfile getProfile() {
/*  60 */     return this.profile;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDisconnected(DisconnectionInfo info) {
/*  65 */     LOGGER.info("{} lost connection: {}", this.profile, info.reason().getString());
/*  66 */     super.onDisconnected(info);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isConnectionOpen() {
/*  71 */     return this.connection.isOpen();
/*     */   }
/*     */   
/*     */   public void sendConfigurations() {
/*  75 */     sendPacket((Packet<?>)new CustomPayloadS2CPacket((CustomPayload)new BrandCustomPayload(this.server.getServerModName())));
/*  76 */     ServerLinks serverLinks = this.server.getServerLinks();
/*  77 */     if (!serverLinks.isEmpty()) {
/*  78 */       sendPacket((Packet<?>)new ServerLinksS2CPacket(serverLinks.getLinks()));
/*     */     }
/*     */     
/*  81 */     CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries = this.server.getCombinedDynamicRegistries();
/*  82 */     List<VersionedIdentifier> list = this.server.getResourceManager().streamResourcePacks().flatMap(pack -> pack.getInfo().knownPackInfo().stream()).toList();
/*  83 */     sendPacket((Packet<?>)new FeaturesS2CPacket(FeatureFlags.FEATURE_MANAGER.toId(this.server.getSaveProperties().getEnabledFeatures())));
/*  84 */     this.synchronizedRegistriesTask = new SynchronizeRegistriesTask(list, combinedDynamicRegistries);
/*  85 */     this.tasks.add(this.synchronizedRegistriesTask);
/*  86 */     queueSendResourcePackTask();
/*  87 */     this.tasks.add(new JoinWorldTask());
/*  88 */     pollTask();
/*     */   }
/*     */   
/*     */   public void endConfiguration() {
/*  92 */     this.tasks.add(new JoinWorldTask());
/*  93 */     pollTask();
/*     */   }
/*     */   
/*     */   private void queueSendResourcePackTask() {
/*  97 */     this.server.getResourcePackProperties().ifPresent(properties -> this.tasks.add(new SendResourcePackTask(properties)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClientOptions(ClientOptionsC2SPacket packet) {
/* 102 */     this.syncedOptions = packet.options();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onResourcePackStatus(ResourcePackStatusC2SPacket packet) {
/* 107 */     super.onResourcePackStatus(packet);
/* 108 */     if (packet.status().hasFinished()) {
/* 109 */       onTaskFinished(SendResourcePackTask.KEY);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSelectKnownPacks(SelectKnownPacksC2SPacket packet) {
/* 115 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, (ThreadExecutor)this.server);
/* 116 */     if (this.synchronizedRegistriesTask == null) {
/* 117 */       throw new IllegalStateException("Unexpected response from client: received pack selection, but no negotiation ongoing");
/*     */     }
/* 119 */     this.synchronizedRegistriesTask.onSelectKnownPacks(packet.knownPacks(), this::sendPacket);
/* 120 */     onTaskFinished(SynchronizeRegistriesTask.KEY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onReady(ReadyC2SPacket packet) {
/* 126 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, (ThreadExecutor)this.server);
/* 127 */     onTaskFinished(JoinWorldTask.KEY);
/* 128 */     this.connection.transitionOutbound(PlayStateFactories.S2C.bind(RegistryByteBuf.makeFactory((DynamicRegistryManager)this.server.getRegistryManager())));
/*     */     
/*     */     try {
/* 131 */       PlayerManager playerManager = this.server.getPlayerManager();
/* 132 */       if (playerManager.getPlayer(this.profile.getId()) != null) {
/* 133 */         disconnect(PlayerManager.DUPLICATE_LOGIN_TEXT);
/*     */         
/*     */         return;
/*     */       } 
/* 137 */       Text text = playerManager.checkCanJoin(this.connection.getAddress(), this.profile);
/* 138 */       if (text != null) {
/* 139 */         disconnect(text);
/*     */         
/*     */         return;
/*     */       } 
/* 143 */       ServerPlayerEntity serverPlayerEntity = new ServerPlayerEntity(this.server, this.server.getOverworld(), this.profile, this.syncedOptions);
/* 144 */       playerManager.onPlayerConnect(this.connection, serverPlayerEntity, createClientData(this.syncedOptions));
/* 145 */     } catch (Exception exception) {
/* 146 */       LOGGER.error("Couldn't place player in world", exception);
/* 147 */       this.connection.send((Packet)new DisconnectS2CPacket(INVALID_PLAYER_DATA_TEXT));
/* 148 */       this.connection.disconnect(INVALID_PLAYER_DATA_TEXT);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 154 */     baseTick();
/*     */   }
/*     */   
/*     */   private void pollTask() {
/* 158 */     if (this.currentTask != null)
/* 159 */       throw new IllegalStateException("Task " + this.currentTask.getKey().id() + " has not finished yet"); 
/* 160 */     if (!isConnectionOpen())
/* 161 */       return;  ServerPlayerConfigurationTask serverPlayerConfigurationTask = this.tasks.poll();
/* 162 */     if (serverPlayerConfigurationTask != null) {
/* 163 */       this.currentTask = serverPlayerConfigurationTask;
/* 164 */       serverPlayerConfigurationTask.sendPacket(this::sendPacket);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void onTaskFinished(ServerPlayerConfigurationTask.Key key) {
/* 170 */     ServerPlayerConfigurationTask.Key key2 = (this.currentTask != null) ? this.currentTask.getKey() : null;
/* 171 */     if (!key.equals(key2)) {
/* 172 */       throw new IllegalStateException("Unexpected request for task finish, current task: " + String.valueOf(key2) + ", requested: " + String.valueOf(key));
/*     */     }
/* 174 */     this.currentTask = null;
/* 175 */     pollTask();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerConfigurationNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */