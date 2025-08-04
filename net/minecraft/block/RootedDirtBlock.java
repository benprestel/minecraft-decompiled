/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class RootedDirtBlock extends Block implements Fertilizable {
/*    */   public static final MapCodec<RootedDirtBlock> CODEC = createCodec(RootedDirtBlock::new);
/*    */   
/*    */   public MapCodec<RootedDirtBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RootedDirtBlock(AbstractBlock.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 24 */     return world.getBlockState(pos.down()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 29 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 34 */     world.setBlockState(pos.down(), Blocks.HANGING_ROOTS.getDefaultState());
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPos getFertilizeParticlePos(BlockPos pos) {
/* 39 */     return pos.down();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RootedDirtBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */