/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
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
/*     */ public class CocoaBlock
/*     */   extends HorizontalFacingBlock
/*     */   implements Fertilizable
/*     */ {
/*     */   public static final MapCodec<CocoaBlock> CODEC = createCodec(CocoaBlock::new);
/*     */   public static final int MAX_AGE = 2;
/*     */   public static final IntProperty AGE = Properties.AGE_2;
/*     */   private static final List<Map<Direction, VoxelShape>> SHAPES;
/*     */   
/*     */   public MapCodec<CocoaBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CocoaBlock(AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*  42 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  47 */     return (((Integer)state.get((Property)AGE)).intValue() < 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  52 */     if (world.random.nextInt(5) == 0) {
/*  53 */       int i = ((Integer)state.get((Property)AGE)).intValue();
/*  54 */       if (i < 2) {
/*  55 */         world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(i + 1)), 2);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  62 */     BlockState blockState = world.getBlockState(pos.offset((Direction)state.get((Property)FACING)));
/*  63 */     return blockState.isIn(BlockTags.JUNGLE_LOGS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  68 */     return (VoxelShape)((Map)SHAPES.get(((Integer)state.get((Property)AGE)).intValue())).get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  74 */     BlockState blockState = getDefaultState();
/*  75 */     World world = ctx.getWorld();
/*  76 */     BlockPos blockPos = ctx.getBlockPos();
/*     */     
/*  78 */     for (Direction direction : ctx.getPlacementDirections()) {
/*  79 */       if (direction.getAxis().isHorizontal()) {
/*  80 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction);
/*  81 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/*  82 */           return blockState;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  87 */     return null;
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
/* 101 */     if (direction == state.get((Property)FACING) && !state.canPlaceAt(world, pos))
/* 102 */       return Blocks.AIR.getDefaultState(); 
/* 103 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 108 */     return (((Integer)state.get((Property)AGE)).intValue() < 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 118 */     world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(((Integer)state.get((Property)AGE)).intValue() + 1)), 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 123 */     builder.add(new Property[] { (Property)FACING, (Property)AGE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   static {
/*     */     SHAPES = IntStream.rangeClosed(0, 2).<Map<Direction, VoxelShape>>mapToObj(age -> VoxelShapes.createHorizontalFacingShapeMap(Block.createColumnShape((4 + age * 2), (7 - age * 2), 12.0D).offset(0.0D, 0.0D, (age - 5) / 16.0D).simplify())).toList();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CocoaBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */