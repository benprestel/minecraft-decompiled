/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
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
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AmethystClusterBlock extends AmethystBlock implements Waterloggable {
/*  29 */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final MapCodec<AmethystClusterBlock> CODEC; public static final EnumProperty<Direction> FACING = Properties.FACING; private final float height; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("height").forGetter(()), (App)Codec.FLOAT.fieldOf("width").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, AmethystClusterBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final float width;
/*     */ 
/*     */   
/*     */   private final Map<Direction, VoxelShape> shapesByDirection;
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<AmethystClusterBlock> getCodec() {
/*  42 */     return CODEC;
/*     */   }
/*     */   
/*     */   public AmethystClusterBlock(float height, float width, AbstractBlock.Settings settings) {
/*  46 */     super(settings);
/*  47 */     setDefaultState((BlockState)((BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, (Comparable)Direction.UP));
/*  48 */     this.shapesByDirection = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(width, (16.0F - height), 16.0D));
/*  49 */     this.height = height;
/*  50 */     this.width = width;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  55 */     return this.shapesByDirection.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  60 */     Direction direction = (Direction)state.get((Property)FACING);
/*  61 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/*  62 */     return world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, direction);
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
/*  76 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  77 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  80 */     if (direction == ((Direction)state.get((Property)FACING)).getOpposite() && !state.canPlaceAt(world, pos))
/*  81 */       return Blocks.AIR.getDefaultState(); 
/*  82 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  88 */     World world = ctx.getWorld();
/*  89 */     BlockPos blockPos = ctx.getBlockPos();
/*  90 */     return (BlockState)((BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((world.getFluidState(blockPos).getFluid() == Fluids.WATER)))).with((Property)FACING, (Comparable)ctx.getSide());
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  95 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 100 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 105 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 110 */     builder.add(new Property[] { (Property)WATERLOGGED, (Property)FACING });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AmethystClusterBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */