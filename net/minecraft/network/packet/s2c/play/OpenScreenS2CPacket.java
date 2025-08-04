/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.screen.ScreenHandlerType;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OpenScreenS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<RegistryByteBuf, OpenScreenS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.SYNC_ID, OpenScreenS2CPacket::getSyncId, PacketCodecs.registryValue(RegistryKeys.SCREEN_HANDLER), OpenScreenS2CPacket::getScreenHandlerType, TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC, OpenScreenS2CPacket::getName, OpenScreenS2CPacket::new);
/*    */   private final int syncId;
/*    */   private final ScreenHandlerType<?> screenHandlerId;
/*    */   private final Text name;
/*    */   
/*    */   public OpenScreenS2CPacket(int syncId, ScreenHandlerType<?> screenHandlerId, Text name) {
/* 30 */     this.syncId = syncId;
/* 31 */     this.screenHandlerId = screenHandlerId;
/* 32 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<OpenScreenS2CPacket> getPacketType() {
/* 37 */     return PlayPackets.OPEN_SCREEN;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 41 */     clientPlayPacketListener.onOpenScreen(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 45 */     return this.syncId;
/*    */   }
/*    */   
/*    */   public ScreenHandlerType<?> getScreenHandlerType() {
/* 49 */     return this.screenHandlerId;
/*    */   }
/*    */   
/*    */   public Text getName() {
/* 53 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\OpenScreenS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */