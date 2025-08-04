/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public class WallPiglinHeadBlock extends WallSkullBlock {
/*    */   public static final MapCodec<WallPiglinHeadBlock> CODEC = createCodec(WallPiglinHeadBlock::new);
/*    */   
/*    */   public MapCodec<WallPiglinHeadBlock> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */   private static final Map<Direction, VoxelShape> SHAPES = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(10.0D, 8.0D, 8.0D, 16.0D));
/*    */   public WallPiglinHeadBlock(AbstractBlock.Settings settings) {
/* 21 */     super(SkullBlock.Type.PIGLIN, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 26 */     return SHAPES.get(state.get((Property)FACING));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallPiglinHeadBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */