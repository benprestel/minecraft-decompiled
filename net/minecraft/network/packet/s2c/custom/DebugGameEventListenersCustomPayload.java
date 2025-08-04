/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.world.event.PositionSource;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DebugGameEventListenersCustomPayload
/*    */   extends Record
/*    */   implements CustomPayload
/*    */ {
/*    */   private final PositionSource listenerPos;
/*    */   private final int listenerRange;
/*    */   
/*    */   public CustomPayload.Id<DebugGameEventListenersCustomPayload> getId() {
/* 21 */     return ID;
/*    */   }
/*    */   
/*    */   public static final PacketCodec<RegistryByteBuf, DebugGameEventListenersCustomPayload> PACKET_CODEC = PacketCodec.tuple(PositionSource.PACKET_CODEC, DebugGameEventListenersCustomPayload::listenerPos, PacketCodecs.VAR_INT, DebugGameEventListenersCustomPayload::listenerRange, DebugGameEventListenersCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugGameEventListenersCustomPayload> ID = CustomPayload.id("debug/game_event_listeners");
/*    */   
/*    */   public DebugGameEventListenersCustomPayload(PositionSource positionSource, int i) {
/*    */     this.listenerPos = positionSource;
/*    */     this.listenerRange = i;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventListenersCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public PositionSource listenerPos() {
/*    */     return this.listenerPos;
/*    */   }
/*    */   
/*    */   public int listenerRange() {
/*    */     return this.listenerRange;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugGameEventListenersCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */