/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SetCameraEntityS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SetCameraEntityS2CPacket> CODEC = Packet.createCodec(SetCameraEntityS2CPacket::write, SetCameraEntityS2CPacket::new);
/*    */   private final int entityId;
/*    */   
/*    */   public SetCameraEntityS2CPacket(Entity entity) {
/* 20 */     this.entityId = entity.getId();
/*    */   }
/*    */   
/*    */   private SetCameraEntityS2CPacket(PacketByteBuf buf) {
/* 24 */     this.entityId = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.entityId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SetCameraEntityS2CPacket> getPacketType() {
/* 33 */     return PlayPackets.SET_CAMERA;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 37 */     clientPlayPacketListener.onSetCameraEntity(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity getEntity(World world) {
/* 42 */     return world.getEntityById(this.entityId);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SetCameraEntityS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */