/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ 
/*    */ public abstract class BundlePacket<T extends PacketListener> implements Packet<T> {
/*    */   private final Iterable<Packet<? super T>> packets;
/*    */   
/*    */   protected BundlePacket(Iterable<Packet<? super T>> packets) {
/*  9 */     this.packets = packets;
/*    */   }
/*    */   
/*    */   public final Iterable<Packet<? super T>> getPackets() {
/* 13 */     return this.packets;
/*    */   }
/*    */   
/*    */   public abstract PacketType<? extends BundlePacket<T>> getPacketType();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\BundlePacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */