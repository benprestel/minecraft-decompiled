/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ 
/*    */ public class WeepingVinesPlantBlock extends AbstractPlantBlock {
/*    */   public static final MapCodec<WeepingVinesPlantBlock> CODEC = createCodec(WeepingVinesPlantBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*    */   
/*    */   public MapCodec<WeepingVinesPlantBlock> getCodec() {
/* 13 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WeepingVinesPlantBlock(AbstractBlock.Settings settings) {
/* 17 */     super(settings, Direction.DOWN, SHAPE, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected AbstractPlantStemBlock getStem() {
/* 22 */     return (AbstractPlantStemBlock)Blocks.WEEPING_VINES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WeepingVinesPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */