/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class PotatoesBlock extends CropBlock {
/* 12 */   public static final MapCodec<PotatoesBlock> CODEC = createCodec(PotatoesBlock::new); static { SHAPES_BY_AGE = Block.createShapeArray(7, age -> Block.createColumnShape(16.0D, 0.0D, (2 + age))); }
/*    */   
/*    */   private static final VoxelShape[] SHAPES_BY_AGE;
/*    */   public MapCodec<PotatoesBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public PotatoesBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemConvertible getSeedsItem() {
/* 25 */     return (ItemConvertible)Items.POTATO;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 30 */     return SHAPES_BY_AGE[getAge(state)];
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PotatoesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */