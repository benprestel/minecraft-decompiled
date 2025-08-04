/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public final class ResourcePackStatusC2SPacket extends Record implements Packet<ServerCommonPacketListener> {
/*    */   private final UUID id;
/*    */   private final Status status;
/*    */   public static final PacketCodec<PacketByteBuf, ResourcePackStatusC2SPacket> CODEC = Packet.createCodec(ResourcePackStatusC2SPacket::write, ResourcePackStatusC2SPacket::new);
/*    */   
/* 17 */   private ResourcePackStatusC2SPacket(PacketByteBuf buf) { this(buf.readUuid(), (Status)buf.readEnumConstant(Status.class)); } public ResourcePackStatusC2SPacket(UUID uUID, Status status) {
/*    */     this.id = uUID;
/*    */     this.status = status;
/*    */   } private void write(PacketByteBuf buf) {
/* 21 */     buf.writeUuid(this.id);
/* 22 */     buf.writeEnumConstant(this.status);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ResourcePackStatusC2SPacket> getPacketType() {
/* 27 */     return CommonPackets.RESOURCE_PACK; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/common/ResourcePackStatusC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public void apply(ServerCommonPacketListener serverCommonPacketListener) {
/* 31 */     serverCommonPacketListener.onResourcePackStatus(this);
/*    */   }
/*    */   
/*    */   public UUID id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Status status() {
/*    */     return this.status;
/*    */   }
/*    */   
/*    */   public enum Status
/*    */   {
/*    */     public boolean hasFinished() {
/* 45 */       return (this != ACCEPTED && this != DOWNLOADED);
/*    */     }
/*    */     
/*    */     SUCCESSFULLY_LOADED, DECLINED, FAILED_DOWNLOAD, ACCEPTED, DOWNLOADED, INVALID_URL, FAILED_RELOAD, DISCARDED;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\ResourcePackStatusC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */