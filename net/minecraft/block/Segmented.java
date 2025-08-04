/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ 
/*    */ public interface Segmented
/*    */ {
/*    */   public static final int SEGMENTS_PER_PLACEMENT = 1;
/*    */   
/*    */   default Function<BlockState, VoxelShape> createShapeFunction(EnumProperty<Direction> directionProperty, IntProperty segmentAmountProperty) {
/* 19 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidShape(0.0D, 0.0D, 0.0D, 8.0D, getHeight(), 8.0D));
/* 20 */     return state -> {
/*    */         VoxelShape voxelShape = VoxelShapes.empty();
/*    */         Direction direction = (Direction)state.get((Property)enumProperty);
/*    */         int i = ((Integer)state.get((Property)intProperty)).intValue();
/*    */         for (int j = 0; j < i; j++) {
/*    */           voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map.get(direction));
/*    */           direction = direction.rotateYCounterclockwise();
/*    */         } 
/*    */         return voxelShape.asCuboid();
/*    */       };
/*    */   }
/*    */   public static final int MAX_SEGMENTS = 4;
/*    */   public static final IntProperty SEGMENT_AMOUNT = Properties.SEGMENT_AMOUNT;
/*    */   
/*    */   default IntProperty getAmountProperty() {
/* 35 */     return SEGMENT_AMOUNT;
/*    */   }
/*    */   
/*    */   default double getHeight() {
/* 39 */     return 1.0D;
/*    */   }
/*    */   
/*    */   default boolean shouldAddSegment(BlockState state, ItemPlacementContext context, IntProperty property) {
/* 43 */     return (!context.shouldCancelInteraction() && context.getStack().isOf(state.getBlock().asItem()) && ((Integer)state.get((Property)property)).intValue() < 4);
/*    */   }
/*    */   
/*    */   default BlockState getPlacementState(ItemPlacementContext context, Block block, IntProperty amountProperty, EnumProperty<Direction> directionProperty) {
/* 47 */     BlockState blockState = context.getWorld().getBlockState(context.getBlockPos());
/* 48 */     if (blockState.isOf(block))
/* 49 */       return (BlockState)blockState.with((Property)amountProperty, Integer.valueOf(Math.min(4, ((Integer)blockState.get((Property)amountProperty)).intValue() + 1))); 
/* 50 */     return (BlockState)block.getDefaultState().with((Property)directionProperty, (Comparable)context.getHorizontalPlayerFacing().getOpposite());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Segmented.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */