/*     */ package net.minecraft.network.encryption;
/*     */ 
/*     */ import com.google.common.primitives.Longs;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import it.unimi.dsi.fastutil.bytes.ByteArrays;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.security.Key;
/*     */ import java.security.KeyFactory;
/*     */ import java.security.KeyPair;
/*     */ import java.security.KeyPairGenerator;
/*     */ import java.security.MessageDigest;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.PublicKey;
/*     */ import java.security.SecureRandom;
/*     */ import java.security.spec.EncodedKeySpec;
/*     */ import java.security.spec.PKCS8EncodedKeySpec;
/*     */ import java.security.spec.X509EncodedKeySpec;
/*     */ import java.util.Base64;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import javax.crypto.Cipher;
/*     */ import javax.crypto.KeyGenerator;
/*     */ import javax.crypto.SecretKey;
/*     */ import javax.crypto.spec.IvParameterSpec;
/*     */ import javax.crypto.spec.SecretKeySpec;
/*     */ import net.minecraft.network.PacketByteBuf;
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
/*     */ public class NetworkEncryptionUtils
/*     */ {
/*     */   private static final String AES = "AES";
/*     */   private static final int AES_KEY_LENGTH = 128;
/*     */   private static final String RSA = "RSA";
/*     */   private static final int RSA_KEY_LENGTH = 1024;
/*     */   private static final String ISO_8859_1 = "ISO_8859_1";
/*     */   private static final String SHA1 = "SHA-1";
/*     */   public static final String SHA256_WITH_RSA = "SHA256withRSA";
/*     */   public static final int SHA256_BITS = 256;
/*     */   private static final String RSA_PRIVATE_KEY_PREFIX = "-----BEGIN RSA PRIVATE KEY-----";
/*     */   private static final String RSA_PRIVATE_KEY_SUFFIX = "-----END RSA PRIVATE KEY-----";
/*     */   public static final String RSA_PUBLIC_KEY_PREFIX = "-----BEGIN RSA PUBLIC KEY-----";
/*     */   private static final String RSA_PUBLIC_KEY_SUFFIX = "-----END RSA PUBLIC KEY-----";
/*     */   public static final String LINEBREAK = "\n";
/*     */   public static final Base64.Encoder BASE64_ENCODER = Base64.getMimeEncoder(76, "\n".getBytes(StandardCharsets.UTF_8));
/*     */   public static final Codec<PublicKey> RSA_PUBLIC_KEY_CODEC;
/*     */   public static final Codec<PrivateKey> RSA_PRIVATE_KEY_CODEC;
/*     */   
/*     */   public static SecretKey generateSecretKey() throws NetworkEncryptionException {
/*     */     try {
/*  88 */       KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
/*  89 */       keyGenerator.init(128);
/*  90 */       return keyGenerator.generateKey();
/*  91 */     } catch (Exception exception) {
/*  92 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static KeyPair generateServerKeyPair() throws NetworkEncryptionException {
/*     */     try {
/* 103 */       KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
/* 104 */       keyPairGenerator.initialize(1024);
/* 105 */       return keyPairGenerator.generateKeyPair();
/* 106 */     } catch (Exception exception) {
/* 107 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] computeServerId(String baseServerId, PublicKey publicKey, SecretKey secretKey) throws NetworkEncryptionException {
/*     */     try {
/* 121 */       return hash(new byte[][] { baseServerId.getBytes("ISO_8859_1"), secretKey.getEncoded(), publicKey.getEncoded() });
/* 122 */     } catch (Exception exception) {
/* 123 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static byte[] hash(byte[]... bytes) throws Exception {
/* 131 */     MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
/*     */     
/* 133 */     for (byte[] bs : bytes) {
/* 134 */       messageDigest.update(bs);
/*     */     }
/*     */     
/* 137 */     return messageDigest.digest();
/*     */   }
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
/*     */   private static <T extends Key> T decodePem(String key, String prefix, String suffix, KeyDecoder<T> decoder) throws NetworkEncryptionException {
/* 151 */     int i = key.indexOf(prefix);
/* 152 */     if (i != -1) {
/* 153 */       i += prefix.length();
/* 154 */       int j = key.indexOf(suffix, i);
/* 155 */       key = key.substring(i, j + 1);
/*     */     } 
/*     */     
/*     */     try {
/* 159 */       return decoder.apply(Base64.getMimeDecoder().decode(key));
/* 160 */     } catch (IllegalArgumentException illegalArgumentException) {
/* 161 */       throw new NetworkEncryptionException(illegalArgumentException);
/*     */     } 
/*     */   }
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
/*     */   public static PrivateKey decodeRsaPrivateKeyPem(String key) throws NetworkEncryptionException {
/* 180 */     return decodePem(key, "-----BEGIN RSA PRIVATE KEY-----", "-----END RSA PRIVATE KEY-----", NetworkEncryptionUtils::decodeEncodedRsaPrivateKey);
/*     */   }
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
/*     */   public static PublicKey decodeRsaPublicKeyPem(String key) throws NetworkEncryptionException {
/* 198 */     return decodePem(key, "-----BEGIN RSA PUBLIC KEY-----", "-----END RSA PUBLIC KEY-----", NetworkEncryptionUtils::decodeEncodedRsaPublicKey);
/*     */   }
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
/*     */   public static String encodeRsaPublicKey(PublicKey key) {
/* 214 */     if (!"RSA".equals(key.getAlgorithm())) {
/* 215 */       throw new IllegalArgumentException("Public key must be RSA");
/*     */     }
/* 217 */     return "-----BEGIN RSA PUBLIC KEY-----\n" + BASE64_ENCODER.encodeToString(key.getEncoded()) + "\n-----END RSA PUBLIC KEY-----\n";
/*     */   }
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
/*     */   public static String encodeRsaPrivateKey(PrivateKey key) {
/* 234 */     if (!"RSA".equals(key.getAlgorithm())) {
/* 235 */       throw new IllegalArgumentException("Private key must be RSA");
/*     */     }
/* 237 */     return "-----BEGIN RSA PRIVATE KEY-----\n" + BASE64_ENCODER.encodeToString(key.getEncoded()) + "\n-----END RSA PRIVATE KEY-----\n";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static PrivateKey decodeEncodedRsaPrivateKey(byte[] key) throws NetworkEncryptionException {
/*     */     try {
/* 250 */       EncodedKeySpec encodedKeySpec = new PKCS8EncodedKeySpec(key);
/* 251 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 252 */       return keyFactory.generatePrivate(encodedKeySpec);
/* 253 */     } catch (Exception exception) {
/* 254 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PublicKey decodeEncodedRsaPublicKey(byte[] key) throws NetworkEncryptionException {
/*     */     try {
/* 267 */       EncodedKeySpec encodedKeySpec = new X509EncodedKeySpec(key);
/* 268 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 269 */       return keyFactory.generatePublic(encodedKeySpec);
/* 270 */     } catch (Exception exception) {
/* 271 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SecretKey decryptSecretKey(PrivateKey privateKey, byte[] encryptedSecretKey) throws NetworkEncryptionException {
/* 281 */     byte[] bs = decrypt(privateKey, encryptedSecretKey);
/*     */     
/*     */     try {
/* 284 */       return new SecretKeySpec(bs, "AES");
/* 285 */     } catch (Exception exception) {
/* 286 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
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
/*     */   public static byte[] encrypt(Key key, byte[] data) throws NetworkEncryptionException {
/* 300 */     return crypt(1, key, data);
/*     */   }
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
/*     */   public static byte[] decrypt(Key key, byte[] data) throws NetworkEncryptionException {
/* 313 */     return crypt(2, key, data);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static byte[] crypt(int opMode, Key key, byte[] data) throws NetworkEncryptionException {
/*     */     try {
/* 323 */       return createCipher(opMode, key.getAlgorithm(), key).doFinal(data);
/* 324 */     } catch (Exception exception) {
/* 325 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Cipher createCipher(int opMode, String algorithm, Key key) throws Exception {
/* 333 */     Cipher cipher = Cipher.getInstance(algorithm);
/* 334 */     cipher.init(opMode, key);
/* 335 */     return cipher;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Cipher cipherFromKey(int opMode, Key key) throws NetworkEncryptionException {
/*     */     try {
/* 347 */       Cipher cipher = Cipher.getInstance("AES/CFB8/NoPadding");
/* 348 */       cipher.init(opMode, key, new IvParameterSpec(key.getEncoded()));
/* 349 */       return cipher;
/* 350 */     } catch (Exception exception) {
/* 351 */       throw new NetworkEncryptionException(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   static {
/*     */     RSA_PUBLIC_KEY_CODEC = Codec.STRING.comapFlatMap(key -> {
/*     */           try {
/*     */             return (Function)DataResult.success(decodeRsaPublicKeyPem(key));
/*     */           } catch (NetworkEncryptionException networkEncryptionException) {
/*     */             Objects.requireNonNull(networkEncryptionException);
/*     */             return (Function)DataResult.error(networkEncryptionException::getMessage);
/*     */           } 
/*     */         }NetworkEncryptionUtils::encodeRsaPublicKey);
/*     */     RSA_PRIVATE_KEY_CODEC = Codec.STRING.comapFlatMap(key -> {
/*     */           try {
/*     */             return (Function)DataResult.success(decodeRsaPrivateKeyPem(key));
/*     */           } catch (NetworkEncryptionException networkEncryptionException) {
/*     */             Objects.requireNonNull(networkEncryptionException);
/*     */             return (Function)DataResult.error(networkEncryptionException::getMessage);
/*     */           } 
/*     */         }NetworkEncryptionUtils::encodeRsaPrivateKey);
/*     */   }
/*     */   
/*     */   public static class SecureRandomUtil
/*     */   {
/*     */     private static final SecureRandom SECURE_RANDOM = new SecureRandom();
/*     */     
/*     */     public static long nextLong() {
/* 379 */       return SECURE_RANDOM.nextLong();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class SignatureData
/*     */     extends Record
/*     */   {
/*     */     private final long salt;
/*     */     
/*     */     private final byte[] signature;
/*     */     
/*     */     public static final SignatureData NONE = new SignatureData(0L, ByteArrays.EMPTY_ARRAY);
/*     */     
/*     */     public SignatureData(PacketByteBuf buf) {
/* 394 */       this(buf.readLong(), buf.readByteArray());
/*     */     }
/*     */     
/*     */     public SignatureData(long l, byte[] bs) {
/*     */       this.salt = l;
/*     */       this.signature = bs;
/*     */     }
/*     */     
/*     */     public boolean isSignaturePresent() {
/* 403 */       return (this.signature.length > 0);
/*     */     }
/*     */     
/*     */     public static void write(PacketByteBuf buf, SignatureData signatureData) {
/* 407 */       buf.writeLong(signatureData.salt);
/* 408 */       buf.writeByteArray(signatureData.signature);
/*     */     }
/*     */     
/*     */     public byte[] getSalt() {
/* 412 */       return Longs.toByteArray(this.salt);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/encryption/NetworkEncryptionUtils$SignatureData;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public long salt() {
/*     */       return this.salt;
/*     */     }
/*     */     
/*     */     public byte[] signature() {
/*     */       return this.signature;
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface KeyDecoder<T extends Key> {
/*     */     T apply(byte[] param1ArrayOfbyte) throws NetworkEncryptionException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\NetworkEncryptionUtils.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */