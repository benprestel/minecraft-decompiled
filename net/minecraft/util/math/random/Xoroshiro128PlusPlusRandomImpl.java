/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.stream.LongStream;
/*    */ import net.minecraft.util.Util;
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
/*    */ public class Xoroshiro128PlusPlusRandomImpl
/*    */ {
/*    */   private long seedLo;
/*    */   private long seedHi;
/*    */   public static final Codec<Xoroshiro128PlusPlusRandomImpl> CODEC;
/*    */   
/*    */   public Xoroshiro128PlusPlusRandomImpl(RandomSeed.XoroshiroSeed seed) {
/* 25 */     this(seed.seedLo(), seed.seedHi());
/*    */   }
/*    */   
/*    */   public Xoroshiro128PlusPlusRandomImpl(long seedLo, long seedHi) {
/* 29 */     this.seedLo = seedLo;
/* 30 */     this.seedHi = seedHi;
/* 31 */     if ((this.seedLo | this.seedHi) == 0L) {
/* 32 */       this.seedLo = -7046029254386353131L;
/* 33 */       this.seedHi = 7640891576956012809L;
/*    */     } 
/*    */   }
/*    */   
/*    */   public long next() {
/* 38 */     long l = this.seedLo;
/* 39 */     long m = this.seedHi;
/* 40 */     long n = Long.rotateLeft(l + m, 17) + l;
/* 41 */     m ^= l;
/* 42 */     this.seedLo = Long.rotateLeft(l, 49) ^ m ^ m << 21L;
/* 43 */     this.seedHi = Long.rotateLeft(m, 28);
/* 44 */     return n;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.LONG_STREAM.comapFlatMap(stream -> Util.decodeFixedLengthArray(stream, 2).map(()), random -> LongStream.of(new long[] { random.seedLo, random.seedHi }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\Xoroshiro128PlusPlusRandomImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */