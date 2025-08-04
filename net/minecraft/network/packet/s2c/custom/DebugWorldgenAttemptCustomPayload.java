/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugWorldgenAttemptCustomPayload extends Record implements CustomPayload {
/*    */   private final BlockPos pos;
/*    */   private final float scale;
/*    */   private final float red;
/*    */   private final float green;
/*    */   
/*    */   private DebugWorldgenAttemptCustomPayload(PacketByteBuf buf) {
/* 15 */     this(buf.readBlockPos(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
/*    */   }
/*    */   private final float blue; private final float alpha; public static final PacketCodec<PacketByteBuf, DebugWorldgenAttemptCustomPayload> CODEC = CustomPayload.codecOf(DebugWorldgenAttemptCustomPayload::write, DebugWorldgenAttemptCustomPayload::new); public static final CustomPayload.Id<DebugWorldgenAttemptCustomPayload> ID = CustomPayload.id("debug/worldgen_attempt");
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeBlockPos(this.pos);
/* 20 */     buf.writeFloat(this.scale);
/* 21 */     buf.writeFloat(this.red);
/* 22 */     buf.writeFloat(this.green);
/* 23 */     buf.writeFloat(this.blue);
/* 24 */     buf.writeFloat(this.alpha);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugWorldgenAttemptCustomPayload> getId() {
/* 29 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugWorldgenAttemptCustomPayload(BlockPos blockPos, float f, float g, float h, float i, float j) {
/*    */     this.pos = blockPos;
/*    */     this.scale = f;
/*    */     this.red = g;
/*    */     this.green = h;
/*    */     this.blue = i;
/*    */     this.alpha = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugWorldgenAttemptCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public float scale() {
/*    */     return this.scale;
/*    */   }
/*    */   
/*    */   public float red() {
/*    */     return this.red;
/*    */   }
/*    */   
/*    */   public float green() {
/*    */     return this.green;
/*    */   }
/*    */   
/*    */   public float blue() {
/*    */     return this.blue;
/*    */   }
/*    */   
/*    */   public float alpha() {
/*    */     return this.alpha;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugWorldgenAttemptCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */