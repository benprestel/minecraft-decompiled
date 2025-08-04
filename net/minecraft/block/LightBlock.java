/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BlockStateComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class LightBlock
/*     */   extends Block implements Waterloggable {
/*  33 */   public static final MapCodec<LightBlock> CODEC = createCodec(LightBlock::new); public static final int field_33722 = 15; public static final IntProperty LEVEL_15 = Properties.LEVEL_15; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; static { STATE_TO_LUMINANCE = (state -> ((Integer)state.get((Property)LEVEL_15)).intValue()); }
/*     */   
/*     */   public static final ToIntFunction<BlockState> STATE_TO_LUMINANCE;
/*     */   public MapCodec<LightBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   
/*     */   public LightBlock(AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*  42 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LEVEL_15, Integer.valueOf(15))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  47 */     builder.add(new Property[] { (Property)LEVEL_15, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  52 */     if (!world.isClient && player.isCreativeLevelTwoOp()) {
/*  53 */       world.setBlockState(pos, (BlockState)state.cycle((Property)LEVEL_15), 2);
/*  54 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */     } 
/*  56 */     return (ActionResult)ActionResult.CONSUME;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  62 */     return context.isHolding(Items.LIGHT) ? VoxelShapes.fullCube() : VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  67 */     return state.getFluidState().isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockRenderType getRenderType(BlockState state) {
/*  72 */     return BlockRenderType.INVISIBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/*  77 */     return 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  91 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  92 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  95 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 100 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 105 */     return addNbtForLevel(super.getPickStack(world, pos, state, includeData), ((Integer)state.get((Property)LEVEL_15)).intValue());
/*     */   }
/*     */   
/*     */   public static ItemStack addNbtForLevel(ItemStack stack, int level) {
/* 109 */     stack.set(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)LEVEL_15, Integer.valueOf(level)));
/* 110 */     return stack;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LightBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */