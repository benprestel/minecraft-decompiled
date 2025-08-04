/*    */ package net.minecraft.network.encryption;
/*    */ import com.mojang.authlib.yggdrasil.ServicesKeyInfo;
/*    */ import com.mojang.authlib.yggdrasil.ServicesKeySet;
/*    */ import com.mojang.authlib.yggdrasil.ServicesKeyType;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.security.PublicKey;
/*    */ import java.security.Signature;
/*    */ import java.security.SignatureException;
/*    */ import java.util.Collection;
/*    */ import java.util.Objects;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public interface SignatureVerifier {
/* 15 */   public static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static final SignatureVerifier NOOP = (updatable, signatureData) -> true;
/*    */ 
/*    */   
/*    */   default boolean validate(byte[] signedData, byte[] signatureData) {
/* 21 */     return validate(updater -> updater.update(bs), signatureData);
/*    */   }
/*    */   
/*    */   private static boolean verify(SignatureUpdatable updatable, byte[] signatureData, Signature signature) throws SignatureException {
/* 25 */     Objects.requireNonNull(signature); updatable.update(signature::update);
/* 26 */     return signature.verify(signatureData);
/*    */   }
/*    */   
/*    */   static SignatureVerifier create(PublicKey publicKey, String algorithm) {
/* 30 */     return (updatable, signatureData) -> {
/*    */         try {
/*    */           Signature signature = Signature.getInstance(string);
/*    */           signature.initVerify(publicKey);
/*    */           return verify(updatable, signatureData, signature);
/* 35 */         } catch (Exception exception) {
/*    */           LOGGER.error("Failed to verify signature", exception);
/*    */           return false;
/*    */         } 
/*    */       };
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   static SignatureVerifier create(ServicesKeySet servicesKeySet, ServicesKeyType servicesKeyType) {
/* 44 */     Collection<ServicesKeyInfo> collection = servicesKeySet.keys(servicesKeyType);
/* 45 */     return collection.isEmpty() ? null : ((updatable, signatureData) -> collection.stream().anyMatch(()));
/*    */   }
/*    */   
/*    */   boolean validate(SignatureUpdatable paramSignatureUpdatable, byte[] paramArrayOfbyte);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\SignatureVerifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */