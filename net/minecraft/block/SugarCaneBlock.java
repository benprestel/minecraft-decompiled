/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class SugarCaneBlock
/*     */   extends Block {
/*     */   public static final MapCodec<SugarCaneBlock> CODEC = createCodec(SugarCaneBlock::new);
/*     */   
/*     */   public MapCodec<SugarCaneBlock> getCodec() {
/*  26 */     return CODEC;
/*     */   }
/*     */   public static final IntProperty AGE = Properties.AGE_15; private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 16.0D);
/*     */   public SugarCaneBlock(AbstractBlock.Settings settings) {
/*  30 */     super(settings);
/*  31 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  36 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  41 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  42 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  48 */     if (world.isAir(pos.up())) {
/*  49 */       int i = 1;
/*     */       
/*  51 */       while (world.getBlockState(pos.down(i)).isOf(this)) {
/*  52 */         i++;
/*     */       }
/*     */       
/*  55 */       if (i < 3) {
/*  56 */         int j = ((Integer)state.get((Property)AGE)).intValue();
/*  57 */         if (j == 15) {
/*  58 */           world.setBlockState(pos.up(), getDefaultState());
/*  59 */           world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(0)), 260);
/*     */         } else {
/*  61 */           world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(j + 1)), 260);
/*     */         } 
/*     */       } 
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
/*  78 */     if (!state.canPlaceAt(world, pos)) {
/*  79 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/*  82 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  87 */     BlockState blockState = world.getBlockState(pos.down());
/*  88 */     if (blockState.isOf(this)) {
/*  89 */       return true;
/*     */     }
/*  91 */     if (blockState.isIn(BlockTags.DIRT) || blockState.isIn(BlockTags.SAND)) {
/*  92 */       BlockPos blockPos = pos.down();
/*     */       
/*  94 */       for (Direction direction : Direction.Type.HORIZONTAL) {
/*  95 */         BlockState blockState2 = world.getBlockState(blockPos.offset(direction));
/*  96 */         FluidState fluidState = world.getFluidState(blockPos.offset(direction));
/*  97 */         if (fluidState.isIn(FluidTags.WATER) || blockState2.isOf(Blocks.FROSTED_ICE)) {
/*  98 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 103 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 109 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SugarCaneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */