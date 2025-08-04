/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class TitleFadeS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, TitleFadeS2CPacket> CODEC = Packet.createCodec(TitleFadeS2CPacket::write, TitleFadeS2CPacket::new);
/*    */   private final int fadeInTicks;
/*    */   
/*    */   public TitleFadeS2CPacket(int fadeInTicks, int stayTicks, int fadeOutTicks) {
/* 17 */     this.fadeInTicks = fadeInTicks;
/* 18 */     this.stayTicks = stayTicks;
/* 19 */     this.fadeOutTicks = fadeOutTicks;
/*    */   }
/*    */   private final int stayTicks; private final int fadeOutTicks;
/*    */   private TitleFadeS2CPacket(PacketByteBuf buf) {
/* 23 */     this.fadeInTicks = buf.readInt();
/* 24 */     this.stayTicks = buf.readInt();
/* 25 */     this.fadeOutTicks = buf.readInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeInt(this.fadeInTicks);
/* 30 */     buf.writeInt(this.stayTicks);
/* 31 */     buf.writeInt(this.fadeOutTicks);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<TitleFadeS2CPacket> getPacketType() {
/* 36 */     return PlayPackets.SET_TITLES_ANIMATION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 40 */     clientPlayPacketListener.onTitleFade(this);
/*    */   }
/*    */   
/*    */   public int getFadeInTicks() {
/* 44 */     return this.fadeInTicks;
/*    */   }
/*    */   
/*    */   public int getStayTicks() {
/* 48 */     return this.stayTicks;
/*    */   }
/*    */   
/*    */   public int getFadeOutTicks() {
/* 52 */     return this.fadeOutTicks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\TitleFadeS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */