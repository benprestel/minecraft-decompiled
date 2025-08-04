/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ 
/*    */ public abstract class ConnectingBlock
/*    */   extends Block
/*    */ {
/*    */   public static final BooleanProperty NORTH = Properties.NORTH;
/*    */   public static final BooleanProperty EAST = Properties.EAST;
/*    */   public static final BooleanProperty SOUTH = Properties.SOUTH;
/*    */   public static final BooleanProperty WEST = Properties.WEST;
/*    */   public static final BooleanProperty UP = Properties.UP;
/*    */   public static final BooleanProperty DOWN = Properties.DOWN;
/*    */   public static final Map<Direction, BooleanProperty> FACING_PROPERTIES = (Map<Direction, BooleanProperty>)ImmutableMap.copyOf(Maps.newEnumMap(Map.of(Direction.NORTH, NORTH, Direction.EAST, EAST, Direction.SOUTH, SOUTH, Direction.WEST, WEST, Direction.UP, UP, Direction.DOWN, DOWN)));
/*    */   private final Function<BlockState, VoxelShape> shapeFunction;
/*    */   
/*    */   protected ConnectingBlock(float radius, AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     this.shapeFunction = createShapeFunction(radius);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Function<BlockState, VoxelShape> createShapeFunction(float radius) {
/* 39 */     VoxelShape voxelShape = Block.createCubeShape(radius);
/* 40 */     Map<Direction, VoxelShape> map = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(radius, 0.0D, 8.0D));
/* 41 */     return createShapeFunction(state -> {
/*    */           VoxelShape voxelShape2 = voxelShape;
/*    */           for (Map.Entry<Direction, BooleanProperty> entry : FACING_PROPERTIES.entrySet()) {
/*    */             if (((Boolean)state.get((Property)entry.getValue())).booleanValue()) {
/*    */               voxelShape2 = VoxelShapes.union((VoxelShape)map.get(entry.getKey()), voxelShape2);
/*    */             }
/*    */           } 
/*    */           return voxelShape2;
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 56 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 61 */     return this.shapeFunction.apply(state);
/*    */   }
/*    */   
/*    */   protected abstract MapCodec<? extends ConnectingBlock> getCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ConnectingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */