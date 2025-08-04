/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ 
/*    */ public class TwistingVinesBlock extends AbstractPlantStemBlock {
/*    */   public static final MapCodec<TwistingVinesBlock> CODEC = createCodec(TwistingVinesBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(8.0D, 0.0D, 15.0D);
/*    */   
/*    */   public MapCodec<TwistingVinesBlock> getCodec() {
/* 14 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TwistingVinesBlock(AbstractBlock.Settings settings) {
/* 18 */     super(settings, Direction.UP, SHAPE, false, 0.1D);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getGrowthLength(Random random) {
/* 23 */     return VineLogic.getGrowthLength(random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Block getPlant() {
/* 28 */     return Blocks.TWISTING_VINES_PLANT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean chooseStemState(BlockState state) {
/* 33 */     return VineLogic.isValidForWeepingStem(state);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TwistingVinesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */