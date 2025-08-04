/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.chunk.light.ChunkSkyLight;
/*     */ import net.minecraft.world.gen.carver.CarvingMask;
/*     */ import net.minecraft.world.gen.chunk.BlendingData;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.tick.BasicTickScheduler;
/*     */ import net.minecraft.world.tick.EmptyTickSchedulers;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WrapperProtoChunk
/*     */   extends ProtoChunk
/*     */ {
/*     */   private final WorldChunk wrapped;
/*     */   private final boolean propagateToWrapped;
/*     */   
/*     */   public WrapperProtoChunk(WorldChunk wrapped, boolean propagateToWrapped) {
/*  43 */     super(wrapped.getPos(), UpgradeData.NO_UPGRADE_DATA, wrapped.heightLimitView, wrapped.getWorld().getRegistryManager().getOrThrow(RegistryKeys.BIOME), wrapped.getBlendingData());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     this.wrapped = wrapped;
/*  50 */     this.propagateToWrapped = propagateToWrapped;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity getBlockEntity(BlockPos pos) {
/*  56 */     return this.wrapped.getBlockEntity(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getBlockState(BlockPos pos) {
/*  61 */     return this.wrapped.getBlockState(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public FluidState getFluidState(BlockPos pos) {
/*  66 */     return this.wrapped.getFluidState(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkSection getSection(int yIndex) {
/*  71 */     return this.propagateToWrapped ? this.wrapped.getSection(yIndex) : super.getSection(yIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState setBlockState(BlockPos pos, BlockState state, int flags) {
/*  77 */     return this.propagateToWrapped ? this.wrapped.setBlockState(pos, state, flags) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBlockEntity(BlockEntity blockEntity) {
/*  82 */     if (this.propagateToWrapped) {
/*  83 */       this.wrapped.setBlockEntity(blockEntity);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addEntity(Entity entity) {
/*  89 */     if (this.propagateToWrapped) {
/*  90 */       this.wrapped.addEntity(entity);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStatus(ChunkStatus status) {
/*  96 */     if (this.propagateToWrapped) {
/*  97 */       super.setStatus(status);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkSection[] getSectionArray() {
/* 103 */     return this.wrapped.getSectionArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeightmap(Heightmap.Type type, long[] heightmap) {}
/*     */ 
/*     */   
/*     */   private Heightmap.Type transformHeightmapType(Heightmap.Type type) {
/* 111 */     if (type == Heightmap.Type.WORLD_SURFACE_WG) {
/* 112 */       return Heightmap.Type.WORLD_SURFACE;
/*     */     }
/* 114 */     return (type == Heightmap.Type.OCEAN_FLOOR_WG) ? Heightmap.Type.OCEAN_FLOOR : type;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Heightmap getHeightmap(Heightmap.Type type) {
/* 120 */     return this.wrapped.getHeightmap(type);
/*     */   }
/*     */ 
/*     */   
/*     */   public int sampleHeightmap(Heightmap.Type type, int x, int z) {
/* 125 */     return this.wrapped.sampleHeightmap(transformHeightmapType(type), x, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/* 130 */     return this.wrapped.getBiomeForNoiseGen(biomeX, biomeY, biomeZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkPos getPos() {
/* 135 */     return this.wrapped.getPos();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public StructureStart getStructureStart(Structure structure) {
/* 141 */     return this.wrapped.getStructureStart(structure);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStructureStart(Structure structure, StructureStart start) {}
/*     */ 
/*     */   
/*     */   public Map<Structure, StructureStart> getStructureStarts() {
/* 150 */     return this.wrapped.getStructureStarts();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStructureStarts(Map<Structure, StructureStart> structureStarts) {}
/*     */ 
/*     */   
/*     */   public LongSet getStructureReferences(Structure structure) {
/* 159 */     return this.wrapped.getStructureReferences(structure);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addStructureReference(Structure structure, long reference) {}
/*     */ 
/*     */   
/*     */   public Map<Structure, LongSet> getStructureReferences() {
/* 168 */     return this.wrapped.getStructureReferences();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStructureReferences(Map<Structure, LongSet> structureReferences) {}
/*     */ 
/*     */   
/*     */   public void markNeedsSaving() {
/* 177 */     this.wrapped.markNeedsSaving();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSerializable() {
/* 182 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryMarkSaved() {
/* 187 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsSaving() {
/* 192 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkStatus getStatus() {
/* 197 */     return this.wrapped.getStatus();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeBlockEntity(BlockPos pos) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void markBlockForPostProcessing(BlockPos pos) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void addPendingBlockEntityNbt(NbtCompound nbt) {}
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getBlockEntityNbt(BlockPos pos) {
/* 215 */     return this.wrapped.getBlockEntityNbt(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) {
/* 221 */     return this.wrapped.getPackedBlockEntityNbt(pos, registries);
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachBlockMatchingPredicate(Predicate<BlockState> predicate, BiConsumer<BlockPos, BlockState> consumer) {
/* 226 */     this.wrapped.forEachBlockMatchingPredicate(predicate, consumer);
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Block> getBlockTickScheduler() {
/* 231 */     return this.propagateToWrapped ? this.wrapped.getBlockTickScheduler() : EmptyTickSchedulers.getReadOnlyTickScheduler();
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicTickScheduler<Fluid> getFluidTickScheduler() {
/* 236 */     return this.propagateToWrapped ? this.wrapped.getFluidTickScheduler() : EmptyTickSchedulers.getReadOnlyTickScheduler();
/*     */   }
/*     */ 
/*     */   
/*     */   public Chunk.TickSchedulers getTickSchedulers(long time) {
/* 241 */     return this.wrapped.getTickSchedulers(time);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlendingData getBlendingData() {
/* 247 */     return this.wrapped.getBlendingData();
/*     */   }
/*     */ 
/*     */   
/*     */   public CarvingMask getCarvingMask() {
/* 252 */     if (this.propagateToWrapped) {
/* 253 */       return super.getCarvingMask();
/*     */     }
/* 255 */     throw (UnsupportedOperationException)Util.getFatalOrPause(new UnsupportedOperationException("Meaningless in this context"));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CarvingMask getOrCreateCarvingMask() {
/* 261 */     if (this.propagateToWrapped) {
/* 262 */       return super.getOrCreateCarvingMask();
/*     */     }
/* 264 */     throw (UnsupportedOperationException)Util.getFatalOrPause(new UnsupportedOperationException("Meaningless in this context"));
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldChunk getWrappedChunk() {
/* 269 */     return this.wrapped;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLightOn() {
/* 274 */     return this.wrapped.isLightOn();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLightOn(boolean lightOn) {
/* 279 */     this.wrapped.setLightOn(lightOn);
/*     */   }
/*     */ 
/*     */   
/*     */   public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler) {
/* 284 */     if (this.propagateToWrapped) {
/* 285 */       this.wrapped.populateBiomes(biomeSupplier, sampler);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void refreshSurfaceY() {
/* 291 */     this.wrapped.refreshSurfaceY();
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkSkyLight getChunkSkyLight() {
/* 296 */     return this.wrapped.getChunkSkyLight();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\WrapperProtoChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */