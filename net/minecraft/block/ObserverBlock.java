/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class ObserverBlock extends FacingBlock {
/*     */   public static final MapCodec<ObserverBlock> CODEC = createCodec(ObserverBlock::new);
/*     */   
/*     */   public MapCodec<ObserverBlock> getCodec() {
/*  27 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   public ObserverBlock(AbstractBlock.Settings settings) {
/*  31 */     super(settings);
/*  32 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.SOUTH)).with((Property)POWERED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  37 */     builder.add(new Property[] { (Property)FACING, (Property)POWERED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  42 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  47 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  52 */     if (((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  53 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)), 2);
/*     */     } else {
/*  55 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)), 2);
/*  56 */       world.scheduleBlockTick(pos, this, 2);
/*     */     } 
/*     */     
/*  59 */     updateNeighbors((World)world, pos, state);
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
/*  73 */     if (state.get((Property)FACING) == direction && !((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  74 */       scheduleTick(world, tickView, pos);
/*     */     }
/*     */     
/*  77 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   private void scheduleTick(WorldView world, ScheduledTickView tickView, BlockPos pos) {
/*  81 */     if (!world.isClient() && !tickView.getBlockTickScheduler().isQueued(pos, this)) {
/*  82 */       tickView.scheduleBlockTick(pos, this, 2);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void updateNeighbors(World world, BlockPos pos, BlockState state) {
/*  87 */     Direction direction = (Direction)state.get((Property)FACING);
/*  88 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/*  89 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, direction.getOpposite(), null);
/*  90 */     world.updateNeighbor(blockPos, this, wireOrientation);
/*  91 */     world.updateNeighborsExcept(blockPos, this, direction, wireOrientation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 101 */     return state.getWeakRedstonePower(world, pos, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 106 */     return (((Boolean)state.get((Property)POWERED)).booleanValue() && state.get((Property)FACING) == direction) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 111 */     if (state.isOf(oldState.getBlock()))
/* 112 */       return;  if (!world.isClient() && ((Boolean)state.get((Property)POWERED)).booleanValue() && !world.getBlockTickScheduler().isQueued(pos, this)) {
/* 113 */       BlockState blockState = (BlockState)state.with((Property)POWERED, Boolean.valueOf(false));
/* 114 */       world.setBlockState(pos, blockState, 18);
/* 115 */       updateNeighbors(world, pos, blockState);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 122 */     if (((Boolean)state.get((Property)POWERED)).booleanValue() && world.getBlockTickScheduler().isQueued(pos, this)) {
/* 123 */       updateNeighbors((World)world, pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 129 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getPlayerLookDirection().getOpposite().getOpposite());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ObserverBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */