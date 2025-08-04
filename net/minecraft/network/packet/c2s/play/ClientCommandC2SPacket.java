/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class ClientCommandC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ClientCommandC2SPacket> CODEC = Packet.createCodec(ClientCommandC2SPacket::write, ClientCommandC2SPacket::new);
/*    */   private final int entityId;
/*    */   private final Mode mode;
/*    */   private final int mountJumpHeight;
/*    */   
/*    */   public ClientCommandC2SPacket(Entity entity, Mode mode) {
/* 18 */     this(entity, mode, 0);
/*    */   }
/*    */   
/*    */   public ClientCommandC2SPacket(Entity entity, Mode mode, int mountJumpHeight) {
/* 22 */     this.entityId = entity.getId();
/* 23 */     this.mode = mode;
/* 24 */     this.mountJumpHeight = mountJumpHeight;
/*    */   }
/*    */   
/*    */   private ClientCommandC2SPacket(PacketByteBuf buf) {
/* 28 */     this.entityId = buf.readVarInt();
/* 29 */     this.mode = (Mode)buf.readEnumConstant(Mode.class);
/* 30 */     this.mountJumpHeight = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 34 */     buf.writeVarInt(this.entityId);
/* 35 */     buf.writeEnumConstant(this.mode);
/* 36 */     buf.writeVarInt(this.mountJumpHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ClientCommandC2SPacket> getPacketType() {
/* 41 */     return PlayPackets.PLAYER_COMMAND;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 45 */     serverPlayPacketListener.onClientCommand(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 49 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public Mode getMode() {
/* 53 */     return this.mode;
/*    */   }
/*    */   
/*    */   public int getMountJumpHeight() {
/* 57 */     return this.mountJumpHeight; } public enum Mode { STOP_SLEEPING, START_SPRINTING, STOP_SPRINTING, START_RIDING_JUMP, STOP_RIDING_JUMP, OPEN_INVENTORY, START_FALL_FLYING; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\ClientCommandC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */