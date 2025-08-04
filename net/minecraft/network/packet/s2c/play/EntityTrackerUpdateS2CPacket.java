/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class EntityTrackerUpdateS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final int id;
/*    */   private final List<DataTracker.SerializedEntry<?>> trackedValues;
/*    */   public static final PacketCodec<RegistryByteBuf, EntityTrackerUpdateS2CPacket> CODEC = Packet.createCodec(EntityTrackerUpdateS2CPacket::write, EntityTrackerUpdateS2CPacket::new);
/*    */   public static final int MARKER_ID = 255;
/*    */   
/* 20 */   private EntityTrackerUpdateS2CPacket(RegistryByteBuf buf) { this(buf.readVarInt(), read(buf)); }
/*    */ 
/*    */   
/*    */   private static void write(List<DataTracker.SerializedEntry<?>> trackedValues, RegistryByteBuf buf) {
/* 24 */     for (DataTracker.SerializedEntry<?> serializedEntry : trackedValues) {
/* 25 */       serializedEntry.write(buf);
/*    */     }
/*    */     
/* 28 */     buf.writeByte(255); } public EntityTrackerUpdateS2CPacket(int id, List<DataTracker.SerializedEntry<?>> list) {
/*    */     this.id = id;
/*    */     this.trackedValues = list;
/*    */   } private static List<DataTracker.SerializedEntry<?>> read(RegistryByteBuf buf) {
/* 32 */     List<DataTracker.SerializedEntry<?>> list = new ArrayList<>();
/*    */     
/*    */     int i;
/* 35 */     while ((i = buf.readUnsignedByte()) != 255) {
/* 36 */       list.add(DataTracker.SerializedEntry.fromBuf(buf, i));
/*    */     }
/*    */     
/* 39 */     return list;
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 43 */     buf.writeVarInt(this.id);
/* 44 */     write(this.trackedValues, buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityTrackerUpdateS2CPacket> getPacketType() {
/* 49 */     return PlayPackets.SET_ENTITY_DATA;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 53 */     clientPlayPacketListener.onEntityTrackerUpdate(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/EntityTrackerUpdateS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public List<DataTracker.SerializedEntry<?>> trackedValues() {
/*    */     return this.trackedValues;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityTrackerUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */