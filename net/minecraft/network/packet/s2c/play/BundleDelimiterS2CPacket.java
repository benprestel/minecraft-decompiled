/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.packet.BundleSplitterPacket;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class BundleDelimiterS2CPacket
/*    */   extends BundleSplitterPacket<ClientPlayPacketListener> {
/*    */   public PacketType<BundleDelimiterS2CPacket> getPacketType() {
/* 11 */     return PlayPackets.BUNDLE_DELIMITER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BundleDelimiterS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */