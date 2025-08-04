/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.security.PrivateKey;
/*    */ import java.time.Instant;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ 
/*    */ public final class PlayerKeyPair
/*    */   extends Record
/*    */ {
/*    */   private final PrivateKey privateKey;
/*    */   private final PlayerPublicKey publicKey;
/*    */   
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NetworkEncryptionUtils.RSA_PRIVATE_KEY_CODEC.fieldOf("private_key").forGetter(PlayerKeyPair::privateKey), (App)PlayerPublicKey.CODEC.fieldOf("public_key").forGetter(PlayerKeyPair::publicKey), (App)Codecs.INSTANT.fieldOf("refreshed_after").forGetter(PlayerKeyPair::refreshedAfter)).apply((Applicative)instance, PlayerKeyPair::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Instant refreshedAfter;
/*    */   public static final Codec<PlayerKeyPair> CODEC;
/*    */   
/*    */   public Instant refreshedAfter() {
/*    */     return this.refreshedAfter;
/*    */   }
/*    */   
/*    */   public boolean needsRefreshing() {
/* 32 */     return this.refreshedAfter.isBefore(Instant.now());
/*    */   }
/*    */   
/*    */   public PlayerPublicKey publicKey() {
/*    */     return this.publicKey;
/*    */   }
/*    */   
/*    */   public PrivateKey privateKey() {
/*    */     return this.privateKey;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/encryption/PlayerKeyPair;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/encryption/PlayerKeyPair;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/encryption/PlayerKeyPair;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerKeyPair;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/encryption/PlayerKeyPair;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/encryption/PlayerKeyPair;
/*    */   }
/*    */   
/*    */   public PlayerKeyPair(PrivateKey privateKey, PlayerPublicKey playerPublicKey, Instant instant) {
/*    */     this.privateKey = privateKey;
/*    */     this.publicKey = playerPublicKey;
/*    */     this.refreshedAfter = instant;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PlayerKeyPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */