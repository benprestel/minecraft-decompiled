/*      */ package net.minecraft.structure;
/*      */ import com.google.common.collect.Lists;
/*      */ import java.util.List;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.FenceBlock;
/*      */ import net.minecraft.block.RailBlock;
/*      */ import net.minecraft.block.WallTorchBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*      */ import net.minecraft.block.enums.RailShape;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.vehicle.ChestMinecartEntity;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.tag.BiomeTags;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.StructureWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.gen.StructureAccessor;
/*      */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*      */ import net.minecraft.world.gen.structure.MineshaftStructure;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ public class MineshaftGenerator {
/*      */   private static final int field_31551 = 3;
/*      */   private static final int field_31552 = 3;
/*      */   private static final int field_31553 = 5;
/*      */   private static final int field_31554 = 20;
/*      */   private static final int field_31555 = 50;
/*      */   private static final int field_31556 = 8;
/*      */   public static final int field_34729 = 50;
/*      */   
/*      */   private static MineshaftPart pickPiece(StructurePiecesHolder holder, Random random, int x, int y, int z, @Nullable Direction orientation, int chainLength, MineshaftStructure.Type type) {
/*   49 */     int i = random.nextInt(100);
/*   50 */     if (i >= 80) {
/*   51 */       BlockBox blockBox = MineshaftCrossing.getBoundingBox(holder, random, x, y, z, orientation);
/*   52 */       if (blockBox != null) {
/*   53 */         return new MineshaftCrossing(chainLength, blockBox, orientation, type);
/*      */       }
/*   55 */     } else if (i >= 70) {
/*   56 */       BlockBox blockBox = MineshaftStairs.getBoundingBox(holder, random, x, y, z, orientation);
/*   57 */       if (blockBox != null) {
/*   58 */         return new MineshaftStairs(chainLength, blockBox, orientation, type);
/*      */       }
/*      */     } else {
/*   61 */       BlockBox blockBox = MineshaftCorridor.getBoundingBox(holder, random, x, y, z, orientation);
/*   62 */       if (blockBox != null) {
/*   63 */         return new MineshaftCorridor(chainLength, random, blockBox, orientation, type);
/*      */       }
/*      */     } 
/*      */     
/*   67 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static MineshaftPart pieceGenerator(StructurePiece start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*   73 */     if (chainLength > 8)
/*   74 */       return null; 
/*   75 */     if (Math.abs(x - start.getBoundingBox().getMinX()) > 80 || Math.abs(z - start.getBoundingBox().getMinZ()) > 80)
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*   85 */       return null; } 
/*      */     MineshaftStructure.Type type = ((MineshaftPart)start).mineshaftType;
/*      */     MineshaftPart mineshaftPart = pickPiece(holder, random, x, y, z, orientation, chainLength + 1, type);
/*      */     if (mineshaftPart != null) {
/*      */       holder.addPiece(mineshaftPart);
/*      */       mineshaftPart.fillOpenings(start, holder, random);
/*      */     } 
/*      */     return mineshaftPart;
/*      */   }
/*      */   public static class MineshaftCorridor extends MineshaftPart { private final boolean hasRails; private final boolean hasCobwebs; private boolean hasSpawner; private final int length;
/*      */     public MineshaftCorridor(NbtCompound nbt) {
/*   96 */       super(StructurePieceType.MINESHAFT_CORRIDOR, nbt);
/*   97 */       this.hasRails = nbt.getBoolean("hr", false);
/*   98 */       this.hasCobwebs = nbt.getBoolean("sc", false);
/*   99 */       this.hasSpawner = nbt.getBoolean("hps", false);
/*  100 */       this.length = nbt.getInt("Num", 0);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  105 */       super.writeNbt(context, nbt);
/*  106 */       nbt.putBoolean("hr", this.hasRails);
/*  107 */       nbt.putBoolean("sc", this.hasCobwebs);
/*  108 */       nbt.putBoolean("hps", this.hasSpawner);
/*  109 */       nbt.putInt("Num", this.length);
/*      */     }
/*      */     
/*      */     public MineshaftCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) {
/*  113 */       super(StructurePieceType.MINESHAFT_CORRIDOR, chainLength, type, boundingBox);
/*  114 */       setOrientation(orientation);
/*  115 */       this.hasRails = (random.nextInt(3) == 0);
/*  116 */       this.hasCobwebs = (!this.hasRails && random.nextInt(23) == 0);
/*  117 */       if (getFacing().getAxis() == Direction.Axis.Z) {
/*  118 */         this.length = boundingBox.getBlockCountZ() / 5;
/*      */       } else {
/*  120 */         this.length = boundingBox.getBlockCountX() / 5;
/*      */       } 
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) {
/*  126 */       for (int i = random.nextInt(3) + 2; i > 0; ) {
/*  127 */         BlockBox blockBox; int j = i * 5;
/*      */         
/*  129 */         switch (MineshaftGenerator.null.field_14417[orientation.ordinal()]) { default:
/*  130 */             blockBox = new BlockBox(0, 0, -(j - 1), 2, 2, 0); break;
/*  131 */           case 2: blockBox = new BlockBox(0, 0, 0, 2, 2, j - 1); break;
/*  132 */           case 3: blockBox = new BlockBox(-(j - 1), 0, 0, 0, 2, 2); break;
/*  133 */           case 4: blockBox = new BlockBox(0, 0, 0, j - 1, 2, 2); break; }
/*      */         
/*  135 */         blockBox.move(x, y, z);
/*  136 */         if (holder.getIntersecting(blockBox) != null) { i--; continue; }
/*  137 */          return blockBox;
/*      */       } 
/*      */ 
/*      */       
/*  141 */       return null;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  146 */       int i = getChainLength();
/*  147 */       int j = random.nextInt(4);
/*  148 */       Direction direction = getFacing();
/*  149 */       if (direction != null) {
/*  150 */         switch (MineshaftGenerator.null.field_14417[direction.ordinal()]) {
/*      */           
/*      */           default:
/*  153 */             if (j <= 1) {
/*      */               
/*  155 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, direction, i); break;
/*      */             } 
/*  157 */             if (j == 2) {
/*      */               
/*  159 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), Direction.WEST, i);
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  170 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), Direction.EAST, i);
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 2:
/*  182 */             if (j <= 1) {
/*      */               
/*  184 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, direction, i); break;
/*      */             } 
/*  186 */             if (j == 2) {
/*      */               
/*  188 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() - 3, Direction.WEST, i);
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  199 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() - 3, Direction.EAST, i);
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 3:
/*  211 */             if (j <= 1) {
/*      */               
/*  213 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), direction, i); break;
/*      */             } 
/*  215 */             if (j == 2) {
/*      */               
/*  217 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  228 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           case 4:
/*  240 */             if (j <= 1) {
/*      */               
/*  242 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ(), direction, i); break;
/*      */             } 
/*  244 */             if (j == 2) {
/*      */               
/*  246 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() - 3, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  257 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() - 3, this.boundingBox.getMinY() - 1 + random.nextInt(3), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  270 */       if (i < 8)
/*  271 */         if (direction == Direction.NORTH || direction == Direction.SOUTH)
/*      */         
/*      */         { 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  281 */           for (int k = this.boundingBox.getMinZ() + 3; k + 3 <= this.boundingBox.getMaxZ(); k += 5) {
/*  282 */             int l = random.nextInt(5);
/*  283 */             if (l == 0) {
/*  284 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), k, Direction.WEST, i + 1);
/*  285 */             } else if (l == 1) {
/*  286 */               MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), k, Direction.EAST, i + 1);
/*      */             } 
/*      */           }  }
/*      */         else { for (int k = this.boundingBox.getMinX() + 3; k + 3 <= this.boundingBox.getMaxX(); k += 5) { int l = random.nextInt(5); if (l == 0) {
/*      */               MineshaftGenerator.pieceGenerator(start, holder, random, k, this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i + 1);
/*      */             } else if (l == 1) {
/*      */               MineshaftGenerator.pieceGenerator(start, holder, random, k, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i + 1);
/*      */             }  }
/*      */            }
/*  295 */           } protected boolean addChest(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, RegistryKey<LootTable> lootTable) { BlockPos.Mutable mutable = offsetPos(x, y, z);
/*  296 */       if (boundingBox.contains((Vec3i)mutable) && world.getBlockState((BlockPos)mutable).isAir() && !world.getBlockState(mutable.down()).isAir()) {
/*  297 */         BlockState blockState = (BlockState)Blocks.RAIL.getDefaultState().with((Property)RailBlock.SHAPE, random.nextBoolean() ? (Comparable)RailShape.NORTH_SOUTH : (Comparable)RailShape.EAST_WEST);
/*  298 */         addBlock(world, blockState, x, y, z, boundingBox);
/*  299 */         ChestMinecartEntity chestMinecartEntity = (ChestMinecartEntity)EntityType.CHEST_MINECART.create((World)world.toServerWorld(), SpawnReason.CHUNK_GENERATION);
/*  300 */         if (chestMinecartEntity != null) {
/*  301 */           chestMinecartEntity.initPosition(mutable.getX() + 0.5D, mutable.getY() + 0.5D, mutable.getZ() + 0.5D);
/*  302 */           chestMinecartEntity.setLootTable(lootTable, random.nextLong());
/*  303 */           world.spawnEntity((Entity)chestMinecartEntity);
/*      */         } 
/*      */         
/*  306 */         return true;
/*      */       } 
/*  308 */       return false; }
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
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  322 */       if (cannotGenerate((WorldAccess)world, chunkBox))
/*  323 */         return;  int i = 0;
/*  324 */       int j = 2;
/*  325 */       int k = 0;
/*  326 */       int l = 2;
/*  327 */       int m = this.length * 5 - 1;
/*  328 */       BlockState blockState = this.mineshaftType.getPlanks();
/*  329 */       fillWithOutline(world, chunkBox, 0, 0, 0, 2, 1, m, AIR, AIR, false);
/*  330 */       fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.8F, 0, 2, 0, 2, 2, m, AIR, AIR, false, false);
/*  331 */       if (this.hasCobwebs) {
/*  332 */         fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.6F, 0, 0, 0, 2, 1, m, Blocks.COBWEB.getDefaultState(), AIR, false, true);
/*      */       }
/*      */       int n;
/*  335 */       for (n = 0; n < this.length; n++) {
/*  336 */         int o = 2 + n * 5;
/*  337 */         generateSupports(world, chunkBox, 0, 0, o, 2, 2, random);
/*  338 */         addCobwebsUnderground(world, chunkBox, random, 0.1F, 0, 2, o - 1);
/*  339 */         addCobwebsUnderground(world, chunkBox, random, 0.1F, 2, 2, o - 1);
/*  340 */         addCobwebsUnderground(world, chunkBox, random, 0.1F, 0, 2, o + 1);
/*  341 */         addCobwebsUnderground(world, chunkBox, random, 0.1F, 2, 2, o + 1);
/*  342 */         addCobwebsUnderground(world, chunkBox, random, 0.05F, 0, 2, o - 2);
/*  343 */         addCobwebsUnderground(world, chunkBox, random, 0.05F, 2, 2, o - 2);
/*  344 */         addCobwebsUnderground(world, chunkBox, random, 0.05F, 0, 2, o + 2);
/*  345 */         addCobwebsUnderground(world, chunkBox, random, 0.05F, 2, 2, o + 2);
/*  346 */         if (random.nextInt(100) == 0) {
/*  347 */           addChest(world, chunkBox, random, 2, 0, o - 1, LootTables.ABANDONED_MINESHAFT_CHEST);
/*      */         }
/*      */         
/*  350 */         if (random.nextInt(100) == 0) {
/*  351 */           addChest(world, chunkBox, random, 0, 0, o + 1, LootTables.ABANDONED_MINESHAFT_CHEST);
/*      */         }
/*      */         
/*  354 */         if (this.hasCobwebs && !this.hasSpawner) {
/*  355 */           int p = 1;
/*  356 */           int q = o - 1 + random.nextInt(3);
/*  357 */           BlockPos.Mutable mutable = offsetPos(1, 0, q);
/*  358 */           if (chunkBox.contains((Vec3i)mutable) && isUnderSeaLevel((WorldView)world, 1, 0, q, chunkBox)) {
/*  359 */             this.hasSpawner = true;
/*  360 */             world.setBlockState((BlockPos)mutable, Blocks.SPAWNER.getDefaultState(), 2);
/*  361 */             BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity;
/*  362 */               mobSpawnerBlockEntity.setEntityType(EntityType.CAVE_SPIDER, random); }
/*      */           
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  368 */       for (n = 0; n <= 2; n++) {
/*  369 */         for (int o = 0; o <= m; o++) {
/*  370 */           tryPlaceFloor(world, chunkBox, blockState, n, -1, o);
/*      */         }
/*      */       } 
/*      */       
/*  374 */       n = 2;
/*  375 */       fillSupportBeam(world, chunkBox, 0, -1, 2);
/*  376 */       if (this.length > 1) {
/*  377 */         int o = m - 2;
/*  378 */         fillSupportBeam(world, chunkBox, 0, -1, o);
/*      */       } 
/*      */       
/*  381 */       if (this.hasRails) {
/*  382 */         BlockState blockState2 = (BlockState)Blocks.RAIL.getDefaultState().with((Property)RailBlock.SHAPE, (Comparable)RailShape.NORTH_SOUTH);
/*      */         
/*  384 */         for (int p = 0; p <= m; p++) {
/*  385 */           BlockState blockState3 = getBlockAt((BlockView)world, 1, -1, p, chunkBox);
/*  386 */           if (!blockState3.isAir() && blockState3.isOpaqueFullCube()) {
/*  387 */             float f = isUnderSeaLevel((WorldView)world, 1, 0, p, chunkBox) ? 0.7F : 0.9F;
/*  388 */             addBlockWithRandomThreshold(world, chunkBox, random, f, 1, 0, p, blockState2);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private void fillSupportBeam(StructureWorldAccess world, BlockBox box, int x, int y, int z) {
/*  396 */       BlockState blockState = this.mineshaftType.getLog();
/*  397 */       BlockState blockState2 = this.mineshaftType.getPlanks();
/*  398 */       if (getBlockAt((BlockView)world, x, y, z, box).isOf(blockState2.getBlock())) {
/*  399 */         fillSupportBeam(world, blockState, x, y, z, box);
/*      */       }
/*      */       
/*  402 */       if (getBlockAt((BlockView)world, x + 2, y, z, box).isOf(blockState2.getBlock())) {
/*  403 */         fillSupportBeam(world, blockState, x + 2, y, z, box);
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*      */     protected void fillDownwards(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) {
/*  409 */       BlockPos.Mutable mutable = offsetPos(x, y, z);
/*  410 */       if (!box.contains((Vec3i)mutable))
/*  411 */         return;  int i = mutable.getY();
/*      */       
/*  413 */       while (canReplace(world.getBlockState((BlockPos)mutable)) && mutable.getY() > world.getBottomY() + 1) {
/*  414 */         mutable.move(Direction.DOWN);
/*      */       }
/*      */       
/*  417 */       if (!isUpsideSolidFullSquare((WorldView)world, (BlockPos)mutable, world.getBlockState((BlockPos)mutable)))
/*  418 */         return;  while (mutable.getY() < i) {
/*  419 */         mutable.move(Direction.UP);
/*  420 */         world.setBlockState((BlockPos)mutable, state, 2);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected void fillSupportBeam(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) {
/*  427 */       BlockPos.Mutable mutable = offsetPos(x, y, z);
/*  428 */       if (!box.contains((Vec3i)mutable))
/*  429 */         return;  int i = mutable.getY();
/*  430 */       int j = 1;
/*  431 */       boolean bl = true;
/*      */       
/*  433 */       for (boolean bl2 = true; bl || bl2; j++) {
/*  434 */         if (bl) {
/*  435 */           mutable.setY(i - j);
/*  436 */           BlockState blockState = world.getBlockState((BlockPos)mutable);
/*  437 */           boolean bl3 = (canReplace(blockState) && !blockState.isOf(Blocks.LAVA));
/*  438 */           if (!bl3 && isUpsideSolidFullSquare((WorldView)world, (BlockPos)mutable, blockState)) {
/*  439 */             fillColumn(world, state, mutable, i - j + 1, i);
/*      */             
/*      */             return;
/*      */           } 
/*  443 */           bl = (j <= 20 && bl3 && mutable.getY() > world.getBottomY() + 1);
/*      */         } 
/*      */         
/*  446 */         if (bl2) {
/*  447 */           mutable.setY(i + j);
/*  448 */           BlockState blockState = world.getBlockState((BlockPos)mutable);
/*  449 */           boolean bl3 = canReplace(blockState);
/*  450 */           if (!bl3 && sideCoversSmallSquare((WorldView)world, (BlockPos)mutable, blockState)) {
/*  451 */             world.setBlockState((BlockPos)mutable.setY(i + 1), this.mineshaftType.getFence(), 2);
/*  452 */             fillColumn(world, Blocks.CHAIN.getDefaultState(), mutable, i + 2, i + j);
/*      */             
/*      */             return;
/*      */           } 
/*  456 */           bl2 = (j <= 50 && bl3 && mutable.getY() < world.getTopYInclusive());
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private static void fillColumn(StructureWorldAccess world, BlockState state, BlockPos.Mutable pos, int startY, int endY) {
/*  463 */       for (int i = startY; i < endY; i++) {
/*  464 */         world.setBlockState((BlockPos)pos.setY(i), state, 2);
/*      */       }
/*      */     }
/*      */     
/*      */     private boolean isUpsideSolidFullSquare(WorldView world, BlockPos pos, BlockState state) {
/*  469 */       return state.isSideSolidFullSquare((BlockView)world, pos, Direction.UP);
/*      */     }
/*      */     
/*      */     private boolean sideCoversSmallSquare(WorldView world, BlockPos pos, BlockState state) {
/*  473 */       return (Block.sideCoversSmallSquare(world, pos, Direction.DOWN) && !(state.getBlock() instanceof net.minecraft.block.FallingBlock));
/*      */     }
/*      */     
/*      */     private void generateSupports(StructureWorldAccess world, BlockBox boundingBox, int minX, int minY, int z, int maxY, int maxX, Random random) {
/*  477 */       if (!isSolidCeiling((BlockView)world, boundingBox, minX, maxX, maxY, z))
/*  478 */         return;  BlockState blockState = this.mineshaftType.getPlanks();
/*  479 */       BlockState blockState2 = this.mineshaftType.getFence();
/*  480 */       fillWithOutline(world, boundingBox, minX, minY, z, minX, maxY - 1, z, (BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true)), AIR, false);
/*  481 */       fillWithOutline(world, boundingBox, maxX, minY, z, maxX, maxY - 1, z, (BlockState)blockState2.with((Property)FenceBlock.EAST, Boolean.valueOf(true)), AIR, false);
/*  482 */       if (random.nextInt(4) == 0) {
/*  483 */         fillWithOutline(world, boundingBox, minX, maxY, z, minX, maxY, z, blockState, AIR, false);
/*  484 */         fillWithOutline(world, boundingBox, maxX, maxY, z, maxX, maxY, z, blockState, AIR, false);
/*      */       } else {
/*  486 */         fillWithOutline(world, boundingBox, minX, maxY, z, maxX, maxY, z, blockState, AIR, false);
/*  487 */         addBlockWithRandomThreshold(world, boundingBox, random, 0.05F, minX + 1, maxY, z - 1, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.SOUTH));
/*      */ 
/*      */         
/*  490 */         addBlockWithRandomThreshold(world, boundingBox, random, 0.05F, minX + 1, maxY, z + 1, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.NORTH));
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void addCobwebsUnderground(StructureWorldAccess world, BlockBox box, Random random, float threshold, int x, int y, int z) {
/*  498 */       if (isUnderSeaLevel((WorldView)world, x, y, z, box) && random.nextFloat() < threshold && hasSolidNeighborBlocks(world, box, x, y, z, 2)) {
/*  499 */         addBlock(world, Blocks.COBWEB.getDefaultState(), x, y, z, box);
/*      */       }
/*      */     }
/*      */     
/*      */     private boolean hasSolidNeighborBlocks(StructureWorldAccess world, BlockBox box, int x, int y, int z, int count) {
/*  504 */       BlockPos.Mutable mutable = offsetPos(x, y, z);
/*  505 */       int i = 0;
/*      */       
/*  507 */       for (Direction direction : Direction.values()) {
/*  508 */         mutable.move(direction);
/*  509 */         if (box.contains((Vec3i)mutable) && world.getBlockState((BlockPos)mutable).isSideSolidFullSquare((BlockView)world, (BlockPos)mutable, direction.getOpposite()) && 
/*  510 */           ++i >= count) {
/*  511 */           return true;
/*      */         }
/*      */ 
/*      */         
/*  515 */         mutable.move(direction.getOpposite());
/*      */       } 
/*      */       
/*  518 */       return false;
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class MineshaftCrossing extends MineshaftPart {
/*      */     private final Direction direction;
/*      */     private final boolean twoFloors;
/*      */     
/*      */     public MineshaftCrossing(NbtCompound nbt) {
/*  527 */       super(StructurePieceType.MINESHAFT_CROSSING, nbt);
/*  528 */       this.twoFloors = nbt.getBoolean("tf", false);
/*  529 */       this.direction = nbt.get("D", Direction.HORIZONTAL_QUARTER_TURNS_CODEC).orElse(Direction.SOUTH);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  534 */       super.writeNbt(context, nbt);
/*  535 */       nbt.putBoolean("tf", this.twoFloors);
/*  536 */       nbt.put("D", Direction.HORIZONTAL_QUARTER_TURNS_CODEC, this.direction);
/*      */     }
/*      */     
/*      */     public MineshaftCrossing(int chainLength, BlockBox boundingBox, @Nullable Direction orientation, MineshaftStructure.Type type) {
/*  540 */       super(StructurePieceType.MINESHAFT_CROSSING, chainLength, type, boundingBox);
/*  541 */       this.direction = orientation;
/*  542 */       this.twoFloors = (boundingBox.getBlockCountY() > 3);
/*      */     }
/*      */     @Nullable
/*      */     public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) {
/*      */       int i;
/*      */       BlockBox blockBox;
/*  548 */       if (random.nextInt(4) == 0) {
/*  549 */         i = 6;
/*      */       } else {
/*  551 */         i = 2;
/*      */       } 
/*  553 */       switch (MineshaftGenerator.null.field_14417[orientation.ordinal()]) { default:
/*  554 */           blockBox = new BlockBox(-1, 0, -4, 3, i, 0); break;
/*  555 */         case 2: blockBox = new BlockBox(-1, 0, 0, 3, i, 4); break;
/*  556 */         case 3: blockBox = new BlockBox(-4, 0, -1, 0, i, 3); break;
/*  557 */         case 4: blockBox = new BlockBox(0, 0, -1, 4, i, 3); break; }
/*      */       
/*  559 */       blockBox.move(x, y, z);
/*  560 */       return (holder.getIntersecting(blockBox) != null) ? null : blockBox;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  565 */       int i = getChainLength();
/*  566 */       switch (MineshaftGenerator.null.field_14417[this.direction.ordinal()]) {
/*      */ 
/*      */         
/*      */         default:
/*  570 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */           
/*  573 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.WEST, i);
/*      */ 
/*      */           
/*  576 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.EAST, i);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 2:
/*  581 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */ 
/*      */           
/*  584 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.WEST, i);
/*      */ 
/*      */           
/*  587 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.EAST, i);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 3:
/*  592 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */           
/*  595 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */ 
/*      */           
/*  598 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.WEST, i);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 4:
/*  603 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */           
/*  606 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */ 
/*      */           
/*  609 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, Direction.EAST, i);
/*      */           break;
/*      */       } 
/*      */       
/*  613 */       if (this.twoFloors) {
/*  614 */         if (random.nextBoolean())
/*      */         {
/*  616 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY() + 3 + 1, this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */         }
/*      */ 
/*      */         
/*  620 */         if (random.nextBoolean())
/*      */         {
/*  622 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + 3 + 1, this.boundingBox.getMinZ() + 1, Direction.WEST, i);
/*      */         }
/*      */ 
/*      */         
/*  626 */         if (random.nextBoolean())
/*      */         {
/*  628 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + 3 + 1, this.boundingBox.getMinZ() + 1, Direction.EAST, i);
/*      */         }
/*      */ 
/*      */         
/*  632 */         if (random.nextBoolean())
/*      */         {
/*  634 */           MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY() + 3 + 1, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */         }
/*      */       } 
/*      */     }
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
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  650 */       if (cannotGenerate((WorldAccess)world, chunkBox))
/*  651 */         return;  BlockState blockState = this.mineshaftType.getPlanks();
/*  652 */       if (this.twoFloors) {
/*  653 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ(), this.boundingBox.getMaxX() - 1, this.boundingBox.getMinY() + 3 - 1, this.boundingBox.getMaxZ(), AIR, AIR, false);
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
/*  666 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX(), this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxX(), this.boundingBox.getMinY() + 3 - 1, this.boundingBox.getMaxZ() - 1, AIR, AIR, false);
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
/*  679 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMaxY() - 2, this.boundingBox.getMinZ(), this.boundingBox.getMaxX() - 1, this.boundingBox.getMaxY(), this.boundingBox.getMaxZ(), AIR, AIR, false);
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
/*  692 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX(), this.boundingBox.getMaxY() - 2, this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxX(), this.boundingBox.getMaxY(), this.boundingBox.getMaxZ() - 1, AIR, AIR, false);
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
/*  705 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY() + 3, this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxX() - 1, this.boundingBox.getMinY() + 3, this.boundingBox.getMaxZ() - 1, AIR, AIR, false);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */       else {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  719 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ(), this.boundingBox.getMaxX() - 1, this.boundingBox.getMaxY(), this.boundingBox.getMaxZ(), AIR, AIR, false);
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
/*  732 */         fillWithOutline(world, chunkBox, this.boundingBox.getMinX(), this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxX(), this.boundingBox.getMaxY(), this.boundingBox.getMaxZ() - 1, AIR, AIR, false);
/*      */       } 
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
/*  747 */       generateCrossingPillar(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxY());
/*      */ 
/*      */       
/*  750 */       generateCrossingPillar(world, chunkBox, this.boundingBox.getMinX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() - 1, this.boundingBox.getMaxY());
/*      */ 
/*      */       
/*  753 */       generateCrossingPillar(world, chunkBox, this.boundingBox.getMaxX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ() + 1, this.boundingBox.getMaxY());
/*      */ 
/*      */       
/*  756 */       generateCrossingPillar(world, chunkBox, this.boundingBox.getMaxX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMaxZ() - 1, this.boundingBox.getMaxY());
/*      */ 
/*      */       
/*  759 */       int i = this.boundingBox.getMinY() - 1;
/*      */       
/*  761 */       for (int j = this.boundingBox.getMinX(); j <= this.boundingBox.getMaxX(); j++) {
/*  762 */         for (int k = this.boundingBox.getMinZ(); k <= this.boundingBox.getMaxZ(); k++) {
/*  763 */           tryPlaceFloor(world, chunkBox, blockState, j, i, k);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private void generateCrossingPillar(StructureWorldAccess world, BlockBox boundingBox, int x, int minY, int z, int maxY) {
/*  770 */       if (!getBlockAt((BlockView)world, x, maxY + 1, z, boundingBox).isAir())
/*  771 */         fillWithOutline(world, boundingBox, x, minY, z, x, maxY, z, this.mineshaftType.getPlanks(), AIR, false); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static abstract class MineshaftPart
/*      */     extends StructurePiece {
/*      */     protected MineshaftStructure.Type mineshaftType;
/*      */     
/*      */     public MineshaftPart(StructurePieceType structurePieceType, int chainLength, MineshaftStructure.Type type, BlockBox box) {
/*  780 */       super(structurePieceType, chainLength, box);
/*  781 */       this.mineshaftType = type;
/*      */     }
/*      */     
/*      */     public MineshaftPart(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/*  785 */       super(structurePieceType, nbtCompound);
/*  786 */       this.mineshaftType = MineshaftStructure.Type.byId(nbtCompound.getInt("MST", 0));
/*      */     }
/*      */ 
/*      */     
/*      */     protected boolean canAddBlock(WorldView world, int x, int y, int z, BlockBox box) {
/*  791 */       BlockState blockState = getBlockAt((BlockView)world, x, y, z, box);
/*  792 */       return (!blockState.isOf(this.mineshaftType.getPlanks().getBlock()) && 
/*  793 */         !blockState.isOf(this.mineshaftType.getLog().getBlock()) && 
/*  794 */         !blockState.isOf(this.mineshaftType.getFence().getBlock()) && 
/*  795 */         !blockState.isOf(Blocks.CHAIN));
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  800 */       nbt.putInt("MST", this.mineshaftType.ordinal());
/*      */     }
/*      */     
/*      */     protected boolean isSolidCeiling(BlockView world, BlockBox boundingBox, int minX, int maxX, int y, int z) {
/*  804 */       for (int i = minX; i <= maxX; i++) {
/*  805 */         if (getBlockAt(world, i, y + 1, z, boundingBox).isAir()) {
/*  806 */           return false;
/*      */         }
/*      */       } 
/*      */       
/*  810 */       return true;
/*      */     }
/*      */     
/*      */     protected boolean cannotGenerate(WorldAccess world, BlockBox box) {
/*  814 */       int i = Math.max(this.boundingBox.getMinX() - 1, box.getMinX());
/*  815 */       int j = Math.max(this.boundingBox.getMinY() - 1, box.getMinY());
/*  816 */       int k = Math.max(this.boundingBox.getMinZ() - 1, box.getMinZ());
/*  817 */       int l = Math.min(this.boundingBox.getMaxX() + 1, box.getMaxX());
/*  818 */       int m = Math.min(this.boundingBox.getMaxY() + 1, box.getMaxY());
/*  819 */       int n = Math.min(this.boundingBox.getMaxZ() + 1, box.getMaxZ());
/*  820 */       BlockPos.Mutable mutable = new BlockPos.Mutable((i + l) / 2, (j + m) / 2, (k + n) / 2);
/*  821 */       if (world.getBiome((BlockPos)mutable).isIn(BiomeTags.MINESHAFT_BLOCKING))
/*  822 */         return true; 
/*      */       int o;
/*  824 */       for (o = i; o <= l; o++) {
/*  825 */         for (int p = k; p <= n; p++) {
/*  826 */           if (world.getBlockState((BlockPos)mutable.set(o, j, p)).isLiquid()) {
/*  827 */             return true;
/*      */           }
/*      */           
/*  830 */           if (world.getBlockState((BlockPos)mutable.set(o, m, p)).isLiquid()) {
/*  831 */             return true;
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  836 */       for (o = i; o <= l; o++) {
/*  837 */         for (int p = j; p <= m; p++) {
/*  838 */           if (world.getBlockState((BlockPos)mutable.set(o, p, k)).isLiquid()) {
/*  839 */             return true;
/*      */           }
/*      */           
/*  842 */           if (world.getBlockState((BlockPos)mutable.set(o, p, n)).isLiquid()) {
/*  843 */             return true;
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  848 */       for (o = k; o <= n; o++) {
/*  849 */         for (int p = j; p <= m; p++) {
/*  850 */           if (world.getBlockState((BlockPos)mutable.set(i, p, o)).isLiquid()) {
/*  851 */             return true;
/*      */           }
/*      */           
/*  854 */           if (world.getBlockState((BlockPos)mutable.set(l, p, o)).isLiquid()) {
/*  855 */             return true;
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  860 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     protected void tryPlaceFloor(StructureWorldAccess world, BlockBox box, BlockState state, int x, int y, int z) {
/*  865 */       if (!isUnderSeaLevel((WorldView)world, x, y, z, box))
/*  866 */         return;  BlockPos.Mutable mutable = offsetPos(x, y, z);
/*  867 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/*  868 */       if (!blockState.isSideSolidFullSquare((BlockView)world, (BlockPos)mutable, Direction.UP)) {
/*  869 */         world.setBlockState((BlockPos)mutable, state, 2);
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public static class MineshaftRoom
/*      */     extends MineshaftPart
/*      */   {
/*      */     private final List<BlockBox> entrances;
/*      */     
/*      */     public MineshaftRoom(int chainLength, Random random, int x, int z, MineshaftStructure.Type type) {
/*  880 */       super(StructurePieceType.MINESHAFT_ROOM, chainLength, type, new BlockBox(x, 50, z, x + 7 + random.nextInt(6), 54 + random.nextInt(6), z + 7 + random.nextInt(6))); this.entrances = Lists.newLinkedList();
/*      */       
/*  882 */       this.mineshaftType = type;
/*      */     }
/*      */     
/*      */     public MineshaftRoom(NbtCompound nbt) {
/*  886 */       super(StructurePieceType.MINESHAFT_ROOM, nbt); this.entrances = Lists.newLinkedList();
/*  887 */       this.entrances.addAll(nbt.get("Entrances", BlockBox.CODEC.listOf()).orElse(List.of()));
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  892 */       int i = getChainLength();
/*  893 */       int j = this.boundingBox.getBlockCountY() - 3 - 1;
/*  894 */       if (j <= 0) {
/*  895 */         j = 1;
/*      */       }
/*      */       
/*  898 */       int k = 0;
/*      */       
/*  900 */       while (k < this.boundingBox.getBlockCountX()) {
/*  901 */         k += random.nextInt(this.boundingBox.getBlockCountX());
/*  902 */         if (k + 3 > this.boundingBox.getBlockCountX()) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  907 */         MineshaftGenerator.MineshaftPart mineshaftPart = MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + k, this.boundingBox.getMinY() + random.nextInt(j) + 1, this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  916 */         if (mineshaftPart != null) {
/*  917 */           BlockBox blockBox = mineshaftPart.getBoundingBox();
/*  918 */           this.entrances.add(new BlockBox(blockBox.getMinX(), blockBox.getMinY(), this.boundingBox.getMinZ(), blockBox.getMaxX(), blockBox.getMaxY(), this.boundingBox.getMinZ() + 1));
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  924 */         k += 4;
/*      */       } 
/*      */       
/*  927 */       k = 0;
/*      */       
/*  929 */       while (k < this.boundingBox.getBlockCountX()) {
/*  930 */         k += random.nextInt(this.boundingBox.getBlockCountX());
/*  931 */         if (k + 3 > this.boundingBox.getBlockCountX()) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  936 */         MineshaftGenerator.MineshaftPart mineshaftPart = MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + k, this.boundingBox.getMinY() + random.nextInt(j) + 1, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  945 */         if (mineshaftPart != null) {
/*  946 */           BlockBox blockBox = mineshaftPart.getBoundingBox();
/*  947 */           this.entrances.add(new BlockBox(blockBox.getMinX(), blockBox.getMinY(), this.boundingBox.getMaxZ() - 1, blockBox.getMaxX(), blockBox.getMaxY(), this.boundingBox.getMaxZ()));
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  953 */         k += 4;
/*      */       } 
/*      */       
/*  956 */       k = 0;
/*      */       
/*  958 */       while (k < this.boundingBox.getBlockCountZ()) {
/*  959 */         k += random.nextInt(this.boundingBox.getBlockCountZ());
/*  960 */         if (k + 3 > this.boundingBox.getBlockCountZ()) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  965 */         MineshaftGenerator.MineshaftPart mineshaftPart = MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + random.nextInt(j) + 1, this.boundingBox.getMinZ() + k, Direction.WEST, i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  974 */         if (mineshaftPart != null) {
/*  975 */           BlockBox blockBox = mineshaftPart.getBoundingBox();
/*  976 */           this.entrances.add(new BlockBox(this.boundingBox.getMinX(), blockBox.getMinY(), blockBox.getMinZ(), this.boundingBox.getMinX() + 1, blockBox.getMaxY(), blockBox.getMaxZ()));
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  982 */         k += 4;
/*      */       } 
/*      */       
/*  985 */       k = 0;
/*      */       
/*  987 */       while (k < this.boundingBox.getBlockCountZ()) {
/*  988 */         k += random.nextInt(this.boundingBox.getBlockCountZ());
/*  989 */         if (k + 3 > this.boundingBox.getBlockCountZ()) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  994 */         StructurePiece structurePiece = MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + random.nextInt(j) + 1, this.boundingBox.getMinZ() + k, Direction.EAST, i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1003 */         if (structurePiece != null) {
/* 1004 */           BlockBox blockBox = structurePiece.getBoundingBox();
/* 1005 */           this.entrances.add(new BlockBox(this.boundingBox.getMaxX() - 1, blockBox.getMinY(), blockBox.getMinZ(), this.boundingBox.getMaxX(), blockBox.getMaxY(), blockBox.getMaxZ()));
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1011 */         k += 4;
/*      */       } 
/*      */     }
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
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1025 */       if (cannotGenerate((WorldAccess)world, chunkBox))
/* 1026 */         return;  fillWithOutline(world, chunkBox, this.boundingBox.getMinX(), this.boundingBox.getMinY() + 1, this.boundingBox.getMinZ(), this.boundingBox.getMaxX(), Math.min(this.boundingBox.getMinY() + 3, this.boundingBox.getMaxY()), this.boundingBox.getMaxZ(), AIR, AIR, false);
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
/* 1040 */       for (BlockBox blockBox : this.entrances) {
/* 1041 */         fillWithOutline(world, chunkBox, blockBox.getMinX(), blockBox.getMaxY() - 2, blockBox.getMinZ(), blockBox.getMaxX(), blockBox.getMaxY(), blockBox.getMaxZ(), AIR, AIR, false);
/*      */       }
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
/* 1056 */       fillHalfEllipsoid(world, chunkBox, this.boundingBox.getMinX(), this.boundingBox.getMinY() + 4, this.boundingBox.getMinZ(), this.boundingBox.getMaxX(), this.boundingBox.getMaxY(), this.boundingBox.getMaxZ(), AIR, false);
/*      */     }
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
/*      */     public void translate(int x, int y, int z) {
/* 1073 */       super.translate(x, y, z);
/*      */       
/* 1075 */       for (BlockBox blockBox : this.entrances) {
/* 1076 */         blockBox.move(x, y, z);
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1082 */       super.writeNbt(context, nbt);
/* 1083 */       nbt.put("Entrances", BlockBox.CODEC.listOf(), this.entrances);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class MineshaftStairs extends MineshaftPart {
/*      */     public MineshaftStairs(int chainLength, BlockBox boundingBox, Direction orientation, MineshaftStructure.Type type) {
/* 1089 */       super(StructurePieceType.MINESHAFT_STAIRS, chainLength, type, boundingBox);
/* 1090 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public MineshaftStairs(NbtCompound nbt) {
/* 1094 */       super(StructurePieceType.MINESHAFT_STAIRS, nbt);
/*      */     }
/*      */     @Nullable
/*      */     public static BlockBox getBoundingBox(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) {
/*      */       BlockBox blockBox;
/* 1099 */       switch (MineshaftGenerator.null.field_14417[orientation.ordinal()]) { default:
/* 1100 */           blockBox = new BlockBox(0, -5, -8, 2, 2, 0); break;
/* 1101 */         case 2: blockBox = new BlockBox(0, -5, 0, 2, 2, 8); break;
/* 1102 */         case 3: blockBox = new BlockBox(-8, -5, 0, 0, 2, 2); break;
/* 1103 */         case 4: blockBox = new BlockBox(0, -5, 0, 8, 2, 2); break; }
/*      */       
/* 1105 */       blockBox.move(x, y, z);
/* 1106 */       return (holder.getIntersecting(blockBox) != null) ? null : blockBox;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1111 */       int i = getChainLength();
/* 1112 */       Direction direction = getFacing();
/* 1113 */       if (direction != null) {
/* 1114 */         switch (MineshaftGenerator.null.field_14417[direction.ordinal()]) {
/*      */ 
/*      */           
/*      */           default:
/* 1118 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY(), this.boundingBox.getMinZ() - 1, Direction.NORTH, i);
/*      */             return;
/*      */ 
/*      */           
/*      */           case 2:
/* 1123 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX(), this.boundingBox.getMinY(), this.boundingBox.getMaxZ() + 1, Direction.SOUTH, i);
/*      */             return;
/*      */ 
/*      */           
/*      */           case 3:
/* 1128 */             MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ(), Direction.WEST, i);
/*      */             return;
/*      */           case 4:
/*      */             break;
/*      */         } 
/* 1133 */         MineshaftGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY(), this.boundingBox.getMinZ(), Direction.EAST, i);
/*      */       } 
/*      */     }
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
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1149 */       if (cannotGenerate((WorldAccess)world, chunkBox))
/* 1150 */         return;  fillWithOutline(world, chunkBox, 0, 5, 0, 2, 7, 1, AIR, AIR, false);
/* 1151 */       fillWithOutline(world, chunkBox, 0, 0, 7, 2, 2, 8, AIR, AIR, false);
/*      */       
/* 1153 */       for (int i = 0; i < 5; i++)
/* 1154 */         fillWithOutline(world, chunkBox, 0, 5 - i - ((i < 4) ? 1 : 0), 2 + i, 2, 7 - i, 2 + i, AIR, AIR, false); 
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\MineshaftGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */