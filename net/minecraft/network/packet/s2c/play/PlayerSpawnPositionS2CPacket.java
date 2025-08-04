/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class PlayerSpawnPositionS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, PlayerSpawnPositionS2CPacket> CODEC = Packet.createCodec(PlayerSpawnPositionS2CPacket::write, PlayerSpawnPositionS2CPacket::new);
/*    */   private final BlockPos pos;
/*    */   private final float angle;
/*    */   
/*    */   public PlayerSpawnPositionS2CPacket(BlockPos pos, float angle) {
/* 19 */     this.pos = pos;
/* 20 */     this.angle = angle;
/*    */   }
/*    */   
/*    */   private PlayerSpawnPositionS2CPacket(PacketByteBuf buf) {
/* 24 */     this.pos = buf.readBlockPos();
/* 25 */     this.angle = buf.readFloat();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeBlockPos(this.pos);
/* 30 */     buf.writeFloat(this.angle);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerSpawnPositionS2CPacket> getPacketType() {
/* 35 */     return PlayPackets.SET_DEFAULT_SPAWN_POSITION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 39 */     clientPlayPacketListener.onPlayerSpawnPosition(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 43 */     return this.pos;
/*    */   }
/*    */   
/*    */   public float getAngle() {
/* 47 */     return this.angle;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerSpawnPositionS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */