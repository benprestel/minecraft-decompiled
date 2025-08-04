/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.block.entity.LidOpenable;
/*     */ import net.minecraft.block.enums.ChestType;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.passive.CatEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.inventory.DoubleInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.screen.GenericContainerScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stat;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ChestBlock extends AbstractChestBlock<ChestBlockEntity> implements Waterloggable {
/*     */   public static final MapCodec<ChestBlock> CODEC;
/*  57 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final EnumProperty<ChestType> CHEST_TYPE = Properties.CHEST_TYPE; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final int field_31057 = 1; private static final VoxelShape SINGLE_SHAPE = Block.createColumnShape(14.0D, 0.0D, 14.0D); private static final Map<Direction, VoxelShape> DOUBLE_SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(14.0D, 0.0D, 14.0D, 0.0D, 15.0D)); private static final DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<Inventory>> INVENTORY_RETRIEVER = new DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<Inventory>>()
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public Optional<Inventory> getFromBoth(ChestBlockEntity chestBlockEntity, ChestBlockEntity chestBlockEntity2)
/*     */       {
/*  68 */         return (Optional)Optional.of(new DoubleInventory((Inventory)chestBlockEntity, (Inventory)chestBlockEntity2));
/*     */       }
/*     */       
/*     */       public Optional<Inventory> getFrom(ChestBlockEntity chestBlockEntity) {
/*  72 */         return (Optional)Optional.of(chestBlockEntity);
/*     */       }
/*     */       
/*     */       public Optional<Inventory> getFallback() {
/*  76 */         return Optional.empty();
/*     */       }
/*     */     };
/*     */   
/*     */   private static final DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<NamedScreenHandlerFactory>> NAME_RETRIEVER = new DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<NamedScreenHandlerFactory>>() { public Optional<NamedScreenHandlerFactory> getFromBoth(ChestBlockEntity chestBlockEntity, ChestBlockEntity chestBlockEntity2) {
/*  81 */         DoubleInventory doubleInventory = new DoubleInventory((Inventory)chestBlockEntity, (Inventory)chestBlockEntity2);
/*  82 */         return Optional.of(new NamedScreenHandlerFactory(this, chestBlockEntity, chestBlockEntity2, (Inventory)doubleInventory)
/*     */             {
/*     */               @Nullable
/*     */               public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/*  86 */                 if (this.field_17358.checkUnlocked(playerEntity) && this.field_17359.checkUnlocked(playerEntity)) {
/*  87 */                   this.field_17358.generateLoot(playerInventory.player);
/*  88 */                   this.field_17359.generateLoot(playerInventory.player);
/*  89 */                   return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x6(i, playerInventory, this.field_17360);
/*     */                 } 
/*  91 */                 return null;
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public Text getDisplayName() {
/*  97 */                 if (this.field_17358.hasCustomName()) {
/*  98 */                   return this.field_17358.getDisplayName();
/*     */                 }
/* 100 */                 return (Text)(this.field_17359.hasCustomName() ? this.field_17359.getDisplayName() : Text.translatable("container.chestDouble"));
/*     */               }
/*     */             });
/*     */       }
/*     */ 
/*     */       
/*     */       public Optional<NamedScreenHandlerFactory> getFrom(ChestBlockEntity chestBlockEntity) {
/* 107 */         return (Optional)Optional.of(chestBlockEntity);
/*     */       }
/*     */       
/*     */       public Optional<NamedScreenHandlerFactory> getFallback() {
/* 111 */         return Optional.empty();
/*     */       } }
/*     */   ; static {
/*     */     CODEC = createCodec(settings -> new ChestBlock((), settings));
/*     */   }
/*     */   public MapCodec<? extends ChestBlock> getCodec() {
/* 117 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ChestBlock(Supplier<BlockEntityType<? extends ChestBlockEntity>> blockEntityTypeSupplier, AbstractBlock.Settings settings) {
/* 121 */     super(settings, blockEntityTypeSupplier);
/* 122 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)CHEST_TYPE, (Comparable)ChestType.SINGLE)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */   
/*     */   public static DoubleBlockProperties.Type getDoubleBlockType(BlockState state) {
/* 126 */     ChestType chestType = (ChestType)state.get((Property)CHEST_TYPE);
/* 127 */     if (chestType == ChestType.SINGLE) {
/* 128 */       return DoubleBlockProperties.Type.SINGLE;
/*     */     }
/* 130 */     return (chestType == ChestType.RIGHT) ? DoubleBlockProperties.Type.FIRST : DoubleBlockProperties.Type.SECOND;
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
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 145 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 146 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 149 */     if (neighborState.isOf(this) && direction.getAxis().isHorizontal()) {
/* 150 */       ChestType chestType = (ChestType)neighborState.get((Property)CHEST_TYPE);
/* 151 */       if (state.get((Property)CHEST_TYPE) == ChestType.SINGLE && chestType != ChestType.SINGLE)
/*     */       {
/* 153 */         if (state.get((Property)FACING) == neighborState.get((Property)FACING) && getFacing(neighborState) == direction.getOpposite())
/*     */         {
/* 155 */           return (BlockState)state.with((Property)CHEST_TYPE, (Comparable)chestType.getOpposite()); } 
/*     */       }
/* 157 */     } else if (getFacing(state) == direction) {
/* 158 */       return (BlockState)state.with((Property)CHEST_TYPE, (Comparable)ChestType.SINGLE);
/*     */     } 
/*     */     
/* 161 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 166 */     switch (null.field_10775[((ChestType)state.get((Property)CHEST_TYPE)).ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*     */       
/* 168 */       DOUBLE_SHAPES_BY_DIRECTION.get(getFacing(state));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Direction getFacing(BlockState state) {
/* 173 */     Direction direction = (Direction)state.get((Property)FACING);
/* 174 */     return (state.get((Property)CHEST_TYPE) == ChestType.LEFT) ? direction.rotateYClockwise() : direction.rotateYCounterclockwise();
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 179 */     ChestType chestType = ChestType.SINGLE;
/* 180 */     Direction direction = ctx.getHorizontalPlayerFacing().getOpposite();
/* 181 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 182 */     boolean bl = ctx.shouldCancelInteraction();
/* 183 */     Direction direction2 = ctx.getSide();
/* 184 */     if (direction2.getAxis().isHorizontal() && bl) {
/* 185 */       Direction direction3 = getNeighborChestDirection(ctx, direction2.getOpposite());
/* 186 */       if (direction3 != null && direction3.getAxis() != direction2.getAxis()) {
/* 187 */         direction = direction3;
/* 188 */         chestType = (direction.rotateYCounterclockwise() == direction2.getOpposite()) ? ChestType.RIGHT : ChestType.LEFT;
/*     */       } 
/*     */     } 
/*     */     
/* 192 */     if (chestType == ChestType.SINGLE && !bl) {
/* 193 */       if (direction == getNeighborChestDirection(ctx, direction.rotateYClockwise())) {
/* 194 */         chestType = ChestType.LEFT;
/* 195 */       } else if (direction == getNeighborChestDirection(ctx, direction.rotateYCounterclockwise())) {
/* 196 */         chestType = ChestType.RIGHT;
/*     */       } 
/*     */     }
/*     */     
/* 200 */     return (BlockState)((BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)direction)).with((Property)CHEST_TYPE, (Comparable)chestType)).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 205 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Direction getNeighborChestDirection(ItemPlacementContext ctx, Direction dir) {
/* 210 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().offset(dir));
/* 211 */     return (blockState.isOf(this) && blockState.get((Property)CHEST_TYPE) == ChestType.SINGLE) ? (Direction)blockState.get((Property)FACING) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 216 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 221 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 222 */       NamedScreenHandlerFactory namedScreenHandlerFactory = createScreenHandlerFactory(state, world, pos);
/* 223 */       if (namedScreenHandlerFactory != null) {
/* 224 */         player.openHandledScreen(namedScreenHandlerFactory);
/* 225 */         player.incrementStat(getOpenStat());
/* 226 */         PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true);
/*     */       }  }
/*     */ 
/*     */     
/* 230 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   protected Stat<Identifier> getOpenStat() {
/* 234 */     return Stats.CUSTOM.getOrCreateStat(Stats.OPEN_CHEST);
/*     */   }
/*     */   
/*     */   public BlockEntityType<? extends ChestBlockEntity> getExpectedEntityType() {
/* 238 */     return this.entityTypeRetriever.get();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Inventory getInventory(ChestBlock block, BlockState state, World world, BlockPos pos, boolean ignoreBlocked) {
/* 243 */     return ((Optional<Inventory>)block.getBlockEntitySource(state, world, pos, ignoreBlocked).<Optional<Inventory>>apply(INVENTORY_RETRIEVER)).orElse(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DoubleBlockProperties.PropertySource<? extends ChestBlockEntity> getBlockEntitySource(BlockState state, World world, BlockPos pos, boolean ignoreBlocked) {
/*     */     BiPredicate<WorldAccess, BlockPos> biPredicate;
/* 251 */     if (ignoreBlocked) {
/* 252 */       biPredicate = ((worldx, posx) -> false);
/*     */     } else {
/* 254 */       biPredicate = ChestBlock::isChestBlocked;
/*     */     } 
/*     */ 
/*     */     
/* 258 */     return DoubleBlockProperties.toPropertySource(this.entityTypeRetriever.get(), ChestBlock::getDoubleBlockType, ChestBlock::getFacing, (Property<Direction>)FACING, state, (WorldAccess)world, pos, biPredicate);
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
/*     */   @Nullable
/*     */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 272 */     return ((Optional<NamedScreenHandlerFactory>)getBlockEntitySource(state, world, pos, false).<Optional<NamedScreenHandlerFactory>>apply(NAME_RETRIEVER)).orElse(null);
/*     */   }
/*     */   
/*     */   public static DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Float2FloatFunction> getAnimationProgressRetriever(LidOpenable progress) {
/* 276 */     return new DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Float2FloatFunction>(progress) {
/*     */         public Float2FloatFunction getFromBoth(ChestBlockEntity chestBlockEntity, ChestBlockEntity chestBlockEntity2) {
/* 278 */           return tickProgress -> Math.max(chestBlockEntity.getAnimationProgress(tickProgress), chestBlockEntity2.getAnimationProgress(tickProgress));
/*     */         }
/*     */         
/*     */         public Float2FloatFunction getFrom(ChestBlockEntity chestBlockEntity) {
/* 282 */           Objects.requireNonNull(chestBlockEntity); return chestBlockEntity::getAnimationProgress;
/*     */         }
/*     */         
/*     */         public Float2FloatFunction getFallback() {
/* 286 */           Objects.requireNonNull(this.field_21782); return this.field_21782::getAnimationProgress;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 293 */     return (BlockEntity)new ChestBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 299 */     return world.isClient ? validateTicker(type, (BlockEntityType)getExpectedEntityType(), ChestBlockEntity::clientTick) : null;
/*     */   }
/*     */   
/*     */   public static boolean isChestBlocked(WorldAccess world, BlockPos pos) {
/* 303 */     return (hasBlockOnTop((BlockView)world, pos) || hasCatOnTop(world, pos));
/*     */   }
/*     */   
/*     */   private static boolean hasBlockOnTop(BlockView world, BlockPos pos) {
/* 307 */     BlockPos blockPos = pos.up();
/* 308 */     return world.getBlockState(blockPos).isSolidBlock(world, blockPos);
/*     */   }
/*     */   
/*     */   private static boolean hasCatOnTop(WorldAccess world, BlockPos pos) {
/* 312 */     List<CatEntity> list = world.getNonSpectatingEntities(CatEntity.class, new Box(pos.getX(), (pos.getY() + 1), pos.getZ(), (pos.getX() + 1), (pos.getY() + 2), (pos.getZ() + 1)));
/*     */ 
/*     */     
/* 315 */     if (!list.isEmpty()) {
/* 316 */       for (CatEntity catEntity : list) {
/* 317 */         if (catEntity.isInSittingPose()) {
/* 318 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 323 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 328 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 333 */     return ScreenHandler.calculateComparatorOutput(getInventory(this, state, world, pos, false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 338 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 343 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 348 */     builder.add(new Property[] { (Property)FACING, (Property)CHEST_TYPE, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 353 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 358 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 359 */     if (blockEntity instanceof ChestBlockEntity)
/* 360 */       ((ChestBlockEntity)blockEntity).onScheduledTick(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */