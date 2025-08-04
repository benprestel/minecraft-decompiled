/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import com.google.common.collect.Multimap;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.codec.PacketEncoder;
/*     */ import net.minecraft.network.encryption.PublicPlayerSession;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.world.GameMode;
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
/*     */ public enum Action
/*     */ {
/*     */   ADD_PLAYER, INITIALIZE_CHAT, UPDATE_GAME_MODE, UPDATE_LISTED, UPDATE_LATENCY, UPDATE_DISPLAY_NAME, UPDATE_LIST_ORDER, UPDATE_HAT;
/*     */   final Reader reader;
/*     */   final Writer writer;
/*     */   
/*     */   static {
/*     */     ADD_PLAYER = new Action("ADD_PLAYER", 0, (serialized, buf) -> {
/*     */           GameProfile gameProfile = new GameProfile(serialized.profileId, buf.readString(16));
/*     */           gameProfile.getProperties().putAll((Multimap)PacketCodecs.PROPERTY_MAP.decode(buf));
/*     */           serialized.gameProfile = gameProfile;
/*     */         }(buf, entry) -> {
/*     */           GameProfile gameProfile = Objects.<GameProfile>requireNonNull(entry.profile());
/*     */           buf.writeString(gameProfile.getName(), 16);
/*     */           PacketCodecs.PROPERTY_MAP.encode(buf, gameProfile.getProperties());
/*     */         });
/*     */     INITIALIZE_CHAT = new Action("INITIALIZE_CHAT", 1, (serialized, buf) -> serialized.session = (PublicPlayerSession.Serialized)buf.readNullable(PublicPlayerSession.Serialized::fromBuf), (buf, entry) -> buf.writeNullable(entry.chatSession, PublicPlayerSession.Serialized::write));
/*     */     UPDATE_GAME_MODE = new Action("UPDATE_GAME_MODE", 2, (serialized, buf) -> serialized.gameMode = GameMode.byIndex(buf.readVarInt()), (buf, entry) -> buf.writeVarInt(entry.gameMode().getIndex()));
/*     */     UPDATE_LISTED = new Action("UPDATE_LISTED", 3, (serialized, buf) -> serialized.listed = buf.readBoolean(), (buf, entry) -> buf.writeBoolean(entry.listed()));
/*     */     UPDATE_LATENCY = new Action("UPDATE_LATENCY", 4, (serialized, buf) -> serialized.latency = buf.readVarInt(), (buf, entry) -> buf.writeVarInt(entry.latency()));
/*     */     UPDATE_DISPLAY_NAME = new Action("UPDATE_DISPLAY_NAME", 5, (serialized, buf) -> serialized.displayName = (Text)PacketByteBuf.readNullable((ByteBuf)buf, (PacketDecoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC), (buf, entry) -> PacketByteBuf.writeNullable((ByteBuf)buf, entry.displayName(), (PacketEncoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC));
/*     */     UPDATE_LIST_ORDER = new Action("UPDATE_LIST_ORDER", 6, (serialized, buf) -> serialized.listOrder = buf.readVarInt(), (buf, entry) -> buf.writeVarInt(entry.listOrder));
/*     */     UPDATE_HAT = new Action("UPDATE_HAT", 7, (serialized, buf) -> serialized.showHat = buf.readBoolean(), (buf, entry) -> buf.writeBoolean(entry.showHat));
/*     */   }
/*     */   
/*     */   Action(Reader reader, Writer writer) {
/* 133 */     this.reader = reader;
/* 134 */     this.writer = writer;
/*     */   }
/*     */   
/*     */   public static interface Reader {
/*     */     void read(PlayerListS2CPacket.Serialized param2Serialized, RegistryByteBuf param2RegistryByteBuf);
/*     */   }
/*     */   
/*     */   public static interface Writer {
/*     */     void write(RegistryByteBuf param2RegistryByteBuf, PlayerListS2CPacket.Entry param2Entry);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerListS2CPacket$Action.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */