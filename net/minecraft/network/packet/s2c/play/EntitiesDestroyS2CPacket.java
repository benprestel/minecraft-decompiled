/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class EntitiesDestroyS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntitiesDestroyS2CPacket> CODEC = Packet.createCodec(EntitiesDestroyS2CPacket::write, EntitiesDestroyS2CPacket::new);
/*    */   private final IntList entityIds;
/*    */   
/*    */   public EntitiesDestroyS2CPacket(IntList entityIds) {
/* 19 */     this.entityIds = (IntList)new IntArrayList(entityIds);
/*    */   }
/*    */   
/*    */   public EntitiesDestroyS2CPacket(int... entityIds) {
/* 23 */     this.entityIds = (IntList)new IntArrayList(entityIds);
/*    */   }
/*    */   
/*    */   private EntitiesDestroyS2CPacket(PacketByteBuf buf) {
/* 27 */     this.entityIds = buf.readIntList();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeIntList(this.entityIds);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntitiesDestroyS2CPacket> getPacketType() {
/* 36 */     return PlayPackets.REMOVE_ENTITIES;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 40 */     clientPlayPacketListener.onEntitiesDestroy(this);
/*    */   }
/*    */   
/*    */   public IntList getEntityIds() {
/* 44 */     return this.entityIds;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntitiesDestroyS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */