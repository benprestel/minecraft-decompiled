/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class HorizontalConnectingBlock
/*     */   extends Block
/*     */   implements Waterloggable
/*     */ {
/*  31 */   public static final BooleanProperty NORTH = ConnectingBlock.NORTH; public static final BooleanProperty EAST = ConnectingBlock.EAST; public static final BooleanProperty SOUTH = ConnectingBlock.SOUTH; public static final BooleanProperty WEST = ConnectingBlock.WEST; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final Map<Direction, BooleanProperty> FACING_PROPERTIES; private final Function<BlockState, VoxelShape> collisionShapeFunction; private final Function<BlockState, VoxelShape> outlineShapeFunction; static { FACING_PROPERTIES = (Map<Direction, BooleanProperty>)ConnectingBlock.FACING_PROPERTIES.entrySet().stream().filter(entry -> ((Direction)entry.getKey()).getAxis().isHorizontal()).collect(Util.toMap()); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected HorizontalConnectingBlock(float radius1, float radius2, float boundingHeight1, float boundingHeight2, float collisionHeight, AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     this.collisionShapeFunction = createShapeFunction(radius1, collisionHeight, boundingHeight1, 0.0F, collisionHeight);
/*  41 */     this.outlineShapeFunction = createShapeFunction(radius1, radius2, boundingHeight1, 0.0F, boundingHeight2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Function<BlockState, VoxelShape> createShapeFunction(float radius1, float radius2, float height1, float offset2, float height2) {
/*  48 */     VoxelShape voxelShape = Block.createColumnShape(radius1, 0.0D, radius2);
/*  49 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(height1, offset2, height2, 0.0D, 8.0D));
/*  50 */     return createShapeFunction(state -> { VoxelShape voxelShape2 = voxelShape; for (Map.Entry<Direction, BooleanProperty> entry : FACING_PROPERTIES.entrySet()) { if (((Boolean)state.get((Property)entry.getValue())).booleanValue()) voxelShape2 = VoxelShapes.union(voxelShape2, (VoxelShape)map.get(entry.getKey()));  }  return voxelShape2; }(Property<?>[])new Property[] { (Property)WATERLOGGED });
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
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  65 */     return !((Boolean)state.get((Property)WATERLOGGED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  70 */     return this.outlineShapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  75 */     return this.collisionShapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  80 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  85 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  90 */     switch (null.field_10909[rotation.ordinal()]) {
/*     */       case 1:
/*  92 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)EAST, state.get((Property)WEST))).with((Property)SOUTH, state.get((Property)NORTH))).with((Property)WEST, state.get((Property)EAST));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/*  97 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)EAST))).with((Property)EAST, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)WEST))).with((Property)WEST, state.get((Property)NORTH));
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 102 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)WEST))).with((Property)EAST, state.get((Property)NORTH))).with((Property)SOUTH, state.get((Property)EAST))).with((Property)WEST, state.get((Property)SOUTH));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 107 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 113 */     switch (null.field_10908[mirror.ordinal()]) {
/*     */       case 1:
/* 115 */         return (BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)NORTH));
/*     */       case 2:
/* 117 */         return (BlockState)((BlockState)state.with((Property)EAST, state.get((Property)WEST))).with((Property)WEST, state.get((Property)EAST));
/*     */     } 
/* 119 */     return super.mirror(state, mirror);
/*     */   }
/*     */   
/*     */   protected abstract MapCodec<? extends HorizontalConnectingBlock> getCodec();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HorizontalConnectingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */