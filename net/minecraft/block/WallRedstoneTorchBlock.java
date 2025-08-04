/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WallRedstoneTorchBlock extends RedstoneTorchBlock {
/*     */   public static final MapCodec<WallRedstoneTorchBlock> CODEC = createCodec(WallRedstoneTorchBlock::new);
/*     */   
/*     */   public MapCodec<WallRedstoneTorchBlock> getCodec() {
/*  30 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
/*     */   public WallRedstoneTorchBlock(AbstractBlock.Settings settings) {
/*  34 */     super(settings);
/*  35 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)LIT, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  40 */     return WallTorchBlock.getBoundingShape(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  45 */     return WallTorchBlock.canPlaceAt(world, pos, (Direction)state.get((Property)FACING));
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
/*  59 */     return (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos)) ? Blocks.AIR.getDefaultState() : state;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  65 */     BlockState blockState = Blocks.WALL_TORCH.getPlacementState(ctx);
/*  66 */     return (blockState == null) ? null : (BlockState)getDefaultState().with((Property)FACING, blockState.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  71 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/*  72 */       return;  Direction direction = ((Direction)state.get((Property)FACING)).getOpposite();
/*  73 */     double d = 0.27D;
/*  74 */     double e = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D + 0.27D * direction.getOffsetX();
/*  75 */     double f = pos.getY() + 0.7D + (random.nextDouble() - 0.5D) * 0.2D + 0.22D;
/*  76 */     double g = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D + 0.27D * direction.getOffsetZ();
/*  77 */     world.addParticleClient((ParticleEffect)DustParticleEffect.DEFAULT, e, f, g, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldUnpower(World world, BlockPos pos, BlockState state) {
/*  83 */     Direction direction = ((Direction)state.get((Property)FACING)).getOpposite();
/*  84 */     return world.isEmittingRedstonePower(pos.offset(direction), direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  89 */     return (((Boolean)state.get((Property)LIT)).booleanValue() && state.get((Property)FACING) != direction) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  94 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  99 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 104 */     builder.add(new Property[] { (Property)FACING, (Property)LIT });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected WireOrientation getEmissionOrientation(World world, BlockState state) {
/* 110 */     return OrientationHelper.getEmissionOrientation(world, ((Direction)state.get((Property)FACING)).getOpposite(), Direction.UP);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallRedstoneTorchBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */