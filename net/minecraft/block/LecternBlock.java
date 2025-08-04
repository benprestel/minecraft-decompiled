/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.LecternBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LecternBlock
/*     */   extends BlockWithEntity
/*     */ {
/*     */   public static final MapCodec<LecternBlock> CODEC = createCodec(LecternBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   public static final BooleanProperty HAS_BOOK = Properties.HAS_BOOK;
/*     */   private static final VoxelShape BASE_SHAPE = VoxelShapes.union(Block.createColumnShape(16.0D, 0.0D, 2.0D), Block.createColumnShape(8.0D, 2.0D, 14.0D));
/*     */   private static final Map<Direction, VoxelShape> OUTLINE_SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.union(Block.createCuboidZShape(16.0D, 10.0D, 14.0D, 1.0D, 5.333333D), new VoxelShape[] { Block.createCuboidZShape(16.0D, 12.0D, 16.0D, 5.333333D, 9.666667D), Block.createCuboidZShape(16.0D, 14.0D, 18.0D, 9.666667D, 14.0D), BASE_SHAPE }));
/*     */   private static final int SCHEDULED_TICK_DELAY = 2;
/*     */   
/*     */   public MapCodec<LecternBlock> getCodec() {
/*  61 */     return CODEC;
/*     */   }
/*     */   
/*     */   public LecternBlock(AbstractBlock.Settings settings) {
/*  65 */     super(settings);
/*  66 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)HAS_BOOK, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/*  71 */     return BASE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  76 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  81 */     World world = ctx.getWorld();
/*  82 */     ItemStack itemStack = ctx.getStack();
/*  83 */     PlayerEntity playerEntity = ctx.getPlayer();
/*  84 */     boolean bl = false;
/*  85 */     if (!world.isClient && playerEntity != null && playerEntity.isCreativeLevelTwoOp()) {
/*  86 */       NbtComponent nbtComponent = (NbtComponent)itemStack.getOrDefault(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.DEFAULT);
/*  87 */       if (nbtComponent.contains("Book")) {
/*  88 */         bl = true;
/*     */       }
/*     */     } 
/*     */     
/*  92 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite())).with((Property)HAS_BOOK, Boolean.valueOf(bl));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  97 */     return BASE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 102 */     return OUTLINE_SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 107 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 112 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 117 */     builder.add(new Property[] { (Property)FACING, (Property)POWERED, (Property)HAS_BOOK });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 122 */     return (BlockEntity)new LecternBlockEntity(pos, state);
/*     */   }
/*     */   
/*     */   public static boolean putBookIfAbsent(@Nullable LivingEntity user, World world, BlockPos pos, BlockState state, ItemStack stack) {
/* 126 */     if (!((Boolean)state.get((Property)HAS_BOOK)).booleanValue()) {
/* 127 */       if (!world.isClient) {
/* 128 */         putBook(user, world, pos, state, stack);
/*     */       }
/*     */       
/* 131 */       return true;
/*     */     } 
/* 133 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void putBook(@Nullable LivingEntity user, World world, BlockPos pos, BlockState state, ItemStack stack) {
/* 138 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof LecternBlockEntity) { LecternBlockEntity lecternBlockEntity = (LecternBlockEntity)blockEntity;
/* 139 */       lecternBlockEntity.setBook(stack.splitUnlessCreative(1, user));
/* 140 */       setHasBook((Entity)user, world, pos, state, true);
/* 141 */       world.playSound(null, pos, SoundEvents.ITEM_BOOK_PUT, SoundCategory.BLOCKS, 1.0F, 1.0F); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void setHasBook(@Nullable Entity user, World world, BlockPos pos, BlockState state, boolean hasBook) {
/* 146 */     BlockState blockState = (BlockState)((BlockState)state.with((Property)POWERED, Boolean.valueOf(false))).with((Property)HAS_BOOK, Boolean.valueOf(hasBook));
/* 147 */     world.setBlockState(pos, blockState, 3);
/* 148 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(user, blockState));
/* 149 */     updateNeighborAlways(world, pos, state);
/*     */   }
/*     */   
/*     */   public static void setPowered(World world, BlockPos pos, BlockState state) {
/* 153 */     setPowered(world, pos, state, true);
/* 154 */     world.scheduleBlockTick(pos, state.getBlock(), 2);
/* 155 */     world.syncWorldEvent(1043, pos, 0);
/*     */   }
/*     */   
/*     */   private static void setPowered(World world, BlockPos pos, BlockState state, boolean powered) {
/* 159 */     world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(powered)), 3);
/* 160 */     updateNeighborAlways(world, pos, state);
/*     */   }
/*     */   
/*     */   private static void updateNeighborAlways(World world, BlockPos pos, BlockState state) {
/* 164 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, ((Direction)state.get((Property)FACING)).getOpposite(), Direction.UP);
/* 165 */     world.updateNeighborsAlways(pos.down(), state.getBlock(), wireOrientation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 170 */     setPowered((World)world, pos, state, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 175 */     if (((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 176 */       updateNeighborAlways((World)world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 182 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 187 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 192 */     return (direction == Direction.UP && ((Boolean)state.get((Property)POWERED)).booleanValue()) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 197 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 202 */     if (((Boolean)state.get((Property)HAS_BOOK)).booleanValue()) {
/* 203 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/* 204 */       if (blockEntity instanceof LecternBlockEntity) {
/* 205 */         return ((LecternBlockEntity)blockEntity).getComparatorOutput();
/*     */       }
/*     */     } 
/*     */     
/* 209 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 214 */     if (((Boolean)state.get((Property)HAS_BOOK)).booleanValue())
/* 215 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; 
/* 216 */     if (stack.isIn(ItemTags.LECTERN_BOOKS)) {
/* 217 */       return putBookIfAbsent((LivingEntity)player, world, pos, state, stack) ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.PASS;
/*     */     }
/* 219 */     return (ActionResult)((stack.isEmpty() && hand == Hand.MAIN_HAND) ? ActionResult.PASS : ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 225 */     if (((Boolean)state.get((Property)HAS_BOOK)).booleanValue()) {
/* 226 */       if (!world.isClient) {
/* 227 */         openScreen(world, pos, player);
/*     */       }
/*     */       
/* 230 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 232 */     return (ActionResult)ActionResult.CONSUME;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 239 */     return !((Boolean)state.get((Property)HAS_BOOK)).booleanValue() ? null : super.createScreenHandlerFactory(state, world, pos);
/*     */   }
/*     */   
/*     */   private void openScreen(World world, BlockPos pos, PlayerEntity player) {
/* 243 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 244 */     if (blockEntity instanceof LecternBlockEntity) {
/* 245 */       player.openHandledScreen((NamedScreenHandlerFactory)blockEntity);
/* 246 */       player.incrementStat(Stats.INTERACT_WITH_LECTERN);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 252 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LecternBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */