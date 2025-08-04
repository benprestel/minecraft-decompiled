/*    */ package net.minecraft.network.encryption;
/*    */ import java.time.Duration;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.message.MessageVerifier;
/*    */ 
/*    */ public final class PublicPlayerSession extends Record {
/*    */   private final UUID sessionId;
/*    */   private final PlayerPublicKey publicKeyData;
/*    */   
/*    */   public MessageVerifier createVerifier(Duration gracePeriod) {
/* 12 */     return (MessageVerifier)new MessageVerifier.Impl(this.publicKeyData.createSignatureInstance(), () -> this.publicKeyData.data().isExpired(duration));
/*    */   }
/*    */   
/*    */   public MessageChain.Unpacker createUnpacker(UUID sender) {
/* 16 */     return (new MessageChain(sender, this.sessionId)).getUnpacker(this.publicKeyData);
/*    */   }
/*    */   
/*    */   public Serialized toSerialized() {
/* 20 */     return new Serialized(this.sessionId, this.publicKeyData.data());
/*    */   }
/*    */   
/*    */   public boolean isKeyExpired() {
/* 24 */     return this.publicKeyData.data().isExpired();
/*    */   }
/*    */   public PublicPlayerSession(UUID uUID, PlayerPublicKey playerPublicKey) { this.sessionId = uUID; this.publicKeyData = playerPublicKey; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/PublicPlayerSession;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/PublicPlayerSession;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/PublicPlayerSession;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public UUID sessionId() { return this.sessionId; } public PlayerPublicKey publicKeyData() { return this.publicKeyData; } public static final class Serialized extends Record
/*    */   {
/* 29 */     private final UUID sessionId; public static Serialized fromBuf(PacketByteBuf buf) { return new Serialized(buf.readUuid(), new PlayerPublicKey.PublicKeyData(buf)); } private final PlayerPublicKey.PublicKeyData publicKeyData; public Serialized(UUID uUID, PlayerPublicKey.PublicKeyData publicKeyData) {
/*    */       this.sessionId = uUID;
/*    */       this.publicKeyData = publicKeyData;
/*    */     } public static void write(PacketByteBuf buf, Serialized serialized) {
/* 33 */       buf.writeUuid(serialized.sessionId);
/* 34 */       serialized.publicKeyData.write(buf);
/*    */     }
/*    */     
/*    */     public PublicPlayerSession toSession(GameProfile gameProfile, SignatureVerifier servicesSignatureVerifier) throws PlayerPublicKey.PublicKeyException {
/* 38 */       return new PublicPlayerSession(this.sessionId, PlayerPublicKey.verifyAndDecode(servicesSignatureVerifier, gameProfile.getId(), this.publicKeyData));
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/encryption/PublicPlayerSession$Serialized;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public UUID sessionId() {
/*    */       return this.sessionId;
/*    */     }
/*    */     
/*    */     public PlayerPublicKey.PublicKeyData publicKeyData() {
/*    */       return this.publicKeyData;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PublicPlayerSession.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */