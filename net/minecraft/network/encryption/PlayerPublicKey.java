/*     */ package net.minecraft.network.encryption;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.security.PublicKey;
/*     */ import java.time.Duration;
/*     */ import java.time.Instant;
/*     */ import java.util.Arrays;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.TextifiedException;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PlayerPublicKey
/*     */   extends Record
/*     */ {
/*     */   private final PublicKeyData data;
/*     */   public static final Text EXPIRED_PUBLIC_KEY_TEXT = (Text)Text.translatable("multiplayer.disconnect.expired_public_key");
/*     */   private static final Text INVALID_PUBLIC_KEY_SIGNATURE_TEXT = (Text)Text.translatable("multiplayer.disconnect.invalid_public_key_signature");
/*     */   public static final Duration EXPIRATION_GRACE_PERIOD = Duration.ofHours(8L);
/*     */   public static final Codec<PlayerPublicKey> CODEC = PublicKeyData.CODEC.xmap(PlayerPublicKey::new, PlayerPublicKey::data);
/*     */   
/*     */   public PlayerPublicKey(PublicKeyData publicKeyData) {
/*     */     this.data = publicKeyData;
/*     */   }
/*     */   
/*     */   public static PlayerPublicKey verifyAndDecode(SignatureVerifier servicesSignatureVerifier, UUID playerUuid, PublicKeyData publicKeyData) throws PublicKeyException {
/*  41 */     if (!publicKeyData.verifyKey(servicesSignatureVerifier, playerUuid)) {
/*  42 */       throw new PublicKeyException(INVALID_PUBLIC_KEY_SIGNATURE_TEXT);
/*     */     }
/*  44 */     return new PlayerPublicKey(publicKeyData); } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/PlayerPublicKey;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerPublicKey;
/*     */   } public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/PlayerPublicKey;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerPublicKey;
/*     */   } public SignatureVerifier createSignatureInstance() {
/*  49 */     return SignatureVerifier.create(this.data.key, "SHA256withRSA");
/*     */   } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/PlayerPublicKey;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/encryption/PlayerPublicKey;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   } public PublicKeyData data() {
/*     */     return this.data;
/*     */   } public static final class PublicKeyData extends Record { static {
/*  55 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.INSTANT.fieldOf("expires_at").forGetter(PublicKeyData::expiresAt), (App)NetworkEncryptionUtils.RSA_PUBLIC_KEY_CODEC.fieldOf("key").forGetter(PublicKeyData::key), (App)Codecs.BASE_64.fieldOf("signature_v2").forGetter(PublicKeyData::keySignature)).apply((Applicative)instance, PublicKeyData::new));
/*     */     }
/*     */     private final Instant expiresAt;
/*     */     final PublicKey key;
/*     */     private final byte[] keySignature;
/*     */     private static final int KEY_SIGNATURE_MAX_SIZE = 4096;
/*     */     public static final Codec<PublicKeyData> CODEC;
/*     */     
/*     */     public PublicKeyData(PacketByteBuf buf) {
/*  64 */       this(buf.readInstant(), buf.readPublicKey(), buf.readByteArray(4096));
/*     */     }
/*     */     
/*     */     public void write(PacketByteBuf buf) {
/*  68 */       buf.writeInstant(this.expiresAt);
/*  69 */       buf.writePublicKey(this.key);
/*  70 */       buf.writeByteArray(this.keySignature);
/*     */     }
/*     */     
/*     */     boolean verifyKey(SignatureVerifier servicesSignatureVerifier, UUID playerUuid) {
/*  74 */       return servicesSignatureVerifier.validate(toSerializedString(playerUuid), this.keySignature);
/*     */     }
/*     */     
/*     */     private byte[] toSerializedString(UUID playerUuid) {
/*  78 */       byte[] bs = this.key.getEncoded();
/*  79 */       byte[] cs = new byte[24 + bs.length];
/*  80 */       ByteBuffer byteBuffer = ByteBuffer.wrap(cs).order(ByteOrder.BIG_ENDIAN);
/*  81 */       byteBuffer.putLong(playerUuid.getMostSignificantBits()).putLong(playerUuid.getLeastSignificantBits()).putLong(this.expiresAt.toEpochMilli()).put(bs);
/*  82 */       return cs;
/*     */     }
/*     */     
/*     */     public boolean isExpired() {
/*  86 */       return this.expiresAt.isBefore(Instant.now()); }
/*     */     public PublicKeyData(Instant instant, PublicKey publicKey, byte[] bs) {
/*     */       this.expiresAt = instant;
/*     */       this.key = publicKey;
/*     */       this.keySignature = bs;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/PlayerPublicKey$PublicKeyData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerPublicKey$PublicKeyData;
/*  93 */     } public boolean isExpired(Duration gracePeriod) { return this.expiresAt.plus(gracePeriod).isBefore(Instant.now()); }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/PlayerPublicKey$PublicKeyData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerPublicKey$PublicKeyData; }
/*     */     public Instant expiresAt() { return this.expiresAt; }
/*     */     public PublicKey key() { return this.key; } public boolean equals(Object o) {
/*  97 */       if (o instanceof PublicKeyData) { PublicKeyData publicKeyData = (PublicKeyData)o;
/*     */         
/*  99 */         return (this.expiresAt.equals(publicKeyData.expiresAt) && this.key.equals(publicKeyData.key) && Arrays.equals(this.keySignature, publicKeyData.keySignature)); }
/*     */       
/*     */       return false;
/*     */     } public byte[] keySignature() {
/*     */       return this.keySignature;
/*     */     } } public static class PublicKeyException extends TextifiedException { public PublicKeyException(Text text) {
/* 105 */       super(text);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PlayerPublicKey.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */