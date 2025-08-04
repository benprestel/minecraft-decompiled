/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class BuddingAmethystBlock
/*    */   extends AmethystBlock {
/*    */   public static final MapCodec<BuddingAmethystBlock> CODEC = createCodec(BuddingAmethystBlock::new);
/*    */   
/*    */   public MapCodec<BuddingAmethystBlock> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */   public static final int GROW_CHANCE = 5; private static final Direction[] DIRECTIONS = Direction.values();
/*    */   public BuddingAmethystBlock(AbstractBlock.Settings settings) {
/* 21 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 26 */     if (random.nextInt(5) != 0)
/* 27 */       return;  Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
/* 28 */     BlockPos blockPos = pos.offset(direction);
/* 29 */     BlockState blockState = world.getBlockState(blockPos);
/* 30 */     Block block = null;
/* 31 */     if (canGrowIn(blockState)) {
/* 32 */       block = Blocks.SMALL_AMETHYST_BUD;
/* 33 */     } else if (blockState.isOf(Blocks.SMALL_AMETHYST_BUD) && blockState.get((Property)AmethystClusterBlock.FACING) == direction) {
/* 34 */       block = Blocks.MEDIUM_AMETHYST_BUD;
/* 35 */     } else if (blockState.isOf(Blocks.MEDIUM_AMETHYST_BUD) && blockState.get((Property)AmethystClusterBlock.FACING) == direction) {
/* 36 */       block = Blocks.LARGE_AMETHYST_BUD;
/* 37 */     } else if (blockState.isOf(Blocks.LARGE_AMETHYST_BUD) && blockState.get((Property)AmethystClusterBlock.FACING) == direction) {
/* 38 */       block = Blocks.AMETHYST_CLUSTER;
/*    */     } 
/*    */     
/* 41 */     if (block != null) {
/*    */ 
/*    */       
/* 44 */       BlockState blockState2 = (BlockState)((BlockState)block.getDefaultState().with((Property)AmethystClusterBlock.FACING, (Comparable)direction)).with((Property)AmethystClusterBlock.WATERLOGGED, Boolean.valueOf((blockState.getFluidState().getFluid() == Fluids.WATER)));
/* 45 */       world.setBlockState(blockPos, blockState2);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean canGrowIn(BlockState state) {
/* 51 */     return (state.isAir() || (state.isOf(Blocks.WATER) && state.getFluidState().getLevel() == 8));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BuddingAmethystBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */