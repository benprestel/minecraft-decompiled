/*      */ package net.minecraft.world;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import com.mojang.serialization.Codec;
/*      */ import java.io.IOException;
/*      */ import java.util.Collection;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.UUID;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Predicate;
/*      */ import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.component.type.FireworkExplosionComponent;
/*      */ import net.minecraft.component.type.MapIdComponent;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonPart;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.damage.DamageSources;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.FuelRegistry;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.map.MapState;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.predicate.entity.EntityPredicates;
/*      */ import net.minecraft.recipe.BrewingRecipeRegistry;
/*      */ import net.minecraft.recipe.RecipeManager;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.scoreboard.Scoreboard;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.world.ChunkLevelType;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.StringIdentifiable;
/*      */ import net.minecraft.util.TypeFilter;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.function.LazyIterationConsumer;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.biome.source.BiomeAccess;
/*      */ import net.minecraft.world.block.ChainRestrictedNeighborUpdater;
/*      */ import net.minecraft.world.block.NeighborUpdater;
/*      */ import net.minecraft.world.block.WireOrientation;
/*      */ import net.minecraft.world.border.WorldBorder;
/*      */ import net.minecraft.world.chunk.BlockEntityTickInvoker;
/*      */ import net.minecraft.world.chunk.Chunk;
/*      */ import net.minecraft.world.chunk.ChunkStatus;
/*      */ import net.minecraft.world.chunk.WorldChunk;
/*      */ import net.minecraft.world.chunk.light.LightingProvider;
/*      */ import net.minecraft.world.dimension.DimensionType;
/*      */ import net.minecraft.world.entity.EntityLookup;
/*      */ import net.minecraft.world.entity.EntityQueriable;
/*      */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import net.minecraft.world.explosion.Explosion;
/*      */ import net.minecraft.world.explosion.ExplosionBehavior;
/*      */ import net.minecraft.world.tick.TickManager;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class World
/*      */   implements WorldAccess, EntityQueriable<Entity>, AutoCloseable, AttachmentTarget
/*      */ {
/*      */   public static final Codec<RegistryKey<World>> CODEC = RegistryKey.createCodec(RegistryKeys.WORLD);
/*      */   public static final RegistryKey<World> OVERWORLD = RegistryKey.of(RegistryKeys.WORLD, Identifier.ofVanilla("overworld"));
/*      */   public static final RegistryKey<World> NETHER = RegistryKey.of(RegistryKeys.WORLD, Identifier.ofVanilla("the_nether"));
/*      */   public static final RegistryKey<World> END = RegistryKey.of(RegistryKeys.WORLD, Identifier.ofVanilla("the_end"));
/*      */   public static final int HORIZONTAL_LIMIT = 30000000;
/*      */   public static final int MAX_UPDATE_DEPTH = 512;
/*      */   public static final int field_30967 = 32;
/*      */   public static final int field_30968 = 15;
/*      */   public static final int field_30969 = 24000;
/*      */   public static final int MAX_Y = 20000000;
/*      */   public static final int MIN_Y = -20000000;
/*      */   protected final List<BlockEntityTickInvoker> blockEntityTickers;
/*      */   protected final NeighborUpdater neighborUpdater;
/*      */   private final List<BlockEntityTickInvoker> pendingBlockEntityTickers;
/*      */   private boolean iteratingTickingBlockEntities;
/*      */   private final Thread thread;
/*      */   private final boolean debugWorld;
/*      */   private int ambientDarkness;
/*      */   protected int lcgBlockSeed;
/*      */   protected final int lcgBlockSeedIncrement = 1013904223;
/*      */   protected float lastRainGradient;
/*      */   protected float rainGradient;
/*      */   protected float lastThunderGradient;
/*      */   protected float thunderGradient;
/*      */   public final Random random;
/*      */   @Deprecated
/*      */   private final Random threadSafeRandom;
/*      */   private final RegistryEntry<DimensionType> dimensionEntry;
/*      */   protected final MutableWorldProperties properties;
/*      */   public final boolean isClient;
/*      */   private final WorldBorder border;
/*      */   private final BiomeAccess biomeAccess;
/*      */   private final RegistryKey<World> registryKey;
/*      */   private final DynamicRegistryManager registryManager;
/*      */   private final DamageSources damageSources;
/*      */   private long tickOrder;
/*      */   
/*      */   protected World(MutableWorldProperties properties, RegistryKey<World> registryRef, DynamicRegistryManager registryManager, RegistryEntry<DimensionType> dimensionEntry, boolean isClient, boolean debugWorld, long seed, int maxChainedNeighborUpdates) {
/*  135 */     this.blockEntityTickers = Lists.newArrayList(); this.pendingBlockEntityTickers = Lists.newArrayList(); this.lcgBlockSeed = Random.create().nextInt(); this.lcgBlockSeedIncrement = 1013904223; this.random = Random.create(); this.threadSafeRandom = Random.createThreadSafe(); this.properties = properties;
/*  136 */     this.dimensionEntry = dimensionEntry;
/*  137 */     DimensionType dimensionType = (DimensionType)dimensionEntry.value();
/*  138 */     this.registryKey = registryRef;
/*  139 */     this.isClient = isClient;
/*  140 */     if (dimensionType.coordinateScale() != 1.0D) {
/*  141 */       this.border = new WorldBorder(this, dimensionType)
/*      */         {
/*      */           public double getCenterX() {
/*  144 */             return super.getCenterX() / this.field_39310.coordinateScale();
/*      */           }
/*      */ 
/*      */           
/*      */           public double getCenterZ() {
/*  149 */             return super.getCenterZ() / this.field_39310.coordinateScale();
/*      */           }
/*      */         };
/*      */     } else {
/*  153 */       this.border = new WorldBorder();
/*      */     } 
/*      */     
/*  156 */     this.thread = Thread.currentThread();
/*  157 */     this.biomeAccess = new BiomeAccess(this, seed);
/*  158 */     this.debugWorld = debugWorld;
/*  159 */     this.neighborUpdater = (NeighborUpdater)new ChainRestrictedNeighborUpdater(this, maxChainedNeighborUpdates);
/*  160 */     this.registryManager = registryManager;
/*  161 */     this.damageSources = new DamageSources(registryManager);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isClient() {
/*  166 */     return this.isClient;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public MinecraftServer getServer() {
/*  172 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInBuildLimit(BlockPos pos) {
/*  190 */     return (!isOutOfHeightLimit(pos) && isValidHorizontally(pos));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isValid(BlockPos pos) {
/*  210 */     return (!isInvalidVertically(pos.getY()) && isValidHorizontally(pos));
/*      */   }
/*      */   
/*      */   private static boolean isValidHorizontally(BlockPos pos) {
/*  214 */     return (pos.getX() >= -30000000 && pos.getZ() >= -30000000 && pos.getX() < 30000000 && pos.getZ() < 30000000);
/*      */   }
/*      */   
/*      */   private static boolean isInvalidVertically(int y) {
/*  218 */     return (y < -20000000 || y >= 20000000);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public WorldChunk getWorldChunk(BlockPos pos) {
/*  225 */     return getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*      */   }
/*      */   
/*      */   public WorldChunk getChunk(int i, int j) {
/*  229 */     return (WorldChunk)getChunk(i, j, ChunkStatus.FULL);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Chunk getChunk(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) {
/*  235 */     Chunk chunk = getChunkManager().getChunk(chunkX, chunkZ, leastStatus, create);
/*  236 */     if (chunk == null && create) {
/*  237 */       throw new IllegalStateException("Should always be able to create a chunk!");
/*      */     }
/*  239 */     return chunk;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean setBlockState(BlockPos pos, BlockState state, int flags) {
/*  245 */     return setBlockState(pos, state, flags, 512);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) {
/*  250 */     if (isOutOfHeightLimit(pos))
/*  251 */       return false; 
/*  252 */     if (!this.isClient && isDebugWorld()) {
/*  253 */       return false;
/*      */     }
/*  255 */     WorldChunk worldChunk = getWorldChunk(pos);
/*  256 */     Block block = state.getBlock();
/*  257 */     BlockState blockState = worldChunk.setBlockState(pos, state, flags);
/*  258 */     if (blockState != null) {
/*      */ 
/*      */       
/*  261 */       BlockState blockState2 = getBlockState(pos);
/*  262 */       if (blockState2 == state) {
/*  263 */         if (blockState != blockState2) {
/*  264 */           scheduleBlockRerenderIfNeeded(pos, blockState, blockState2);
/*      */         }
/*      */         
/*  267 */         if ((flags & 0x2) != 0 && (!this.isClient || (flags & 0x4) == 0) && (this.isClient || (worldChunk.getLevelType() != null && worldChunk.getLevelType().isAfter(ChunkLevelType.BLOCK_TICKING))))
/*      */         {
/*      */           
/*  270 */           updateListeners(pos, blockState, state, flags);
/*      */         }
/*      */         
/*  273 */         if ((flags & 0x1) != 0) {
/*  274 */           updateNeighbors(pos, blockState.getBlock());
/*  275 */           if (!this.isClient && state.hasComparatorOutput()) {
/*  276 */             updateComparators(pos, block);
/*      */           }
/*      */         } 
/*      */         
/*  280 */         if ((flags & 0x10) == 0 && maxUpdateDepth > 0) {
/*  281 */           int i = flags & 0xFFFFFFDE;
/*  282 */           blockState.prepare(this, pos, i, maxUpdateDepth - 1);
/*  283 */           state.updateNeighbors(this, pos, i, maxUpdateDepth - 1);
/*  284 */           state.prepare(this, pos, i, maxUpdateDepth - 1);
/*      */         } 
/*      */         
/*  287 */         onBlockStateChanged(pos, blockState, blockState2);
/*      */       } 
/*      */       
/*  290 */       return true;
/*      */     } 
/*      */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBlockStateChanged(BlockPos pos, BlockState oldState, BlockState newState) {}
/*      */ 
/*      */   
/*      */   public boolean removeBlock(BlockPos pos, boolean move) {
/*  300 */     FluidState fluidState = getFluidState(pos);
/*  301 */     return setBlockState(pos, fluidState.getBlockState(), 0x3 | (move ? 64 : 0));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean breakBlock(BlockPos pos, boolean drop, @Nullable Entity breakingEntity, int maxUpdateDepth) {
/*  306 */     BlockState blockState = getBlockState(pos);
/*  307 */     if (blockState.isAir()) {
/*  308 */       return false;
/*      */     }
/*  310 */     FluidState fluidState = getFluidState(pos);
/*  311 */     if (!(blockState.getBlock() instanceof net.minecraft.block.AbstractFireBlock)) {
/*  312 */       syncWorldEvent(2001, pos, Block.getRawIdFromState(blockState));
/*      */     }
/*      */     
/*  315 */     if (drop) {
/*  316 */       BlockEntity blockEntity = blockState.hasBlockEntity() ? getBlockEntity(pos) : null;
/*  317 */       Block.dropStacks(blockState, this, pos, blockEntity, breakingEntity, ItemStack.EMPTY);
/*      */     } 
/*      */     
/*  320 */     boolean bl = setBlockState(pos, fluidState.getBlockState(), 3, maxUpdateDepth);
/*  321 */     if (bl) {
/*  322 */       emitGameEvent((RegistryEntry<GameEvent>)GameEvent.BLOCK_DESTROY, pos, GameEvent.Emitter.of(breakingEntity, blockState));
/*      */     }
/*      */     
/*  325 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addBlockBreakParticles(BlockPos pos, BlockState state) {}
/*      */ 
/*      */   
/*      */   public boolean setBlockState(BlockPos pos, BlockState state) {
/*  333 */     return setBlockState(pos, state, 3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void scheduleBlockRerenderIfNeeded(BlockPos pos, BlockState old, BlockState updated) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNeighborsAlways(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNeighborsExcept(BlockPos pos, Block sourceBlock, Direction direction, @Nullable WireOrientation orientation) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNeighbor(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, boolean notify) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void replaceWithStateForNeighborUpdate(Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) {
/*  372 */     this.neighborUpdater.replaceWithStateForNeighborUpdate(direction, neighborState, pos, neighborPos, flags, maxUpdateDepth);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getTopY(Heightmap.Type heightmap, int x, int z) {
/*      */     int i;
/*  378 */     if (x < -30000000 || z < -30000000 || x >= 30000000 || z >= 30000000)
/*      */     
/*      */     { 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  385 */       i = getSeaLevel() + 1; }
/*      */     else if (isChunkLoaded(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z))) { i = getChunk(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z)).sampleHeightmap(heightmap, x & 0xF, z & 0xF) + 1; }
/*      */     else { i = getBottomY(); }
/*  388 */      return i;
/*      */   }
/*      */ 
/*      */   
/*      */   public LightingProvider getLightingProvider() {
/*  393 */     return getChunkManager().getLightingProvider();
/*      */   }
/*      */ 
/*      */   
/*      */   public BlockState getBlockState(BlockPos pos) {
/*  398 */     if (isOutOfHeightLimit(pos)) {
/*  399 */       return Blocks.VOID_AIR.getDefaultState();
/*      */     }
/*  401 */     WorldChunk worldChunk = getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*  402 */     return worldChunk.getBlockState(pos);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public FluidState getFluidState(BlockPos pos) {
/*  408 */     if (isOutOfHeightLimit(pos)) {
/*  409 */       return Fluids.EMPTY.getDefaultState();
/*      */     }
/*  411 */     WorldChunk worldChunk = getWorldChunk(pos);
/*  412 */     return worldChunk.getFluidState(pos);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isDay() {
/*  417 */     return (!getDimension().hasFixedTime() && this.ambientDarkness < 4);
/*      */   }
/*      */   
/*      */   public boolean isNight() {
/*  421 */     return (!getDimension().hasFixedTime() && !isDay());
/*      */   }
/*      */   
/*      */   public boolean isNightAndNatural() {
/*  425 */     if (!getDimension().natural()) {
/*  426 */       return false;
/*      */     }
/*  428 */     int i = (int)(getTimeOfDay() % 24000L);
/*  429 */     return (i >= 12600 && i <= 23400);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch) {
/*  435 */     playSound(source, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, sound, category, volume, pitch);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch, long seed) {
/*  455 */     playSound(source, x, y, z, Registries.SOUND_EVENT.getEntry(sound), category, volume, pitch, seed);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category) {
/*  469 */     playSound(source, x, y, z, sound, category, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch) {
/*  479 */     playSound(source, x, y, z, sound, category, volume, pitch, this.threadSafeRandom.nextLong());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch) {
/*  485 */     playSound(source, x, y, z, sound, category, volume, pitch, this.threadSafeRandom.nextLong());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSoundFromEntity(@Nullable Entity source, Entity entity, SoundEvent sound, SoundCategory category, float volume, float pitch) {
/*  495 */     playSoundFromEntity(source, entity, Registries.SOUND_EVENT.getEntry(sound), category, volume, pitch, this.threadSafeRandom.nextLong());
/*      */   }
/*      */   
/*      */   public void playSoundAtBlockCenterClient(BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch, boolean useDistance) {
/*  499 */     playSoundClient(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, sound, category, volume, pitch, useDistance);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSoundFromEntityClient(Entity entity, SoundEvent sound, SoundCategory category, float volume, float pitch) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSoundClient(double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch, boolean useDistance) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSoundClient(SoundEvent sound, SoundCategory category, float volume, float pitch) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addParticleClient(ParticleEffect parameters, boolean force, boolean canSpawnOnMinimal, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addImportantParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addImportantParticleClient(ParticleEffect parameters, boolean force, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getSkyAngleRadians(float tickProgress) {
/*  547 */     float f = getSkyAngle(tickProgress);
/*  548 */     return f * 6.2831855F;
/*      */   }
/*      */   
/*      */   public void addBlockEntityTicker(BlockEntityTickInvoker ticker) {
/*  552 */     (this.iteratingTickingBlockEntities ? this.pendingBlockEntityTickers : this.blockEntityTickers).add(ticker);
/*      */   }
/*      */   
/*      */   protected void tickBlockEntities() {
/*  556 */     Profiler profiler = Profilers.get();
/*  557 */     profiler.push("blockEntities");
/*  558 */     this.iteratingTickingBlockEntities = true;
/*  559 */     if (!this.pendingBlockEntityTickers.isEmpty()) {
/*  560 */       this.blockEntityTickers.addAll(this.pendingBlockEntityTickers);
/*  561 */       this.pendingBlockEntityTickers.clear();
/*      */     } 
/*      */     
/*  564 */     Iterator<BlockEntityTickInvoker> iterator = this.blockEntityTickers.iterator();
/*  565 */     boolean bl = getTickManager().shouldTick();
/*      */     
/*  567 */     while (iterator.hasNext()) {
/*  568 */       BlockEntityTickInvoker blockEntityTickInvoker = iterator.next();
/*  569 */       if (blockEntityTickInvoker.isRemoved()) {
/*  570 */         iterator.remove(); continue;
/*  571 */       }  if (bl && shouldTickBlockPos(blockEntityTickInvoker.getPos())) {
/*  572 */         blockEntityTickInvoker.tick();
/*      */       }
/*      */     } 
/*      */     
/*  576 */     this.iteratingTickingBlockEntities = false;
/*  577 */     profiler.pop();
/*      */   }
/*      */   
/*      */   public <T extends Entity> void tickEntity(Consumer<T> tickConsumer, T entity) {
/*      */     try {
/*  582 */       tickConsumer.accept(entity);
/*  583 */     } catch (Throwable throwable) {
/*  584 */       CrashReport crashReport = CrashReport.create(throwable, "Ticking entity");
/*  585 */       CrashReportSection crashReportSection = crashReport.addElement("Entity being ticked");
/*  586 */       entity.populateCrashReport(crashReportSection);
/*  587 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean shouldUpdatePostDeath(Entity entity) {
/*  592 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldTickBlocksInChunk(long chunkPos) {
/*  599 */     return true;
/*      */   }
/*      */   
/*      */   public boolean shouldTickBlockPos(BlockPos pos) {
/*  603 */     return shouldTickBlocksInChunk(ChunkPos.toLong(pos));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createExplosion(@Nullable Entity entity, double x, double y, double z, float power, ExplosionSourceType explosionSourceType) {
/*  612 */     createExplosion(entity, Explosion.createDamageSource(this, entity), (ExplosionBehavior)null, x, y, z, power, false, explosionSourceType, (ParticleEffect)ParticleTypes.EXPLOSION, (ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EXPLODE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createExplosion(@Nullable Entity entity, double x, double y, double z, float power, boolean createFire, ExplosionSourceType explosionSourceType) {
/*  636 */     createExplosion(entity, Explosion.createDamageSource(this, entity), (ExplosionBehavior)null, x, y, z, power, createFire, explosionSourceType, (ParticleEffect)ParticleTypes.EXPLOSION, (ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EXPLODE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createExplosion(@Nullable Entity entity, @Nullable DamageSource damageSource, @Nullable ExplosionBehavior behavior, Vec3d pos, float power, boolean createFire, ExplosionSourceType explosionSourceType) {
/*  666 */     createExplosion(entity, damageSource, behavior, pos.getX(), pos.getY(), pos.getZ(), power, createFire, explosionSourceType, (ParticleEffect)ParticleTypes.EXPLOSION, (ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EXPLODE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createExplosion(@Nullable Entity entity, @Nullable DamageSource damageSource, @Nullable ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, ExplosionSourceType explosionSourceType) {
/*  693 */     createExplosion(entity, damageSource, behavior, x, y, z, power, createFire, explosionSourceType, (ParticleEffect)ParticleTypes.EXPLOSION, (ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EXPLODE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public BlockEntity getBlockEntity(BlockPos pos) {
/*  738 */     if (isOutOfHeightLimit(pos)) {
/*  739 */       return null;
/*      */     }
/*  741 */     return (!this.isClient && Thread.currentThread() != this.thread) ? null : getWorldChunk(pos).getBlockEntity(pos, WorldChunk.CreationType.IMMEDIATE);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addBlockEntity(BlockEntity blockEntity) {
/*  746 */     BlockPos blockPos = blockEntity.getPos();
/*  747 */     if (isOutOfHeightLimit(blockPos))
/*  748 */       return;  getWorldChunk(blockPos).addBlockEntity(blockEntity);
/*      */   }
/*      */ 
/*      */   
/*      */   public void removeBlockEntity(BlockPos pos) {
/*  753 */     if (isOutOfHeightLimit(pos))
/*  754 */       return;  getWorldChunk(pos).removeBlockEntity(pos);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isPosLoaded(BlockPos pos) {
/*  759 */     if (isOutOfHeightLimit(pos))
/*  760 */       return false; 
/*  761 */     return getChunkManager().isChunkLoaded(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*      */   }
/*      */   
/*      */   public boolean isDirectionSolid(BlockPos pos, Entity entity, Direction direction) {
/*  765 */     if (isOutOfHeightLimit(pos)) {
/*  766 */       return false;
/*      */     }
/*  768 */     Chunk chunk = getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()), ChunkStatus.FULL, false);
/*  769 */     return (chunk == null) ? false : chunk.getBlockState(pos).isSolidSurface(this, pos, entity, direction);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isTopSolid(BlockPos pos, Entity entity) {
/*  774 */     return isDirectionSolid(pos, entity, Direction.UP);
/*      */   }
/*      */   
/*      */   public void calculateAmbientDarkness() {
/*  778 */     double d = 1.0D - (getRainGradient(1.0F) * 5.0F) / 16.0D;
/*  779 */     double e = 1.0D - (getThunderGradient(1.0F) * 5.0F) / 16.0D;
/*  780 */     double f = 0.5D + 2.0D * MathHelper.clamp(MathHelper.cos(getSkyAngle(1.0F) * 6.2831855F), -0.25D, 0.25D);
/*  781 */     this.ambientDarkness = (int)((1.0D - f * d * e) * 11.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMobSpawnOptions(boolean spawnMonsters) {
/*  788 */     getChunkManager().setMobSpawnOptions(spawnMonsters);
/*      */   }
/*      */   
/*      */   public BlockPos getSpawnPos() {
/*  792 */     BlockPos blockPos = this.properties.getSpawnPos();
/*  793 */     if (!getWorldBorder().contains(blockPos)) {
/*  794 */       blockPos = getTopPosition(Heightmap.Type.MOTION_BLOCKING, BlockPos.ofFloored(getWorldBorder().getCenterX(), 0.0D, getWorldBorder().getCenterZ()));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  799 */     return blockPos;
/*      */   }
/*      */   
/*      */   public float getSpawnAngle() {
/*  803 */     return this.properties.getSpawnAngle();
/*      */   }
/*      */   
/*      */   protected void initWeatherGradients() {
/*  807 */     if (this.properties.isRaining()) {
/*  808 */       this.rainGradient = 1.0F;
/*  809 */       if (this.properties.isThundering()) {
/*  810 */         this.thunderGradient = 1.0F;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void close() throws IOException {
/*  816 */     getChunkManager().close();
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public BlockView getChunkAsView(int chunkX, int chunkZ) {
/*  822 */     return (BlockView)getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Entity> getOtherEntities(@Nullable Entity except, Box box, Predicate<? super Entity> predicate) {
/*  827 */     Profilers.get().visit("getEntities");
/*  828 */     List<Entity> list = Lists.newArrayList();
/*  829 */     getEntityLookup().forEachIntersects(box, entity -> {
/*      */           if (entity != entity2 && predicate.test(entity)) {
/*      */             list.add(entity);
/*      */           }
/*      */         });
/*      */     
/*  835 */     for (EnderDragonPart enderDragonPart : getEnderDragonParts()) {
/*  836 */       if (enderDragonPart != except && enderDragonPart.owner != except && predicate.test(enderDragonPart) && box.intersects(enderDragonPart.getBoundingBox())) {
/*  837 */         list.add(enderDragonPart);
/*      */       }
/*      */     } 
/*      */     
/*  841 */     return list;
/*      */   }
/*      */ 
/*      */   
/*      */   public <T extends Entity> List<T> getEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate) {
/*  846 */     List<T> list = Lists.newArrayList();
/*  847 */     collectEntitiesByType(filter, box, predicate, list);
/*  848 */     return list;
/*      */   }
/*      */   
/*      */   public <T extends Entity> void collectEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate, List<? super T> result) {
/*  852 */     collectEntitiesByType(filter, box, predicate, result, 2147483647);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends Entity> void collectEntitiesByType(TypeFilter<Entity, T> filter, Box box, Predicate<? super T> predicate, List<? super T> result, int limit) {
/*  862 */     Profilers.get().visit("getEntities");
/*  863 */     getEntityLookup().forEachIntersects(filter, box, entity -> {
/*      */           if (predicate.test(entity)) {
/*      */             list.add(entity);
/*      */             if (list.size() >= i) {
/*      */               return LazyIterationConsumer.NextIteration.ABORT;
/*      */             }
/*      */           } 
/*      */           if (entity instanceof EnderDragonEntity) {
/*      */             EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
/*      */             for (EnderDragonPart enderDragonPart : enderDragonEntity.getBodyParts()) {
/*      */               Entity entity1 = (Entity)typeFilter.downcast(enderDragonPart);
/*      */               if (entity1 != null && predicate.test(entity1)) {
/*      */                 list.add(entity1);
/*      */                 if (list.size() >= i) {
/*      */                   return LazyIterationConsumer.NextIteration.ABORT;
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */           return LazyIterationConsumer.NextIteration.CONTINUE;
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   public List<Entity> getCrammedEntities(Entity entity, Box box) {
/*  888 */     return getOtherEntities(entity, box, EntityPredicates.canBePushedBy(entity));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity getEntity(UUID uUID) {
/*  904 */     return (Entity)getEntityLookup().get(uUID);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void markDirty(BlockPos pos) {
/*  910 */     if (isChunkLoaded(pos)) {
/*  911 */       getWorldChunk(pos).markNeedsSaving();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void loadBlockEntity(BlockEntity blockEntity) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getTime() {
/*  926 */     return this.properties.getTime();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getTimeOfDay() {
/*  942 */     return this.properties.getTimeOfDay();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canEntityModifyAt(Entity entity, BlockPos pos) {
/*  955 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendEntityStatus(Entity entity, byte status) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendEntityDamage(Entity entity, DamageSource damageSource) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public void addSyncedBlockEvent(BlockPos pos, Block block, int type, int data) {
/*  970 */     getBlockState(pos).onSyncedBlockEvent(this, pos, type, data);
/*      */   }
/*      */ 
/*      */   
/*      */   public WorldProperties getLevelProperties() {
/*  975 */     return this.properties;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getThunderGradient(float tickProgress) {
/*  981 */     return MathHelper.lerp(tickProgress, this.lastThunderGradient, this.thunderGradient) * getRainGradient(tickProgress);
/*      */   }
/*      */   
/*      */   public void setThunderGradient(float thunderGradient) {
/*  985 */     float f = MathHelper.clamp(thunderGradient, 0.0F, 1.0F);
/*  986 */     this.lastThunderGradient = f;
/*  987 */     this.thunderGradient = f;
/*      */   }
/*      */   
/*      */   public float getRainGradient(float tickProgress) {
/*  991 */     return MathHelper.lerp(tickProgress, this.lastRainGradient, this.rainGradient);
/*      */   }
/*      */   
/*      */   public void setRainGradient(float rainGradient) {
/*  995 */     float f = MathHelper.clamp(rainGradient, 0.0F, 1.0F);
/*  996 */     this.lastRainGradient = f;
/*  997 */     this.rainGradient = f;
/*      */   }
/*      */   
/*      */   private boolean canHaveWeather() {
/* 1001 */     return (getDimension().hasSkyLight() && !getDimension().hasCeiling());
/*      */   }
/*      */   
/*      */   public boolean isThundering() {
/* 1005 */     return (canHaveWeather() && getThunderGradient(1.0F) > 0.9D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRaining() {
/* 1014 */     return (canHaveWeather() && getRainGradient(1.0F) > 0.2D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasRain(BlockPos pos) {
/* 1026 */     return (getPrecipitation(pos) == Biome.Precipitation.RAIN);
/*      */   }
/*      */   
/*      */   public Biome.Precipitation getPrecipitation(BlockPos pos) {
/* 1030 */     if (!isRaining())
/* 1031 */       return Biome.Precipitation.NONE; 
/* 1032 */     if (!isSkyVisible(pos))
/* 1033 */       return Biome.Precipitation.NONE; 
/* 1034 */     if (getTopPosition(Heightmap.Type.MOTION_BLOCKING, pos).getY() > pos.getY()) {
/* 1035 */       return Biome.Precipitation.NONE;
/*      */     }
/* 1037 */     Biome biome = (Biome)getBiome(pos).value();
/* 1038 */     return biome.getPrecipitation(pos, getSeaLevel());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void syncGlobalEvent(int eventId, BlockPos pos, int data) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public CrashReportSection addDetailsToCrashReport(CrashReport report) {
/* 1049 */     CrashReportSection crashReportSection = report.addElement("Affected level", 1);
/* 1050 */     crashReportSection.add("All players", () -> {
/*      */           List<? extends PlayerEntity> list = getPlayers();
/*      */           return "" + list.size() + " total; " + list.size();
/*      */         });
/* 1054 */     Objects.requireNonNull(getChunkManager()); crashReportSection.add("Chunk stats", getChunkManager()::getDebugString);
/* 1055 */     crashReportSection.add("Level dimension", () -> getRegistryKey().getValue().toString());
/*      */     
/*      */     try {
/* 1058 */       this.properties.populateCrashReport(crashReportSection, this);
/* 1059 */     } catch (Throwable throwable) {
/* 1060 */       crashReportSection.add("Level Data Unobtainable", throwable);
/*      */     } 
/*      */     
/* 1063 */     return crashReportSection;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addFireworkParticle(double x, double y, double z, double velocityX, double velocityY, double velocityZ, List<FireworkExplosionComponent> explosions) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateComparators(BlockPos pos, Block block) {
/* 1076 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 1077 */       BlockPos blockPos = pos.offset(direction);
/* 1078 */       if (isChunkLoaded(blockPos)) {
/* 1079 */         BlockState blockState = getBlockState(blockPos);
/* 1080 */         if (blockState.isOf(Blocks.COMPARATOR)) {
/* 1081 */           updateNeighbor(blockState, blockPos, block, (WireOrientation)null, false); continue;
/* 1082 */         }  if (blockState.isSolidBlock(this, blockPos)) {
/* 1083 */           blockPos = blockPos.offset(direction);
/* 1084 */           blockState = getBlockState(blockPos);
/* 1085 */           if (blockState.isOf(Blocks.COMPARATOR)) {
/* 1086 */             updateNeighbor(blockState, blockPos, block, (WireOrientation)null, false);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public LocalDifficulty getLocalDifficulty(BlockPos pos) {
/* 1095 */     long l = 0L;
/* 1096 */     float f = 0.0F;
/* 1097 */     if (isChunkLoaded(pos)) {
/* 1098 */       f = getMoonSize();
/* 1099 */       l = getWorldChunk(pos).getInhabitedTime();
/*      */     } 
/*      */     
/* 1102 */     return new LocalDifficulty(getDifficulty(), getTimeOfDay(), l, f);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getAmbientDarkness() {
/* 1107 */     return this.ambientDarkness;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLightningTicksLeft(int lightningTicksLeft) {}
/*      */ 
/*      */   
/*      */   public WorldBorder getWorldBorder() {
/* 1115 */     return this.border;
/*      */   }
/*      */   
/*      */   public void sendPacket(Packet<?> packet) {
/* 1119 */     throw new UnsupportedOperationException("Can't send packets to server unless you're on the client.");
/*      */   }
/*      */ 
/*      */   
/*      */   public DimensionType getDimension() {
/* 1124 */     return (DimensionType)this.dimensionEntry.value();
/*      */   }
/*      */   
/*      */   public RegistryEntry<DimensionType> getDimensionEntry() {
/* 1128 */     return this.dimensionEntry;
/*      */   }
/*      */   
/*      */   public RegistryKey<World> getRegistryKey() {
/* 1132 */     return this.registryKey;
/*      */   }
/*      */ 
/*      */   
/*      */   public Random getRandom() {
/* 1137 */     return this.random;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean testBlockState(BlockPos pos, Predicate<BlockState> state) {
/* 1142 */     return state.test(getBlockState(pos));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean testFluidState(BlockPos pos, Predicate<FluidState> state) {
/* 1147 */     return state.test(getFluidState(pos));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BlockPos getRandomPosInChunk(int x, int y, int z, int i) {
/* 1153 */     this.lcgBlockSeed = this.lcgBlockSeed * 3 + 1013904223;
/* 1154 */     int j = this.lcgBlockSeed >> 2;
/* 1155 */     return new BlockPos(x + (j & 0xF), y + (j >> 16 & i), z + (j >> 8 & 0xF));
/*      */   }
/*      */   
/*      */   public boolean isSavingDisabled() {
/* 1159 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public BiomeAccess getBiomeAccess() {
/* 1164 */     return this.biomeAccess;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean isDebugWorld() {
/* 1177 */     return this.debugWorld;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public long getTickOrder() {
/* 1184 */     return this.tickOrder++;
/*      */   }
/*      */ 
/*      */   
/*      */   public DynamicRegistryManager getRegistryManager() {
/* 1189 */     return this.registryManager;
/*      */   }
/*      */   
/*      */   public DamageSources getDamageSources() {
/* 1193 */     return this.damageSources;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public enum ExplosionSourceType
/*      */     implements StringIdentifiable
/*      */   {
/*      */     NONE("none"),
/*      */     BLOCK("block"),
/*      */     MOB("mob"),
/*      */     TNT("tnt"),
/*      */     TRIGGER("trigger");
/*      */ 
/*      */     
/*      */     public static final Codec<ExplosionSourceType> CODEC = (Codec<ExplosionSourceType>)StringIdentifiable.createCodec(ExplosionSourceType::values);
/*      */ 
/*      */     
/*      */     private final String id;
/*      */ 
/*      */     
/*      */     ExplosionSourceType(String id) {
/* 1215 */       this.id = id;
/*      */     }
/*      */     static {
/*      */     
/*      */     }
/* 1220 */     public String asString() { return this.id; } } public int getBlockColor(BlockPos pos) { return 0; }
/*      */ 
/*      */   
/*      */   public abstract void updateListeners(BlockPos paramBlockPos, BlockState paramBlockState1, BlockState paramBlockState2, int paramInt);
/*      */   
/*      */   public abstract void playSound(@Nullable Entity paramEntity, double paramDouble1, double paramDouble2, double paramDouble3, RegistryEntry<SoundEvent> paramRegistryEntry, SoundCategory paramSoundCategory, float paramFloat1, float paramFloat2, long paramLong);
/*      */   
/*      */   public abstract void playSoundFromEntity(@Nullable Entity paramEntity1, Entity paramEntity2, RegistryEntry<SoundEvent> paramRegistryEntry, SoundCategory paramSoundCategory, float paramFloat1, float paramFloat2, long paramLong);
/*      */   
/*      */   public abstract void createExplosion(@Nullable Entity paramEntity, @Nullable DamageSource paramDamageSource, @Nullable ExplosionBehavior paramExplosionBehavior, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat, boolean paramBoolean, ExplosionSourceType paramExplosionSourceType, ParticleEffect paramParticleEffect1, ParticleEffect paramParticleEffect2, RegistryEntry<SoundEvent> paramRegistryEntry);
/*      */   
/*      */   public abstract String asString();
/*      */   
/*      */   @Nullable
/*      */   public abstract Entity getEntityById(int paramInt);
/*      */   
/*      */   public abstract Collection<EnderDragonPart> getEnderDragonParts();
/*      */   
/*      */   public abstract TickManager getTickManager();
/*      */   
/*      */   @Nullable
/*      */   public abstract MapState getMapState(MapIdComponent paramMapIdComponent);
/*      */   
/*      */   public abstract void setBlockBreakingInfo(int paramInt1, BlockPos paramBlockPos, int paramInt2);
/*      */   
/*      */   public abstract Scoreboard getScoreboard();
/*      */   
/*      */   public abstract RecipeManager getRecipeManager();
/*      */   
/*      */   protected abstract EntityLookup<Entity> getEntityLookup();
/*      */   
/*      */   public abstract BrewingRecipeRegistry getBrewingRecipeRegistry();
/*      */   
/*      */   public abstract FuelRegistry getFuelRegistry();
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\World.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */