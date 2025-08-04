/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BlockEventS2CPacket
/*    */   implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, BlockEventS2CPacket> CODEC = Packet.createCodec(BlockEventS2CPacket::write, BlockEventS2CPacket::new);
/*    */   private final BlockPos pos;
/*    */   
/*    */   public BlockEventS2CPacket(BlockPos pos, Block block, int type, int data) {
/* 22 */     this.pos = pos;
/* 23 */     this.block = block;
/* 24 */     this.type = type;
/* 25 */     this.data = data;
/*    */   }
/*    */   private final int type; private final int data; private final Block block;
/*    */   private BlockEventS2CPacket(RegistryByteBuf buf) {
/* 29 */     this.pos = buf.readBlockPos();
/* 30 */     this.type = buf.readUnsignedByte();
/* 31 */     this.data = buf.readUnsignedByte();
/* 32 */     this.block = (Block)PacketCodecs.registryValue(RegistryKeys.BLOCK).decode(buf);
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 36 */     buf.writeBlockPos(this.pos);
/* 37 */     buf.writeByte(this.type);
/* 38 */     buf.writeByte(this.data);
/* 39 */     PacketCodecs.registryValue(RegistryKeys.BLOCK).encode(buf, this.block);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BlockEventS2CPacket> getPacketType() {
/* 44 */     return PlayPackets.BLOCK_EVENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 48 */     clientPlayPacketListener.onBlockEvent(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 52 */     return this.pos;
/*    */   }
/*    */   
/*    */   public int getType() {
/* 56 */     return this.type;
/*    */   }
/*    */   
/*    */   public int getData() {
/* 60 */     return this.data;
/*    */   }
/*    */   
/*    */   public Block getBlock() {
/* 64 */     return this.block;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BlockEventS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */