/*     */ package net.minecraft.util.math.noise;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Locale;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ 
/*     */ public class InterpolatedNoiseSampler implements DensityFunction.Base {
/*  18 */   private static final Codec<Double> SCALE_AND_FACTOR_RANGE = Codec.doubleRange(0.001D, 1000.0D); private static final MapCodec<InterpolatedNoiseSampler> MAP_CODEC; public static final CodecHolder<InterpolatedNoiseSampler> CODEC = CodecHolder.of(MAP_CODEC); static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SCALE_AND_FACTOR_RANGE.fieldOf("xz_scale").forGetter(()), (App)SCALE_AND_FACTOR_RANGE.fieldOf("y_scale").forGetter(()), (App)SCALE_AND_FACTOR_RANGE.fieldOf("xz_factor").forGetter(()), (App)SCALE_AND_FACTOR_RANGE.fieldOf("y_factor").forGetter(()), (App)Codec.doubleRange(1.0D, 8.0D).fieldOf("smear_scale_multiplier").forGetter(())).apply((Applicative)instance, InterpolatedNoiseSampler::createBase3dNoiseFunction)); }
/*     */ 
/*     */ 
/*     */   
/*     */   private final OctavePerlinNoiseSampler lowerInterpolatedNoise;
/*     */   
/*     */   private final OctavePerlinNoiseSampler upperInterpolatedNoise;
/*     */   
/*     */   private final OctavePerlinNoiseSampler interpolationNoise;
/*     */   
/*     */   private final double scaledXzScale;
/*     */   
/*     */   private final double scaledYScale;
/*     */   
/*     */   private final double xzFactor;
/*     */   
/*     */   private final double yFactor;
/*     */   private final double smearScaleMultiplier;
/*     */   private final double maxValue;
/*     */   private final double xzScale;
/*     */   private final double yScale;
/*     */   
/*     */   public static InterpolatedNoiseSampler createBase3dNoiseFunction(double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) {
/*  41 */     return new InterpolatedNoiseSampler((Random)new Xoroshiro128PlusPlusRandom(0L), xzScale, yScale, xzFactor, yFactor, smearScaleMultiplier);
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
/*     */   private InterpolatedNoiseSampler(OctavePerlinNoiseSampler lowerInterpolatedNoise, OctavePerlinNoiseSampler upperInterpolatedNoise, OctavePerlinNoiseSampler interpolationNoise, double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) {
/*  54 */     this.lowerInterpolatedNoise = lowerInterpolatedNoise;
/*  55 */     this.upperInterpolatedNoise = upperInterpolatedNoise;
/*  56 */     this.interpolationNoise = interpolationNoise;
/*  57 */     this.xzScale = xzScale;
/*  58 */     this.yScale = yScale;
/*  59 */     this.xzFactor = xzFactor;
/*  60 */     this.yFactor = yFactor;
/*  61 */     this.smearScaleMultiplier = smearScaleMultiplier;
/*  62 */     this.scaledXzScale = 684.412D * this.xzScale;
/*  63 */     this.scaledYScale = 684.412D * this.yScale;
/*  64 */     this.maxValue = lowerInterpolatedNoise.method_40556(this.scaledYScale);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public InterpolatedNoiseSampler(Random random, double xzScale, double yScale, double xzFactor, double yFactor, double smearScaleMultiplier) {
/*  69 */     this(
/*  70 */         OctavePerlinNoiseSampler.createLegacy(random, IntStream.rangeClosed(-15, 0)), 
/*  71 */         OctavePerlinNoiseSampler.createLegacy(random, IntStream.rangeClosed(-15, 0)), 
/*  72 */         OctavePerlinNoiseSampler.createLegacy(random, IntStream.rangeClosed(-7, 0)), xzScale, yScale, xzFactor, yFactor, smearScaleMultiplier);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InterpolatedNoiseSampler copyWithRandom(Random random) {
/*  82 */     return new InterpolatedNoiseSampler(random, this.xzScale, this.yScale, this.xzFactor, this.yFactor, this.smearScaleMultiplier);
/*     */   }
/*     */ 
/*     */   
/*     */   public double sample(DensityFunction.NoisePos pos) {
/*  87 */     double d = pos.blockX() * this.scaledXzScale;
/*  88 */     double e = pos.blockY() * this.scaledYScale;
/*  89 */     double f = pos.blockZ() * this.scaledXzScale;
/*  90 */     double g = d / this.xzFactor;
/*  91 */     double h = e / this.yFactor;
/*  92 */     double i = f / this.xzFactor;
/*  93 */     double j = this.scaledYScale * this.smearScaleMultiplier;
/*  94 */     double k = j / this.yFactor;
/*  95 */     double l = 0.0D;
/*  96 */     double m = 0.0D;
/*  97 */     double n = 0.0D;
/*  98 */     boolean bl = true;
/*  99 */     double o = 1.0D;
/*     */     
/* 101 */     for (int p = 0; p < 8; p++) {
/* 102 */       PerlinNoiseSampler perlinNoiseSampler = this.interpolationNoise.getOctave(p);
/* 103 */       if (perlinNoiseSampler != null) {
/* 104 */         n += perlinNoiseSampler.sample(OctavePerlinNoiseSampler.maintainPrecision(g * o), OctavePerlinNoiseSampler.maintainPrecision(h * o), OctavePerlinNoiseSampler.maintainPrecision(i * o), k * o, h * o) / o;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 114 */       o /= 2.0D;
/*     */     } 
/*     */     
/* 117 */     double q = (n / 10.0D + 1.0D) / 2.0D;
/* 118 */     boolean bl2 = (q >= 1.0D);
/* 119 */     boolean bl3 = (q <= 0.0D);
/* 120 */     o = 1.0D;
/*     */     
/* 122 */     for (int r = 0; r < 16; r++) {
/* 123 */       double s = OctavePerlinNoiseSampler.maintainPrecision(d * o);
/* 124 */       double t = OctavePerlinNoiseSampler.maintainPrecision(e * o);
/* 125 */       double u = OctavePerlinNoiseSampler.maintainPrecision(f * o);
/* 126 */       double v = j * o;
/* 127 */       if (!bl2) {
/* 128 */         PerlinNoiseSampler perlinNoiseSampler2 = this.lowerInterpolatedNoise.getOctave(r);
/* 129 */         if (perlinNoiseSampler2 != null) {
/* 130 */           l += perlinNoiseSampler2.sample(s, t, u, v, e * o) / o;
/*     */         }
/*     */       } 
/*     */       
/* 134 */       if (!bl3) {
/* 135 */         PerlinNoiseSampler perlinNoiseSampler2 = this.upperInterpolatedNoise.getOctave(r);
/* 136 */         if (perlinNoiseSampler2 != null) {
/* 137 */           m += perlinNoiseSampler2.sample(s, t, u, v, e * o) / o;
/*     */         }
/*     */       } 
/*     */       
/* 141 */       o /= 2.0D;
/*     */     } 
/*     */     
/* 144 */     return MathHelper.clampedLerp(l / 512.0D, m / 512.0D, q) / 128.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double minValue() {
/* 149 */     return -maxValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public double maxValue() {
/* 154 */     return this.maxValue;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void addDebugInfo(StringBuilder info) {
/* 159 */     info.append("BlendedNoise{minLimitNoise=");
/* 160 */     this.lowerInterpolatedNoise.addDebugInfo(info);
/* 161 */     info.append(", maxLimitNoise=");
/* 162 */     this.upperInterpolatedNoise.addDebugInfo(info);
/* 163 */     info.append(", mainNoise=");
/* 164 */     this.interpolationNoise.addDebugInfo(info);
/* 165 */     info.append(
/* 166 */         String.format(Locale.ROOT, ", xzScale=%.3f, yScale=%.3f, xzMainScale=%.3f, yMainScale=%.3f, cellWidth=4, cellHeight=8", new Object[] {
/*     */ 
/*     */             
/* 169 */             Double.valueOf(684.412D), Double.valueOf(684.412D), Double.valueOf(8.555150000000001D), Double.valueOf(4.277575000000001D)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 175 */           })).append('}');
/*     */   }
/*     */ 
/*     */   
/*     */   public CodecHolder<? extends DensityFunction> getCodecHolder() {
/* 180 */     return (CodecHolder)CODEC;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\InterpolatedNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */