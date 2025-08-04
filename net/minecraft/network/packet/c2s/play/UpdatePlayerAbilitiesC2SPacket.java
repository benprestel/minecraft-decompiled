/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerAbilities;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class UpdatePlayerAbilitiesC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, UpdatePlayerAbilitiesC2SPacket> CODEC = Packet.createCodec(UpdatePlayerAbilitiesC2SPacket::write, UpdatePlayerAbilitiesC2SPacket::new);
/*    */   private static final int FLYING_MASK = 2;
/*    */   private final boolean flying;
/*    */   
/*    */   public UpdatePlayerAbilitiesC2SPacket(PlayerAbilities abilities) {
/* 19 */     this.flying = abilities.flying;
/*    */   }
/*    */   
/*    */   private UpdatePlayerAbilitiesC2SPacket(PacketByteBuf buf) {
/* 23 */     byte b = buf.readByte();
/* 24 */     this.flying = ((b & 0x2) != 0);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     byte b = 0;
/* 29 */     if (this.flying) {
/* 30 */       b = (byte)(b | 0x2);
/*    */     }
/*    */     
/* 33 */     buf.writeByte(b);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdatePlayerAbilitiesC2SPacket> getPacketType() {
/* 38 */     return PlayPackets.PLAYER_ABILITIES_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 42 */     serverPlayPacketListener.onUpdatePlayerAbilities(this);
/*    */   }
/*    */   
/*    */   public boolean isFlying() {
/* 46 */     return this.flying;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdatePlayerAbilitiesC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */