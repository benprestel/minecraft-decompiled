/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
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
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class NetherWartBlock extends PlantBlock {
/* 20 */   public static final MapCodec<NetherWartBlock> CODEC = createCodec(NetherWartBlock::new); public static final int MAX_AGE = 3; public static final IntProperty AGE = Properties.AGE_3; static { SHAPES_BY_AGE = Block.createShapeArray(3, age -> Block.createColumnShape(16.0D, 0.0D, (5 + age * 3))); }
/*    */   
/*    */   private static final VoxelShape[] SHAPES_BY_AGE;
/*    */   public MapCodec<NetherWartBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   
/*    */   public NetherWartBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/* 29 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 34 */     return SHAPES_BY_AGE[((Integer)state.get((Property)AGE)).intValue()];
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 39 */     return floor.isOf(Blocks.SOUL_SAND);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasRandomTicks(BlockState state) {
/* 44 */     return (((Integer)state.get((Property)AGE)).intValue() < 3);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 49 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/* 50 */     if (i < 3 && random.nextInt(10) == 0) {
/* 51 */       state = (BlockState)state.with((Property)AGE, Integer.valueOf(i + 1));
/* 52 */       world.setBlockState(pos, state, 2);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 58 */     return new ItemStack((ItemConvertible)Items.NETHER_WART);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 63 */     builder.add(new Property[] { (Property)AGE });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\NetherWartBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */