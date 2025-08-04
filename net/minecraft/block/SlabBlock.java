/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.SlabType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SlabBlock extends Block implements Waterloggable {
/*     */   public static final MapCodec<SlabBlock> CODEC = createCodec(SlabBlock::new);
/*     */   public static final EnumProperty<SlabType> TYPE = Properties.SLAB_TYPE;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape BOTTOM_SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D);
/*     */   private static final VoxelShape TOP_SHAPE = Block.createColumnShape(16.0D, 8.0D, 16.0D);
/*     */   
/*     */   public MapCodec<? extends SlabBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SlabBlock(AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*  42 */     setDefaultState((BlockState)((BlockState)getDefaultState().with((Property)TYPE, (Comparable)SlabType.BOTTOM)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  47 */     return (state.get((Property)TYPE) != SlabType.DOUBLE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  52 */     builder.add(new Property[] { (Property)TYPE, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  57 */     switch (null.field_11504[((SlabType)state.get((Property)TYPE)).ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*     */ 
/*     */       
/*  60 */       VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  67 */     BlockPos blockPos = ctx.getBlockPos();
/*  68 */     BlockState blockState = ctx.getWorld().getBlockState(blockPos);
/*  69 */     if (blockState.isOf(this)) {
/*  70 */       return (BlockState)((BlockState)blockState.with((Property)TYPE, (Comparable)SlabType.DOUBLE)).with((Property)WATERLOGGED, Boolean.valueOf(false));
/*     */     }
/*  72 */     FluidState fluidState = ctx.getWorld().getFluidState(blockPos);
/*  73 */     BlockState blockState2 = (BlockState)((BlockState)getDefaultState().with((Property)TYPE, (Comparable)SlabType.BOTTOM)).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*  74 */     Direction direction = ctx.getSide();
/*  75 */     if (direction == Direction.DOWN || (direction != Direction.UP && (ctx.getHitPos()).y - blockPos.getY() > 0.5D))
/*     */     {
/*  77 */       return (BlockState)blockState2.with((Property)TYPE, (Comparable)SlabType.TOP);
/*     */     }
/*     */     return blockState2;
/*     */   }
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/*  83 */     ItemStack itemStack = context.getStack();
/*  84 */     SlabType slabType = (SlabType)state.get((Property)TYPE);
/*  85 */     if (slabType == SlabType.DOUBLE || !itemStack.isOf(asItem()))
/*  86 */       return false; 
/*  87 */     if (context.canReplaceExisting()) {
/*  88 */       boolean bl = ((context.getHitPos()).y - context.getBlockPos().getY() > 0.5D);
/*  89 */       Direction direction = context.getSide();
/*  90 */       if (slabType == SlabType.BOTTOM)
/*  91 */         return (direction == Direction.UP || (bl && direction.getAxis().isHorizontal())); 
/*  92 */       return (direction == Direction.DOWN || (!bl && direction.getAxis().isHorizontal()));
/*     */     } 
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 100 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 105 */     return (state.get((Property)TYPE) != SlabType.DOUBLE) ? super.tryFillWithFluid(world, pos, state, fluidState) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 110 */     return (state.get((Property)TYPE) != SlabType.DOUBLE) ? super.canFillWithFluid(filler, world, pos, state, fluid) : false;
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
/* 124 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 125 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 128 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 133 */     switch (null.field_11503[type.ordinal()]) {
/*     */       case 1:
/* 135 */         return false;
/*     */       case 2:
/* 137 */         return state.getFluidState().isIn(FluidTags.WATER);
/*     */       case 3:
/* 139 */         return false;
/*     */     } 
/* 141 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SlabBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */