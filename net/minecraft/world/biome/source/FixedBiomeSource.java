/*    */ package net.minecraft.world.biome.source;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FixedBiomeSource extends BiomeSource implements BiomeAccess.Storage {
/*    */   public static final MapCodec<FixedBiomeSource> CODEC;
/*    */   
/*    */   static {
/* 20 */     CODEC = Biome.REGISTRY_CODEC.fieldOf("biome").xmap(FixedBiomeSource::new, biomeSource -> biomeSource.biome).stable();
/*    */   }
/*    */   private final RegistryEntry<Biome> biome;
/*    */   
/*    */   public FixedBiomeSource(RegistryEntry<Biome> biome) {
/* 25 */     this.biome = biome;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Stream<RegistryEntry<Biome>> biomeStream() {
/* 30 */     return Stream.of(this.biome);
/*    */   }
/*    */ 
/*    */   
/*    */   protected MapCodec<? extends BiomeSource> getCodec() {
/* 35 */     return (MapCodec)CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) {
/* 40 */     return this.biome;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/* 45 */     return this.biome;
/*    */   }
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
/*    */   @Nullable
/*    */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(int x, int y, int z, int radius, int blockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, Random random, boolean bl, MultiNoiseUtil.MultiNoiseSampler noiseSampler) {
/* 61 */     if (predicate.test(this.biome)) {
/* 62 */       if (bl)
/* 63 */         return Pair.of(new BlockPos(x, y, z), this.biome); 
/* 64 */       return Pair.of(new BlockPos(x - radius + random.nextInt(radius * 2 + 1), y, z - radius + random.nextInt(radius * 2 + 1)), this.biome);
/*    */     } 
/* 66 */     return null;
/*    */   }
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
/*    */   @Nullable
/*    */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(BlockPos origin, int radius, int horizontalBlockCheckInterval, int verticalBlockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, MultiNoiseUtil.MultiNoiseSampler noiseSampler, WorldView world) {
/* 81 */     return predicate.test(this.biome) ? Pair.of(origin, this.biome) : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<RegistryEntry<Biome>> getBiomesInArea(int x, int y, int z, int radius, MultiNoiseUtil.MultiNoiseSampler sampler) {
/* 86 */     return Sets.newHashSet(Set.of(this.biome));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\FixedBiomeSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */