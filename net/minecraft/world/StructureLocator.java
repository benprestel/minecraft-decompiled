/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtInt;
/*     */ import net.minecraft.nbt.scanner.NbtScanQuery;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.scanner.SelectiveNbtCollector;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacement;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.storage.NbtScannable;
/*     */ import net.minecraft.world.storage.VersionedChunkStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureLocator
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int START_NOT_PRESENT_REFERENCE = -1;
/*     */   private final NbtScannable chunkIoWorker;
/*     */   private final DynamicRegistryManager registryManager;
/*     */   private final StructureTemplateManager structureTemplateManager;
/*     */   private final RegistryKey<World> worldKey;
/*     */   private final ChunkGenerator chunkGenerator;
/*     */   private final NoiseConfig noiseConfig;
/*     */   private final HeightLimitView world;
/*     */   private final BiomeSource biomeSource;
/*     */   private final long seed;
/*     */   private final DataFixer dataFixer;
/*     */   private final Long2ObjectMap<Object2IntMap<Structure>> cachedStructuresByChunkPos;
/*     */   private final Map<Structure, Long2BooleanMap> generationPossibilityByStructure;
/*     */   
/*     */   public StructureLocator(NbtScannable chunkIoWorker, DynamicRegistryManager registryManager, StructureTemplateManager structureTemplateManager, RegistryKey<World> worldKey, ChunkGenerator chunkGenerator, NoiseConfig noiseConfig, HeightLimitView world, BiomeSource biomeSource, long seed, DataFixer dataFixer) {
/*  67 */     this.cachedStructuresByChunkPos = (Long2ObjectMap<Object2IntMap<Structure>>)new Long2ObjectOpenHashMap(); this.generationPossibilityByStructure = new HashMap<>(); this.chunkIoWorker = chunkIoWorker;
/*  68 */     this.registryManager = registryManager;
/*  69 */     this.structureTemplateManager = structureTemplateManager;
/*  70 */     this.worldKey = worldKey;
/*  71 */     this.chunkGenerator = chunkGenerator;
/*  72 */     this.noiseConfig = noiseConfig;
/*  73 */     this.world = world;
/*  74 */     this.biomeSource = biomeSource;
/*  75 */     this.seed = seed;
/*  76 */     this.dataFixer = dataFixer;
/*     */   }
/*     */   
/*     */   public StructurePresence getStructurePresence(ChunkPos pos, Structure type, StructurePlacement placement, boolean skipReferencedStructures) {
/*  80 */     long l = pos.toLong();
/*  81 */     Object2IntMap<Structure> object2IntMap = (Object2IntMap<Structure>)this.cachedStructuresByChunkPos.get(l);
/*  82 */     if (object2IntMap != null) {
/*  83 */       return getStructurePresence(object2IntMap, type, skipReferencedStructures);
/*     */     }
/*  85 */     StructurePresence structurePresence = getStructurePresence(pos, type, skipReferencedStructures, l);
/*  86 */     if (structurePresence != null)
/*  87 */       return structurePresence; 
/*  88 */     if (!placement.applyFrequencyReduction(pos.x, pos.z, this.seed)) {
/*  89 */       return StructurePresence.START_NOT_PRESENT;
/*     */     }
/*  91 */     boolean bl = ((Long2BooleanMap)this.generationPossibilityByStructure.computeIfAbsent(type, structure2 -> new Long2BooleanOpenHashMap())).computeIfAbsent(l, chunkPos -> isGenerationPossible(chunkPos2, structure));
/*     */     
/*  93 */     return !bl ? StructurePresence.START_NOT_PRESENT : StructurePresence.CHUNK_LOAD_NEEDED;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isGenerationPossible(ChunkPos pos, Structure structure) {
/* 104 */     Objects.requireNonNull(structure.getValidBiomes()); return structure.getValidStructurePosition(new Structure.Context(this.registryManager, this.chunkGenerator, this.biomeSource, this.noiseConfig, this.structureTemplateManager, this.seed, pos, this.world, structure.getValidBiomes()::contains)).isPresent();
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
/*     */   @Nullable
/*     */   private StructurePresence getStructurePresence(ChunkPos pos, Structure structure, boolean skipReferencedStructures, long posLong) {
/*     */     NbtCompound nbtCompound2;
/* 123 */     SelectiveNbtCollector selectiveNbtCollector = new SelectiveNbtCollector(new NbtScanQuery[] { new NbtScanQuery(NbtInt.TYPE, "DataVersion"), new NbtScanQuery("Level", "Structures", NbtCompound.TYPE, "Starts"), new NbtScanQuery("structures", NbtCompound.TYPE, "starts") });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 129 */       this.chunkIoWorker.scanChunk(pos, (NbtScanner)selectiveNbtCollector).join();
/* 130 */     } catch (Exception exception) {
/* 131 */       LOGGER.warn("Failed to read chunk {}", pos, exception);
/* 132 */       return StructurePresence.CHUNK_LOAD_NEEDED;
/*     */     } 
/*     */     
/* 135 */     NbtElement nbtElement = selectiveNbtCollector.getRoot(); if (!(nbtElement instanceof NbtCompound))
/* 136 */       return null; 
/*     */     NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 138 */     int i = VersionedChunkStorage.getDataVersion(nbtCompound);
/* 139 */     if (i <= 1493) {
/* 140 */       return StructurePresence.CHUNK_LOAD_NEEDED;
/*     */     }
/* 142 */     VersionedChunkStorage.saveContextToNbt(nbtCompound, this.worldKey, this.chunkGenerator.getCodecKey());
/*     */ 
/*     */     
/*     */     try {
/* 146 */       nbtCompound2 = DataFixTypes.CHUNK.update(this.dataFixer, nbtCompound, i);
/* 147 */     } catch (Exception exception2) {
/* 148 */       LOGGER.warn("Failed to partially datafix chunk {}", pos, exception2);
/* 149 */       return StructurePresence.CHUNK_LOAD_NEEDED;
/*     */     } 
/*     */     
/* 152 */     Object2IntMap<Structure> object2IntMap = collectStructuresAndReferences(nbtCompound2);
/* 153 */     if (object2IntMap == null) {
/* 154 */       return null;
/*     */     }
/* 156 */     cache(posLong, object2IntMap);
/* 157 */     return getStructurePresence(object2IntMap, structure, skipReferencedStructures);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Object2IntMap<Structure> collectStructuresAndReferences(NbtCompound nbt) {
/* 165 */     Optional<NbtCompound> optional = nbt.getCompound("structures").flatMap(nbtCompound -> nbtCompound.getCompound("starts"));
/* 166 */     if (optional.isEmpty()) {
/* 167 */       return null;
/*     */     }
/* 169 */     NbtCompound nbtCompound = optional.get();
/* 170 */     if (nbtCompound.isEmpty()) {
/* 171 */       return Object2IntMaps.emptyMap();
/*     */     }
/* 173 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 174 */     Registry<Structure> registry = this.registryManager.getOrThrow(RegistryKeys.STRUCTURE);
/* 175 */     nbtCompound.forEach((string, nbtElement) -> {
/*     */           Identifier identifier = Identifier.tryParse(string);
/*     */           
/*     */           if (identifier == null) {
/*     */             return;
/*     */           }
/*     */           
/*     */           Structure structure = (Structure)registry.get(identifier);
/*     */           
/*     */           if (structure == null) {
/*     */             return;
/*     */           }
/*     */           
/*     */           nbtElement.asCompound().ifPresent(());
/*     */         });
/* 190 */     return (Object2IntMap<Structure>)object2IntOpenHashMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Object2IntMap<Structure> createMapIfEmpty(Object2IntMap<Structure> map) {
/* 196 */     return map.isEmpty() ? Object2IntMaps.emptyMap() : map;
/*     */   }
/*     */   
/*     */   private StructurePresence getStructurePresence(Object2IntMap<Structure> referencesByStructure, Structure structure, boolean skipReferencedStructures) {
/* 200 */     int i = referencesByStructure.getOrDefault(structure, -1);
/* 201 */     return (i != -1 && (!skipReferencedStructures || i == 0)) ? StructurePresence.START_PRESENT : StructurePresence.START_NOT_PRESENT;
/*     */   }
/*     */   
/*     */   public void cache(ChunkPos pos, Map<Structure, StructureStart> structureStarts) {
/* 205 */     long l = pos.toLong();
/* 206 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/* 207 */     structureStarts.forEach((start, structureStart) -> {
/*     */           if (structureStart.hasChildren()) {
/*     */             structure.put(start, structureStart.getReferences());
/*     */           }
/*     */         });
/* 212 */     cache(l, (Object2IntMap<Structure>)object2IntOpenHashMap);
/*     */   }
/*     */   
/*     */   private void cache(long pos, Object2IntMap<Structure> referencesByStructure) {
/* 216 */     this.cachedStructuresByChunkPos.put(pos, createMapIfEmpty(referencesByStructure));
/* 217 */     this.generationPossibilityByStructure.values().forEach(generationPossibilityByChunkPos -> generationPossibilityByChunkPos.remove(l));
/*     */   }
/*     */   
/*     */   public void incrementReferences(ChunkPos pos, Structure structure) {
/* 221 */     this.cachedStructuresByChunkPos.compute(pos.toLong(), (posx, referencesByStructure) -> {
/*     */           Object2IntOpenHashMap object2IntOpenHashMap;
/*     */           if (referencesByStructure == null || referencesByStructure.isEmpty())
/*     */             object2IntOpenHashMap = new Object2IntOpenHashMap(); 
/*     */           object2IntOpenHashMap.computeInt(structure, ());
/*     */           return (Object2IntMap)object2IntOpenHashMap;
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\StructureLocator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */