/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class LeafLitterBlock
/*    */   extends PlantBlock implements Segmented {
/*    */   public static final MapCodec<LeafLitterBlock> CODEC = createCodec(LeafLitterBlock::new);
/*    */   
/*    */   public LeafLitterBlock(AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/* 24 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HORIZONTAL_FACING, (Comparable)Direction.NORTH)).with((Property)getAmountProperty(), Integer.valueOf(1)));
/* 25 */     this.shapeFunction = createShapeFunction();
/*    */   }
/*    */   public static final EnumProperty<Direction> HORIZONTAL_FACING = Properties.HORIZONTAL_FACING; private final Function<BlockState, VoxelShape> shapeFunction;
/*    */   private Function<BlockState, VoxelShape> createShapeFunction() {
/* 29 */     return createShapeFunction(createShapeFunction(HORIZONTAL_FACING, getAmountProperty()));
/*    */   }
/*    */ 
/*    */   
/*    */   protected MapCodec<LeafLitterBlock> getCodec() {
/* 34 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 39 */     return (BlockState)state.with((Property)HORIZONTAL_FACING, (Comparable)rotation.rotate((Direction)state.get((Property)HORIZONTAL_FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 44 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)HORIZONTAL_FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 49 */     return shouldAddSegment(state, context, getAmountProperty()) ? true : super.canReplace(state, context);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 54 */     BlockPos blockPos = pos.down();
/* 55 */     return world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP);
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 60 */     return this.shapeFunction.apply(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 65 */     return getPlacementState(ctx, this, getAmountProperty(), HORIZONTAL_FACING);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 70 */     builder.add(new Property[] { (Property)HORIZONTAL_FACING, (Property)getAmountProperty() });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LeafLitterBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */