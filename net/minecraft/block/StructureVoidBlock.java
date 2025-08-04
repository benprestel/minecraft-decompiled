/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class StructureVoidBlock extends Block {
/*    */   public static final MapCodec<StructureVoidBlock> CODEC = createCodec(StructureVoidBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createCubeShape(6.0D);
/*    */   
/*    */   public MapCodec<StructureVoidBlock> getCodec() {
/* 14 */     return CODEC;
/*    */   }
/*    */   
/*    */   public StructureVoidBlock(AbstractBlock.Settings settings) {
/* 18 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockRenderType getRenderType(BlockState state) {
/* 23 */     return BlockRenderType.INVISIBLE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 28 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/* 33 */     return 1.0F;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StructureVoidBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */