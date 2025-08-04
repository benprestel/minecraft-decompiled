/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import com.mojang.serialization.Codec;
/*      */ import java.util.List;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.ButtonBlock;
/*      */ import net.minecraft.block.DoorBlock;
/*      */ import net.minecraft.block.EndPortalFrameBlock;
/*      */ import net.minecraft.block.FenceBlock;
/*      */ import net.minecraft.block.LadderBlock;
/*      */ import net.minecraft.block.PaneBlock;
/*      */ import net.minecraft.block.SlabBlock;
/*      */ import net.minecraft.block.StairsBlock;
/*      */ import net.minecraft.block.WallTorchBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*      */ import net.minecraft.block.enums.DoubleBlockHalf;
/*      */ import net.minecraft.block.enums.SlabType;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.dynamic.Codecs;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.StructureWorldAccess;
/*      */ import net.minecraft.world.gen.StructureAccessor;
/*      */ import net.minecraft.world.gen.chunk.ChunkGenerator;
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
/*      */ public class StrongholdGenerator
/*      */ {
/*      */   private static final int field_31624 = 3;
/*      */   private static final int field_31625 = 3;
/*      */   private static final int field_31626 = 50;
/*      */   private static final int field_31627 = 10;
/*      */   private static final boolean field_31628 = true;
/*      */   public static final int field_36417 = 64;
/*      */   
/*      */   public static void init() {
/*   71 */     possiblePieces = Lists.newArrayList();
/*      */     
/*   73 */     for (PieceData pieceData : ALL_PIECES) {
/*   74 */       pieceData.generatedCount = 0;
/*   75 */       possiblePieces.add(pieceData);
/*      */     } 
/*      */     
/*   78 */     activePieceType = null;
/*      */   }
/*      */   
/*      */   private static boolean checkRemainingPieces() {
/*   82 */     boolean bl = false;
/*   83 */     totalWeight = 0;
/*      */     
/*   85 */     for (PieceData pieceData : possiblePieces) {
/*   86 */       if (pieceData.limit > 0 && pieceData.generatedCount < pieceData.limit) {
/*   87 */         bl = true;
/*      */       }
/*      */       
/*   90 */       totalWeight += pieceData.weight;
/*      */     } 
/*      */     
/*   93 */     return bl;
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
/*      */   private static Piece createPiece(Class<? extends Piece> pieceType, StructurePiecesHolder holder, Random random, int x, int y, int z, @Nullable Direction orientation, int chainLength) {
/*  106 */     Piece piece = null;
/*  107 */     if (pieceType == Corridor.class) {
/*  108 */       piece = Corridor.create(holder, random, x, y, z, orientation, chainLength);
/*  109 */     } else if (pieceType == PrisonHall.class) {
/*  110 */       piece = PrisonHall.create(holder, random, x, y, z, orientation, chainLength);
/*  111 */     } else if (pieceType == LeftTurn.class) {
/*  112 */       piece = LeftTurn.create(holder, random, x, y, z, orientation, chainLength);
/*  113 */     } else if (pieceType == RightTurn.class) {
/*  114 */       piece = RightTurn.create(holder, random, x, y, z, orientation, chainLength);
/*  115 */     } else if (pieceType == SquareRoom.class) {
/*  116 */       piece = SquareRoom.create(holder, random, x, y, z, orientation, chainLength);
/*  117 */     } else if (pieceType == Stairs.class) {
/*  118 */       piece = Stairs.create(holder, random, x, y, z, orientation, chainLength);
/*  119 */     } else if (pieceType == SpiralStaircase.class) {
/*  120 */       piece = SpiralStaircase.create(holder, random, x, y, z, orientation, chainLength);
/*  121 */     } else if (pieceType == FiveWayCrossing.class) {
/*  122 */       piece = FiveWayCrossing.create(holder, random, x, y, z, orientation, chainLength);
/*  123 */     } else if (pieceType == ChestCorridor.class) {
/*  124 */       piece = ChestCorridor.create(holder, random, x, y, z, orientation, chainLength);
/*  125 */     } else if (pieceType == Library.class) {
/*  126 */       piece = Library.create(holder, random, x, y, z, orientation, chainLength);
/*  127 */     } else if (pieceType == PortalRoom.class) {
/*  128 */       piece = PortalRoom.create(holder, x, y, z, orientation, chainLength);
/*      */     } 
/*      */     
/*  131 */     return piece;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static Piece pickPiece(Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  137 */     if (!checkRemainingPieces()) {
/*  138 */       return null;
/*      */     }
/*  140 */     if (activePieceType != null) {
/*  141 */       Piece piece = createPiece(activePieceType, holder, random, x, y, z, orientation, chainLength);
/*  142 */       activePieceType = null;
/*  143 */       if (piece != null) {
/*  144 */         return piece;
/*      */       }
/*      */     } 
/*      */     
/*  148 */     int i = 0;
/*      */     
/*  150 */     while (i < 5) {
/*  151 */       i++;
/*  152 */       int j = random.nextInt(totalWeight);
/*      */       
/*  154 */       for (PieceData pieceData : possiblePieces) {
/*  155 */         j -= pieceData.weight;
/*  156 */         if (j < 0) {
/*  157 */           if (!pieceData.canGenerate(chainLength) || pieceData == start.lastPiece) {
/*      */             break;
/*      */           }
/*      */           
/*  161 */           Piece piece2 = createPiece(pieceData.pieceType, holder, random, x, y, z, orientation, chainLength);
/*  162 */           if (piece2 != null) {
/*  163 */             pieceData.generatedCount++;
/*  164 */             start.lastPiece = pieceData;
/*  165 */             if (!pieceData.canGenerate()) {
/*  166 */               possiblePieces.remove(pieceData);
/*      */             }
/*      */             
/*  169 */             return piece2;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  175 */     BlockBox blockBox = SmallCorridor.create(holder, random, x, y, z, orientation);
/*  176 */     return (blockBox != null && blockBox.getMinY() > 1) ? new SmallCorridor(chainLength, blockBox, orientation) : null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static StructurePiece pieceGenerator(Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, @Nullable Direction orientation, int chainLength) {
/*  183 */     if (chainLength > 50)
/*  184 */       return null; 
/*  185 */     if (Math.abs(x - start.getBoundingBox().getMinX()) > 112 || Math.abs(z - start.getBoundingBox().getMinZ()) > 112)
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  194 */       return null; } 
/*      */     StructurePiece structurePiece = pickPiece(start, holder, random, x, y, z, orientation, chainLength + 1);
/*      */     if (structurePiece != null) {
/*      */       holder.addPiece(structurePiece);
/*      */       start.pieces.add(structurePiece);
/*      */     } 
/*      */     return structurePiece;
/*      */   }
/*      */   public static class ChestCorridor extends Piece { private static final int SIZE_X = 5; private static final int SIZE_Y = 5; private static final int SIZE_Z = 7; private boolean chestGenerated;
/*      */     
/*      */     public ChestCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  205 */       super(StructurePieceType.STRONGHOLD_CHEST_CORRIDOR, chainLength, boundingBox);
/*  206 */       setOrientation(orientation);
/*  207 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public ChestCorridor(NbtCompound nbt) {
/*  211 */       super(StructurePieceType.STRONGHOLD_CHEST_CORRIDOR, nbt);
/*  212 */       this.chestGenerated = nbt.getBoolean("Chest", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  217 */       super.writeNbt(context, nbt);
/*  218 */       nbt.putBoolean("Chest", this.chestGenerated);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  223 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static ChestCorridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainlength) {
/*  229 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 7, orientation);
/*  230 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  232 */         return null;
/*      */       }
/*      */       return new ChestCorridor(chainlength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  245 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 6, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  246 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/*  247 */       generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 6);
/*  248 */       fillWithOutline(world, chunkBox, 3, 1, 2, 3, 1, 4, Blocks.STONE_BRICKS.getDefaultState(), Blocks.STONE_BRICKS.getDefaultState(), false);
/*  249 */       addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 1, chunkBox);
/*  250 */       addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 5, chunkBox);
/*  251 */       addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 2, chunkBox);
/*  252 */       addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 4, chunkBox);
/*      */       
/*  254 */       for (int i = 2; i <= 4; i++) {
/*  255 */         addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 2, 1, i, chunkBox);
/*      */       }
/*      */       
/*  258 */       if (!this.chestGenerated && chunkBox.contains((Vec3i)offsetPos(3, 2, 3))) {
/*  259 */         this.chestGenerated = true;
/*  260 */         addChest(world, chunkBox, random, 3, 2, 3, LootTables.STRONGHOLD_CORRIDOR_CHEST);
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class Corridor extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 5;
/*      */     private static final int SIZE_Z = 7;
/*      */     private final boolean leftExitExists;
/*      */     private final boolean rightExitExists;
/*      */     
/*      */     public Corridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  273 */       super(StructurePieceType.STRONGHOLD_CORRIDOR, chainLength, boundingBox);
/*  274 */       setOrientation(orientation);
/*  275 */       this.entryDoor = getRandomEntrance(random);
/*  276 */       this.leftExitExists = (random.nextInt(2) == 0);
/*  277 */       this.rightExitExists = (random.nextInt(2) == 0);
/*      */     }
/*      */     
/*      */     public Corridor(NbtCompound nbt) {
/*  281 */       super(StructurePieceType.STRONGHOLD_CORRIDOR, nbt);
/*  282 */       this.leftExitExists = nbt.getBoolean("Left", false);
/*  283 */       this.rightExitExists = nbt.getBoolean("Right", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  288 */       super.writeNbt(context, nbt);
/*  289 */       nbt.putBoolean("Left", this.leftExitExists);
/*  290 */       nbt.putBoolean("Right", this.rightExitExists);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  295 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*  296 */       if (this.leftExitExists) {
/*  297 */         fillNWOpening((StrongholdGenerator.Start)start, holder, random, 1, 2);
/*      */       }
/*      */       
/*  300 */       if (this.rightExitExists) {
/*  301 */         fillSEOpening((StrongholdGenerator.Start)start, holder, random, 1, 2);
/*      */       }
/*      */     }
/*      */     
/*      */     public static Corridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  306 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 7, orientation);
/*  307 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  309 */         return null;
/*      */       }
/*      */       return new Corridor(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  322 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 6, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  323 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/*  324 */       generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 6);
/*  325 */       BlockState blockState = (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.EAST);
/*  326 */       BlockState blockState2 = (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.WEST);
/*  327 */       addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 1, 2, 1, blockState);
/*  328 */       addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 3, 2, 1, blockState2);
/*  329 */       addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 1, 2, 5, blockState);
/*  330 */       addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 3, 2, 5, blockState2);
/*  331 */       if (this.leftExitExists) {
/*  332 */         fillWithOutline(world, chunkBox, 0, 1, 2, 0, 3, 4, AIR, AIR, false);
/*      */       }
/*      */       
/*  335 */       if (this.rightExitExists)
/*  336 */         fillWithOutline(world, chunkBox, 4, 1, 2, 4, 3, 4, AIR, AIR, false); 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class FiveWayCrossing
/*      */     extends Piece {
/*      */     protected static final int SIZE_X = 10;
/*      */     protected static final int SIZE_Y = 9;
/*      */     protected static final int SIZE_Z = 11;
/*      */     private final boolean lowerLeftExists;
/*      */     private final boolean upperLeftExists;
/*      */     private final boolean lowerRightExists;
/*      */     private final boolean upperRightExists;
/*      */     
/*      */     public FiveWayCrossing(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  351 */       super(StructurePieceType.STRONGHOLD_FIVE_WAY_CROSSING, chainLength, boundingBox);
/*  352 */       setOrientation(orientation);
/*  353 */       this.entryDoor = getRandomEntrance(random);
/*  354 */       this.lowerLeftExists = random.nextBoolean();
/*  355 */       this.upperLeftExists = random.nextBoolean();
/*  356 */       this.lowerRightExists = random.nextBoolean();
/*  357 */       this.upperRightExists = (random.nextInt(3) > 0);
/*      */     }
/*      */     
/*      */     public FiveWayCrossing(NbtCompound nbt) {
/*  361 */       super(StructurePieceType.STRONGHOLD_FIVE_WAY_CROSSING, nbt);
/*  362 */       this.lowerLeftExists = nbt.getBoolean("leftLow", false);
/*  363 */       this.upperLeftExists = nbt.getBoolean("leftHigh", false);
/*  364 */       this.lowerRightExists = nbt.getBoolean("rightLow", false);
/*  365 */       this.upperRightExists = nbt.getBoolean("rightHigh", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  370 */       super.writeNbt(context, nbt);
/*  371 */       nbt.putBoolean("leftLow", this.lowerLeftExists);
/*  372 */       nbt.putBoolean("leftHigh", this.upperLeftExists);
/*  373 */       nbt.putBoolean("rightLow", this.lowerRightExists);
/*  374 */       nbt.putBoolean("rightHigh", this.upperRightExists);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  379 */       int i = 3;
/*  380 */       int j = 5;
/*  381 */       Direction direction = getFacing();
/*  382 */       if (direction == Direction.WEST || direction == Direction.NORTH) {
/*  383 */         i = 8 - i;
/*  384 */         j = 8 - j;
/*      */       } 
/*      */       
/*  387 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 5, 1);
/*  388 */       if (this.lowerLeftExists) {
/*  389 */         fillNWOpening((StrongholdGenerator.Start)start, holder, random, i, 1);
/*      */       }
/*      */       
/*  392 */       if (this.upperLeftExists) {
/*  393 */         fillNWOpening((StrongholdGenerator.Start)start, holder, random, j, 7);
/*      */       }
/*      */       
/*  396 */       if (this.lowerRightExists) {
/*  397 */         fillSEOpening((StrongholdGenerator.Start)start, holder, random, i, 1);
/*      */       }
/*      */       
/*  400 */       if (this.upperRightExists) {
/*  401 */         fillSEOpening((StrongholdGenerator.Start)start, holder, random, j, 7);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static FiveWayCrossing create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  408 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -3, 0, 10, 9, 11, orientation);
/*  409 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  411 */         return null;
/*      */       }
/*      */       return new FiveWayCrossing(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  424 */       fillWithOutline(world, chunkBox, 0, 0, 0, 9, 8, 10, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  425 */       generateEntrance(world, random, chunkBox, this.entryDoor, 4, 3, 0);
/*  426 */       if (this.lowerLeftExists) {
/*  427 */         fillWithOutline(world, chunkBox, 0, 3, 1, 0, 5, 3, AIR, AIR, false);
/*      */       }
/*      */       
/*  430 */       if (this.lowerRightExists) {
/*  431 */         fillWithOutline(world, chunkBox, 9, 3, 1, 9, 5, 3, AIR, AIR, false);
/*      */       }
/*      */       
/*  434 */       if (this.upperLeftExists) {
/*  435 */         fillWithOutline(world, chunkBox, 0, 5, 7, 0, 7, 9, AIR, AIR, false);
/*      */       }
/*      */       
/*  438 */       if (this.upperRightExists) {
/*  439 */         fillWithOutline(world, chunkBox, 9, 5, 7, 9, 7, 9, AIR, AIR, false);
/*      */       }
/*      */       
/*  442 */       fillWithOutline(world, chunkBox, 5, 1, 10, 7, 3, 10, AIR, AIR, false);
/*  443 */       fillWithOutline(world, chunkBox, 1, 2, 1, 8, 2, 6, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  444 */       fillWithOutline(world, chunkBox, 4, 1, 5, 4, 4, 9, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  445 */       fillWithOutline(world, chunkBox, 8, 1, 5, 8, 4, 9, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  446 */       fillWithOutline(world, chunkBox, 1, 4, 7, 3, 4, 9, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  447 */       fillWithOutline(world, chunkBox, 1, 3, 5, 3, 3, 6, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  448 */       fillWithOutline(world, chunkBox, 1, 3, 4, 3, 3, 4, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  449 */       fillWithOutline(world, chunkBox, 1, 4, 6, 3, 4, 6, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  450 */       fillWithOutline(world, chunkBox, 5, 1, 7, 7, 1, 8, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  451 */       fillWithOutline(world, chunkBox, 5, 1, 9, 7, 1, 9, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  452 */       fillWithOutline(world, chunkBox, 5, 2, 7, 7, 2, 7, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  453 */       fillWithOutline(world, chunkBox, 4, 5, 7, 4, 5, 9, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  454 */       fillWithOutline(world, chunkBox, 8, 5, 7, 8, 5, 9, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), Blocks.SMOOTH_STONE_SLAB.getDefaultState(), false);
/*  455 */       fillWithOutline(world, chunkBox, 5, 5, 7, 7, 5, 9, (BlockState)Blocks.SMOOTH_STONE_SLAB.getDefaultState().with((Property)SlabBlock.TYPE, (Comparable)SlabType.DOUBLE), (BlockState)Blocks.SMOOTH_STONE_SLAB.getDefaultState().with((Property)SlabBlock.TYPE, (Comparable)SlabType.DOUBLE), false);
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
/*  468 */       addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.SOUTH), 6, 5, 6, chunkBox);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class LeftTurn extends Turn {
/*      */     public LeftTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  474 */       super(StructurePieceType.STRONGHOLD_LEFT_TURN, chainLength, boundingBox);
/*  475 */       setOrientation(orientation);
/*  476 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public LeftTurn(NbtCompound nbt) {
/*  480 */       super(StructurePieceType.STRONGHOLD_LEFT_TURN, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  485 */       Direction direction = getFacing();
/*  486 */       if (direction == Direction.NORTH || direction == Direction.EAST) {
/*      */ 
/*      */         
/*  489 */         fillNWOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */       } else {
/*      */         fillSEOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */       } 
/*      */     } public static LeftTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  494 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 5, orientation);
/*  495 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  497 */         return null;
/*      */       }
/*      */       return new LeftTurn(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  510 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 4, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  511 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/*  512 */       Direction direction = getFacing();
/*  513 */       if (direction == Direction.NORTH || direction == Direction.EAST) {
/*      */ 
/*      */         
/*  516 */         fillWithOutline(world, chunkBox, 0, 1, 1, 0, 3, 3, AIR, AIR, false);
/*      */       } else {
/*      */         fillWithOutline(world, chunkBox, 4, 1, 1, 4, 3, 3, AIR, AIR, false);
/*      */       } 
/*      */     } }
/*      */   
/*      */   public static class Library extends Piece { protected static final int SIZE_X = 14;
/*      */     protected static final int field_31636 = 6;
/*      */     protected static final int SIZE_Y = 11;
/*      */     protected static final int SIZE_Z = 15;
/*      */     private final boolean tall;
/*      */     
/*      */     public Library(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  529 */       super(StructurePieceType.STRONGHOLD_LIBRARY, chainLength, boundingBox);
/*  530 */       setOrientation(orientation);
/*  531 */       this.entryDoor = getRandomEntrance(random);
/*  532 */       this.tall = (boundingBox.getBlockCountY() > 6);
/*      */     }
/*      */     
/*      */     public Library(NbtCompound nbt) {
/*  536 */       super(StructurePieceType.STRONGHOLD_LIBRARY, nbt);
/*  537 */       this.tall = nbt.getBoolean("Tall", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  542 */       super.writeNbt(context, nbt);
/*  543 */       nbt.putBoolean("Tall", this.tall);
/*      */     }
/*      */     
/*      */     public static Library create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  547 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 14, 11, 15, orientation);
/*  548 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) {
/*  549 */         blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 14, 6, 15, orientation);
/*  550 */         if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) {
/*  551 */           return null;
/*      */         }
/*      */       } 
/*      */       
/*  555 */       return new Library(chainLength, random, blockBox, orientation);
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
/*  568 */       int i = 11;
/*  569 */       if (!this.tall) {
/*  570 */         i = 6;
/*      */       }
/*      */       
/*  573 */       fillWithOutline(world, chunkBox, 0, 0, 0, 13, i - 1, 14, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  574 */       generateEntrance(world, random, chunkBox, this.entryDoor, 4, 1, 0);
/*  575 */       fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.07F, 2, 1, 1, 11, 4, 13, Blocks.COBWEB.getDefaultState(), Blocks.COBWEB.getDefaultState(), false, false);
/*      */ 
/*      */       
/*  578 */       int j = 1;
/*  579 */       int k = 12;
/*      */       int l;
/*  581 */       for (l = 1; l <= 13; l++) {
/*  582 */         if ((l - 1) % 4 == 0) {
/*  583 */           fillWithOutline(world, chunkBox, 1, 1, l, 1, 4, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  584 */           fillWithOutline(world, chunkBox, 12, 1, l, 12, 4, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  585 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.EAST), 2, 3, l, chunkBox);
/*  586 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.WEST), 11, 3, l, chunkBox);
/*  587 */           if (this.tall) {
/*  588 */             fillWithOutline(world, chunkBox, 1, 6, l, 1, 9, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  589 */             fillWithOutline(world, chunkBox, 12, 6, l, 12, 9, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*      */           } 
/*      */         } else {
/*  592 */           fillWithOutline(world, chunkBox, 1, 1, l, 1, 4, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*  593 */           fillWithOutline(world, chunkBox, 12, 1, l, 12, 4, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*  594 */           if (this.tall) {
/*  595 */             fillWithOutline(world, chunkBox, 1, 6, l, 1, 9, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*  596 */             fillWithOutline(world, chunkBox, 12, 6, l, 12, 9, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  601 */       for (l = 3; l < 12; l += 2) {
/*  602 */         fillWithOutline(world, chunkBox, 3, 1, l, 4, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*  603 */         fillWithOutline(world, chunkBox, 6, 1, l, 7, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*  604 */         fillWithOutline(world, chunkBox, 9, 1, l, 10, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*      */       } 
/*      */       
/*  607 */       if (this.tall) {
/*  608 */         fillWithOutline(world, chunkBox, 1, 5, 1, 3, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  609 */         fillWithOutline(world, chunkBox, 10, 5, 1, 12, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  610 */         fillWithOutline(world, chunkBox, 4, 5, 1, 9, 5, 2, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  611 */         fillWithOutline(world, chunkBox, 4, 5, 12, 9, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*  612 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 9, 5, 11, chunkBox);
/*  613 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 8, 5, 11, chunkBox);
/*  614 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 9, 5, 10, chunkBox);
/*  615 */         BlockState blockState = (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  616 */         BlockState blockState2 = (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  617 */         fillWithOutline(world, chunkBox, 3, 6, 3, 3, 6, 11, blockState2, blockState2, false);
/*  618 */         fillWithOutline(world, chunkBox, 10, 6, 3, 10, 6, 9, blockState2, blockState2, false);
/*  619 */         fillWithOutline(world, chunkBox, 4, 6, 2, 9, 6, 2, blockState, blockState, false);
/*  620 */         fillWithOutline(world, chunkBox, 4, 6, 12, 7, 6, 12, blockState, blockState, false);
/*  621 */         addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 3, 6, 2, chunkBox);
/*  622 */         addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 3, 6, 12, chunkBox);
/*  623 */         addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 10, 6, 2, chunkBox);
/*      */         
/*  625 */         for (int m = 0; m <= 2; m++) {
/*  626 */           addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 8 + m, 6, 12 - m, chunkBox);
/*  627 */           if (m != 2) {
/*  628 */             addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 8 + m, 6, 11 - m, chunkBox);
/*      */           }
/*      */         } 
/*      */         
/*  632 */         BlockState blockState3 = (BlockState)Blocks.LADDER.getDefaultState().with((Property)LadderBlock.FACING, (Comparable)Direction.SOUTH);
/*  633 */         addBlock(world, blockState3, 10, 1, 13, chunkBox);
/*  634 */         addBlock(world, blockState3, 10, 2, 13, chunkBox);
/*  635 */         addBlock(world, blockState3, 10, 3, 13, chunkBox);
/*  636 */         addBlock(world, blockState3, 10, 4, 13, chunkBox);
/*  637 */         addBlock(world, blockState3, 10, 5, 13, chunkBox);
/*  638 */         addBlock(world, blockState3, 10, 6, 13, chunkBox);
/*  639 */         addBlock(world, blockState3, 10, 7, 13, chunkBox);
/*  640 */         int n = 7;
/*  641 */         int o = 7;
/*  642 */         BlockState blockState4 = (BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  643 */         addBlock(world, blockState4, 6, 9, 7, chunkBox);
/*  644 */         BlockState blockState5 = (BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true));
/*  645 */         addBlock(world, blockState5, 7, 9, 7, chunkBox);
/*  646 */         addBlock(world, blockState4, 6, 8, 7, chunkBox);
/*  647 */         addBlock(world, blockState5, 7, 8, 7, chunkBox);
/*  648 */         BlockState blockState6 = (BlockState)((BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  649 */         addBlock(world, blockState6, 6, 7, 7, chunkBox);
/*  650 */         addBlock(world, blockState6, 7, 7, 7, chunkBox);
/*  651 */         addBlock(world, blockState4, 5, 7, 7, chunkBox);
/*  652 */         addBlock(world, blockState5, 8, 7, 7, chunkBox);
/*  653 */         addBlock(world, (BlockState)blockState4.with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 6, 7, 6, chunkBox);
/*  654 */         addBlock(world, (BlockState)blockState4.with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 6, 7, 8, chunkBox);
/*  655 */         addBlock(world, (BlockState)blockState5.with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 7, 7, 6, chunkBox);
/*  656 */         addBlock(world, (BlockState)blockState5.with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 7, 7, 8, chunkBox);
/*  657 */         BlockState blockState7 = Blocks.TORCH.getDefaultState();
/*  658 */         addBlock(world, blockState7, 5, 8, 7, chunkBox);
/*  659 */         addBlock(world, blockState7, 8, 8, 7, chunkBox);
/*  660 */         addBlock(world, blockState7, 6, 8, 6, chunkBox);
/*  661 */         addBlock(world, blockState7, 6, 8, 8, chunkBox);
/*  662 */         addBlock(world, blockState7, 7, 8, 6, chunkBox);
/*  663 */         addBlock(world, blockState7, 7, 8, 8, chunkBox);
/*      */       } 
/*      */       
/*  666 */       addChest(world, chunkBox, random, 3, 3, 5, LootTables.STRONGHOLD_LIBRARY_CHEST);
/*  667 */       if (this.tall) {
/*  668 */         addBlock(world, AIR, 12, 9, 1, chunkBox);
/*  669 */         addChest(world, chunkBox, random, 12, 8, 1, LootTables.STRONGHOLD_LIBRARY_CHEST);
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   private static abstract class Piece extends StructurePiece {
/*      */     protected EntranceType entryDoor;
/*      */     
/*      */     protected Piece(StructurePieceType structurePieceType, int i, BlockBox blockBox) {
/*  678 */       super(structurePieceType, i, blockBox); this.entryDoor = EntranceType.OPENING;
/*      */     }
/*      */     
/*      */     public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/*  682 */       super(structurePieceType, nbtCompound); this.entryDoor = EntranceType.OPENING;
/*  683 */       this.entryDoor = nbtCompound.get("EntryDoor", EntranceType.CODEC).orElseThrow();
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  688 */       nbt.put("EntryDoor", EntranceType.CODEC, this.entryDoor);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected void generateEntrance(StructureWorldAccess world, Random random, BlockBox boundingBox, EntranceType type, int x, int y, int z) {
/*  694 */       switch (type.ordinal()) {
/*      */         case 0:
/*  696 */           fillWithOutline(world, boundingBox, x, y, z, x + 3 - 1, y + 3 - 1, z, AIR, AIR, false);
/*      */           break;
/*      */         case 1:
/*  699 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y, z, boundingBox);
/*  700 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y + 1, z, boundingBox);
/*  701 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y + 2, z, boundingBox);
/*  702 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 1, y + 2, z, boundingBox);
/*  703 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y + 2, z, boundingBox);
/*  704 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y + 1, z, boundingBox);
/*  705 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y, z, boundingBox);
/*  706 */           addBlock(world, Blocks.OAK_DOOR.getDefaultState(), x + 1, y, z, boundingBox);
/*  707 */           addBlock(world, (BlockState)Blocks.OAK_DOOR.getDefaultState().with((Property)DoorBlock.HALF, (Comparable)DoubleBlockHalf.UPPER), x + 1, y + 1, z, boundingBox);
/*      */           break;
/*      */         case 2:
/*  710 */           addBlock(world, Blocks.CAVE_AIR.getDefaultState(), x + 1, y, z, boundingBox);
/*  711 */           addBlock(world, Blocks.CAVE_AIR.getDefaultState(), x + 1, y + 1, z, boundingBox);
/*  712 */           addBlock(world, (BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true)), x, y, z, boundingBox);
/*  713 */           addBlock(world, (BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true)), x, y + 1, z, boundingBox);
/*  714 */           addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true)), x, y + 2, z, boundingBox);
/*  715 */           addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true)), x + 1, y + 2, z, boundingBox);
/*  716 */           addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true)), x + 2, y + 2, z, boundingBox);
/*  717 */           addBlock(world, (BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true)), x + 2, y + 1, z, boundingBox);
/*  718 */           addBlock(world, (BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true)), x + 2, y, z, boundingBox);
/*      */           break;
/*      */         case 3:
/*  721 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y, z, boundingBox);
/*  722 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y + 1, z, boundingBox);
/*  723 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x, y + 2, z, boundingBox);
/*  724 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 1, y + 2, z, boundingBox);
/*  725 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y + 2, z, boundingBox);
/*  726 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y + 1, z, boundingBox);
/*  727 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), x + 2, y, z, boundingBox);
/*  728 */           addBlock(world, Blocks.IRON_DOOR.getDefaultState(), x + 1, y, z, boundingBox);
/*  729 */           addBlock(world, (BlockState)Blocks.IRON_DOOR.getDefaultState().with((Property)DoorBlock.HALF, (Comparable)DoubleBlockHalf.UPPER), x + 1, y + 1, z, boundingBox);
/*  730 */           addBlock(world, (BlockState)Blocks.STONE_BUTTON.getDefaultState().with((Property)ButtonBlock.FACING, (Comparable)Direction.NORTH), x + 2, y + 1, z + 1, boundingBox);
/*  731 */           addBlock(world, (BlockState)Blocks.STONE_BUTTON.getDefaultState().with((Property)ButtonBlock.FACING, (Comparable)Direction.SOUTH), x + 2, y + 1, z - 1, boundingBox);
/*      */           break;
/*      */       } 
/*      */     }
/*      */     protected EntranceType getRandomEntrance(Random random) {
/*  736 */       int i = random.nextInt(5);
/*  737 */       switch (i)
/*      */       
/*      */       { 
/*      */         default:
/*  741 */           return EntranceType.OPENING;
/*      */         case 2:
/*  743 */           return EntranceType.WOOD_DOOR;
/*      */         case 3:
/*  745 */           return EntranceType.GRATES;
/*      */         case 4:
/*  747 */           break; }  return EntranceType.IRON_DOOR;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     @Nullable
/*      */     protected StructurePiece fillForwardOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int leftRightOffset, int heightOffset) {
/*  755 */       Direction direction = getFacing();
/*  756 */       if (direction != null) {
/*  757 */         switch (StrongholdGenerator.null.field_15293[direction.ordinal()]) {
/*      */           
/*      */           case 1:
/*  760 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, direction, getChainLength());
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
/*  771 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, direction, getChainLength());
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
/*  782 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, direction, getChainLength());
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
/*  793 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, direction, getChainLength());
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
/*  805 */       return null;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     protected StructurePiece fillNWOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset) {
/*  810 */       Direction direction = getFacing();
/*  811 */       if (direction != null) {
/*  812 */         switch (StrongholdGenerator.null.field_15293[direction.ordinal()]) {
/*      */           
/*      */           case 1:
/*  815 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.WEST, getChainLength());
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
/*  826 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.WEST, getChainLength());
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
/*  837 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, Direction.NORTH, getChainLength());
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
/*  848 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, Direction.NORTH, getChainLength());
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
/*  860 */       return null;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     protected StructurePiece fillSEOpening(StrongholdGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset) {
/*  865 */       Direction direction = getFacing();
/*  866 */       if (direction != null) {
/*  867 */         switch (StrongholdGenerator.null.field_15293[direction.ordinal()]) {
/*      */           
/*      */           case 1:
/*  870 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.EAST, getChainLength());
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
/*  881 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.EAST, getChainLength());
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
/*  892 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, getChainLength());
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
/*  903 */             return StrongholdGenerator.pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, getChainLength());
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
/*  915 */       return null;
/*      */     }
/*      */     
/*      */     protected static boolean isInBounds(BlockBox boundingBox) {
/*  919 */       return (boundingBox != null && boundingBox.getMinY() > 10);
/*      */     }
/*      */     
/*      */     protected enum EntranceType {
/*      */       OPENING, WOOD_DOOR, GRATES, IRON_DOOR;
/*      */       @Deprecated
/*      */       public static final Codec<EntranceType> CODEC = Codecs.enumByName(EntranceType::valueOf);
/*      */       
/*      */       static {
/*      */       
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PieceData {
/*      */     public final Class<? extends StrongholdGenerator.Piece> pieceType;
/*      */     public final int weight;
/*      */     public int generatedCount;
/*      */     public final int limit;
/*      */     
/*      */     public PieceData(Class<? extends StrongholdGenerator.Piece> pieceType, int weight, int limit) {
/*  940 */       this.pieceType = pieceType;
/*  941 */       this.weight = weight;
/*  942 */       this.limit = limit;
/*      */     }
/*      */     
/*      */     public boolean canGenerate(int chainLength) {
/*  946 */       return (this.limit == 0 || this.generatedCount < this.limit);
/*      */     }
/*      */     
/*      */     public boolean canGenerate() {
/*  950 */       return (this.limit == 0 || this.generatedCount < this.limit);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class PortalRoom extends Piece {
/*      */     protected static final int SIZE_X = 11;
/*      */     protected static final int SIZE_Y = 8;
/*      */     protected static final int SIZE_Z = 16;
/*      */     private boolean spawnerPlaced;
/*      */     
/*      */     public PortalRoom(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  961 */       super(StructurePieceType.STRONGHOLD_PORTAL_ROOM, chainLength, boundingBox);
/*  962 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public PortalRoom(NbtCompound nbt) {
/*  966 */       super(StructurePieceType.STRONGHOLD_PORTAL_ROOM, nbt);
/*  967 */       this.spawnerPlaced = nbt.getBoolean("Mob", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  972 */       super.writeNbt(context, nbt);
/*  973 */       nbt.putBoolean("Mob", this.spawnerPlaced);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  978 */       if (start != null) {
/*  979 */         ((StrongholdGenerator.Start)start).portalRoom = this;
/*      */       }
/*      */     }
/*      */     
/*      */     public static PortalRoom create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  984 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 11, 8, 16, orientation);
/*  985 */       return (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) ? null : new PortalRoom(chainLength, blockBox, orientation);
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
/*  998 */       fillWithOutline(world, chunkBox, 0, 0, 0, 10, 7, 15, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  999 */       generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.GRATES, 4, 1, 0);
/* 1000 */       int i = 6;
/* 1001 */       fillWithOutline(world, chunkBox, 1, 6, 1, 1, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1002 */       fillWithOutline(world, chunkBox, 9, 6, 1, 9, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1003 */       fillWithOutline(world, chunkBox, 2, 6, 1, 8, 6, 2, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1004 */       fillWithOutline(world, chunkBox, 2, 6, 14, 8, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1005 */       fillWithOutline(world, chunkBox, 1, 1, 1, 2, 1, 4, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1006 */       fillWithOutline(world, chunkBox, 8, 1, 1, 9, 1, 4, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1007 */       fillWithOutline(world, chunkBox, 1, 1, 1, 1, 1, 3, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1008 */       fillWithOutline(world, chunkBox, 9, 1, 1, 9, 1, 3, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1009 */       fillWithOutline(world, chunkBox, 3, 1, 8, 7, 1, 12, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1010 */       fillWithOutline(world, chunkBox, 4, 1, 9, 6, 1, 11, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1011 */       BlockState blockState = (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true));
/* 1012 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true));
/*      */       int j;
/* 1014 */       for (j = 3; j < 14; j += 2) {
/* 1015 */         fillWithOutline(world, chunkBox, 0, 3, j, 0, 4, j, blockState, blockState, false);
/* 1016 */         fillWithOutline(world, chunkBox, 10, 3, j, 10, 4, j, blockState, blockState, false);
/*      */       } 
/*      */       
/* 1019 */       for (j = 2; j < 9; j += 2) {
/* 1020 */         fillWithOutline(world, chunkBox, j, 3, 15, j, 4, 15, blockState2, blockState2, false);
/*      */       }
/*      */       
/* 1023 */       BlockState blockState3 = (BlockState)Blocks.STONE_BRICK_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/* 1024 */       fillWithOutline(world, chunkBox, 4, 1, 5, 6, 1, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1025 */       fillWithOutline(world, chunkBox, 4, 2, 6, 6, 2, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1026 */       fillWithOutline(world, chunkBox, 4, 3, 7, 6, 3, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*      */       
/* 1028 */       for (int k = 4; k <= 6; k++) {
/* 1029 */         addBlock(world, blockState3, k, 1, 4, chunkBox);
/* 1030 */         addBlock(world, blockState3, k, 2, 5, chunkBox);
/* 1031 */         addBlock(world, blockState3, k, 3, 6, chunkBox);
/*      */       } 
/*      */       
/* 1034 */       BlockState blockState4 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.NORTH);
/* 1035 */       BlockState blockState5 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.SOUTH);
/* 1036 */       BlockState blockState6 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.EAST);
/* 1037 */       BlockState blockState7 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.WEST);
/* 1038 */       boolean bl = true;
/* 1039 */       boolean[] bls = new boolean[12];
/*      */       
/* 1041 */       for (int l = 0; l < bls.length; l++) {
/* 1042 */         bls[l] = (random.nextFloat() > 0.9F);
/* 1043 */         bl &= bls[l];
/*      */       } 
/*      */       
/* 1046 */       addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[0])), 4, 3, 8, chunkBox);
/* 1047 */       addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[1])), 5, 3, 8, chunkBox);
/* 1048 */       addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[2])), 6, 3, 8, chunkBox);
/* 1049 */       addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[3])), 4, 3, 12, chunkBox);
/* 1050 */       addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[4])), 5, 3, 12, chunkBox);
/* 1051 */       addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[5])), 6, 3, 12, chunkBox);
/* 1052 */       addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[6])), 3, 3, 9, chunkBox);
/* 1053 */       addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[7])), 3, 3, 10, chunkBox);
/* 1054 */       addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[8])), 3, 3, 11, chunkBox);
/* 1055 */       addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[9])), 7, 3, 9, chunkBox);
/* 1056 */       addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[10])), 7, 3, 10, chunkBox);
/* 1057 */       addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[11])), 7, 3, 11, chunkBox);
/* 1058 */       if (bl) {
/* 1059 */         BlockState blockState8 = Blocks.END_PORTAL.getDefaultState();
/* 1060 */         addBlock(world, blockState8, 4, 3, 9, chunkBox);
/* 1061 */         addBlock(world, blockState8, 5, 3, 9, chunkBox);
/* 1062 */         addBlock(world, blockState8, 6, 3, 9, chunkBox);
/* 1063 */         addBlock(world, blockState8, 4, 3, 10, chunkBox);
/* 1064 */         addBlock(world, blockState8, 5, 3, 10, chunkBox);
/* 1065 */         addBlock(world, blockState8, 6, 3, 10, chunkBox);
/* 1066 */         addBlock(world, blockState8, 4, 3, 11, chunkBox);
/* 1067 */         addBlock(world, blockState8, 5, 3, 11, chunkBox);
/* 1068 */         addBlock(world, blockState8, 6, 3, 11, chunkBox);
/*      */       } 
/*      */       
/* 1071 */       if (!this.spawnerPlaced) {
/* 1072 */         BlockPos.Mutable mutable = offsetPos(5, 3, 6);
/* 1073 */         if (chunkBox.contains((Vec3i)mutable)) {
/* 1074 */           this.spawnerPlaced = true;
/* 1075 */           world.setBlockState((BlockPos)mutable, Blocks.SPAWNER.getDefaultState(), 2);
/* 1076 */           BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity;
/* 1077 */             mobSpawnerBlockEntity.setEntityType(EntityType.SILVERFISH, random); }
/*      */         
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class PrisonHall extends Piece {
/*      */     protected static final int SIZE_X = 9;
/*      */     protected static final int SIZE_Y = 5;
/*      */     protected static final int SIZE_Z = 11;
/*      */     
/*      */     public PrisonHall(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 1090 */       super(StructurePieceType.STRONGHOLD_PRISON_HALL, chainLength, boundingBox);
/* 1091 */       setOrientation(orientation);
/* 1092 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public PrisonHall(NbtCompound nbt) {
/* 1096 */       super(StructurePieceType.STRONGHOLD_PRISON_HALL, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1101 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */     }
/*      */     
/*      */     public static PrisonHall create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1105 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 9, 5, 11, orientation);
/* 1106 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1108 */         return null;
/*      */       }
/*      */       return new PrisonHall(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1121 */       fillWithOutline(world, chunkBox, 0, 0, 0, 8, 4, 10, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1122 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/* 1123 */       fillWithOutline(world, chunkBox, 1, 1, 10, 3, 3, 10, AIR, AIR, false);
/* 1124 */       fillWithOutline(world, chunkBox, 4, 1, 1, 4, 3, 1, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1125 */       fillWithOutline(world, chunkBox, 4, 1, 3, 4, 3, 3, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1126 */       fillWithOutline(world, chunkBox, 4, 1, 7, 4, 3, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1127 */       fillWithOutline(world, chunkBox, 4, 1, 9, 4, 3, 9, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*      */       
/* 1129 */       for (int i = 1; i <= 3; i++) {
/* 1130 */         addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true)), 4, i, 4, chunkBox);
/* 1131 */         addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true)), 4, i, 5, chunkBox);
/*      */ 
/*      */         
/* 1134 */         addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true)), 4, i, 6, chunkBox);
/* 1135 */         addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true)), 5, i, 5, chunkBox);
/* 1136 */         addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true)), 6, i, 5, chunkBox);
/* 1137 */         addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true)), 7, i, 5, chunkBox);
/*      */       } 
/*      */       
/* 1140 */       addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true)), 4, 3, 2, chunkBox);
/* 1141 */       addBlock(world, (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true)), 4, 3, 8, chunkBox);
/* 1142 */       BlockState blockState = (BlockState)Blocks.IRON_DOOR.getDefaultState().with((Property)DoorBlock.FACING, (Comparable)Direction.WEST);
/* 1143 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.IRON_DOOR.getDefaultState().with((Property)DoorBlock.FACING, (Comparable)Direction.WEST)).with((Property)DoorBlock.HALF, (Comparable)DoubleBlockHalf.UPPER);
/* 1144 */       addBlock(world, blockState, 4, 1, 2, chunkBox);
/* 1145 */       addBlock(world, blockState2, 4, 2, 2, chunkBox);
/* 1146 */       addBlock(world, blockState, 4, 1, 8, chunkBox);
/* 1147 */       addBlock(world, blockState2, 4, 2, 8, chunkBox);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class RightTurn extends Turn {
/*      */     public RightTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 1153 */       super(StructurePieceType.STRONGHOLD_RIGHT_TURN, chainLength, boundingBox);
/* 1154 */       setOrientation(orientation);
/* 1155 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public RightTurn(NbtCompound nbt) {
/* 1159 */       super(StructurePieceType.STRONGHOLD_RIGHT_TURN, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1164 */       Direction direction = getFacing();
/* 1165 */       if (direction == Direction.NORTH || direction == Direction.EAST) {
/*      */ 
/*      */         
/* 1168 */         fillSEOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */       } else {
/*      */         fillNWOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */       } 
/*      */     } public static RightTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1173 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 5, orientation);
/* 1174 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1176 */         return null;
/*      */       }
/*      */       return new RightTurn(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1189 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 4, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1190 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/* 1191 */       Direction direction = getFacing();
/* 1192 */       if (direction == Direction.NORTH || direction == Direction.EAST) {
/*      */ 
/*      */         
/* 1195 */         fillWithOutline(world, chunkBox, 4, 1, 1, 4, 3, 3, AIR, AIR, false);
/*      */       } else {
/*      */         fillWithOutline(world, chunkBox, 0, 1, 1, 0, 3, 3, AIR, AIR, false);
/*      */       } 
/*      */     } }
/*      */   
/*      */   public static class SmallCorridor extends Piece { private final int length;
/*      */     
/*      */     public SmallCorridor(int chainLength, BlockBox boundingBox, Direction orientation) {
/* 1204 */       super(StructurePieceType.STRONGHOLD_SMALL_CORRIDOR, chainLength, boundingBox);
/* 1205 */       setOrientation(orientation);
/* 1206 */       this.length = (orientation == Direction.NORTH || orientation == Direction.SOUTH) ? boundingBox.getBlockCountZ() : boundingBox.getBlockCountX();
/*      */     }
/*      */     
/*      */     public SmallCorridor(NbtCompound nbt) {
/* 1210 */       super(StructurePieceType.STRONGHOLD_SMALL_CORRIDOR, nbt);
/* 1211 */       this.length = nbt.getInt("Steps", 0);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1216 */       super.writeNbt(context, nbt);
/* 1217 */       nbt.putInt("Steps", this.length);
/*      */     }
/*      */     
/*      */     public static BlockBox create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation) {
/* 1221 */       int i = 3;
/* 1222 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 4, orientation);
/* 1223 */       StructurePiece structurePiece = holder.getIntersecting(blockBox);
/* 1224 */       if (structurePiece == null) {
/* 1225 */         return null;
/*      */       }
/* 1227 */       if (structurePiece.getBoundingBox().getMinY() == blockBox.getMinY()) {
/* 1228 */         for (int j = 2; j >= 1; j--) {
/* 1229 */           blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, j, orientation);
/* 1230 */           if (!structurePiece.getBoundingBox().intersects(blockBox)) {
/* 1231 */             return BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, j + 1, orientation);
/*      */           }
/*      */         } 
/*      */       }
/*      */       
/* 1236 */       return null;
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
/* 1250 */       for (int i = 0; i < this.length; i++) {
/* 1251 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 0, 0, i, chunkBox);
/* 1252 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 0, i, chunkBox);
/* 1253 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 0, i, chunkBox);
/* 1254 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 0, i, chunkBox);
/* 1255 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 4, 0, i, chunkBox);
/*      */         
/* 1257 */         for (int j = 1; j <= 3; j++) {
/* 1258 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 0, j, i, chunkBox);
/* 1259 */           addBlock(world, Blocks.CAVE_AIR.getDefaultState(), 1, j, i, chunkBox);
/* 1260 */           addBlock(world, Blocks.CAVE_AIR.getDefaultState(), 2, j, i, chunkBox);
/* 1261 */           addBlock(world, Blocks.CAVE_AIR.getDefaultState(), 3, j, i, chunkBox);
/* 1262 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 4, j, i, chunkBox);
/*      */         } 
/*      */         
/* 1265 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 0, 4, i, chunkBox);
/* 1266 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 4, i, chunkBox);
/* 1267 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 4, i, chunkBox);
/* 1268 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 4, i, chunkBox);
/* 1269 */         addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 4, 4, i, chunkBox);
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   public static class SpiralStaircase extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 11;
/*      */     private static final int SIZE_Z = 5;
/*      */     private final boolean isStructureStart;
/*      */     
/*      */     public SpiralStaircase(StructurePieceType structurePieceType, int chainLength, int x, int z, Direction orientation) {
/* 1281 */       super(structurePieceType, chainLength, createBox(x, 64, z, orientation, 5, 11, 5));
/* 1282 */       this.isStructureStart = true;
/* 1283 */       setOrientation(orientation);
/* 1284 */       this.entryDoor = StrongholdGenerator.Piece.EntranceType.OPENING;
/*      */     }
/*      */     
/*      */     public SpiralStaircase(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 1288 */       super(StructurePieceType.STRONGHOLD_SPIRAL_STAIRCASE, chainLength, boundingBox);
/* 1289 */       this.isStructureStart = false;
/* 1290 */       setOrientation(orientation);
/* 1291 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public SpiralStaircase(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/* 1295 */       super(structurePieceType, nbtCompound);
/* 1296 */       this.isStructureStart = nbtCompound.getBoolean("Source", false);
/*      */     }
/*      */     
/*      */     public SpiralStaircase(NbtCompound nbt) {
/* 1300 */       this(StructurePieceType.STRONGHOLD_SPIRAL_STAIRCASE, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1305 */       super.writeNbt(context, nbt);
/* 1306 */       nbt.putBoolean("Source", this.isStructureStart);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1311 */       if (this.isStructureStart) {
/* 1312 */         StrongholdGenerator.activePieceType = (Class)StrongholdGenerator.FiveWayCrossing.class;
/*      */       }
/*      */       
/* 1315 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static SpiralStaircase create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1321 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -7, 0, 5, 11, 5, orientation);
/* 1322 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1324 */         return null;
/*      */       }
/*      */       return new SpiralStaircase(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1337 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 10, 4, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1338 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 7, 0);
/* 1339 */       generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 4);
/* 1340 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 6, 1, chunkBox);
/* 1341 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 5, 1, chunkBox);
/* 1342 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 1, 6, 1, chunkBox);
/* 1343 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 5, 2, chunkBox);
/* 1344 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 4, 3, chunkBox);
/* 1345 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 1, 5, 3, chunkBox);
/* 1346 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 4, 3, chunkBox);
/* 1347 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 3, 3, chunkBox);
/* 1348 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 3, 4, 3, chunkBox);
/* 1349 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 3, 2, chunkBox);
/* 1350 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 2, 1, chunkBox);
/* 1351 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 3, 3, 1, chunkBox);
/* 1352 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 2, 1, chunkBox);
/* 1353 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 1, 1, chunkBox);
/* 1354 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 1, 2, 1, chunkBox);
/* 1355 */       addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 1, 2, chunkBox);
/* 1356 */       addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 1, 1, 3, chunkBox);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class SquareRoom extends Piece {
/*      */     protected static final int SIZE_X = 11;
/*      */     protected static final int SIZE_Y = 7;
/*      */     protected static final int SIZE_Z = 11;
/*      */     protected final int roomType;
/*      */     
/*      */     public SquareRoom(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 1367 */       super(StructurePieceType.STRONGHOLD_SQUARE_ROOM, chainLength, boundingBox);
/* 1368 */       setOrientation(orientation);
/* 1369 */       this.entryDoor = getRandomEntrance(random);
/* 1370 */       this.roomType = random.nextInt(5);
/*      */     }
/*      */     
/*      */     public SquareRoom(NbtCompound nbt) {
/* 1374 */       super(StructurePieceType.STRONGHOLD_SQUARE_ROOM, nbt);
/* 1375 */       this.roomType = nbt.getInt("Type", 0);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1380 */       super.writeNbt(context, nbt);
/* 1381 */       nbt.putInt("Type", this.roomType);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1386 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 4, 1);
/* 1387 */       fillNWOpening((StrongholdGenerator.Start)start, holder, random, 1, 4);
/* 1388 */       fillSEOpening((StrongholdGenerator.Start)start, holder, random, 1, 4);
/*      */     }
/*      */     
/*      */     public static SquareRoom create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1392 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 11, 7, 11, orientation);
/* 1393 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1395 */         return null;
/*      */       }
/*      */       return new SquareRoom(chainLength, random, blockBox, orientation);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1408 */       fillWithOutline(world, chunkBox, 0, 0, 0, 10, 6, 10, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1409 */       generateEntrance(world, random, chunkBox, this.entryDoor, 4, 1, 0);
/* 1410 */       fillWithOutline(world, chunkBox, 4, 1, 10, 6, 3, 10, AIR, AIR, false);
/* 1411 */       fillWithOutline(world, chunkBox, 0, 1, 4, 0, 3, 6, AIR, AIR, false);
/* 1412 */       fillWithOutline(world, chunkBox, 10, 1, 4, 10, 3, 6, AIR, AIR, false);
/* 1413 */       switch (this.roomType) { default: return;
/*      */         case 0:
/* 1415 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 1, 5, chunkBox);
/* 1416 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 2, 5, chunkBox);
/* 1417 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 3, 5, chunkBox);
/* 1418 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.WEST), 4, 3, 5, chunkBox);
/* 1419 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.EAST), 6, 3, 5, chunkBox);
/* 1420 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.SOUTH), 5, 3, 4, chunkBox);
/* 1421 */           addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.NORTH), 5, 3, 6, chunkBox);
/* 1422 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 4, chunkBox);
/* 1423 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 5, chunkBox);
/* 1424 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 6, chunkBox);
/* 1425 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 4, chunkBox);
/* 1426 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 5, chunkBox);
/* 1427 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 6, chunkBox);
/* 1428 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 5, 1, 4, chunkBox);
/* 1429 */           addBlock(world, Blocks.SMOOTH_STONE_SLAB.getDefaultState(), 5, 1, 6, chunkBox);
/*      */         
/*      */         case 1:
/* 1432 */           for (i = 0; i < 5; i++) {
/* 1433 */             addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 1, 3 + i, chunkBox);
/* 1434 */             addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 7, 1, 3 + i, chunkBox);
/* 1435 */             addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3 + i, 1, 3, chunkBox);
/* 1436 */             addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3 + i, 1, 7, chunkBox);
/*      */           } 
/*      */           
/* 1439 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 1, 5, chunkBox);
/* 1440 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 2, 5, chunkBox);
/* 1441 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 5, 3, 5, chunkBox);
/* 1442 */           addBlock(world, Blocks.WATER.getDefaultState(), 5, 4, 5, chunkBox);
/*      */         case 2:
/*      */           break; }
/* 1445 */        int i; for (i = 1; i <= 9; i++) {
/* 1446 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 1, 3, i, chunkBox);
/* 1447 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 9, 3, i, chunkBox);
/*      */       } 
/*      */       
/* 1450 */       for (i = 1; i <= 9; i++) {
/* 1451 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), i, 3, 1, chunkBox);
/* 1452 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), i, 3, 9, chunkBox);
/*      */       } 
/*      */       
/* 1455 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 5, 1, 4, chunkBox);
/* 1456 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 5, 1, 6, chunkBox);
/* 1457 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 5, 3, 4, chunkBox);
/* 1458 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 5, 3, 6, chunkBox);
/* 1459 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 4, 1, 5, chunkBox);
/* 1460 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 6, 1, 5, chunkBox);
/* 1461 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 4, 3, 5, chunkBox);
/* 1462 */       addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 6, 3, 5, chunkBox);
/*      */       
/* 1464 */       for (i = 1; i <= 3; i++) {
/* 1465 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 4, i, 4, chunkBox);
/* 1466 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 6, i, 4, chunkBox);
/* 1467 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 4, i, 6, chunkBox);
/* 1468 */         addBlock(world, Blocks.COBBLESTONE.getDefaultState(), 6, i, 6, chunkBox);
/*      */       } 
/*      */       
/* 1471 */       addBlock(world, Blocks.WALL_TORCH.getDefaultState(), 5, 3, 5, chunkBox);
/*      */       
/* 1473 */       for (i = 2; i <= 8; i++) {
/* 1474 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 2, 3, i, chunkBox);
/* 1475 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 3, 3, i, chunkBox);
/* 1476 */         if (i <= 3 || i >= 7) {
/* 1477 */           addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 4, 3, i, chunkBox);
/* 1478 */           addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 5, 3, i, chunkBox);
/* 1479 */           addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 6, 3, i, chunkBox);
/*      */         } 
/*      */         
/* 1482 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 7, 3, i, chunkBox);
/* 1483 */         addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 8, 3, i, chunkBox);
/*      */       } 
/*      */       
/* 1486 */       BlockState blockState = (BlockState)Blocks.LADDER.getDefaultState().with((Property)LadderBlock.FACING, (Comparable)Direction.WEST);
/* 1487 */       addBlock(world, blockState, 9, 1, 3, chunkBox);
/* 1488 */       addBlock(world, blockState, 9, 2, 3, chunkBox);
/* 1489 */       addBlock(world, blockState, 9, 3, 3, chunkBox);
/* 1490 */       addChest(world, chunkBox, random, 3, 4, 8, LootTables.STRONGHOLD_CROSSING_CHEST);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Stairs
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 11;
/*      */     private static final int SIZE_Z = 8;
/*      */     
/*      */     public Stairs(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 1501 */       super(StructurePieceType.STRONGHOLD_STAIRS, chainLength, boundingBox);
/* 1502 */       setOrientation(orientation);
/* 1503 */       this.entryDoor = getRandomEntrance(random);
/*      */     }
/*      */     
/*      */     public Stairs(NbtCompound nbt) {
/* 1507 */       super(StructurePieceType.STRONGHOLD_STAIRS, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1512 */       fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*      */     }
/*      */     
/*      */     public static Stairs create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1516 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -7, 0, 5, 11, 8, orientation);
/* 1517 */       return (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) ? null : new Stairs(chainLength, random, blockBox, orientation);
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
/* 1530 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 10, 7, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1531 */       generateEntrance(world, random, chunkBox, this.entryDoor, 1, 7, 0);
/* 1532 */       generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 7);
/* 1533 */       BlockState blockState = (BlockState)Blocks.COBBLESTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.SOUTH);
/*      */       
/* 1535 */       for (int i = 0; i < 6; i++) {
/* 1536 */         addBlock(world, blockState, 1, 6 - i, 1 + i, chunkBox);
/* 1537 */         addBlock(world, blockState, 2, 6 - i, 1 + i, chunkBox);
/* 1538 */         addBlock(world, blockState, 3, 6 - i, 1 + i, chunkBox);
/* 1539 */         if (i < 5) {
/* 1540 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 1, 5 - i, 1 + i, chunkBox);
/* 1541 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 2, 5 - i, 1 + i, chunkBox);
/* 1542 */           addBlock(world, Blocks.STONE_BRICKS.getDefaultState(), 3, 5 - i, 1 + i, chunkBox);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Start extends SpiralStaircase {
/*      */     public StrongholdGenerator.PieceData lastPiece;
/*      */     @Nullable
/*      */     public StrongholdGenerator.PortalRoom portalRoom;
/*      */     public final List<StructurePiece> pieces;
/*      */     
/*      */     public Start(Random random, int i, int j) {
/* 1555 */       super(StructurePieceType.STRONGHOLD_START, 0, i, j, getRandomHorizontalDirection(random)); this.pieces = Lists.newArrayList();
/*      */     }
/*      */     
/*      */     public Start(NbtCompound nbtCompound) {
/* 1559 */       super(StructurePieceType.STRONGHOLD_START, nbtCompound); this.pieces = Lists.newArrayList();
/*      */     }
/*      */ 
/*      */     
/*      */     public BlockPos getCenter() {
/* 1564 */       return (this.portalRoom != null) ? this.portalRoom.getCenter() : super.getCenter();
/*      */     }
/*      */   }
/*      */   
/*      */   private static class StoneBrickRandomizer
/*      */     extends StructurePiece.BlockRandomizer {
/*      */     public void setBlock(Random random, int x, int y, int z, boolean placeBlock) {
/* 1571 */       if (placeBlock) {
/* 1572 */         float f = random.nextFloat();
/* 1573 */         if (f < 0.2F) {
/* 1574 */           this.block = Blocks.CRACKED_STONE_BRICKS.getDefaultState();
/* 1575 */         } else if (f < 0.5F) {
/* 1576 */           this.block = Blocks.MOSSY_STONE_BRICKS.getDefaultState();
/* 1577 */         } else if (f < 0.55F) {
/* 1578 */           this.block = Blocks.INFESTED_STONE_BRICKS.getDefaultState();
/*      */         } else {
/* 1580 */           this.block = Blocks.STONE_BRICKS.getDefaultState();
/*      */         } 
/*      */       } else {
/* 1583 */         this.block = Blocks.CAVE_AIR.getDefaultState();
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static abstract class Turn extends Piece {
/*      */     protected static final int SIZE_X = 5;
/*      */     protected static final int SIZE_Y = 5;
/*      */     protected static final int SIZE_Z = 5;
/*      */     
/*      */     protected Turn(StructurePieceType structurePieceType, int i, BlockBox blockBox) {
/* 1594 */       super(structurePieceType, i, blockBox);
/*      */     }
/*      */     
/*      */     public Turn(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/* 1598 */       super(structurePieceType, nbtCompound);
/* 1599 */     } } private static final PieceData[] ALL_PIECES = new PieceData[] { new PieceData((Class)Corridor.class, 40, 0), new PieceData((Class)PrisonHall.class, 5, 5), new PieceData((Class)LeftTurn.class, 20, 0), new PieceData((Class)RightTurn.class, 20, 0), new PieceData((Class)SquareRoom.class, 10, 6), new PieceData((Class)Stairs.class, 5, 5), new PieceData((Class)SpiralStaircase.class, 5, 5), new PieceData((Class)FiveWayCrossing.class, 5, 4), new PieceData((Class)ChestCorridor.class, 5, 4), new PieceData(Library.class, 10, 2) { public boolean canGenerate(int chainLength) { return (super.canGenerate(chainLength) && chainLength > 4); } }, new PieceData(PortalRoom.class, 20, 1) { public boolean canGenerate(int chainLength) { return (super.canGenerate(chainLength) && chainLength > 5); } } }; static final StoneBrickRandomizer STONE_BRICK_RANDOMIZER = new StoneBrickRandomizer();
/*      */   private static List<PieceData> possiblePieces;
/*      */   static Class<? extends Piece> activePieceType;
/*      */   private static int totalWeight;
/*      */   
/*      */   protected enum EntranceType {
/*      */     OPENING, WOOD_DOOR, GRATES, IRON_DOOR;
/*      */     @Deprecated
/*      */     public static final Codec<EntranceType> CODEC = Codecs.enumByName(EntranceType::valueOf);
/*      */     
/*      */     static {
/*      */     
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StrongholdGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */