/*    */ package net.minecraft.util.math.noise;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
/*    */ import it.unimi.dsi.fastutil.ints.IntSortedSet;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.random.CheckedRandom;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class OctaveSimplexNoiseSampler {
/*    */   private final SimplexNoiseSampler[] octaveSamplers;
/*    */   private final double persistence;
/*    */   private final double lacunarity;
/*    */   
/*    */   public OctaveSimplexNoiseSampler(Random random, List<Integer> octaves) {
/* 16 */     this(random, (IntSortedSet)new IntRBTreeSet(octaves));
/*    */   }
/*    */   
/*    */   private OctaveSimplexNoiseSampler(Random random, IntSortedSet octaves) {
/* 20 */     if (octaves.isEmpty()) {
/* 21 */       throw new IllegalArgumentException("Need some octaves!");
/*    */     }
/* 23 */     int i = -octaves.firstInt();
/* 24 */     int j = octaves.lastInt();
/* 25 */     int k = i + j + 1;
/* 26 */     if (k < 1) {
/* 27 */       throw new IllegalArgumentException("Total number of octaves needs to be >= 1");
/*    */     }
/* 29 */     SimplexNoiseSampler simplexNoiseSampler = new SimplexNoiseSampler(random);
/* 30 */     int l = j;
/* 31 */     this.octaveSamplers = new SimplexNoiseSampler[k];
/* 32 */     if (l >= 0 && l < k && octaves.contains(0)) {
/* 33 */       this.octaveSamplers[l] = simplexNoiseSampler;
/*    */     }
/*    */     
/* 36 */     for (int m = l + 1; m < k; m++) {
/* 37 */       if (m >= 0 && octaves.contains(l - m)) {
/* 38 */         this.octaveSamplers[m] = new SimplexNoiseSampler(random);
/*    */       } else {
/* 40 */         random.skip(262);
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     if (j > 0) {
/* 45 */       long n = (long)(simplexNoiseSampler.sample(simplexNoiseSampler.originX, simplexNoiseSampler.originY, simplexNoiseSampler.originZ) * 9.223372036854776E18D);
/* 46 */       ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(n));
/*    */       
/* 48 */       for (int o = l - 1; o >= 0; o--) {
/* 49 */         if (o < k && octaves.contains(l - o)) {
/* 50 */           this.octaveSamplers[o] = new SimplexNoiseSampler((Random)chunkRandom);
/*    */         } else {
/* 52 */           chunkRandom.skip(262);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 57 */     this.lacunarity = Math.pow(2.0D, j);
/* 58 */     this.persistence = 1.0D / (Math.pow(2.0D, k) - 1.0D);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double sample(double x, double y, boolean useOrigin) {
/* 64 */     double d = 0.0D;
/* 65 */     double e = this.lacunarity;
/* 66 */     double f = this.persistence;
/*    */     
/* 68 */     for (SimplexNoiseSampler simplexNoiseSampler : this.octaveSamplers) {
/* 69 */       if (simplexNoiseSampler != null) {
/* 70 */         d += simplexNoiseSampler.sample(x * e + (useOrigin ? simplexNoiseSampler.originX : 0.0D), y * e + (useOrigin ? simplexNoiseSampler.originY : 0.0D)) * f;
/*    */       }
/*    */       
/* 73 */       e /= 2.0D;
/* 74 */       f *= 2.0D;
/*    */     } 
/*    */     
/* 77 */     return d;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\OctaveSimplexNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */