/*     */ package net.minecraft.structure;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FluidFillable;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.JigsawBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.decoration.painting.PaintingEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtDouble;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtInt;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.IdList;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.BitSetVoxelSet;
/*     */ import net.minecraft.util.shape.VoxelSet;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.EmptyBlockView;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class StructureTemplate {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String PALETTE_KEY = "palette";
/*     */   public static final String PALETTES_KEY = "palettes";
/*     */   public static final String ENTITIES_KEY = "entities";
/*     */   public static final String BLOCKS_KEY = "blocks";
/*     */   public static final String BLOCKS_POS_KEY = "pos";
/*     */   public static final String BLOCKS_STATE_KEY = "state";
/*     */   public static final String BLOCKS_NBT_KEY = "nbt";
/*     */   public static final String ENTITIES_POS_KEY = "pos";
/*     */   public static final String ENTITIES_BLOCK_POS_KEY = "blockPos";
/*     */   public static final String ENTITIES_NBT_KEY = "nbt";
/*     */   public static final String SIZE_KEY = "size";
/*     */   private final List<PalettedBlockInfoList> blockInfoLists = Lists.newArrayList();
/*     */   private final List<StructureEntityInfo> entities = Lists.newArrayList();
/*     */   private Vec3i size = Vec3i.ZERO;
/*     */   private String author = "?";
/*     */   
/*     */   public Vec3i getSize() {
/*  85 */     return this.size;
/*     */   }
/*     */   
/*     */   public void setAuthor(String author) {
/*  89 */     this.author = author;
/*     */   }
/*     */   
/*     */   public String getAuthor() {
/*  93 */     return this.author;
/*     */   }
/*     */   
/*     */   public void saveFromWorld(World world, BlockPos start, Vec3i dimensions, boolean includeEntities, List<Block> ignoredBlocks) {
/*  97 */     if (dimensions.getX() < 1 || dimensions.getY() < 1 || dimensions.getZ() < 1)
/*  98 */       return;  BlockPos blockPos = start.add(dimensions).add(-1, -1, -1);
/*  99 */     List<StructureBlockInfo> list = Lists.newArrayList();
/* 100 */     List<StructureBlockInfo> list2 = Lists.newArrayList();
/* 101 */     List<StructureBlockInfo> list3 = Lists.newArrayList();
/* 102 */     BlockPos blockPos2 = new BlockPos(Math.min(start.getX(), blockPos.getX()), Math.min(start.getY(), blockPos.getY()), Math.min(start.getZ(), blockPos.getZ()));
/* 103 */     BlockPos blockPos3 = new BlockPos(Math.max(start.getX(), blockPos.getX()), Math.max(start.getY(), blockPos.getY()), Math.max(start.getZ(), blockPos.getZ()));
/* 104 */     this.size = dimensions;
/*     */     
/* 106 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER); try {
/* 107 */       for (BlockPos blockPos4 : BlockPos.iterate(blockPos2, blockPos3)) {
/* 108 */         StructureBlockInfo structureBlockInfo; BlockPos blockPos5 = blockPos4.subtract((Vec3i)blockPos2);
/* 109 */         BlockState blockState = world.getBlockState(blockPos4);
/* 110 */         Objects.requireNonNull(blockState); if (ignoredBlocks.stream().anyMatch(blockState::isOf))
/* 111 */           continue;  BlockEntity blockEntity = world.getBlockEntity(blockPos4);
/*     */         
/* 113 */         if (blockEntity != null) {
/* 114 */           NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/* 115 */           blockEntity.writeDataWithId((WriteView)nbtWriteView);
/* 116 */           structureBlockInfo = new StructureBlockInfo(blockPos5, blockState, nbtWriteView.getNbt());
/*     */         } else {
/* 118 */           structureBlockInfo = new StructureBlockInfo(blockPos5, blockState, null);
/*     */         } 
/*     */         
/* 121 */         categorize(structureBlockInfo, list, list2, list3);
/*     */       } 
/*     */ 
/*     */       
/* 125 */       List<StructureBlockInfo> list4 = combineSorted(list, list2, list3);
/* 126 */       this.blockInfoLists.clear();
/* 127 */       this.blockInfoLists.add(new PalettedBlockInfoList(list4));
/* 128 */       if (includeEntities) {
/* 129 */         addEntitiesFromWorld(world, blockPos2, blockPos3, (ErrorReporter)logging);
/*     */       } else {
/* 131 */         this.entities.clear();
/*     */       } 
/*     */ 
/*     */       
/* 135 */       logging.close();
/*     */     } catch (Throwable throwable) {
/*     */       try {
/*     */         logging.close();
/*     */       } catch (Throwable throwable1) {
/*     */         throwable.addSuppressed(throwable1);
/*     */       } 
/*     */       throw throwable;
/*     */     } 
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
/*     */   private static void categorize(StructureBlockInfo blockInfo, List<StructureBlockInfo> fullBlocks, List<StructureBlockInfo> blocksWithNbt, List<StructureBlockInfo> otherBlocks) {
/* 156 */     if (blockInfo.nbt != null) {
/* 157 */       blocksWithNbt.add(blockInfo);
/* 158 */     } else if (!blockInfo.state.getBlock().hasDynamicBounds() && blockInfo.state.isFullCube((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN)) {
/* 159 */       fullBlocks.add(blockInfo);
/*     */     } else {
/* 161 */       otherBlocks.add(blockInfo);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<StructureBlockInfo> combineSorted(List<StructureBlockInfo> fullBlocks, List<StructureBlockInfo> blocksWithNbt, List<StructureBlockInfo> otherBlocks) {
/* 184 */     Comparator<StructureBlockInfo> comparator = Comparator.<StructureBlockInfo>comparingInt(blockInfo -> blockInfo.pos.getY()).thenComparingInt(blockInfo -> blockInfo.pos.getX()).thenComparingInt(blockInfo -> blockInfo.pos.getZ());
/* 185 */     fullBlocks.sort(comparator);
/* 186 */     otherBlocks.sort(comparator);
/* 187 */     blocksWithNbt.sort(comparator);
/* 188 */     List<StructureBlockInfo> list = Lists.newArrayList();
/* 189 */     list.addAll(fullBlocks);
/* 190 */     list.addAll(otherBlocks);
/* 191 */     list.addAll(blocksWithNbt);
/* 192 */     return list;
/*     */   }
/*     */   
/*     */   private void addEntitiesFromWorld(World world, BlockPos firstCorner, BlockPos secondCorner, ErrorReporter errorReporter) {
/* 196 */     List<Entity> list = world.getEntitiesByClass(Entity.class, Box.enclosing(firstCorner, secondCorner), entity -> !(entity instanceof net.minecraft.entity.player.PlayerEntity));
/* 197 */     this.entities.clear();
/*     */     
/* 199 */     for (Entity entity : list) {
/* 200 */       BlockPos blockPos; Vec3d vec3d = new Vec3d(entity.getX() - firstCorner.getX(), entity.getY() - firstCorner.getY(), entity.getZ() - firstCorner.getZ());
/* 201 */       NbtWriteView nbtWriteView = NbtWriteView.create(errorReporter.makeChild(entity.getErrorReporterContext()), (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/* 202 */       entity.saveData((WriteView)nbtWriteView);
/*     */       
/* 204 */       if (entity instanceof PaintingEntity) { PaintingEntity paintingEntity = (PaintingEntity)entity;
/* 205 */         blockPos = paintingEntity.getAttachedBlockPos().subtract((Vec3i)firstCorner); }
/*     */       else
/* 207 */       { blockPos = BlockPos.ofFloored((Position)vec3d); }
/*     */ 
/*     */       
/* 210 */       this.entities.add(new StructureEntityInfo(vec3d, blockPos, nbtWriteView.getNbt().copy()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<StructureBlockInfo> getInfosForBlock(BlockPos pos, StructurePlacementData placementData, Block block) {
/* 215 */     return (List<StructureBlockInfo>)getInfosForBlock(pos, placementData, block, true);
/*     */   }
/*     */   
/*     */   public List<JigsawBlockInfo> getJigsawInfos(BlockPos pos, BlockRotation rotation) {
/* 219 */     if (this.blockInfoLists.isEmpty()) {
/* 220 */       return new ArrayList<>();
/*     */     }
/* 222 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setRotation(rotation);
/* 223 */     List<JigsawBlockInfo> list = structurePlacementData.getRandomBlockInfos(this.blockInfoLists, pos).getOrCreateJigsawBlockInfos();
/* 224 */     List<JigsawBlockInfo> list2 = new ArrayList<>(list.size());
/*     */     
/* 226 */     for (JigsawBlockInfo jigsawBlockInfo : list) {
/* 227 */       StructureBlockInfo structureBlockInfo = jigsawBlockInfo.info;
/* 228 */       list2.add(jigsawBlockInfo.withInfo(new StructureBlockInfo(transform(structurePlacementData, structureBlockInfo.pos()).add((Vec3i)pos), structureBlockInfo.state.rotate(structurePlacementData.getRotation()), structureBlockInfo.nbt)));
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
/* 239 */     return list2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjectArrayList<StructureBlockInfo> getInfosForBlock(BlockPos pos, StructurePlacementData placementData, Block block, boolean transformed) {
/* 246 */     ObjectArrayList<StructureBlockInfo> objectArrayList = new ObjectArrayList();
/* 247 */     BlockBox blockBox = placementData.getBoundingBox();
/* 248 */     if (this.blockInfoLists.isEmpty()) {
/* 249 */       return objectArrayList;
/*     */     }
/* 251 */     for (StructureBlockInfo structureBlockInfo : placementData.getRandomBlockInfos(this.blockInfoLists, pos).getAllOf(block)) {
/* 252 */       BlockPos blockPos = transformed ? transform(placementData, structureBlockInfo.pos).add((Vec3i)pos) : structureBlockInfo.pos;
/* 253 */       if (blockBox != null && !blockBox.contains((Vec3i)blockPos))
/* 254 */         continue;  objectArrayList.add(new StructureBlockInfo(blockPos, structureBlockInfo.state.rotate(placementData.getRotation()), structureBlockInfo.nbt));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 260 */     return objectArrayList;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos transformBox(StructurePlacementData placementData1, BlockPos pos1, StructurePlacementData placementData2, BlockPos pos2) {
/* 265 */     BlockPos blockPos = transform(placementData1, pos1);
/* 266 */     BlockPos blockPos2 = transform(placementData2, pos2);
/* 267 */     return blockPos.subtract((Vec3i)blockPos2);
/*     */   }
/*     */   
/*     */   public static BlockPos transform(StructurePlacementData placementData, BlockPos pos) {
/* 271 */     return transformAround(pos, placementData.getMirror(), placementData.getRotation(), placementData.getPosition());
/*     */   }
/*     */   
/*     */   public boolean place(ServerWorldAccess world, BlockPos pos, BlockPos pivot, StructurePlacementData placementData, Random random, int flags) {
/* 275 */     if (this.blockInfoLists.isEmpty()) {
/* 276 */       return false;
/*     */     }
/* 278 */     List<StructureBlockInfo> list = placementData.getRandomBlockInfos(this.blockInfoLists, pos).getAll();
/* 279 */     if ((list.isEmpty() && (placementData.shouldIgnoreEntities() || this.entities.isEmpty())) || this.size.getX() < 1 || this.size.getY() < 1 || this.size.getZ() < 1)
/*     */     {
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
/* 416 */       return false; }  BlockBox blockBox = placementData.getBoundingBox(); List<BlockPos> list2 = Lists.newArrayListWithCapacity(placementData.shouldApplyWaterlogging() ? list.size() : 0); List<BlockPos> list3 = Lists.newArrayListWithCapacity(placementData.shouldApplyWaterlogging() ? list.size() : 0); List<Pair<BlockPos, NbtCompound>> list4 = Lists.newArrayListWithCapacity(list.size()); int i = Integer.MAX_VALUE; int j = Integer.MAX_VALUE; int k = Integer.MAX_VALUE; int l = Integer.MIN_VALUE; int m = Integer.MIN_VALUE; int n = Integer.MIN_VALUE; List<StructureBlockInfo> list5 = process(world, pos, pivot, placementData, list); ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER); try { for (StructureBlockInfo structureBlockInfo : list5) { BlockPos blockPos = structureBlockInfo.pos; if (blockBox != null && !blockBox.contains((Vec3i)blockPos)) continue;  FluidState fluidState = placementData.shouldApplyWaterlogging() ? world.getFluidState(blockPos) : null; BlockState blockState = structureBlockInfo.state.mirror(placementData.getMirror()).rotate(placementData.getRotation()); if (structureBlockInfo.nbt != null) world.setBlockState(blockPos, Blocks.BARRIER.getDefaultState(), 820);  if (world.setBlockState(blockPos, blockState, flags)) { i = Math.min(i, blockPos.getX()); j = Math.min(j, blockPos.getY()); k = Math.min(k, blockPos.getZ()); l = Math.max(l, blockPos.getX()); m = Math.max(m, blockPos.getY()); n = Math.max(n, blockPos.getZ()); list4.add(Pair.of(blockPos, structureBlockInfo.nbt)); if (structureBlockInfo.nbt != null) { BlockEntity blockEntity = world.getBlockEntity(blockPos); if (blockEntity != null) { if (blockEntity instanceof net.minecraft.inventory.LootableInventory)
/*     */                 structureBlockInfo.nbt.putLong("LootTableSeed", random.nextLong());  blockEntity.read(NbtReadView.create(logging.makeChild(blockEntity.getReporterContext()), (RegistryWrapper.WrapperLookup)world.getRegistryManager(), structureBlockInfo.nbt)); }  }  if (fluidState != null) { if (blockState.getFluidState().isStill()) { list3.add(blockPos); continue; }  if (blockState.getBlock() instanceof FluidFillable) { ((FluidFillable)blockState.getBlock()).tryFillWithFluid((WorldAccess)world, blockPos, blockState, fluidState); if (!fluidState.isStill())
/*     */                 list2.add(blockPos);  }  }  }  }  boolean bl = true; Direction[] directions = { Direction.UP, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST }; while (bl && !list2.isEmpty()) { bl = false; for (Iterator<BlockPos> iterator = list2.iterator(); iterator.hasNext(); ) { BlockPos blockPos2 = iterator.next(); FluidState fluidState2 = world.getFluidState(blockPos2); for (int o = 0; o < directions.length && !fluidState2.isStill(); o++) { BlockPos blockPos3 = blockPos2.offset(directions[o]); FluidState fluidState3 = world.getFluidState(blockPos3); if (fluidState3.isStill() && !list3.contains(blockPos3))
/*     */               fluidState2 = fluidState3;  }  if (fluidState2.isStill()) { BlockState blockState2 = world.getBlockState(blockPos2); Block block = blockState2.getBlock(); if (block instanceof FluidFillable) { ((FluidFillable)block).tryFillWithFluid((WorldAccess)world, blockPos2, blockState2, fluidState2); bl = true; iterator.remove(); }  }  }  }  if (i <= l) { if (!placementData.shouldUpdateNeighbors()) { BitSetVoxelSet bitSetVoxelSet = new BitSetVoxelSet(l - i + 1, m - j + 1, n - k + 1); int p = i; int q = j; int o = k; for (Pair<BlockPos, NbtCompound> pair : list4) { BlockPos blockPos4 = (BlockPos)pair.getFirst(); bitSetVoxelSet.set(blockPos4.getX() - p, blockPos4.getY() - q, blockPos4.getZ() - o); }  updateCorner((WorldAccess)world, flags, (VoxelSet)bitSetVoxelSet, p, q, o); }  for (Pair<BlockPos, NbtCompound> pair2 : list4) { BlockPos blockPos5 = (BlockPos)pair2.getFirst(); if (!placementData.shouldUpdateNeighbors()) { BlockState blockState2 = world.getBlockState(blockPos5); BlockState blockState3 = Block.postProcessState(blockState2, (WorldAccess)world, blockPos5); if (blockState2 != blockState3)
/*     */               world.setBlockState(blockPos5, blockState3, flags & 0xFFFFFFFE | 0x10);  world.updateNeighbors(blockPos5, blockState3.getBlock()); }  if (pair2.getSecond() != null) { BlockEntity blockEntity = world.getBlockEntity(blockPos5); if (blockEntity != null)
/*     */               blockEntity.markDirty();  }  }  }  if (!placementData.shouldIgnoreEntities())
/* 422 */         spawnEntities(world, pos, placementData.getMirror(), placementData.getRotation(), placementData.getPosition(), blockBox, placementData.shouldInitializeMobs(), (ErrorReporter)logging);  logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  return true; } public static void updateCorner(WorldAccess world, int flags, VoxelSet set, BlockPos startPos) { updateCorner(world, flags, set, startPos.getX(), startPos.getY(), startPos.getZ()); }
/*     */ 
/*     */   
/*     */   public static void updateCorner(WorldAccess world, int flags, VoxelSet set, int startX, int startY, int startZ) {
/* 426 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 427 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/* 428 */     set.forEachDirection((direction, x, y, z) -> {
/*     */           mutable.set(i + x, j + y, k + z);
/*     */           mutable2.set((Vec3i)mutable, direction);
/*     */           BlockState blockState = worldAccess.getBlockState((BlockPos)mutable);
/*     */           BlockState blockState2 = worldAccess.getBlockState((BlockPos)mutable2);
/*     */           BlockState blockState3 = blockState.getStateForNeighborUpdate((WorldView)worldAccess, (ScheduledTickView)worldAccess, (BlockPos)mutable, direction, (BlockPos)mutable2, blockState2, worldAccess.getRandom());
/*     */           if (blockState != blockState3) {
/*     */             worldAccess.setBlockState((BlockPos)mutable, blockState3, l & 0xFFFFFFFE);
/*     */           }
/*     */           BlockState blockState4 = blockState2.getStateForNeighborUpdate((WorldView)worldAccess, (ScheduledTickView)worldAccess, (BlockPos)mutable2, direction.getOpposite(), (BlockPos)mutable, blockState3, worldAccess.getRandom());
/*     */           if (blockState2 != blockState4) {
/*     */             worldAccess.setBlockState((BlockPos)mutable2, blockState4, l & 0xFFFFFFFE);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<StructureBlockInfo> process(ServerWorldAccess world, BlockPos pos, BlockPos pivot, StructurePlacementData placementData, List<StructureBlockInfo> infos) {
/* 448 */     List<StructureBlockInfo> list = new ArrayList<>();
/* 449 */     List<StructureBlockInfo> list2 = new ArrayList<>();
/*     */     
/* 451 */     for (StructureBlockInfo structureBlockInfo : infos) {
/* 452 */       BlockPos blockPos = transform(placementData, structureBlockInfo.pos).add((Vec3i)pos);
/*     */       
/* 454 */       StructureBlockInfo structureBlockInfo2 = new StructureBlockInfo(blockPos, structureBlockInfo.state, (structureBlockInfo.nbt != null) ? structureBlockInfo.nbt.copy() : null);
/*     */       
/* 456 */       Iterator<StructureProcessor> iterator = placementData.getProcessors().iterator();
/*     */       
/* 458 */       while (structureBlockInfo2 != null && iterator.hasNext()) {
/* 459 */         structureBlockInfo2 = ((StructureProcessor)iterator.next()).process((WorldView)world, pos, pivot, structureBlockInfo, structureBlockInfo2, placementData);
/*     */       }
/*     */       
/* 462 */       if (structureBlockInfo2 != null) {
/* 463 */         list2.add(structureBlockInfo2);
/* 464 */         list.add(structureBlockInfo);
/*     */       } 
/*     */     } 
/*     */     
/* 468 */     for (StructureProcessor structureProcessor : placementData.getProcessors()) {
/* 469 */       list2 = structureProcessor.reprocess(world, pos, pivot, list, list2, placementData);
/*     */     }
/*     */     
/* 472 */     return list2;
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
/*     */   private void spawnEntities(ServerWorldAccess world, BlockPos pos, BlockMirror mirror, BlockRotation rotation, BlockPos pivot, @Nullable BlockBox area, boolean initializeMobs, ErrorReporter errorReporter) {
/* 485 */     for (StructureEntityInfo structureEntityInfo : this.entities) {
/* 486 */       BlockPos blockPos = transformAround(structureEntityInfo.blockPos, mirror, rotation, pivot).add((Vec3i)pos);
/* 487 */       if (area != null && !area.contains((Vec3i)blockPos))
/* 488 */         continue;  NbtCompound nbtCompound = structureEntityInfo.nbt.copy();
/* 489 */       Vec3d vec3d = transformAround(structureEntityInfo.pos, mirror, rotation, pivot);
/* 490 */       Vec3d vec3d2 = vec3d.add(pos.getX(), pos.getY(), pos.getZ());
/* 491 */       NbtList nbtList = new NbtList();
/* 492 */       nbtList.add(NbtDouble.of(vec3d2.x));
/* 493 */       nbtList.add(NbtDouble.of(vec3d2.y));
/* 494 */       nbtList.add(NbtDouble.of(vec3d2.z));
/* 495 */       nbtCompound.put("Pos", (NbtElement)nbtList);
/* 496 */       nbtCompound.remove("UUID");
/* 497 */       getEntity(errorReporter, world, nbtCompound).ifPresent(entity -> {
/*     */             float f = entity.applyRotation(blockRotation);
/*     */             f += entity.applyMirror(blockMirror) - entity.getYaw();
/*     */             entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, f, entity.getPitch());
/*     */             if (bl && entity instanceof MobEntity) {
/*     */               ((MobEntity)entity).initialize(serverWorldAccess, serverWorldAccess.getLocalDifficulty(BlockPos.ofFloored((Position)vec3d)), SpawnReason.STRUCTURE, null);
/*     */             }
/*     */             serverWorldAccess.spawnEntityAndPassengers(entity);
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Entity> getEntity(ErrorReporter errorReporter, ServerWorldAccess world, NbtCompound nbt) {
/*     */     try {
/* 513 */       return EntityType.getEntityFromData(NbtReadView.create(errorReporter, (RegistryWrapper.WrapperLookup)world.getRegistryManager(), nbt), (World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 514 */     } catch (Exception exception) {
/* 515 */       return Optional.empty();
/*     */     } 
/*     */   }
/*     */   
/*     */   public Vec3i getRotatedSize(BlockRotation rotation) {
/* 520 */     switch (null.field_15594[rotation.ordinal()]) {
/*     */       case 1:
/*     */       case 2:
/* 523 */         return new Vec3i(this.size.getZ(), this.size.getY(), this.size.getX());
/*     */     } 
/* 525 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockPos transformAround(BlockPos pos, BlockMirror mirror, BlockRotation rotation, BlockPos pivot) {
/* 530 */     int i = pos.getX();
/* 531 */     int j = pos.getY();
/* 532 */     int k = pos.getZ();
/* 533 */     boolean bl = true;
/* 534 */     switch (null.field_15593[mirror.ordinal()]) {
/*     */       case 1:
/* 536 */         k = -k;
/*     */         break;
/*     */       case 2:
/* 539 */         i = -i;
/*     */         break;
/*     */       default:
/* 542 */         bl = false;
/*     */         break;
/*     */     } 
/* 545 */     int l = pivot.getX();
/* 546 */     int m = pivot.getZ();
/* 547 */     switch (null.field_15594[rotation.ordinal()])
/*     */     
/*     */     { 
/*     */ 
/*     */       
/*     */       case 3:
/* 553 */         return new BlockPos(l + l - i, j, m + m - k);
/*     */       case 1: return new BlockPos(l - m + k, j, l + m - i);
/* 555 */       case 2: return new BlockPos(l + m - k, j, m - l + i); }  return bl ? new BlockPos(i, j, k) : pos;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Vec3d transformAround(Vec3d point, BlockMirror mirror, BlockRotation rotation, BlockPos pivot) {
/* 560 */     double d = point.x;
/* 561 */     double e = point.y;
/* 562 */     double f = point.z;
/* 563 */     boolean bl = true;
/* 564 */     switch (null.field_15593[mirror.ordinal()]) {
/*     */       case 1:
/* 566 */         f = 1.0D - f;
/*     */         break;
/*     */       case 2:
/* 569 */         d = 1.0D - d;
/*     */         break;
/*     */       default:
/* 572 */         bl = false;
/*     */         break;
/*     */     } 
/* 575 */     int i = pivot.getX();
/* 576 */     int j = pivot.getZ();
/* 577 */     switch (null.field_15594[rotation.ordinal()])
/*     */     
/*     */     { 
/*     */ 
/*     */       
/*     */       case 3:
/* 583 */         return new Vec3d((i + i + 1) - d, e, (j + j + 1) - f);
/*     */       case 1: return new Vec3d((i - j) + f, e, (i + j + 1) - d);
/* 585 */       case 2: return new Vec3d((i + j + 1) - f, e, (j - i) + d); }  return bl ? new Vec3d(d, e, f) : point;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos offsetByTransformedSize(BlockPos pos, BlockMirror mirror, BlockRotation rotation) {
/* 590 */     return applyTransformedOffset(pos, mirror, rotation, getSize().getX(), getSize().getZ());
/*     */   }
/*     */   
/*     */   public static BlockPos applyTransformedOffset(BlockPos pos, BlockMirror mirror, BlockRotation rotation, int offsetX, int offsetZ) {
/* 594 */     offsetX--;
/* 595 */     offsetZ--;
/* 596 */     int i = (mirror == BlockMirror.FRONT_BACK) ? offsetX : 0;
/* 597 */     int j = (mirror == BlockMirror.LEFT_RIGHT) ? offsetZ : 0;
/* 598 */     BlockPos blockPos = pos;
/* 599 */     switch (null.field_15594[rotation.ordinal()])
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 4:
/* 610 */         blockPos = pos.add(i, 0, j); break;
/*     */       case 2: blockPos = pos.add(offsetZ - j, 0, i); break;
/*     */       case 3: blockPos = pos.add(offsetX - i, 0, offsetZ - j); break;
/* 613 */       case 1: blockPos = pos.add(j, 0, offsetX - i); break; }  return blockPos;
/*     */   }
/*     */   
/*     */   public BlockBox calculateBoundingBox(StructurePlacementData placementData, BlockPos pos) {
/* 617 */     return calculateBoundingBox(pos, placementData.getRotation(), placementData.getPosition(), placementData.getMirror());
/*     */   }
/*     */   
/*     */   public BlockBox calculateBoundingBox(BlockPos pos, BlockRotation rotation, BlockPos pivot, BlockMirror mirror) {
/* 621 */     return createBox(pos, rotation, pivot, mirror, this.size);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   protected static BlockBox createBox(BlockPos pos, BlockRotation rotation, BlockPos pivot, BlockMirror mirror, Vec3i dimensions) {
/* 626 */     Vec3i vec3i = dimensions.add(-1, -1, -1);
/* 627 */     BlockPos blockPos = transformAround(BlockPos.ORIGIN, mirror, rotation, pivot);
/* 628 */     BlockPos blockPos2 = transformAround(BlockPos.ORIGIN.add(vec3i), mirror, rotation, pivot);
/* 629 */     return BlockBox.create((Vec3i)blockPos, (Vec3i)blockPos2).move((Vec3i)pos);
/*     */   }
/*     */   
/*     */   public NbtCompound writeNbt(NbtCompound nbt) {
/* 633 */     if (this.blockInfoLists.isEmpty()) {
/* 634 */       nbt.put("blocks", (NbtElement)new NbtList());
/* 635 */       nbt.put("palette", (NbtElement)new NbtList());
/*     */     } else {
/* 637 */       List<Palette> list = Lists.newArrayList();
/* 638 */       Palette palette = new Palette();
/* 639 */       list.add(palette);
/*     */       
/* 641 */       for (int i = 1; i < this.blockInfoLists.size(); i++) {
/* 642 */         list.add(new Palette());
/*     */       }
/*     */       
/* 645 */       NbtList nbtList = new NbtList();
/* 646 */       List<StructureBlockInfo> list2 = ((PalettedBlockInfoList)this.blockInfoLists.get(0)).getAll();
/*     */       
/* 648 */       for (int j = 0; j < list2.size(); j++) {
/* 649 */         StructureBlockInfo structureBlockInfo = list2.get(j);
/* 650 */         NbtCompound nbtCompound = new NbtCompound();
/* 651 */         nbtCompound.put("pos", (NbtElement)createNbtIntList(new int[] { structureBlockInfo.pos.getX(), structureBlockInfo.pos.getY(), structureBlockInfo.pos.getZ() }));
/* 652 */         int k = palette.getId(structureBlockInfo.state);
/* 653 */         nbtCompound.putInt("state", k);
/* 654 */         if (structureBlockInfo.nbt != null) {
/* 655 */           nbtCompound.put("nbt", (NbtElement)structureBlockInfo.nbt);
/*     */         }
/*     */         
/* 658 */         nbtList.add(nbtCompound);
/*     */         
/* 660 */         for (int l = 1; l < this.blockInfoLists.size(); l++) {
/* 661 */           Palette palette2 = list.get(l);
/* 662 */           palette2.set(((StructureBlockInfo)((PalettedBlockInfoList)this.blockInfoLists.get(l)).getAll().get(j)).state, k);
/*     */         } 
/*     */       } 
/*     */       
/* 666 */       nbt.put("blocks", (NbtElement)nbtList);
/* 667 */       if (list.size() == 1) {
/* 668 */         NbtList nbtList2 = new NbtList();
/*     */         
/* 670 */         for (BlockState blockState : palette) {
/* 671 */           nbtList2.add(NbtHelper.fromBlockState(blockState));
/*     */         }
/*     */         
/* 674 */         nbt.put("palette", (NbtElement)nbtList2);
/*     */       } else {
/* 676 */         NbtList nbtList2 = new NbtList();
/*     */         
/* 678 */         for (Palette palette3 : list) {
/* 679 */           NbtList nbtList3 = new NbtList();
/*     */           
/* 681 */           for (BlockState blockState2 : palette3) {
/* 682 */             nbtList3.add(NbtHelper.fromBlockState(blockState2));
/*     */           }
/*     */           
/* 685 */           nbtList2.add(nbtList3);
/*     */         } 
/*     */         
/* 688 */         nbt.put("palettes", (NbtElement)nbtList2);
/*     */       } 
/*     */     } 
/*     */     
/* 692 */     NbtList nbtList4 = new NbtList();
/*     */     
/* 694 */     for (StructureEntityInfo structureEntityInfo : this.entities) {
/* 695 */       NbtCompound nbtCompound2 = new NbtCompound();
/* 696 */       nbtCompound2.put("pos", (NbtElement)createNbtDoubleList(new double[] { structureEntityInfo.pos.x, structureEntityInfo.pos.y, structureEntityInfo.pos.z }));
/* 697 */       nbtCompound2.put("blockPos", (NbtElement)createNbtIntList(new int[] { structureEntityInfo.blockPos.getX(), structureEntityInfo.blockPos.getY(), structureEntityInfo.blockPos.getZ() }));
/*     */ 
/*     */       
/* 700 */       if (structureEntityInfo.nbt != null) {
/* 701 */         nbtCompound2.put("nbt", (NbtElement)structureEntityInfo.nbt);
/*     */       }
/*     */       
/* 704 */       nbtList4.add(nbtCompound2);
/*     */     } 
/*     */     
/* 707 */     nbt.put("entities", (NbtElement)nbtList4);
/* 708 */     nbt.put("size", (NbtElement)createNbtIntList(new int[] { this.size.getX(), this.size.getY(), this.size.getZ() }));
/* 709 */     return NbtHelper.putDataVersion(nbt);
/*     */   }
/*     */   
/*     */   public void readNbt(RegistryEntryLookup<Block> blockLookup, NbtCompound nbt) {
/* 713 */     this.blockInfoLists.clear();
/* 714 */     this.entities.clear();
/* 715 */     NbtList nbtList = nbt.getListOrEmpty("size");
/* 716 */     this.size = new Vec3i(nbtList.getInt(0, 0), nbtList.getInt(1, 0), nbtList.getInt(2, 0));
/* 717 */     NbtList nbtList2 = nbt.getListOrEmpty("blocks");
/* 718 */     Optional<NbtList> optional = nbt.getList("palettes");
/* 719 */     if (optional.isPresent()) {
/* 720 */       for (int i = 0; i < ((NbtList)optional.get()).size(); i++) {
/* 721 */         loadPalettedBlockInfo(blockLookup, ((NbtList)optional.get()).getListOrEmpty(i), nbtList2);
/*     */       }
/*     */     } else {
/* 724 */       loadPalettedBlockInfo(blockLookup, nbt.getListOrEmpty("palette"), nbtList2);
/*     */     } 
/*     */     
/* 727 */     nbt.getListOrEmpty("entities").streamCompounds().forEach(nbtx -> {
/*     */           NbtList nbtList = nbtx.getListOrEmpty("pos");
/*     */           Vec3d vec3d = new Vec3d(nbtList.getDouble(0, 0.0D), nbtList.getDouble(1, 0.0D), nbtList.getDouble(2, 0.0D));
/*     */           NbtList nbtList2 = nbtx.getListOrEmpty("blockPos");
/*     */           BlockPos blockPos = new BlockPos(nbtList2.getInt(0, 0), nbtList2.getInt(1, 0), nbtList2.getInt(2, 0));
/*     */           nbtx.getCompound("nbt").ifPresent(());
/*     */         });
/*     */   }
/*     */   
/*     */   private void loadPalettedBlockInfo(RegistryEntryLookup<Block> blockLookup, NbtList palette, NbtList blocks) {
/* 737 */     Palette palette2 = new Palette();
/*     */     
/* 739 */     for (int i = 0; i < palette.size(); i++) {
/* 740 */       palette2.set(NbtHelper.toBlockState(blockLookup, palette.getCompoundOrEmpty(i)), i);
/*     */     }
/*     */     
/* 743 */     List<StructureBlockInfo> list = Lists.newArrayList();
/* 744 */     List<StructureBlockInfo> list2 = Lists.newArrayList();
/* 745 */     List<StructureBlockInfo> list3 = Lists.newArrayList();
/* 746 */     blocks.streamCompounds().forEach(nbt -> {
/*     */           NbtList nbtList = nbt.getListOrEmpty("pos");
/*     */           BlockPos blockPos = new BlockPos(nbtList.getInt(0, 0), nbtList.getInt(1, 0), nbtList.getInt(2, 0));
/*     */           BlockState blockState = palette.getState(nbt.getInt("state", 0));
/*     */           NbtCompound nbtCompound = nbt.getCompound("nbt").orElse(null);
/*     */           StructureBlockInfo structureBlockInfo = new StructureBlockInfo(blockPos, blockState, nbtCompound);
/*     */           categorize(structureBlockInfo, list, list2, list3);
/*     */         });
/* 754 */     List<StructureBlockInfo> list4 = combineSorted(list, list2, list3);
/* 755 */     this.blockInfoLists.add(new PalettedBlockInfoList(list4));
/*     */   }
/*     */   
/*     */   private NbtList createNbtIntList(int... ints) {
/* 759 */     NbtList nbtList = new NbtList();
/*     */     
/* 761 */     for (int i : ints) {
/* 762 */       nbtList.add(NbtInt.of(i));
/*     */     }
/*     */     
/* 765 */     return nbtList;
/*     */   }
/*     */   
/*     */   private NbtList createNbtDoubleList(double... doubles) {
/* 769 */     NbtList nbtList = new NbtList();
/*     */     
/* 771 */     for (double d : doubles) {
/* 772 */       nbtList.add(NbtDouble.of(d));
/*     */     }
/*     */     
/* 775 */     return nbtList;
/*     */   }
/*     */   
/*     */   public static JigsawBlockEntity.Joint readJoint(NbtCompound nbt, BlockState state) {
/* 779 */     return nbt.get("joint", (Codec)JigsawBlockEntity.Joint.CODEC).orElseGet(() -> getJointFromFacing(blockState));
/*     */   }
/*     */   
/*     */   public static JigsawBlockEntity.Joint getJointFromFacing(BlockState state) {
/* 783 */     return JigsawBlock.getFacing(state).getAxis().isHorizontal() ? JigsawBlockEntity.Joint.ALIGNED : JigsawBlockEntity.Joint.ROLLABLE;
/*     */   }
/*     */   
/*     */   public static final class JigsawBlockInfo
/*     */     extends Record {
/*     */     final StructureTemplate.StructureBlockInfo info;
/*     */     private final JigsawBlockEntity.Joint jointType;
/*     */     private final Identifier name;
/*     */     private final RegistryKey<StructurePool> pool;
/*     */     private final Identifier target;
/*     */     private final int placementPriority;
/*     */     private final int selectionPriority;
/*     */     
/*     */     public static JigsawBlockInfo of(StructureTemplate.StructureBlockInfo structureBlockInfo) {
/* 797 */       NbtCompound nbtCompound = Objects.<NbtCompound>requireNonNull(structureBlockInfo.nbt(), () -> String.valueOf(structureBlockInfo) + " nbt was null");
/* 798 */       return new JigsawBlockInfo(structureBlockInfo, 
/*     */           
/* 800 */           StructureTemplate.readJoint(nbtCompound, structureBlockInfo.state()), nbtCompound
/* 801 */           .get("name", Identifier.CODEC).orElse(JigsawBlockEntity.DEFAULT_NAME), nbtCompound
/* 802 */           .get("pool", JigsawBlockEntity.STRUCTURE_POOL_KEY_CODEC).orElse(StructurePools.EMPTY), nbtCompound
/* 803 */           .get("target", Identifier.CODEC).orElse(JigsawBlockEntity.DEFAULT_NAME), nbtCompound
/* 804 */           .getInt("placement_priority", 0), nbtCompound
/* 805 */           .getInt("selection_priority", 0));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String toString() {
/* 811 */       return String.format(Locale.ROOT, "<JigsawBlockInfo | %s | %s | name: %s | pool: %s | target: %s | placement: %d | selection: %d | %s>", new Object[] { this.info.pos, this.info.state, this.name, this.pool.getValue(), this.target, Integer.valueOf(this.placementPriority), Integer.valueOf(this.selectionPriority), this.info.nbt });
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
/*     */     public JigsawBlockInfo withInfo(StructureTemplate.StructureBlockInfo structureBlockInfo) {
/* 826 */       return new JigsawBlockInfo(structureBlockInfo, this.jointType, this.name, this.pool, this.target, this.placementPriority, this.selectionPriority);
/*     */     }
/*     */     public JigsawBlockInfo(StructureTemplate.StructureBlockInfo structureBlockInfo, JigsawBlockEntity.Joint joint, Identifier identifier, RegistryKey<StructurePool> registryKey, Identifier identifier2, int i, int j) { this.info = structureBlockInfo; this.jointType = joint; this.name = identifier; this.pool = registryKey; this.target = identifier2; this.placementPriority = i;
/*     */       this.selectionPriority = j; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureTemplate$JigsawBlockInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/StructureTemplate$JigsawBlockInfo; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureTemplate$JigsawBlockInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/structure/StructureTemplate$JigsawBlockInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public StructureTemplate.StructureBlockInfo info() { return this.info; }
/*     */     public JigsawBlockEntity.Joint jointType() { return this.jointType; }
/*     */     public Identifier name() { return this.name; } public RegistryKey<StructurePool> pool() { return this.pool; } public Identifier target() { return this.target; } public int placementPriority() { return this.placementPriority; } public int selectionPriority() { return this.selectionPriority; }
/*     */   } private static class Palette implements Iterable<BlockState>
/*     */   {
/* 837 */     public static final BlockState AIR = Blocks.AIR.getDefaultState(); private final IdList<BlockState> ids = new IdList(16); private int currentIndex; public int getId(BlockState state) { int i = this.ids.getRawId(state);
/* 838 */       if (i == -1) {
/* 839 */         i = this.currentIndex++;
/* 840 */         this.ids.set(state, i);
/*     */       } 
/*     */       
/* 843 */       return i; }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public BlockState getState(int id) {
/* 848 */       BlockState blockState = (BlockState)this.ids.get(id);
/* 849 */       return (blockState == null) ? AIR : blockState;
/*     */     }
/*     */     
/*     */     public Iterator<BlockState> iterator() {
/* 853 */       return this.ids.iterator();
/*     */     }
/*     */     
/*     */     public void set(BlockState state, int id) {
/* 857 */       this.ids.set(state, id);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class PalettedBlockInfoList {
/*     */     private final List<StructureTemplate.StructureBlockInfo> infos;
/*     */     private final Map<Block, List<StructureTemplate.StructureBlockInfo>> blockToInfos;
/*     */     @Nullable
/*     */     private List<StructureTemplate.JigsawBlockInfo> jigsawBlockInfos;
/*     */     
/*     */     PalettedBlockInfoList(List<StructureTemplate.StructureBlockInfo> infos) {
/* 868 */       this.blockToInfos = Maps.newHashMap(); this.infos = infos;
/*     */     }
/*     */     
/*     */     public List<StructureTemplate.JigsawBlockInfo> getOrCreateJigsawBlockInfos() {
/* 872 */       if (this.jigsawBlockInfos == null) {
/* 873 */         this.jigsawBlockInfos = getAllOf(Blocks.JIGSAW).stream().map(StructureTemplate.JigsawBlockInfo::of).toList();
/*     */       }
/*     */       
/* 876 */       return this.jigsawBlockInfos;
/*     */     }
/*     */     
/*     */     public List<StructureTemplate.StructureBlockInfo> getAll() {
/* 880 */       return this.infos;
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
/*     */     public List<StructureTemplate.StructureBlockInfo> getAllOf(Block block) {
/* 905 */       return this.blockToInfos.computeIfAbsent(block, block2 -> (List)this.infos.stream().filter(()).collect(Collectors.toList()));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class StructureBlockInfo extends Record {
/*     */     final BlockPos pos;
/*     */     final BlockState state;
/*     */     @Nullable
/*     */     final NbtCompound nbt;
/*     */     
/*     */     public StructureBlockInfo(BlockPos pos, BlockState state, @Nullable NbtCompound nbt) {
/*     */       this.pos = pos;
/*     */       this.state = state;
/*     */       this.nbt = nbt;
/*     */     }
/*     */     
/*     */     public String toString() {
/*     */       return String.format(Locale.ROOT, "<StructureBlockInfo | %s | %s | %s>", new Object[] { this.pos, this.state, this.nbt });
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureTemplate$StructureBlockInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/StructureTemplate$StructureBlockInfo;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureTemplate$StructureBlockInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/structure/StructureTemplate$StructureBlockInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockPos pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public BlockState state() {
/*     */       return this.state;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public NbtCompound nbt() {
/*     */       return this.nbt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class StructureEntityInfo {
/*     */     public final Vec3d pos;
/*     */     public final BlockPos blockPos;
/*     */     public final NbtCompound nbt;
/*     */     
/*     */     public StructureEntityInfo(Vec3d pos, BlockPos blockPos, NbtCompound nbt) {
/*     */       this.pos = pos;
/*     */       this.blockPos = blockPos;
/*     */       this.nbt = nbt;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureTemplate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */