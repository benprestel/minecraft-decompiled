/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.util.NameGenerator;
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
/*    */ public final class BreezeInfo
/*    */   extends Record
/*    */ {
/*    */   private final UUID uuid;
/*    */   private final int id;
/*    */   private final Integer attackTarget;
/*    */   private final BlockPos jumpTarget;
/*    */   
/*    */   public BreezeInfo(PacketByteBuf buf) {
/* 31 */     this(buf.readUuid(), buf.readInt(), (Integer)buf.readNullable(PacketByteBuf::readInt), (BlockPos)buf.readNullable((PacketDecoder)BlockPos.PACKET_CODEC));
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 35 */     buf.writeUuid(this.uuid);
/* 36 */     buf.writeInt(this.id);
/* 37 */     buf.writeNullable(this.attackTarget, PacketByteBuf::writeInt);
/* 38 */     buf.writeNullable(this.jumpTarget, (PacketEncoder)BlockPos.PACKET_CODEC);
/*    */   } public BreezeInfo(UUID uUID, int i, Integer integer, BlockPos blockPos) { this.uuid = uUID;
/*    */     this.id = i;
/*    */     this.attackTarget = integer;
/* 42 */     this.jumpTarget = blockPos; } public String getName() { return NameGenerator.name(this.uuid); }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 46 */     return getName();
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugBreezeCustomPayload$BreezeInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBreezeCustomPayload$BreezeInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugBreezeCustomPayload$BreezeInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBreezeCustomPayload$BreezeInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public UUID uuid() {
/*    */     return this.uuid;
/*    */   }
/*    */   
/*    */   public int id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Integer attackTarget() {
/*    */     return this.attackTarget;
/*    */   }
/*    */   
/*    */   public BlockPos jumpTarget() {
/*    */     return this.jumpTarget;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugBreezeCustomPayload$BreezeInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */