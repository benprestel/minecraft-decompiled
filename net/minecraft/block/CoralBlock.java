/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class CoralBlock extends AbstractCoralBlock {
/*    */   public static final MapCodec<CoralBlock> CODEC;
/* 18 */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 15.0D); private final Block deadCoralBlock; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)CoralBlockBlock.DEAD_FIELD.forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CoralBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<CoralBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   
/*    */   public CoralBlock(Block deadCoralBlock, AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/* 30 */     this.deadCoralBlock = deadCoralBlock;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 35 */     checkLivingConditions(state, (BlockView)world, (ScheduledTickView)world, world.random, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 40 */     if (!isInWater(state, (BlockView)world, pos)) {
/* 41 */       world.setBlockState(pos, (BlockState)this.deadCoralBlock.getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(false)), 2);
/*    */     }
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
/* 56 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos)) {
/* 57 */       return Blocks.AIR.getDefaultState();
/*    */     }
/* 59 */     checkLivingConditions(state, (BlockView)world, tickView, random, pos);
/* 60 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 61 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 64 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 70 */     return SHAPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CoralBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */