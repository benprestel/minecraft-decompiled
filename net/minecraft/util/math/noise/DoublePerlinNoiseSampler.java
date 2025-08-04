/*     */ package net.minecraft.util.math.noise;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ public class DoublePerlinNoiseSampler
/*     */ {
/*     */   private static final double DOMAIN_SCALE = 1.0181268882175227D;
/*     */   private static final double field_31703 = 0.3333333333333333D;
/*     */   private final double amplitude;
/*     */   
/*     */   @Deprecated
/*     */   public static DoublePerlinNoiseSampler createLegacy(Random random, NoiseParameters parameters) {
/*  27 */     return new DoublePerlinNoiseSampler(random, parameters, false);
/*     */   }
/*     */   private final OctavePerlinNoiseSampler firstSampler; private final OctavePerlinNoiseSampler secondSampler; private final double maxValue; private final NoiseParameters parameters;
/*     */   public static DoublePerlinNoiseSampler create(Random random, int offset, double... octaves) {
/*  31 */     return create(random, new NoiseParameters(offset, (DoubleList)new DoubleArrayList(octaves)));
/*     */   }
/*     */   
/*     */   public static DoublePerlinNoiseSampler create(Random random, NoiseParameters parameters) {
/*  35 */     return new DoublePerlinNoiseSampler(random, parameters, true);
/*     */   }
/*     */   
/*     */   private DoublePerlinNoiseSampler(Random random, NoiseParameters parameters, boolean modern) {
/*  39 */     int i = parameters.firstOctave;
/*  40 */     DoubleList doubleList = parameters.amplitudes;
/*  41 */     this.parameters = parameters;
/*  42 */     if (modern) {
/*  43 */       this.firstSampler = OctavePerlinNoiseSampler.create(random, i, doubleList);
/*  44 */       this.secondSampler = OctavePerlinNoiseSampler.create(random, i, doubleList);
/*     */     } else {
/*  46 */       this.firstSampler = OctavePerlinNoiseSampler.createLegacy(random, i, doubleList);
/*  47 */       this.secondSampler = OctavePerlinNoiseSampler.createLegacy(random, i, doubleList);
/*     */     } 
/*     */     
/*  50 */     int j = Integer.MAX_VALUE;
/*  51 */     int k = Integer.MIN_VALUE;
/*  52 */     DoubleListIterator doubleListIterator = doubleList.iterator();
/*     */     
/*  54 */     while (doubleListIterator.hasNext()) {
/*  55 */       int l = doubleListIterator.nextIndex();
/*  56 */       double d = doubleListIterator.nextDouble();
/*  57 */       if (d != 0.0D) {
/*  58 */         j = Math.min(j, l);
/*  59 */         k = Math.max(k, l);
/*     */       } 
/*     */     } 
/*     */     
/*  63 */     this.amplitude = 0.16666666666666666D / createAmplitude(k - j);
/*  64 */     this.maxValue = (this.firstSampler.getMaxValue() + this.secondSampler.getMaxValue()) * this.amplitude;
/*     */   }
/*     */   
/*     */   public double getMaxValue() {
/*  68 */     return this.maxValue;
/*     */   }
/*     */   
/*     */   private static double createAmplitude(int octaves) {
/*  72 */     return 0.1D * (1.0D + 1.0D / (octaves + 1));
/*     */   }
/*     */   
/*     */   public double sample(double x, double y, double z) {
/*  76 */     double d = x * 1.0181268882175227D;
/*  77 */     double e = y * 1.0181268882175227D;
/*  78 */     double f = z * 1.0181268882175227D;
/*  79 */     return (this.firstSampler.sample(x, y, z) + this.secondSampler.sample(d, e, f)) * this.amplitude;
/*     */   }
/*     */   
/*     */   public NoiseParameters copy() {
/*  83 */     return this.parameters;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void addDebugInfo(StringBuilder info) {
/*  88 */     info.append("NormalNoise {");
/*  89 */     info.append("first: ");
/*  90 */     this.firstSampler.addDebugInfo(info);
/*  91 */     info.append(", second: ");
/*  92 */     this.secondSampler.addDebugInfo(info);
/*  93 */     info.append("}");
/*     */   }
/*     */   public static final class NoiseParameters extends Record { final int firstOctave;
/*     */     final DoubleList amplitudes;
/*     */     public static final Codec<NoiseParameters> CODEC;
/*  98 */     public static final Codec<RegistryEntry<NoiseParameters>> REGISTRY_ENTRY_CODEC = (Codec<RegistryEntry<NoiseParameters>>)RegistryElementCodec.of(RegistryKeys.NOISE_PARAMETERS, CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("firstOctave").forGetter(NoiseParameters::firstOctave), (App)Codec.DOUBLE.listOf().fieldOf("amplitudes").forGetter(NoiseParameters::amplitudes)).apply((Applicative)instance, NoiseParameters::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public NoiseParameters(int firstOctave, List<Double> amplitudes) {
/* 109 */       this(firstOctave, (DoubleList)new DoubleArrayList(amplitudes));
/*     */     }
/*     */     
/*     */     public NoiseParameters(int firstOctave, double firstAmplitude, double... amplitudes) {
/* 113 */       this(firstOctave, (DoubleList)Util.make(new DoubleArrayList(amplitudes), doubleArrayList -> doubleArrayList.add(0, d)));
/*     */     }
/*     */     
/*     */     public NoiseParameters(int i, DoubleList doubleList) {
/*     */       this.firstOctave = i;
/*     */       this.amplitudes = doubleList;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/noise/DoublePerlinNoiseSampler$NoiseParameters;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int firstOctave() {
/*     */       return this.firstOctave;
/*     */     }
/*     */     
/*     */     public DoubleList amplitudes() {
/*     */       return this.amplitudes;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\DoublePerlinNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */