/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.FlowableFluid;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FluidBlock extends Block implements FluidDrainable {
/*     */   private static final Codec<FlowableFluid> FLUID_CODEC;
/*     */   
/*  44 */   static { FLUID_CODEC = Registries.FLUID.getCodec().comapFlatMap(fluid -> { FlowableFluid flowableFluid = (FlowableFluid)fluid; return (Function)((fluid instanceof FlowableFluid) ? DataResult.success(flowableFluid) : DataResult.error(()));
/*     */         }fluid -> fluid);
/*     */     
/*  47 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)FLUID_CODEC.fieldOf("fluid").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, FluidBlock::new)); } public static final MapCodec<FluidBlock> CODEC; public static final IntProperty LEVEL = Properties.LEVEL_15; protected final FlowableFluid fluid; private final List<FluidState> statesByLevel; public static final VoxelShape COLLISION_SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D); public static final ImmutableList<Direction> FLOW_DIRECTIONS = ImmutableList.of(Direction.DOWN, Direction.SOUTH, Direction.NORTH, Direction.EAST, Direction.WEST);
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
/*     */   public MapCodec<FluidBlock> getCodec() {
/*  59 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FluidBlock(FlowableFluid fluid, AbstractBlock.Settings settings) {
/*  63 */     super(settings);
/*  64 */     this.fluid = fluid;
/*  65 */     this.statesByLevel = Lists.newArrayList();
/*  66 */     this.statesByLevel.add(fluid.getStill(false));
/*     */     
/*  68 */     for (int i = 1; i < 8; i++) {
/*  69 */       this.statesByLevel.add(fluid.getFlowing(8 - i, false));
/*     */     }
/*     */     
/*  72 */     this.statesByLevel.add(fluid.getFlowing(8, true));
/*  73 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LEVEL, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     if (context.isAbove(COLLISION_SHAPE, pos, true) && ((Integer)state.get((Property)LEVEL)).intValue() == 0 && context.canWalkOnFluid(world.getFluidState(pos.up()), state.getFluidState()))
/*  79 */       return COLLISION_SHAPE; 
/*  80 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  85 */     return state.getFluidState().hasRandomTicks();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  90 */     state.getFluidState().onRandomTick(world, pos, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  95 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 100 */     return !this.fluid.isIn(FluidTags.LAVA);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 105 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 106 */     return this.statesByLevel.get(Math.min(i, 8));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/* 111 */     return stateFrom.getFluidState().getFluid().matchesType((Fluid)this.fluid);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockRenderType getRenderType(BlockState state) {
/* 116 */     return BlockRenderType.INVISIBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/* 121 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 126 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 131 */     if (receiveNeighborFluids(world, pos, state)) {
/* 132 */       world.scheduleFluidTick(pos, state.getFluidState().getFluid(), this.fluid.getTickRate((WorldView)world));
/*     */     }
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
/* 147 */     if (state.getFluidState().isStill() || neighborState.getFluidState().isStill()) {
/* 148 */       tickView.scheduleFluidTick(pos, state.getFluidState().getFluid(), this.fluid.getTickRate(world));
/*     */     }
/*     */     
/* 151 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 156 */     if (receiveNeighborFluids(world, pos, state)) {
/* 157 */       world.scheduleFluidTick(pos, state.getFluidState().getFluid(), this.fluid.getTickRate((WorldView)world));
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean receiveNeighborFluids(World world, BlockPos pos, BlockState state) {
/* 162 */     if (this.fluid.isIn(FluidTags.LAVA)) {
/* 163 */       boolean bl = world.getBlockState(pos.down()).isOf(Blocks.SOUL_SOIL);
/*     */       
/* 165 */       for (UnmodifiableIterator<Direction> unmodifiableIterator = FLOW_DIRECTIONS.iterator(); unmodifiableIterator.hasNext(); ) { Direction direction = unmodifiableIterator.next();
/* 166 */         BlockPos blockPos = pos.offset(direction.getOpposite());
/* 167 */         if (world.getFluidState(blockPos).isIn(FluidTags.WATER)) {
/* 168 */           Block block = world.getFluidState(pos).isStill() ? Blocks.OBSIDIAN : Blocks.COBBLESTONE;
/* 169 */           world.setBlockState(pos, block.getDefaultState());
/* 170 */           playExtinguishSound((WorldAccess)world, pos);
/* 171 */           return false;
/*     */         } 
/*     */         
/* 174 */         if (bl && world.getBlockState(blockPos).isOf(Blocks.BLUE_ICE)) {
/* 175 */           world.setBlockState(pos, Blocks.BASALT.getDefaultState());
/* 176 */           playExtinguishSound((WorldAccess)world, pos);
/* 177 */           return false;
/*     */         }  }
/*     */     
/*     */     } 
/*     */     
/* 182 */     return true;
/*     */   }
/*     */   
/*     */   private void playExtinguishSound(WorldAccess world, BlockPos pos) {
/* 186 */     world.syncWorldEvent(1501, pos, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 191 */     builder.add(new Property[] { (Property)LEVEL });
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack tryDrainFluid(@Nullable LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) {
/* 196 */     if (((Integer)state.get((Property)LEVEL)).intValue() == 0) {
/* 197 */       world.setBlockState(pos, Blocks.AIR.getDefaultState(), 11);
/* 198 */       return new ItemStack((ItemConvertible)this.fluid.getBucketItem());
/*     */     } 
/* 200 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 206 */     return this.fluid.getBucketFillSound();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FluidBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */