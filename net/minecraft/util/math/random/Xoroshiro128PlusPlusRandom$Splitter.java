/*     */ package net.minecraft.util.math.random;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ public class Splitter
/*     */   implements RandomSplitter
/*     */ {
/*     */   private final long seedLo;
/*     */   private final long seedHi;
/*     */   
/*     */   public Splitter(long seedLo, long seedHi) {
/* 125 */     this.seedLo = seedLo;
/* 126 */     this.seedHi = seedHi;
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split(int x, int y, int z) {
/* 131 */     long l = MathHelper.hashCode(x, y, z);
/* 132 */     long m = l ^ this.seedLo;
/* 133 */     return new Xoroshiro128PlusPlusRandom(m, this.seedHi);
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split(String seed) {
/* 138 */     RandomSeed.XoroshiroSeed xoroshiroSeed = RandomSeed.createXoroshiroSeed(seed);
/* 139 */     return new Xoroshiro128PlusPlusRandom(xoroshiroSeed.split(this.seedLo, this.seedHi));
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split(long seed) {
/* 144 */     return new Xoroshiro128PlusPlusRandom(seed ^ this.seedLo, seed ^ this.seedHi);
/*     */   }
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public void addDebugInfo(StringBuilder info) {
/* 150 */     info.append("seedLo: ").append(this.seedLo).append(", seedHi: ").append(this.seedHi);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\Xoroshiro128PlusPlusRandom$Splitter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */