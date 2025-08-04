/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public final class DebugGameEventCustomPayload
/*    */   extends Record implements CustomPayload {
/*    */   private final RegistryKey<GameEvent> gameEventType;
/*    */   private final Vec3d pos;
/*    */   
/*    */   private DebugGameEventCustomPayload(PacketByteBuf buf) {
/* 18 */     this(buf.readRegistryKey(RegistryKeys.GAME_EVENT), buf.readVec3d());
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, DebugGameEventCustomPayload> CODEC = CustomPayload.codecOf(DebugGameEventCustomPayload::write, DebugGameEventCustomPayload::new); public static final CustomPayload.Id<DebugGameEventCustomPayload> ID = CustomPayload.id("debug/game_event");
/*    */   private void write(PacketByteBuf buf) {
/* 22 */     buf.writeRegistryKey(this.gameEventType);
/* 23 */     buf.writeVec3d(this.pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugGameEventCustomPayload> getId() {
/* 28 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugGameEventCustomPayload(RegistryKey<GameEvent> registryKey, Vec3d vec3d) {
/*    */     this.gameEventType = registryKey;
/*    */     this.pos = vec3d;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameEventCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<GameEvent> gameEventType() {
/*    */     return this.gameEventType;
/*    */   }
/*    */   
/*    */   public Vec3d pos() {
/*    */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugGameEventCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */