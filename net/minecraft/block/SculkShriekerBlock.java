/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.SculkShriekerBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SculkShriekerBlock extends BlockWithEntity implements Waterloggable {
/*     */   public static final MapCodec<SculkShriekerBlock> CODEC = createCodec(SculkShriekerBlock::new);
/*     */   public static final BooleanProperty SHRIEKING = Properties.SHRIEKING;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   
/*     */   public MapCodec<SculkShriekerBlock> getCodec() {
/*  40 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty CAN_SUMMON = Properties.CAN_SUMMON; private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D); public static final double TOP = SHAPE.getMax(Direction.Axis.Y);
/*     */   public SculkShriekerBlock(AbstractBlock.Settings settings) {
/*  44 */     super(settings);
/*  45 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)SHRIEKING, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)CAN_SUMMON, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  50 */     builder.add(new Property[] { (Property)SHRIEKING });
/*  51 */     builder.add(new Property[] { (Property)WATERLOGGED });
/*  52 */     builder.add(new Property[] { (Property)CAN_SUMMON });
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/*  57 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  58 */       ServerPlayerEntity serverPlayerEntity = SculkShriekerBlockEntity.findResponsiblePlayerFromEntity(entity);
/*  59 */       if (serverPlayerEntity != null) {
/*  60 */         serverWorld.getBlockEntity(pos, BlockEntityType.SCULK_SHRIEKER).ifPresent(blockEntity -> blockEntity.shriek(serverWorld, serverPlayerEntity));
/*     */       } }
/*     */ 
/*     */     
/*  64 */     super.onSteppedOn(world, pos, state, entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  69 */     if (((Boolean)state.get((Property)SHRIEKING)).booleanValue()) {
/*  70 */       world.setBlockState(pos, (BlockState)state.with((Property)SHRIEKING, Boolean.valueOf(false)), 3);
/*  71 */       world.getBlockEntity(pos, BlockEntityType.SCULK_SHRIEKER).ifPresent(blockEntity -> blockEntity.warn(serverWorld));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  77 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/*  82 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  87 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  93 */     return (BlockEntity)new SculkShriekerBlockEntity(pos, state);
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
/* 107 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 108 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 111 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 117 */     return (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((ctx.getWorld().getFluidState(ctx.getBlockPos()).getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 122 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 127 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 128 */     if (dropExperience) {
/* 129 */       dropExperienceWhenMined(world, pos, tool, (IntProvider)ConstantIntProvider.create(5));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 136 */     if (!world.isClient)
/*     */     {
/*     */ 
/*     */       
/* 140 */       return BlockWithEntity.validateTicker(type, BlockEntityType.SCULK_SHRIEKER, (worldx, pos, statex, blockEntity) -> Vibrations.Ticker.tick(worldx, blockEntity.getVibrationListenerData(), blockEntity.getVibrationCallback()));
/*     */     }
/* 142 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkShriekerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */