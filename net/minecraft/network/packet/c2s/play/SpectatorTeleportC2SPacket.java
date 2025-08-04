/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpectatorTeleportC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SpectatorTeleportC2SPacket> CODEC = Packet.createCodec(SpectatorTeleportC2SPacket::write, SpectatorTeleportC2SPacket::new);
/*    */   private final UUID targetUuid;
/*    */   
/*    */   public SpectatorTeleportC2SPacket(UUID targetUuid) {
/* 21 */     this.targetUuid = targetUuid;
/*    */   }
/*    */   
/*    */   private SpectatorTeleportC2SPacket(PacketByteBuf buf) {
/* 25 */     this.targetUuid = buf.readUuid();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeUuid(this.targetUuid);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SpectatorTeleportC2SPacket> getPacketType() {
/* 34 */     return PlayPackets.TELEPORT_TO_ENTITY;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 38 */     serverPlayPacketListener.onSpectatorTeleport(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity getTarget(ServerWorld world) {
/* 43 */     return world.getEntity(this.targetUuid);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\SpectatorTeleportC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */