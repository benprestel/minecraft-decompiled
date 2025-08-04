/*     */ package net.minecraft.structure.pool;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.JigsawBlock;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.structure.JigsawJunction;
/*     */ import net.minecraft.structure.PoolStructurePiece;
/*     */ import net.minecraft.structure.StructureLiquidSettings;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.structure.StructurePiecesCollector;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasLookup;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.PriorityIterator;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.structure.DimensionPadding;
/*     */ import net.minecraft.world.gen.structure.JigsawStructure;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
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
/*     */ public class StructurePoolBasedGenerator
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int HEIGHT_NOT_SET = -2147483648;
/*     */   
/*     */   public static Optional<Structure.StructurePosition> generate(Structure.Context context, RegistryEntry<StructurePool> structurePool, Optional<Identifier> id, int size, BlockPos pos, boolean useExpansionHack, Optional<Heightmap.Type> projectStartToHeightmap, int maxDistanceFromCenter, StructurePoolAliasLookup aliasLookup, DimensionPadding dimensionPadding, StructureLiquidSettings liquidSettings) {
/*     */     BlockPos blockPos;
/*  64 */     DynamicRegistryManager dynamicRegistryManager = context.dynamicRegistryManager();
/*  65 */     ChunkGenerator chunkGenerator = context.chunkGenerator();
/*  66 */     StructureTemplateManager structureTemplateManager = context.structureTemplateManager();
/*  67 */     HeightLimitView heightLimitView = context.world();
/*  68 */     ChunkRandom chunkRandom = context.random();
/*  69 */     Registry<StructurePool> registry = dynamicRegistryManager.getOrThrow(RegistryKeys.TEMPLATE_POOL);
/*  70 */     BlockRotation blockRotation = BlockRotation.random((Random)chunkRandom);
/*     */ 
/*     */     
/*  73 */     StructurePool structurePool2 = structurePool.getKey().flatMap(key -> registry.getOptionalValue(structurePoolAliasLookup.lookup(key))).orElse((StructurePool)structurePool.value());
/*  74 */     StructurePoolElement structurePoolElement = structurePool2.getRandomElement((Random)chunkRandom);
/*  75 */     if (structurePoolElement == EmptyPoolElement.INSTANCE) {
/*  76 */       return Optional.empty();
/*     */     }
/*     */     
/*  79 */     if (id.isPresent()) {
/*  80 */       Identifier identifier = id.get();
/*  81 */       Optional<BlockPos> optional = findStartingJigsawPos(structurePoolElement, identifier, pos, blockRotation, structureTemplateManager, chunkRandom);
/*  82 */       if (optional.isEmpty()) {
/*     */         
/*  84 */         LOGGER.error("No starting jigsaw {} found in start pool {}", identifier, structurePool.getKey().map(key -> key.getValue().toString()).orElse("<unregistered>"));
/*     */         
/*  86 */         return Optional.empty();
/*     */       } 
/*     */       
/*  89 */       blockPos = optional.get();
/*     */     } else {
/*  91 */       blockPos = pos;
/*     */     } 
/*     */     
/*  94 */     BlockPos blockPos1 = blockPos.subtract((Vec3i)pos);
/*  95 */     BlockPos blockPos2 = pos.subtract((Vec3i)blockPos1);
/*     */     
/*  97 */     PoolStructurePiece poolStructurePiece = new PoolStructurePiece(structureTemplateManager, structurePoolElement, blockPos2, structurePoolElement.getGroundLevelDelta(), blockRotation, structurePoolElement.getBoundingBox(structureTemplateManager, blockPos2, blockRotation), liquidSettings);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     BlockBox blockBox = poolStructurePiece.getBoundingBox();
/* 106 */     int i = (blockBox.getMaxX() + blockBox.getMinX()) / 2;
/* 107 */     int j = (blockBox.getMaxZ() + blockBox.getMinZ()) / 2;
/*     */ 
/*     */     
/* 110 */     int k = projectStartToHeightmap.isEmpty() ? blockPos2.getY() : (pos.getY() + chunkGenerator.getHeightOnGround(i, j, projectStartToHeightmap.get(), heightLimitView, context.noiseConfig()));
/* 111 */     int l = blockBox.getMinY() + poolStructurePiece.getGroundLevelDelta();
/* 112 */     poolStructurePiece.translate(0, k - l, 0);
/* 113 */     if (method_65173(heightLimitView, dimensionPadding, poolStructurePiece.getBoundingBox())) {
/* 114 */       LOGGER.debug("Center piece {} with bounding box {} does not fit dimension padding {}", new Object[] { structurePoolElement, poolStructurePiece.getBoundingBox(), dimensionPadding });
/*     */ 
/*     */       
/* 117 */       return Optional.empty();
/*     */     } 
/* 119 */     int m = k + blockPos1.getY();
/*     */ 
/*     */     
/* 122 */     return Optional.of(new Structure.StructurePosition(new BlockPos(i, m, j), collector -> {
/*     */             List<PoolStructurePiece> list = Lists.newArrayList();
/*     */             list.add(poolStructurePiece);
/*     */             if (i <= 0) {
/*     */               return;
/*     */             }
/*     */             Box box = new Box((j - k), Math.max(l - k, heightLimitView.getBottomY() + dimensionPadding.bottom()), (m - k), (j + k + 1), Math.min(l + k + 1, heightLimitView.getTopYInclusive() + 1 - dimensionPadding.top()), (m + k + 1));
/*     */             VoxelShape voxelShape = VoxelShapes.combineAndSimplify(VoxelShapes.cuboid(box), VoxelShapes.cuboid(Box.from(blockBox)), BooleanBiFunction.ONLY_FIRST);
/*     */             generate(context.noiseConfig(), i, bl, chunkGenerator, structureTemplateManager, heightLimitView, (Random)chunkRandom, registry, poolStructurePiece, list, voxelShape, structurePoolAliasLookup, structureLiquidSettings);
/*     */             Objects.requireNonNull(collector);
/*     */             list.forEach(collector::addPiece);
/*     */           }));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean method_65173(HeightLimitView heightLimitView, DimensionPadding dimensionPadding, BlockBox blockBox) {
/* 161 */     if (dimensionPadding == DimensionPadding.NONE) {
/* 162 */       return false;
/*     */     }
/* 164 */     int i = heightLimitView.getBottomY() + dimensionPadding.bottom();
/* 165 */     int j = heightLimitView.getTopYInclusive() - dimensionPadding.top();
/* 166 */     return (blockBox.getMinY() < i || blockBox.getMaxY() > j);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<BlockPos> findStartingJigsawPos(StructurePoolElement pool, Identifier id, BlockPos pos, BlockRotation rotation, StructureTemplateManager structureManager, ChunkRandom random) {
/* 173 */     List<StructureTemplate.JigsawBlockInfo> list = pool.getStructureBlockInfos(structureManager, pos, rotation, (Random)random); for (StructureTemplate.JigsawBlockInfo jigsawBlockInfo : list) {
/* 174 */       if (id.equals(jigsawBlockInfo.name())) {
/* 175 */         return Optional.of(jigsawBlockInfo.info().pos());
/*     */       }
/*     */     } 
/*     */     
/* 179 */     return Optional.empty();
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
/*     */   private static void generate(NoiseConfig noiseConfig, int maxSize, boolean modifyBoundingBox, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, HeightLimitView heightLimitView, Random random, Registry<StructurePool> structurePoolRegistry, PoolStructurePiece firstPiece, List<PoolStructurePiece> pieces, VoxelShape pieceShape, StructurePoolAliasLookup aliasLookup, StructureLiquidSettings liquidSettings) {
/* 198 */     StructurePoolGenerator structurePoolGenerator = new StructurePoolGenerator(structurePoolRegistry, maxSize, chunkGenerator, structureTemplateManager, pieces, random);
/*     */     
/* 200 */     structurePoolGenerator.generatePiece(firstPiece, new MutableObject(pieceShape), 0, modifyBoundingBox, heightLimitView, noiseConfig, aliasLookup, liquidSettings);
/*     */ 
/*     */ 
/*     */     
/* 204 */     while (structurePoolGenerator.structurePieces.hasNext()) {
/* 205 */       ShapedPoolStructurePiece shapedPoolStructurePiece = (ShapedPoolStructurePiece)structurePoolGenerator.structurePieces.next();
/* 206 */       structurePoolGenerator.generatePiece(shapedPoolStructurePiece.piece, shapedPoolStructurePiece.pieceShape, shapedPoolStructurePiece.depth, modifyBoundingBox, heightLimitView, noiseConfig, aliasLookup, liquidSettings);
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
/*     */   public static boolean generate(ServerWorld world, RegistryEntry<StructurePool> structurePool, Identifier id, int size, BlockPos pos, boolean keepJigsaws) {
/* 220 */     ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
/* 221 */     StructureTemplateManager structureTemplateManager = world.getStructureTemplateManager();
/* 222 */     StructureAccessor structureAccessor = world.getStructureAccessor();
/* 223 */     Random random = world.getRandom();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     Structure.Context context = new Structure.Context(world.getRegistryManager(), chunkGenerator, chunkGenerator.getBiomeSource(), world.getChunkManager().getNoiseConfig(), structureTemplateManager, world.getSeed(), new ChunkPos(pos), (HeightLimitView)world, biome -> true);
/*     */ 
/*     */     
/* 236 */     Optional<Structure.StructurePosition> optional = generate(context, structurePool, Optional.of(id), size, pos, false, Optional.empty(), 128, StructurePoolAliasLookup.EMPTY, JigsawStructure.DEFAULT_DIMENSION_PADDING, JigsawStructure.DEFAULT_LIQUID_SETTINGS);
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
/* 248 */     if (optional.isPresent()) {
/* 249 */       StructurePiecesCollector structurePiecesCollector = ((Structure.StructurePosition)optional.get()).generate();
/*     */       
/* 251 */       for (StructurePiece structurePiece : structurePiecesCollector.toList().pieces()) {
/* 252 */         if (structurePiece instanceof PoolStructurePiece) { PoolStructurePiece poolStructurePiece = (PoolStructurePiece)structurePiece;
/* 253 */           poolStructurePiece.generate((StructureWorldAccess)world, structureAccessor, chunkGenerator, random, BlockBox.infinite(), pos, keepJigsaws); }
/*     */       
/*     */       } 
/*     */       
/* 257 */       return true;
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
/* 456 */     return false;
/*     */   }
/*     */   
/*     */   private static final class StructurePoolGenerator {
/*     */     private final Registry<StructurePool> registry;
/*     */     private final int maxSize;
/*     */     private final ChunkGenerator chunkGenerator;
/*     */     private final StructureTemplateManager structureTemplateManager;
/*     */     private final List<? super PoolStructurePiece> children;
/*     */     private final Random random;
/*     */     final PriorityIterator<StructurePoolBasedGenerator.ShapedPoolStructurePiece> structurePieces;
/*     */     
/*     */     StructurePoolGenerator(Registry<StructurePool> registry, int maxSize, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, List<? super PoolStructurePiece> children, Random random) {
/*     */       this.structurePieces = new PriorityIterator();
/*     */       this.registry = registry;
/*     */       this.maxSize = maxSize;
/*     */       this.chunkGenerator = chunkGenerator;
/*     */       this.structureTemplateManager = structureTemplateManager;
/*     */       this.children = children;
/*     */       this.random = random;
/*     */     }
/*     */     
/*     */     void generatePiece(PoolStructurePiece piece, MutableObject<VoxelShape> pieceShape, int depth, boolean modifyBoundingBox, HeightLimitView world, NoiseConfig noiseConfig, StructurePoolAliasLookup aliasLookup, StructureLiquidSettings liquidSettings) {
/*     */       StructurePoolElement structurePoolElement = piece.getPoolElement();
/*     */       BlockPos blockPos = piece.getPos();
/*     */       BlockRotation blockRotation = piece.getRotation();
/*     */       StructurePool.Projection projection = structurePoolElement.getProjection();
/*     */       boolean bl = (projection == StructurePool.Projection.RIGID);
/*     */       MutableObject<VoxelShape> mutableObject = new MutableObject();
/*     */       BlockBox blockBox = piece.getBoundingBox();
/*     */       int i = blockBox.getMinY();
/*     */       for (StructureTemplate.JigsawBlockInfo jigsawBlockInfo : structurePoolElement.getStructureBlockInfos(this.structureTemplateManager, blockPos, blockRotation, this.random)) {
/*     */         MutableObject<VoxelShape> mutableObject2;
/*     */         StructureTemplate.StructureBlockInfo structureBlockInfo = jigsawBlockInfo.info();
/*     */         Direction direction = JigsawBlock.getFacing(structureBlockInfo.state());
/*     */         BlockPos blockPos2 = structureBlockInfo.pos();
/*     */         BlockPos blockPos3 = blockPos2.offset(direction);
/*     */         int j = blockPos2.getY() - i;
/*     */         int k = Integer.MIN_VALUE;
/*     */         RegistryKey<StructurePool> registryKey = aliasLookup.lookup(jigsawBlockInfo.pool());
/*     */         Optional<? extends RegistryEntry<StructurePool>> optional = this.registry.getOptional(registryKey);
/*     */         if (optional.isEmpty()) {
/*     */           StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent pool: {}", registryKey.getValue());
/*     */           continue;
/*     */         } 
/*     */         RegistryEntry<StructurePool> registryEntry = optional.get();
/*     */         if (((StructurePool)registryEntry.value()).getElementCount() == 0 && !registryEntry.matchesKey(StructurePools.EMPTY)) {
/*     */           StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent pool: {}", registryKey.getValue());
/*     */           continue;
/*     */         } 
/*     */         RegistryEntry<StructurePool> registryEntry2 = ((StructurePool)registryEntry.value()).getFallback();
/*     */         if (((StructurePool)registryEntry2.value()).getElementCount() == 0 && !registryEntry2.matchesKey(StructurePools.EMPTY)) {
/*     */           StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent fallback pool: {}", registryEntry2.getKey().map(key -> key.getValue().toString()).orElse("<unregistered>"));
/*     */           continue;
/*     */         } 
/*     */         boolean bl2 = blockBox.contains((Vec3i)blockPos3);
/*     */         if (bl2) {
/*     */           mutableObject2 = mutableObject;
/*     */           if (mutableObject.getValue() == null)
/*     */             mutableObject.setValue(VoxelShapes.cuboid(Box.from(blockBox))); 
/*     */         } else {
/*     */           mutableObject2 = pieceShape;
/*     */         } 
/*     */         List<StructurePoolElement> list = Lists.newArrayList();
/*     */         if (depth != this.maxSize)
/*     */           list.addAll(((StructurePool)registryEntry.value()).getElementIndicesInRandomOrder(this.random)); 
/*     */         list.addAll(((StructurePool)registryEntry2.value()).getElementIndicesInRandomOrder(this.random));
/*     */         int l = jigsawBlockInfo.placementPriority();
/*     */         for (StructurePoolElement structurePoolElement2 : list) {
/*     */           if (structurePoolElement2 == EmptyPoolElement.INSTANCE)
/*     */             break; 
/*     */           for (BlockRotation blockRotation2 : BlockRotation.randomRotationOrder(this.random)) {
/*     */             int m;
/*     */             List<StructureTemplate.JigsawBlockInfo> list2 = structurePoolElement2.getStructureBlockInfos(this.structureTemplateManager, BlockPos.ORIGIN, blockRotation2, this.random);
/*     */             BlockBox blockBox2 = structurePoolElement2.getBoundingBox(this.structureTemplateManager, BlockPos.ORIGIN, blockRotation2);
/*     */             if (!modifyBoundingBox || blockBox2.getBlockCountY() > 16) {
/*     */               m = 0;
/*     */             } else {
/*     */               m = list2.stream().mapToInt(jigsawInfo -> {
/*     */                     StructureTemplate.StructureBlockInfo structureBlockInfo = jigsawInfo.info();
/*     */                     if (!blockBox.contains((Vec3i)structureBlockInfo.pos().offset(JigsawBlock.getFacing(structureBlockInfo.state()))))
/*     */                       return 0; 
/*     */                     RegistryKey<StructurePool> registryKey = structurePoolAliasLookup.lookup(jigsawInfo.pool());
/*     */                     Optional<? extends RegistryEntry<StructurePool>> optional = this.registry.getOptional(registryKey);
/*     */                     Optional<RegistryEntry<StructurePool>> optional2 = optional.map(());
/*     */                     int i = ((Integer)optional.<Integer>map(()).orElse(Integer.valueOf(0))).intValue();
/*     */                     int j = ((Integer)optional2.<Integer>map(()).orElse(Integer.valueOf(0))).intValue();
/*     */                     return Math.max(i, j);
/*     */                   }).max().orElse(0);
/*     */             } 
/*     */             for (StructureTemplate.JigsawBlockInfo jigsawBlockInfo2 : list2) {
/*     */               int q, t, u;
/*     */               if (!JigsawBlock.attachmentMatches(jigsawBlockInfo, jigsawBlockInfo2))
/*     */                 continue; 
/*     */               BlockPos blockPos4 = jigsawBlockInfo2.info().pos();
/*     */               BlockPos blockPos5 = blockPos3.subtract((Vec3i)blockPos4);
/*     */               BlockBox blockBox3 = structurePoolElement2.getBoundingBox(this.structureTemplateManager, blockPos5, blockRotation2);
/*     */               int n = blockBox3.getMinY();
/*     */               StructurePool.Projection projection2 = structurePoolElement2.getProjection();
/*     */               boolean bl3 = (projection2 == StructurePool.Projection.RIGID);
/*     */               int o = blockPos4.getY();
/*     */               int p = j - o + JigsawBlock.getFacing(structureBlockInfo.state()).getOffsetY();
/*     */               if (bl && bl3) {
/*     */                 q = i + p;
/*     */               } else {
/*     */                 if (k == Integer.MIN_VALUE)
/*     */                   k = this.chunkGenerator.getHeightOnGround(blockPos2.getX(), blockPos2.getZ(), Heightmap.Type.WORLD_SURFACE_WG, world, noiseConfig); 
/*     */                 q = k - o;
/*     */               } 
/*     */               int r = q - n;
/*     */               BlockBox blockBox4 = blockBox3.offset(0, r, 0);
/*     */               BlockPos blockPos6 = blockPos5.add(0, r, 0);
/*     */               if (m > 0) {
/*     */                 int i1 = Math.max(m + 1, blockBox4.getMaxY() - blockBox4.getMinY());
/*     */                 blockBox4.encompass(new BlockPos(blockBox4.getMinX(), blockBox4.getMinY() + i1, blockBox4.getMinZ()));
/*     */               } 
/*     */               if (VoxelShapes.matchesAnywhere((VoxelShape)mutableObject2.getValue(), VoxelShapes.cuboid(Box.from(blockBox4).contract(0.25D)), BooleanBiFunction.ONLY_SECOND))
/*     */                 continue; 
/*     */               mutableObject2.setValue(VoxelShapes.combine((VoxelShape)mutableObject2.getValue(), VoxelShapes.cuboid(Box.from(blockBox4)), BooleanBiFunction.ONLY_FIRST));
/*     */               int s = piece.getGroundLevelDelta();
/*     */               if (bl3) {
/*     */                 t = s - p;
/*     */               } else {
/*     */                 t = structurePoolElement2.getGroundLevelDelta();
/*     */               } 
/*     */               PoolStructurePiece poolStructurePiece = new PoolStructurePiece(this.structureTemplateManager, structurePoolElement2, blockPos6, t, blockRotation2, blockBox4, liquidSettings);
/*     */               if (bl) {
/*     */                 u = i + j;
/*     */               } else if (bl3) {
/*     */                 u = q + o;
/*     */               } else {
/*     */                 if (k == Integer.MIN_VALUE)
/*     */                   k = this.chunkGenerator.getHeightOnGround(blockPos2.getX(), blockPos2.getZ(), Heightmap.Type.WORLD_SURFACE_WG, world, noiseConfig); 
/*     */                 u = k + p / 2;
/*     */               } 
/*     */               piece.addJunction(new JigsawJunction(blockPos3.getX(), u - j + s, blockPos3.getZ(), p, projection2));
/*     */               poolStructurePiece.addJunction(new JigsawJunction(blockPos2.getX(), u - o + t, blockPos2.getZ(), -p, projection));
/*     */               this.children.add(poolStructurePiece);
/*     */               if (depth + 1 <= this.maxSize) {
/*     */                 StructurePoolBasedGenerator.ShapedPoolStructurePiece shapedPoolStructurePiece = new StructurePoolBasedGenerator.ShapedPoolStructurePiece(poolStructurePiece, mutableObject2, depth + 1);
/*     */                 this.structurePieces.enqueue(shapedPoolStructurePiece, l);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class ShapedPoolStructurePiece extends Record {
/*     */     final PoolStructurePiece piece;
/*     */     final MutableObject<VoxelShape> pieceShape;
/*     */     final int depth;
/*     */     
/*     */     ShapedPoolStructurePiece(PoolStructurePiece piece, MutableObject<VoxelShape> pieceShape, int currentSize) {
/*     */       this.piece = piece;
/*     */       this.pieceShape = pieceShape;
/*     */       this.depth = currentSize;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public PoolStructurePiece piece() {
/*     */       return this.piece;
/*     */     }
/*     */     
/*     */     public MutableObject<VoxelShape> pieceShape() {
/*     */       return this.pieceShape;
/*     */     }
/*     */     
/*     */     public int depth() {
/*     */       return this.depth;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePoolBasedGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */