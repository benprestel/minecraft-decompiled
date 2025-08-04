/*     */ package net.minecraft.structure.pool;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.JigsawBlock;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.JigsawJunction;
/*     */ import net.minecraft.structure.PoolStructurePiece;
/*     */ import net.minecraft.structure.StructureLiquidSettings;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasLookup;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.collection.PriorityIterator;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class StructurePoolGenerator
/*     */ {
/*     */   private final Registry<StructurePool> registry;
/*     */   private final int maxSize;
/*     */   private final ChunkGenerator chunkGenerator;
/*     */   private final StructureTemplateManager structureTemplateManager;
/*     */   private final List<? super PoolStructurePiece> children;
/*     */   private final Random random;
/*     */   final PriorityIterator<StructurePoolBasedGenerator.ShapedPoolStructurePiece> structurePieces;
/*     */   
/*     */   StructurePoolGenerator(Registry<StructurePool> registry, int maxSize, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, List<? super PoolStructurePiece> children, Random random) {
/* 283 */     this.structurePieces = new PriorityIterator(); this.registry = registry;
/* 284 */     this.maxSize = maxSize;
/* 285 */     this.chunkGenerator = chunkGenerator;
/* 286 */     this.structureTemplateManager = structureTemplateManager;
/* 287 */     this.children = children;
/* 288 */     this.random = random;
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
/*     */   void generatePiece(PoolStructurePiece piece, MutableObject<VoxelShape> pieceShape, int depth, boolean modifyBoundingBox, HeightLimitView world, NoiseConfig noiseConfig, StructurePoolAliasLookup aliasLookup, StructureLiquidSettings liquidSettings) {
/* 301 */     StructurePoolElement structurePoolElement = piece.getPoolElement();
/* 302 */     BlockPos blockPos = piece.getPos();
/* 303 */     BlockRotation blockRotation = piece.getRotation();
/* 304 */     StructurePool.Projection projection = structurePoolElement.getProjection();
/* 305 */     boolean bl = (projection == StructurePool.Projection.RIGID);
/* 306 */     MutableObject<VoxelShape> mutableObject = new MutableObject();
/* 307 */     BlockBox blockBox = piece.getBoundingBox();
/* 308 */     int i = blockBox.getMinY();
/*     */ 
/*     */     
/* 311 */     for (StructureTemplate.JigsawBlockInfo jigsawBlockInfo : structurePoolElement.getStructureBlockInfos(this.structureTemplateManager, blockPos, blockRotation, this.random)) {
/*     */       MutableObject<VoxelShape> mutableObject2;
/*     */       
/* 314 */       StructureTemplate.StructureBlockInfo structureBlockInfo = jigsawBlockInfo.info();
/* 315 */       Direction direction = JigsawBlock.getFacing(structureBlockInfo.state());
/* 316 */       BlockPos blockPos2 = structureBlockInfo.pos();
/* 317 */       BlockPos blockPos3 = blockPos2.offset(direction);
/* 318 */       int j = blockPos2.getY() - i;
/* 319 */       int k = Integer.MIN_VALUE;
/* 320 */       RegistryKey<StructurePool> registryKey = aliasLookup.lookup(jigsawBlockInfo.pool());
/* 321 */       Optional<? extends RegistryEntry<StructurePool>> optional = this.registry.getOptional(registryKey);
/* 322 */       if (optional.isEmpty()) {
/* 323 */         StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent pool: {}", registryKey.getValue()); continue;
/*     */       } 
/* 325 */       RegistryEntry<StructurePool> registryEntry = optional.get();
/* 326 */       if (((StructurePool)registryEntry.value()).getElementCount() == 0 && !registryEntry.matchesKey(StructurePools.EMPTY)) {
/* 327 */         StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent pool: {}", registryKey.getValue()); continue;
/*     */       } 
/* 329 */       RegistryEntry<StructurePool> registryEntry2 = ((StructurePool)registryEntry.value()).getFallback();
/* 330 */       if (((StructurePool)registryEntry2.value()).getElementCount() == 0 && !registryEntry2.matchesKey(StructurePools.EMPTY)) {
/*     */         
/* 332 */         StructurePoolBasedGenerator.LOGGER.warn("Empty or non-existent fallback pool: {}", registryEntry2.getKey().map(key -> key.getValue().toString()).orElse("<unregistered>")); continue;
/*     */       } 
/* 334 */       boolean bl2 = blockBox.contains((Vec3i)blockPos3);
/*     */       
/* 336 */       if (bl2) {
/* 337 */         mutableObject2 = mutableObject;
/* 338 */         if (mutableObject.getValue() == null) {
/* 339 */           mutableObject.setValue(VoxelShapes.cuboid(Box.from(blockBox)));
/*     */         }
/*     */       } else {
/* 342 */         mutableObject2 = pieceShape;
/*     */       } 
/*     */       
/* 345 */       List<StructurePoolElement> list = Lists.newArrayList();
/* 346 */       if (depth != this.maxSize) {
/* 347 */         list.addAll(((StructurePool)registryEntry.value()).getElementIndicesInRandomOrder(this.random));
/*     */       }
/*     */       
/* 350 */       list.addAll(((StructurePool)registryEntry2.value()).getElementIndicesInRandomOrder(this.random));
/* 351 */       int l = jigsawBlockInfo.placementPriority();
/*     */       
/* 353 */       for (StructurePoolElement structurePoolElement2 : list) {
/* 354 */         if (structurePoolElement2 == EmptyPoolElement.INSTANCE) {
/*     */           break;
/*     */         }
/*     */         
/* 358 */         for (BlockRotation blockRotation2 : BlockRotation.randomRotationOrder(this.random)) {
/* 359 */           int m; List<StructureTemplate.JigsawBlockInfo> list2 = structurePoolElement2.getStructureBlockInfos(this.structureTemplateManager, BlockPos.ORIGIN, blockRotation2, this.random);
/*     */ 
/*     */           
/* 362 */           BlockBox blockBox2 = structurePoolElement2.getBoundingBox(this.structureTemplateManager, BlockPos.ORIGIN, blockRotation2);
/*     */           
/* 364 */           if (!modifyBoundingBox || blockBox2.getBlockCountY() > 16)
/*     */           
/*     */           { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 379 */             m = 0; } else { m = list2.stream().mapToInt(jigsawInfo -> { StructureTemplate.StructureBlockInfo structureBlockInfo = jigsawInfo.info(); if (!blockBox.contains((Vec3i)structureBlockInfo.pos().offset(JigsawBlock.getFacing(structureBlockInfo.state()))))
/*     */                     return 0;  RegistryKey<StructurePool> registryKey = structurePoolAliasLookup.lookup(jigsawInfo.pool()); Optional<? extends RegistryEntry<StructurePool>> optional = this.registry.getOptional(registryKey); Optional<RegistryEntry<StructurePool>> optional2 = optional.map(()); int i = ((Integer)optional.<Integer>map(()).orElse(Integer.valueOf(0))).intValue(); int j = ((Integer)optional2.<Integer>map(()).orElse(Integer.valueOf(0))).intValue(); return Math.max(i, j);
/*     */                 }).max().orElse(0); }
/* 382 */            for (StructureTemplate.JigsawBlockInfo jigsawBlockInfo2 : list2) {
/* 383 */             int q, t, u; if (!JigsawBlock.attachmentMatches(jigsawBlockInfo, jigsawBlockInfo2))
/* 384 */               continue;  BlockPos blockPos4 = jigsawBlockInfo2.info().pos();
/* 385 */             BlockPos blockPos5 = blockPos3.subtract((Vec3i)blockPos4);
/* 386 */             BlockBox blockBox3 = structurePoolElement2.getBoundingBox(this.structureTemplateManager, blockPos5, blockRotation2);
/* 387 */             int n = blockBox3.getMinY();
/* 388 */             StructurePool.Projection projection2 = structurePoolElement2.getProjection();
/* 389 */             boolean bl3 = (projection2 == StructurePool.Projection.RIGID);
/* 390 */             int o = blockPos4.getY();
/* 391 */             int p = j - o + JigsawBlock.getFacing(structureBlockInfo.state()).getOffsetY();
/*     */             
/* 393 */             if (bl && bl3) {
/* 394 */               q = i + p;
/*     */             } else {
/* 396 */               if (k == Integer.MIN_VALUE) {
/* 397 */                 k = this.chunkGenerator.getHeightOnGround(blockPos2.getX(), blockPos2.getZ(), Heightmap.Type.WORLD_SURFACE_WG, world, noiseConfig);
/*     */               }
/*     */               
/* 400 */               q = k - o;
/*     */             } 
/*     */             
/* 403 */             int r = q - n;
/* 404 */             BlockBox blockBox4 = blockBox3.offset(0, r, 0);
/* 405 */             BlockPos blockPos6 = blockPos5.add(0, r, 0);
/* 406 */             if (m > 0) {
/* 407 */               int i1 = Math.max(m + 1, blockBox4.getMaxY() - blockBox4.getMinY());
/* 408 */               blockBox4.encompass(new BlockPos(blockBox4.getMinX(), blockBox4.getMinY() + i1, blockBox4.getMinZ()));
/*     */             } 
/*     */             
/* 411 */             if (VoxelShapes.matchesAnywhere((VoxelShape)mutableObject2.getValue(), VoxelShapes.cuboid(Box.from(blockBox4).contract(0.25D)), BooleanBiFunction.ONLY_SECOND))
/* 412 */               continue;  mutableObject2.setValue(VoxelShapes.combine((VoxelShape)mutableObject2.getValue(), VoxelShapes.cuboid(Box.from(blockBox4)), BooleanBiFunction.ONLY_FIRST));
/* 413 */             int s = piece.getGroundLevelDelta();
/*     */             
/* 415 */             if (bl3) {
/* 416 */               t = s - p;
/*     */             } else {
/* 418 */               t = structurePoolElement2.getGroundLevelDelta();
/*     */             } 
/*     */ 
/*     */             
/* 422 */             PoolStructurePiece poolStructurePiece = new PoolStructurePiece(this.structureTemplateManager, structurePoolElement2, blockPos6, t, blockRotation2, blockBox4, liquidSettings);
/*     */ 
/*     */             
/* 425 */             if (bl) {
/* 426 */               u = i + j;
/* 427 */             } else if (bl3) {
/* 428 */               u = q + o;
/*     */             } else {
/* 430 */               if (k == Integer.MIN_VALUE) {
/* 431 */                 k = this.chunkGenerator.getHeightOnGround(blockPos2.getX(), blockPos2.getZ(), Heightmap.Type.WORLD_SURFACE_WG, world, noiseConfig);
/*     */               }
/*     */               
/* 434 */               u = k + p / 2;
/*     */             } 
/*     */             
/* 437 */             piece.addJunction(new JigsawJunction(blockPos3.getX(), u - j + s, blockPos3.getZ(), p, projection2));
/* 438 */             poolStructurePiece.addJunction(new JigsawJunction(blockPos2.getX(), u - o + t, blockPos2.getZ(), -p, projection));
/* 439 */             this.children.add(poolStructurePiece);
/* 440 */             if (depth + 1 <= this.maxSize) {
/*     */               
/* 442 */               StructurePoolBasedGenerator.ShapedPoolStructurePiece shapedPoolStructurePiece = new StructurePoolBasedGenerator.ShapedPoolStructurePiece(poolStructurePiece, mutableObject2, depth + 1);
/*     */               
/* 444 */               this.structurePieces.enqueue(shapedPoolStructurePiece, l);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePoolBasedGenerator$StructurePoolGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */