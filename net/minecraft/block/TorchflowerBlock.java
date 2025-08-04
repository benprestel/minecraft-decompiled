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
/*    */ public class TorchflowerBlock
/*    */   extends CropBlock {
/* 20 */   public static final MapCodec<TorchflowerBlock> CODEC = createCodec(TorchflowerBlock::new); public static final int field_42775 = 1; public static final IntProperty AGE = Properties.AGE_1; private static final VoxelShape[] SHAPES_BY_AGE; static { SHAPES_BY_AGE = Block.createShapeArray(1, age -> Block.createColumnShape(6.0D, 0.0D, (6 + age * 4))); }
/*    */   
/*    */   private static final int field_44479 = 1;
/*    */   
/*    */   public MapCodec<TorchflowerBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TorchflowerBlock(AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 34 */     builder.add(new Property[] { (Property)AGE });
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 39 */     return SHAPES_BY_AGE[getAge(state)];
/*    */   }
/*    */ 
/*    */   
/*    */   protected IntProperty getAgeProperty() {
/* 44 */     return AGE;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxAge() {
/* 49 */     return 2;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemConvertible getSeedsItem() {
/* 54 */     return (ItemConvertible)Items.TORCHFLOWER_SEEDS;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState withAge(int age) {
/* 59 */     return (age == 2) ? Blocks.TORCHFLOWER.getDefaultState() : super.withAge(age);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 64 */     if (random.nextInt(3) != 0) {
/* 65 */       super.randomTick(state, world, pos, random);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getGrowthAmount(World world) {
/* 71 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TorchflowerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */