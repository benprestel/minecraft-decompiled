/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.SpawnRestriction;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.GravityField;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.SpawnSettings;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.structure.NetherFortressStructure;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.gen.structure.StructureKeys;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SpawnHelper
/*     */ {
/*  62 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final int MIN_SPAWN_DISTANCE = 24; public static final int field_30972 = 8; public static final int field_30973 = 128; public static final int field_56560 = MathHelper.floor(8.0F / MathHelper.SQUARE_ROOT_OF_TWO); static final int CHUNK_AREA = (int)Math.pow(17.0D, 2.0D); private static final SpawnGroup[] SPAWNABLE_GROUPS; static { SPAWNABLE_GROUPS = (SpawnGroup[])Stream.<SpawnGroup>of(SpawnGroup.values()).filter(spawnGroup -> (spawnGroup != SpawnGroup.MISC)).toArray(i -> new SpawnGroup[i]); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Info setupSpawn(int spawningChunkCount, Iterable<Entity> entities, ChunkSource chunkSource, SpawnDensityCapper densityCapper) {
/*  71 */     GravityField gravityField = new GravityField();
/*  72 */     Object2IntOpenHashMap<SpawnGroup> object2IntOpenHashMap = new Object2IntOpenHashMap();
/*     */     
/*  74 */     for (Iterator<Entity> iterator = entities.iterator(); iterator.hasNext(); ) { Entity entity = iterator.next();
/*  75 */       if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity; if (mobEntity.isPersistent() || mobEntity.cannotDespawn())
/*  76 */           continue;  }  SpawnGroup spawnGroup = entity.getType().getSpawnGroup();
/*  77 */       if (spawnGroup == SpawnGroup.MISC)
/*  78 */         continue;  BlockPos blockPos = entity.getBlockPos();
/*  79 */       chunkSource.query(ChunkPos.toLong(blockPos), chunk -> {
/*     */             SpawnSettings.SpawnDensity spawnDensity = getBiomeDirectly(blockPos, (Chunk)chunk).getSpawnSettings().getSpawnDensity(entity.getType());
/*     */ 
/*     */             
/*     */             if (spawnDensity != null) {
/*     */               gravityField.addPoint(entity.getBlockPos(), spawnDensity.mass());
/*     */             }
/*     */             
/*     */             if (entity instanceof MobEntity) {
/*     */               spawnDensityCapper.increaseDensity(chunk.getPos(), spawnGroup);
/*     */             }
/*     */             
/*     */             object2IntOpenHashMap.addTo(spawnGroup, 1);
/*     */           }); }
/*     */ 
/*     */     
/*  95 */     return new Info(spawningChunkCount, object2IntOpenHashMap, gravityField, densityCapper);
/*     */   }
/*     */   
/*     */   static Biome getBiomeDirectly(BlockPos pos, Chunk chunk) {
/*  99 */     return (Biome)chunk.getBiomeForNoiseGen(BiomeCoords.fromBlock(pos.getX()), BiomeCoords.fromBlock(pos.getY()), BiomeCoords.fromBlock(pos.getZ())).value();
/*     */   }
/*     */   
/*     */   public static List<SpawnGroup> collectSpawnableGroups(Info info, boolean spawnAnimals, boolean spawnMonsters, boolean rare) {
/* 103 */     List<SpawnGroup> list = new ArrayList<>(SPAWNABLE_GROUPS.length);
/*     */     
/* 105 */     for (SpawnGroup spawnGroup : SPAWNABLE_GROUPS) {
/* 106 */       if ((spawnAnimals || !spawnGroup.isPeaceful()) && (spawnMonsters || spawnGroup
/* 107 */         .isPeaceful()) && (rare || 
/* 108 */         !spawnGroup.isRare()) && info
/* 109 */         .isBelowCap(spawnGroup)) {
/* 110 */         list.add(spawnGroup);
/*     */       }
/*     */     } 
/*     */     
/* 114 */     return list;
/*     */   }
/*     */   
/*     */   public static void spawn(ServerWorld world, WorldChunk chunk, Info info, List<SpawnGroup> spawnableGroups) {
/* 118 */     Profiler profiler = Profilers.get();
/* 119 */     profiler.push("spawner");
/*     */     
/* 121 */     for (SpawnGroup spawnGroup : spawnableGroups) {
/* 122 */       if (info.canSpawn(spawnGroup, chunk.getPos())) {
/* 123 */         Objects.requireNonNull(info); Objects.requireNonNull(info); spawnEntitiesInChunk(spawnGroup, world, chunk, info::test, info::run);
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     profiler.pop();
/*     */   }
/*     */   
/*     */   public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, WorldChunk chunk, Checker checker, Runner runner) {
/* 131 */     BlockPos blockPos = getRandomPosInChunkSection((World)world, chunk);
/* 132 */     if (blockPos.getY() < world.getBottomY() + 1)
/* 133 */       return;  spawnEntitiesInChunk(group, world, (Chunk)chunk, blockPos, checker, runner);
/*     */   }
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, BlockPos pos) {
/* 139 */     spawnEntitiesInChunk(group, world, world.getChunk(pos), pos, (type, posx, chunk) -> true, (entity, chunk) -> {
/*     */         
/*     */         });
/*     */   } public static void spawnEntitiesInChunk(SpawnGroup group, ServerWorld world, Chunk chunk, BlockPos pos, Checker checker, Runner runner) {
/* 143 */     StructureAccessor structureAccessor = world.getStructureAccessor();
/* 144 */     ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
/* 145 */     int i = pos.getY();
/* 146 */     BlockState blockState = chunk.getBlockState(pos);
/* 147 */     if (blockState.isSolidBlock((BlockView)chunk, pos))
/* 148 */       return;  BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 149 */     int j = 0;
/*     */     
/* 151 */     for (int k = 0; k < 3; k++) {
/* 152 */       int l = pos.getX();
/* 153 */       int m = pos.getZ();
/* 154 */       int n = 6;
/* 155 */       SpawnSettings.SpawnEntry spawnEntry = null;
/* 156 */       EntityData entityData = null;
/* 157 */       int o = MathHelper.ceil(world.random.nextFloat() * 4.0F);
/* 158 */       int p = 0;
/*     */       
/* 160 */       for (int q = 0; q < o; q++) {
/* 161 */         l += world.random.nextInt(6) - world.random.nextInt(6);
/* 162 */         m += world.random.nextInt(6) - world.random.nextInt(6);
/* 163 */         mutable.set(l, i, m);
/* 164 */         double d = l + 0.5D;
/* 165 */         double e = m + 0.5D;
/* 166 */         PlayerEntity playerEntity = world.getClosestPlayer(d, i, e, -1.0D, false);
/* 167 */         if (playerEntity != null) {
/* 168 */           double f = playerEntity.squaredDistanceTo(d, i, e);
/* 169 */           if (isAcceptableSpawnPosition(world, chunk, mutable, f)) {
/* 170 */             if (spawnEntry == null) {
/* 171 */               Optional<SpawnSettings.SpawnEntry> optional = pickRandomSpawnEntry(world, structureAccessor, chunkGenerator, group, world.random, (BlockPos)mutable);
/* 172 */               if (optional.isEmpty()) {
/*     */                 break;
/*     */               }
/*     */               
/* 176 */               spawnEntry = optional.get();
/* 177 */               o = spawnEntry.minGroupSize() + world.random.nextInt(1 + spawnEntry.maxGroupSize() - spawnEntry.minGroupSize());
/*     */             } 
/*     */             
/* 180 */             if (canSpawn(world, group, structureAccessor, chunkGenerator, spawnEntry, mutable, f) && checker.test(spawnEntry.type(), (BlockPos)mutable, chunk)) {
/* 181 */               MobEntity mobEntity = createMob(world, spawnEntry.type());
/* 182 */               if (mobEntity == null) {
/*     */                 return;
/*     */               }
/*     */               
/* 186 */               mobEntity.refreshPositionAndAngles(d, i, e, world.random.nextFloat() * 360.0F, 0.0F);
/* 187 */               if (isValidSpawn(world, mobEntity, f)) {
/* 188 */                 entityData = mobEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(mobEntity.getBlockPos()), SpawnReason.NATURAL, entityData);
/* 189 */                 j++;
/* 190 */                 p++;
/* 191 */                 world.spawnEntityAndPassengers((Entity)mobEntity);
/* 192 */                 runner.run(mobEntity, chunk);
/* 193 */                 if (j >= mobEntity.getLimitPerChunk()) {
/*     */                   return;
/*     */                 }
/*     */                 
/* 197 */                 if (mobEntity.spawnsTooManyForEachTry(p)) {
/*     */                   break;
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isAcceptableSpawnPosition(ServerWorld world, Chunk chunk, BlockPos.Mutable pos, double squaredDistance) {
/* 210 */     if (squaredDistance <= 576.0D)
/* 211 */       return false; 
/* 212 */     if (world.getSpawnPos().isWithinDistance((Position)new Vec3d(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D), 24.0D)) {
/* 213 */       return false;
/*     */     }
/* 215 */     ChunkPos chunkPos = new ChunkPos((BlockPos)pos);
/* 216 */     return (Objects.equals(chunkPos, chunk.getPos()) || world.canSpawnEntitiesAt(chunkPos));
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
/*     */   private static boolean canSpawn(ServerWorld world, SpawnGroup group, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnSettings.SpawnEntry spawnEntry, BlockPos.Mutable pos, double squaredDistance) {
/* 229 */     EntityType<?> entityType = spawnEntry.type();
/* 230 */     if (entityType.getSpawnGroup() == SpawnGroup.MISC)
/* 231 */       return false; 
/* 232 */     if (!entityType.isSpawnableFarFromPlayer() && squaredDistance > (entityType.getSpawnGroup().getImmediateDespawnRange() * entityType.getSpawnGroup().getImmediateDespawnRange()))
/*     */     {
/* 234 */       return false; } 
/* 235 */     if (!entityType.isSummonable() || !containsSpawnEntry(world, structureAccessor, chunkGenerator, group, spawnEntry, (BlockPos)pos))
/* 236 */       return false; 
/* 237 */     if (!SpawnRestriction.isSpawnPosAllowed(entityType, (WorldView)world, (BlockPos)pos)) {
/* 238 */       return false;
/*     */     }
/* 240 */     if (!SpawnRestriction.canSpawn(entityType, (ServerWorldAccess)world, SpawnReason.NATURAL, (BlockPos)pos, world.random))
/* 241 */       return false; 
/* 242 */     return !!world.isSpaceEmpty(entityType.getSpawnBox(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static MobEntity createMob(ServerWorld world, EntityType<?> type) {
/*     */     try {
/* 249 */       Entity entity = type.create((World)world, SpawnReason.NATURAL); if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 250 */         return mobEntity; }
/*     */ 
/*     */       
/* 253 */       LOGGER.warn("Can't spawn entity of type: {}", Registries.ENTITY_TYPE.getId(type));
/* 254 */     } catch (Exception exception) {
/* 255 */       LOGGER.warn("Failed to create mob", exception);
/*     */     } 
/*     */     
/* 258 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean isValidSpawn(ServerWorld world, MobEntity entity, double squaredDistance) {
/* 262 */     if (squaredDistance > (entity.getType().getSpawnGroup().getImmediateDespawnRange() * entity.getType().getSpawnGroup().getImmediateDespawnRange()) && entity.canImmediatelyDespawn(squaredDistance))
/*     */     {
/* 264 */       return false; } 
/* 265 */     return (entity.canSpawn((WorldAccess)world, SpawnReason.NATURAL) && entity.canSpawn((WorldView)world));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<SpawnSettings.SpawnEntry> pickRandomSpawnEntry(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, Random random, BlockPos pos) {
/* 271 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/* 272 */     if (spawnGroup == SpawnGroup.WATER_AMBIENT && registryEntry.isIn(BiomeTags.REDUCE_WATER_AMBIENT_SPAWNS) && random.nextFloat() < 0.98F)
/* 273 */       return Optional.empty(); 
/* 274 */     return getSpawnEntries(world, structureAccessor, chunkGenerator, spawnGroup, pos, registryEntry).getOrEmpty(random);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean containsSpawnEntry(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, SpawnSettings.SpawnEntry spawnEntry, BlockPos pos) {
/* 285 */     return getSpawnEntries(world, structureAccessor, chunkGenerator, spawnGroup, pos, null).contains(spawnEntry);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Pool<SpawnSettings.SpawnEntry> getSpawnEntries(ServerWorld world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, SpawnGroup spawnGroup, BlockPos pos, @Nullable RegistryEntry<Biome> biomeEntry) {
/* 296 */     if (shouldUseNetherFortressSpawns(pos, world, spawnGroup, structureAccessor))
/* 297 */       return NetherFortressStructure.MONSTER_SPAWNS; 
/* 298 */     return chunkGenerator.getEntitySpawnList((biomeEntry != null) ? biomeEntry : world.getBiome(pos), structureAccessor, spawnGroup, pos);
/*     */   }
/*     */   
/*     */   public static boolean shouldUseNetherFortressSpawns(BlockPos pos, ServerWorld world, SpawnGroup spawnGroup, StructureAccessor structureAccessor) {
/* 302 */     if (spawnGroup != SpawnGroup.MONSTER || !world.getBlockState(pos.down()).isOf(Blocks.NETHER_BRICKS))
/*     */     {
/*     */ 
/*     */       
/* 306 */       return false; } 
/*     */     Structure structure = (Structure)structureAccessor.getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE).get(StructureKeys.FORTRESS);
/*     */     return (structure == null) ? false : structureAccessor.getStructureAt(pos, structure).hasChildren();
/*     */   }
/*     */   private static BlockPos getRandomPosInChunkSection(World world, WorldChunk chunk) {
/* 311 */     ChunkPos chunkPos = chunk.getPos();
/* 312 */     int i = chunkPos.getStartX() + world.random.nextInt(16);
/* 313 */     int j = chunkPos.getStartZ() + world.random.nextInt(16);
/* 314 */     int k = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE, i, j) + 1;
/* 315 */     int l = MathHelper.nextBetween(world.random, world.getBottomY(), k);
/* 316 */     return new BlockPos(i, l, j);
/*     */   }
/*     */   
/*     */   public static boolean isClearForSpawn(BlockView blockView, BlockPos pos, BlockState state, FluidState fluidState, EntityType<?> entityType) {
/* 320 */     if (state.isFullCube(blockView, pos))
/* 321 */       return false; 
/* 322 */     if (state.emitsRedstonePower())
/* 323 */       return false; 
/* 324 */     if (!fluidState.isEmpty()) {
/* 325 */       return false;
/*     */     }
/* 327 */     return state.isIn(BlockTags.PREVENT_MOB_SPAWNING_INSIDE) ? false : (!entityType.isInvalidSpawn(state));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void populateEntities(ServerWorldAccess world, RegistryEntry<Biome> biomeEntry, ChunkPos chunkPos, Random random) {
/* 332 */     SpawnSettings spawnSettings = ((Biome)biomeEntry.value()).getSpawnSettings();
/* 333 */     Pool<SpawnSettings.SpawnEntry> pool = spawnSettings.getSpawnEntries(SpawnGroup.CREATURE);
/* 334 */     if (pool.isEmpty())
/* 335 */       return;  int i = chunkPos.getStartX();
/* 336 */     int j = chunkPos.getStartZ();
/*     */     
/* 338 */     while (random.nextFloat() < spawnSettings.getCreatureSpawnProbability()) {
/* 339 */       Optional<SpawnSettings.SpawnEntry> optional = pool.getOrEmpty(random);
/* 340 */       if (optional.isEmpty())
/* 341 */         continue;  SpawnSettings.SpawnEntry spawnEntry = optional.get();
/* 342 */       int k = spawnEntry.minGroupSize() + random.nextInt(1 + spawnEntry.maxGroupSize() - spawnEntry.minGroupSize());
/* 343 */       EntityData entityData = null;
/* 344 */       int l = i + random.nextInt(16);
/* 345 */       int m = j + random.nextInt(16);
/* 346 */       int n = l;
/* 347 */       int o = m;
/*     */       
/* 349 */       for (int p = 0; p < k; p++) {
/* 350 */         boolean bl = false;
/*     */         
/* 352 */         for (int q = 0; !bl && q < 4; q++) {
/* 353 */           BlockPos blockPos = getEntitySpawnPos(world, spawnEntry.type(), l, m);
/* 354 */           if (spawnEntry.type().isSummonable() && SpawnRestriction.isSpawnPosAllowed(spawnEntry.type(), world, blockPos)) {
/* 355 */             Entity entity; float f = spawnEntry.type().getWidth();
/* 356 */             double d = MathHelper.clamp(l, i + f, i + 16.0D - f);
/* 357 */             double e = MathHelper.clamp(m, j + f, j + 16.0D - f);
/* 358 */             if (!world.isSpaceEmpty(spawnEntry.type().getSpawnBox(d, blockPos.getY(), e)) || 
/* 359 */               !SpawnRestriction.canSpawn(spawnEntry.type(), world, SpawnReason.CHUNK_GENERATION, BlockPos.ofFloored(d, blockPos.getY(), e), world.getRandom())) {
/*     */               continue;
/*     */             }
/*     */ 
/*     */             
/*     */             try {
/* 365 */               entity = spawnEntry.type().create((World)world.toServerWorld(), SpawnReason.NATURAL);
/* 366 */             } catch (Exception exception) {
/* 367 */               LOGGER.warn("Failed to create mob", exception);
/*     */               
/*     */               continue;
/*     */             } 
/* 371 */             if (entity == null) {
/*     */               continue;
/*     */             }
/*     */             
/* 375 */             entity.refreshPositionAndAngles(d, blockPos.getY(), e, random.nextFloat() * 360.0F, 0.0F);
/* 376 */             if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity; if (mobEntity.canSpawn(world, SpawnReason.CHUNK_GENERATION) && mobEntity.canSpawn(world)) {
/* 377 */                 entityData = mobEntity.initialize(world, world.getLocalDifficulty(mobEntity.getBlockPos()), SpawnReason.CHUNK_GENERATION, entityData);
/* 378 */                 world.spawnEntityAndPassengers((Entity)mobEntity);
/* 379 */                 bl = true;
/*     */               }  }
/*     */           
/*     */           } 
/* 383 */           l += random.nextInt(5) - random.nextInt(5);
/*     */           
/* 385 */           for (m += random.nextInt(5) - random.nextInt(5); l < i || l >= i + 16 || m < j || m >= j + 16; m = o + random.nextInt(5) - random.nextInt(5))
/* 386 */             l = n + random.nextInt(5) - random.nextInt(5); 
/*     */           continue;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface ChunkSource {
/*     */     void query(long param1Long, Consumer<WorldChunk> param1Consumer); }
/* 396 */   private static BlockPos getEntitySpawnPos(WorldView world, EntityType<?> entityType, int x, int z) { int i = world.getTopY(SpawnRestriction.getHeightmapType(entityType), x, z);
/* 397 */     BlockPos.Mutable mutable = new BlockPos.Mutable(x, i, z);
/* 398 */     if (world.getDimension().hasCeiling()) {
/*     */       do {
/* 400 */         mutable.move(Direction.DOWN);
/* 401 */       } while (!world.getBlockState((BlockPos)mutable).isAir());
/*     */       
/*     */       do {
/* 404 */         mutable.move(Direction.DOWN);
/* 405 */       } while (world.getBlockState((BlockPos)mutable).isAir() && mutable.getY() > world.getBottomY());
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
/* 497 */     return SpawnRestriction.getLocation(entityType).adjustPosition(world, mutable.toImmutable()); } public static class Info { boolean canSpawn(SpawnGroup group, ChunkPos chunkPos) { if (!this.densityCapper.canSpawn(group, chunkPos)) return false;  }
/*     */ 
/*     */     
/*     */     private final int spawningChunkCount;
/*     */     private final Object2IntOpenHashMap<SpawnGroup> groupToCount;
/*     */     private final GravityField densityField;
/*     */     private final Object2IntMap<SpawnGroup> groupToCountView;
/*     */     private final SpawnDensityCapper densityCapper;
/*     */     @Nullable
/*     */     private BlockPos cachedPos;
/*     */     @Nullable
/*     */     private EntityType<?> cachedEntityType;
/*     */     private double cachedDensityMass;
/*     */     
/*     */     Info(int spawningChunkCount, Object2IntOpenHashMap<SpawnGroup> groupToCount, GravityField densityField, SpawnDensityCapper densityCapper) {
/*     */       this.spawningChunkCount = spawningChunkCount;
/*     */       this.groupToCount = groupToCount;
/*     */       this.densityField = densityField;
/*     */       this.densityCapper = densityCapper;
/*     */       this.groupToCountView = Object2IntMaps.unmodifiable((Object2IntMap)groupToCount);
/*     */     }
/*     */     
/*     */     private boolean test(EntityType<?> type, BlockPos pos, Chunk chunk) {
/*     */       this.cachedPos = pos;
/*     */       this.cachedEntityType = type;
/*     */       SpawnSettings.SpawnDensity spawnDensity = SpawnHelper.getBiomeDirectly(pos, chunk).getSpawnSettings().getSpawnDensity(type);
/*     */       if (spawnDensity == null) {
/*     */         this.cachedDensityMass = 0.0D;
/*     */         return true;
/*     */       } 
/*     */       double d = spawnDensity.mass();
/*     */       this.cachedDensityMass = d;
/*     */       double e = this.densityField.calculate(pos, d);
/*     */       return (e <= spawnDensity.gravityLimit());
/*     */     }
/*     */     
/*     */     private void run(MobEntity entity, Chunk chunk) {
/*     */       double d;
/*     */       EntityType<?> entityType = entity.getType();
/*     */       BlockPos blockPos = entity.getBlockPos();
/*     */       if (blockPos.equals(this.cachedPos) && entityType == this.cachedEntityType) {
/*     */         d = this.cachedDensityMass;
/*     */       } else {
/*     */         SpawnSettings.SpawnDensity spawnDensity = SpawnHelper.getBiomeDirectly(blockPos, chunk).getSpawnSettings().getSpawnDensity(entityType);
/*     */         if (spawnDensity != null) {
/*     */           d = spawnDensity.mass();
/*     */         } else {
/*     */           d = 0.0D;
/*     */         } 
/*     */       } 
/*     */       this.densityField.addPoint(blockPos, d);
/*     */       SpawnGroup spawnGroup = entityType.getSpawnGroup();
/*     */       this.groupToCount.addTo(spawnGroup, 1);
/*     */       this.densityCapper.increaseDensity(new ChunkPos(blockPos), spawnGroup);
/*     */     }
/*     */     
/*     */     public int getSpawningChunkCount() {
/*     */       return this.spawningChunkCount;
/*     */     }
/*     */     
/*     */     public Object2IntMap<SpawnGroup> getGroupToCount() {
/*     */       return this.groupToCountView;
/*     */     }
/*     */     
/*     */     boolean isBelowCap(SpawnGroup group) {
/*     */       int i = group.getCapacity() * this.spawningChunkCount / SpawnHelper.CHUNK_AREA;
/*     */       return (this.groupToCount.getInt(group) < i);
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Checker {
/*     */     boolean test(EntityType<?> param1EntityType, BlockPos param1BlockPos, Chunk param1Chunk);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface Runner {
/*     */     void run(MobEntity param1MobEntity, Chunk param1Chunk);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SpawnHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */