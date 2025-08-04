/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.EnderChestBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.inventory.EnderChestInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.screen.GenericContainerScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EnderChestBlock extends AbstractChestBlock<EnderChestBlockEntity> implements Waterloggable {
/*     */   public static final MapCodec<EnderChestBlock> CODEC = createCodec(EnderChestBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 14.0D);
/*     */   private static final Text CONTAINER_NAME = (Text)Text.translatable("container.enderchest");
/*     */   
/*     */   public MapCodec<EnderChestBlock> getCodec() {
/*  49 */     return CODEC;
/*     */   }
/*     */   
/*     */   public EnderChestBlock(AbstractBlock.Settings settings) {
/*  53 */     super(settings, () -> BlockEntityType.ENDER_CHEST);
/*  54 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DoubleBlockProperties.PropertySource<? extends ChestBlockEntity> getBlockEntitySource(BlockState state, World world, BlockPos pos, boolean ignoreBlocked) {
/*  61 */     return DoubleBlockProperties.PropertyRetriever::getFallback;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  66 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  71 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  72 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite())).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*     */     EnderChestBlockEntity enderChestBlockEntity;
/*  77 */     EnderChestInventory enderChestInventory = player.getEnderChestInventory();
/*  78 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (enderChestInventory != null && blockEntity instanceof EnderChestBlockEntity) { enderChestBlockEntity = (EnderChestBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  97 */       return (ActionResult)ActionResult.SUCCESS; }
/*     */      BlockPos blockPos = pos.up(); if (world.getBlockState(blockPos).isSolidBlock((BlockView)world, blockPos))
/*     */       return (ActionResult)ActionResult.SUCCESS;  if (world instanceof ServerWorld) {
/*     */       ServerWorld serverWorld = (ServerWorld)world; enderChestInventory.setActiveBlockEntity(enderChestBlockEntity); player.openHandledScreen((NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, playerInventory, player) -> GenericContainerScreenHandler.createGeneric9x3(syncId, playerInventory, (Inventory)enderChestInventory), CONTAINER_NAME)); player.incrementStat(Stats.OPEN_ENDERCHEST);
/*     */       PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true);
/*     */     } 
/* 103 */     return (ActionResult)ActionResult.SUCCESS; } public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { return (BlockEntity)new EnderChestBlockEntity(pos, state); }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 109 */     return world.isClient ? validateTicker(type, BlockEntityType.ENDER_CHEST, EnderChestBlockEntity::clientTick) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 114 */     for (int i = 0; i < 3; i++) {
/* 115 */       int j = random.nextInt(2) * 2 - 1;
/* 116 */       int k = random.nextInt(2) * 2 - 1;
/* 117 */       double d = pos.getX() + 0.5D + 0.25D * j;
/* 118 */       double e = (pos.getY() + random.nextFloat());
/* 119 */       double f = pos.getZ() + 0.5D + 0.25D * k;
/* 120 */       double g = (random.nextFloat() * j);
/* 121 */       double h = (random.nextFloat() - 0.5D) * 0.125D;
/* 122 */       double l = (random.nextFloat() * k);
/* 123 */       world.addParticleClient((ParticleEffect)ParticleTypes.PORTAL, d, e, f, g, h, l);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 129 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 134 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 139 */     builder.add(new Property[] { (Property)FACING, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 144 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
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
/* 158 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 159 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 162 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 167 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 172 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 173 */     if (blockEntity instanceof EnderChestBlockEntity)
/* 174 */       ((EnderChestBlockEntity)blockEntity).onScheduledTick(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EnderChestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */