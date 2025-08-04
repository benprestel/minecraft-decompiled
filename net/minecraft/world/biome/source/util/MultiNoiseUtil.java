/*     */ package net.minecraft.world.biome.source.util;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MultiNoiseUtil {
/*     */   private static final boolean field_34477 = false;
/*     */   private static final float TO_LONG_FACTOR = 10000.0F;
/*     */   @VisibleForTesting
/*     */   protected static final int HYPERCUBE_DIMENSION = 7;
/*     */   
/*     */   public static NoiseValuePoint createNoiseValuePoint(float temperatureNoise, float humidityNoise, float continentalnessNoise, float erosionNoise, float depth, float weirdnessNoise) {
/*  36 */     return new NoiseValuePoint(toLong(temperatureNoise), toLong(humidityNoise), toLong(continentalnessNoise), toLong(erosionNoise), toLong(depth), toLong(weirdnessNoise));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NoiseHypercube createNoiseHypercube(float temperature, float humidity, float continentalness, float erosion, float depth, float weirdness, float offset) {
/*  44 */     return new NoiseHypercube(ParameterRange.of(temperature), ParameterRange.of(humidity), ParameterRange.of(continentalness), ParameterRange.of(erosion), ParameterRange.of(depth), ParameterRange.of(weirdness), toLong(offset));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NoiseHypercube createNoiseHypercube(ParameterRange temperature, ParameterRange humidity, ParameterRange continentalness, ParameterRange erosion, ParameterRange depth, ParameterRange weirdness, float offset) {
/*  63 */     return new NoiseHypercube(temperature, humidity, continentalness, erosion, depth, weirdness, toLong(offset));
/*     */   }
/*     */   
/*     */   public static long toLong(float value) {
/*  67 */     return (long)(value * 10000.0F);
/*     */   }
/*     */   
/*     */   public static float toFloat(long value) {
/*  71 */     return (float)value / 10000.0F;
/*     */   }
/*     */   
/*     */   public static MultiNoiseSampler createEmptyMultiNoiseSampler() {
/*  75 */     DensityFunction densityFunction = DensityFunctionTypes.zero();
/*  76 */     return new MultiNoiseSampler(densityFunction, densityFunction, densityFunction, densityFunction, densityFunction, densityFunction, List.of());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Entries<T>
/*     */   {
/*     */     private final List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries;
/*     */ 
/*     */     
/*     */     private final MultiNoiseUtil.SearchTree<T> tree;
/*     */ 
/*     */     
/*     */     public static <T> Codec<Entries<T>> createCodec(MapCodec<T> entryCodec) {
/*  90 */       return Codecs.nonEmptyList(RecordCodecBuilder.create(instance -> instance.group((App)MultiNoiseUtil.NoiseHypercube.CODEC.fieldOf("parameters").forGetter(Pair::getFirst), (App)mapCodec.forGetter(Pair::getSecond)).apply((Applicative)instance, Pair::of))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  95 */           .listOf()).xmap(Entries::new, Entries::getEntries);
/*     */     }
/*     */     
/*     */     public Entries(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) {
/*  99 */       this.entries = entries;
/* 100 */       this.tree = MultiNoiseUtil.SearchTree.create(entries);
/*     */     }
/*     */     
/*     */     public List<Pair<MultiNoiseUtil.NoiseHypercube, T>> getEntries() {
/* 104 */       return this.entries;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T get(MultiNoiseUtil.NoiseValuePoint point) {
/* 113 */       return getValue(point);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @VisibleForTesting
/*     */     public T getValueSimple(MultiNoiseUtil.NoiseValuePoint point) {
/* 124 */       Iterator<Pair<MultiNoiseUtil.NoiseHypercube, T>> iterator = getEntries().iterator();
/* 125 */       Pair<MultiNoiseUtil.NoiseHypercube, T> pair = iterator.next();
/* 126 */       long l = ((MultiNoiseUtil.NoiseHypercube)pair.getFirst()).getSquaredDistance(point);
/* 127 */       T object = (T)pair.getSecond();
/*     */       
/* 129 */       while (iterator.hasNext()) {
/* 130 */         Pair<MultiNoiseUtil.NoiseHypercube, T> pair2 = iterator.next();
/* 131 */         long m = ((MultiNoiseUtil.NoiseHypercube)pair2.getFirst()).getSquaredDistance(point);
/* 132 */         if (m < l) {
/* 133 */           l = m;
/* 134 */           object = (T)pair2.getSecond();
/*     */         } 
/*     */       } 
/*     */       
/* 138 */       return object;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T getValue(MultiNoiseUtil.NoiseValuePoint point) {
/* 147 */       return getValue(point, MultiNoiseUtil.SearchTree.TreeNode::getSquaredDistance);
/*     */     }
/*     */     
/*     */     protected T getValue(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 151 */       return this.tree.get(point, distanceFunction);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FittestPositionFinder {
/*     */     private static final long field_54705 = 2048L;
/*     */     Result bestResult;
/*     */     
/*     */     FittestPositionFinder(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler) {
/* 160 */       this.bestResult = calculateFitness(noises, sampler, 0, 0);
/* 161 */       findFittest(noises, sampler, 2048.0F, 512.0F);
/* 162 */       findFittest(noises, sampler, 512.0F, 32.0F);
/*     */     }
/*     */     
/*     */     private void findFittest(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, float maxDistance, float step) {
/* 166 */       float f = 0.0F;
/* 167 */       float g = step;
/* 168 */       BlockPos blockPos = this.bestResult.location();
/*     */       
/* 170 */       while (g <= maxDistance) {
/* 171 */         int i = blockPos.getX() + (int)(Math.sin(f) * g);
/* 172 */         int j = blockPos.getZ() + (int)(Math.cos(f) * g);
/* 173 */         Result result = calculateFitness(noises, sampler, i, j);
/* 174 */         if (result.fitness() < this.bestResult.fitness()) {
/* 175 */           this.bestResult = result;
/*     */         }
/*     */         
/* 178 */         f += step / g;
/* 179 */         if (f > 6.283185307179586D) {
/* 180 */           f = 0.0F;
/* 181 */           g += step;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static Result calculateFitness(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, int x, int z) {
/* 189 */       MultiNoiseUtil.NoiseValuePoint noiseValuePoint = sampler.sample(BiomeCoords.fromBlock(x), 0, BiomeCoords.fromBlock(z));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 196 */       MultiNoiseUtil.NoiseValuePoint noiseValuePoint2 = new MultiNoiseUtil.NoiseValuePoint(noiseValuePoint.temperatureNoise(), noiseValuePoint.humidityNoise(), noiseValuePoint.continentalnessNoise(), noiseValuePoint.erosionNoise(), 0L, noiseValuePoint.weirdnessNoise());
/*     */       
/* 198 */       long l = Long.MAX_VALUE;
/*     */       
/* 200 */       for (MultiNoiseUtil.NoiseHypercube noiseHypercube : noises) {
/* 201 */         l = Math.min(l, noiseHypercube.getSquaredDistance(noiseValuePoint2));
/*     */       }
/*     */       
/* 204 */       long m = MathHelper.square(x) + MathHelper.square(z);
/* 205 */       long n = l * MathHelper.square(2048L) + m;
/* 206 */       return new Result(new BlockPos(x, 0, z), n);
/*     */     } private static final class Result extends Record { private final BlockPos location; private final long fitness; Result(BlockPos blockPos, long l) { this.location = blockPos;
/*     */         this.fitness = l; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result; }
/*     */       public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */         //   0	8	1	object	Ljava/lang/Object; }
/*     */       public BlockPos location() { return this.location; }
/*     */       public long fitness() { return this.fitness; } } }
/*     */   public static final class MultiNoiseSampler extends Record { private final DensityFunction temperature; private final DensityFunction humidity; private final DensityFunction continentalness; private final DensityFunction erosion; private final DensityFunction depth; private final DensityFunction weirdness; private final List<MultiNoiseUtil.NoiseHypercube> spawnTarget;
/*     */     public MultiNoiseSampler(DensityFunction densityFunction, DensityFunction densityFunction2, DensityFunction densityFunction3, DensityFunction densityFunction4, DensityFunction densityFunction5, DensityFunction densityFunction6, List<MultiNoiseUtil.NoiseHypercube> list) {
/*     */       this.temperature = densityFunction;
/*     */       this.humidity = densityFunction2;
/*     */       this.continentalness = densityFunction3;
/*     */       this.erosion = densityFunction4;
/*     */       this.depth = densityFunction5;
/*     */       this.weirdness = densityFunction6;
/*     */       this.spawnTarget = list;
/*     */     }
/*     */     public MultiNoiseUtil.NoiseValuePoint sample(int x, int y, int z) {
/* 223 */       int i = BiomeCoords.toBlock(x);
/* 224 */       int j = BiomeCoords.toBlock(y);
/* 225 */       int k = BiomeCoords.toBlock(z);
/* 226 */       DensityFunction.UnblendedNoisePos unblendedNoisePos = new DensityFunction.UnblendedNoisePos(i, j, k);
/* 227 */       return MultiNoiseUtil.createNoiseValuePoint(
/* 228 */           (float)this.temperature.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 229 */           (float)this.humidity.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 230 */           (float)this.continentalness.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 231 */           (float)this.erosion.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 232 */           (float)this.depth.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 233 */           (float)this.weirdness.sample((DensityFunction.NoisePos)unblendedNoisePos));
/*     */     }
/*     */ 
/*     */     
/*     */     public BlockPos findBestSpawnPosition() {
/* 238 */       return this.spawnTarget.isEmpty() ? BlockPos.ORIGIN : MultiNoiseUtil.findFittestPosition(this.spawnTarget, this);
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public DensityFunction temperature() {
/*     */       return this.temperature;
/*     */     } public DensityFunction humidity() {
/*     */       return this.humidity;
/*     */     } public DensityFunction continentalness() {
/*     */       return this.continentalness;
/*     */     } public DensityFunction erosion() {
/*     */       return this.erosion;
/*     */     } public DensityFunction depth() {
/*     */       return this.depth;
/*     */     } public DensityFunction weirdness() {
/*     */       return this.weirdness;
/*     */     } public List<MultiNoiseUtil.NoiseHypercube> spawnTarget() {
/*     */       return this.spawnTarget;
/*     */     } } public static final class NoiseHypercube extends Record { private final MultiNoiseUtil.ParameterRange temperature; private final MultiNoiseUtil.ParameterRange humidity; private final MultiNoiseUtil.ParameterRange continentalness; private final MultiNoiseUtil.ParameterRange erosion; private final MultiNoiseUtil.ParameterRange depth; private final MultiNoiseUtil.ParameterRange weirdness; private final long offset; public static final Codec<NoiseHypercube> CODEC;
/*     */     static {
/* 261 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("temperature").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("humidity").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("continentalness").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("erosion").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("depth").forGetter(()), (App)MultiNoiseUtil.ParameterRange.CODEC.fieldOf("weirdness").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("offset").xmap(MultiNoiseUtil::toLong, MultiNoiseUtil::toFloat).forGetter(())).apply((Applicative)instance, NoiseHypercube::new));
/*     */     }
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
/*     */     long getSquaredDistance(MultiNoiseUtil.NoiseValuePoint point) {
/* 288 */       return MathHelper.square(this.temperature.getDistance(point.temperatureNoise)) + 
/* 289 */         MathHelper.square(this.humidity.getDistance(point.humidityNoise)) + 
/* 290 */         MathHelper.square(this.continentalness.getDistance(point.continentalnessNoise)) + 
/* 291 */         MathHelper.square(this.erosion.getDistance(point.erosionNoise)) + 
/* 292 */         MathHelper.square(this.depth.getDistance(point.depth)) + 
/* 293 */         MathHelper.square(this.weirdness.getDistance(point.weirdnessNoise)) + 
/* 294 */         MathHelper.square(this.offset);
/*     */     }
/*     */     public NoiseHypercube(MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange depth, MultiNoiseUtil.ParameterRange weirdness, long l) { this.temperature = temperature; this.humidity = humidity; this.continentalness = continentalness; this.erosion = erosion; this.depth = depth; this.weirdness = weirdness; this.offset = l; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube; }
/*     */     public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseHypercube;
/* 299 */       //   0	8	1	o	Ljava/lang/Object; } public MultiNoiseUtil.ParameterRange temperature() { return this.temperature; } public MultiNoiseUtil.ParameterRange humidity() { return this.humidity; } protected List<MultiNoiseUtil.ParameterRange> getParameters() { return (List<MultiNoiseUtil.ParameterRange>)ImmutableList.of(this.temperature, this.humidity, this.continentalness, this.erosion, this.depth, this.weirdness, new MultiNoiseUtil.ParameterRange(this.offset, this.offset)); }
/*     */     public MultiNoiseUtil.ParameterRange continentalness() { return this.continentalness; } public MultiNoiseUtil.ParameterRange erosion() { return this.erosion; } public MultiNoiseUtil.ParameterRange depth() { return this.depth; } public MultiNoiseUtil.ParameterRange weirdness() { return this.weirdness; } public long offset() {
/*     */       return this.offset;
/*     */     } }
/*     */    public static final class NoiseValuePoint extends Record
/*     */   {
/*     */     final long temperatureNoise; final long humidityNoise; final long continentalnessNoise; final long erosionNoise; final long depth; final long weirdnessNoise; public NoiseValuePoint(long l, long m, long n, long o, long p, long q) {
/*     */       this.temperatureNoise = l;
/*     */       this.humidityNoise = m;
/*     */       this.continentalnessNoise = n;
/*     */       this.erosionNoise = o;
/*     */       this.depth = p;
/*     */       this.weirdnessNoise = q;
/*     */     } @VisibleForTesting
/*     */     protected long[] getNoiseValueList() {
/* 314 */       return new long[] { this.temperatureNoise, this.humidityNoise, this.continentalnessNoise, this.erosionNoise, this.depth, this.weirdnessNoise, 0L }; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint; } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$NoiseValuePoint;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public long temperatureNoise() {
/*     */       return this.temperatureNoise;
/*     */     } public long humidityNoise() {
/*     */       return this.humidityNoise;
/*     */     } public long continentalnessNoise() {
/*     */       return this.continentalnessNoise;
/*     */     } public long erosionNoise() {
/*     */       return this.erosionNoise;
/*     */     } public long depth() {
/*     */       return this.depth;
/*     */     } public long weirdnessNoise() {
/*     */       return this.weirdnessNoise;
/*     */     } }
/*     */   public static final class ParameterRange extends Record { private final long min; private final long max; public static final Codec<ParameterRange> CODEC;
/*     */     public static ParameterRange of(float point) {
/* 331 */       return of(point, point);
/*     */     }
/*     */     
/*     */     public static ParameterRange of(float min, float max) {
/* 335 */       if (min > max) {
/* 336 */         throw new IllegalArgumentException("min > max: " + min + " " + max);
/*     */       }
/* 338 */       return new ParameterRange(MultiNoiseUtil.toLong(min), MultiNoiseUtil.toLong(max));
/*     */     }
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
/*     */     public static ParameterRange combine(ParameterRange min, ParameterRange max) {
/* 351 */       if (min.min() > max.max()) {
/* 352 */         throw new IllegalArgumentException("min > max: " + String.valueOf(min) + " " + String.valueOf(max));
/*     */       }
/* 354 */       return new ParameterRange(min.min(), max.max());
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 359 */       return (this.min == this.max) ? String.format(Locale.ROOT, "%d", new Object[] { Long.valueOf(this.min) }) : String.format(Locale.ROOT, "[%d-%d]", new Object[] { Long.valueOf(this.min), Long.valueOf(this.max) });
/*     */     }
/*     */     
/*     */     public long getDistance(long noise) {
/* 363 */       long l = noise - this.max;
/* 364 */       long m = this.min - noise;
/* 365 */       return (l > 0L) ? l : Math.max(m, 0L);
/*     */     }
/*     */     
/*     */     public long getDistance(ParameterRange other) {
/* 369 */       long l = other.min() - this.max;
/* 370 */       long m = this.min - other.max();
/* 371 */       return (l > 0L) ? l : Math.max(m, 0L);
/*     */     }
/*     */     
/*     */     public ParameterRange combine(@Nullable ParameterRange other) {
/* 375 */       return (other == null) ? this : new ParameterRange(Math.min(this.min, other.min()), Math.max(this.max, other.max()));
/*     */     } public ParameterRange(long l, long m) { this.min = l;
/*     */       this.max = m; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$ParameterRange;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$ParameterRange; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$ParameterRange;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$ParameterRange;
/*     */       //   0	8	1	o	Ljava/lang/Object; } public long min() { return this.min; } public long max() {
/*     */       return this.max;
/*     */     }
/*     */     static {
/*     */       CODEC = Codecs.createCodecForPairObject(Codec.floatRange(-2.0F, 2.0F), "min", "max", (min, max) -> (min.compareTo(max) > 0) ? DataResult.error(()) : DataResult.success(new ParameterRange(MultiNoiseUtil.toLong(min.floatValue()), MultiNoiseUtil.toLong(max.floatValue()))), parameterRange -> Float.valueOf(MultiNoiseUtil.toFloat(parameterRange.min())), parameterRange -> Float.valueOf(MultiNoiseUtil.toFloat(parameterRange.max())));
/*     */     } }
/*     */   protected static final class SearchTree<T> { private static final int MAX_NODES_FOR_SIMPLE_TREE = 6; private final TreeNode<T> firstNode; private final ThreadLocal<TreeLeafNode<T>> previousResultNode;
/*     */     private SearchTree(TreeNode<T> firstNode) {
/* 385 */       this.previousResultNode = new ThreadLocal<>(); this.firstNode = firstNode;
/*     */     }
/*     */     
/*     */     public static <T> SearchTree<T> create(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) {
/* 389 */       if (entries.isEmpty()) {
/* 390 */         throw new IllegalArgumentException("Need at least one value to build the search tree.");
/*     */       }
/* 392 */       int i = ((MultiNoiseUtil.NoiseHypercube)((Pair)entries.get(0)).getFirst()).getParameters().size();
/* 393 */       if (i != 7) {
/* 394 */         throw new IllegalStateException("Expecting parameter space to be 7, got " + i);
/*     */       }
/*     */       
/* 397 */       List<TreeLeafNode<T>> list = (List<TreeLeafNode<T>>)entries.stream().map(entry -> new TreeLeafNode((MultiNoiseUtil.NoiseHypercube)entry.getFirst(), entry.getSecond())).collect(Collectors.toCollection(java.util.ArrayList::new));
/*     */       
/* 399 */       return new SearchTree<>(createNode(i, (List)list));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static <T> TreeNode<T> createNode(int parameterNumber, List<? extends TreeNode<T>> subTree) {
/* 405 */       if (subTree.isEmpty())
/* 406 */         throw new IllegalStateException("Need at least one child to build a node"); 
/* 407 */       if (subTree.size() == 1)
/* 408 */         return subTree.get(0); 
/* 409 */       if (subTree.size() <= 6) {
/* 410 */         subTree.sort(Comparator.comparingLong(node -> {
/*     */                 long l = 0L;
/*     */                 
/*     */                 for (int j = 0; j < i; j++) {
/*     */                   MultiNoiseUtil.ParameterRange parameterRange = node.parameters[j];
/*     */                   
/*     */                   l += Math.abs((parameterRange.min() + parameterRange.max()) / 2L);
/*     */                 } 
/*     */                 return l;
/*     */               }));
/* 420 */         return new TreeBranchNode<>(subTree);
/*     */       } 
/* 422 */       long l = Long.MAX_VALUE;
/* 423 */       int i = -1;
/* 424 */       List<TreeBranchNode<T>> list = null;
/*     */       
/* 426 */       for (int j = 0; j < parameterNumber; j++) {
/* 427 */         sortTree(subTree, parameterNumber, j, false);
/* 428 */         List<TreeBranchNode<T>> list2 = getBatchedTree(subTree);
/* 429 */         long m = 0L;
/*     */         
/* 431 */         for (TreeBranchNode<T> treeBranchNode : list2) {
/* 432 */           m += getRangeLengthSum(treeBranchNode.parameters);
/*     */         }
/*     */         
/* 435 */         if (l > m) {
/* 436 */           l = m;
/* 437 */           i = j;
/* 438 */           list = list2;
/*     */         } 
/*     */       } 
/*     */       
/* 442 */       sortTree((List)list, parameterNumber, i, true);
/*     */ 
/*     */       
/* 445 */       return new TreeBranchNode<>((List<? extends TreeNode<T>>)list.stream().map(node -> createNode(i, Arrays.asList((TreeNode<?>[])node.subTree))).collect(Collectors.toList()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static <T> void sortTree(List<? extends TreeNode<T>> subTree, int parameterNumber, int currentParameter, boolean abs) {
/* 452 */       Comparator<TreeNode<T>> comparator = createNodeComparator(currentParameter, abs);
/*     */       
/* 454 */       for (int i = 1; i < parameterNumber; i++) {
/* 455 */         comparator = comparator.thenComparing((Comparator)createNodeComparator((currentParameter + i) % parameterNumber, abs));
/*     */       }
/*     */       
/* 458 */       subTree.sort(comparator);
/*     */     }
/*     */     
/*     */     private static <T> Comparator<TreeNode<T>> createNodeComparator(int currentParameter, boolean abs) {
/* 462 */       return Comparator.comparingLong(treeNode -> {
/*     */             MultiNoiseUtil.ParameterRange parameterRange = treeNode.parameters[i];
/*     */             long l = (parameterRange.min() + parameterRange.max()) / 2L;
/*     */             return bl ? Math.abs(l) : l;
/*     */           });
/*     */     }
/*     */     
/*     */     private static <T> List<TreeBranchNode<T>> getBatchedTree(List<? extends TreeNode<T>> nodes) {
/* 470 */       List<TreeBranchNode<T>> list = Lists.newArrayList();
/* 471 */       List<TreeNode<T>> list2 = Lists.newArrayList();
/* 472 */       int i = (int)Math.pow(6.0D, Math.floor(Math.log(nodes.size() - 0.01D) / Math.log(6.0D)));
/*     */       
/* 474 */       for (TreeNode<T> treeNode : nodes) {
/* 475 */         list2.add(treeNode);
/* 476 */         if (list2.size() >= i) {
/* 477 */           list.add(new TreeBranchNode<>(list2));
/* 478 */           list2 = Lists.newArrayList();
/*     */         } 
/*     */       } 
/*     */       
/* 482 */       if (!list2.isEmpty()) {
/* 483 */         list.add(new TreeBranchNode<>(list2));
/*     */       }
/*     */       
/* 486 */       return list;
/*     */     }
/*     */     
/*     */     private static long getRangeLengthSum(MultiNoiseUtil.ParameterRange[] parameters) {
/* 490 */       long l = 0L;
/*     */       
/* 492 */       for (MultiNoiseUtil.ParameterRange parameterRange : parameters) {
/* 493 */         l += Math.abs(parameterRange.max() - parameterRange.min());
/*     */       }
/*     */       
/* 496 */       return l;
/*     */     }
/*     */     
/*     */     static <T> List<MultiNoiseUtil.ParameterRange> getEnclosingParameters(List<? extends TreeNode<T>> subTree) {
/* 500 */       if (subTree.isEmpty()) {
/* 501 */         throw new IllegalArgumentException("SubTree needs at least one child");
/*     */       }
/* 503 */       int i = 7;
/* 504 */       List<MultiNoiseUtil.ParameterRange> list = Lists.newArrayList();
/*     */       
/* 506 */       for (int j = 0; j < 7; j++) {
/* 507 */         list.add((MultiNoiseUtil.ParameterRange)null);
/*     */       }
/*     */       
/* 510 */       for (TreeNode<T> treeNode : subTree) {
/* 511 */         for (int k = 0; k < 7; k++) {
/* 512 */           list.set(k, treeNode.parameters[k].combine(list.get(k)));
/*     */         }
/*     */       } 
/*     */       
/* 516 */       return list;
/*     */     }
/*     */ 
/*     */     
/*     */     public T get(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 521 */       long[] ls = point.getNoiseValueList();
/* 522 */       TreeLeafNode<T> treeLeafNode = this.firstNode.getResultingNode(ls, this.previousResultNode.get(), distanceFunction);
/*     */       
/* 524 */       this.previousResultNode.set(treeLeafNode);
/* 525 */       return treeLeafNode.value;
/*     */     }
/*     */     
/*     */     private static final class TreeBranchNode<T> extends TreeNode<T> {
/*     */       final MultiNoiseUtil.SearchTree.TreeNode<T>[] subTree;
/*     */       
/*     */       protected TreeBranchNode(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> list) {
/* 532 */         this(MultiNoiseUtil.SearchTree.getEnclosingParameters(list), list);
/*     */       }
/*     */       
/*     */       protected TreeBranchNode(List<MultiNoiseUtil.ParameterRange> parameters, List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) {
/* 536 */         super(parameters);
/* 537 */         this.subTree = subTree.<MultiNoiseUtil.SearchTree.TreeNode<T>>toArray((MultiNoiseUtil.SearchTree.TreeNode<T>[])new MultiNoiseUtil.SearchTree.TreeNode[0]);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       protected MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 544 */         long l = (alternative == null) ? Long.MAX_VALUE : distanceFunction.getDistance(alternative, otherParameters);
/* 545 */         MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode = alternative;
/*     */         
/* 547 */         for (MultiNoiseUtil.SearchTree.TreeNode<T> treeNode : this.subTree) {
/* 548 */           long m = distanceFunction.getDistance(treeNode, otherParameters);
/* 549 */           if (l > m) {
/* 550 */             MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode2 = treeNode.getResultingNode(otherParameters, treeLeafNode, distanceFunction);
/* 551 */             long n = (treeNode == treeLeafNode2) ? m : distanceFunction.getDistance(treeLeafNode2, otherParameters);
/* 552 */             if (l > n) {
/* 553 */               l = n;
/* 554 */               treeLeafNode = treeLeafNode2;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 559 */         return treeLeafNode;
/*     */       }
/*     */     }
/*     */     
/*     */     private static final class TreeLeafNode<T> extends TreeNode<T> {
/*     */       final T value;
/*     */       
/*     */       TreeLeafNode(MultiNoiseUtil.NoiseHypercube parameters, T value) {
/* 567 */         super(parameters.getParameters());
/* 568 */         this.value = value;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       protected TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 575 */         return this;
/*     */       }
/*     */     }
/*     */     
/*     */     static abstract class TreeNode<T> {
/*     */       protected final MultiNoiseUtil.ParameterRange[] parameters;
/*     */       
/*     */       protected TreeNode(List<MultiNoiseUtil.ParameterRange> parameters) {
/* 583 */         this.parameters = parameters.<MultiNoiseUtil.ParameterRange>toArray(new MultiNoiseUtil.ParameterRange[0]);
/*     */       }
/*     */ 
/*     */       
/*     */       protected abstract MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] param2ArrayOflong, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> param2TreeLeafNode, MultiNoiseUtil.NodeDistanceFunction<T> param2NodeDistanceFunction);
/*     */ 
/*     */       
/*     */       protected long getSquaredDistance(long[] otherParameters) {
/* 591 */         long l = 0L;
/*     */         
/* 593 */         for (int i = 0; i < 7; i++) {
/* 594 */           l += MathHelper.square(this.parameters[i].getDistance(otherParameters[i]));
/*     */         }
/*     */         
/* 597 */         return l;
/*     */       }
/*     */       
/*     */       public String toString() {
/* 601 */         return Arrays.toString((Object[])this.parameters); } } } private static final class TreeBranchNode<T> extends SearchTree.TreeNode<T> { final MultiNoiseUtil.SearchTree.TreeNode<T>[] subTree; protected TreeBranchNode(List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> list) { this(MultiNoiseUtil.SearchTree.getEnclosingParameters(list), list); } protected TreeBranchNode(List<MultiNoiseUtil.ParameterRange> parameters, List<? extends MultiNoiseUtil.SearchTree.TreeNode<T>> subTree) { super(parameters); this.subTree = subTree.<MultiNoiseUtil.SearchTree.TreeNode<T>>toArray((MultiNoiseUtil.SearchTree.TreeNode<T>[])new MultiNoiseUtil.SearchTree.TreeNode[0]); } protected MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { long l = (alternative == null) ? Long.MAX_VALUE : distanceFunction.getDistance(alternative, otherParameters); MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode = alternative; for (MultiNoiseUtil.SearchTree.TreeNode<T> treeNode : this.subTree) { long m = distanceFunction.getDistance(treeNode, otherParameters); if (l > m) { MultiNoiseUtil.SearchTree.TreeLeafNode<T> treeLeafNode2 = treeNode.getResultingNode(otherParameters, treeLeafNode, distanceFunction); long n = (treeNode == treeLeafNode2) ? m : distanceFunction.getDistance(treeLeafNode2, otherParameters); if (l > n) { l = n; treeLeafNode = treeLeafNode2; }  }  }  return treeLeafNode; } } private static final class TreeLeafNode<T> extends SearchTree.TreeNode<T> { final T value; TreeLeafNode(MultiNoiseUtil.NoiseHypercube parameters, T value) { super(parameters.getParameters()); this.value = value; } protected TreeLeafNode<T> getResultingNode(long[] otherParameters, @Nullable TreeLeafNode<T> alternative, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) { return this; } } static abstract class TreeNode<T> { protected final MultiNoiseUtil.ParameterRange[] parameters; protected TreeNode(List<MultiNoiseUtil.ParameterRange> parameters) { this.parameters = parameters.<MultiNoiseUtil.ParameterRange>toArray(new MultiNoiseUtil.ParameterRange[0]); } public String toString() { return Arrays.toString((Object[])this.parameters); } protected abstract MultiNoiseUtil.SearchTree.TreeLeafNode<T> getResultingNode(long[] param1ArrayOflong, @Nullable MultiNoiseUtil.SearchTree.TreeLeafNode<T> param1TreeLeafNode, MultiNoiseUtil.NodeDistanceFunction<T> param1NodeDistanceFunction); protected long getSquaredDistance(long[] otherParameters) { long l = 0L; for (int i = 0; i < 7; i++) l += MathHelper.square(this.parameters[i].getDistance(otherParameters[i]));  return l; } } public static BlockPos findFittestPosition(List<NoiseHypercube> noises, MultiNoiseSampler sampler) { return (new FittestPositionFinder(noises, sampler)).bestResult.location(); }
/*     */ 
/*     */   
/*     */   private static final class Result extends Record {
/*     */     private final BlockPos location;
/*     */     private final long fitness;
/*     */     
/*     */     Result(BlockPos blockPos, long l) {
/*     */       this.location = blockPos;
/*     */       this.fitness = l;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockPos location() {
/*     */       return this.location;
/*     */     }
/*     */     
/*     */     public long fitness() {
/*     */       return this.fitness;
/*     */     }
/*     */   }
/*     */   
/*     */   static interface NodeDistanceFunction<T> {
/*     */     long getDistance(MultiNoiseUtil.SearchTree.TreeNode<T> param1TreeNode, long[] param1ArrayOflong);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */