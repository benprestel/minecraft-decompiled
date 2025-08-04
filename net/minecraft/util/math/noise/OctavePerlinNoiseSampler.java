/*     */ package net.minecraft.util.math.noise;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
/*     */ import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSortedSet;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSplitter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class OctavePerlinNoiseSampler
/*     */ {
/*     */   private static final int field_31704 = 33554432;
/*     */   private final PerlinNoiseSampler[] octaveSamplers;
/*     */   private final int firstOctave;
/*     */   private final DoubleList amplitudes;
/*     */   private final double persistence;
/*     */   private final double lacunarity;
/*     */   private final double maxValue;
/*     */   
/*     */   @Deprecated
/*     */   public static OctavePerlinNoiseSampler createLegacy(Random random, IntStream octaves) {
/*  34 */     return new OctavePerlinNoiseSampler(random, calculateAmplitudes((IntSortedSet)new IntRBTreeSet(octaves.boxed().collect(ImmutableList.toImmutableList()))), false);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static OctavePerlinNoiseSampler createLegacy(Random random, int offset, DoubleList amplitudes) {
/*  40 */     return new OctavePerlinNoiseSampler(random, Pair.of(Integer.valueOf(offset), amplitudes), false);
/*     */   }
/*     */   
/*     */   public static OctavePerlinNoiseSampler create(Random random, IntStream octaves) {
/*  44 */     return create(random, octaves.boxed().collect(ImmutableList.toImmutableList()));
/*     */   }
/*     */   
/*     */   public static OctavePerlinNoiseSampler create(Random random, List<Integer> octaves) {
/*  48 */     return new OctavePerlinNoiseSampler(random, calculateAmplitudes((IntSortedSet)new IntRBTreeSet(octaves)), true);
/*     */   }
/*     */   
/*     */   public static OctavePerlinNoiseSampler create(Random random, int offset, double firstAmplitude, double... amplitudes) {
/*  52 */     DoubleArrayList doubleArrayList = new DoubleArrayList(amplitudes);
/*  53 */     doubleArrayList.add(0, firstAmplitude);
/*  54 */     return new OctavePerlinNoiseSampler(random, Pair.of(Integer.valueOf(offset), doubleArrayList), true);
/*     */   }
/*     */   
/*     */   public static OctavePerlinNoiseSampler create(Random random, int offset, DoubleList amplitudes) {
/*  58 */     return new OctavePerlinNoiseSampler(random, Pair.of(Integer.valueOf(offset), amplitudes), true);
/*     */   }
/*     */   
/*     */   private static Pair<Integer, DoubleList> calculateAmplitudes(IntSortedSet octaves) {
/*  62 */     if (octaves.isEmpty()) {
/*  63 */       throw new IllegalArgumentException("Need some octaves!");
/*     */     }
/*  65 */     int i = -octaves.firstInt();
/*  66 */     int j = octaves.lastInt();
/*  67 */     int k = i + j + 1;
/*  68 */     if (k < 1) {
/*  69 */       throw new IllegalArgumentException("Total number of octaves needs to be >= 1");
/*     */     }
/*  71 */     DoubleArrayList doubleArrayList = new DoubleArrayList(new double[k]);
/*  72 */     IntBidirectionalIterator intBidirectionalIterator = octaves.iterator();
/*     */     
/*  74 */     while (intBidirectionalIterator.hasNext()) {
/*  75 */       int l = intBidirectionalIterator.nextInt();
/*  76 */       doubleArrayList.set(l + i, 1.0D);
/*     */     } 
/*     */     
/*  79 */     return Pair.of(Integer.valueOf(-i), doubleArrayList);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected OctavePerlinNoiseSampler(Random random, Pair<Integer, DoubleList> firstOctaveAndAmplitudes, boolean xoroshiro) {
/*  85 */     this.firstOctave = ((Integer)firstOctaveAndAmplitudes.getFirst()).intValue();
/*  86 */     this.amplitudes = (DoubleList)firstOctaveAndAmplitudes.getSecond();
/*  87 */     int i = this.amplitudes.size();
/*  88 */     int j = -this.firstOctave;
/*  89 */     this.octaveSamplers = new PerlinNoiseSampler[i];
/*  90 */     if (xoroshiro) {
/*  91 */       RandomSplitter randomSplitter = random.nextSplitter();
/*     */       
/*  93 */       for (int k = 0; k < i; k++) {
/*  94 */         if (this.amplitudes.getDouble(k) != 0.0D) {
/*  95 */           int l = this.firstOctave + k;
/*  96 */           this.octaveSamplers[k] = new PerlinNoiseSampler(randomSplitter.split("octave_" + l));
/*     */         } 
/*     */       } 
/*     */     } else {
/* 100 */       PerlinNoiseSampler perlinNoiseSampler = new PerlinNoiseSampler(random);
/* 101 */       if (j >= 0 && j < i) {
/* 102 */         double d = this.amplitudes.getDouble(j);
/* 103 */         if (d != 0.0D) {
/* 104 */           this.octaveSamplers[j] = perlinNoiseSampler;
/*     */         }
/*     */       } 
/*     */       
/* 108 */       for (int k = j - 1; k >= 0; k--) {
/* 109 */         if (k < i) {
/* 110 */           double e = this.amplitudes.getDouble(k);
/* 111 */           if (e != 0.0D) {
/* 112 */             this.octaveSamplers[k] = new PerlinNoiseSampler(random);
/*     */           } else {
/* 114 */             skipCalls(random);
/*     */           } 
/*     */         } else {
/* 117 */           skipCalls(random);
/*     */         } 
/*     */       } 
/*     */       
/* 121 */       if (Arrays.<PerlinNoiseSampler>stream(this.octaveSamplers).filter(Objects::nonNull).count() != this.amplitudes.stream().filter(amplitude -> (amplitude.doubleValue() != 0.0D)).count()) {
/* 122 */         throw new IllegalStateException("Failed to create correct number of noise levels for given non-zero amplitudes");
/*     */       }
/*     */       
/* 125 */       if (j < i - 1) {
/* 126 */         throw new IllegalArgumentException("Positive octaves are temporarily disabled");
/*     */       }
/*     */     } 
/*     */     
/* 130 */     this.lacunarity = Math.pow(2.0D, -j);
/* 131 */     this.persistence = Math.pow(2.0D, (i - 1)) / (Math.pow(2.0D, i) - 1.0D);
/* 132 */     this.maxValue = getTotalAmplitude(2.0D);
/*     */   }
/*     */   
/*     */   protected double getMaxValue() {
/* 136 */     return this.maxValue;
/*     */   }
/*     */   
/*     */   private static void skipCalls(Random random) {
/* 140 */     random.skip(262);
/*     */   }
/*     */   
/*     */   public double sample(double x, double y, double z) {
/* 144 */     return sample(x, y, z, 0.0D, 0.0D, false);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public double sample(double x, double y, double z, double yScale, double yMax, boolean useOrigin) {
/* 149 */     double d = 0.0D;
/* 150 */     double e = this.lacunarity;
/* 151 */     double f = this.persistence;
/*     */     
/* 153 */     for (int i = 0; i < this.octaveSamplers.length; i++) {
/* 154 */       PerlinNoiseSampler perlinNoiseSampler = this.octaveSamplers[i];
/* 155 */       if (perlinNoiseSampler != null) {
/* 156 */         double g = perlinNoiseSampler.sample(maintainPrecision(x * e), useOrigin ? -perlinNoiseSampler.originY : maintainPrecision(y * e), maintainPrecision(z * e), yScale * e, yMax * e);
/*     */ 
/*     */         
/* 159 */         d += this.amplitudes.getDouble(i) * g * f;
/*     */       } 
/*     */       
/* 162 */       e *= 2.0D;
/* 163 */       f /= 2.0D;
/*     */     } 
/*     */     
/* 166 */     return d;
/*     */   }
/*     */   
/*     */   public double method_40556(double d) {
/* 170 */     return getTotalAmplitude(d + 2.0D);
/*     */   }
/*     */   
/*     */   private double getTotalAmplitude(double scale) {
/* 174 */     double d = 0.0D;
/* 175 */     double e = this.persistence;
/*     */     
/* 177 */     for (int i = 0; i < this.octaveSamplers.length; i++) {
/* 178 */       PerlinNoiseSampler perlinNoiseSampler = this.octaveSamplers[i];
/* 179 */       if (perlinNoiseSampler != null) {
/* 180 */         d += this.amplitudes.getDouble(i) * scale * e;
/*     */       }
/*     */       
/* 183 */       e /= 2.0D;
/*     */     } 
/*     */     
/* 186 */     return d;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PerlinNoiseSampler getOctave(int octave) {
/* 191 */     return this.octaveSamplers[this.octaveSamplers.length - 1 - octave];
/*     */   }
/*     */   
/*     */   public static double maintainPrecision(double value) {
/* 195 */     return value - MathHelper.lfloor(value / 3.3554432E7D + 0.5D) * 3.3554432E7D;
/*     */   }
/*     */   
/*     */   protected int getFirstOctave() {
/* 199 */     return this.firstOctave;
/*     */   }
/*     */   
/*     */   protected DoubleList getAmplitudes() {
/* 203 */     return this.amplitudes;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void addDebugInfo(StringBuilder info) {
/* 208 */     info.append("PerlinNoise{");
/* 209 */     List<String> list = this.amplitudes.stream().map(double_ -> String.format(Locale.ROOT, "%.2f", new Object[] { double_ })).toList();
/* 210 */     info.append("first octave: ").append(this.firstOctave).append(", amplitudes: ").append(list).append(", noise levels: [");
/*     */     
/* 212 */     for (int i = 0; i < this.octaveSamplers.length; i++) {
/* 213 */       info.append(i).append(": ");
/* 214 */       PerlinNoiseSampler perlinNoiseSampler = this.octaveSamplers[i];
/* 215 */       if (perlinNoiseSampler == null) {
/* 216 */         info.append("null");
/*     */       } else {
/* 218 */         perlinNoiseSampler.addDebugInfo(info);
/*     */       } 
/*     */       
/* 221 */       info.append(", ");
/*     */     } 
/*     */     
/* 224 */     info.append("]");
/* 225 */     info.append("}");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\OctavePerlinNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */