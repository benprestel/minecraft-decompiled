/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Indexed
/*     */   extends Record
/*     */ {
/*     */   private final int id;
/*     */   @Nullable
/*     */   private final MessageSignatureData fullSignature;
/*     */   public static final int MISSING_ID = -1;
/*     */   
/*     */   public Indexed(MessageSignatureData signature) {
/*  82 */     this(-1, signature);
/*     */   }
/*     */   
/*     */   public Indexed(int id) {
/*  86 */     this(id, null);
/*     */   }
/*     */   
/*     */   public static Indexed fromBuf(PacketByteBuf buf) {
/*  90 */     int i = buf.readVarInt() - 1;
/*  91 */     return (i == -1) ? new Indexed(MessageSignatureData.fromBuf(buf)) : new Indexed(i); } public Indexed(int i, @Nullable MessageSignatureData messageSignatureData) {
/*     */     this.id = i;
/*     */     this.fullSignature = messageSignatureData;
/*     */   } public static void write(PacketByteBuf buf, Indexed indexed) {
/*  95 */     buf.writeVarInt(indexed.id() + 1);
/*  96 */     if (indexed.fullSignature() != null) {
/*  97 */       MessageSignatureData.write(buf, indexed.fullSignature());
/*     */     }
/*     */   }
/*     */   
/*     */   public Optional<MessageSignatureData> getSignature(MessageSignatureStorage storage) {
/* 102 */     return (this.fullSignature != null) ? Optional.of(this.fullSignature) : Optional.ofNullable(storage.get(this.id));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageSignatureData$Indexed;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/message/MessageSignatureData$Indexed;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public int id() {
/*     */     return this.id;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public MessageSignatureData fullSignature() {
/*     */     return this.fullSignature;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageSignatureData$Indexed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */