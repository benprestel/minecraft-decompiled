/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ import com.google.common.collect.Multimap;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Collection;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.player.PlayerModelPart;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.codec.PacketEncoder;
/*     */ import net.minecraft.network.encryption.PublicPlayerSession;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.world.GameMode;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PlayerListS2CPacket implements Packet<ClientPlayPacketListener> {
/*     */   public static final PacketCodec<RegistryByteBuf, PlayerListS2CPacket> CODEC = Packet.createCodec(PlayerListS2CPacket::write, PlayerListS2CPacket::new);
/*     */   private final EnumSet<Action> actions;
/*     */   private final List<Entry> entries;
/*     */   
/*     */   public PlayerListS2CPacket(EnumSet<Action> actions, Collection<ServerPlayerEntity> players) {
/*  33 */     this.actions = actions;
/*  34 */     this.entries = players.stream().map(Entry::new).toList();
/*     */   }
/*     */   
/*     */   public PlayerListS2CPacket(Action action, ServerPlayerEntity player) {
/*  38 */     this.actions = EnumSet.of(action);
/*  39 */     this.entries = List.of(new Entry(player));
/*     */   }
/*     */ 
/*     */   
/*     */   public static PlayerListS2CPacket entryFromPlayer(Collection<ServerPlayerEntity> players) {
/*  44 */     EnumSet<Action> enumSet = EnumSet.of(Action.ADD_PLAYER, new Action[] { Action.INITIALIZE_CHAT, Action.UPDATE_GAME_MODE, Action.UPDATE_LISTED, Action.UPDATE_LATENCY, Action.UPDATE_DISPLAY_NAME, Action.UPDATE_HAT, Action.UPDATE_LIST_ORDER });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  53 */     return new PlayerListS2CPacket(enumSet, players);
/*     */   }
/*     */   
/*     */   private PlayerListS2CPacket(RegistryByteBuf buf) {
/*  57 */     this.actions = buf.readEnumSet(Action.class);
/*  58 */     this.entries = buf.readList(buf2 -> {
/*     */           Serialized serialized = new Serialized(buf2.readUuid());
/*     */           for (Action action : this.actions) {
/*     */             action.reader.read(serialized, (RegistryByteBuf)buf2);
/*     */           }
/*     */           return serialized.toEntry();
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/*  70 */     buf.writeEnumSet(this.actions, Action.class);
/*  71 */     buf.writeCollection(this.entries, (buf2, entry) -> {
/*     */           buf2.writeUuid(entry.profileId());
/*     */           for (Action action : this.actions) {
/*     */             action.writer.write((RegistryByteBuf)buf2, entry);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PacketType<PlayerListS2CPacket> getPacketType() {
/*  82 */     return PlayPackets.PLAYER_INFO_UPDATE;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/*  86 */     clientPlayPacketListener.onPlayerList(this);
/*     */   }
/*     */   
/*     */   public EnumSet<Action> getActions() {
/*  90 */     return this.actions;
/*     */   }
/*     */   
/*     */   public List<Entry> getEntries() {
/*  94 */     return this.entries;
/*     */   }
/*     */   
/*     */   public List<Entry> getPlayerAdditionEntries() {
/*  98 */     return this.actions.contains(Action.ADD_PLAYER) ? this.entries : List.<Entry>of();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 102 */     return MoreObjects.toStringHelper(this).add("actions", this.actions).add("entries", this.entries).toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Action
/*     */   {
/*     */     ADD_PLAYER, INITIALIZE_CHAT, UPDATE_GAME_MODE, UPDATE_LISTED, UPDATE_LATENCY, UPDATE_DISPLAY_NAME, UPDATE_LIST_ORDER, UPDATE_HAT;
/*     */     
/*     */     final Reader reader;
/*     */     final Writer writer;
/*     */     
/*     */     static {
/*     */       ADD_PLAYER = new Action("ADD_PLAYER", 0, (serialized, buf) -> {
/*     */             GameProfile gameProfile = new GameProfile(serialized.profileId, buf.readString(16));
/*     */             gameProfile.getProperties().putAll((Multimap)PacketCodecs.PROPERTY_MAP.decode(buf));
/*     */             serialized.gameProfile = gameProfile;
/*     */           }(buf, entry) -> {
/*     */             GameProfile gameProfile = Objects.<GameProfile>requireNonNull(entry.profile());
/*     */             buf.writeString(gameProfile.getName(), 16);
/*     */             PacketCodecs.PROPERTY_MAP.encode(buf, gameProfile.getProperties());
/*     */           });
/*     */       INITIALIZE_CHAT = new Action("INITIALIZE_CHAT", 1, (serialized, buf) -> serialized.session = (PublicPlayerSession.Serialized)buf.readNullable(PublicPlayerSession.Serialized::fromBuf), (buf, entry) -> buf.writeNullable(entry.chatSession, PublicPlayerSession.Serialized::write));
/*     */       UPDATE_GAME_MODE = new Action("UPDATE_GAME_MODE", 2, (serialized, buf) -> serialized.gameMode = GameMode.byIndex(buf.readVarInt()), (buf, entry) -> buf.writeVarInt(entry.gameMode().getIndex()));
/*     */       UPDATE_LISTED = new Action("UPDATE_LISTED", 3, (serialized, buf) -> serialized.listed = buf.readBoolean(), (buf, entry) -> buf.writeBoolean(entry.listed()));
/*     */       UPDATE_LATENCY = new Action("UPDATE_LATENCY", 4, (serialized, buf) -> serialized.latency = buf.readVarInt(), (buf, entry) -> buf.writeVarInt(entry.latency()));
/*     */       UPDATE_DISPLAY_NAME = new Action("UPDATE_DISPLAY_NAME", 5, (serialized, buf) -> serialized.displayName = (Text)PacketByteBuf.readNullable((ByteBuf)buf, (PacketDecoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC), (buf, entry) -> PacketByteBuf.writeNullable((ByteBuf)buf, entry.displayName(), (PacketEncoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC));
/*     */       UPDATE_LIST_ORDER = new Action("UPDATE_LIST_ORDER", 6, (serialized, buf) -> serialized.listOrder = buf.readVarInt(), (buf, entry) -> buf.writeVarInt(entry.listOrder));
/*     */       UPDATE_HAT = new Action("UPDATE_HAT", 7, (serialized, buf) -> serialized.showHat = buf.readBoolean(), (buf, entry) -> buf.writeBoolean(entry.showHat));
/*     */     }
/*     */     
/*     */     Action(Reader reader, Writer writer) {
/* 133 */       this.reader = reader;
/* 134 */       this.writer = writer;
/*     */     } public static interface Reader {
/*     */       void read(PlayerListS2CPacket.Serialized param2Serialized, RegistryByteBuf param2RegistryByteBuf);
/*     */     } public static interface Writer {
/*     */       void write(RegistryByteBuf param2RegistryByteBuf, PlayerListS2CPacket.Entry param2Entry);
/*     */     }
/*     */   } public static final class Entry extends Record { private final UUID profileId; @Nullable
/*     */     private final GameProfile profile; private final boolean listed; private final int latency; private final GameMode gameMode; @Nullable
/*     */     private final Text displayName; final boolean showHat; final int listOrder; @Nullable
/*     */     final PublicPlayerSession.Serialized chatSession; public Entry(UUID uUID, @Nullable GameProfile gameProfile, boolean bl, int i, GameMode gameMode, @Nullable Text text, boolean bl2, int j, @Nullable PublicPlayerSession.Serialized serialized) { this.profileId = uUID;
/*     */       this.profile = gameProfile;
/*     */       this.listed = bl;
/*     */       this.latency = i;
/*     */       this.gameMode = gameMode;
/*     */       this.displayName = text;
/*     */       this.showHat = bl2;
/*     */       this.listOrder = j;
/*     */       this.chatSession = serialized; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public UUID profileId() {
/*     */       return this.profileId;
/*     */     } @Nullable
/*     */     public GameProfile profile() {
/*     */       return this.profile;
/*     */     } public boolean listed() {
/*     */       return this.listed;
/*     */     } Entry(ServerPlayerEntity player) {
/* 159 */       this(player
/* 160 */           .getUuid(), player
/* 161 */           .getGameProfile(), true, player.networkHandler
/*     */           
/* 163 */           .getLatency(), player
/* 164 */           .getGameMode(), player
/* 165 */           .getPlayerListName(), player
/* 166 */           .isPartVisible(PlayerModelPart.HAT), player
/* 167 */           .getPlayerListOrder(), 
/* 168 */           (PublicPlayerSession.Serialized)Nullables.map(player.getSession(), PublicPlayerSession::toSerialized));
/*     */     } public int latency() {
/*     */       return this.latency;
/*     */     } public GameMode gameMode() {
/*     */       return this.gameMode;
/*     */     } @Nullable
/*     */     public Text displayName() {
/*     */       return this.displayName;
/*     */     } public boolean showHat() {
/*     */       return this.showHat;
/*     */     } public int listOrder() {
/*     */       return this.listOrder;
/*     */     }
/*     */     @Nullable
/*     */     public PublicPlayerSession.Serialized chatSession() {
/*     */       return this.chatSession;
/*     */     } }
/*     */   private static class Serialized { final UUID profileId; @Nullable
/*     */     GameProfile gameProfile; boolean listed; int latency;
/*     */     Serialized(UUID profileId) {
/* 188 */       this.gameMode = GameMode.DEFAULT; this.profileId = profileId;
/*     */     } GameMode gameMode; @Nullable
/*     */     Text displayName; boolean showHat; int listOrder; @Nullable
/*     */     PublicPlayerSession.Serialized session;
/*     */     PlayerListS2CPacket.Entry toEntry() {
/* 193 */       return new PlayerListS2CPacket.Entry(this.profileId, this.gameProfile, this.listed, this.latency, this.gameMode, this.displayName, this.showHat, this.listOrder, this.session);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface Writer {
/*     */     void write(RegistryByteBuf param1RegistryByteBuf, PlayerListS2CPacket.Entry param1Entry);
/*     */   }
/*     */   
/*     */   public static interface Reader {
/*     */     void read(PlayerListS2CPacket.Serialized param1Serialized, RegistryByteBuf param1RegistryByteBuf);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerListS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */