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
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SelectAdvancementTabS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SelectAdvancementTabS2CPacket> CODEC = Packet.createCodec(SelectAdvancementTabS2CPacket::write, SelectAdvancementTabS2CPacket::new);
/*    */   @Nullable
/*    */   private final Identifier tabId;
/*    */   
/*    */   public SelectAdvancementTabS2CPacket(@Nullable Identifier tabId) {
/* 20 */     this.tabId = tabId;
/*    */   }
/*    */   
/*    */   private SelectAdvancementTabS2CPacket(PacketByteBuf buf) {
/* 24 */     this.tabId = (Identifier)buf.readNullable(PacketByteBuf::readIdentifier);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeNullable(this.tabId, PacketByteBuf::writeIdentifier);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SelectAdvancementTabS2CPacket> getPacketType() {
/* 33 */     return PlayPackets.SELECT_ADVANCEMENTS_TAB;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 37 */     clientPlayPacketListener.onSelectAdvancementTab(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Identifier getTabId() {
/* 42 */     return this.tabId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SelectAdvancementTabS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */