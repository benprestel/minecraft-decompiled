/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FenceBlock;
/*     */ import net.minecraft.block.RailBlock;
/*     */ import net.minecraft.block.WallTorchBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.vehicle.ChestMinecartEntity;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.structure.MineshaftStructure;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MineshaftCorridor
/*     */   extends MineshaftGenerator.MineshaftPart
/*     */ {
/*     */   private final boolean hasRails;
/*     */   private final boolean hasCobwebs;
/*     */   private boolean hasSpawner;
/*     */   private final int length;
/*     */   
/*     */   public MineshaftCorridor(NbtCompound nbt) {
/*  96 */     super(StructurePieceType.MINESHAFT_CORRIDOR, nbt);
/*  97 */     this.hasRails = nbt.getBoolean("hr", false);
/*  98 */     this.hasCobwebs = nbt.getBoolean("sc", false);
/*  99 */     this.hasSpawner = nbt.getBoolean("hps", false);
/* 100 */     this.length = nbt.getInt("Num", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 105 */     super.writeNbt(context, nbt);
/* 106 */     nbt.putBoolean("hr", this.hasRails);
/* 107 */     nbt.putBoolean("sc", this.hasCobwebs);
/* 108 */     nbt.putBoolean("hps", this.hasSpawner);
/* 109 */     nbt.putInt("Num", this.length);
/*     */   }
/*     */   
/*     */   public MineshaftCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) {
/* 113 */     super(StructurePieceType.MINESHAFT_CORRIDOR, chainLength, type, boundingBox);
/* 114 */     setOrientation(orientation);
/* 115 */     this.hasRails = (random.nextInt(3) == 0);
/* 116 */     this.hasCobwebs = (!this.hasRails && random.nextInt(23) == 0);
/* 117 */     if (getFacing().getAxis() == Direction.Axis.Z) {
/* 118 */       this.length = boundingBox.getBlockCountZ() / 5;
/*     */     } else {
/* 120 */       this.length = boundingBox.getBlockCountX() / 5;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) {
/* 126 */     for (int i = random.nextInt(3) + 2; i > 0; ) {
/* 127 */       BlockBox blockBox; int j = i * 5;
/*     */       
/* 129 */       switch (MineshaftGenerator.null.field_14417[orientation.ordinal()]) { default:
/* 130 */           blockBox = new BlockBox(0, 0, -(j - 1), 2, 2, 0); break;
/* 131 */         case 2: blockBox = new BlockBox(0, 0, 0, 2, 2, j - 1); break;
/* 132 */         case 3: blockBox = new BlockBox(-(j - 1), 0, 0, 0, 2, 2); break;
/* 133 */         case 4: blockBox = new BlockBox(0, 0, 0, j - 1, 2, 2); break; }
/*     */       
/* 135 */       blockBox.move(x, y, z);
/* 136 */       if (holder.getIntersecting(blockBox) != null) { i--; continue; }
/* 137 */        return blockBox;
/*     */     } 
/*     */ 
/*     */     
/* 141 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 146 */     int i = getChainLength();
/* 147 */     int j = random.nextInt(4);
/* 148 */     Direction direction = getFacing();
/* 149 */     if (direction != null) {
/* 150 */       switch (MineshaftGenerator.null.field_14417[direction.ordinal()]) {
/*     */         
/*     */         default:
/* 153 */           if (j <= 1) {
/*     */             
/* 155 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, direction, i); break;
/*     */           } 
/* 157 */           if (j == 2) {
/*     */             
/* 159 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), Direction.WEST, i);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 170 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), Direction.EAST, i);
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 2:
/* 182 */           if (j <= 1) {
/*     */             
/* 184 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, direction, i); break;
/*     */           } 
/* 186 */           if (j == 2) {
/*     */             
/* 188 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() - 3, Direction.WEST, i);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 199 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() - 3, Direction.EAST, i);
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 3:
/* 211 */           if (j <= 1) {
/*     */             
/* 213 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), direction, i); break;
/*     */           } 
/* 215 */           if (j == 2) {
/*     */             
/* 217 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 228 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*     */           break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 4:
/* 240 */           if (j <= 1) {
/*     */             
/* 242 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), direction, i); break;
/*     */           } 
/* 244 */           if (j == 2) {
/*     */             
/* 246 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() - 3, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 257 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() - 3, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 270 */     if (i < 8)
/* 271 */       if (direction == Direction.NORTH || direction == Direction.SOUTH)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 281 */         for (int k = this.boundingBox.getMinZ() + 3; k + 3 <= this.boundingBox.getMaxZ(); k += 5) {
/* 282 */           int l = random.nextInt(5);
/* 283 */           if (l == 0) {
/* 284 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), k, Direction.WEST, i + 1);
/* 285 */           } else if (l == 1) {
/* 286 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), k, Direction.EAST, i + 1);
/*     */           } 
/*     */         }  }
/*     */       else { for (int k = this.boundingBox.getMinX() + 3; k + 3 <= this.boundingBox.getMaxX(); k += 5) { int l = random.nextInt(5); if (l == 0) {
/*     */             MineshaftGenerator.pieceGenerator(start, holder, random, k, this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i + 1);
/*     */           } else if (l == 1) {
/*     */             MineshaftGenerator.pieceGenerator(start, holder, random, k, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i + 1);
/*     */           }  }
/*     */          }
/* 295 */         } protected boolean addChest(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, RegistryKey<LootTable> lootTable) { BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 296 */     if (boundingBox.contains((Vec3i)mutable) && world.getBlockState((BlockPos)mutable).isAir() && !world.getBlockState(mutable.down()).isAir()) {
/* 297 */       BlockState blockState = (BlockState)Blocks.RAIL.getDefaultState().with((Property)RailBlock.SHAPE, random.nextBoolean() ? (Comparable)RailShape.NORTH_SOUTH : (Comparable)RailShape.EAST_WEST);
/* 298 */       addBlock(world, blockState, x, y, z, boundingBox);
/* 299 */       ChestMinecartEntity chestMinecartEntity = (ChestMinecartEntity)EntityType.CHEST_MINECART.create((World)world.toServerWorld(), SpawnReason.CHUNK_GENERATION);
/* 300 */       if (chestMinecartEntity != null) {
/* 301 */         chestMinecartEntity.initPosition(mutable.getX() + 0.5D, mutable.getY() + 0.5D, mutable.getZ() + 0.5D);
/* 302 */         chestMinecartEntity.setLootTable(lootTable, random.nextLong());
/* 303 */         world.spawnEntity((Entity)chestMinecartEntity);
/*     */       } 
/*     */       
/* 306 */       return true;
/*     */     } 
/* 308 */     return false; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 322 */     if (cannotGenerate((WorldAccess)world, chunkBox))
/* 323 */       return;  int i = 0;
/* 324 */     int j = 2;
/* 325 */     int k = 0;
/* 326 */     int l = 2;
/* 327 */     int m = this.length * 5 - 1;
/* 328 */     BlockState blockState = this.mineshaftType.getPlanks();
/* 329 */     fillWithOutline(world, chunkBox, 0, 0, 0, 2, 1, m, AIR, AIR, false);
/* 330 */     fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.8F, 0, 2, 0, 2, 2, m, AIR, AIR, false, false);
/* 331 */     if (this.hasCobwebs) {
/* 332 */       fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.6F, 0, 0, 0, 2, 1, m, Blocks.COBWEB.getDefaultState(), AIR, false, true);
/*     */     }
/*     */     int n;
/* 335 */     for (n = 0; n < this.length; n++) {
/* 336 */       int o = 2 + n * 5;
/* 337 */       generateSupports(world, chunkBox, 0, 0, o, 2, 2, random);
/* 338 */       addCobwebsUnderground(world, chunkBox, random, 0.1F, 0, 2, o - 1);
/* 339 */       addCobwebsUnderground(world, chunkBox, random, 0.1F, 2, 2, o - 1);
/* 340 */       addCobwebsUnderground(world, chunkBox, random, 0.1F, 0, 2, o + 1);
/* 341 */       addCobwebsUnderground(world, chunkBox, random, 0.1F, 2, 2, o + 1);
/* 342 */       addCobwebsUnderground(world, chunkBox, random, 0.05F, 0, 2, o - 2);
/* 343 */       addCobwebsUnderground(world, chunkBox, random, 0.05F, 2, 2, o - 2);
/* 344 */       addCobwebsUnderground(world, chunkBox, random, 0.05F, 0, 2, o + 2);
/* 345 */       addCobwebsUnderground(world, chunkBox, random, 0.05F, 2, 2, o + 2);
/* 346 */       if (random.nextInt(100) == 0) {
/* 347 */         addChest(world, chunkBox, random, 2, 0, o - 1, LootTables.ABANDONED_MINESHAFT_CHEST);
/*     */       }
/*     */       
/* 350 */       if (random.nextInt(100) == 0) {
/* 351 */         addChest(world, chunkBox, random, 0, 0, o + 1, LootTables.ABANDONED_MINESHAFT_CHEST);
/*     */       }
/*     */       
/* 354 */       if (this.hasCobwebs && !this.hasSpawner) {
/* 355 */         int p = 1;
/* 356 */         int q = o - 1 + random.nextInt(3);
/* 357 */         BlockPos.Mutable mutable = offsetPos(1, 0, q);
/* 358 */         if (chunkBox.contains((Vec3i)mutable) && isUnderSeaLevel((WorldView)world, 1, 0, q, chunkBox)) {
/* 359 */           this.hasSpawner = true;
/* 360 */           world.setBlockState((BlockPos)mutable, Blocks.SPAWNER.getDefaultState(), 2);
/* 361 */           BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity;
/* 362 */             mobSpawnerBlockEntity.setEntityType(EntityType.CAVE_SPIDER, random); }
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 368 */     for (n = 0; n <= 2; n++) {
/* 369 */       for (int o = 0; o <= m; o++) {
/* 370 */         tryPlaceFloor(world, chunkBox, blockState, n, -1, o);
/*     */       }
/*     */     } 
/*     */     
/* 374 */     n = 2;
/* 375 */     fillSupportBeam(world, chunkBox, 0, -1, 2);
/* 376 */     if (this.length > 1) {
/* 377 */       int o = m - 2;
/* 378 */       fillSupportBeam(world, chunkBox, 0, -1, o);
/*     */     } 
/*     */     
/* 381 */     if (this.hasRails) {
/* 382 */       BlockState blockState2 = (BlockState)Blocks.RAIL.getDefaultState().with((Property)RailBlock.SHAPE, (Comparable)RailShape.NORTH_SOUTH);
/*     */       
/* 384 */       for (int p = 0; p <= m; p++) {
/* 385 */         BlockState blockState3 = getBlockAt((BlockView)world, 1, -1, p, chunkBox);
/* 386 */         if (!blockState3.isAir() && blockState3.isOpaqueFullCube()) {
/* 387 */           float f = isUnderSeaLevel((WorldView)world, 1, 0, p, chunkBox) ? 0.7F : 0.9F;
/* 388 */           addBlockWithRandomThreshold(world, chunkBox, random, f, 1, 0, p, blockState2);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void fillSupportBeam(StructureWorldAccess world, BlockBox box, int x, int y, int z) {
/* 396 */     BlockState blockState = this.mineshaftType.getLog();
/* 397 */     BlockState blockState2 = this.mineshaftType.getPlanks();
/* 398 */     if (getBlockAt((BlockView)world, x, y, z, box).isOf(blockState2.getBlock())) {
/* 399 */       fillSupportBeam(world, blockState, x, y, z, box);
/*     */     }
/*     */     
/* 402 */     if (getBlockAt((BlockView)world, x + 2, y, z, box).isOf(blockState2.getBlock())) {
/* 403 */       fillSupportBeam(world, blockState, x + 2, y, z, box);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void fillDownwards(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) {
/* 409 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 410 */     if (!box.contains((Vec3i)mutable))
/* 411 */       return;  int i = mutable.getY();
/*     */     
/* 413 */     while (canReplace(world.getBlockState((BlockPos)mutable)) && mutable.getY() > world.getBottomY() + 1) {
/* 414 */       mutable.move(Direction.DOWN);
/*     */     }
/*     */     
/* 417 */     if (!isUpsideSolidFullSquare((WorldView)world, (BlockPos)mutable, world.getBlockState((BlockPos)mutable)))
/* 418 */       return;  while (mutable.getY() < i) {
/* 419 */       mutable.move(Direction.UP);
/* 420 */       world.setBlockState((BlockPos)mutable, state, 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillSupportBeam(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) {
/* 427 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 428 */     if (!box.contains((Vec3i)mutable))
/* 429 */       return;  int i = mutable.getY();
/* 430 */     int j = 1;
/* 431 */     boolean bl = true;
/*     */     
/* 433 */     for (boolean bl2 = true; bl || bl2; j++) {
/* 434 */       if (bl) {
/* 435 */         mutable.setY(i - j);
/* 436 */         BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 437 */         boolean bl3 = (canReplace(blockState) && !blockState.isOf(Blocks.LAVA));
/* 438 */         if (!bl3 && isUpsideSolidFullSquare((WorldView)world, (BlockPos)mutable, blockState)) {
/* 439 */           fillColumn(world, state, mutable, i - j + 1, i);
/*     */           
/*     */           return;
/*     */         } 
/* 443 */         bl = (j <= 20 && bl3 && mutable.getY() > world.getBottomY() + 1);
/*     */       } 
/*     */       
/* 446 */       if (bl2) {
/* 447 */         mutable.setY(i + j);
/* 448 */         BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 449 */         boolean bl3 = canReplace(blockState);
/* 450 */         if (!bl3 && sideCoversSmallSquare((WorldView)world, (BlockPos)mutable, blockState)) {
/* 451 */           world.setBlockState((BlockPos)mutable.setY(i + 1), this.mineshaftType.getFence(), 2);
/* 452 */           fillColumn(world, Blocks.CHAIN.getDefaultState(), mutable, i + 2, i + j);
/*     */           
/*     */           return;
/*     */         } 
/* 456 */         bl2 = (j <= 50 && bl3 && mutable.getY() < world.getTopYInclusive());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void fillColumn(StructureWorldAccess world, BlockState state, BlockPos.Mutable pos, int startY, int endY) {
/* 463 */     for (int i = startY; i < endY; i++) {
/* 464 */       world.setBlockState((BlockPos)pos.setY(i), state, 2);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean isUpsideSolidFullSquare(WorldView world, BlockPos pos, BlockState state) {
/* 469 */     return state.isSideSolidFullSquare((BlockView)world, pos, Direction.UP);
/*     */   }
/*     */   
/*     */   private boolean sideCoversSmallSquare(WorldView world, BlockPos pos, BlockState state) {
/* 473 */     return (Block.sideCoversSmallSquare(world, pos, Direction.DOWN) && !(state.getBlock() instanceof net.minecraft.block.FallingBlock));
/*     */   }
/*     */   
/*     */   private void generateSupports(StructureWorldAccess world, BlockBox boundingBox, int minX, int minY, int z, int maxY, int maxX, Random random) {
/* 477 */     if (!isSolidCeiling((BlockView)world, boundingBox, minX, maxX, maxY, z))
/* 478 */       return;  BlockState blockState = this.mineshaftType.getPlanks();
/* 479 */     BlockState blockState2 = this.mineshaftType.getFence();
/* 480 */     fillWithOutline(world, boundingBox, minX, minY, z, minX, maxY - 1, z, (BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true)), AIR, false);
/* 481 */     fillWithOutline(world, boundingBox, maxX, minY, z, maxX, maxY - 1, z, (BlockState)blockState2.with((Property)FenceBlock.EAST, Boolean.valueOf(true)), AIR, false);
/* 482 */     if (random.nextInt(4) == 0) {
/* 483 */       fillWithOutline(world, boundingBox, minX, maxY, z, minX, maxY, z, blockState, AIR, false);
/* 484 */       fillWithOutline(world, boundingBox, maxX, maxY, z, maxX, maxY, z, blockState, AIR, false);
/*     */     } else {
/* 486 */       fillWithOutline(world, boundingBox, minX, maxY, z, maxX, maxY, z, blockState, AIR, false);
/* 487 */       addBlockWithRandomThreshold(world, boundingBox, random, 0.05F, minX + 1, maxY, z - 1, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.SOUTH));
/*     */ 
/*     */       
/* 490 */       addBlockWithRandomThreshold(world, boundingBox, random, 0.05F, minX + 1, maxY, z + 1, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.NORTH));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void addCobwebsUnderground(StructureWorldAccess world, BlockBox box, Random random, float threshold, int x, int y, int z) {
/* 498 */     if (isUnderSeaLevel((WorldView)world, x, y, z, box) && random.nextFloat() < threshold && hasSolidNeighborBlocks(world, box, x, y, z, 2)) {
/* 499 */       addBlock(world, Blocks.COBWEB.getDefaultState(), x, y, z, box);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean hasSolidNeighborBlocks(StructureWorldAccess world, BlockBox box, int x, int y, int z, int count) {
/* 504 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 505 */     int i = 0;
/*     */     
/* 507 */     for (Direction direction : Direction.values()) {
/* 508 */       mutable.move(direction);
/* 509 */       if (box.contains((Vec3i)mutable) && world.getBlockState((BlockPos)mutable).isSideSolidFullSquare((BlockView)world, (BlockPos)mutable, direction.getOpposite()) && 
/* 510 */         ++i >= count) {
/* 511 */         return true;
/*     */       }
/*     */ 
/*     */       
/* 515 */       mutable.move(direction.getOpposite());
/*     */     } 
/*     */     
/* 518 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\MineshaftGenerator$MineshaftCorridor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */