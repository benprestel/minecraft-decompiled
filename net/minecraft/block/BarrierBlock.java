/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BarrierBlock extends Block implements Waterloggable {
/*    */   public static final MapCodec<BarrierBlock> CODEC = createCodec(BarrierBlock::new);
/*    */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*    */   
/*    */   public MapCodec<BarrierBlock> getCodec() {
/* 29 */     return CODEC;
/*    */   }
/*    */   
/*    */   public BarrierBlock(AbstractBlock.Settings settings) {
/* 33 */     super(settings);
/* 34 */     setDefaultState((BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 39 */     return state.getFluidState().isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockRenderType getRenderType(BlockState state) {
/* 44 */     return BlockRenderType.INVISIBLE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/* 49 */     return 1.0F;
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
/* 63 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 64 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 67 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 72 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 78 */     return (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((ctx.getWorld().getFluidState(ctx.getBlockPos()).getFluid() == Fluids.WATER)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 83 */     builder.add(new Property[] { (Property)WATERLOGGED });
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack tryDrainFluid(@Nullable LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) {
/* 88 */     if (drainer instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)drainer; if (playerEntity.isCreative())
/* 89 */         return super.tryDrainFluid(drainer, world, pos, state);  }
/* 90 */      return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 95 */     if (filler instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)filler; if (playerEntity.isCreative())
/*    */       {
/* 97 */         return super.canFillWithFluid(filler, world, pos, state, fluid); }  }  return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BarrierBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */