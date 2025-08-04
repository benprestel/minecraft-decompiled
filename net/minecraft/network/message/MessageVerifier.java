/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.function.BooleanSupplier;
/*    */ import net.minecraft.network.encryption.SignatureVerifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface MessageVerifier
/*    */ {
/*    */   public static final Logger LOGGER = LogUtils.getLogger();
/*    */   public static final MessageVerifier NO_SIGNATURE = SignedMessage::stripSignature;
/*    */   public static final MessageVerifier UNVERIFIED;
/*    */   
/*    */   @Nullable
/*    */   SignedMessage ensureVerified(SignedMessage paramSignedMessage);
/*    */   
/*    */   static {
/*    */     UNVERIFIED = (message -> {
/*    */         LOGGER.error("Received chat message from {}, but they have no chat session initialized and secure chat is enforced", message.getSender());
/*    */         return null;
/*    */       });
/*    */   }
/*    */   
/*    */   public static class Impl
/*    */     implements MessageVerifier {
/*    */     private final SignatureVerifier signatureVerifier;
/*    */     private final BooleanSupplier expirationChecker;
/*    */     @Nullable
/*    */     private SignedMessage lastVerifiedMessage;
/*    */     private boolean lastMessageVerified;
/*    */     
/*    */     public Impl(SignatureVerifier signatureVerifier, BooleanSupplier expirationChecker) {
/* 35 */       this.lastMessageVerified = true; this.signatureVerifier = signatureVerifier;
/* 36 */       this.expirationChecker = expirationChecker;
/*    */     }
/*    */     
/*    */     private boolean verifyPrecedingSignature(SignedMessage message) {
/* 40 */       if (message.equals(this.lastVerifiedMessage))
/* 41 */         return true; 
/* 42 */       if (this.lastVerifiedMessage != null && !message.link().linksTo(this.lastVerifiedMessage.link())) {
/* 43 */         LOGGER.error("Received out-of-order chat message from {}: expected index > {} for session {}, but was {} for session {}", new Object[] { message.getSender(), Integer.valueOf(this.lastVerifiedMessage.link().index()), this.lastVerifiedMessage.link().sessionId(), Integer.valueOf(message.link().index()), message.link().sessionId() });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 51 */         return false;
/*    */       } 
/* 53 */       return true;
/*    */     }
/*    */ 
/*    */     
/*    */     private boolean verify(SignedMessage message) {
/* 58 */       if (this.expirationChecker.getAsBoolean()) {
/* 59 */         LOGGER.error("Received message with expired profile public key from {} with session {}", message.getSender(), message.link().sessionId());
/* 60 */         return false;
/* 61 */       }  if (!message.verify(this.signatureVerifier)) {
/* 62 */         LOGGER.error("Received message with invalid signature (is the session wrong, or signature cache out of sync?): {}", SignedMessage.toString(message));
/* 63 */         return false;
/*    */       } 
/* 65 */       return verifyPrecedingSignature(message);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     @Nullable
/*    */     public SignedMessage ensureVerified(SignedMessage message) {
/* 72 */       this.lastMessageVerified = (this.lastMessageVerified && verify(message));
/* 73 */       if (!this.lastMessageVerified) {
/* 74 */         return null;
/*    */       }
/* 76 */       this.lastVerifiedMessage = message;
/* 77 */       return message;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageVerifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */