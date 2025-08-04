/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class WallBannerBlock extends AbstractBannerBlock {
/* 23 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final MapCodec<WallBannerBlock> CODEC; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 12.5D, 14.0D, 16.0D)); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(AbstractBannerBlock::getColor), (App)createSettingsCodec()).apply((Applicative)instance, WallBannerBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<WallBannerBlock> getCodec() {
/* 33 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WallBannerBlock(DyeColor dyeColor, AbstractBlock.Settings settings) {
/* 37 */     super(dyeColor, settings);
/* 38 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 43 */     return world.getBlockState(pos.offset(((Direction)state.get((Property)FACING)).getOpposite())).isSolid();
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
/* 57 */     if (direction == ((Direction)state.get((Property)FACING)).getOpposite() && !state.canPlaceAt(world, pos))
/* 58 */       return Blocks.AIR.getDefaultState(); 
/* 59 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 64 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 69 */     BlockState blockState = getDefaultState();
/* 70 */     World world = ctx.getWorld();
/* 71 */     BlockPos blockPos = ctx.getBlockPos();
/* 72 */     Direction[] directions = ctx.getPlacementDirections();
/*    */     
/* 74 */     for (Direction direction : directions) {
/* 75 */       if (direction.getAxis().isHorizontal()) {
/* 76 */         Direction direction2 = direction.getOpposite();
/* 77 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction2);
/* 78 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/* 79 */           return blockState;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 89 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 94 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 99 */     builder.add(new Property[] { (Property)FACING });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallBannerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */