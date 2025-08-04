/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.WallTorchBlock;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Corridor
/*     */   extends StrongholdGenerator.Piece
/*     */ {
/*     */   private static final int SIZE_X = 5;
/*     */   private static final int SIZE_Y = 5;
/*     */   private static final int SIZE_Z = 7;
/*     */   private final boolean leftExitExists;
/*     */   private final boolean rightExitExists;
/*     */   
/*     */   public Corridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 273 */     super(StructurePieceType.STRONGHOLD_CORRIDOR, chainLength, boundingBox);
/* 274 */     setOrientation(orientation);
/* 275 */     this.entryDoor = getRandomEntrance(random);
/* 276 */     this.leftExitExists = (random.nextInt(2) == 0);
/* 277 */     this.rightExitExists = (random.nextInt(2) == 0);
/*     */   }
/*     */   
/*     */   public Corridor(NbtCompound nbt) {
/* 281 */     super(StructurePieceType.STRONGHOLD_CORRIDOR, nbt);
/* 282 */     this.leftExitExists = nbt.getBoolean("Left", false);
/* 283 */     this.rightExitExists = nbt.getBoolean("Right", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 288 */     super.writeNbt(context, nbt);
/* 289 */     nbt.putBoolean("Left", this.leftExitExists);
/* 290 */     nbt.putBoolean("Right", this.rightExitExists);
/*     */   }
/*     */ 
/*     */   
/*     */   public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 295 */     fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/* 296 */     if (this.leftExitExists) {
/* 297 */       fillNWOpening((StrongholdGenerator.Start)start, holder, random, 1, 2);
/*     */     }
/*     */     
/* 300 */     if (this.rightExitExists) {
/* 301 */       fillSEOpening((StrongholdGenerator.Start)start, holder, random, 1, 2);
/*     */     }
/*     */   }
/*     */   
/*     */   public static Corridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 306 */     BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 7, orientation);
/* 307 */     if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*     */     {
/* 309 */       return null;
/*     */     }
/*     */     return new Corridor(chainLength, random, blockBox, orientation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 322 */     fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 6, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 323 */     generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/* 324 */     generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 6);
/* 325 */     BlockState blockState = (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.EAST);
/* 326 */     BlockState blockState2 = (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.WEST);
/* 327 */     addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 1, 2, 1, blockState);
/* 328 */     addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 3, 2, 1, blockState2);
/* 329 */     addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 1, 2, 5, blockState);
/* 330 */     addBlockWithRandomThreshold(world, chunkBox, random, 0.1F, 3, 2, 5, blockState2);
/* 331 */     if (this.leftExitExists) {
/* 332 */       fillWithOutline(world, chunkBox, 0, 1, 2, 0, 3, 4, AIR, AIR, false);
/*     */     }
/*     */     
/* 335 */     if (this.rightExitExists)
/* 336 */       fillWithOutline(world, chunkBox, 4, 1, 2, 4, 3, 4, AIR, AIR, false); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StrongholdGenerator$Corridor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */