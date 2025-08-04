/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class BeetrootsBlock
/*    */   extends CropBlock {
/* 20 */   public static final MapCodec<BeetrootsBlock> CODEC = createCodec(BeetrootsBlock::new); public static final int BEETROOTS_MAX_AGE = 3; public static final IntProperty AGE = Properties.AGE_3; static { SHAPES_BY_AGE = Block.createShapeArray(3, age -> Block.createColumnShape(16.0D, 0.0D, (2 + age * 2))); }
/*    */   
/*    */   private static final VoxelShape[] SHAPES_BY_AGE;
/*    */   public MapCodec<BeetrootsBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   
/*    */   public BeetrootsBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected IntProperty getAgeProperty() {
/* 33 */     return AGE;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxAge() {
/* 38 */     return 3;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemConvertible getSeedsItem() {
/* 43 */     return (ItemConvertible)Items.BEETROOT_SEEDS;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 48 */     if (random.nextInt(3) != 0) {
/* 49 */       super.randomTick(state, world, pos, random);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getGrowthAmount(World world) {
/* 55 */     return super.getGrowthAmount(world) / 3;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 60 */     builder.add(new Property[] { (Property)AGE });
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 65 */     return SHAPES_BY_AGE[getAge(state)];
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BeetrootsBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */