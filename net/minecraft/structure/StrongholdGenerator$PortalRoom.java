/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.EndPortalFrameBlock;
/*      */ import net.minecraft.block.PaneBlock;
/*      */ import net.minecraft.block.StairsBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*      */ import net.minecraft.entity.EntityType;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PortalRoom
/*      */   extends StrongholdGenerator.Piece
/*      */ {
/*      */   protected static final int SIZE_X = 11;
/*      */   protected static final int SIZE_Y = 8;
/*      */   protected static final int SIZE_Z = 16;
/*      */   private boolean spawnerPlaced;
/*      */   
/*      */   public PortalRoom(int chainLength, BlockBox boundingBox, Direction orientation) {
/*  961 */     super(StructurePieceType.STRONGHOLD_PORTAL_ROOM, chainLength, boundingBox);
/*  962 */     setOrientation(orientation);
/*      */   }
/*      */   
/*      */   public PortalRoom(NbtCompound nbt) {
/*  966 */     super(StructurePieceType.STRONGHOLD_PORTAL_ROOM, nbt);
/*  967 */     this.spawnerPlaced = nbt.getBoolean("Mob", false);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  972 */     super.writeNbt(context, nbt);
/*  973 */     nbt.putBoolean("Mob", this.spawnerPlaced);
/*      */   }
/*      */ 
/*      */   
/*      */   public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/*  978 */     if (start != null) {
/*  979 */       ((StrongholdGenerator.Start)start).portalRoom = this;
/*      */     }
/*      */   }
/*      */   
/*      */   public static PortalRoom create(StructurePiecesHolder holder, int x, int y, int z, Direction orientation, int chainLength) {
/*  984 */     BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 11, 8, 16, orientation);
/*  985 */     return (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) ? null : new PortalRoom(chainLength, blockBox, orientation);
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
/*      */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  998 */     fillWithOutline(world, chunkBox, 0, 0, 0, 10, 7, 15, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*  999 */     generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.GRATES, 4, 1, 0);
/* 1000 */     int i = 6;
/* 1001 */     fillWithOutline(world, chunkBox, 1, 6, 1, 1, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1002 */     fillWithOutline(world, chunkBox, 9, 6, 1, 9, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1003 */     fillWithOutline(world, chunkBox, 2, 6, 1, 8, 6, 2, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1004 */     fillWithOutline(world, chunkBox, 2, 6, 14, 8, 6, 14, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1005 */     fillWithOutline(world, chunkBox, 1, 1, 1, 2, 1, 4, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1006 */     fillWithOutline(world, chunkBox, 8, 1, 1, 9, 1, 4, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1007 */     fillWithOutline(world, chunkBox, 1, 1, 1, 1, 1, 3, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1008 */     fillWithOutline(world, chunkBox, 9, 1, 1, 9, 1, 3, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1009 */     fillWithOutline(world, chunkBox, 3, 1, 8, 7, 1, 12, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1010 */     fillWithOutline(world, chunkBox, 4, 1, 9, 6, 1, 11, Blocks.LAVA.getDefaultState(), Blocks.LAVA.getDefaultState(), false);
/* 1011 */     BlockState blockState = (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true));
/* 1012 */     BlockState blockState2 = (BlockState)((BlockState)Blocks.IRON_BARS.getDefaultState().with((Property)PaneBlock.WEST, Boolean.valueOf(true))).with((Property)PaneBlock.EAST, Boolean.valueOf(true));
/*      */     int j;
/* 1014 */     for (j = 3; j < 14; j += 2) {
/* 1015 */       fillWithOutline(world, chunkBox, 0, 3, j, 0, 4, j, blockState, blockState, false);
/* 1016 */       fillWithOutline(world, chunkBox, 10, 3, j, 10, 4, j, blockState, blockState, false);
/*      */     } 
/*      */     
/* 1019 */     for (j = 2; j < 9; j += 2) {
/* 1020 */       fillWithOutline(world, chunkBox, j, 3, 15, j, 4, 15, blockState2, blockState2, false);
/*      */     }
/*      */     
/* 1023 */     BlockState blockState3 = (BlockState)Blocks.STONE_BRICK_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/* 1024 */     fillWithOutline(world, chunkBox, 4, 1, 5, 6, 1, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1025 */     fillWithOutline(world, chunkBox, 4, 2, 6, 6, 2, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 1026 */     fillWithOutline(world, chunkBox, 4, 3, 7, 6, 3, 7, false, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/*      */     
/* 1028 */     for (int k = 4; k <= 6; k++) {
/* 1029 */       addBlock(world, blockState3, k, 1, 4, chunkBox);
/* 1030 */       addBlock(world, blockState3, k, 2, 5, chunkBox);
/* 1031 */       addBlock(world, blockState3, k, 3, 6, chunkBox);
/*      */     } 
/*      */     
/* 1034 */     BlockState blockState4 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.NORTH);
/* 1035 */     BlockState blockState5 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.SOUTH);
/* 1036 */     BlockState blockState6 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.EAST);
/* 1037 */     BlockState blockState7 = (BlockState)Blocks.END_PORTAL_FRAME.getDefaultState().with((Property)EndPortalFrameBlock.FACING, (Comparable)Direction.WEST);
/* 1038 */     boolean bl = true;
/* 1039 */     boolean[] bls = new boolean[12];
/*      */     
/* 1041 */     for (int l = 0; l < bls.length; l++) {
/* 1042 */       bls[l] = (random.nextFloat() > 0.9F);
/* 1043 */       bl &= bls[l];
/*      */     } 
/*      */     
/* 1046 */     addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[0])), 4, 3, 8, chunkBox);
/* 1047 */     addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[1])), 5, 3, 8, chunkBox);
/* 1048 */     addBlock(world, (BlockState)blockState4.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[2])), 6, 3, 8, chunkBox);
/* 1049 */     addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[3])), 4, 3, 12, chunkBox);
/* 1050 */     addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[4])), 5, 3, 12, chunkBox);
/* 1051 */     addBlock(world, (BlockState)blockState5.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[5])), 6, 3, 12, chunkBox);
/* 1052 */     addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[6])), 3, 3, 9, chunkBox);
/* 1053 */     addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[7])), 3, 3, 10, chunkBox);
/* 1054 */     addBlock(world, (BlockState)blockState6.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[8])), 3, 3, 11, chunkBox);
/* 1055 */     addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[9])), 7, 3, 9, chunkBox);
/* 1056 */     addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[10])), 7, 3, 10, chunkBox);
/* 1057 */     addBlock(world, (BlockState)blockState7.with((Property)EndPortalFrameBlock.EYE, Boolean.valueOf(bls[11])), 7, 3, 11, chunkBox);
/* 1058 */     if (bl) {
/* 1059 */       BlockState blockState8 = Blocks.END_PORTAL.getDefaultState();
/* 1060 */       addBlock(world, blockState8, 4, 3, 9, chunkBox);
/* 1061 */       addBlock(world, blockState8, 5, 3, 9, chunkBox);
/* 1062 */       addBlock(world, blockState8, 6, 3, 9, chunkBox);
/* 1063 */       addBlock(world, blockState8, 4, 3, 10, chunkBox);
/* 1064 */       addBlock(world, blockState8, 5, 3, 10, chunkBox);
/* 1065 */       addBlock(world, blockState8, 6, 3, 10, chunkBox);
/* 1066 */       addBlock(world, blockState8, 4, 3, 11, chunkBox);
/* 1067 */       addBlock(world, blockState8, 5, 3, 11, chunkBox);
/* 1068 */       addBlock(world, blockState8, 6, 3, 11, chunkBox);
/*      */     } 
/*      */     
/* 1071 */     if (!this.spawnerPlaced) {
/* 1072 */       BlockPos.Mutable mutable = offsetPos(5, 3, 6);
/* 1073 */       if (chunkBox.contains((Vec3i)mutable)) {
/* 1074 */         this.spawnerPlaced = true;
/* 1075 */         world.setBlockState((BlockPos)mutable, Blocks.SPAWNER.getDefaultState(), 2);
/* 1076 */         BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (blockEntity instanceof MobSpawnerBlockEntity) { MobSpawnerBlockEntity mobSpawnerBlockEntity = (MobSpawnerBlockEntity)blockEntity;
/* 1077 */           mobSpawnerBlockEntity.setEntityType(EntityType.SILVERFISH, random); }
/*      */       
/*      */       } 
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StrongholdGenerator$PortalRoom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */