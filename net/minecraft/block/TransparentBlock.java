/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class TransparentBlock
/*    */   extends TranslucentBlock {
/*    */   public TransparentBlock(AbstractBlock.Settings settings) {
/* 13 */     super(settings);
/*    */   }
/*    */   public static final MapCodec<TransparentBlock> CODEC = createCodec(TransparentBlock::new);
/*    */   
/*    */   protected MapCodec<? extends TransparentBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 23 */     return VoxelShapes.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/* 28 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 33 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TransparentBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */