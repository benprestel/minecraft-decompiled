/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class DeadCoralFanBlock extends AbstractCoralBlock {
/*    */   public static final MapCodec<DeadCoralFanBlock> CODEC = createCodec(DeadCoralFanBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 4.0D);
/*    */   
/*    */   public MapCodec<? extends DeadCoralFanBlock> getCodec() {
/* 14 */     return CODEC;
/*    */   }
/*    */   
/*    */   public DeadCoralFanBlock(AbstractBlock.Settings settings) {
/* 18 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 23 */     return SHAPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DeadCoralFanBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */