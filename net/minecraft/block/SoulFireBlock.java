/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class SoulFireBlock extends AbstractFireBlock {
/*    */   public static final MapCodec<SoulFireBlock> CODEC = createCodec(SoulFireBlock::new);
/*    */   
/*    */   public MapCodec<SoulFireBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SoulFireBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings, 2.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 34 */     return canPlaceAt(state, world, pos) ? getDefaultState() : Blocks.AIR.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 39 */     return isSoulBase(world.getBlockState(pos.down()));
/*    */   }
/*    */   
/*    */   public static boolean isSoulBase(BlockState state) {
/* 43 */     return state.isIn(BlockTags.SOUL_FIRE_BASE_BLOCKS);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isFlammable(BlockState state) {
/* 48 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SoulFireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */