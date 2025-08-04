/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Set;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class GameJoinS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int playerEntityId;
/*    */   private final boolean hardcore;
/*    */   private final Set<RegistryKey<World>> dimensionIds;
/*    */   private final int maxPlayers;
/*    */   private final int viewDistance;
/*    */   private final int simulationDistance;
/*    */   
/*    */   private GameJoinS2CPacket(RegistryByteBuf buf) {
/* 32 */     this(buf
/* 33 */         .readInt(), buf
/* 34 */         .readBoolean(), (Set<RegistryKey<World>>)buf
/* 35 */         .readCollection(Sets::newHashSetWithExpectedSize, b -> b.readRegistryKey(RegistryKeys.WORLD)), buf
/* 36 */         .readVarInt(), buf
/* 37 */         .readVarInt(), buf
/* 38 */         .readVarInt(), buf
/* 39 */         .readBoolean(), buf
/* 40 */         .readBoolean(), buf
/* 41 */         .readBoolean(), new CommonPlayerSpawnInfo(buf), buf
/*    */         
/* 43 */         .readBoolean());
/*    */   }
/*    */   private final boolean reducedDebugInfo; private final boolean showDeathScreen; private final boolean doLimitedCrafting; private final CommonPlayerSpawnInfo commonPlayerSpawnInfo; private final boolean enforcesSecureChat; public static final PacketCodec<RegistryByteBuf, GameJoinS2CPacket> CODEC = Packet.createCodec(GameJoinS2CPacket::write, GameJoinS2CPacket::new);
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 48 */     buf.writeInt(this.playerEntityId);
/* 49 */     buf.writeBoolean(this.hardcore);
/* 50 */     buf.writeCollection(this.dimensionIds, PacketByteBuf::writeRegistryKey);
/* 51 */     buf.writeVarInt(this.maxPlayers);
/* 52 */     buf.writeVarInt(this.viewDistance);
/* 53 */     buf.writeVarInt(this.simulationDistance);
/* 54 */     buf.writeBoolean(this.reducedDebugInfo);
/* 55 */     buf.writeBoolean(this.showDeathScreen);
/* 56 */     buf.writeBoolean(this.doLimitedCrafting);
/* 57 */     this.commonPlayerSpawnInfo.write(buf);
/* 58 */     buf.writeBoolean(this.enforcesSecureChat);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<GameJoinS2CPacket> getPacketType() {
/* 63 */     return PlayPackets.LOGIN;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 67 */     clientPlayPacketListener.onGameJoin(this);
/*    */   }
/*    */   
/*    */   public GameJoinS2CPacket(int playerEntityId, boolean bl, Set<RegistryKey<World>> set, int i, int j, int k, boolean bl2, boolean bl3, boolean bl4, CommonPlayerSpawnInfo commonPlayerSpawnInfo, boolean bl5) {
/*    */     this.playerEntityId = playerEntityId;
/*    */     this.hardcore = bl;
/*    */     this.dimensionIds = set;
/*    */     this.maxPlayers = i;
/*    */     this.viewDistance = j;
/*    */     this.simulationDistance = k;
/*    */     this.reducedDebugInfo = bl2;
/*    */     this.showDeathScreen = bl3;
/*    */     this.doLimitedCrafting = bl4;
/*    */     this.commonPlayerSpawnInfo = commonPlayerSpawnInfo;
/*    */     this.enforcesSecureChat = bl5;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int playerEntityId() {
/*    */     return this.playerEntityId;
/*    */   }
/*    */   
/*    */   public boolean hardcore() {
/*    */     return this.hardcore;
/*    */   }
/*    */   
/*    */   public Set<RegistryKey<World>> dimensionIds() {
/*    */     return this.dimensionIds;
/*    */   }
/*    */   
/*    */   public int maxPlayers() {
/*    */     return this.maxPlayers;
/*    */   }
/*    */   
/*    */   public int viewDistance() {
/*    */     return this.viewDistance;
/*    */   }
/*    */   
/*    */   public int simulationDistance() {
/*    */     return this.simulationDistance;
/*    */   }
/*    */   
/*    */   public boolean reducedDebugInfo() {
/*    */     return this.reducedDebugInfo;
/*    */   }
/*    */   
/*    */   public boolean showDeathScreen() {
/*    */     return this.showDeathScreen;
/*    */   }
/*    */   
/*    */   public boolean doLimitedCrafting() {
/*    */     return this.doLimitedCrafting;
/*    */   }
/*    */   
/*    */   public CommonPlayerSpawnInfo commonPlayerSpawnInfo() {
/*    */     return this.commonPlayerSpawnInfo;
/*    */   }
/*    */   
/*    */   public boolean enforcesSecureChat() {
/*    */     return this.enforcesSecureChat;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\GameJoinS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */