/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.enums.BlockFace;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class WallMountedBlock extends HorizontalFacingBlock {
/*    */   protected WallMountedBlock(AbstractBlock.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */   
/*    */   public static final EnumProperty<BlockFace> FACE = Properties.BLOCK_FACE;
/*    */   
/*    */   protected abstract MapCodec<? extends WallMountedBlock> getCodec();
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 27 */     return canPlaceAt(world, pos, getDirection(state).getOpposite());
/*    */   }
/*    */   
/*    */   public static boolean canPlaceAt(WorldView world, BlockPos pos, Direction direction) {
/* 31 */     BlockPos blockPos = pos.offset(direction);
/* 32 */     return world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, direction.getOpposite());
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 38 */     for (Direction direction : ctx.getPlacementDirections()) {
/*    */       BlockState blockState;
/* 40 */       if (direction.getAxis() == Direction.Axis.Y) {
/* 41 */         blockState = (BlockState)((BlockState)getDefaultState().with((Property)FACE, (direction == Direction.UP) ? (Comparable)BlockFace.CEILING : (Comparable)BlockFace.FLOOR)).with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing());
/*    */       }
/*    */       else {
/*    */         
/* 45 */         blockState = (BlockState)((BlockState)getDefaultState().with((Property)FACE, (Comparable)BlockFace.WALL)).with((Property)FACING, (Comparable)direction.getOpposite());
/*    */       } 
/*    */       
/* 48 */       if (blockState.canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos())) {
/* 49 */         return blockState;
/*    */       }
/*    */     } 
/*    */     
/* 53 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 67 */     if (getDirection(state).getOpposite() == direction && !state.canPlaceAt(world, pos))
/* 68 */       return Blocks.AIR.getDefaultState(); 
/* 69 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */   
/*    */   protected static Direction getDirection(BlockState state) {
/* 73 */     switch (null.field_11008[((BlockFace)state.get((Property)FACE)).ordinal()]) {
/*    */       case 1:
/* 75 */         return Direction.DOWN;
/*    */       case 2:
/* 77 */         return Direction.UP;
/*    */     } 
/* 79 */     return (Direction)state.get((Property)FACING);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallMountedBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */