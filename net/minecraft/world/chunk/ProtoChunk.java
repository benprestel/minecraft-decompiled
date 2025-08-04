/*     */ package net.minecraft.world.chunk;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortList;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.light.ChunkLightProvider;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import net.minecraft.world.gen.carver.CarvingMask;
/*     */ import net.minecraft.world.gen.chunk.BlendingData;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.tick.BasicTickScheduler;
/*     */ import net.minecraft.world.tick.ChunkTickScheduler;
/*     */ import net.minecraft.world.tick.SimpleTickScheduler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ProtoChunk extends Chunk {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   @Nullable
/*     */   private volatile LightingProvider lightingProvider;
/*     */   private volatile ChunkStatus status;
/*     */   private final List<NbtCompound> entities;
/*     */   @Nullable
/*     */   private CarvingMask carvingMask;
/*     */   @Nullable
/*     */   private BelowZeroRetrogen belowZeroRetrogen;
/*     */   private final SimpleTickScheduler<Block> blockTickScheduler;
/*     */   private final SimpleTickScheduler<Fluid> fluidTickScheduler;
/*     */   
/*     */   public ProtoChunk(ChunkPos pos, UpgradeData upgradeData, HeightLimitView world, Registry<Biome> biomeRegistry, @Nullable BlendingData blendingData) {
/*  57 */     this(pos, upgradeData, (ChunkSection[])null, new SimpleTickScheduler(), new SimpleTickScheduler(), world, biomeRegistry, blendingData);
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
/*     */   public ProtoChunk(ChunkPos pos, UpgradeData upgradeData, @Nullable ChunkSection[] sections, SimpleTickScheduler<Block> blockTickScheduler, SimpleTickScheduler<Fluid> fluidTickScheduler, HeightLimitView world, Registry<Biome> biomeRegistry, @Nullable BlendingData blendingData) {
/*  70 */     super(pos, upgradeData, world, biomeRegistry, 0L, sections, blendingData); this.status = ChunkStatus.EMPTY; this.entities = Lists.newArrayList();
/*  71 */     this.blockTickScheduler = blockTickScheduler;
/*  72 */     this.fluidTickScheduler = fluidTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Block> getBlockTickScheduler() {
/*  77 */     return (BasicTickScheduler<Block>)this.blockTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Fluid> getFluidTickScheduler() {
/*  82 */     return (BasicTickScheduler<Fluid>)this.fluidTickScheduler;
/*     */   }
/*     */ 
/*     */   
/*     */   public Chunk.TickSchedulers getTickSchedulers(long time) {
/*  87 */     return new Chunk.TickSchedulers(this.blockTickScheduler.collectTicks(time), this.fluidTickScheduler.collectTicks(time));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/*  92 */     int i = pos.getY();
/*  93 */     if (isOutOfHeightLimit(i)) {
/*  94 */       return Blocks.VOID_AIR.getDefaultState();
/*     */     }
/*  96 */     ChunkSection chunkSection = getSection(getSectionIndex(i));
/*  97 */     return chunkSection.isEmpty() ? Blocks.AIR.getDefaultState() : chunkSection.getBlockState(pos.getX() & 0xF, i & 0xF, pos.getZ() & 0xF);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FluidState getFluidState(BlockPos pos) {
/* 103 */     int i = pos.getY();
/* 104 */     if (isOutOfHeightLimit(i)) {
/* 105 */       return Fluids.EMPTY.getDefaultState();
/*     */     }
/* 107 */     ChunkSection chunkSection = getSection(getSectionIndex(i));
/* 108 */     return chunkSection.isEmpty() ? Fluids.EMPTY.getDefaultState() : chunkSection.getFluidState(pos.getX() & 0xF, i & 0xF, pos.getZ() & 0xF);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState setBlockState(BlockPos pos, BlockState state, int flags) {
/* 115 */     int i = pos.getX();
/* 116 */     int j = pos.getY();
/* 117 */     int k = pos.getZ();
/* 118 */     if (isOutOfHeightLimit(j)) {
/* 119 */       return Blocks.VOID_AIR.getDefaultState();
/*     */     }
/* 121 */     int l = getSectionIndex(j);
/* 122 */     ChunkSection chunkSection = getSection(l);
/* 123 */     boolean bl = chunkSection.isEmpty();
/* 124 */     if (bl && state.isOf(Blocks.AIR)) {
/* 125 */       return state;
/*     */     }
/* 127 */     int m = ChunkSectionPos.getLocalCoord(i);
/* 128 */     int n = ChunkSectionPos.getLocalCoord(j);
/* 129 */     int o = ChunkSectionPos.getLocalCoord(k);
/* 130 */     BlockState blockState = chunkSection.setBlockState(m, n, o, state);
/* 131 */     if (this.status.isAtLeast(ChunkStatus.INITIALIZE_LIGHT)) {
/* 132 */       boolean bl2 = chunkSection.isEmpty();
/* 133 */       if (bl2 != bl) {
/* 134 */         this.lightingProvider.setSectionStatus(pos, bl2);
/*     */       }
/*     */       
/* 137 */       if (ChunkLightProvider.needsLightUpdate(blockState, state)) {
/* 138 */         this.chunkSkyLight.isSkyLightAccessible((BlockView)this, m, j, o);
/* 139 */         this.lightingProvider.checkBlock(pos);
/*     */       } 
/*     */     } 
/*     */     
/* 143 */     EnumSet<Heightmap.Type> enumSet = getStatus().getHeightmapTypes();
/* 144 */     EnumSet<Heightmap.Type> enumSet2 = null;
/*     */     
/* 146 */     for (Heightmap.Type type : enumSet) {
/* 147 */       Heightmap heightmap = this.heightmaps.get(type);
/* 148 */       if (heightmap == null) {
/* 149 */         if (enumSet2 == null) {
/* 150 */           enumSet2 = EnumSet.noneOf(Heightmap.Type.class);
/*     */         }
/*     */         
/* 153 */         enumSet2.add(type);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     if (enumSet2 != null) {
/* 158 */       Heightmap.populateHeightmaps(this, enumSet2);
/*     */     }
/*     */     
/* 161 */     for (Heightmap.Type type : enumSet) {
/* 162 */       ((Heightmap)this.heightmaps.get(type)).trackUpdate(m, j, o, state);
/*     */     }
/*     */     
/* 165 */     return blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlockEntity(BlockEntity blockEntity) {
/* 172 */     this.blockEntityNbts.remove(blockEntity.getPos());
/* 173 */     this.blockEntities.put(blockEntity.getPos(), blockEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos) {
/* 179 */     return this.blockEntities.get(pos);
/*     */   }
/*     */   
/*     */   public Map<BlockPos, BlockEntity> getBlockEntities() {
/* 183 */     return this.blockEntities;
/*     */   }
/*     */   
/*     */   public void addEntity(NbtCompound entityNbt) {
/* 187 */     this.entities.add(entityNbt);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addEntity(Entity entity) {
/* 192 */     if (entity.hasVehicle())
/* 193 */       return;  ErrorReporter.Logging logging = new ErrorReporter.Logging(entity.getErrorReporterContext(), LOGGER); 
/* 194 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/* 195 */       entity.saveData((WriteView)nbtWriteView);
/* 196 */       addEntity(nbtWriteView.getNbt());
/*     */ 
/*     */       
/* 199 */       logging.close(); }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 203 */      } public void setStructureStart(Structure structure, StructureStart start) { BelowZeroRetrogen belowZeroRetrogen = getBelowZeroRetrogen();
/* 204 */     if (belowZeroRetrogen != null && start.hasChildren()) {
/* 205 */       BlockBox blockBox = start.getBoundingBox();
/* 206 */       HeightLimitView heightLimitView = getHeightLimitView();
/* 207 */       if (blockBox.getMinY() < heightLimitView.getBottomY() || blockBox.getMaxY() > heightLimitView.getTopYInclusive()) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 212 */     super.setStructureStart(structure, start); }
/*     */ 
/*     */   
/*     */   public List<NbtCompound> getEntities() {
/* 216 */     return this.entities;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkStatus getStatus() {
/* 221 */     return this.status;
/*     */   }
/*     */   
/*     */   public void setStatus(ChunkStatus status) {
/* 225 */     this.status = status;
/* 226 */     if (this.belowZeroRetrogen != null && status.isAtLeast(this.belowZeroRetrogen.getTargetStatus())) {
/* 227 */       setBelowZeroRetrogen((BelowZeroRetrogen)null);
/*     */     }
/*     */     
/* 230 */     markNeedsSaving();
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/* 235 */     if (getMaxStatus().isAtLeast(ChunkStatus.BIOMES)) {
/* 236 */       return super.getBiomeForNoiseGen(biomeX, biomeY, biomeZ);
/*     */     }
/* 238 */     throw new IllegalStateException("Asking for biomes before we have biomes");
/*     */   }
/*     */ 
/*     */   
/*     */   public static short getPackedSectionRelative(BlockPos pos) {
/* 243 */     int i = pos.getX();
/* 244 */     int j = pos.getY();
/* 245 */     int k = pos.getZ();
/* 246 */     int l = i & 0xF;
/* 247 */     int m = j & 0xF;
/* 248 */     int n = k & 0xF;
/* 249 */     return (short)(l | m << 4 | n << 8);
/*     */   }
/*     */   
/*     */   public static BlockPos joinBlockPos(short sectionRel, int sectionY, ChunkPos chunkPos) {
/* 253 */     int i = ChunkSectionPos.getOffsetPos(chunkPos.x, sectionRel & 0xF);
/* 254 */     int j = ChunkSectionPos.getOffsetPos(sectionY, sectionRel >>> 4 & 0xF);
/* 255 */     int k = ChunkSectionPos.getOffsetPos(chunkPos.z, sectionRel >>> 8 & 0xF);
/* 256 */     return new BlockPos(i, j, k);
/*     */   }
/*     */ 
/*     */   
/*     */   public void markBlockForPostProcessing(BlockPos pos) {
/* 261 */     if (!isOutOfHeightLimit(pos)) {
/* 262 */       Chunk.getList(this.postProcessingLists, getSectionIndex(pos.getY())).add(getPackedSectionRelative(pos));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void markBlocksForPostProcessing(ShortList packedPositions, int index) {
/* 268 */     Chunk.getList(this.postProcessingLists, index).addAll(packedPositions);
/*     */   }
/*     */   
/*     */   public Map<BlockPos, NbtCompound> getBlockEntityNbts() {
/* 272 */     return Collections.unmodifiableMap(this.blockEntityNbts);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) {
/* 278 */     BlockEntity blockEntity = getBlockEntity(pos);
/* 279 */     return (blockEntity != null) ? blockEntity.createNbtWithIdentifyingData(registries) : this.blockEntityNbts.get(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeBlockEntity(BlockPos pos) {
/* 284 */     this.blockEntities.remove(pos);
/* 285 */     this.blockEntityNbts.remove(pos);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CarvingMask getCarvingMask() {
/* 290 */     return this.carvingMask;
/*     */   }
/*     */   
/*     */   public CarvingMask getOrCreateCarvingMask() {
/* 294 */     if (this.carvingMask == null) {
/* 295 */       this.carvingMask = new CarvingMask(getHeight(), getBottomY());
/*     */     }
/*     */     
/* 298 */     return this.carvingMask;
/*     */   }
/*     */   
/*     */   public void setCarvingMask(CarvingMask carvingMask) {
/* 302 */     this.carvingMask = carvingMask;
/*     */   }
/*     */   
/*     */   public void setLightingProvider(LightingProvider lightingProvider) {
/* 306 */     this.lightingProvider = lightingProvider;
/*     */   }
/*     */   
/*     */   public void setBelowZeroRetrogen(@Nullable BelowZeroRetrogen belowZeroRetrogen) {
/* 310 */     this.belowZeroRetrogen = belowZeroRetrogen;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BelowZeroRetrogen getBelowZeroRetrogen() {
/* 316 */     return this.belowZeroRetrogen;
/*     */   }
/*     */   
/*     */   private static <T> ChunkTickScheduler<T> createProtoTickScheduler(SimpleTickScheduler<T> tickScheduler) {
/* 320 */     return new ChunkTickScheduler(tickScheduler.getTicks());
/*     */   }
/*     */   
/*     */   public ChunkTickScheduler<Block> getBlockProtoTickScheduler() {
/* 324 */     return createProtoTickScheduler(this.blockTickScheduler);
/*     */   }
/*     */   
/*     */   public ChunkTickScheduler<Fluid> getFluidProtoTickScheduler() {
/* 328 */     return createProtoTickScheduler(this.fluidTickScheduler);
/*     */   }
/*     */ 
/*     */   
/*     */   public HeightLimitView getHeightLimitView() {
/* 333 */     return (HeightLimitView)(hasBelowZeroRetrogen() ? BelowZeroRetrogen.BELOW_ZERO_VIEW : this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ProtoChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */