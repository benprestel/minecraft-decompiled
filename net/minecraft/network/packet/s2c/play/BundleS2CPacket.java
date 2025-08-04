/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.BundlePacket;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class BundleS2CPacket extends BundlePacket<ClientPlayPacketListener> {
/*    */   public BundleS2CPacket(Iterable<Packet<? super ClientPlayPacketListener>> iterable) {
/* 11 */     super(iterable);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BundleS2CPacket> getPacketType() {
/* 16 */     return PlayPackets.BUNDLE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 20 */     clientPlayPacketListener.onBundle(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BundleS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */