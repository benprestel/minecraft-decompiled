/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import com.google.common.base.Charsets;
/*    */ import com.google.common.hash.HashFunction;
/*    */ import com.google.common.hash.Hashing;
/*    */ import com.google.common.primitives.Longs;
/*    */ import java.util.concurrent.atomic.AtomicLong;
/*    */ 
/*    */ public final class RandomSeed {
/*    */   public static final long GOLDEN_RATIO_64 = -7046029254386353131L;
/*    */   public static final long SILVER_RATIO_64 = 7640891576956012809L;
/*    */   private static final HashFunction MD5_HASH = Hashing.md5();
/*    */   private static final AtomicLong SEED_UNIQUIFIER = new AtomicLong(8682522807148012L);
/*    */   
/*    */   @VisibleForTesting
/*    */   public static long mixStafford13(long seed) {
/* 18 */     seed = (seed ^ seed >>> 30L) * -4658895280553007687L;
/* 19 */     seed = (seed ^ seed >>> 27L) * -7723592293110705685L;
/* 20 */     return seed ^ seed >>> 31L;
/*    */   }
/*    */   
/*    */   public static XoroshiroSeed createUnmixedXoroshiroSeed(long seed) {
/* 24 */     long l = seed ^ 0x6A09E667F3BCC909L;
/* 25 */     long m = l + -7046029254386353131L;
/* 26 */     return new XoroshiroSeed(l, m);
/*    */   }
/*    */   
/*    */   public static XoroshiroSeed createXoroshiroSeed(long seed) {
/* 30 */     return createUnmixedXoroshiroSeed(seed).mix();
/*    */   }
/*    */   
/*    */   public static XoroshiroSeed createXoroshiroSeed(String seed) {
/* 34 */     byte[] bs = MD5_HASH.hashString(seed, Charsets.UTF_8).asBytes();
/* 35 */     long l = Longs.fromBytes(bs[0], bs[1], bs[2], bs[3], bs[4], bs[5], bs[6], bs[7]);
/* 36 */     long m = Longs.fromBytes(bs[8], bs[9], bs[10], bs[11], bs[12], bs[13], bs[14], bs[15]);
/* 37 */     return new XoroshiroSeed(l, m);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long getSeed() {
/* 44 */     return SEED_UNIQUIFIER.updateAndGet(seedUniquifier -> seedUniquifier * 1181783497276652981L) ^ System.nanoTime();
/*    */   }
/*    */   public static final class XoroshiroSeed extends Record {
/*    */     private final long seedLo;
/*    */     
/* 49 */     public XoroshiroSeed split(long seedLo, long seedHi) { return new XoroshiroSeed(this.seedLo ^ seedLo, this.seedHi ^ seedHi); } private final long seedHi; public XoroshiroSeed(long l, long m) {
/*    */       this.seedLo = l;
/*    */       this.seedHi = m;
/*    */     } public XoroshiroSeed split(XoroshiroSeed seed) {
/* 53 */       return split(seed.seedLo, seed.seedHi);
/*    */     }
/*    */     
/*    */     public XoroshiroSeed mix() {
/* 57 */       return new XoroshiroSeed(RandomSeed.mixStafford13(this.seedLo), RandomSeed.mixStafford13(this.seedHi));
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public long seedLo() {
/*    */       return this.seedLo;
/*    */     }
/*    */     
/*    */     public long seedHi() {
/*    */       return this.seedHi;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSeed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */