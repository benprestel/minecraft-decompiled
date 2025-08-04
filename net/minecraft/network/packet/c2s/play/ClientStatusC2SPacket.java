/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class ClientStatusC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ClientStatusC2SPacket> CODEC = Packet.createCodec(ClientStatusC2SPacket::write, ClientStatusC2SPacket::new);
/*    */   private final Mode mode;
/*    */   
/*    */   public ClientStatusC2SPacket(Mode mode) {
/* 15 */     this.mode = mode;
/*    */   }
/*    */   
/*    */   private ClientStatusC2SPacket(PacketByteBuf buf) {
/* 19 */     this.mode = (Mode)buf.readEnumConstant(Mode.class);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeEnumConstant(this.mode);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ClientStatusC2SPacket> getPacketType() {
/* 28 */     return PlayPackets.CLIENT_COMMAND;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 32 */     serverPlayPacketListener.onClientStatus(this);
/*    */   }
/*    */   
/*    */   public Mode getMode() {
/* 36 */     return this.mode; } public enum Mode { PERFORM_RESPAWN, REQUEST_STATS; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\ClientStatusC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */