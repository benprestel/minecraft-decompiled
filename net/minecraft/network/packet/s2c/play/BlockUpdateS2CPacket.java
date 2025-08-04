/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.collection.IndexedIterable;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class BlockUpdateS2CPacket
/*    */   implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, BlockUpdateS2CPacket> CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, BlockUpdateS2CPacket::getPos, PacketCodecs.entryOf((IndexedIterable)Block.STATE_IDS), BlockUpdateS2CPacket::getState, BlockUpdateS2CPacket::new);
/*    */   
/*    */   public BlockUpdateS2CPacket(BlockPos pos, BlockState state) {
/* 23 */     this.pos = pos;
/* 24 */     this.state = state;
/*    */   }
/*    */   private final BlockPos pos; private final BlockState state;
/*    */   public BlockUpdateS2CPacket(BlockView world, BlockPos pos) {
/* 28 */     this(pos, world.getBlockState(pos));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BlockUpdateS2CPacket> getPacketType() {
/* 33 */     return PlayPackets.BLOCK_UPDATE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 37 */     clientPlayPacketListener.onBlockUpdate(this);
/*    */   }
/*    */   
/*    */   public BlockState getState() {
/* 41 */     return this.state;
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 45 */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BlockUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */