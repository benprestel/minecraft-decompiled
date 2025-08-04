/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class PlayerRespawnS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final CommonPlayerSpawnInfo commonPlayerSpawnInfo;
/*    */   private final byte flag;
/*    */   public static final PacketCodec<RegistryByteBuf, PlayerRespawnS2CPacket> CODEC = Packet.createCodec(PlayerRespawnS2CPacket::write, PlayerRespawnS2CPacket::new);
/*    */   
/*    */   private PlayerRespawnS2CPacket(RegistryByteBuf registryByteBuf) {
/* 17 */     this(new CommonPlayerSpawnInfo(registryByteBuf), registryByteBuf.readByte());
/*    */   }
/*    */   public static final byte KEEP_ATTRIBUTES = 1; public static final byte KEEP_TRACKED_DATA = 2; public static final byte KEEP_ALL = 3;
/*    */   private void write(RegistryByteBuf registryByteBuf) {
/* 21 */     this.commonPlayerSpawnInfo.write(registryByteBuf);
/* 22 */     registryByteBuf.writeByte(this.flag);
/*    */   } public PlayerRespawnS2CPacket(CommonPlayerSpawnInfo commonPlayerSpawnInfo, byte b) {
/*    */     this.commonPlayerSpawnInfo = commonPlayerSpawnInfo;
/*    */     this.flag = b;
/*    */   } public PacketType<PlayerRespawnS2CPacket> getPacketType() {
/* 27 */     return PlayPackets.RESPAWN;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 31 */     clientPlayPacketListener.onPlayerRespawn(this);
/*    */   }
/*    */   
/*    */   public boolean hasFlag(byte flag) {
/* 35 */     return ((this.flag & flag) != 0);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CommonPlayerSpawnInfo commonPlayerSpawnInfo() {
/*    */     return this.commonPlayerSpawnInfo;
/*    */   }
/*    */   
/*    */   public byte flag() {
/*    */     return this.flag;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerRespawnS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */