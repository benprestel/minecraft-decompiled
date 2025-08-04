/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortListIterator;
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockEntityProvider;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkData;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ChunkLevelType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.chunk.light.ChunkLightProvider;
/*     */ import net.minecraft.world.event.listener.GameEventDispatcher;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import net.minecraft.world.event.listener.SimpleGameEventDispatcher;
/*     */ import net.minecraft.world.gen.chunk.BlendingData;
/*     */ import net.minecraft.world.gen.chunk.DebugChunkGenerator;
/*     */ import net.minecraft.world.tick.BasicTickScheduler;
/*     */ import net.minecraft.world.tick.ChunkTickScheduler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class WorldChunk
/*     */   extends Chunk
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   private static final BlockEntityTickInvoker EMPTY_BLOCK_ENTITY_TICKER = new BlockEntityTickInvoker() {
/*     */       public void tick() {}
/*     */       
/*     */       public boolean isRemoved() {
/*  67 */         return true;
/*     */       }
/*     */ 
/*     */       
/*     */       public BlockPos getPos() {
/*  72 */         return BlockPos.ORIGIN;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getName() {
/*  77 */         return "<null>";
/*     */       }
/*     */     };
/*     */   private final Map<BlockPos, WrappedBlockEntityTickInvoker> blockEntityTickers;
/*     */   private boolean loadedToWorld;
/*     */   final World world;
/*     */   @Nullable
/*     */   private Supplier<ChunkLevelType> levelTypeProvider;
/*     */   @Nullable
/*     */   private EntityLoader entityLoader;
/*     */   private final Int2ObjectMap<GameEventDispatcher> gameEventDispatchers;
/*     */   private final ChunkTickScheduler<Block> blockTickScheduler;
/*     */   private final ChunkTickScheduler<Fluid> fluidTickScheduler;
/*     */   private UnsavedListener unsavedListener;
/*     */   
/*     */   public WorldChunk(World world, ChunkPos pos) {
/*  93 */     this(world, pos, UpgradeData.NO_UPGRADE_DATA, new ChunkTickScheduler(), new ChunkTickScheduler(), 0L, (ChunkSection[])null, (EntityLoader)null, (BlendingData)null);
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
/*     */   public WorldChunk(World world, ChunkPos pos, UpgradeData upgradeData, ChunkTickScheduler<Block> blockTickScheduler, ChunkTickScheduler<Fluid> fluidTickScheduler, long inhabitedTime, @Nullable ChunkSection[] sectionArrayInitializer, @Nullable EntityLoader entityLoader, @Nullable BlendingData blendingData) {
/* 107 */     super(pos, upgradeData, (HeightLimitView)world, world.getRegistryManager().getOrThrow(RegistryKeys.BIOME), inhabitedTime, sectionArrayInitializer, blendingData); this.blockEntityTickers = Maps.newHashMap(); this.unsavedListener = (pos -> { 
/* 108 */       }); this.world = world;
/* 109 */     this.gameEventDispatchers = (Int2ObjectMap<GameEventDispatcher>)new Int2ObjectOpenHashMap();
/*     */     
/* 111 */     for (Heightmap.Type type : Heightmap.Type.values()) {
/* 112 */       if (ChunkStatus.FULL.getHeightmapTypes().contains(type)) {
/* 113 */         this.heightmaps.put(type, new Heightmap(this, type));
/*     */       }
/*     */     } 
/*     */     
/* 117 */     this.entityLoader = entityLoader;
/* 118 */     this.blockTickScheduler = blockTickScheduler;
/* 119 */     this.fluidTickScheduler = fluidTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldChunk(ServerWorld world, ProtoChunk protoChunk, @Nullable EntityLoader entityLoader) {
/* 124 */     this((World)world, protoChunk.getPos(), protoChunk.getUpgradeData(), protoChunk.getBlockProtoTickScheduler(), protoChunk.getFluidProtoTickScheduler(), protoChunk.getInhabitedTime(), protoChunk.getSectionArray(), entityLoader, protoChunk.getBlendingData());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     if (!Collections.disjoint(protoChunk.blockEntityNbts.keySet(), protoChunk.blockEntities.keySet())) {
/* 135 */       LOGGER.error("Chunk at {} contains duplicated block entities", protoChunk.getPos());
/*     */     }
/*     */     
/* 138 */     for (BlockEntity blockEntity : protoChunk.getBlockEntities().values()) {
/* 139 */       setBlockEntity(blockEntity);
/*     */     }
/*     */     
/* 142 */     this.blockEntityNbts.putAll(protoChunk.getBlockEntityNbts());
/*     */     
/* 144 */     for (int i = 0; i < (protoChunk.getPostProcessingLists()).length; i++) {
/* 145 */       this.postProcessingLists[i] = protoChunk.getPostProcessingLists()[i];
/*     */     }
/*     */     
/* 148 */     setStructureStarts(protoChunk.getStructureStarts());
/* 149 */     setStructureReferences(protoChunk.getStructureReferences());
/*     */     
/* 151 */     for (Map.Entry<Heightmap.Type, Heightmap> entry : protoChunk.getHeightmaps()) {
/* 152 */       if (ChunkStatus.FULL.getHeightmapTypes().contains(entry.getKey())) {
/* 153 */         setHeightmap(entry.getKey(), ((Heightmap)entry.getValue()).asLongArray());
/*     */       }
/*     */     } 
/*     */     
/* 157 */     this.chunkSkyLight = protoChunk.chunkSkyLight;
/* 158 */     setLightOn(protoChunk.isLightOn());
/* 159 */     markNeedsSaving();
/*     */   }
/*     */   
/*     */   public void setUnsavedListener(UnsavedListener unsavedListener) {
/* 163 */     this.unsavedListener = unsavedListener;
/* 164 */     if (needsSaving()) {
/* 165 */       unsavedListener.setUnsaved(this.pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void markNeedsSaving() {
/* 171 */     boolean bl = needsSaving();
/* 172 */     super.markNeedsSaving();
/* 173 */     if (!bl) {
/* 174 */       this.unsavedListener.setUnsaved(this.pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Block> getBlockTickScheduler() {
/* 180 */     return (BasicTickScheduler<Block>)this.blockTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Fluid> getFluidTickScheduler() {
/* 185 */     return (BasicTickScheduler<Fluid>)this.fluidTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public Chunk.TickSchedulers getTickSchedulers(long time) {
/* 190 */     return new Chunk.TickSchedulers(this.blockTickScheduler.collectTicks(time), this.fluidTickScheduler.collectTicks(time));
/*     */   }
/*     */ 
/*     */   
/*     */   public GameEventDispatcher getGameEventDispatcher(int ySectionCoord) {
/* 195 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 200 */       return (GameEventDispatcher)this.gameEventDispatchers.computeIfAbsent(ySectionCoord, sectionCoord -> new SimpleGameEventDispatcher(serverWorld, i, this::removeGameEventDispatcher)); }
/*     */ 
/*     */     
/* 203 */     return super.getGameEventDispatcher(ySectionCoord);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/* 208 */     int i = pos.getX();
/* 209 */     int j = pos.getY();
/* 210 */     int k = pos.getZ();
/* 211 */     if (this.world.isDebugWorld()) {
/* 212 */       BlockState blockState = null;
/* 213 */       if (j == 60) {
/* 214 */         blockState = Blocks.BARRIER.getDefaultState();
/*     */       }
/*     */       
/* 217 */       if (j == 70) {
/* 218 */         blockState = DebugChunkGenerator.getBlockState(i, k);
/*     */       }
/*     */       
/* 221 */       return (blockState == null) ? Blocks.AIR.getDefaultState() : blockState;
/*     */     } 
/*     */     try {
/* 224 */       int l = getSectionIndex(j);
/* 225 */       if (l >= 0 && l < this.sectionArray.length) {
/* 226 */         ChunkSection chunkSection = this.sectionArray[l];
/* 227 */         if (!chunkSection.isEmpty()) {
/* 228 */           return chunkSection.getBlockState(i & 0xF, j & 0xF, k & 0xF);
/*     */         }
/*     */       } 
/*     */       
/* 232 */       return Blocks.AIR.getDefaultState();
/* 233 */     } catch (Throwable throwable) {
/* 234 */       CrashReport crashReport = CrashReport.create(throwable, "Getting block state");
/* 235 */       CrashReportSection crashReportSection = crashReport.addElement("Block being got");
/* 236 */       crashReportSection.add("Location", () -> CrashReportSection.createPositionString((HeightLimitView)this, i, j, k));
/* 237 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FluidState getFluidState(BlockPos pos) {
/* 244 */     return getFluidState(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public FluidState getFluidState(int x, int y, int z) {
/*     */     try {
/* 249 */       int i = getSectionIndex(y);
/* 250 */       if (i >= 0 && i < this.sectionArray.length) {
/* 251 */         ChunkSection chunkSection = this.sectionArray[i];
/* 252 */         if (!chunkSection.isEmpty()) {
/* 253 */           return chunkSection.getFluidState(x & 0xF, y & 0xF, z & 0xF);
/*     */         }
/*     */       } 
/*     */       
/* 257 */       return Fluids.EMPTY.getDefaultState();
/* 258 */     } catch (Throwable throwable) {
/* 259 */       CrashReport crashReport = CrashReport.create(throwable, "Getting fluid state");
/* 260 */       CrashReportSection crashReportSection = crashReport.addElement("Block being got");
/* 261 */       crashReportSection.add("Location", () -> CrashReportSection.createPositionString((HeightLimitView)this, i, j, k));
/* 262 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState setBlockState(BlockPos pos, BlockState state, int flags) {
/* 269 */     int i = pos.getY();
/* 270 */     ChunkSection chunkSection = getSection(getSectionIndex(i));
/* 271 */     boolean bl = chunkSection.isEmpty();
/* 272 */     if (bl && state.isAir()) {
/* 273 */       return null;
/*     */     }
/* 275 */     int j = pos.getX() & 0xF;
/* 276 */     int k = i & 0xF;
/* 277 */     int l = pos.getZ() & 0xF;
/* 278 */     BlockState blockState = chunkSection.setBlockState(j, k, l, state);
/* 279 */     if (blockState == state) {
/* 280 */       return null;
/*     */     }
/* 282 */     Block block = state.getBlock();
/* 283 */     ((Heightmap)this.heightmaps.get(Heightmap.Type.MOTION_BLOCKING)).trackUpdate(j, i, l, state);
/* 284 */     ((Heightmap)this.heightmaps.get(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES)).trackUpdate(j, i, l, state);
/* 285 */     ((Heightmap)this.heightmaps.get(Heightmap.Type.OCEAN_FLOOR)).trackUpdate(j, i, l, state);
/* 286 */     ((Heightmap)this.heightmaps.get(Heightmap.Type.WORLD_SURFACE)).trackUpdate(j, i, l, state);
/* 287 */     boolean bl2 = chunkSection.isEmpty();
/* 288 */     if (bl != bl2) {
/* 289 */       this.world.getChunkManager().getLightingProvider().setSectionStatus(pos, bl2);
/* 290 */       this.world.getChunkManager().onSectionStatusChanged(this.pos.x, ChunkSectionPos.getSectionCoord(i), this.pos.z, bl2);
/*     */     } 
/*     */     
/* 293 */     if (ChunkLightProvider.needsLightUpdate(blockState, state)) {
/* 294 */       Profiler profiler = Profilers.get();
/* 295 */       profiler.push("updateSkyLightSources");
/* 296 */       this.chunkSkyLight.isSkyLightAccessible((BlockView)this, j, i, l);
/* 297 */       profiler.swap("queueCheckLight");
/* 298 */       this.world.getChunkManager().getLightingProvider().checkBlock(pos);
/* 299 */       profiler.pop();
/*     */     } 
/*     */     
/* 302 */     boolean bl3 = !blockState.isOf(block);
/* 303 */     boolean bl4 = ((flags & 0x40) != 0);
/* 304 */     boolean bl5 = ((flags & 0x100) == 0);
/* 305 */     if (bl3 && blockState.hasBlockEntity()) {
/* 306 */       if (!this.world.isClient && bl5) {
/* 307 */         BlockEntity blockEntity = this.world.getBlockEntity(pos);
/* 308 */         if (blockEntity != null) {
/* 309 */           blockEntity.onBlockReplaced(pos, blockState);
/*     */         }
/*     */       } 
/*     */       
/* 313 */       removeBlockEntity(pos);
/*     */     } 
/*     */     
/* 316 */     if (bl3 || block instanceof net.minecraft.block.AbstractRailBlock) { World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if ((flags & 0x1) != 0 || bl4)
/* 317 */           blockState.onStateReplaced(serverWorld, pos, bl4);  }
/*     */        }
/*     */     
/* 320 */     if (!chunkSection.getBlockState(j, k, l).isOf(block)) {
/* 321 */       return null;
/*     */     }
/* 323 */     if (!this.world.isClient && (flags & 0x200) == 0) {
/* 324 */       state.onBlockAdded(this.world, pos, blockState, bl4);
/*     */     }
/*     */     
/* 327 */     if (state.hasBlockEntity()) {
/* 328 */       BlockEntity blockEntity = getBlockEntity(pos, CreationType.CHECK);
/* 329 */       if (blockEntity != null && !blockEntity.supports(state)) {
/* 330 */         LOGGER.warn("Found mismatched block entity @ {}: type = {}, state = {}", new Object[] { pos, blockEntity.getType().getRegistryEntry().registryKey().getValue(), state });
/* 331 */         removeBlockEntity(pos);
/* 332 */         blockEntity = null;
/*     */       } 
/*     */       
/* 335 */       if (blockEntity == null) {
/* 336 */         blockEntity = ((BlockEntityProvider)block).createBlockEntity(pos, state);
/* 337 */         if (blockEntity != null) {
/* 338 */           addBlockEntity(blockEntity);
/*     */         }
/*     */       } else {
/* 341 */         blockEntity.setCachedState(state);
/* 342 */         updateTicker(blockEntity);
/*     */       } 
/*     */     } 
/*     */     
/* 346 */     markNeedsSaving();
/* 347 */     return blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addEntity(Entity entity) {}
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockEntity createBlockEntity(BlockPos pos) {
/* 360 */     BlockState blockState = getBlockState(pos);
/* 361 */     return !blockState.hasBlockEntity() ? null : ((BlockEntityProvider)blockState.getBlock()).createBlockEntity(pos, blockState);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos) {
/* 367 */     return getBlockEntity(pos, CreationType.CHECK);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos, CreationType creationType) {
/* 372 */     BlockEntity blockEntity = this.blockEntities.get(pos);
/* 373 */     if (blockEntity == null) {
/* 374 */       NbtCompound nbtCompound = this.blockEntityNbts.remove(pos);
/* 375 */       if (nbtCompound != null) {
/* 376 */         BlockEntity blockEntity2 = loadBlockEntity(pos, nbtCompound);
/* 377 */         if (blockEntity2 != null) {
/* 378 */           return blockEntity2;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 383 */     if (blockEntity == null) {
/* 384 */       if (creationType == CreationType.IMMEDIATE) {
/* 385 */         blockEntity = createBlockEntity(pos);
/* 386 */         if (blockEntity != null) {
/* 387 */           addBlockEntity(blockEntity);
/*     */         }
/*     */       } 
/* 390 */     } else if (blockEntity.isRemoved()) {
/* 391 */       this.blockEntities.remove(pos);
/* 392 */       return null;
/*     */     } 
/*     */     
/* 395 */     return blockEntity;
/*     */   }
/*     */   
/*     */   public void addBlockEntity(BlockEntity blockEntity) {
/* 399 */     setBlockEntity(blockEntity);
/* 400 */     if (canTickBlockEntities()) {
/* 401 */       World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 402 */         updateGameEventListener(blockEntity, serverWorld); }
/*     */ 
/*     */       
/* 405 */       this.world.loadBlockEntity(blockEntity);
/* 406 */       updateTicker(blockEntity);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean canTickBlockEntities() {
/* 411 */     return (this.loadedToWorld || this.world.isClient());
/*     */   }
/*     */   
/*     */   boolean canTickBlockEntity(BlockPos pos) {
/* 415 */     if (!this.world.getWorldBorder().contains(pos)) {
/* 416 */       return false;
/*     */     }
/* 418 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*     */       
/* 420 */       return (getLevelType().isAfter(ChunkLevelType.BLOCK_TICKING) && serverWorld.isChunkLoaded(ChunkPos.toLong(pos))); }
/*     */     
/*     */     return true;
/*     */   }
/*     */   
/*     */   public void setBlockEntity(BlockEntity blockEntity) {
/* 426 */     BlockPos blockPos = blockEntity.getPos();
/* 427 */     BlockState blockState = getBlockState(blockPos);
/* 428 */     if (!blockState.hasBlockEntity()) {
/* 429 */       LOGGER.warn("Trying to set block entity {} at position {}, but state {} does not allow it", new Object[] { blockEntity, blockPos, blockState }); return;
/*     */     } 
/* 431 */     BlockState blockState2 = blockEntity.getCachedState();
/* 432 */     if (blockState != blockState2) {
/* 433 */       if (!blockEntity.getType().supports(blockState)) {
/* 434 */         LOGGER.warn("Trying to set block entity {} at position {}, but state {} does not allow it", new Object[] { blockEntity, blockPos, blockState });
/*     */         
/*     */         return;
/*     */       } 
/* 438 */       if (blockState.getBlock() != blockState2.getBlock()) {
/* 439 */         LOGGER.warn("Block state mismatch on block entity {} in position {}, {} != {}, updating", new Object[] { blockEntity, blockPos, blockState, blockState2 });
/*     */       }
/*     */       
/* 442 */       blockEntity.setCachedState(blockState);
/*     */     } 
/*     */     
/* 445 */     blockEntity.setWorld(this.world);
/* 446 */     blockEntity.cancelRemoval();
/* 447 */     BlockEntity blockEntity2 = this.blockEntities.put(blockPos.toImmutable(), blockEntity);
/* 448 */     if (blockEntity2 != null && blockEntity2 != blockEntity) {
/* 449 */       blockEntity2.markRemoved();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) {
/* 457 */     BlockEntity blockEntity = getBlockEntity(pos);
/* 458 */     if (blockEntity != null && !blockEntity.isRemoved()) {
/* 459 */       NbtCompound nbtCompound1 = blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)this.world.getRegistryManager());
/* 460 */       nbtCompound1.putBoolean("keepPacked", false);
/* 461 */       return nbtCompound1;
/*     */     } 
/* 463 */     NbtCompound nbtCompound = this.blockEntityNbts.get(pos);
/* 464 */     if (nbtCompound != null) {
/* 465 */       nbtCompound = nbtCompound.copy();
/* 466 */       nbtCompound.putBoolean("keepPacked", true);
/*     */     } 
/*     */     
/* 469 */     return nbtCompound;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeBlockEntity(BlockPos pos) {
/* 475 */     if (canTickBlockEntities()) {
/* 476 */       BlockEntity blockEntity = this.blockEntities.remove(pos);
/* 477 */       if (blockEntity != null) {
/* 478 */         World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 479 */           removeGameEventListener(blockEntity, serverWorld); }
/*     */ 
/*     */         
/* 482 */         blockEntity.markRemoved();
/*     */       } 
/*     */     } 
/*     */     
/* 486 */     removeBlockEntityTicker(pos);
/*     */   }
/*     */   
/*     */   private <T extends BlockEntity> void removeGameEventListener(T blockEntity, ServerWorld world) {
/* 490 */     Block block = blockEntity.getCachedState().getBlock();
/* 491 */     if (block instanceof BlockEntityProvider) {
/* 492 */       GameEventListener gameEventListener = ((BlockEntityProvider)block).getGameEventListener(world, (BlockEntity)blockEntity);
/* 493 */       if (gameEventListener != null) {
/* 494 */         int i = ChunkSectionPos.getSectionCoord(blockEntity.getPos().getY());
/* 495 */         GameEventDispatcher gameEventDispatcher = getGameEventDispatcher(i);
/* 496 */         gameEventDispatcher.removeListener(gameEventListener);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void removeGameEventDispatcher(int ySectionCoord) {
/* 502 */     this.gameEventDispatchers.remove(ySectionCoord);
/*     */   }
/*     */   
/*     */   private void removeBlockEntityTicker(BlockPos pos) {
/* 506 */     WrappedBlockEntityTickInvoker wrappedBlockEntityTickInvoker = this.blockEntityTickers.remove(pos);
/* 507 */     if (wrappedBlockEntityTickInvoker != null) {
/* 508 */       wrappedBlockEntityTickInvoker.setWrapped(EMPTY_BLOCK_ENTITY_TICKER);
/*     */     }
/*     */   }
/*     */   
/*     */   public void loadEntities() {
/* 513 */     if (this.entityLoader != null) {
/* 514 */       this.entityLoader.run(this);
/* 515 */       this.entityLoader = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 520 */     return false;
/*     */   }
/*     */   
/*     */   public void loadFromPacket(PacketByteBuf buf, Map<Heightmap.Type, long[]> heightmaps, Consumer<ChunkData.BlockEntityVisitor> blockEntityVisitorConsumer) {
/* 524 */     clear();
/*     */     
/* 526 */     for (ChunkSection chunkSection : this.sectionArray) {
/* 527 */       chunkSection.readDataPacket(buf);
/*     */     }
/*     */     
/* 530 */     heightmaps.forEach(this::setHeightmap);
/* 531 */     refreshSurfaceY();
/*     */     
/* 533 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getErrorReporterContext(), LOGGER); 
/* 534 */     try { blockEntityVisitorConsumer.accept((pos, blockEntityType, nbt) -> {
/*     */             BlockEntity blockEntity = getBlockEntity(pos, CreationType.IMMEDIATE);
/*     */             
/*     */             if (blockEntity != null && nbt != null && blockEntity.getType() == blockEntityType) {
/*     */               blockEntity.read(NbtReadView.create(logging.makeChild(blockEntity.getReporterContext()), (RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), nbt));
/*     */             }
/*     */           });
/* 541 */       logging.close(); } catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 544 */      } public void loadBiomeFromPacket(PacketByteBuf buf) { for (ChunkSection chunkSection : this.sectionArray) {
/* 545 */       chunkSection.readBiomePacket(buf);
/*     */     } }
/*     */ 
/*     */   
/*     */   public void setLoadedToWorld(boolean loadedToWorld) {
/* 550 */     this.loadedToWorld = loadedToWorld;
/*     */   }
/*     */   
/*     */   public World getWorld() {
/* 554 */     return this.world;
/*     */   }
/*     */   
/*     */   public Map<BlockPos, BlockEntity> getBlockEntities() {
/* 558 */     return this.blockEntities;
/*     */   }
/*     */   
/*     */   public void runPostProcessing(ServerWorld world) {
/* 562 */     ChunkPos chunkPos = getPos();
/*     */     
/* 564 */     for (int i = 0; i < this.postProcessingLists.length; i++) {
/* 565 */       if (this.postProcessingLists[i] != null) {
/* 566 */         for (ShortListIterator<Short> shortListIterator = this.postProcessingLists[i].iterator(); shortListIterator.hasNext(); ) { Short short_ = shortListIterator.next();
/* 567 */           BlockPos blockPos = ProtoChunk.joinBlockPos(short_.shortValue(), sectionIndexToCoord(i), chunkPos);
/* 568 */           BlockState blockState = getBlockState(blockPos);
/* 569 */           FluidState fluidState = blockState.getFluidState();
/* 570 */           if (!fluidState.isEmpty()) {
/* 571 */             fluidState.onScheduledTick(world, blockPos, blockState);
/*     */           }
/*     */           
/* 574 */           if (!(blockState.getBlock() instanceof net.minecraft.block.FluidBlock)) {
/* 575 */             BlockState blockState2 = Block.postProcessState(blockState, (WorldAccess)world, blockPos);
/* 576 */             if (blockState2 != blockState) {
/* 577 */               world.setBlockState(blockPos, blockState2, 276);
/*     */             }
/*     */           }  }
/*     */ 
/*     */         
/* 582 */         this.postProcessingLists[i].clear();
/*     */       } 
/*     */     } 
/*     */     
/* 586 */     for (UnmodifiableIterator<BlockPos> unmodifiableIterator = ImmutableList.copyOf(this.blockEntityNbts.keySet()).iterator(); unmodifiableIterator.hasNext(); ) { BlockPos blockPos2 = unmodifiableIterator.next();
/* 587 */       getBlockEntity(blockPos2); }
/*     */ 
/*     */     
/* 590 */     this.blockEntityNbts.clear();
/* 591 */     this.upgradeData.upgrade(this);
/*     */   }
/*     */   @Nullable
/*     */   private BlockEntity loadBlockEntity(BlockPos pos, NbtCompound nbt) {
/*     */     BlockEntity blockEntity;
/* 596 */     BlockState blockState = getBlockState(pos);
/*     */     
/* 598 */     if ("DUMMY".equals(nbt.getString("id", ""))) {
/* 599 */       if (blockState.hasBlockEntity()) {
/* 600 */         blockEntity = ((BlockEntityProvider)blockState.getBlock()).createBlockEntity(pos, blockState);
/*     */       } else {
/* 602 */         blockEntity = null;
/* 603 */         LOGGER.warn("Tried to load a DUMMY block entity @ {} but found not block entity block {} at location", pos, blockState);
/*     */       } 
/*     */     } else {
/* 606 */       blockEntity = BlockEntity.createFromNbt(pos, blockState, nbt, (RegistryWrapper.WrapperLookup)this.world.getRegistryManager());
/*     */     } 
/*     */     
/* 609 */     if (blockEntity != null) {
/* 610 */       blockEntity.setWorld(this.world);
/* 611 */       addBlockEntity(blockEntity);
/*     */     } else {
/* 613 */       LOGGER.warn("Tried to load a block entity for block {} but failed at location {}", blockState, pos);
/*     */     } 
/*     */     
/* 616 */     return blockEntity;
/*     */   }
/*     */   
/*     */   public void disableTickSchedulers(long time) {
/* 620 */     this.blockTickScheduler.disable(time);
/* 621 */     this.fluidTickScheduler.disable(time);
/*     */   }
/*     */   
/*     */   public void addChunkTickSchedulers(ServerWorld world) {
/* 625 */     world.getBlockTickScheduler().addChunkTickScheduler(this.pos, this.blockTickScheduler);
/* 626 */     world.getFluidTickScheduler().addChunkTickScheduler(this.pos, this.fluidTickScheduler);
/*     */   }
/*     */   
/*     */   public void removeChunkTickSchedulers(ServerWorld world) {
/* 630 */     world.getBlockTickScheduler().removeChunkTickScheduler(this.pos);
/* 631 */     world.getFluidTickScheduler().removeChunkTickScheduler(this.pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkStatus getStatus() {
/* 636 */     return ChunkStatus.FULL;
/*     */   }
/*     */   
/*     */   public ChunkLevelType getLevelType() {
/* 640 */     return (this.levelTypeProvider == null) ? ChunkLevelType.FULL : this.levelTypeProvider.get();
/*     */   }
/*     */   
/*     */   public void setLevelTypeProvider(Supplier<ChunkLevelType> levelTypeProvider) {
/* 644 */     this.levelTypeProvider = levelTypeProvider;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 648 */     this.blockEntities.values().forEach(BlockEntity::markRemoved);
/* 649 */     this.blockEntities.clear();
/* 650 */     this.blockEntityTickers.values().forEach(ticker -> ticker.setWrapped(EMPTY_BLOCK_ENTITY_TICKER));
/* 651 */     this.blockEntityTickers.clear();
/*     */   }
/*     */   
/*     */   public void updateAllBlockEntities() {
/* 655 */     this.blockEntities.values().forEach(blockEntity -> {
/*     */           World world = this.world;
/*     */           if (world instanceof ServerWorld) {
/*     */             ServerWorld serverWorld = (ServerWorld)world;
/*     */             updateGameEventListener(blockEntity, serverWorld);
/*     */           } 
/*     */           this.world.loadBlockEntity(blockEntity);
/*     */           updateTicker(blockEntity);
/*     */         });
/*     */   }
/*     */   private <T extends BlockEntity> void updateGameEventListener(T blockEntity, ServerWorld world) {
/* 666 */     Block block = blockEntity.getCachedState().getBlock();
/* 667 */     if (block instanceof BlockEntityProvider) {
/* 668 */       GameEventListener gameEventListener = ((BlockEntityProvider)block).getGameEventListener(world, (BlockEntity)blockEntity);
/* 669 */       if (gameEventListener != null) {
/* 670 */         getGameEventDispatcher(ChunkSectionPos.getSectionCoord(blockEntity.getPos().getY())).addListener(gameEventListener);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T extends BlockEntity> void updateTicker(T blockEntity) {
/* 676 */     BlockState blockState = blockEntity.getCachedState();
/* 677 */     BlockEntityTicker<T> blockEntityTicker = blockState.getBlockEntityTicker(this.world, blockEntity.getType());
/* 678 */     if (blockEntityTicker == null) {
/* 679 */       removeBlockEntityTicker(blockEntity.getPos());
/*     */     } else {
/* 681 */       this.blockEntityTickers.compute(blockEntity.getPos(), (pos, ticker) -> {
/*     */             BlockEntityTickInvoker blockEntityTickInvoker = wrapTicker(blockEntity, blockEntityTicker);
/*     */             if (ticker != null) {
/*     */               ticker.setWrapped(blockEntityTickInvoker);
/*     */               return ticker;
/*     */             } 
/*     */             if (canTickBlockEntities()) {
/*     */               WrappedBlockEntityTickInvoker wrappedBlockEntityTickInvoker = new WrappedBlockEntityTickInvoker(blockEntityTickInvoker);
/*     */               this.world.addBlockEntityTicker(wrappedBlockEntityTickInvoker);
/*     */               return wrappedBlockEntityTickInvoker;
/*     */             } 
/*     */             return null;
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   private <T extends BlockEntity> BlockEntityTickInvoker wrapTicker(T blockEntity, BlockEntityTicker<T> blockEntityTicker) {
/* 698 */     return new DirectBlockEntityTickInvoker<>(this, blockEntity, blockEntityTicker);
/*     */   }
/*     */ 
/*     */   
/*     */   private class DirectBlockEntityTickInvoker<T extends BlockEntity>
/*     */     implements BlockEntityTickInvoker
/*     */   {
/*     */     private final T blockEntity;
/*     */     
/*     */     private final BlockEntityTicker<T> ticker;
/*     */     
/*     */     private boolean hasWarned;
/*     */ 
/*     */     
/*     */     DirectBlockEntityTickInvoker(WorldChunk worldChunk, T blockEntity, BlockEntityTicker<T> ticker) {
/* 713 */       this.blockEntity = blockEntity;
/* 714 */       this.ticker = ticker;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 719 */       if (!this.blockEntity.isRemoved() && this.blockEntity.hasWorld()) {
/* 720 */         BlockPos blockPos = this.blockEntity.getPos();
/* 721 */         if (this.worldChunk.canTickBlockEntity(blockPos)) {
/*     */           try {
/* 723 */             Profiler profiler = Profilers.get();
/* 724 */             profiler.push(this::getName);
/* 725 */             BlockState blockState = this.worldChunk.getBlockState(blockPos);
/* 726 */             if (this.blockEntity.getType().supports(blockState)) {
/* 727 */               this.ticker.tick(this.worldChunk.world, this.blockEntity.getPos(), blockState, (BlockEntity)this.blockEntity);
/* 728 */               this.hasWarned = false;
/* 729 */             } else if (!this.hasWarned) {
/* 730 */               this.hasWarned = true;
/* 731 */               WorldChunk.LOGGER.warn("Block entity {} @ {} state {} invalid for ticking:", new Object[] { LogUtils.defer(this::getName), LogUtils.defer(this::getPos), blockState });
/*     */             } 
/*     */             
/* 734 */             profiler.pop();
/* 735 */           } catch (Throwable throwable) {
/* 736 */             CrashReport crashReport = CrashReport.create(throwable, "Ticking block entity");
/* 737 */             CrashReportSection crashReportSection = crashReport.addElement("Block entity being ticked");
/* 738 */             this.blockEntity.populateCrashReport(crashReportSection);
/* 739 */             throw new CrashException(crashReport);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isRemoved() {
/* 747 */       return this.blockEntity.isRemoved();
/*     */     }
/*     */ 
/*     */     
/*     */     public BlockPos getPos() {
/* 752 */       return this.blockEntity.getPos();
/*     */     }
/*     */ 
/*     */     
/*     */     public String getName() {
/* 757 */       return BlockEntityType.getId(this.blockEntity.getType()).toString();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 761 */       return "Level ticker for " + getName() + "@" + String.valueOf(getPos());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class WrappedBlockEntityTickInvoker
/*     */     implements BlockEntityTickInvoker
/*     */   {
/*     */     private BlockEntityTickInvoker wrapped;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     WrappedBlockEntityTickInvoker(BlockEntityTickInvoker wrapped) {
/* 779 */       this.wrapped = wrapped;
/*     */     }
/*     */     
/*     */     void setWrapped(BlockEntityTickInvoker wrapped) {
/* 783 */       this.wrapped = wrapped;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 788 */       this.wrapped.tick();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isRemoved() {
/* 793 */       return this.wrapped.isRemoved();
/*     */     }
/*     */ 
/*     */     
/*     */     public BlockPos getPos() {
/* 798 */       return this.wrapped.getPos();
/*     */     }
/*     */ 
/*     */     
/*     */     public String getName() {
/* 803 */       return this.wrapped.getName();
/*     */     }
/*     */     
/*     */     public String toString() {
/* 807 */       return String.valueOf(this.wrapped) + " <wrapped>";
/*     */     }
/*     */   }
/*     */   
/*     */   public enum CreationType {
/*     */     IMMEDIATE, QUEUED, CHECK;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface UnsavedListener {
/*     */     void setUnsaved(ChunkPos param1ChunkPos);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EntityLoader {
/*     */     void run(WorldChunk param1WorldChunk);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\WorldChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */