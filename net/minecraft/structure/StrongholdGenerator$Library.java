/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FenceBlock;
/*     */ import net.minecraft.block.LadderBlock;
/*     */ import net.minecraft.block.WallTorchBlock;
/*     */ import net.minecraft.loot.LootTables;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Library
/*     */   extends StrongholdGenerator.Piece
/*     */ {
/*     */   protected static final int SIZE_X = 14;
/*     */   protected static final int field_31636 = 6;
/*     */   protected static final int SIZE_Y = 11;
/*     */   protected static final int SIZE_Z = 15;
/*     */   private final boolean tall;
/*     */   
/*     */   public Library(int chainLength, Random random, BlockBox boundingBox, Direction orientation) {
/* 529 */     super(StructurePieceType.STRONGHOLD_LIBRARY, chainLength, boundingBox);
/* 530 */     setOrientation(orientation);
/* 531 */     this.entryDoor = getRandomEntrance(random);
/* 532 */     this.tall = (boundingBox.getBlockCountY() > 6);
/*     */   }
/*     */   
/*     */   public Library(NbtCompound nbt) {
/* 536 */     super(StructurePieceType.STRONGHOLD_LIBRARY, nbt);
/* 537 */     this.tall = nbt.getBoolean("Tall", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 542 */     super.writeNbt(context, nbt);
/* 543 */     nbt.putBoolean("Tall", this.tall);
/*     */   }
/*     */   
/*     */   public static Library create(StructurePiecesHolder holder, Random random, int x, int y, int z, Direction orientation, int chainLength) {
/* 547 */     BlockBox blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 14, 11, 15, orientation);
/* 548 */     if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) {
/* 549 */       blockBox = BlockBox.rotated(x, y, z, -4, -1, 0, 14, 6, 15, orientation);
/* 550 */       if (!isInBounds(blockBox) || holder.getIntersecting(blockBox) != null) {
/* 551 */         return null;
/*     */       }
/*     */     } 
/*     */     
/* 555 */     return new Library(chainLength, random, blockBox, orientation);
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
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 568 */     int i = 11;
/* 569 */     if (!this.tall) {
/* 570 */       i = 6;
/*     */     }
/*     */     
/* 573 */     fillWithOutline(world, chunkBox, 0, 0, 0, 13, i - 1, 14, true, random, StrongholdGenerator.STONE_BRICK_RANDOMIZER);
/* 574 */     generateEntrance(world, random, chunkBox, this.entryDoor, 4, 1, 0);
/* 575 */     fillWithOutlineUnderSeaLevel(world, chunkBox, random, 0.07F, 2, 1, 1, 11, 4, 13, Blocks.COBWEB.getDefaultState(), Blocks.COBWEB.getDefaultState(), false, false);
/*     */ 
/*     */     
/* 578 */     int j = 1;
/* 579 */     int k = 12;
/*     */     int l;
/* 581 */     for (l = 1; l <= 13; l++) {
/* 582 */       if ((l - 1) % 4 == 0) {
/* 583 */         fillWithOutline(world, chunkBox, 1, 1, l, 1, 4, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 584 */         fillWithOutline(world, chunkBox, 12, 1, l, 12, 4, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 585 */         addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.EAST), 2, 3, l, chunkBox);
/* 586 */         addBlock(world, (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)Direction.WEST), 11, 3, l, chunkBox);
/* 587 */         if (this.tall) {
/* 588 */           fillWithOutline(world, chunkBox, 1, 6, l, 1, 9, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 589 */           fillWithOutline(world, chunkBox, 12, 6, l, 12, 9, l, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/*     */         } 
/*     */       } else {
/* 592 */         fillWithOutline(world, chunkBox, 1, 1, l, 1, 4, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/* 593 */         fillWithOutline(world, chunkBox, 12, 1, l, 12, 4, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/* 594 */         if (this.tall) {
/* 595 */           fillWithOutline(world, chunkBox, 1, 6, l, 1, 9, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/* 596 */           fillWithOutline(world, chunkBox, 12, 6, l, 12, 9, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 601 */     for (l = 3; l < 12; l += 2) {
/* 602 */       fillWithOutline(world, chunkBox, 3, 1, l, 4, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/* 603 */       fillWithOutline(world, chunkBox, 6, 1, l, 7, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/* 604 */       fillWithOutline(world, chunkBox, 9, 1, l, 10, 3, l, Blocks.BOOKSHELF.getDefaultState(), Blocks.BOOKSHELF.getDefaultState(), false);
/*     */     } 
/*     */     
/* 607 */     if (this.tall) {
/* 608 */       fillWithOutline(world, chunkBox, 1, 5, 1, 3, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 609 */       fillWithOutline(world, chunkBox, 10, 5, 1, 12, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 610 */       fillWithOutline(world, chunkBox, 4, 5, 1, 9, 5, 2, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 611 */       fillWithOutline(world, chunkBox, 4, 5, 12, 9, 5, 13, Blocks.OAK_PLANKS.getDefaultState(), Blocks.OAK_PLANKS.getDefaultState(), false);
/* 612 */       addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 9, 5, 11, chunkBox);
/* 613 */       addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 8, 5, 11, chunkBox);
/* 614 */       addBlock(world, Blocks.OAK_PLANKS.getDefaultState(), 9, 5, 10, chunkBox);
/* 615 */       BlockState blockState = (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/* 616 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.SOUTH, Boolean.valueOf(true));
/* 617 */       fillWithOutline(world, chunkBox, 3, 6, 3, 3, 6, 11, blockState2, blockState2, false);
/* 618 */       fillWithOutline(world, chunkBox, 10, 6, 3, 10, 6, 9, blockState2, blockState2, false);
/* 619 */       fillWithOutline(world, chunkBox, 4, 6, 2, 9, 6, 2, blockState, blockState, false);
/* 620 */       fillWithOutline(world, chunkBox, 4, 6, 12, 7, 6, 12, blockState, blockState, false);
/* 621 */       addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 3, 6, 2, chunkBox);
/* 622 */       addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 3, 6, 12, chunkBox);
/* 623 */       addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 10, 6, 2, chunkBox);
/*     */       
/* 625 */       for (int m = 0; m <= 2; m++) {
/* 626 */         addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.SOUTH, Boolean.valueOf(true))).with((Property)FenceBlock.WEST, Boolean.valueOf(true)), 8 + m, 6, 12 - m, chunkBox);
/* 627 */         if (m != 2) {
/* 628 */           addBlock(world, (BlockState)((BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.NORTH, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true)), 8 + m, 6, 11 - m, chunkBox);
/*     */         }
/*     */       } 
/*     */       
/* 632 */       BlockState blockState3 = (BlockState)Blocks.LADDER.getDefaultState().with((Property)LadderBlock.FACING, (Comparable)Direction.SOUTH);
/* 633 */       addBlock(world, blockState3, 10, 1, 13, chunkBox);
/* 634 */       addBlock(world, blockState3, 10, 2, 13, chunkBox);
/* 635 */       addBlock(world, blockState3, 10, 3, 13, chunkBox);
/* 636 */       addBlock(world, blockState3, 10, 4, 13, chunkBox);
/* 637 */       addBlock(world, blockState3, 10, 5, 13, chunkBox);
/* 638 */       addBlock(world, blockState3, 10, 6, 13, chunkBox);
/* 639 */       addBlock(world, blockState3, 10, 7, 13, chunkBox);
/* 640 */       int n = 7;
/* 641 */       int o = 7;
/* 642 */       BlockState blockState4 = (BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/* 643 */       addBlock(world, blockState4, 6, 9, 7, chunkBox);
/* 644 */       BlockState blockState5 = (BlockState)Blocks.OAK_FENCE.getDefaultState().with((Property)FenceBlock.WEST, Boolean.valueOf(true));
/* 645 */       addBlock(world, blockState5, 7, 9, 7, chunkBox);
/* 646 */       addBlock(world, blockState4, 6, 8, 7, chunkBox);
/* 647 */       addBlock(world, blockState5, 7, 8, 7, chunkBox);
/* 648 */       BlockState blockState6 = (BlockState)((BlockState)blockState2.with((Property)FenceBlock.WEST, Boolean.valueOf(true))).with((Property)FenceBlock.EAST, Boolean.valueOf(true));
/* 649 */       addBlock(world, blockState6, 6, 7, 7, chunkBox);
/* 650 */       addBlock(world, blockState6, 7, 7, 7, chunkBox);
/* 651 */       addBlock(world, blockState4, 5, 7, 7, chunkBox);
/* 652 */       addBlock(world, blockState5, 8, 7, 7, chunkBox);
/* 653 */       addBlock(world, (BlockState)blockState4.with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 6, 7, 6, chunkBox);
/* 654 */       addBlock(world, (BlockState)blockState4.with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 6, 7, 8, chunkBox);
/* 655 */       addBlock(world, (BlockState)blockState5.with((Property)FenceBlock.NORTH, Boolean.valueOf(true)), 7, 7, 6, chunkBox);
/* 656 */       addBlock(world, (BlockState)blockState5.with((Property)FenceBlock.SOUTH, Boolean.valueOf(true)), 7, 7, 8, chunkBox);
/* 657 */       BlockState blockState7 = Blocks.TORCH.getDefaultState();
/* 658 */       addBlock(world, blockState7, 5, 8, 7, chunkBox);
/* 659 */       addBlock(world, blockState7, 8, 8, 7, chunkBox);
/* 660 */       addBlock(world, blockState7, 6, 8, 6, chunkBox);
/* 661 */       addBlock(world, blockState7, 6, 8, 8, chunkBox);
/* 662 */       addBlock(world, blockState7, 7, 8, 6, chunkBox);
/* 663 */       addBlock(world, blockState7, 7, 8, 8, chunkBox);
/*     */     } 
/*     */     
/* 666 */     addChest(world, chunkBox, random, 3, 3, 5, LootTables.STRONGHOLD_LIBRARY_CHEST);
/* 667 */     if (this.tall) {
/* 668 */       addBlock(world, AIR, 12, 9, 1, chunkBox);
/* 669 */       addChest(world, chunkBox, random, 12, 8, 1, LootTables.STRONGHOLD_LIBRARY_CHEST);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StrongholdGenerator$Library.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */