/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.loot.LootTables;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class BuriedTreasureGenerator {
/*    */   public static class Piece extends StructurePiece {
/*    */     public Piece(BlockPos pos) {
/* 21 */       super(StructurePieceType.BURIED_TREASURE, 0, new BlockBox(pos));
/*    */     }
/*    */     
/*    */     public Piece(NbtCompound nbt) {
/* 25 */       super(StructurePieceType.BURIED_TREASURE, nbt);
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     protected void writeNbt(StructureContext context, NbtCompound nbt) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 42 */       int i = world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, this.boundingBox.getMinX(), this.boundingBox.getMinZ());
/* 43 */       BlockPos.Mutable mutable = new BlockPos.Mutable(this.boundingBox.getMinX(), i, this.boundingBox.getMinZ());
/*    */       
/* 45 */       while (mutable.getY() > world.getBottomY()) {
/* 46 */         BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 47 */         BlockState blockState2 = world.getBlockState(mutable.down());
/* 48 */         if (blockState2 == Blocks.SANDSTONE.getDefaultState() || blockState2 == Blocks.STONE
/* 49 */           .getDefaultState() || blockState2 == Blocks.ANDESITE
/* 50 */           .getDefaultState() || blockState2 == Blocks.GRANITE
/* 51 */           .getDefaultState() || blockState2 == Blocks.DIORITE
/* 52 */           .getDefaultState()) {
/* 53 */           BlockState blockState3 = (blockState.isAir() || isLiquid(blockState)) ? Blocks.SAND.getDefaultState() : blockState;
/*    */           
/* 55 */           for (Direction direction : Direction.values()) {
/* 56 */             BlockPos blockPos = mutable.offset(direction);
/* 57 */             BlockState blockState4 = world.getBlockState(blockPos);
/* 58 */             if (blockState4.isAir() || isLiquid(blockState4)) {
/* 59 */               BlockPos blockPos2 = blockPos.down();
/* 60 */               BlockState blockState5 = world.getBlockState(blockPos2);
/* 61 */               if ((blockState5.isAir() || isLiquid(blockState5)) && direction != Direction.UP) {
/* 62 */                 world.setBlockState(blockPos, blockState2, 3);
/*    */               } else {
/* 64 */                 world.setBlockState(blockPos, blockState3, 3);
/*    */               } 
/*    */             } 
/*    */           } 
/*    */           
/* 69 */           this.boundingBox = new BlockBox((BlockPos)mutable);
/* 70 */           addChest((ServerWorldAccess)world, chunkBox, random, (BlockPos)mutable, LootTables.BURIED_TREASURE_CHEST, null);
/*    */           
/*    */           return;
/*    */         } 
/* 74 */         mutable.move(0, -1, 0);
/*    */       } 
/*    */     }
/*    */     
/*    */     private boolean isLiquid(BlockState state) {
/* 79 */       return (state == Blocks.WATER.getDefaultState() || state == Blocks.LAVA.getDefaultState());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BuriedTreasureGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */