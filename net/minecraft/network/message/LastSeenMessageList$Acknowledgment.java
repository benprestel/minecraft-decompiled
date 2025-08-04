/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.util.BitSet;
/*    */ import net.minecraft.network.PacketByteBuf;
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
/*    */ public final class Acknowledgment
/*    */   extends Record
/*    */ {
/*    */   private final int offset;
/*    */   private final BitSet acknowledged;
/*    */   private final byte checksum;
/*    */   public static final byte NO_CHECKSUM = 0;
/*    */   
/*    */   public Acknowledgment(PacketByteBuf buf) {
/* 54 */     this(buf.readVarInt(), buf.readBitSet(20), buf.readByte());
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 58 */     buf.writeVarInt(this.offset);
/* 59 */     buf.writeBitSet(this.acknowledged, 20);
/* 60 */     buf.writeByte(this.checksum);
/*    */   }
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
/*    */   public Acknowledgment(int i, BitSet bitSet, byte b) {
/*    */     this.offset = i;
/*    */     this.acknowledged = bitSet;
/*    */     this.checksum = b;
/*    */   }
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
/*    */   public boolean checksumEquals(LastSeenMessageList lastSeenMessages) {
/* 91 */     return (this.checksum == 0 || this.checksum == lastSeenMessages.calculateChecksum());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int offset() {
/*    */     return this.offset;
/*    */   }
/*    */   
/*    */   public BitSet acknowledged() {
/*    */     return this.acknowledged;
/*    */   }
/*    */   
/*    */   public byte checksum() {
/*    */     return this.checksum;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\LastSeenMessageList$Acknowledgment.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */