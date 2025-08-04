/*     */ package net.minecraft.world.gen.chunk.placement;
/*     */ 
/*     */ import com.google.common.base.Stopwatch;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructurePlacementCalculator
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final NoiseConfig noiseConfig;
/*     */   private final BiomeSource biomeSource;
/*     */   private final long structureSeed;
/*     */   private final long concentricRingSeed;
/*     */   
/*     */   public static StructurePlacementCalculator create(NoiseConfig noiseConfig, long seed, BiomeSource biomeSource, Stream<RegistryEntry<StructureSet>> structureSets) {
/*  46 */     List<RegistryEntry<StructureSet>> list = structureSets.filter(structureSet -> hasValidBiome((StructureSet)structureSet.value(), biomeSource)).toList();
/*  47 */     return new StructurePlacementCalculator(noiseConfig, biomeSource, seed, 0L, list);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static StructurePlacementCalculator create(NoiseConfig noiseConfig, long seed, BiomeSource biomeSource, RegistryWrapper<StructureSet> structureSetRegistry) {
/*  55 */     List<RegistryEntry<StructureSet>> list = (List<RegistryEntry<StructureSet>>)structureSetRegistry.streamEntries().filter(structureSet -> hasValidBiome((StructureSet)structureSet.value(), biomeSource)).collect(Collectors.toUnmodifiableList());
/*  56 */     return new StructurePlacementCalculator(noiseConfig, biomeSource, seed, seed, list);
/*     */   }
/*     */   
/*     */   private static boolean hasValidBiome(StructureSet structureSet, BiomeSource biomeSource) {
/*  60 */     Stream<RegistryEntry<Biome>> stream = structureSet.structures().stream().flatMap(structure -> {
/*     */           Structure structure2 = (Structure)structure.structure().value();
/*     */           return structure2.getValidBiomes().stream();
/*     */         });
/*  64 */     Objects.requireNonNull(biomeSource.getBiomes()); return stream.anyMatch(biomeSource.getBiomes()::contains);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  70 */   private final Map<Structure, List<StructurePlacement>> structuresToPlacements = (Map<Structure, List<StructurePlacement>>)new Object2ObjectOpenHashMap(); private final Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkPos>>> concentricPlacementsToPositions = (Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkPos>>>)new Object2ObjectArrayMap(); private boolean calculated; private StructurePlacementCalculator(NoiseConfig noiseConfig, BiomeSource biomeSource, long structureSeed, long concentricRingSeed, List<RegistryEntry<StructureSet>> structureSets) { this.noiseConfig = noiseConfig;
/*  71 */     this.structureSeed = structureSeed;
/*  72 */     this.biomeSource = biomeSource;
/*  73 */     this.concentricRingSeed = concentricRingSeed;
/*  74 */     this.structureSets = structureSets; }
/*     */   
/*     */   private final List<RegistryEntry<StructureSet>> structureSets;
/*     */   public List<RegistryEntry<StructureSet>> getStructureSets() {
/*  78 */     return this.structureSets;
/*     */   }
/*     */   
/*     */   private void calculate() {
/*  82 */     Set<RegistryEntry<Biome>> set = this.biomeSource.getBiomes();
/*  83 */     getStructureSets().forEach(structureSet -> {
/*     */           StructureSet structureSet2 = (StructureSet)structureSet.value();
/*     */           boolean bl = false;
/*     */           for (StructureSet.WeightedEntry weightedEntry : structureSet2.structures()) {
/*     */             Structure structure = (Structure)weightedEntry.structure().value();
/*     */             Objects.requireNonNull(set);
/*     */             if (structure.getValidBiomes().stream().anyMatch(set::contains)) {
/*     */               ((List<StructurePlacement>)this.structuresToPlacements.computeIfAbsent(structure, ())).add(structureSet2.placement());
/*     */               bl = true;
/*     */             } 
/*     */           } 
/*     */           if (bl) {
/*     */             StructurePlacement structurePlacement = structureSet2.placement();
/*     */             if (structurePlacement instanceof ConcentricRingsStructurePlacement) {
/*     */               ConcentricRingsStructurePlacement concentricRingsStructurePlacement = (ConcentricRingsStructurePlacement)structurePlacement;
/*     */               this.concentricPlacementsToPositions.put(concentricRingsStructurePlacement, calculateConcentricsRingPlacementPos(structureSet, concentricRingsStructurePlacement));
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private CompletableFuture<List<ChunkPos>> calculateConcentricsRingPlacementPos(RegistryEntry<StructureSet> structureSetEntry, ConcentricRingsStructurePlacement placement) {
/* 108 */     if (placement.getCount() == 0) {
/* 109 */       return CompletableFuture.completedFuture(List.of());
/*     */     }
/* 111 */     Stopwatch stopwatch = Stopwatch.createStarted(Util.TICKER);
/* 112 */     int i = placement.getDistance();
/* 113 */     int j = placement.getCount();
/* 114 */     List<CompletableFuture<ChunkPos>> list = new ArrayList<>(j);
/* 115 */     int k = placement.getSpread();
/* 116 */     RegistryEntryList<Biome> registryEntryList = placement.getPreferredBiomes();
/* 117 */     Random random = Random.create();
/* 118 */     random.setSeed(this.concentricRingSeed);
/* 119 */     double d = random.nextDouble() * Math.PI * 2.0D;
/* 120 */     int l = 0;
/* 121 */     int m = 0;
/*     */     
/* 123 */     for (int n = 0; n < j; n++) {
/* 124 */       double e = (4 * i + i * m * 6) + (random.nextDouble() - 0.5D) * i * 2.5D;
/* 125 */       int o = (int)Math.round(Math.cos(d) * e);
/* 126 */       int p = (int)Math.round(Math.sin(d) * e);
/* 127 */       Random random2 = random.split();
/*     */       
/* 129 */       list.add(CompletableFuture.supplyAsync(() -> {
/*     */               Objects.requireNonNull(registryEntryList);
/*     */ 
/*     */ 
/*     */               
/*     */               Pair<BlockPos, RegistryEntry<Biome>> pair = this.biomeSource.locateBiome(ChunkSectionPos.getOffsetPos(i, 8), 0, ChunkSectionPos.getOffsetPos(j, 8), 112, registryEntryList::contains, random, this.noiseConfig.getMultiNoiseSampler());
/*     */ 
/*     */ 
/*     */               
/*     */               if (pair != null) {
/*     */                 BlockPos blockPos = (BlockPos)pair.getFirst();
/*     */ 
/*     */ 
/*     */                 
/*     */                 return new ChunkPos(ChunkSectionPos.getSectionCoord(blockPos.getX()), ChunkSectionPos.getSectionCoord(blockPos.getZ()));
/*     */               } 
/*     */ 
/*     */               
/*     */               return new ChunkPos(i, j);
/* 148 */             }Util.getMainWorkerExecutor().named("structureRings")));
/*     */ 
/*     */       
/* 151 */       d += 6.283185307179586D / k;
/* 152 */       if (++l == k) {
/* 153 */         m++;
/* 154 */         l = 0;
/* 155 */         k += 2 * k / (m + 1);
/* 156 */         k = Math.min(k, j - n);
/* 157 */         d += random.nextDouble() * Math.PI * 2.0D;
/*     */       } 
/*     */     } 
/*     */     
/* 161 */     return Util.combineSafe(list).thenApply(positions -> {
/*     */           double d = stopwatch.stop().elapsed(TimeUnit.MILLISECONDS) / 1000.0D;
/*     */           LOGGER.debug("Calculation for {} took {}s", registryEntry, Double.valueOf(d));
/*     */           return positions;
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void tryCalculate() {
/* 170 */     if (!this.calculated) {
/* 171 */       calculate();
/* 172 */       this.calculated = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public List<ChunkPos> getPlacementPositions(ConcentricRingsStructurePlacement placement) {
/* 178 */     tryCalculate();
/* 179 */     CompletableFuture<List<ChunkPos>> completableFuture = this.concentricPlacementsToPositions.get(placement);
/* 180 */     return (completableFuture != null) ? completableFuture.join() : null;
/*     */   }
/*     */   
/*     */   public List<StructurePlacement> getPlacements(RegistryEntry<Structure> structureEntry) {
/* 184 */     tryCalculate();
/* 185 */     return this.structuresToPlacements.getOrDefault(structureEntry.value(), List.of());
/*     */   }
/*     */   
/*     */   public NoiseConfig getNoiseConfig() {
/* 189 */     return this.noiseConfig;
/*     */   }
/*     */   
/*     */   public boolean canGenerate(RegistryEntry<StructureSet> structureSetEntry, int centerChunkX, int centerChunkZ, int chunkCount) {
/* 193 */     StructurePlacement structurePlacement = ((StructureSet)structureSetEntry.value()).placement();
/*     */     
/* 195 */     for (int i = centerChunkX - chunkCount; i <= centerChunkX + chunkCount; i++) {
/* 196 */       for (int j = centerChunkZ - chunkCount; j <= centerChunkZ + chunkCount; j++) {
/* 197 */         if (structurePlacement.shouldGenerate(this, i, j)) {
/* 198 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 203 */     return false;
/*     */   }
/*     */   
/*     */   public long getStructureSeed() {
/* 207 */     return this.structureSeed;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\placement\StructurePlacementCalculator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */