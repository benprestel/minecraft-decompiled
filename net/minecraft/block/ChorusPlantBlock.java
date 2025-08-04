/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class ChorusPlantBlock extends ConnectingBlock {
/*     */   public static final MapCodec<ChorusPlantBlock> CODEC = createCodec(ChorusPlantBlock::new);
/*     */   
/*     */   public MapCodec<ChorusPlantBlock> getCodec() {
/*  21 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ChorusPlantBlock(AbstractBlock.Settings settings) {
/*  25 */     super(10.0F, settings);
/*  26 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false))).with((Property)UP, Boolean.valueOf(false))).with((Property)DOWN, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  33 */     return withConnectionProperties((BlockView)ctx.getWorld(), ctx.getBlockPos(), getDefaultState());
/*     */   }
/*     */   
/*     */   public static BlockState withConnectionProperties(BlockView world, BlockPos pos, BlockState state) {
/*  37 */     BlockState blockState = world.getBlockState(pos.down());
/*  38 */     BlockState blockState2 = world.getBlockState(pos.up());
/*  39 */     BlockState blockState3 = world.getBlockState(pos.north());
/*  40 */     BlockState blockState4 = world.getBlockState(pos.east());
/*  41 */     BlockState blockState5 = world.getBlockState(pos.south());
/*  42 */     BlockState blockState6 = world.getBlockState(pos.west());
/*  43 */     Block block = state.getBlock();
/*  44 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)state.withIfExists((Property)DOWN, Boolean.valueOf((blockState.isOf(block) || blockState.isOf(Blocks.CHORUS_FLOWER) || blockState.isOf(Blocks.END_STONE)))))
/*  45 */       .withIfExists((Property)UP, Boolean.valueOf((blockState2.isOf(block) || blockState2.isOf(Blocks.CHORUS_FLOWER)))))
/*  46 */       .withIfExists((Property)NORTH, Boolean.valueOf((blockState3.isOf(block) || blockState3.isOf(Blocks.CHORUS_FLOWER)))))
/*  47 */       .withIfExists((Property)EAST, Boolean.valueOf((blockState4.isOf(block) || blockState4.isOf(Blocks.CHORUS_FLOWER)))))
/*  48 */       .withIfExists((Property)SOUTH, Boolean.valueOf((blockState5.isOf(block) || blockState5.isOf(Blocks.CHORUS_FLOWER)))))
/*  49 */       .withIfExists((Property)WEST, Boolean.valueOf((blockState6.isOf(block) || blockState6.isOf(Blocks.CHORUS_FLOWER))));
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
/*  63 */     if (!state.canPlaceAt(world, pos)) {
/*  64 */       tickView.scheduleBlockTick(pos, this, 1);
/*  65 */       return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */     } 
/*  67 */     boolean bl = (neighborState.isOf(this) || neighborState.isOf(Blocks.CHORUS_FLOWER) || (direction == Direction.DOWN && neighborState.isOf(Blocks.END_STONE)));
/*  68 */     return (BlockState)state.with((Property)FACING_PROPERTIES.get(direction), Boolean.valueOf(bl));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  74 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  75 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  81 */     BlockState blockState = world.getBlockState(pos.down());
/*  82 */     boolean bl = (!world.getBlockState(pos.up()).isAir() && !blockState.isAir());
/*     */     
/*  84 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  85 */       BlockPos blockPos = pos.offset(direction);
/*  86 */       BlockState blockState2 = world.getBlockState(blockPos);
/*  87 */       if (blockState2.isOf(this)) {
/*  88 */         if (bl) {
/*  89 */           return false;
/*     */         }
/*     */         
/*  92 */         BlockState blockState3 = world.getBlockState(blockPos.down());
/*  93 */         if (blockState3.isOf(this) || blockState3.isOf(Blocks.END_STONE)) {
/*  94 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     return (blockState.isOf(this) || blockState.isOf(Blocks.END_STONE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 104 */     builder.add(new Property[] { (Property)NORTH, (Property)EAST, (Property)SOUTH, (Property)WEST, (Property)UP, (Property)DOWN });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 109 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChorusPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */