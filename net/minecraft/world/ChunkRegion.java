/*     */ package net.minecraft.world;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockEntityProvider;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.BoundedRegionArray;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.chunk.AbstractChunkHolder;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkGenerationStep;
/*     */ import net.minecraft.world.chunk.ChunkManager;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.chunk.ChunkType;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.BasicTickScheduler;
/*     */ import net.minecraft.world.tick.MultiTickScheduler;
/*     */ import net.minecraft.world.tick.QueryableTickScheduler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChunkRegion implements StructureWorldAccess {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final BoundedRegionArray<AbstractChunkHolder> chunks;
/*     */   private final Chunk centerPos;
/*     */   private final ServerWorld world;
/*     */   private final long seed;
/*     */   private final WorldProperties levelProperties;
/*     */   private final Random random;
/*     */   
/*     */   public ChunkRegion(ServerWorld world, BoundedRegionArray<AbstractChunkHolder> chunks, ChunkGenerationStep generationStep, Chunk centerPos) {
/*  70 */     this.blockTickScheduler = new MultiTickScheduler(pos -> getChunk(pos).getBlockTickScheduler());
/*  71 */     this.fluidTickScheduler = new MultiTickScheduler(pos -> getChunk(pos).getFluidTickScheduler()); this.tickOrder = new AtomicLong();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     this.generationStep = generationStep;
/*  81 */     this.chunks = chunks;
/*  82 */     this.centerPos = centerPos;
/*  83 */     this.world = world;
/*  84 */     this.seed = world.getSeed();
/*  85 */     this.levelProperties = world.getLevelProperties();
/*  86 */     this.random = world.getChunkManager().getNoiseConfig().getOrCreateRandomDeriver(WORLDGEN_REGION_RANDOM_ID).split(this.centerPos.getPos().getStartPos());
/*  87 */     this.dimension = world.getDimension();
/*  88 */     this.biomeAccess = new BiomeAccess(this, BiomeAccess.hashSeed(this.seed));
/*     */   } private final DimensionType dimension; private final MultiTickScheduler<Block> blockTickScheduler; private final MultiTickScheduler<Fluid> fluidTickScheduler; private final BiomeAccess biomeAccess; private final ChunkGenerationStep generationStep; @Nullable
/*     */   private Supplier<String> currentlyGeneratingStructureName; private final AtomicLong tickOrder; private static final Identifier WORLDGEN_REGION_RANDOM_ID = Identifier.ofVanilla("worldgen_region_random");
/*     */   public boolean needsBlending(ChunkPos chunkPos, int checkRadius) {
/*  92 */     return (this.world.getChunkManager()).chunkLoadingManager.needsBlending(chunkPos, checkRadius);
/*     */   }
/*     */   
/*     */   public ChunkPos getCenterPos() {
/*  96 */     return this.centerPos.getPos();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrentlyGeneratingStructureName(@Nullable Supplier<String> structureName) {
/* 101 */     this.currentlyGeneratingStructureName = structureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public Chunk getChunk(int chunkX, int chunkZ) {
/* 106 */     return getChunk(chunkX, chunkZ, ChunkStatus.EMPTY);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Chunk getChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) {
/*     */     AbstractChunkHolder abstractChunkHolder;
/* 112 */     int i = this.centerPos.getPos().getChebyshevDistance(chunkX, chunkZ);
/* 113 */     ChunkStatus chunkStatus = (i >= this.generationStep.directDependencies().size()) ? null : this.generationStep.directDependencies().get(i);
/*     */     
/* 115 */     if (chunkStatus != null) {
/* 116 */       abstractChunkHolder = (AbstractChunkHolder)this.chunks.get(chunkX, chunkZ);
/* 117 */       if (leastStatus.isAtMost(chunkStatus)) {
/* 118 */         Chunk chunk = abstractChunkHolder.getUncheckedOrNull(chunkStatus);
/* 119 */         if (chunk != null) {
/* 120 */           return chunk;
/*     */         }
/*     */       } 
/*     */     } else {
/* 124 */       abstractChunkHolder = null;
/*     */     } 
/*     */ 
/*     */     
/* 128 */     CrashReport crashReport = CrashReport.create(new IllegalStateException("Requested chunk unavailable during world generation"), "Exception generating new chunk");
/*     */     
/* 130 */     CrashReportSection crashReportSection = crashReport.addElement("Chunk request details");
/* 131 */     crashReportSection.add("Requested chunk", String.format(Locale.ROOT, "%d, %d", new Object[] { Integer.valueOf(chunkX), Integer.valueOf(chunkZ) }));
/* 132 */     crashReportSection.add("Generating status", () -> this.generationStep.targetStatus().getId());
/* 133 */     Objects.requireNonNull(leastStatus); crashReportSection.add("Requested status", leastStatus::getId);
/*     */     
/* 135 */     crashReportSection.add("Actual status", () -> (abstractChunkHolder == null) ? "[out of cache bounds]" : abstractChunkHolder.getActualStatus().getId());
/*     */     
/* 137 */     crashReportSection.add("Maximum allowed status", () -> (chunkStatus == null) ? "null" : chunkStatus.getId());
/* 138 */     Objects.requireNonNull(this.generationStep.directDependencies()); crashReportSection.add("Dependencies", this.generationStep.directDependencies()::toString);
/* 139 */     crashReportSection.add("Requested distance", Integer.valueOf(i));
/* 140 */     Objects.requireNonNull(this.centerPos.getPos()); crashReportSection.add("Generating chunk", this.centerPos.getPos()::toString);
/* 141 */     throw new CrashException(crashReport);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isChunkLoaded(int chunkX, int chunkZ) {
/* 146 */     int i = this.centerPos.getPos().getChebyshevDistance(chunkX, chunkZ);
/* 147 */     return (i < this.generationStep.directDependencies().size());
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/* 152 */     return getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ())).getBlockState(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public FluidState getFluidState(BlockPos pos) {
/* 157 */     return getChunk(pos).getFluidState(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, Predicate<Entity> targetPredicate) {
/* 163 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAmbientDarkness() {
/* 168 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public BiomeAccess getBiomeAccess() {
/* 173 */     return this.biomeAccess;
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) {
/* 178 */     return this.world.getGeneratorStoredBiome(biomeX, biomeY, biomeZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightness(Direction direction, boolean shaded) {
/* 183 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public LightingProvider getLightingProvider() {
/* 188 */     return this.world.getLightingProvider();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean breakBlock(BlockPos pos, boolean drop, @Nullable Entity breakingEntity, int maxUpdateDepth) {
/* 193 */     BlockState blockState = getBlockState(pos);
/* 194 */     if (blockState.isAir()) {
/* 195 */       return false;
/*     */     }
/* 197 */     if (drop) {
/* 198 */       BlockEntity blockEntity = blockState.hasBlockEntity() ? getBlockEntity(pos) : null;
/* 199 */       Block.dropStacks(blockState, (World)this.world, pos, blockEntity, breakingEntity, ItemStack.EMPTY);
/*     */     } 
/*     */     
/* 202 */     return setBlockState(pos, Blocks.AIR.getDefaultState(), 3, maxUpdateDepth);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos) {
/* 209 */     Chunk chunk = getChunk(pos);
/* 210 */     BlockEntity blockEntity = chunk.getBlockEntity(pos);
/* 211 */     if (blockEntity != null) {
/* 212 */       return blockEntity;
/*     */     }
/* 214 */     NbtCompound nbtCompound = chunk.getBlockEntityNbt(pos);
/* 215 */     BlockState blockState = chunk.getBlockState(pos);
/* 216 */     if (nbtCompound != null) {
/* 217 */       if ("DUMMY".equals(nbtCompound.getString("id", ""))) {
/* 218 */         if (!blockState.hasBlockEntity()) {
/* 219 */           return null;
/*     */         }
/*     */         
/* 222 */         blockEntity = ((BlockEntityProvider)blockState.getBlock()).createBlockEntity(pos, blockState);
/*     */       } else {
/* 224 */         blockEntity = BlockEntity.createFromNbt(pos, blockState, nbtCompound, (RegistryWrapper.WrapperLookup)this.world.getRegistryManager());
/*     */       } 
/*     */       
/* 227 */       if (blockEntity != null) {
/* 228 */         chunk.setBlockEntity(blockEntity);
/* 229 */         return blockEntity;
/*     */       } 
/*     */     } 
/*     */     
/* 233 */     if (blockState.hasBlockEntity()) {
/* 234 */       LOGGER.warn("Tried to access a block entity before it was created. {}", pos);
/*     */     }
/*     */     
/* 237 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValidForSetBlock(BlockPos pos)
/*     */   {
/* 243 */     int i = ChunkSectionPos.getSectionCoord(pos.getX());
/* 244 */     int j = ChunkSectionPos.getSectionCoord(pos.getZ());
/* 245 */     ChunkPos chunkPos = getCenterPos();
/* 246 */     int k = Math.abs(chunkPos.x - i);
/* 247 */     int l = Math.abs(chunkPos.z - j);
/* 248 */     if (k > this.generationStep.blockStateWriteRadius() || l > this.generationStep.blockStateWriteRadius()) {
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
/* 260 */       Util.logErrorOrPause("Detected setBlock in a far chunk [" + i + ", " + j + "], pos: " + String.valueOf(pos) + ", status: " + String.valueOf(this.generationStep.targetStatus()) + ((this.currentlyGeneratingStructureName == null) ? "" : (", currently generating: " + (String)this.currentlyGeneratingStructureName.get())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 269 */       return false;
/*     */     }  if (this.centerPos.hasBelowZeroRetrogen()) {
/*     */       HeightLimitView heightLimitView = this.centerPos.getHeightLimitView();
/*     */       if (heightLimitView.isOutOfHeightLimit(pos.getY()))
/*     */         return false; 
/*     */     } 
/* 275 */     return true; } public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) { if (!isValidForSetBlock(pos)) {
/* 276 */       return false;
/*     */     }
/* 278 */     Chunk chunk = getChunk(pos);
/* 279 */     BlockState blockState = chunk.setBlockState(pos, state, flags);
/* 280 */     if (blockState != null) {
/* 281 */       this.world.onBlockStateChanged(pos, blockState, state);
/*     */     }
/*     */     
/* 284 */     if (state.hasBlockEntity()) {
/* 285 */       if (chunk.getStatus().getChunkType() == ChunkType.LEVELCHUNK) {
/* 286 */         BlockEntity blockEntity = ((BlockEntityProvider)state.getBlock()).createBlockEntity(pos, state);
/* 287 */         if (blockEntity != null) {
/* 288 */           chunk.setBlockEntity(blockEntity);
/*     */         } else {
/* 290 */           chunk.removeBlockEntity(pos);
/*     */         } 
/*     */       } else {
/* 293 */         NbtCompound nbtCompound = new NbtCompound();
/* 294 */         nbtCompound.putInt("x", pos.getX());
/* 295 */         nbtCompound.putInt("y", pos.getY());
/* 296 */         nbtCompound.putInt("z", pos.getZ());
/* 297 */         nbtCompound.putString("id", "DUMMY");
/* 298 */         chunk.addPendingBlockEntityNbt(nbtCompound);
/*     */       } 
/* 300 */     } else if (blockState != null && blockState.hasBlockEntity()) {
/* 301 */       chunk.removeBlockEntity(pos);
/*     */     } 
/*     */     
/* 304 */     if (state.shouldPostProcess(this, pos) && (flags & 0x10) == 0) {
/* 305 */       markBlockForPostProcessing(pos);
/*     */     }
/*     */     
/* 308 */     return true; }
/*     */ 
/*     */ 
/*     */   
/*     */   private void markBlockForPostProcessing(BlockPos pos) {
/* 313 */     getChunk(pos).markBlockForPostProcessing(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean spawnEntity(Entity entity) {
/* 318 */     int i = ChunkSectionPos.getSectionCoord(entity.getBlockX());
/* 319 */     int j = ChunkSectionPos.getSectionCoord(entity.getBlockZ());
/* 320 */     getChunk(i, j).addEntity(entity);
/* 321 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeBlock(BlockPos pos, boolean move) {
/* 326 */     return setBlockState(pos, Blocks.AIR.getDefaultState(), 3);
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldBorder getWorldBorder() {
/* 331 */     return this.world.getWorldBorder();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isClient() {
/* 336 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public ServerWorld toServerWorld() {
/* 342 */     return this.world;
/*     */   }
/*     */ 
/*     */   
/*     */   public DynamicRegistryManager getRegistryManager() {
/* 347 */     return this.world.getRegistryManager();
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet getEnabledFeatures() {
/* 352 */     return this.world.getEnabledFeatures();
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldProperties getLevelProperties() {
/* 357 */     return this.levelProperties;
/*     */   }
/*     */ 
/*     */   
/*     */   public LocalDifficulty getLocalDifficulty(BlockPos pos) {
/* 362 */     if (!isChunkLoaded(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()))) {
/* 363 */       throw new RuntimeException("We are asking a region for a chunk out of bound");
/*     */     }
/* 365 */     return new LocalDifficulty(this.world.getDifficulty(), this.world.getTimeOfDay(), 0L, this.world.getMoonSize());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public MinecraftServer getServer() {
/* 372 */     return this.world.getServer();
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkManager getChunkManager() {
/* 377 */     return (ChunkManager)this.world.getChunkManager();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSeed() {
/* 382 */     return this.seed;
/*     */   }
/*     */ 
/*     */   
/*     */   public QueryableTickScheduler<Block> getBlockTickScheduler() {
/* 387 */     return (QueryableTickScheduler<Block>)this.blockTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public QueryableTickScheduler<Fluid> getFluidTickScheduler() {
/* 392 */     return (QueryableTickScheduler<Fluid>)this.fluidTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSeaLevel() {
/* 397 */     return this.world.getSeaLevel();
/*     */   }
/*     */ 
/*     */   
/*     */   public Random getRandom() {
/* 402 */     return this.random;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTopY(Heightmap.Type heightmap, int x, int z) {
/* 407 */     return getChunk(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z)).sampleHeightmap(heightmap, x & 0xF, z & 0xF) + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void playSound(@Nullable Entity source, BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void syncWorldEvent(@Nullable Entity source, int eventId, BlockPos pos, int data) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) {}
/*     */ 
/*     */   
/*     */   public DimensionType getDimension() {
/* 428 */     return this.dimension;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean testBlockState(BlockPos pos, Predicate<BlockState> state) {
/* 433 */     return state.test(getBlockState(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean testFluidState(BlockPos pos, Predicate<FluidState> state) {
/* 438 */     return state.test(getFluidState(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends Entity> List<T> getEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate) {
/* 443 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Entity> getOtherEntities(@Nullable Entity except, Box box, @Nullable Predicate<? super Entity> predicate) {
/* 448 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<PlayerEntity> getPlayers() {
/* 453 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getBottomY() {
/* 458 */     return this.world.getBottomY();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 463 */     return this.world.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getTickOrder() {
/* 468 */     return this.tickOrder.getAndIncrement();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\ChunkRegion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */