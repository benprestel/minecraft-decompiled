/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.RotationPropertyHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class SignBlock extends AbstractSignBlock {
/* 22 */   public static final IntProperty ROTATION = Properties.ROTATION; public static final MapCodec<SignBlock> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)WoodType.CODEC.fieldOf("wood_type").forGetter(AbstractSignBlock::getWoodType), (App)createSettingsCodec()).apply((Applicative)instance, SignBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<SignBlock> getCodec() {
/* 29 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SignBlock(WoodType woodType, AbstractBlock.Settings settings) {
/* 33 */     super(woodType, settings.sounds(woodType.soundType()));
/* 34 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)ROTATION, Integer.valueOf(0))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 39 */     return world.getBlockState(pos.down()).isSolid();
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 44 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 45 */     return (BlockState)((BlockState)getDefaultState().with((Property)ROTATION, Integer.valueOf(RotationPropertyHelper.fromYaw(ctx.getPlayerYaw() + 180.0F)))).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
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
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 61 */     if (direction == Direction.DOWN && !canPlaceAt(state, world, pos))
/* 62 */       return Blocks.AIR.getDefaultState(); 
/* 63 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   public float getRotationDegrees(BlockState state) {
/* 68 */     return RotationPropertyHelper.toDegrees(((Integer)state.get((Property)ROTATION)).intValue());
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 73 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(rotation.rotate(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 78 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(mirror.mirror(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 83 */     builder.add(new Property[] { (Property)ROTATION, (Property)WATERLOGGED });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SignBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */