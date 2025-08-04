/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.security.SignatureException;
/*     */ import java.time.Instant;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.network.encryption.PlayerPublicKey;
/*     */ import net.minecraft.network.encryption.SignatureUpdatable;
/*     */ import net.minecraft.network.encryption.SignatureVerifier;
/*     */ import net.minecraft.network.encryption.Signer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.TextifiedException;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class MessageChain
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   @Nullable
/*     */   MessageLink link;
/*     */   Instant lastTimestamp;
/*     */   
/*     */   public MessageChain(UUID sender, UUID sessionId) {
/*  36 */     this.lastTimestamp = Instant.EPOCH; this.link = MessageLink.of(sender, sessionId);
/*     */   }
/*     */   
/*     */   public Packer getPacker(Signer signer) {
/*  40 */     return body -> {
/*     */         MessageLink messageLink = this.link;
/*     */         if (messageLink == null) {
/*     */           return null;
/*     */         }
/*     */         this.link = messageLink.next();
/*     */         return new MessageSignatureData(signer.sign(()));
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public Unpacker getUnpacker(PlayerPublicKey playerPublicKey) {
/*  52 */     SignatureVerifier signatureVerifier = playerPublicKey.createSignatureInstance();
/*  53 */     return new Unpacker(this, playerPublicKey, signatureVerifier)
/*     */       {
/*     */         public SignedMessage unpack(@Nullable MessageSignatureData messageSignatureData, MessageBody messageBody) throws MessageChain.MessageChainException {
/*  56 */           if (messageSignatureData == null)
/*  57 */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.MISSING_PROFILE_KEY_EXCEPTION); 
/*  58 */           if (this.field_50253.data().isExpired()) {
/*  59 */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.EXPIRED_PROFILE_KEY_EXCEPTION);
/*     */           }
/*  61 */           MessageLink messageLink = this.field_50255.link;
/*  62 */           if (messageLink == null)
/*  63 */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.CHAIN_BROKEN_EXCEPTION); 
/*  64 */           if (messageBody.timestamp().isBefore(this.field_50255.lastTimestamp)) {
/*  65 */             setChainBroken();
/*  66 */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.OUT_OF_ORDER_CHAT_EXCEPTION);
/*     */           } 
/*  68 */           this.field_50255.lastTimestamp = messageBody.timestamp();
/*  69 */           SignedMessage signedMessage = new SignedMessage(messageLink, messageSignatureData, messageBody, null, FilterMask.PASS_THROUGH);
/*  70 */           if (!signedMessage.verify(this.field_50254)) {
/*  71 */             setChainBroken();
/*  72 */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.INVALID_SIGNATURE_EXCEPTION);
/*     */           } 
/*  74 */           if (signedMessage.isExpiredOnServer(Instant.now())) {
/*  75 */             MessageChain.LOGGER.warn("Received expired chat: '{}'. Is the client/server system time unsynchronized?", messageBody.content());
/*     */           }
/*     */           
/*  78 */           this.field_50255.link = messageLink.next();
/*  79 */           return signedMessage;
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         public void setChainBroken() {
/*  87 */           this.field_50255.link = null;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static class MessageChainException extends TextifiedException {
/*     */     static final Text MISSING_PROFILE_KEY_EXCEPTION = (Text)Text.translatable("chat.disabled.missingProfileKey");
/*     */     static final Text CHAIN_BROKEN_EXCEPTION = (Text)Text.translatable("chat.disabled.chain_broken");
/*     */     static final Text EXPIRED_PROFILE_KEY_EXCEPTION = (Text)Text.translatable("chat.disabled.expiredProfileKey");
/*     */     static final Text INVALID_SIGNATURE_EXCEPTION = (Text)Text.translatable("chat.disabled.invalid_signature");
/*     */     static final Text OUT_OF_ORDER_CHAT_EXCEPTION = (Text)Text.translatable("chat.disabled.out_of_order_chat");
/*     */     
/*     */     public MessageChainException(Text message) {
/* 100 */       super(message);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Packer
/*     */   {
/*     */     public static final Packer NONE = body -> null;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     MessageSignatureData pack(MessageBody param1MessageBody);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Unpacker
/*     */   {
/*     */     static Unpacker unsigned(UUID sender, BooleanSupplier secureProfileEnforced) {
/* 127 */       return (signature, body) -> {
/*     */           if (booleanSupplier.getAsBoolean())
/*     */             throw new MessageChain.MessageChainException(MessageChain.MessageChainException.MISSING_PROFILE_KEY_EXCEPTION); 
/*     */           return SignedMessage.ofUnsigned(uUID, body.content());
/*     */         };
/*     */     }
/*     */     
/*     */     default void setChainBroken() {}
/*     */     
/*     */     SignedMessage unpack(@Nullable MessageSignatureData param1MessageSignatureData, MessageBody param1MessageBody) throws MessageChain.MessageChainException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageChain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */