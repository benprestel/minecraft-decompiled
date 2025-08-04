/*    */ package net.minecraft.world.biome.source;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class CheckerboardBiomeSource extends BiomeSource {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Biome.REGISTRY_ENTRY_LIST_CODEC.fieldOf("biomes").forGetter(()), (App)Codec.intRange(0, 62).fieldOf("scale").orElse(Integer.valueOf(2)).forGetter(())).apply((Applicative)instance, CheckerboardBiomeSource::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<CheckerboardBiomeSource> CODEC;
/*    */   
/*    */   private final RegistryEntryList<Biome> biomeArray;
/*    */   private final int gridSize;
/*    */   private final int scale;
/*    */   
/*    */   public CheckerboardBiomeSource(RegistryEntryList<Biome> biomes, int size) {
/* 25 */     this.biomeArray = biomes;
/* 26 */     this.gridSize = size + 2;
/* 27 */     this.scale = size;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Stream<RegistryEntry<Biome>> biomeStream() {
/* 32 */     return this.biomeArray.stream();
/*    */   }
/*    */ 
/*    */   
/*    */   protected MapCodec<? extends BiomeSource> getCodec() {
/* 37 */     return (MapCodec)CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public RegistryEntry<Biome> getBiome(int x, int y, int z, MultiNoiseUtil.MultiNoiseSampler noise) {
/* 42 */     return this.biomeArray.get(Math.floorMod((x >> this.gridSize) + (z >> this.gridSize), this.biomeArray.size()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\CheckerboardBiomeSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */