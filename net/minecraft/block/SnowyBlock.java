/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class SnowyBlock extends Block {
/*    */   public static final MapCodec<SnowyBlock> CODEC = createCodec(SnowyBlock::new);
/*    */   
/*    */   protected MapCodec<? extends SnowyBlock> getCodec() {
/* 21 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty SNOWY = Properties.SNOWY;
/*    */   public SnowyBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/* 26 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)SNOWY, Boolean.valueOf(false)));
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
/* 40 */     if (direction == Direction.UP)
/* 41 */       return (BlockState)state.with((Property)SNOWY, Boolean.valueOf(isSnow(neighborState))); 
/* 42 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 47 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().up());
/* 48 */     return (BlockState)getDefaultState().with((Property)SNOWY, Boolean.valueOf(isSnow(blockState)));
/*    */   }
/*    */   
/*    */   protected static boolean isSnow(BlockState state) {
/* 52 */     return state.isIn(BlockTags.SNOW);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 57 */     builder.add(new Property[] { (Property)SNOWY });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SnowyBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */