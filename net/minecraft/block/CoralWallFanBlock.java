/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class CoralWallFanBlock extends DeadCoralWallFanBlock {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)CoralBlockBlock.DEAD_FIELD.forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CoralWallFanBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<CoralWallFanBlock> CODEC;
/*    */   private final Block deadCoralBlock;
/*    */   
/*    */   public MapCodec<CoralWallFanBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   
/*    */   public CoralWallFanBlock(Block deadCoralBlock, AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/* 28 */     this.deadCoralBlock = deadCoralBlock;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 33 */     checkLivingConditions(state, (BlockView)world, (ScheduledTickView)world, world.random, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 38 */     if (!isInWater(state, (BlockView)world, pos)) {
/* 39 */       world.setBlockState(pos, (BlockState)((BlockState)this.deadCoralBlock.getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, state.get((Property)FACING)), 2);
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
/* 54 */     if (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos)) {
/* 55 */       return Blocks.AIR.getDefaultState();
/*    */     }
/* 57 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 58 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 61 */     checkLivingConditions(state, (BlockView)world, tickView, random, pos);
/* 62 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CoralWallFanBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */