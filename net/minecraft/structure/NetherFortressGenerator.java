/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import java.util.List;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.FenceBlock;
/*      */ import net.minecraft.block.StairsBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.state.property.Property;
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
/*      */ public class NetherFortressGenerator
/*      */ {
/*      */   private static final int field_31557 = 30;
/*      */   private static final int field_31558 = 10;
/*      */   public static final int field_34730 = 64;
/*      */   static final PieceData[] ALL_BRIDGE_PIECES = new PieceData[] { new PieceData((Class)Bridge.class, 30, 0, true), new PieceData((Class)BridgeCrossing.class, 10, 4), new PieceData((Class)BridgeSmallCrossing.class, 10, 4), new PieceData((Class)BridgeStairs.class, 10, 3), new PieceData((Class)BridgePlatform.class, 5, 2), new PieceData((Class)CorridorExit.class, 5, 1) };
/*      */   static final PieceData[] ALL_CORRIDOR_PIECES = new PieceData[] { new PieceData((Class)SmallCorridor.class, 25, 0, true), new PieceData((Class)CorridorCrossing.class, 15, 5), new PieceData((Class)CorridorRightTurn.class, 5, 10), new PieceData((Class)CorridorLeftTurn.class, 5, 10), new PieceData((Class)CorridorStairs.class, 10, 3, true), new PieceData((Class)CorridorBalcony.class, 7, 2), new PieceData((Class)CorridorNetherWartsRoom.class, 5, 2) };
/*      */   
/*      */   static Piece createPiece(PieceData pieceData, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*   50 */     Class<? extends Piece> class_ = pieceData.pieceType;
/*   51 */     Piece piece = null;
/*   52 */     if (class_ == Bridge.class) {
/*   53 */       piece = Bridge.create(holder, random, x, y, z, orientation, chainLength);
/*   54 */     } else if (class_ == BridgeCrossing.class) {
/*   55 */       piece = BridgeCrossing.create(holder, x, y, z, orientation, chainLength);
/*   56 */     } else if (class_ == BridgeSmallCrossing.class) {
/*   57 */       piece = BridgeSmallCrossing.create(holder, x, y, z, orientation, chainLength);
/*   58 */     } else if (class_ == BridgeStairs.class) {
/*   59 */       piece = BridgeStairs.create(holder, x, y, z, chainLength, orientation);
/*   60 */     } else if (class_ == BridgePlatform.class) {
/*   61 */       piece = BridgePlatform.create(holder, x, y, z, chainLength, orientation);
/*   62 */     } else if (class_ == CorridorExit.class) {
/*   63 */       piece = CorridorExit.create(holder, random, x, y, z, orientation, chainLength);
/*   64 */     } else if (class_ == SmallCorridor.class) {
/*   65 */       piece = SmallCorridor.create(holder, x, y, z, orientation, chainLength);
/*   66 */     } else if (class_ == CorridorRightTurn.class) {
/*   67 */       piece = CorridorRightTurn.create(holder, random, x, y, z, orientation, chainLength);
/*   68 */     } else if (class_ == CorridorLeftTurn.class) {
/*   69 */       piece = CorridorLeftTurn.create(holder, random, x, y, z, orientation, chainLength);
/*   70 */     } else if (class_ == CorridorStairs.class) {
/*   71 */       piece = CorridorStairs.create(holder, x, y, z, orientation, chainLength);
/*   72 */     } else if (class_ == CorridorBalcony.class) {
/*   73 */       piece = CorridorBalcony.create(holder, x, y, z, orientation, chainLength);
/*   74 */     } else if (class_ == CorridorCrossing.class) {
/*   75 */       piece = CorridorCrossing.create(holder, x, y, z, orientation, chainLength);
/*   76 */     } else if (class_ == CorridorNetherWartsRoom.class) {
/*   77 */       piece = CorridorNetherWartsRoom.create(holder, x, y, z, orientation, chainLength);
/*      */     } 
/*      */     
/*   80 */     return piece;
/*      */   }
/*      */   
/*      */   public static class Bridge extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 10;
/*      */     private static final int SIZE_Z = 19;
/*      */     
/*      */     public Bridge(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*   89 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE, chainLength, boundingBox);
/*   90 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public Bridge(NbtCompound nbt) {
/*   94 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*   99 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 1, 3, false);
/*      */     }
/*      */     
/*      */     public static Bridge create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  103 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -3, 0, 5, 10, 19, orientation);
/*  104 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  106 */         return null;
/*      */       }
/*      */       return new Bridge(chainLength, random, blockBox, orientation);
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
/*  119 */       fillWithOutline(world, chunkBox, 0, 3, 0, 4, 4, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  120 */       fillWithOutline(world, chunkBox, 1, 5, 0, 3, 7, 18, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  121 */       fillWithOutline(world, chunkBox, 0, 5, 0, 0, 5, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  122 */       fillWithOutline(world, chunkBox, 4, 5, 0, 4, 5, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  123 */       fillWithOutline(world, chunkBox, 0, 2, 0, 4, 2, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  124 */       fillWithOutline(world, chunkBox, 0, 2, 13, 4, 2, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  125 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 1, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  126 */       fillWithOutline(world, chunkBox, 0, 0, 15, 4, 1, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  128 */       for (int i = 0; i <= 4; i++) {
/*  129 */         for (int j = 0; j <= 2; j++) {
/*  130 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox);
/*  131 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, 18 - j, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  135 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  136 */       BlockState blockState2 = (BlockState)blockState.with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  137 */       BlockState blockState3 = (BlockState)blockState.with((Property)FenceBlock.WEST, Boolean.valueOf(true));
/*  138 */       fillWithOutline(world, chunkBox, 0, 1, 1, 0, 4, 1, blockState2, blockState2, false);
/*  139 */       fillWithOutline(world, chunkBox, 0, 3, 4, 0, 4, 4, blockState2, blockState2, false);
/*  140 */       fillWithOutline(world, chunkBox, 0, 3, 14, 0, 4, 14, blockState2, blockState2, false);
/*  141 */       fillWithOutline(world, chunkBox, 0, 1, 17, 0, 4, 17, blockState2, blockState2, false);
/*  142 */       fillWithOutline(world, chunkBox, 4, 1, 1, 4, 4, 1, blockState3, blockState3, false);
/*  143 */       fillWithOutline(world, chunkBox, 4, 3, 4, 4, 4, 4, blockState3, blockState3, false);
/*  144 */       fillWithOutline(world, chunkBox, 4, 3, 14, 4, 4, 14, blockState3, blockState3, false);
/*  145 */       fillWithOutline(world, chunkBox, 4, 1, 17, 4, 4, 17, blockState3, blockState3, false);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class BridgeCrossing extends Piece {
/*      */     private static final int SIZE_X = 19;
/*      */     private static final int SIZE_Y = 10;
/*      */     private static final int SIZE_Z = 19;
/*      */     
/*      */     public BridgeCrossing(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  155 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_CROSSING, chainLength, boundingBox);
/*  156 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     protected BridgeCrossing(int x, int z, Direction orientation) {
/*  160 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_CROSSING, 0, StructurePiece.createBox(x, 64, z, orientation, 19, 10, 19));
/*  161 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     protected BridgeCrossing(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/*  165 */       super(structurePieceType, nbtCompound);
/*      */     }
/*      */     
/*      */     public BridgeCrossing(NbtCompound nbt) {
/*  169 */       this(StructurePieceType.NETHER_FORTRESS_BRIDGE_CROSSING, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  174 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 8, 3, false);
/*  175 */       fillNWOpening((NetherFortressGenerator.Start)start, holder, random, 3, 8, false);
/*  176 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 3, 8, false);
/*      */     }
/*      */     
/*      */     public static BridgeCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  180 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -8, -3, 0, 19, 10, 19, orientation);
/*  181 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  183 */         return null;
/*      */       }
/*      */       return new BridgeCrossing(chainLength, blockBox, orientation);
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
/*  196 */       fillWithOutline(world, chunkBox, 7, 3, 0, 11, 4, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  197 */       fillWithOutline(world, chunkBox, 0, 3, 7, 18, 4, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  198 */       fillWithOutline(world, chunkBox, 8, 5, 0, 10, 7, 18, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  199 */       fillWithOutline(world, chunkBox, 0, 5, 8, 18, 7, 10, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  200 */       fillWithOutline(world, chunkBox, 7, 5, 0, 7, 5, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  201 */       fillWithOutline(world, chunkBox, 7, 5, 11, 7, 5, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  202 */       fillWithOutline(world, chunkBox, 11, 5, 0, 11, 5, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  203 */       fillWithOutline(world, chunkBox, 11, 5, 11, 11, 5, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  204 */       fillWithOutline(world, chunkBox, 0, 5, 7, 7, 5, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  205 */       fillWithOutline(world, chunkBox, 11, 5, 7, 18, 5, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  206 */       fillWithOutline(world, chunkBox, 0, 5, 11, 7, 5, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  207 */       fillWithOutline(world, chunkBox, 11, 5, 11, 18, 5, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  208 */       fillWithOutline(world, chunkBox, 7, 2, 0, 11, 2, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  209 */       fillWithOutline(world, chunkBox, 7, 2, 13, 11, 2, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  210 */       fillWithOutline(world, chunkBox, 7, 0, 0, 11, 1, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  211 */       fillWithOutline(world, chunkBox, 7, 0, 15, 11, 1, 18, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       int i;
/*  213 */       for (i = 7; i <= 11; i++) {
/*  214 */         for (int j = 0; j <= 2; j++) {
/*  215 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox);
/*  216 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, 18 - j, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  220 */       fillWithOutline(world, chunkBox, 0, 2, 7, 5, 2, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  221 */       fillWithOutline(world, chunkBox, 13, 2, 7, 18, 2, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  222 */       fillWithOutline(world, chunkBox, 0, 0, 7, 3, 1, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  223 */       fillWithOutline(world, chunkBox, 15, 0, 7, 18, 1, 11, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  225 */       for (i = 0; i <= 2; i++) {
/*  226 */         for (int j = 7; j <= 11; j++) {
/*  227 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox);
/*  228 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), 18 - i, -1, j, chunkBox);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class BridgeEnd extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 10;
/*      */     private static final int SIZE_Z = 8;
/*      */     private final int seed;
/*      */     
/*      */     public BridgeEnd(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  241 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_END, chainLength, boundingBox);
/*  242 */       setOrientation(orientation);
/*  243 */       this.seed = random.nextInt();
/*      */     }
/*      */     
/*      */     public BridgeEnd(NbtCompound nbt) {
/*  247 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_END, nbt);
/*  248 */       this.seed = nbt.getInt("Seed", 0);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static BridgeEnd create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  254 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -3, 0, 5, 10, 8, orientation);
/*  255 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  257 */         return null; } 
/*      */       return new BridgeEnd(chainLength, random, blockBox, orientation);
/*      */     }
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  262 */       super.writeNbt(context, nbt);
/*  263 */       nbt.putInt("Seed", this.seed);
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
/*  276 */       Random random2 = Random.create(this.seed);
/*      */       int i;
/*  278 */       for (i = 0; i <= 4; i++) {
/*  279 */         for (int j = 3; j <= 4; j++) {
/*  280 */           int k = random2.nextInt(8);
/*  281 */           fillWithOutline(world, chunkBox, i, j, 0, i, j, k, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */         } 
/*      */       } 
/*      */       
/*  285 */       i = random2.nextInt(8);
/*  286 */       fillWithOutline(world, chunkBox, 0, 5, 0, 0, 5, i, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  287 */       i = random2.nextInt(8);
/*  288 */       fillWithOutline(world, chunkBox, 4, 5, 0, 4, 5, i, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  290 */       for (i = 0; i <= 4; i++) {
/*  291 */         int j = random2.nextInt(5);
/*  292 */         fillWithOutline(world, chunkBox, i, 2, 0, i, 2, j, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       } 
/*      */       
/*  295 */       for (i = 0; i <= 4; i++) {
/*  296 */         for (int j = 0; j <= 1; j++) {
/*  297 */           int k = random2.nextInt(3);
/*  298 */           fillWithOutline(world, chunkBox, i, j, 0, i, j, k, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class BridgePlatform extends Piece {
/*      */     private static final int SIZE_X = 7;
/*      */     private static final int SIZE_Y = 8;
/*      */     private static final int SIZE_Z = 9;
/*      */     private boolean hasBlazeSpawner;
/*      */     
/*      */     public BridgePlatform(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  311 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_PLATFORM, chainLength, boundingBox);
/*  312 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public BridgePlatform(NbtCompound nbt) {
/*  316 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_PLATFORM, nbt);
/*  317 */       this.hasBlazeSpawner = nbt.getBoolean("Mob", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  322 */       super.writeNbt(context, nbt);
/*  323 */       nbt.putBoolean("Mob", this.hasBlazeSpawner);
/*      */     }
/*      */     
/*      */     public static BridgePlatform create(StructurePiecesHolder holder, int x, int y, int z, int chainLength, Direction orientation) {
/*  327 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -2, 0, 0, 7, 8, 9, orientation);
/*  328 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  330 */         return null;
/*      */       }
/*      */       return new BridgePlatform(chainLength, blockBox, orientation);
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
/*  343 */       fillWithOutline(world, chunkBox, 0, 2, 0, 6, 7, 7, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  344 */       fillWithOutline(world, chunkBox, 1, 0, 0, 5, 1, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  345 */       fillWithOutline(world, chunkBox, 1, 2, 1, 5, 2, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  346 */       fillWithOutline(world, chunkBox, 1, 3, 2, 5, 3, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  347 */       fillWithOutline(world, chunkBox, 1, 4, 3, 5, 4, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  348 */       fillWithOutline(world, chunkBox, 1, 2, 0, 1, 4, 2, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  349 */       fillWithOutline(world, chunkBox, 5, 2, 0, 5, 4, 2, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  350 */       fillWithOutline(world, chunkBox, 1, 5, 2, 1, 5, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  351 */       fillWithOutline(world, chunkBox, 5, 5, 2, 5, 5, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  352 */       fillWithOutline(world, chunkBox, 0, 5, 3, 0, 5, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  353 */       fillWithOutline(world, chunkBox, 6, 5, 3, 6, 5, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  354 */       fillWithOutline(world, chunkBox, 1, 5, 8, 5, 5, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  355 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  356 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  357 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 1, 6, 3, chunkBox);
/*  358 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 5, 6, 3, chunkBox);
/*  359 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true))).with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 0, 6, 3, chunkBox);
/*  360 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 6, 6, 3, chunkBox);
/*  361 */       fillWithOutline(world, chunkBox, 0, 6, 4, 0, 6, 7, blockState2, blockState2, false);
/*  362 */       fillWithOutline(world, chunkBox, 6, 6, 4, 6, 6, 7, blockState2, blockState2, false);
/*  363 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 0, 6, 8, chunkBox);
/*  364 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 6, 6, 8, chunkBox);
/*  365 */       fillWithOutline(world, chunkBox, 1, 6, 8, 5, 6, 8, blockState, blockState, false);
/*  366 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 1, 7, 8, chunkBox);
/*  367 */       fillWithOutline(world, chunkBox, 2, 7, 8, 4, 7, 8, blockState, blockState, false);
/*  368 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 5, 7, 8, chunkBox);
/*  369 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 2, 8, 8, chunkBox);
/*  370 */       addBlock(world, blockState, 3, 8, 8, chunkBox);
/*  371 */       addBlock(world, (BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 4, 8, 8, chunkBox);
/*  372 */       if (!this.hasBlazeSpawner) {
/*  373 */         BlockPos.Mutable mutable = offsetPos(3, 5, 5);
/*  374 */         if (chunkBox.contains((Vec3i)mutable)) {
/*  375 */           this.hasBlazeSpawner = true;
/*  376 */           world.setBlockState((BlockPos)mutable, Blocks.SPAWNER.getDefaultState(), 2);
/*  377 */           BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity;
/*  378 */             mobSpawnerBlockEntity.setEntityType(EntityType.BLAZE, random); }
/*      */         
/*      */         } 
/*      */       } 
/*      */       
/*  383 */       for (int i = 0; i <= 6; i++) {
/*  384 */         for (int j = 0; j <= 6; j++)
/*  385 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class BridgeSmallCrossing
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 7;
/*      */     private static final int SIZE_Y = 9;
/*      */     private static final int SIZE_Z = 7;
/*      */     
/*      */     public BridgeSmallCrossing(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  397 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_SMALL_CROSSING, chainLength, boundingBox);
/*  398 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public BridgeSmallCrossing(NbtCompound nbt) {
/*  402 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_SMALL_CROSSING, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  407 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 2, 0, false);
/*  408 */       fillNWOpening((NetherFortressGenerator.Start)start, holder, random, 0, 2, false);
/*  409 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 0, 2, false);
/*      */     }
/*      */     
/*      */     public static BridgeSmallCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  413 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -2, 0, 0, 7, 9, 7, orientation);
/*  414 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  416 */         return null;
/*      */       }
/*      */       return new BridgeSmallCrossing(chainLength, blockBox, orientation);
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
/*  429 */       fillWithOutline(world, chunkBox, 0, 0, 0, 6, 1, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  430 */       fillWithOutline(world, chunkBox, 0, 2, 0, 6, 7, 6, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  431 */       fillWithOutline(world, chunkBox, 0, 2, 0, 1, 6, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  432 */       fillWithOutline(world, chunkBox, 0, 2, 6, 1, 6, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  433 */       fillWithOutline(world, chunkBox, 5, 2, 0, 6, 6, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  434 */       fillWithOutline(world, chunkBox, 5, 2, 6, 6, 6, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  435 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 6, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  436 */       fillWithOutline(world, chunkBox, 0, 2, 5, 0, 6, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  437 */       fillWithOutline(world, chunkBox, 6, 2, 0, 6, 6, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  438 */       fillWithOutline(world, chunkBox, 6, 2, 5, 6, 6, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  439 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  440 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  441 */       fillWithOutline(world, chunkBox, 2, 6, 0, 4, 6, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  442 */       fillWithOutline(world, chunkBox, 2, 5, 0, 4, 5, 0, blockState, blockState, false);
/*  443 */       fillWithOutline(world, chunkBox, 2, 6, 6, 4, 6, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  444 */       fillWithOutline(world, chunkBox, 2, 5, 6, 4, 5, 6, blockState, blockState, false);
/*  445 */       fillWithOutline(world, chunkBox, 0, 6, 2, 0, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  446 */       fillWithOutline(world, chunkBox, 0, 5, 2, 0, 5, 4, blockState2, blockState2, false);
/*  447 */       fillWithOutline(world, chunkBox, 6, 6, 2, 6, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  448 */       fillWithOutline(world, chunkBox, 6, 5, 2, 6, 5, 4, blockState2, blockState2, false);
/*      */       
/*  450 */       for (int i = 0; i <= 6; i++) {
/*  451 */         for (int j = 0; j <= 6; j++)
/*  452 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class BridgeStairs
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 7;
/*      */     private static final int SIZE_Y = 11;
/*      */     private static final int SIZE_Z = 7;
/*      */     
/*      */     public BridgeStairs(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  464 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_STAIRS, chainLength, boundingBox);
/*  465 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public BridgeStairs(NbtCompound nbt) {
/*  469 */       super(StructurePieceType.NETHER_FORTRESS_BRIDGE_STAIRS, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  474 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 6, 2, false);
/*      */     }
/*      */     
/*      */     public static BridgeStairs create(StructurePiecesHolder holder, int x, int y, int z, int chainlength, Direction orientation) {
/*  478 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -2, 0, 0, 7, 11, 7, orientation);
/*  479 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  481 */         return null;
/*      */       }
/*      */       return new BridgeStairs(chainlength, blockBox, orientation);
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
/*  494 */       fillWithOutline(world, chunkBox, 0, 0, 0, 6, 1, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  495 */       fillWithOutline(world, chunkBox, 0, 2, 0, 6, 10, 6, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  496 */       fillWithOutline(world, chunkBox, 0, 2, 0, 1, 8, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  497 */       fillWithOutline(world, chunkBox, 5, 2, 0, 6, 8, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  498 */       fillWithOutline(world, chunkBox, 0, 2, 1, 0, 8, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  499 */       fillWithOutline(world, chunkBox, 6, 2, 1, 6, 8, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  500 */       fillWithOutline(world, chunkBox, 1, 2, 6, 5, 8, 6, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  501 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  502 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  503 */       fillWithOutline(world, chunkBox, 0, 3, 2, 0, 5, 4, blockState2, blockState2, false);
/*  504 */       fillWithOutline(world, chunkBox, 6, 3, 2, 6, 5, 2, blockState2, blockState2, false);
/*  505 */       fillWithOutline(world, chunkBox, 6, 3, 4, 6, 5, 4, blockState2, blockState2, false);
/*  506 */       addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 5, 2, 5, chunkBox);
/*  507 */       fillWithOutline(world, chunkBox, 4, 2, 5, 4, 3, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  508 */       fillWithOutline(world, chunkBox, 3, 2, 5, 3, 4, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  509 */       fillWithOutline(world, chunkBox, 2, 2, 5, 2, 5, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  510 */       fillWithOutline(world, chunkBox, 1, 2, 5, 1, 6, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  511 */       fillWithOutline(world, chunkBox, 1, 7, 1, 5, 7, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  512 */       fillWithOutline(world, chunkBox, 6, 8, 2, 6, 8, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  513 */       fillWithOutline(world, chunkBox, 2, 6, 0, 4, 8, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  514 */       fillWithOutline(world, chunkBox, 2, 5, 0, 4, 5, 0, blockState, blockState, false);
/*      */       
/*  516 */       for (int i = 0; i <= 6; i++) {
/*  517 */         for (int j = 0; j <= 6; j++)
/*  518 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorBalcony
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 9;
/*      */     private static final int SIZE_Y = 7;
/*      */     private static final int SIZE_Z = 9;
/*      */     
/*      */     public CorridorBalcony(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  530 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_BALCONY, chainLength, boundingBox);
/*  531 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public CorridorBalcony(NbtCompound nbt) {
/*  535 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_BALCONY, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  540 */       int i = 1;
/*  541 */       Direction direction = getFacing();
/*  542 */       if (direction == Direction.WEST || direction == Direction.NORTH) {
/*  543 */         i = 5;
/*      */       }
/*      */       
/*  546 */       fillNWOpening((NetherFortressGenerator.Start)start, holder, random, 0, i, (random.nextInt(8) > 0));
/*  547 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 0, i, (random.nextInt(8) > 0));
/*      */     }
/*      */     
/*      */     public static CorridorBalcony create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  551 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -3, 0, 0, 9, 7, 9, orientation);
/*  552 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  554 */         return null;
/*      */       }
/*      */       return new CorridorBalcony(chainLength, blockBox, orientation);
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
/*  567 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  568 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  569 */       fillWithOutline(world, chunkBox, 0, 0, 0, 8, 1, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  570 */       fillWithOutline(world, chunkBox, 0, 2, 0, 8, 5, 8, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  571 */       fillWithOutline(world, chunkBox, 0, 6, 0, 8, 6, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  572 */       fillWithOutline(world, chunkBox, 0, 2, 0, 2, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  573 */       fillWithOutline(world, chunkBox, 6, 2, 0, 8, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  574 */       fillWithOutline(world, chunkBox, 1, 3, 0, 1, 4, 0, blockState2, blockState2, false);
/*  575 */       fillWithOutline(world, chunkBox, 7, 3, 0, 7, 4, 0, blockState2, blockState2, false);
/*  576 */       fillWithOutline(world, chunkBox, 0, 2, 4, 8, 2, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  577 */       fillWithOutline(world, chunkBox, 1, 1, 4, 2, 2, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  578 */       fillWithOutline(world, chunkBox, 6, 1, 4, 7, 2, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  579 */       fillWithOutline(world, chunkBox, 1, 3, 8, 7, 3, 8, blockState2, blockState2, false);
/*  580 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 0, 3, 8, chunkBox);
/*  581 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 8, 3, 8, chunkBox);
/*  582 */       fillWithOutline(world, chunkBox, 0, 3, 6, 0, 3, 7, blockState, blockState, false);
/*  583 */       fillWithOutline(world, chunkBox, 8, 3, 6, 8, 3, 7, blockState, blockState, false);
/*  584 */       fillWithOutline(world, chunkBox, 0, 3, 4, 0, 5, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  585 */       fillWithOutline(world, chunkBox, 8, 3, 4, 8, 5, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  586 */       fillWithOutline(world, chunkBox, 1, 3, 5, 2, 5, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  587 */       fillWithOutline(world, chunkBox, 6, 3, 5, 7, 5, 5, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  588 */       fillWithOutline(world, chunkBox, 1, 4, 5, 1, 5, 5, blockState2, blockState2, false);
/*  589 */       fillWithOutline(world, chunkBox, 7, 4, 5, 7, 5, 5, blockState2, blockState2, false);
/*      */       
/*  591 */       for (int i = 0; i <= 5; i++) {
/*  592 */         for (int j = 0; j <= 8; j++)
/*  593 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), j, -1, i, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorCrossing
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 7;
/*      */     private static final int SIZE_Z = 5;
/*      */     
/*      */     public CorridorCrossing(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  605 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_CROSSING, chainLength, boundingBox);
/*  606 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public CorridorCrossing(NbtCompound nbt) {
/*  610 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_CROSSING, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  615 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 1, 0, true);
/*  616 */       fillNWOpening((NetherFortressGenerator.Start)start, holder, random, 0, 1, true);
/*  617 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 0, 1, true);
/*      */     }
/*      */     
/*      */     public static CorridorCrossing create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  621 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, 0, 0, 5, 7, 5, orientation);
/*  622 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  624 */         return null;
/*      */       }
/*      */       return new CorridorCrossing(chainLength, blockBox, orientation);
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
/*  637 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 1, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  638 */       fillWithOutline(world, chunkBox, 0, 2, 0, 4, 5, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  639 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  640 */       fillWithOutline(world, chunkBox, 4, 2, 0, 4, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  641 */       fillWithOutline(world, chunkBox, 0, 2, 4, 0, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  642 */       fillWithOutline(world, chunkBox, 4, 2, 4, 4, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  643 */       fillWithOutline(world, chunkBox, 0, 6, 0, 4, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  645 */       for (int i = 0; i <= 4; i++) {
/*  646 */         for (int j = 0; j <= 4; j++)
/*  647 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorExit
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 13;
/*      */     private static final int SIZE_Y = 14;
/*      */     private static final int SIZE_Z = 13;
/*      */     
/*      */     public CorridorExit(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  659 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_EXIT, chainLength, boundingBox);
/*  660 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public CorridorExit(NbtCompound nbt) {
/*  664 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_EXIT, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  669 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 5, 3, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static CorridorExit create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  675 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -5, -3, 0, 13, 14, 13, orientation);
/*  676 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  678 */         return null;
/*      */       }
/*      */       return new CorridorExit(chainLength, random, blockBox, orientation);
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
/*  691 */       fillWithOutline(world, chunkBox, 0, 3, 0, 12, 4, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  692 */       fillWithOutline(world, chunkBox, 0, 5, 0, 12, 13, 12, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  693 */       fillWithOutline(world, chunkBox, 0, 5, 0, 1, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  694 */       fillWithOutline(world, chunkBox, 11, 5, 0, 12, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  695 */       fillWithOutline(world, chunkBox, 2, 5, 11, 4, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  696 */       fillWithOutline(world, chunkBox, 8, 5, 11, 10, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  697 */       fillWithOutline(world, chunkBox, 5, 9, 11, 7, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  698 */       fillWithOutline(world, chunkBox, 2, 5, 0, 4, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  699 */       fillWithOutline(world, chunkBox, 8, 5, 0, 10, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  700 */       fillWithOutline(world, chunkBox, 5, 9, 0, 7, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  701 */       fillWithOutline(world, chunkBox, 2, 11, 2, 10, 12, 10, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  702 */       fillWithOutline(world, chunkBox, 5, 8, 0, 7, 8, 0, Blocks.NETHER_BRICK_FENCE.getDefaultState(), Blocks.NETHER_BRICK_FENCE.getDefaultState(), false);
/*  703 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  704 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*      */       int i;
/*  706 */       for (i = 1; i <= 11; i += 2) {
/*  707 */         fillWithOutline(world, chunkBox, i, 10, 0, i, 11, 0, blockState, blockState, false);
/*  708 */         fillWithOutline(world, chunkBox, i, 10, 12, i, 11, 12, blockState, blockState, false);
/*  709 */         fillWithOutline(world, chunkBox, 0, 10, i, 0, 11, i, blockState2, blockState2, false);
/*  710 */         fillWithOutline(world, chunkBox, 12, 10, i, 12, 11, i, blockState2, blockState2, false);
/*  711 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), i, 13, 0, chunkBox);
/*  712 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), i, 13, 12, chunkBox);
/*  713 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 0, 13, i, chunkBox);
/*  714 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 12, 13, i, chunkBox);
/*  715 */         if (i != 11) {
/*  716 */           addBlock(world, blockState, i + 1, 13, 0, chunkBox);
/*  717 */           addBlock(world, blockState, i + 1, 13, 12, chunkBox);
/*  718 */           addBlock(world, blockState2, 0, 13, i + 1, chunkBox);
/*  719 */           addBlock(world, blockState2, 12, 13, i + 1, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  723 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 0, 13, 0, chunkBox);
/*  724 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 0, 13, 12, chunkBox);
/*  725 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 12, 13, 12, chunkBox);
/*  726 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 12, 13, 0, chunkBox);
/*      */       
/*  728 */       for (i = 3; i <= 9; i += 2) {
/*  729 */         fillWithOutline(world, chunkBox, 1, 7, i, 1, 8, i, (BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true)), (BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true)), false);
/*  730 */         fillWithOutline(world, chunkBox, 11, 7, i, 11, 8, i, (BlockState)blockState2.with((Property)FenceBlock.EAST, Boolean.valueOf(true)), (BlockState)blockState2.with((Property)FenceBlock.EAST, Boolean.valueOf(true)), false);
/*      */       } 
/*      */       
/*  733 */       fillWithOutline(world, chunkBox, 4, 2, 0, 8, 2, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  734 */       fillWithOutline(world, chunkBox, 0, 2, 4, 12, 2, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  735 */       fillWithOutline(world, chunkBox, 4, 0, 0, 8, 1, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  736 */       fillWithOutline(world, chunkBox, 4, 0, 9, 8, 1, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  737 */       fillWithOutline(world, chunkBox, 0, 0, 4, 3, 1, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  738 */       fillWithOutline(world, chunkBox, 9, 0, 4, 12, 1, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  740 */       for (i = 4; i <= 8; i++) {
/*  741 */         for (int j = 0; j <= 2; j++) {
/*  742 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox);
/*  743 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, 12 - j, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  747 */       for (i = 0; i <= 2; i++) {
/*  748 */         for (int j = 4; j <= 8; j++) {
/*  749 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox);
/*  750 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), 12 - i, -1, j, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  754 */       fillWithOutline(world, chunkBox, 5, 5, 5, 7, 5, 7, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  755 */       fillWithOutline(world, chunkBox, 6, 1, 6, 6, 4, 6, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  756 */       addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 6, 0, 6, chunkBox);
/*  757 */       addBlock(world, Blocks.LAVA.getDefaultState(), 6, 5, 6, chunkBox);
/*  758 */       BlockPos.Mutable mutable = offsetPos(6, 5, 6);
/*  759 */       if (chunkBox.contains((Vec3i)mutable))
/*  760 */         world.scheduleFluidTick((BlockPos)mutable, (Fluid)Fluids.LAVA, 0); 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorLeftTurn
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 7;
/*      */     private static final int SIZE_Z = 5;
/*      */     private boolean containsChest;
/*      */     
/*      */     public CorridorLeftTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  772 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_LEFT_TURN, chainLength, boundingBox);
/*  773 */       setOrientation(orientation);
/*  774 */       this.containsChest = (random.nextInt(3) == 0);
/*      */     }
/*      */     
/*      */     public CorridorLeftTurn(NbtCompound nbt) {
/*  778 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_LEFT_TURN, nbt);
/*  779 */       this.containsChest = nbt.getBoolean("Chest", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  784 */       super.writeNbt(context, nbt);
/*  785 */       nbt.putBoolean("Chest", this.containsChest);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  790 */       fillNWOpening((NetherFortressGenerator.Start)start, holder, random, 0, 1, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static CorridorLeftTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/*  796 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, 0, 0, 5, 7, 5, orientation);
/*  797 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  799 */         return null;
/*      */       }
/*      */       return new CorridorLeftTurn(chainLength, random, blockBox, orientation);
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
/*  812 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 1, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  813 */       fillWithOutline(world, chunkBox, 0, 2, 0, 4, 5, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  814 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  815 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  816 */       fillWithOutline(world, chunkBox, 4, 2, 0, 4, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  817 */       fillWithOutline(world, chunkBox, 4, 3, 1, 4, 4, 1, blockState2, blockState2, false);
/*  818 */       fillWithOutline(world, chunkBox, 4, 3, 3, 4, 4, 3, blockState2, blockState2, false);
/*  819 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  820 */       fillWithOutline(world, chunkBox, 0, 2, 4, 3, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  821 */       fillWithOutline(world, chunkBox, 1, 3, 4, 1, 4, 4, blockState, blockState, false);
/*  822 */       fillWithOutline(world, chunkBox, 3, 3, 4, 3, 4, 4, blockState, blockState, false);
/*  823 */       if (this.containsChest && chunkBox.contains((Vec3i)offsetPos(3, 2, 3))) {
/*  824 */         this.containsChest = false;
/*  825 */         addChest(world, chunkBox, random, 3, 2, 3, LootTables.NETHER_BRIDGE_CHEST);
/*      */       } 
/*      */       
/*  828 */       fillWithOutline(world, chunkBox, 0, 6, 0, 4, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/*  830 */       for (int i = 0; i <= 4; i++) {
/*  831 */         for (int j = 0; j <= 4; j++)
/*  832 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorNetherWartsRoom
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 13;
/*      */     private static final int SIZE_Y = 14;
/*      */     private static final int SIZE_Z = 13;
/*      */     
/*      */     public CorridorNetherWartsRoom(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  844 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_NETHER_WARTS_ROOM, chainLength, boundingBox);
/*  845 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public CorridorNetherWartsRoom(NbtCompound nbt) {
/*  849 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_NETHER_WARTS_ROOM, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  854 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 5, 3, true);
/*  855 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 5, 11, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static CorridorNetherWartsRoom create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainlength) {
/*  861 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -5, -3, 0, 13, 14, 13, orientation);
/*  862 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/*  864 */         return null;
/*      */       }
/*      */       return new CorridorNetherWartsRoom(chainlength, blockBox, orientation);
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
/*  877 */       fillWithOutline(world, chunkBox, 0, 3, 0, 12, 4, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  878 */       fillWithOutline(world, chunkBox, 0, 5, 0, 12, 13, 12, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  879 */       fillWithOutline(world, chunkBox, 0, 5, 0, 1, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  880 */       fillWithOutline(world, chunkBox, 11, 5, 0, 12, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  881 */       fillWithOutline(world, chunkBox, 2, 5, 11, 4, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  882 */       fillWithOutline(world, chunkBox, 8, 5, 11, 10, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  883 */       fillWithOutline(world, chunkBox, 5, 9, 11, 7, 12, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  884 */       fillWithOutline(world, chunkBox, 2, 5, 0, 4, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  885 */       fillWithOutline(world, chunkBox, 8, 5, 0, 10, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  886 */       fillWithOutline(world, chunkBox, 5, 9, 0, 7, 12, 1, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  887 */       fillWithOutline(world, chunkBox, 2, 11, 2, 10, 12, 10, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  888 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*  889 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*  890 */       BlockState blockState3 = (BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true));
/*  891 */       BlockState blockState4 = (BlockState)blockState2.with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/*      */       int i;
/*  893 */       for (i = 1; i <= 11; i += 2) {
/*  894 */         fillWithOutline(world, chunkBox, i, 10, 0, i, 11, 0, blockState, blockState, false);
/*  895 */         fillWithOutline(world, chunkBox, i, 10, 12, i, 11, 12, blockState, blockState, false);
/*  896 */         fillWithOutline(world, chunkBox, 0, 10, i, 0, 11, i, blockState2, blockState2, false);
/*  897 */         fillWithOutline(world, chunkBox, 12, 10, i, 12, 11, i, blockState2, blockState2, false);
/*  898 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), i, 13, 0, chunkBox);
/*  899 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), i, 13, 12, chunkBox);
/*  900 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 0, 13, i, chunkBox);
/*  901 */         addBlock(world, Blocks.NETHER_BRICKS.getDefaultState(), 12, 13, i, chunkBox);
/*  902 */         if (i != 11) {
/*  903 */           addBlock(world, blockState, i + 1, 13, 0, chunkBox);
/*  904 */           addBlock(world, blockState, i + 1, 13, 12, chunkBox);
/*  905 */           addBlock(world, blockState2, 0, 13, i + 1, chunkBox);
/*  906 */           addBlock(world, blockState2, 12, 13, i + 1, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  910 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 0, 13, 0, chunkBox);
/*  911 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 0, 13, 12, chunkBox);
/*  912 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 12, 13, 12, chunkBox);
/*  913 */       addBlock(world, (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 12, 13, 0, chunkBox);
/*      */       
/*  915 */       for (i = 3; i <= 9; i += 2) {
/*  916 */         fillWithOutline(world, chunkBox, 1, 7, i, 1, 8, i, blockState3, blockState3, false);
/*  917 */         fillWithOutline(world, chunkBox, 11, 7, i, 11, 8, i, blockState4, blockState4, false);
/*      */       } 
/*      */       
/*  920 */       BlockState blockState5 = (BlockState)Blocks.NETHER_BRICK_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/*      */       int j;
/*  922 */       for (j = 0; j <= 6; j++) {
/*  923 */         int k = j + 4;
/*      */         
/*  925 */         for (int m = 5; m <= 7; m++) {
/*  926 */           addBlock(world, blockState5, m, 5 + j, k, chunkBox);
/*      */         }
/*      */         
/*  929 */         if (k >= 5 && k <= 8) {
/*  930 */           fillWithOutline(world, chunkBox, 5, 5, k, 7, j + 4, k, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  931 */         } else if (k >= 9 && k <= 10) {
/*  932 */           fillWithOutline(world, chunkBox, 5, 8, k, 7, j + 4, k, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */         } 
/*      */         
/*  935 */         if (j >= 1) {
/*  936 */           fillWithOutline(world, chunkBox, 5, 6 + j, k, 7, 9 + j, k, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*      */         }
/*      */       } 
/*      */       
/*  940 */       for (j = 5; j <= 7; j++) {
/*  941 */         addBlock(world, blockState5, j, 12, 11, chunkBox);
/*      */       }
/*      */       
/*  944 */       fillWithOutline(world, chunkBox, 5, 6, 7, 5, 7, 7, blockState4, blockState4, false);
/*  945 */       fillWithOutline(world, chunkBox, 7, 6, 7, 7, 7, 7, blockState3, blockState3, false);
/*  946 */       fillWithOutline(world, chunkBox, 5, 13, 12, 7, 13, 12, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  947 */       fillWithOutline(world, chunkBox, 2, 5, 2, 3, 5, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  948 */       fillWithOutline(world, chunkBox, 2, 5, 9, 3, 5, 10, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  949 */       fillWithOutline(world, chunkBox, 2, 5, 4, 2, 5, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  950 */       fillWithOutline(world, chunkBox, 9, 5, 2, 10, 5, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  951 */       fillWithOutline(world, chunkBox, 9, 5, 9, 10, 5, 10, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  952 */       fillWithOutline(world, chunkBox, 10, 5, 4, 10, 5, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  953 */       BlockState blockState6 = (BlockState)blockState5.with((Property)StairsBlock.FACING, (Comparable)Direction.EAST);
/*  954 */       BlockState blockState7 = (BlockState)blockState5.with((Property)StairsBlock.FACING, (Comparable)Direction.WEST);
/*  955 */       addBlock(world, blockState7, 4, 5, 2, chunkBox);
/*  956 */       addBlock(world, blockState7, 4, 5, 3, chunkBox);
/*  957 */       addBlock(world, blockState7, 4, 5, 9, chunkBox);
/*  958 */       addBlock(world, blockState7, 4, 5, 10, chunkBox);
/*  959 */       addBlock(world, blockState6, 8, 5, 2, chunkBox);
/*  960 */       addBlock(world, blockState6, 8, 5, 3, chunkBox);
/*  961 */       addBlock(world, blockState6, 8, 5, 9, chunkBox);
/*  962 */       addBlock(world, blockState6, 8, 5, 10, chunkBox);
/*  963 */       fillWithOutline(world, chunkBox, 3, 4, 4, 4, 4, 8, Blocks.SOUL_SAND.getDefaultState(), Blocks.SOUL_SAND.getDefaultState(), false);
/*  964 */       fillWithOutline(world, chunkBox, 8, 4, 4, 9, 4, 8, Blocks.SOUL_SAND.getDefaultState(), Blocks.SOUL_SAND.getDefaultState(), false);
/*  965 */       fillWithOutline(world, chunkBox, 3, 5, 4, 4, 5, 8, Blocks.NETHER_WART.getDefaultState(), Blocks.NETHER_WART.getDefaultState(), false);
/*  966 */       fillWithOutline(world, chunkBox, 8, 5, 4, 9, 5, 8, Blocks.NETHER_WART.getDefaultState(), Blocks.NETHER_WART.getDefaultState(), false);
/*  967 */       fillWithOutline(world, chunkBox, 4, 2, 0, 8, 2, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  968 */       fillWithOutline(world, chunkBox, 0, 2, 4, 12, 2, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  969 */       fillWithOutline(world, chunkBox, 4, 0, 0, 8, 1, 3, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  970 */       fillWithOutline(world, chunkBox, 4, 0, 9, 8, 1, 12, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  971 */       fillWithOutline(world, chunkBox, 0, 0, 4, 3, 1, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*  972 */       fillWithOutline(world, chunkBox, 9, 0, 4, 12, 1, 8, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       int l;
/*  974 */       for (l = 4; l <= 8; l++) {
/*  975 */         for (int m = 0; m <= 2; m++) {
/*  976 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), l, -1, m, chunkBox);
/*  977 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), l, -1, 12 - m, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  981 */       for (l = 0; l <= 2; l++) {
/*  982 */         for (int m = 4; m <= 8; m++) {
/*  983 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), l, -1, m, chunkBox);
/*  984 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), 12 - l, -1, m, chunkBox);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorRightTurn extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 7;
/*      */     private static final int SIZE_Z = 5;
/*      */     private boolean containsChest;
/*      */     
/*      */     public CorridorRightTurn(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/*  997 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_RIGHT_TURN, chainLength, boundingBox);
/*  998 */       setOrientation(orientation);
/*  999 */       this.containsChest = (random.nextInt(3) == 0);
/*      */     }
/*      */     
/*      */     public CorridorRightTurn(NbtCompound nbt) {
/* 1003 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_RIGHT_TURN, nbt);
/* 1004 */       this.containsChest = nbt.getBoolean("Chest", false);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 1009 */       super.writeNbt(context, nbt);
/* 1010 */       nbt.putBoolean("Chest", this.containsChest);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1015 */       fillSEOpening((NetherFortressGenerator.Start)start, holder, random, 0, 1, true);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public static CorridorRightTurn create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1021 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, 0, 0, 5, 7, 5, orientation);
/* 1022 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1024 */         return null;
/*      */       }
/*      */       return new CorridorRightTurn(chainLength, random, blockBox, orientation);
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
/* 1037 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 1, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1038 */       fillWithOutline(world, chunkBox, 0, 2, 0, 4, 5, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 1039 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/* 1040 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/* 1041 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1042 */       fillWithOutline(world, chunkBox, 0, 3, 1, 0, 4, 1, blockState2, blockState2, false);
/* 1043 */       fillWithOutline(world, chunkBox, 0, 3, 3, 0, 4, 3, blockState2, blockState2, false);
/* 1044 */       fillWithOutline(world, chunkBox, 4, 2, 0, 4, 5, 0, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1045 */       fillWithOutline(world, chunkBox, 1, 2, 4, 4, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1046 */       fillWithOutline(world, chunkBox, 1, 3, 4, 1, 4, 4, blockState, blockState, false);
/* 1047 */       fillWithOutline(world, chunkBox, 3, 3, 4, 3, 4, 4, blockState, blockState, false);
/* 1048 */       if (this.containsChest && chunkBox.contains((Vec3i)offsetPos(1, 2, 3))) {
/* 1049 */         this.containsChest = false;
/* 1050 */         addChest(world, chunkBox, random, 1, 2, 3, LootTables.NETHER_BRIDGE_CHEST);
/*      */       } 
/*      */       
/* 1053 */       fillWithOutline(world, chunkBox, 0, 6, 0, 4, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/* 1055 */       for (int i = 0; i <= 4; i++) {
/* 1056 */         for (int j = 0; j <= 4; j++)
/* 1057 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CorridorStairs
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 14;
/*      */     private static final int SIZE_Z = 10;
/*      */     
/*      */     public CorridorStairs(int chainLength, BlockBox boundingBox, Direction orientation) {
/* 1069 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_STAIRS, chainLength, boundingBox);
/* 1070 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public CorridorStairs(NbtCompound nbt) {
/* 1074 */       super(StructurePieceType.NETHER_FORTRESS_CORRIDOR_STAIRS, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1079 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 1, 0, true);
/*      */     }
/*      */     
/*      */     public static CorridorStairs create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/* 1083 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -7, 0, 5, 14, 10, orientation);
/* 1084 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1086 */         return null;
/*      */       }
/*      */       return new CorridorStairs(chainLength, blockBox, orientation);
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
/* 1099 */       BlockState blockState = (BlockState)Blocks.NETHER_BRICK_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.SOUTH);
/* 1100 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/*      */       
/* 1102 */       for (int i = 0; i <= 9; i++) {
/* 1103 */         int j = Math.max(1, 7 - i);
/* 1104 */         int k = Math.min(Math.max(j + 5, 14 - i), 13);
/* 1105 */         int l = i;
/* 1106 */         fillWithOutline(world, chunkBox, 0, 0, l, 4, j, l, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1107 */         fillWithOutline(world, chunkBox, 1, j + 1, l, 3, k - 1, l, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 1108 */         if (i <= 6) {
/* 1109 */           addBlock(world, blockState, 1, j + 1, l, chunkBox);
/* 1110 */           addBlock(world, blockState, 2, j + 1, l, chunkBox);
/* 1111 */           addBlock(world, blockState, 3, j + 1, l, chunkBox);
/*      */         } 
/*      */         
/* 1114 */         fillWithOutline(world, chunkBox, 0, k, l, 4, k, l, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1115 */         fillWithOutline(world, chunkBox, 0, j + 1, l, 0, k - 1, l, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1116 */         fillWithOutline(world, chunkBox, 4, j + 1, l, 4, k - 1, l, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1117 */         if ((i & 0x1) == 0) {
/* 1118 */           fillWithOutline(world, chunkBox, 0, j + 2, l, 0, j + 3, l, blockState2, blockState2, false);
/* 1119 */           fillWithOutline(world, chunkBox, 4, j + 2, l, 4, j + 3, l, blockState2, blockState2, false);
/*      */         } 
/*      */         
/* 1122 */         for (int m = 0; m <= 4; m++)
/* 1123 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), m, -1, l, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static abstract class Piece
/*      */     extends StructurePiece {
/*      */     protected Piece(StructurePieceType structurePieceType, int i, BlockBox blockBox) {
/* 1131 */       super(structurePieceType, i, blockBox);
/*      */     }
/*      */     
/*      */     public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/* 1135 */       super(structurePieceType, nbtCompound);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {}
/*      */ 
/*      */     
/*      */     private int checkRemainingPieces(List<NetherFortressGenerator.PieceData> possiblePieces) {
/* 1143 */       boolean bl = false;
/* 1144 */       int i = 0;
/*      */       
/* 1146 */       for (NetherFortressGenerator.PieceData pieceData : possiblePieces) {
/* 1147 */         if (pieceData.limit > 0 && pieceData.generatedCount < pieceData.limit) {
/* 1148 */           bl = true;
/*      */         }
/*      */         
/* 1151 */         i += pieceData.weight;
/*      */       } 
/*      */       
/* 1154 */       return bl ? i : -1;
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
/*      */     private Piece pickPiece(NetherFortressGenerator.Start start, List<NetherFortressGenerator.PieceData> possiblePieces, StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 1168 */       int i = checkRemainingPieces(possiblePieces);
/* 1169 */       boolean bl = (i > 0 && chainLength <= 30);
/* 1170 */       int j = 0;
/*      */       
/* 1172 */       while (j < 5 && bl) {
/* 1173 */         j++;
/* 1174 */         int k = random.nextInt(i);
/*      */         
/* 1176 */         for (NetherFortressGenerator.PieceData pieceData : possiblePieces) {
/* 1177 */           k -= pieceData.weight;
/* 1178 */           if (k < 0) {
/* 1179 */             if (!pieceData.canGenerate(chainLength) || (pieceData == start.lastPiece && !pieceData.repeatable)) {
/*      */               break;
/*      */             }
/*      */             
/* 1183 */             Piece piece = NetherFortressGenerator.createPiece(pieceData, holder, random, x, y, z, orientation, chainLength);
/* 1184 */             if (piece != null) {
/* 1185 */               pieceData.generatedCount++;
/* 1186 */               start.lastPiece = pieceData;
/* 1187 */               if (!pieceData.canGenerate()) {
/* 1188 */                 possiblePieces.remove(pieceData);
/*      */               }
/*      */               
/* 1191 */               return piece;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 1197 */       return NetherFortressGenerator.BridgeEnd.create(holder, random, x, y, z, orientation, chainLength);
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
/*      */     private StructurePiece pieceGenerator(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int x, int y, int z, @Nullable Direction orientation, int chainLength, boolean inside) {
/* 1211 */       if (Math.abs(x - start.getBoundingBox().getMinX()) > 112 || Math.abs(z - start.getBoundingBox().getMinZ()) > 112)
/*      */       {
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
/* 1225 */         return NetherFortressGenerator.BridgeEnd.create(holder, random, x, y, z, orientation, chainLength); }  List<NetherFortressGenerator.PieceData> list = start.bridgePieces;
/*      */       if (inside)
/*      */         list = start.corridorPieces; 
/*      */       StructurePiece structurePiece = pickPiece(start, list, holder, random, x, y, z, orientation, chainLength + 1);
/*      */       if (structurePiece != null) {
/*      */         holder.addPiece(structurePiece);
/*      */         start.pieces.add(structurePiece);
/*      */       } 
/* 1233 */       return structurePiece; } @Nullable protected StructurePiece fillForwardOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int leftRightOffset, int heightOffset, boolean inside) { Direction direction = getFacing();
/* 1234 */       if (direction != null) {
/* 1235 */         switch (NetherFortressGenerator.null.field_14508[direction.ordinal()]) {
/*      */           case 1:
/* 1237 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, direction, getChainLength(), inside);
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
/*      */           case 2:
/* 1249 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, direction, getChainLength(), inside);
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
/*      */           case 3:
/* 1261 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, direction, getChainLength(), inside);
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
/*      */           case 4:
/* 1273 */             return pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, direction, getChainLength(), inside);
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
/*      */ 
/*      */       
/*      */       }
/* 1287 */       return null; }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     @Nullable
/*      */     protected StructurePiece fillNWOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset, boolean inside) {
/* 1294 */       Direction direction = getFacing();
/* 1295 */       if (direction != null) {
/* 1296 */         switch (NetherFortressGenerator.null.field_14508[direction.ordinal()]) {
/*      */           case 1:
/* 1298 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.WEST, getChainLength(), inside);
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
/*      */           case 2:
/* 1310 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() - 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.WEST, getChainLength(), inside);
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
/*      */           case 3:
/* 1322 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, Direction.NORTH, getChainLength(), inside);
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
/*      */           case 4:
/* 1334 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() - 1, Direction.NORTH, getChainLength(), inside);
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
/*      */ 
/*      */       
/*      */       }
/* 1348 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     @Nullable
/*      */     protected StructurePiece fillSEOpening(NetherFortressGenerator.Start start, StructurePiecesHolder holder, Random random, int heightOffset, int leftRightOffset, boolean inside) {
/* 1355 */       Direction direction = getFacing();
/* 1356 */       if (direction != null) {
/* 1357 */         switch (NetherFortressGenerator.null.field_14508[direction.ordinal()]) {
/*      */           case 1:
/* 1359 */             return pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.EAST, getChainLength(), inside);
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
/*      */           case 2:
/* 1371 */             return pieceGenerator(start, holder, random, this.boundingBox.getMaxX() + 1, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMinZ() + leftRightOffset, Direction.EAST, getChainLength(), inside);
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
/*      */           case 3:
/* 1383 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, getChainLength(), inside);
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
/*      */           case 4:
/* 1395 */             return pieceGenerator(start, holder, random, this.boundingBox.getMinX() + leftRightOffset, this.boundingBox.getMinY() + heightOffset, this.boundingBox.getMaxZ() + 1, Direction.SOUTH, getChainLength(), inside);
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
/*      */ 
/*      */       
/*      */       }
/* 1409 */       return null;
/*      */     }
/*      */     
/*      */     protected static boolean isInBounds(BlockBox boundingBox) {
/* 1413 */       return (boundingBox != null && boundingBox.getMinY() > 10);
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PieceData {
/*      */     public final Class<? extends NetherFortressGenerator.Piece> pieceType;
/*      */     public final int weight;
/*      */     public int generatedCount;
/*      */     public final int limit;
/*      */     public final boolean repeatable;
/*      */     
/*      */     public PieceData(Class<? extends NetherFortressGenerator.Piece> pieceType, int weight, int limit, boolean repeatable) {
/* 1425 */       this.pieceType = pieceType;
/* 1426 */       this.weight = weight;
/* 1427 */       this.limit = limit;
/* 1428 */       this.repeatable = repeatable;
/*      */     }
/*      */     
/*      */     public PieceData(Class<? extends NetherFortressGenerator.Piece> pieceType, int weight, int limit) {
/* 1432 */       this(pieceType, weight, limit, false);
/*      */     }
/*      */     
/*      */     public boolean canGenerate(int chainLength) {
/* 1436 */       return (this.limit == 0 || this.generatedCount < this.limit);
/*      */     }
/*      */     
/*      */     public boolean canGenerate() {
/* 1440 */       return (this.limit == 0 || this.generatedCount < this.limit);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class SmallCorridor extends Piece {
/*      */     private static final int SIZE_X = 5;
/*      */     private static final int SIZE_Y = 7;
/*      */     private static final int SIZE_Z = 5;
/*      */     
/*      */     public SmallCorridor(int chainLength, BlockBox boundingBox, Direction orientation) {
/* 1450 */       super(StructurePieceType.NETHER_FORTRESS_SMALL_CORRIDOR, chainLength, boundingBox);
/* 1451 */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     public SmallCorridor(NbtCompound nbt) {
/* 1455 */       super(StructurePieceType.NETHER_FORTRESS_SMALL_CORRIDOR, nbt);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 1460 */       fillForwardOpening((NetherFortressGenerator.Start)start, holder, random, 1, 0, true);
/*      */     }
/*      */     
/*      */     public static SmallCorridor create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/* 1464 */       BlockBox blockBox = BlockBox.rotated(x, y, z, -1, 0, 0, 5, 7, 5, orientation);
/* 1465 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*      */       {
/* 1467 */         return null;
/*      */       }
/*      */       return new SmallCorridor(chainLength, blockBox, orientation);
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
/* 1480 */       fillWithOutline(world, chunkBox, 0, 0, 0, 4, 1, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1481 */       fillWithOutline(world, chunkBox, 0, 2, 0, 4, 5, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 1482 */       BlockState blockState = (BlockState)((BlockState)Blocks.NETHER_BRICK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/* 1483 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1484 */       fillWithOutline(world, chunkBox, 4, 2, 0, 4, 5, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/* 1485 */       fillWithOutline(world, chunkBox, 0, 3, 1, 0, 4, 1, blockState, blockState, false);
/* 1486 */       fillWithOutline(world, chunkBox, 0, 3, 3, 0, 4, 3, blockState, blockState, false);
/* 1487 */       fillWithOutline(world, chunkBox, 4, 3, 1, 4, 4, 1, blockState, blockState, false);
/* 1488 */       fillWithOutline(world, chunkBox, 4, 3, 3, 4, 4, 3, blockState, blockState, false);
/* 1489 */       fillWithOutline(world, chunkBox, 0, 6, 0, 4, 6, 4, Blocks.NETHER_BRICKS.getDefaultState(), Blocks.NETHER_BRICKS.getDefaultState(), false);
/*      */       
/* 1491 */       for (int i = 0; i <= 4; i++) {
/* 1492 */         for (int j = 0; j <= 4; j++)
/* 1493 */           fillDownwards(world, Blocks.NETHER_BRICKS.getDefaultState(), i, -1, j, chunkBox); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Start
/*      */     extends BridgeCrossing {
/*      */     public NetherFortressGenerator.PieceData lastPiece;
/*      */     public List<NetherFortressGenerator.PieceData> bridgePieces;
/*      */     public List<NetherFortressGenerator.PieceData> corridorPieces;
/*      */     public final List<StructurePiece> pieces;
/*      */     
/*      */     public Start(Random random, int x, int z) {
/* 1506 */       super(x, z, getRandomHorizontalDirection(random)); this.pieces = Lists.newArrayList();
/* 1507 */       this.bridgePieces = Lists.newArrayList();
/*      */       
/* 1509 */       for (NetherFortressGenerator.PieceData pieceData : NetherFortressGenerator.ALL_BRIDGE_PIECES) {
/* 1510 */         pieceData.generatedCount = 0;
/* 1511 */         this.bridgePieces.add(pieceData);
/*      */       } 
/*      */       
/* 1514 */       this.corridorPieces = Lists.newArrayList();
/*      */       
/* 1516 */       for (NetherFortressGenerator.PieceData pieceData : NetherFortressGenerator.ALL_CORRIDOR_PIECES) {
/* 1517 */         pieceData.generatedCount = 0;
/* 1518 */         this.corridorPieces.add(pieceData);
/*      */       } 
/*      */     }
/*      */     
/*      */     public Start(NbtCompound nbtCompound) {
/* 1523 */       super(StructurePieceType.NETHER_FORTRESS_START, nbtCompound); this.pieces = Lists.newArrayList();
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\NetherFortressGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */