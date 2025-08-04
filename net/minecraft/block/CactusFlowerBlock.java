/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class CactusFlowerBlock extends PlantBlock {
/*    */   public static final MapCodec<CactusFlowerBlock> CODEC = createCodec(CactusFlowerBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 12.0D);
/*    */   
/*    */   public MapCodec<? extends CactusFlowerBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   
/*    */   public CactusFlowerBlock(AbstractBlock.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 24 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 29 */     BlockState blockState = world.getBlockState(pos);
/* 30 */     return (blockState.isOf(Blocks.CACTUS) || blockState.isOf(Blocks.FARMLAND) || blockState.isSideSolid(world, pos, Direction.UP, SideShapeType.CENTER));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CactusFlowerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */