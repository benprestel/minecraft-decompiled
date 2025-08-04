/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class CaveVinesHeadBlock extends AbstractPlantStemBlock implements CaveVines {
/*    */   public static final MapCodec<CaveVinesHeadBlock> CODEC = createCodec(CaveVinesHeadBlock::new);
/*    */   
/*    */   public MapCodec<CaveVinesHeadBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   private static final float GROW_CHANCE = 0.11F;
/*    */   public CaveVinesHeadBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings, Direction.DOWN, SHAPE, false, 0.1D);
/* 28 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0))).with((Property)BERRIES, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getGrowthLength(Random random) {
/* 33 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean chooseStemState(BlockState state) {
/* 38 */     return state.isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Block getPlant() {
/* 43 */     return Blocks.CAVE_VINES_PLANT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState copyState(BlockState from, BlockState to) {
/* 48 */     return (BlockState)to.with((Property)BERRIES, from.get((Property)BERRIES));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState age(BlockState state, Random random) {
/* 53 */     return (BlockState)super.age(state, random).with((Property)BERRIES, Boolean.valueOf((random.nextFloat() < 0.11F)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 58 */     return new ItemStack((ItemConvertible)Items.GLOW_BERRIES);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 63 */     return CaveVines.pickBerries((Entity)player, state, world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 68 */     super.appendProperties(builder);
/* 69 */     builder.add(new Property[] { (Property)BERRIES });
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 74 */     return !((Boolean)state.get((Property)BERRIES)).booleanValue();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 79 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 84 */     world.setBlockState(pos, (BlockState)state.with((Property)BERRIES, Boolean.valueOf(true)), 2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CaveVinesHeadBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */