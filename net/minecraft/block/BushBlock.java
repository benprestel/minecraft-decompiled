/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class BushBlock extends PlantBlock implements Fertilizable {
/*    */   public static final MapCodec<BushBlock> CODEC = createCodec(BushBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 13.0D);
/*    */   
/*    */   public MapCodec<BushBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   
/*    */   public BushBlock(AbstractBlock.Settings settings) {
/* 22 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 27 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 32 */     return Fertilizable.canSpread(world, pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 42 */     Fertilizable.findPosToSpreadTo((World)world, pos, state).ifPresent(pos -> serverWorld.setBlockState(pos, getDefaultState()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BushBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */