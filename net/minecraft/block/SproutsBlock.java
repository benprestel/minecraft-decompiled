/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class SproutsBlock extends PlantBlock {
/*    */   public static final MapCodec<SproutsBlock> CODEC = createCodec(SproutsBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 3.0D);
/*    */   
/*    */   public MapCodec<SproutsBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SproutsBlock(AbstractBlock.Settings settings) {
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
/* 29 */     return (floor.isIn(BlockTags.NYLIUM) || floor.isOf(Blocks.SOUL_SOIL) || super.canPlantOnTop(floor, world, pos));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SproutsBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */