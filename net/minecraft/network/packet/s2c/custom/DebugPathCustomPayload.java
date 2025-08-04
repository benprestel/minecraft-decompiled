/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ 
/*    */ public final class DebugPathCustomPayload extends Record implements CustomPayload {
/*    */   private final int entityId;
/*    */   private final Path path;
/*    */   private final float maxNodeDistance;
/*    */   public static final PacketCodec<PacketByteBuf, DebugPathCustomPayload> CODEC = CustomPayload.codecOf(DebugPathCustomPayload::write, DebugPathCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugPathCustomPayload> ID = CustomPayload.id("debug/path");
/*    */   
/* 15 */   private DebugPathCustomPayload(PacketByteBuf buf) { this(buf.readInt(), Path.fromBuf(buf), buf.readFloat()); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeInt(this.entityId);
/* 20 */     this.path.toBuf(buf);
/* 21 */     buf.writeFloat(this.maxNodeDistance); } public DebugPathCustomPayload(int i, Path path, float f) {
/*    */     this.entityId = i;
/*    */     this.path = path;
/*    */     this.maxNodeDistance = f;
/*    */   } public CustomPayload.Id<DebugPathCustomPayload> getId() {
/* 26 */     return ID;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPathCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int entityId() {
/*    */     return this.entityId;
/*    */   }
/*    */   
/*    */   public Path path() {
/*    */     return this.path;
/*    */   }
/*    */   
/*    */   public float maxNodeDistance() {
/*    */     return this.maxNodeDistance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugPathCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */