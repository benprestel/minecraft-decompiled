/*    */ package net.minecraft.world.biome.source;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.BiomeKeys;
/*    */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*    */ 
/*    */ public class TheEndBiomeSource extends BiomeSource {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryOps.getEntryCodec(BiomeKeys.THE_END), (App)RegistryOps.getEntryCodec(BiomeKeys.END_HIGHLANDS), (App)RegistryOps.getEntryCodec(BiomeKeys.END_MIDLANDS), (App)RegistryOps.getEntryCodec(BiomeKeys.SMALL_END_ISLANDS), (App)RegistryOps.getEntryCodec(BiomeKeys.END_BARRENS)).apply((Applicative)instance, instance.stable(TheEndBiomeSource::new)));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<TheEndBiomeSource> CODEC;
/*    */   
/*    */   private final RegistryEntry<Biome> centerBiome;
/*    */   
/*    */   private final RegistryEntry<Biome> highlandsBiome;
/*    */   
/*    */   private final RegistryEntry<Biome> midlandsBiome;
/*    */   
/*    */   private final RegistryEntry<Biome> smallIslandsBiome;
/*    */   private final RegistryEntry<Biome> barrensBiome;
/*    */   
/*    */   public static TheEndBiomeSource createVanilla(RegistryEntryLookup<Biome> biomeLookup) {
/* 33 */     return new TheEndBiomeSource((RegistryEntry<Biome>)biomeLookup
/* 34 */         .getOrThrow(BiomeKeys.THE_END), (RegistryEntry<Biome>)biomeLookup
/* 35 */         .getOrThrow(BiomeKeys.END_HIGHLANDS), (RegistryEntry<Biome>)biomeLookup
/* 36 */         .getOrThrow(BiomeKeys.END_MIDLANDS), (RegistryEntry<Biome>)biomeLookup
/* 37 */         .getOrThrow(BiomeKeys.SMALL_END_ISLANDS), (RegistryEntry<Biome>)biomeLookup
/* 38 */         .getOrThrow(BiomeKeys.END_BARRENS));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private TheEndBiomeSource(RegistryEntry<Biome> centerBiome, RegistryEntry<Biome> highlandsBiome, RegistryEntry<Biome> midlandsBiome, RegistryEntry<Biome> smallIslandsBiome, RegistryEntry<Biome> barrensBiome) {
/* 49 */     this.centerBiome = centerBiome;
/* 50 */     this.highlandsBiome = highlandsBiome;
/* 51 */     this.midlandsBiome = midlandsBiome;
/* 52 */     this.smallIslandsBiome = smallIslandsBiome;
/* 53 */     this.barrensBiome = barrensBiome;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Stream<RegistryEntry<Biome>> biomeStream() {
/* 58 */     return Stream.of((RegistryEntry<Biome>[])new RegistryEntry[] { this.centerBiome, this.highlandsBiome, this.midlandsBiome, this.smallIslandsBiome, this.barrensBiome });
/*    */   }
/*    */ 
/*    */   
/*    */   protected MapCodec<? extends BiomeSource> getCodec() {
/* 63 */     return (MapCodec)CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) {
/* 68 */     int i = BiomeCoords.toBlock(x);
/* 69 */     int j = BiomeCoords.toBlock(y);
/* 70 */     int k = BiomeCoords.toBlock(z);
/* 71 */     int l = ChunkSectionPos.getSectionCoord(i);
/* 72 */     int m = ChunkSectionPos.getSectionCoord(k);
/* 73 */     if (l * l + m * m <= 4096L) {
/* 74 */       return this.centerBiome;
/*    */     }
/* 76 */     int n = (ChunkSectionPos.getSectionCoord(i) * 2 + 1) * 8;
/* 77 */     int o = (ChunkSectionPos.getSectionCoord(k) * 2 + 1) * 8;
/* 78 */     double d = noise.erosion().sample((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(n, j, o));
/* 79 */     if (d > 0.25D)
/* 80 */       return this.highlandsBiome; 
/* 81 */     if (d >= -0.0625D) {
/* 82 */       return this.midlandsBiome;
/*    */     }
/* 84 */     return (d < -0.21875D) ? this.smallIslandsBiome : this.barrensBiome;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\TheEndBiomeSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */