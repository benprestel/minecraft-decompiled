/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.UUID;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.waypoint.TrackedWaypoint;
/*    */ import net.minecraft.world.waypoint.TrackedWaypointHandler;
/*    */ import net.minecraft.world.waypoint.Waypoint;
/*    */ import net.minecraft.world.waypoint.WaypointHandler;
/*    */ 
/*    */ public final class WaypointS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final Operation operation;
/*    */   private final TrackedWaypoint waypoint;
/*    */   public static final PacketCodec<RegistryByteBuf, WaypointS2CPacket> CODEC = PacketCodec.tuple(Operation.PACKET_CODEC, WaypointS2CPacket::operation, TrackedWaypoint.PACKET_CODEC, WaypointS2CPacket::waypoint, WaypointS2CPacket::new);
/*    */   
/*    */   public WaypointS2CPacket(Operation operation, TrackedWaypoint trackedWaypoint) {
/*    */     this.operation = operation;
/*    */     this.waypoint = trackedWaypoint;
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket untrack(UUID source) {
/* 28 */     return new WaypointS2CPacket(Operation.UNTRACK, TrackedWaypoint.empty(source));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket trackPos(UUID source, Waypoint.Config config, Vec3i pos) {
/* 32 */     return new WaypointS2CPacket(Operation.TRACK, TrackedWaypoint.ofPos(source, config, pos));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket updatePos(UUID source, Waypoint.Config config, Vec3i pos) {
/* 36 */     return new WaypointS2CPacket(Operation.UPDATE, TrackedWaypoint.ofPos(source, config, pos));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket trackChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) {
/* 40 */     return new WaypointS2CPacket(Operation.TRACK, TrackedWaypoint.ofChunk(source, config, chunkPos));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket updateChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) {
/* 44 */     return new WaypointS2CPacket(Operation.UPDATE, TrackedWaypoint.ofChunk(source, config, chunkPos));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket trackAzimuth(UUID source, Waypoint.Config config, float azimuth) {
/* 48 */     return new WaypointS2CPacket(Operation.TRACK, TrackedWaypoint.ofAzimuth(source, config, azimuth));
/*    */   }
/*    */   
/*    */   public static WaypointS2CPacket updateAzimuth(UUID source, Waypoint.Config config, float azimuth) {
/* 52 */     return new WaypointS2CPacket(Operation.UPDATE, TrackedWaypoint.ofAzimuth(source, config, azimuth));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WaypointS2CPacket> getPacketType() {
/* 57 */     return PlayPackets.WAYPOINT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 61 */     clientPlayPacketListener.onWaypoint(this);
/*    */   }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/WaypointS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public void apply(TrackedWaypointHandler handler) {
/* 65 */     this.operation.handler.accept(handler, this.waypoint);
/*    */   }
/*    */ 
/*    */   
/*    */   public Operation operation() {
/*    */     return this.operation;
/*    */   }
/*    */   
/*    */   public TrackedWaypoint waypoint() {
/*    */     return this.waypoint;
/*    */   }
/*    */   
/*    */   private enum Operation
/*    */   {
/*    */     Operation(BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler) {
/* 80 */       this.handler = handler;
/*    */     }
/*    */     
/*    */     TRACK((String)WaypointHandler::onTrack),
/*    */     UNTRACK((String)WaypointHandler::onUntrack),
/*    */     UPDATE((String)WaypointHandler::onUpdate);
/*    */     final BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler;
/*    */     public static final IntFunction<Operation> BY_INDEX = ValueLists.createIndexToValueFunction(Enum::ordinal, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */     public static final PacketCodec<ByteBuf, Operation> PACKET_CODEC = PacketCodecs.indexed(BY_INDEX, Enum::ordinal);
/*    */     
/*    */     static {
/*    */     
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WaypointS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */