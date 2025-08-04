/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class RenameItemC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, RenameItemC2SPacket> CODEC = Packet.createCodec(RenameItemC2SPacket::write, RenameItemC2SPacket::new);
/*    */   
/*    */   public RenameItemC2SPacket(String name) {
/* 15 */     this.name = name;
/*    */   }
/*    */   private final String name;
/*    */   private RenameItemC2SPacket(PacketByteBuf buf) {
/* 19 */     this.name = buf.readString();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeString(this.name);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<RenameItemC2SPacket> getPacketType() {
/* 28 */     return PlayPackets.RENAME_ITEM;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 32 */     serverPlayPacketListener.onRenameItem(this);
/*    */   }
/*    */   
/*    */   public String getName() {
/* 36 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\RenameItemC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */