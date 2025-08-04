/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.AmbientDesertBlockSounds;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class TallDryGrassBlock extends DryVegetationBlock implements Fertilizable {
/*    */   public static final MapCodec<TallDryGrassBlock> CODEC = createCodec(TallDryGrassBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*    */   
/*    */   public MapCodec<TallDryGrassBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TallDryGrassBlock(AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 28 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 33 */     AmbientDesertBlockSounds.tryPlayDryGrassSounds(world, pos, random);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 38 */     return Fertilizable.canSpread(world, pos, Blocks.SHORT_DRY_GRASS.getDefaultState());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 43 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 49 */     Fertilizable.findPosToSpreadTo((World)world, pos, Blocks.SHORT_DRY_GRASS.getDefaultState()).ifPresent(posx -> serverWorld.setBlockState(posx, Blocks.SHORT_DRY_GRASS.getDefaultState()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TallDryGrassBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */