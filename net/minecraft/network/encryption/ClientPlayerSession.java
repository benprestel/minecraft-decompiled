/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import java.util.UUID;
/*    */ 
/*    */ public final class ClientPlayerSession extends Record {
/*    */   private final UUID sessionId;
/*    */   
/*  8 */   public static ClientPlayerSession create(PlayerKeyPair keyPair) { return new ClientPlayerSession(UUID.randomUUID(), keyPair); } private final PlayerKeyPair keyPair; public ClientPlayerSession(UUID uUID, PlayerKeyPair playerKeyPair) {
/*    */     this.sessionId = uUID;
/*    */     this.keyPair = playerKeyPair;
/*    */   } public MessageChain.Packer createPacker(UUID sender) {
/* 12 */     return (new MessageChain(sender, this.sessionId)).getPacker(Signer.create(this.keyPair.privateKey(), "SHA256withRSA"));
/*    */   }
/*    */   
/*    */   public PublicPlayerSession toPublicSession() {
/* 16 */     return new PublicPlayerSession(this.sessionId, this.keyPair.publicKey());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/ClientPlayerSession;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/ClientPlayerSession;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/ClientPlayerSession;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/ClientPlayerSession;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/ClientPlayerSession;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/encryption/ClientPlayerSession;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public UUID sessionId() {
/*    */     return this.sessionId;
/*    */   }
/*    */   
/*    */   public PlayerKeyPair keyPair() {
/*    */     return this.keyPair;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\ClientPlayerSession.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */