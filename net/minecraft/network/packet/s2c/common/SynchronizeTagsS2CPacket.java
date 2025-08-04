/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.tag.TagPacketSerializer;
/*    */ 
/*    */ public class SynchronizeTagsS2CPacket implements Packet<ClientCommonPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SynchronizeTagsS2CPacket> CODEC = Packet.createCodec(SynchronizeTagsS2CPacket::write, SynchronizeTagsS2CPacket::new);
/*    */   private final Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> groups;
/*    */   
/*    */   public SynchronizeTagsS2CPacket(Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> groups) {
/* 21 */     this.groups = groups;
/*    */   }
/*    */   
/*    */   private SynchronizeTagsS2CPacket(PacketByteBuf buf) {
/* 25 */     this.groups = buf.readMap(PacketByteBuf::readRegistryRefKey, TagPacketSerializer.Serialized::fromBuf);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeMap(this.groups, PacketByteBuf::writeRegistryKey, (bufx, serializedGroup) -> serializedGroup.writeBuf(bufx));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SynchronizeTagsS2CPacket> getPacketType() {
/* 34 */     return CommonPackets.UPDATE_TAGS;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 38 */     clientCommonPacketListener.onSynchronizeTags(this);
/*    */   }
/*    */   
/*    */   public Map<RegistryKey<? extends Registry<?>>, TagPacketSerializer.Serialized> getGroups() {
/* 42 */     return this.groups;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\SynchronizeTagsS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */