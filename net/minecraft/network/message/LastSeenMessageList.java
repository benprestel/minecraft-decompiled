/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import com.google.common.primitives.Ints;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.security.SignatureException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.BitSet;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.encryption.SignatureUpdatable;
/*    */ 
/*    */ public final class LastSeenMessageList extends Record {
/*    */   private final List<MessageSignatureData> entries;
/*    */   public static final Codec<LastSeenMessageList> CODEC = MessageSignatureData.CODEC.listOf().xmap(LastSeenMessageList::new, LastSeenMessageList::entries);
/*    */   public static LastSeenMessageList EMPTY = new LastSeenMessageList(List.of());
/*    */   public static final int MAX_ENTRIES = 20;
/*    */   
/*    */   public void updateSignatures(SignatureUpdatable.SignatureUpdater updater) throws SignatureException {
/* 22 */     updater.update(Ints.toByteArray(this.entries.size()));
/*    */     
/* 24 */     for (MessageSignatureData messageSignatureData : this.entries) {
/* 25 */       updater.update(messageSignatureData.data());
/*    */     }
/*    */   }
/*    */   
/*    */   public Indexed pack(MessageSignatureStorage storage) {
/* 30 */     return new Indexed(this.entries.stream().map(signature -> signature.pack(messageSignatureStorage)).toList());
/*    */   }
/*    */   public LastSeenMessageList(List<MessageSignatureData> list) { this.entries = list; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessageList;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessageList;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList; } public byte calculateChecksum() {
/* 34 */     int i = 1;
/*    */     
/* 36 */     for (MessageSignatureData messageSignatureData : this.entries) {
/* 37 */       i = 31 * i + messageSignatureData.calculateChecksum();
/*    */     }
/*    */     
/* 40 */     byte b = (byte)i;
/* 41 */     return (b == 0) ? 1 : b;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessageList;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessageList;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public List<MessageSignatureData> entries() {
/*    */     return this.entries;
/*    */   }
/*    */   public static final class Acknowledgment extends Record { private final int offset; private final BitSet acknowledged;
/*    */     private final byte checksum;
/*    */     public static final byte NO_CHECKSUM = 0;
/*    */     
/*    */     public Acknowledgment(PacketByteBuf buf) {
/* 54 */       this(buf.readVarInt(), buf.readBitSet(20), buf.readByte()); } public Acknowledgment(int i, BitSet bitSet, byte b) { this.offset = i;
/*    */       this.acknowledged = bitSet;
/*    */       this.checksum = b; }
/*    */     public void write(PacketByteBuf buf) {
/* 58 */       buf.writeVarInt(this.offset);
/* 59 */       buf.writeBitSet(this.acknowledged, 20);
/* 60 */       buf.writeByte(this.checksum);
/*    */     }
/*    */ 
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */     }
/*    */ 
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */     }
/*    */ 
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Acknowledgment;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */ 
/*    */     
/*    */     public int offset() {
/*    */       return this.offset;
/*    */     }
/*    */ 
/*    */     
/*    */     public BitSet acknowledged() {
/*    */       return this.acknowledged;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean checksumEquals(LastSeenMessageList lastSeenMessages)
/*    */     {
/* 91 */       return (this.checksum == 0 || this.checksum == lastSeenMessages.calculateChecksum()); } public byte checksum() { return this.checksum; } } public static final class Indexed extends Record { public Optional<LastSeenMessageList> unpack(MessageSignatureStorage storage) { List<MessageSignatureData> list = new ArrayList<>(this.buf.size()); for (MessageSignatureData.Indexed indexed : this.buf) { Optional<MessageSignatureData> optional = indexed.getSignature(storage); if (optional.isEmpty()) return Optional.empty();  list.add(optional.get()); }  return Optional.of(new LastSeenMessageList(list)); }
/*    */ 
/*    */     
/*    */     private final List<MessageSignatureData.Indexed> buf;
/*    */     public static final Indexed EMPTY = new Indexed(List.of());
/*    */     
/*    */     public Indexed(PacketByteBuf buf) {
/*    */       this((List<MessageSignatureData.Indexed>)buf.readCollection(PacketByteBuf.getMaxValidator(ArrayList::new, 20), MessageSignatureData.Indexed::fromBuf));
/*    */     }
/*    */     
/*    */     public Indexed(List<MessageSignatureData.Indexed> list) {
/*    */       this.buf = list;
/*    */     }
/*    */     
/*    */     public void write(PacketByteBuf buf) {
/*    */       buf.writeCollection(this.buf, MessageSignatureData.Indexed::write);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/LastSeenMessageList$Indexed;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/LastSeenMessageList$Indexed;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public List<MessageSignatureData.Indexed> buf() {
/*    */       return this.buf;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\LastSeenMessageList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */