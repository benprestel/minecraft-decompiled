/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.sound.AmbientDesertBlockSounds;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DryVegetationBlock extends PlantBlock {
/*    */   public static final MapCodec<DryVegetationBlock> CODEC = createCodec(DryVegetationBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 13.0D);
/*    */   
/*    */   public MapCodec<? extends DryVegetationBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   
/*    */   public DryVegetationBlock(AbstractBlock.Settings settings) {
/* 22 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 27 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 32 */     return floor.isIn(BlockTags.DRY_VEGETATION_MAY_PLACE_ON);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 37 */     AmbientDesertBlockSounds.tryPlayDeadBushSounds(world, pos, random);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DryVegetationBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */