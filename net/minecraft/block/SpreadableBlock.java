/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.chunk.light.ChunkLightProvider;
/*    */ 
/*    */ public abstract class SpreadableBlock extends SnowyBlock {
/*    */   protected SpreadableBlock(AbstractBlock.Settings settings) {
/* 14 */     super(settings);
/*    */   }
/*    */   
/*    */   private static boolean canSurvive(BlockState state, WorldView world, BlockPos pos) {
/* 18 */     BlockPos blockPos = pos.up();
/* 19 */     BlockState blockState = world.getBlockState(blockPos);
/* 20 */     if (blockState.isOf(Blocks.SNOW) && ((Integer)blockState.get((Property)SnowBlock.LAYERS)).intValue() == 1)
/* 21 */       return true; 
/* 22 */     if (blockState.getFluidState().getLevel() == 8) {
/* 23 */       return false;
/*    */     }
/* 25 */     int i = ChunkLightProvider.getRealisticOpacity(state, blockState, Direction.UP, blockState.getOpacity());
/* 26 */     return (i < 15);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends SpreadableBlock> getCodec();
/*    */ 
/*    */   
/*    */   private static boolean canSpread(BlockState state, WorldView world, BlockPos pos) {
/* 34 */     BlockPos blockPos = pos.up();
/* 35 */     return (canSurvive(state, world, pos) && !world.getFluidState(blockPos).isIn(FluidTags.WATER));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 40 */     if (!canSurvive(state, (WorldView)world, pos)) {
/* 41 */       world.setBlockState(pos, Blocks.DIRT.getDefaultState()); return;
/*    */     } 
/* 43 */     if (world.getLightLevel(pos.up()) >= 9) {
/* 44 */       BlockState blockState = getDefaultState();
/*    */       
/* 46 */       for (int i = 0; i < 4; i++) {
/* 47 */         BlockPos blockPos = pos.add(random.nextInt(3) - 1, random.nextInt(5) - 3, random.nextInt(3) - 1);
/* 48 */         if (world.getBlockState(blockPos).isOf(Blocks.DIRT) && canSpread(blockState, (WorldView)world, blockPos))
/* 49 */           world.setBlockState(blockPos, (BlockState)blockState.with((Property)SNOWY, Boolean.valueOf(isSnow(world.getBlockState(blockPos.up()))))); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SpreadableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */