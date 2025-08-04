/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugPoiAddedCustomPayload extends Record implements CustomPayload {
/*    */   private final BlockPos pos;
/*    */   private final String poiType;
/*    */   private final int freeTicketCount;
/*    */   public static final PacketCodec<PacketByteBuf, DebugPoiAddedCustomPayload> CODEC = CustomPayload.codecOf(DebugPoiAddedCustomPayload::write, DebugPoiAddedCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugPoiAddedCustomPayload> ID = CustomPayload.id("debug/poi_added");
/*    */   
/* 15 */   private DebugPoiAddedCustomPayload(PacketByteBuf buf) { this(buf.readBlockPos(), buf.readString(), buf.readInt()); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeBlockPos(this.pos);
/* 20 */     buf.writeString(this.poiType);
/* 21 */     buf.writeInt(this.freeTicketCount); } public DebugPoiAddedCustomPayload(BlockPos blockPos, String string, int i) {
/*    */     this.pos = blockPos;
/*    */     this.poiType = string;
/*    */     this.freeTicketCount = i;
/*    */   } public CustomPayload.Id<DebugPoiAddedCustomPayload> getId() {
/* 26 */     return ID;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiAddedCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public String poiType() {
/*    */     return this.poiType;
/*    */   }
/*    */   
/*    */   public int freeTicketCount() {
/*    */     return this.freeTicketCount;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugPoiAddedCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */