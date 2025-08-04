/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import com.google.common.primitives.Ints;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.security.SignatureException;
/*     */ import java.time.Duration;
/*     */ import java.time.Instant;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.network.encryption.SignatureUpdatable;
/*     */ import net.minecraft.network.encryption.SignatureVerifier;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class SignedMessage extends Record {
/*     */   private final MessageLink link;
/*     */   @Nullable
/*     */   private final MessageSignatureData signature;
/*     */   private final MessageBody signedBody;
/*     */   @Nullable
/*     */   private final Text unsignedContent;
/*     */   private final FilterMask filterMask;
/*     */   public static final MapCodec<SignedMessage> CODEC;
/*  31 */   private static final UUID NIL_UUID = Util.NIL_UUID; public static final Duration SERVERBOUND_TIME_TO_LIVE = Duration.ofMinutes(5L), CLIENTBOUND_TIME_TO_LIVE = SERVERBOUND_TIME_TO_LIVE.plus(Duration.ofMinutes(2L)); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)MessageLink.CODEC.fieldOf("link").forGetter(SignedMessage::link), (App)MessageSignatureData.CODEC.optionalFieldOf("signature").forGetter(()), (App)MessageBody.CODEC.forGetter(SignedMessage::signedBody), (App)TextCodecs.CODEC.optionalFieldOf("unsigned_content").forGetter(()), (App)FilterMask.CODEC.optionalFieldOf("filter_mask", FilterMask.PASS_THROUGH).forGetter(SignedMessage::filterMask)).apply((Applicative)instance, ())); }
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
/*     */   public static SignedMessage ofUnsigned(String content) {
/*  53 */     return ofUnsigned(NIL_UUID, content);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SignedMessage ofUnsigned(UUID sender, String content) {
/*  60 */     MessageBody messageBody = MessageBody.ofUnsigned(content);
/*  61 */     MessageLink messageLink = MessageLink.of(sender);
/*  62 */     return new SignedMessage(messageLink, null, messageBody, null, FilterMask.PASS_THROUGH);
/*     */   }
/*     */   
/*     */   public SignedMessage withUnsignedContent(Text unsignedContent) {
/*  66 */     Text text = !unsignedContent.equals(Text.literal(getSignedContent())) ? unsignedContent : null;
/*  67 */     return new SignedMessage(this.link, this.signature, this.signedBody, text, this.filterMask);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SignedMessage withoutUnsigned() {
/*  76 */     return (this.unsignedContent != null) ? new SignedMessage(this.link, this.signature, this.signedBody, null, this.filterMask) : this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SignedMessage withFilterMask(FilterMask filterMask) {
/*  83 */     return this.filterMask.equals(filterMask) ? this : new SignedMessage(this.link, this.signature, this.signedBody, this.unsignedContent, filterMask);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SignedMessage withFilterMaskEnabled(boolean enabled) {
/*  91 */     return withFilterMask(enabled ? this.filterMask : FilterMask.PASS_THROUGH);
/*     */   }
/*     */   
/*     */   public SignedMessage stripSignature() {
/*  95 */     MessageBody messageBody = MessageBody.ofUnsigned(getSignedContent());
/*  96 */     MessageLink messageLink = MessageLink.of(getSender());
/*  97 */     return new SignedMessage(messageLink, null, messageBody, this.unsignedContent, this.filterMask);
/*     */   }
/*     */   
/*     */   public static void update(SignatureUpdatable.SignatureUpdater updater, MessageLink link, MessageBody body) throws SignatureException {
/* 101 */     updater.update(Ints.toByteArray(1));
/* 102 */     link.update(updater);
/* 103 */     body.update(updater);
/*     */   }
/*     */   
/*     */   public boolean verify(SignatureVerifier verifier) {
/* 107 */     return (this.signature != null && this.signature.verify(verifier, updater -> update(updater, this.link, this.signedBody)));
/*     */   }
/*     */   
/*     */   public String getSignedContent() {
/* 111 */     return this.signedBody.content();
/*     */   }
/*     */   
/*     */   public Text getContent() {
/* 115 */     return Objects.<Text>requireNonNullElseGet(this.unsignedContent, () -> Text.literal(getSignedContent()));
/*     */   }
/*     */   
/*     */   public Instant getTimestamp() {
/* 119 */     return this.signedBody.timestamp();
/*     */   }
/*     */   
/*     */   public long getSalt() {
/* 123 */     return this.signedBody.salt();
/*     */   }
/*     */   
/*     */   public boolean isExpiredOnServer(Instant currentTime) {
/* 127 */     return currentTime.isAfter(getTimestamp().plus(SERVERBOUND_TIME_TO_LIVE));
/*     */   }
/*     */   
/*     */   public boolean isExpiredOnClient(Instant currentTime) {
/* 131 */     return currentTime.isAfter(getTimestamp().plus(CLIENTBOUND_TIME_TO_LIVE));
/*     */   }
/*     */   
/*     */   public UUID getSender() {
/* 135 */     return this.link.sender();
/*     */   }
/*     */   
/*     */   public boolean isSenderMissing() {
/* 139 */     return getSender().equals(NIL_UUID);
/*     */   }
/*     */   
/*     */   public boolean hasSignature() {
/* 143 */     return (this.signature != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canVerifyFrom(UUID sender) {
/* 154 */     return (hasSignature() && this.link.sender().equals(sender));
/*     */   }
/*     */   
/*     */   public boolean isFullyFiltered() {
/* 158 */     return this.filterMask.isFullyFiltered();
/*     */   }
/*     */   
/*     */   public static String toString(SignedMessage message) {
/* 162 */     return "'" + message.signedBody.content() + "' @ " + String.valueOf(message.signedBody.timestamp()) + "\n - From: " + 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 167 */       String.valueOf(message.link.sender()) + "/" + String.valueOf(message.link.sessionId()) + ", message #" + message.link.index() + "\n - Salt: " + message.signedBody
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 173 */       .salt() + "\n - Signature: " + 
/*     */       
/* 175 */       MessageSignatureData.toString(message.signature) + "\n - Last Seen: [\n" + (String)message.signedBody
/*     */ 
/*     */       
/* 178 */       .lastSeenMessages().entries().stream()
/*     */ 
/*     */       
/* 181 */       .map(entry -> "     " + MessageSignatureData.toString(entry) + "\n")
/* 182 */       .collect(Collectors.joining()) + " ]\n";
/*     */   }
/*     */   
/*     */   public SignedMessage(MessageLink messageLink, @Nullable MessageSignatureData messageSignatureData, MessageBody messageBody, @Nullable Text text, FilterMask filterMask) {
/*     */     this.link = messageLink;
/*     */     this.signature = messageSignatureData;
/*     */     this.signedBody = messageBody;
/*     */     this.unsignedContent = text;
/*     */     this.filterMask = filterMask;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/SignedMessage;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/message/SignedMessage;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/SignedMessage;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/message/SignedMessage;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/SignedMessage;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/message/SignedMessage;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public MessageLink link() {
/*     */     return this.link;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public MessageSignatureData signature() {
/*     */     return this.signature;
/*     */   }
/*     */   
/*     */   public MessageBody signedBody() {
/*     */     return this.signedBody;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Text unsignedContent() {
/*     */     return this.unsignedContent;
/*     */   }
/*     */   
/*     */   public FilterMask filterMask() {
/*     */     return this.filterMask;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\SignedMessage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */