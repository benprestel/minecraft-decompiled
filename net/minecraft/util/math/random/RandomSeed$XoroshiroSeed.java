/*    */ package net.minecraft.util.math.random;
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
/*    */ 
/*    */ 
/*    */ public final class XoroshiroSeed
/*    */   extends Record
/*    */ {
/*    */   private final long seedLo;
/*    */   private final long seedHi;
/*    */   
/*    */   public XoroshiroSeed(long l, long m) {
/*    */     this.seedLo = l;
/*    */     this.seedHi = m;
/*    */   }
/*    */   
/*    */   public XoroshiroSeed split(long seedLo, long seedHi) {
/* 49 */     return new XoroshiroSeed(this.seedLo ^ seedLo, this.seedHi ^ seedHi);
/*    */   }
/*    */   
/*    */   public XoroshiroSeed split(XoroshiroSeed seed) {
/* 53 */     return split(seed.seedLo, seed.seedHi);
/*    */   }
/*    */   
/*    */   public XoroshiroSeed mix() {
/* 57 */     return new XoroshiroSeed(RandomSeed.mixStafford13(this.seedLo), RandomSeed.mixStafford13(this.seedHi));
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/random/RandomSeed$XoroshiroSeed;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long seedLo() {
/*    */     return this.seedLo;
/*    */   }
/*    */   
/*    */   public long seedHi() {
/*    */     return this.seedHi;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSeed$XoroshiroSeed.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */