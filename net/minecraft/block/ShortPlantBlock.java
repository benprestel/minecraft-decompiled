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
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class ShortPlantBlock extends PlantBlock implements Fertilizable {
/*    */   public static final MapCodec<ShortPlantBlock> CODEC = createCodec(ShortPlantBlock::new);
/*    */   
/*    */   public MapCodec<ShortPlantBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 13.0D);
/*    */   public ShortPlantBlock(AbstractBlock.Settings settings) {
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
/* 32 */     return (getLargeVariant(state).getDefaultState().canPlaceAt(world, pos) && world.isAir(pos.up()));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 42 */     TallPlantBlock.placeAt((WorldAccess)world, getLargeVariant(state).getDefaultState(), pos, 2);
/*    */   }
/*    */   
/*    */   private static TallPlantBlock getLargeVariant(BlockState state) {
/* 46 */     return state.isOf(Blocks.FERN) ? (TallPlantBlock)Blocks.LARGE_FERN : (TallPlantBlock)Blocks.TALL_GRASS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ShortPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */