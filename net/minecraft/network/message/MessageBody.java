/*    */ package net.minecraft.network.message;
/*    */ import com.google.common.primitives.Longs;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.security.SignatureException;
/*    */ import java.time.Instant;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.encryption.SignatureUpdatable;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class MessageBody extends Record {
/*    */   private final String content;
/*    */   private final Instant timestamp;
/*    */   private final long salt;
/*    */   private final LastSeenMessageList lastSeenMessages;
/*    */   public static final MapCodec<MessageBody> CODEC;
/*    */   
/*    */   static {
/* 23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("content").forGetter(MessageBody::content), (App)Codecs.INSTANT.fieldOf("time_stamp").forGetter(MessageBody::timestamp), (App)Codec.LONG.fieldOf("salt").forGetter(MessageBody::salt), (App)LastSeenMessageList.CODEC.optionalFieldOf("last_seen", LastSeenMessageList.EMPTY).forGetter(MessageBody::lastSeenMessages)).apply((Applicative)instance, MessageBody::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static MessageBody ofUnsigned(String content) {
/* 33 */     return new MessageBody(content, Instant.now(), 0L, LastSeenMessageList.EMPTY);
/*    */   }
/*    */   public MessageBody(String string, Instant instant, long l, LastSeenMessageList lastSeenMessageList) { this.content = string; this.timestamp = instant;
/*    */     this.salt = l;
/*    */     this.lastSeenMessages = lastSeenMessageList; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageBody;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 37 */     //   0	7	0	this	Lnet/minecraft/network/message/MessageBody; } public void update(SignatureUpdatable.SignatureUpdater updater) throws SignatureException { updater.update(Longs.toByteArray(this.salt));
/* 38 */     updater.update(Longs.toByteArray(this.timestamp.getEpochSecond()));
/* 39 */     byte[] bs = this.content.getBytes(StandardCharsets.UTF_8);
/* 40 */     updater.update(Ints.toByteArray(bs.length));
/* 41 */     updater.update(bs);
/* 42 */     this.lastSeenMessages.updateSignatures(updater); }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageBody;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/message/MessageBody; } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageBody;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/message/MessageBody;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public Serialized toSerialized(MessageSignatureStorage storage) {
/* 46 */     return new Serialized(this.content, this.timestamp, this.salt, this.lastSeenMessages.pack(storage));
/*    */   } public String content() {
/*    */     return this.content;
/*    */   } public Instant timestamp() {
/*    */     return this.timestamp;
/*    */   } public long salt() {
/*    */     return this.salt;
/*    */   } public LastSeenMessageList lastSeenMessages() {
/*    */     return this.lastSeenMessages;
/*    */   } public static final class Serialized extends Record { private final String content; private final Instant timestamp; private final long salt; private final LastSeenMessageList.Indexed lastSeen; public Serialized(PacketByteBuf buf) {
/* 56 */       this(buf.readString(256), buf.readInstant(), buf.readLong(), new LastSeenMessageList.Indexed(buf)); } public Serialized(String string, Instant instant, long l, LastSeenMessageList.Indexed indexed) { this.content = string;
/*    */       this.timestamp = instant;
/*    */       this.salt = l;
/*    */       this.lastSeen = indexed; }
/* 60 */     public void write(PacketByteBuf buf) { buf.writeString(this.content, 256);
/* 61 */       buf.writeInstant(this.timestamp);
/* 62 */       buf.writeLong(this.salt);
/* 63 */       this.lastSeen.write(buf); }
/*    */ 
/*    */     
/*    */     public Optional<MessageBody> toBody(MessageSignatureStorage storage) {
/* 67 */       return this.lastSeen.unpack(storage).map(lastSeenMessages -> new MessageBody(this.content, this.timestamp, this.salt, lastSeenMessages));
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageBody$Serialized;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageBody$Serialized;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageBody$Serialized;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/MessageBody$Serialized;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String content() {
/*    */       return this.content;
/*    */     }
/*    */     
/*    */     public Instant timestamp() {
/*    */       return this.timestamp;
/*    */     }
/*    */     
/*    */     public long salt() {
/*    */       return this.salt;
/*    */     }
/*    */     
/*    */     public LastSeenMessageList.Indexed lastSeen() {
/*    */       return this.lastSeen;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageBody.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */