/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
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
/*     */ public class ChestCorridor
/*     */   extends StrongholdGenerator.Piece
/*     */ {
/*     */   private static final int SIZE_X = 5;
/*     */   private static final int SIZE_Y = 5;
/*     */   private static final int SIZE_Z = 7;
/*     */   private boolean chestGenerated;
/*     */   
/*     */   public ChestCorridor(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 205 */     super(StructurePieceType.STRONGHOLD_CHEST_CORRIDOR, chainLength, boundingBox);
/* 206 */     setOrientation(orientation);
/* 207 */     this.entryDoor = getRandomEntrance(random);
/*     */   }
/*     */   
/*     */   public ChestCorridor(NbtCompound nbt) {
/* 211 */     super(StructurePieceType.STRONGHOLD_CHEST_CORRIDOR, nbt);
/* 212 */     this.chestGenerated = nbt.getBoolean("Chest", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 217 */     super.writeNbt(context, nbt);
/* 218 */     nbt.putBoolean("Chest", this.chestGenerated);
/*     */   }
/*     */ 
/*     */   
/*     */   public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {
/* 223 */     fillForwardOpening((StrongholdGenerator.Start)start, holder, random, 1, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ChestCorridor create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainlength) {
/* 229 */     BlockBox blockBox = BlockBox.rotated(x, y, z, -1, -1, 0, 5, 5, 7, orientation);
/* 230 */     if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null)
/*     */     {
/* 232 */       return null;
/*     */     }
/*     */     return new ChestCorridor(chainlength, random, blockBox, orientation);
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
/* 245 */     fillWithOutline(world, chunkBox, 0, 0, 0, 4, 4, 6, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 246 */     generateEntrance(world, random, chunkBox, this.entryDoor, 1, 1, 0);
/* 247 */     generateEntrance(world, random, chunkBox, StrongholdGenerator.Piece.EntranceType.OPENING, 1, 1, 6);
/* 248 */     fillWithOutline(world, chunkBox, 3, 1, 2, 3, 1, 4, Blocks.STONE_BRICKS.getDefaultState(), Blocks.STONE_BRICKS.getDefaultState(), false);
/* 249 */     addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 1, chunkBox);
/* 250 */     addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 5, chunkBox);
/* 251 */     addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 2, chunkBox);
/* 252 */     addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 4, chunkBox);
/*     */     
/* 254 */     for (int i = 2; i <= 4; i++) {
/* 255 */       addBlock(world, Blocks.STONE_BRICK_SLAB.getDefaultState(), 2, 1, i, chunkBox);
/*     */     }
/*     */     
/* 258 */     if (!this.chestGenerated && chunkBox.contains((Vec3i)offsetPos(3, 2, 3))) {
/* 259 */       this.chestGenerated = true;
/* 260 */       addChest(world, chunkBox, random, 3, 2, 3, LootTables.STRONGHOLD_CORRIDOR_CHEST);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StrongholdGenerator$ChestCorridor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */