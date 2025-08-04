/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import java.util.Optional;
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
/*    */ 
/*    */ public final class Serialized
/*    */   extends Record
/*    */ {
/*    */   private final String content;
/*    */   private final Instant timestamp;
/*    */   private final long salt;
/*    */   private final LastSeenMessageList.Indexed lastSeen;
/*    */   
/*    */   public Serialized(PacketByteBuf buf) {
/* 56 */     this(buf.readString(256), buf.readInstant(), buf.readLong(), new LastSeenMessageList.Indexed(buf));
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 60 */     buf.writeString(this.content, 256);
/* 61 */     buf.writeInstant(this.timestamp);
/* 62 */     buf.writeLong(this.salt);
/* 63 */     this.lastSeen.write(buf);
/*    */   } public Serialized(String string, Instant instant, long l, LastSeenMessageList.Indexed indexed) { this.content = string;
/*    */     this.timestamp = instant;
/*    */     this.salt = l;
/* 67 */     this.lastSeen = indexed; } public Optional<MessageBody> toBody(MessageSignatureStorage storage) { return this.lastSeen.unpack(storage).map(lastSeenMessages -> new MessageBody(this.content, this.timestamp, this.salt, lastSeenMessages)); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageBody$Serialized;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageBody$Serialized;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageBody$Serialized;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String content() {
/*    */     return this.content;
/*    */   }
/*    */   
/*    */   public Instant timestamp() {
/*    */     return this.timestamp;
/*    */   }
/*    */   
/*    */   public long salt() {
/*    */     return this.salt;
/*    */   }
/*    */   
/*    */   public LastSeenMessageList.Indexed lastSeen() {
/*    */     return this.lastSeen;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageBody$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */