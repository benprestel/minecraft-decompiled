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
/*    */ public class WorldEventS2CPacket
/*    */   implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldEventS2CPacket> CODEC = Packet.createCodec(WorldEventS2CPacket::write, WorldEventS2CPacket::new);
/*    */   private final int eventId;
/*    */   
/*    */   public WorldEventS2CPacket(int eventId, BlockPos pos, int data, boolean global) {
/* 19 */     this.eventId = eventId;
/* 20 */     this.pos = pos.toImmutable();
/* 21 */     this.data = data;
/* 22 */     this.global = global;
/*    */   }
/*    */   private final BlockPos pos; private final int data; private final boolean global;
/*    */   private WorldEventS2CPacket(PacketByteBuf buf) {
/* 26 */     this.eventId = buf.readInt();
/* 27 */     this.pos = buf.readBlockPos();
/* 28 */     this.data = buf.readInt();
/* 29 */     this.global = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 33 */     buf.writeInt(this.eventId);
/* 34 */     buf.writeBlockPos(this.pos);
/* 35 */     buf.writeInt(this.data);
/* 36 */     buf.writeBoolean(this.global);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldEventS2CPacket> getPacketType() {
/* 41 */     return PlayPackets.LEVEL_EVENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 45 */     clientPlayPacketListener.onWorldEvent(this);
/*    */   }
/*    */   
/*    */   public boolean isGlobal() {
/* 49 */     return this.global;
/*    */   }
/*    */   
/*    */   public int getEventId() {
/* 53 */     return this.eventId;
/*    */   }
/*    */   
/*    */   public int getData() {
/* 57 */     return this.data;
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 61 */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldEventS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */