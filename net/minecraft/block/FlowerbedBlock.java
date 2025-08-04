/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class FlowerbedBlock extends PlantBlock implements Fertilizable, Segmented {
/*    */   public static final MapCodec<FlowerbedBlock> CODEC = createCodec(FlowerbedBlock::new);
/*    */   public static final EnumProperty<Direction> HORIZONTAL_FACING = Properties.HORIZONTAL_FACING;
/*    */   public static final IntProperty FLOWER_AMOUNT = Properties.FLOWER_AMOUNT;
/*    */   private final Function<BlockState, VoxelShape> shapeFunction;
/*    */   
/*    */   public MapCodec<FlowerbedBlock> getCodec() {
/* 30 */     return CODEC;
/*    */   }
/*    */   
/*    */   public FlowerbedBlock(AbstractBlock.Settings settings) {
/* 34 */     super(settings);
/* 35 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HORIZONTAL_FACING, (Comparable)Direction.NORTH)).with((Property)FLOWER_AMOUNT, Integer.valueOf(1)));
/* 36 */     this.shapeFunction = createShapeFunction();
/*    */   }
/*    */   
/*    */   private Function<BlockState, VoxelShape> createShapeFunction() {
/* 40 */     return createShapeFunction(createShapeFunction(HORIZONTAL_FACING, FLOWER_AMOUNT));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 45 */     return (BlockState)state.with((Property)HORIZONTAL_FACING, (Comparable)rotation.rotate((Direction)state.get((Property)HORIZONTAL_FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 50 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)HORIZONTAL_FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 55 */     return shouldAddSegment(state, context, FLOWER_AMOUNT) ? true : super.canReplace(state, context);
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 60 */     return this.shapeFunction.apply(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public double getHeight() {
/* 65 */     return 3.0D;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProperty getAmountProperty() {
/* 70 */     return FLOWER_AMOUNT;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 75 */     return getPlacementState(ctx, this, FLOWER_AMOUNT, HORIZONTAL_FACING);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 80 */     builder.add(new Property[] { (Property)HORIZONTAL_FACING, (Property)FLOWER_AMOUNT });
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 85 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 90 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 95 */     int i = ((Integer)state.get((Property)FLOWER_AMOUNT)).intValue();
/* 96 */     if (i < 4) {
/* 97 */       world.setBlockState(pos, (BlockState)state.with((Property)FLOWER_AMOUNT, Integer.valueOf(i + 1)), 2);
/*    */     } else {
/* 99 */       dropStack((World)world, pos, new ItemStack(this));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FlowerbedBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */