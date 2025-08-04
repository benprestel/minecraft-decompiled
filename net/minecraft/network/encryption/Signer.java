/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.security.PrivateKey;
/*    */ import java.security.Signature;
/*    */ import java.security.SignatureException;
/*    */ import java.util.Objects;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public interface Signer {
/*    */   public static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   default byte[] sign(byte[] data) {
/* 14 */     return sign(updater -> updater.update(bs));
/*    */   }
/*    */   
/*    */   static Signer create(PrivateKey privateKey, String algorithm) {
/* 18 */     return updatable -> {
/*    */         try {
/*    */           Signature signature = Signature.getInstance(string); signature.initSign(privateKey);
/*    */           Objects.requireNonNull(signature);
/*    */           updatable.update(signature::update);
/*    */           return signature.sign();
/* 24 */         } catch (Exception exception) {
/*    */           throw new IllegalStateException("Failed to sign message", exception);
/*    */         } 
/*    */       };
/*    */   }
/*    */   
/*    */   byte[] sign(SignatureUpdatable paramSignatureUpdatable);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\Signer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */