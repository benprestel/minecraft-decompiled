/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class PlayerActionC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, PlayerActionC2SPacket> CODEC = Packet.createCodec(PlayerActionC2SPacket::write, PlayerActionC2SPacket::new);
/*    */   private final BlockPos pos;
/*    */   private final Direction direction;
/*    */   private final Action action;
/*    */   private final int sequence;
/*    */   
/*    */   public PlayerActionC2SPacket(Action action, BlockPos pos, Direction direction, int sequence) {
/* 20 */     this.action = action;
/* 21 */     this.pos = pos.toImmutable();
/* 22 */     this.direction = direction;
/* 23 */     this.sequence = sequence;
/*    */   }
/*    */   
/*    */   public PlayerActionC2SPacket(Action action, BlockPos pos, Direction direction) {
/* 27 */     this(action, pos, direction, 0);
/*    */   }
/*    */   
/*    */   private PlayerActionC2SPacket(PacketByteBuf buf) {
/* 31 */     this.action = (Action)buf.readEnumConstant(Action.class);
/* 32 */     this.pos = buf.readBlockPos();
/* 33 */     this.direction = Direction.byIndex(buf.readUnsignedByte());
/* 34 */     this.sequence = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 38 */     buf.writeEnumConstant(this.action);
/* 39 */     buf.writeBlockPos(this.pos);
/* 40 */     buf.writeByte(this.direction.getIndex());
/* 41 */     buf.writeVarInt(this.sequence);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerActionC2SPacket> getPacketType() {
/* 46 */     return PlayPackets.PLAYER_ACTION;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 50 */     serverPlayPacketListener.onPlayerAction(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 54 */     return this.pos;
/*    */   }
/*    */   
/*    */   public Direction getDirection() {
/* 58 */     return this.direction;
/*    */   }
/*    */   
/*    */   public Action getAction() {
/* 62 */     return this.action;
/*    */   }
/*    */   
/*    */   public int getSequence() {
/* 66 */     return this.sequence; } public enum Action { START_DESTROY_BLOCK, ABORT_DESTROY_BLOCK, STOP_DESTROY_BLOCK, DROP_ALL_ITEMS, DROP_ITEM, RELEASE_USE_ITEM, SWAP_ITEM_WITH_OFFHAND; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerActionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */