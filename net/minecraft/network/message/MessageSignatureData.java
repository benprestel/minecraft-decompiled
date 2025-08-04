/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import com.google.common.base.Preconditions;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.Arrays;
/*     */ import java.util.Base64;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.encryption.SignatureUpdatable;
/*     */ import net.minecraft.network.encryption.SignatureVerifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class MessageSignatureData
/*     */   extends Record {
/*     */   private final byte[] data;
/*     */   public static final Codec<MessageSignatureData> CODEC = Codecs.BASE_64.xmap(MessageSignatureData::new, MessageSignatureData::data);
/*     */   public static final int SIZE = 256;
/*     */   
/*     */   public MessageSignatureData(byte[] bs) {
/*  23 */     Preconditions.checkState((bs.length == 256), "Invalid message signature size");
/*  24 */     this.data = bs;
/*     */   }
/*     */   
/*     */   public static MessageSignatureData fromBuf(PacketByteBuf buf) {
/*  28 */     byte[] bs = new byte[256];
/*  29 */     buf.readBytes(bs);
/*  30 */     return new MessageSignatureData(bs);
/*     */   }
/*     */   
/*     */   public static void write(PacketByteBuf buf, MessageSignatureData signature) {
/*  34 */     buf.writeBytes(signature.data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean verify(SignatureVerifier verifier, SignatureUpdatable updatable) {
/*  43 */     return verifier.validate(updatable, this.data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ByteBuffer toByteBuffer() {
/*  50 */     return ByteBuffer.wrap(this.data);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  54 */     if (this != o) { if (o instanceof MessageSignatureData) { MessageSignatureData messageSignatureData = (MessageSignatureData)o; if (Arrays.equals(this.data, messageSignatureData.data)); }  return false; }
/*     */   
/*     */   }
/*     */   public int hashCode() {
/*  58 */     return Arrays.hashCode(this.data);
/*     */   }
/*     */   
/*     */   public String toString() {
/*  62 */     return Base64.getEncoder().encodeToString(this.data);
/*     */   }
/*     */   
/*     */   public static String toString(@Nullable MessageSignatureData signature) {
/*  66 */     return (signature == null) ? "<no signature>" : signature.toString();
/*     */   }
/*     */   
/*     */   public Indexed pack(MessageSignatureStorage storage) {
/*  70 */     int i = storage.indexOf(this);
/*  71 */     return (i != -1) ? new Indexed(i) : new Indexed(this);
/*     */   } public byte[] data() {
/*     */     return this.data;
/*     */   } public int calculateChecksum() {
/*  75 */     return Arrays.hashCode(this.data);
/*     */   }
/*     */   public static final class Indexed extends Record { private final int id; @Nullable
/*     */     private final MessageSignatureData fullSignature;
/*     */     public static final int MISSING_ID = -1;
/*     */     
/*     */     public Indexed(MessageSignatureData signature) {
/*  82 */       this(-1, signature);
/*     */     }
/*     */     
/*     */     public Indexed(int id) {
/*  86 */       this(id, null); } public Indexed(int i, @Nullable MessageSignatureData messageSignatureData) {
/*     */       this.id = i;
/*     */       this.fullSignature = messageSignatureData;
/*     */     } public static Indexed fromBuf(PacketByteBuf buf) {
/*  90 */       int i = buf.readVarInt() - 1;
/*  91 */       return (i == -1) ? new Indexed(MessageSignatureData.fromBuf(buf)) : new Indexed(i);
/*     */     }
/*     */     
/*     */     public static void write(PacketByteBuf buf, Indexed indexed) {
/*  95 */       buf.writeVarInt(indexed.id() + 1);
/*  96 */       if (indexed.fullSignature() != null) {
/*  97 */         MessageSignatureData.write(buf, indexed.fullSignature());
/*     */       }
/*     */     }
/*     */     
/*     */     public Optional<MessageSignatureData> getSignature(MessageSignatureStorage storage) {
/* 102 */       return (this.fullSignature != null) ? Optional.of(this.fullSignature) : Optional.ofNullable(storage.get(this.id));
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public MessageSignatureData fullSignature() {
/*     */       return this.fullSignature;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageSignatureData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */