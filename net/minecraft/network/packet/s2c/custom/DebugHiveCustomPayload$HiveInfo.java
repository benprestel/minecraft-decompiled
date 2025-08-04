/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.util.math.BlockPos;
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
/*    */ public final class HiveInfo
/*    */   extends Record
/*    */ {
/*    */   private final BlockPos pos;
/*    */   private final String hiveType;
/*    */   private final int occupantCount;
/*    */   private final int honeyLevel;
/*    */   private final boolean sedated;
/*    */   
/*    */   public HiveInfo(PacketByteBuf buf) {
/* 29 */     this(buf.readBlockPos(), buf.readString(), buf.readInt(), buf.readInt(), buf.readBoolean());
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 33 */     buf.writeBlockPos(this.pos);
/* 34 */     buf.writeString(this.hiveType);
/* 35 */     buf.writeInt(this.occupantCount);
/* 36 */     buf.writeInt(this.honeyLevel);
/* 37 */     buf.writeBoolean(this.sedated);
/*    */   }
/*    */   
/*    */   public HiveInfo(BlockPos blockPos, String string, int i, int j, boolean bl) {
/*    */     this.pos = blockPos;
/*    */     this.hiveType = string;
/*    */     this.occupantCount = i;
/*    */     this.honeyLevel = j;
/*    */     this.sedated = bl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugHiveCustomPayload$HiveInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public String hiveType() {
/*    */     return this.hiveType;
/*    */   }
/*    */   
/*    */   public int occupantCount() {
/*    */     return this.occupantCount;
/*    */   }
/*    */   
/*    */   public int honeyLevel() {
/*    */     return this.honeyLevel;
/*    */   }
/*    */   
/*    */   public boolean sedated() {
/*    */     return this.sedated;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugHiveCustomPayload$HiveInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */