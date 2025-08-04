/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.PistonType;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class PistonHeadBlock
/*     */   extends FacingBlock
/*     */ {
/*     */   public static final MapCodec<PistonHeadBlock> CODEC = createCodec(PistonHeadBlock::new);
/*     */   public static final EnumProperty<PistonType> TYPE = Properties.PISTON_TYPE;
/*     */   public static final BooleanProperty SHORT = Properties.SHORT;
/*     */   public static final int field_55825 = 4;
/*     */   private static final VoxelShape BASE_SHAPE = Block.createCuboidZShape(16.0D, 0.0D, 4.0D);
/*     */   private static final Map<Direction, VoxelShape> SHORT_SHAPES = VoxelShapes.createFacingShapeMap(VoxelShapes.union(BASE_SHAPE, Block.createCuboidZShape(4.0D, 4.0D, 16.0D)));
/*     */   private static final Map<Direction, VoxelShape> LONG_SHAPES = VoxelShapes.createFacingShapeMap(VoxelShapes.union(BASE_SHAPE, Block.createCuboidZShape(4.0D, 4.0D, 20.0D)));
/*     */   
/*     */   protected MapCodec<PistonHeadBlock> getCodec() {
/*  44 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PistonHeadBlock(AbstractBlock.Settings settings) {
/*  48 */     super(settings);
/*  49 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)TYPE, (Comparable)PistonType.DEFAULT)).with((Property)SHORT, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  54 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  59 */     return (((Boolean)state.get((Property)SHORT)).booleanValue() ? SHORT_SHAPES : LONG_SHAPES).get(state.get((Property)FACING));
/*     */   }
/*     */   
/*     */   private boolean isAttached(BlockState headState, BlockState pistonState) {
/*  63 */     Block block = (headState.get((Property)TYPE) == PistonType.DEFAULT) ? Blocks.PISTON : Blocks.STICKY_PISTON;
/*  64 */     return (pistonState.isOf(block) && ((Boolean)pistonState.get((Property)PistonBlock.EXTENDED)).booleanValue() && pistonState.get((Property)FACING) == headState.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/*  69 */     if (!world.isClient && player.shouldSkipBlockDrops()) {
/*  70 */       BlockPos blockPos = pos.offset(((Direction)state.get((Property)FACING)).getOpposite());
/*  71 */       if (isAttached(state, world.getBlockState(blockPos))) {
/*  72 */         world.breakBlock(blockPos, false);
/*     */       }
/*     */     } 
/*     */     
/*  76 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/*  81 */     BlockPos blockPos = pos.offset(((Direction)state.get((Property)FACING)).getOpposite());
/*  82 */     if (isAttached(state, world.getBlockState(blockPos))) {
/*  83 */       world.breakBlock(blockPos, true);
/*     */     }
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  98 */     if (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos))
/*  99 */       return Blocks.AIR.getDefaultState(); 
/* 100 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 105 */     BlockState blockState = world.getBlockState(pos.offset(((Direction)state.get((Property)FACING)).getOpposite()));
/* 106 */     return (isAttached(state, blockState) || (blockState.isOf(Blocks.MOVING_PISTON) && blockState.get((Property)FACING) == state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 111 */     if (state.canPlaceAt((WorldView)world, pos)) {
/* 112 */       world.updateNeighbor(pos.offset(((Direction)state.get((Property)FACING)).getOpposite()), sourceBlock, OrientationHelper.withFrontNullable(wireOrientation, ((Direction)state.get((Property)FACING)).getOpposite()));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 122 */     return new ItemStack((state.get((Property)TYPE) == PistonType.STICKY) ? Blocks.STICKY_PISTON : Blocks.PISTON);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 127 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 132 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 137 */     builder.add(new Property[] { (Property)FACING, (Property)TYPE, (Property)SHORT });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 142 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PistonHeadBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */