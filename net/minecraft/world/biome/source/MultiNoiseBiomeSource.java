/*    */ package net.minecraft.world.biome.source;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.annotation.Debug;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*    */ import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MultiNoiseBiomeSource
/*    */   extends BiomeSource
/*    */ {
/*    */   private static final MapCodec<RegistryEntry<Biome>> BIOME_CODEC = Biome.REGISTRY_CODEC.fieldOf("biome");
/*    */   public static final MapCodec<MultiNoiseUtil.Entries<RegistryEntry<Biome>>> CUSTOM_CODEC = MultiNoiseUtil.Entries.createCodec(BIOME_CODEC).fieldOf("biomes");
/*    */   private static final MapCodec<RegistryEntry<MultiNoiseBiomeSourceParameterList>> PRESET_CODEC = MultiNoiseBiomeSourceParameterList.REGISTRY_CODEC.fieldOf("preset").withLifecycle(Lifecycle.stable());
/*    */   public static final MapCodec<MultiNoiseBiomeSource> CODEC;
/*    */   private final Either<MultiNoiseUtil.Entries<RegistryEntry<Biome>>, RegistryEntry<MultiNoiseBiomeSourceParameterList>> biomeEntries;
/*    */   
/*    */   private MultiNoiseBiomeSource(Either<MultiNoiseUtil.Entries<RegistryEntry<Biome>>, RegistryEntry<MultiNoiseBiomeSourceParameterList>> biomeEntries) {
/* 34 */     this.biomeEntries = biomeEntries;
/*    */   }
/*    */   
/*    */   public static MultiNoiseBiomeSource create(MultiNoiseUtil.Entries<RegistryEntry<Biome>> biomeEntries) {
/* 38 */     return new MultiNoiseBiomeSource(Either.left(biomeEntries));
/*    */   }
/*    */   
/*    */   public static MultiNoiseBiomeSource create(RegistryEntry<MultiNoiseBiomeSourceParameterList> biomeEntries) {
/* 42 */     return new MultiNoiseBiomeSource(Either.right(biomeEntries));
/*    */   }
/*    */   
/*    */   private MultiNoiseUtil.Entries<RegistryEntry<Biome>> getBiomeEntries() {
/* 46 */     return (MultiNoiseUtil.Entries<RegistryEntry<Biome>>)this.biomeEntries.map(entries -> entries, parameterListEntry -> ((MultiNoiseBiomeSourceParameterList)parameterListEntry.value()).getEntries());
/*    */   }
/*    */ 
/*    */   
/*    */   protected Stream<RegistryEntry<Biome>> biomeStream() {
/* 51 */     return getBiomeEntries().getEntries().stream().map(Pair::getSecond);
/*    */   }
/*    */ 
/*    */   
/*    */   protected MapCodec<? extends BiomeSource> getCodec() {
/* 56 */     return (MapCodec)CODEC;
/*    */   }
/*    */   
/*    */   public boolean matchesInstance(RegistryKey<MultiNoiseBiomeSourceParameterList> parameterList) {
/* 60 */     Optional<RegistryEntry<MultiNoiseBiomeSourceParameterList>> optional = this.biomeEntries.right();
/* 61 */     return (optional.isPresent() && ((RegistryEntry)optional.get()).matchesKey(parameterList));
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) {
/* 66 */     return getBiomeAtPoint(noise.sample(x, y, z));
/*    */   }
/*    */   
/*    */   @Debug
/*    */   public RegistryEntry<Biome> getBiomeAtPoint(MultiNoiseUtil.NoiseValuePoint point) {
/* 71 */     return (RegistryEntry<Biome>)getBiomeEntries().get(point);
/*    */   }
/*    */ 
/*    */   
/*    */   public void addDebugInfo(List<String> info, BlockPos pos, MultiNoiseUtil.MultiNoiseSampler noiseSampler) {
/* 76 */     int i = BiomeCoords.fromBlock(pos.getX());
/* 77 */     int j = BiomeCoords.fromBlock(pos.getY());
/* 78 */     int k = BiomeCoords.fromBlock(pos.getZ());
/* 79 */     MultiNoiseUtil.NoiseValuePoint noiseValuePoint = noiseSampler.sample(i, j, k);
/* 80 */     float f = MultiNoiseUtil.toFloat(noiseValuePoint.continentalnessNoise());
/* 81 */     float g = MultiNoiseUtil.toFloat(noiseValuePoint.erosionNoise());
/* 82 */     float h = MultiNoiseUtil.toFloat(noiseValuePoint.temperatureNoise());
/* 83 */     float l = MultiNoiseUtil.toFloat(noiseValuePoint.humidityNoise());
/* 84 */     float m = MultiNoiseUtil.toFloat(noiseValuePoint.weirdnessNoise());
/* 85 */     double d = DensityFunctions.getPeaksValleysNoise(m);
/* 86 */     VanillaBiomeParameters vanillaBiomeParameters = new VanillaBiomeParameters();
/* 87 */     info.add("Biome builder PV: " + 
/*    */         
/* 89 */         VanillaBiomeParameters.getPeaksValleysDescription(d) + " C: " + vanillaBiomeParameters
/*    */         
/* 91 */         .getContinentalnessDescription(f) + " E: " + vanillaBiomeParameters
/*    */         
/* 93 */         .getErosionDescription(g) + " T: " + vanillaBiomeParameters
/*    */         
/* 95 */         .getTemperatureDescription(h) + " H: " + vanillaBiomeParameters
/*    */         
/* 97 */         .getHumidityDescription(l));
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.mapEither(CUSTOM_CODEC, PRESET_CODEC).xmap(MultiNoiseBiomeSource::new, source -> source.biomeEntries);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\MultiNoiseBiomeSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */