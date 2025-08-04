/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import net.minecraft.network.encryption.PlayerPublicKey;
/*    */ import net.minecraft.network.encryption.SignatureVerifier;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements MessageChain.Unpacker
/*    */ {
/*    */   null(MessageChain messageChain, PlayerPublicKey playerPublicKey, SignatureVerifier signatureVerifier) {}
/*    */   
/*    */   public SignedMessage unpack(@Nullable MessageSignatureData messageSignatureData, MessageBody messageBody) throws MessageChain.MessageChainException {
/* 56 */     if (messageSignatureData == null)
/* 57 */       throw new MessageChain.MessageChainException(MessageChain.MessageChainException.MISSING_PROFILE_KEY_EXCEPTION); 
/* 58 */     if (this.field_50253.data().isExpired()) {
/* 59 */       throw new MessageChain.MessageChainException(MessageChain.MessageChainException.EXPIRED_PROFILE_KEY_EXCEPTION);
/*    */     }
/* 61 */     MessageLink messageLink = this.field_50255.link;
/* 62 */     if (messageLink == null)
/* 63 */       throw new MessageChain.MessageChainException(MessageChain.MessageChainException.CHAIN_BROKEN_EXCEPTION); 
/* 64 */     if (messageBody.timestamp().isBefore(this.field_50255.lastTimestamp)) {
/* 65 */       setChainBroken();
/* 66 */       throw new MessageChain.MessageChainException(MessageChain.MessageChainException.OUT_OF_ORDER_CHAT_EXCEPTION);
/*    */     } 
/* 68 */     this.field_50255.lastTimestamp = messageBody.timestamp();
/* 69 */     SignedMessage signedMessage = new SignedMessage(messageLink, messageSignatureData, messageBody, null, FilterMask.PASS_THROUGH);
/* 70 */     if (!signedMessage.verify(this.field_50254)) {
/* 71 */       setChainBroken();
/* 72 */       throw new MessageChain.MessageChainException(MessageChain.MessageChainException.INVALID_SIGNATURE_EXCEPTION);
/*    */     } 
/* 74 */     if (signedMessage.isExpiredOnServer(Instant.now())) {
/* 75 */       MessageChain.LOGGER.warn("Received expired chat: '{}'. Is the client/server system time unsynchronized?", messageBody.content());
/*    */     }
/*    */     
/* 78 */     this.field_50255.link = messageLink.next();
/* 79 */     return signedMessage;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setChainBroken() {
/* 87 */     this.field_50255.link = null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageChain$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */