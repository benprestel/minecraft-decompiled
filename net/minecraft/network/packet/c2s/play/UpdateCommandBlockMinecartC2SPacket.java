/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.world.CommandBlockExecutor;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class UpdateCommandBlockMinecartC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, UpdateCommandBlockMinecartC2SPacket> CODEC = Packet.createCodec(UpdateCommandBlockMinecartC2SPacket::write, UpdateCommandBlockMinecartC2SPacket::new);
/*    */   private final int entityId;
/*    */   private final String command;
/*    */   private final boolean trackOutput;
/*    */   
/*    */   public UpdateCommandBlockMinecartC2SPacket(int entityId, String command, boolean trackOutput) {
/* 24 */     this.entityId = entityId;
/* 25 */     this.command = command;
/* 26 */     this.trackOutput = trackOutput;
/*    */   }
/*    */   
/*    */   private UpdateCommandBlockMinecartC2SPacket(PacketByteBuf buf) {
/* 30 */     this.entityId = buf.readVarInt();
/* 31 */     this.command = buf.readString();
/* 32 */     this.trackOutput = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 36 */     buf.writeVarInt(this.entityId);
/* 37 */     buf.writeString(this.command);
/* 38 */     buf.writeBoolean(this.trackOutput);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateCommandBlockMinecartC2SPacket> getPacketType() {
/* 43 */     return PlayPackets.SET_COMMAND_MINECART;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 47 */     serverPlayPacketListener.onUpdateCommandBlockMinecart(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public CommandBlockExecutor getMinecartCommandExecutor(World world) {
/* 52 */     Entity entity = world.getEntityById(this.entityId);
/* 53 */     return (entity instanceof CommandBlockMinecartEntity) ? ((CommandBlockMinecartEntity)entity).getCommandExecutor() : null;
/*    */   }
/*    */   
/*    */   public String getCommand() {
/* 57 */     return this.command;
/*    */   }
/*    */   
/*    */   public boolean shouldTrackOutput() {
/* 61 */     return this.trackOutput;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateCommandBlockMinecartC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */