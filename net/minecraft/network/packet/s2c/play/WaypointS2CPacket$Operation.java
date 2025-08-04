/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ import net.minecraft.world.waypoint.TrackedWaypoint;
/*    */ import net.minecraft.world.waypoint.TrackedWaypointHandler;
/*    */ import net.minecraft.world.waypoint.WaypointHandler;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum Operation
/*    */ {
/*    */   TRACK(WaypointHandler::onTrack),
/*    */   UNTRACK(WaypointHandler::onUntrack),
/*    */   UPDATE(WaypointHandler::onUpdate);
/*    */   final BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler;
/*    */   public static final IntFunction<Operation> BY_INDEX;
/*    */   public static final PacketCodec<ByteBuf, Operation> PACKET_CODEC;
/*    */   
/*    */   Operation(BiConsumer<TrackedWaypointHandler, TrackedWaypoint> handler) {
/* 80 */     this.handler = handler;
/*    */   }
/*    */   
/*    */   static {
/*    */     BY_INDEX = ValueLists.createIndexToValueFunction(Enum::ordinal, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */     PACKET_CODEC = PacketCodecs.indexed(BY_INDEX, Enum::ordinal);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WaypointS2CPacket$Operation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */