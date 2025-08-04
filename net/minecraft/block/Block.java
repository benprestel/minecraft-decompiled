/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import com.google.common.cache.CacheLoader;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import net.fabricmc.fabric.api.block.v1.FabricBlock;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.mob.PiglinBrain;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.BlockItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.IdList;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class Block
/*     */   extends AbstractBlock
/*     */   implements ItemConvertible, FabricBlock
/*     */ {
/*     */   public static final MapCodec<Block> CODEC = createCodec(Block::new);
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final RegistryEntry.Reference<Block> registryEntry;
/*     */   public static final IdList<BlockState> STATE_IDS = new IdList();
/*     */   
/*     */   private static final LoadingCache<VoxelShape, Boolean> FULL_CUBE_SHAPE_CACHE = CacheBuilder.newBuilder().maximumSize(512L).weakKeys().build(new CacheLoader<VoxelShape, Boolean>()
/*     */       {
/*     */         public Boolean load(VoxelShape voxelShape) {
/* 104 */           return Boolean.valueOf(!VoxelShapes.matchesAnywhere(VoxelShapes.fullCube(), voxelShape, BooleanBiFunction.NOT_SAME));
/*     */         }
/*     */       });
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NOTIFY_NEIGHBORS = 1;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NOTIFY_LISTENERS = 2;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int NO_REDRAW = 4;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int REDRAW_ON_MAIN_THREAD = 8;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int FORCE_STATE = 16;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int SKIP_DROPS = 32;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int MOVED = 64;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int SKIP_REDSTONE_WIRE_STATE_REPLACEMENT = 128;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int SKIP_BLOCK_ENTITY_REPLACED_CALLBACK = 256;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int SKIP_BLOCK_ADDED_CALLBACK = 512;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int SKIP_REDRAW_AND_BLOCK_ENTITY_REPLACED_CALLBACK = 260;
/*     */ 
/*     */   
/*     */   public static final int NOTIFY_ALL = 3;
/*     */ 
/*     */   
/*     */   public static final int NOTIFY_ALL_AND_REDRAW = 11;
/*     */ 
/*     */   
/*     */   public static final int FORCE_STATE_AND_SKIP_CALLBACKS_AND_DROPS = 816;
/*     */ 
/*     */   
/*     */   public static final float field_31023 = -1.0F;
/*     */ 
/*     */   
/*     */   public static final float field_31024 = 0.0F;
/*     */ 
/*     */   
/*     */   public static final int field_31025 = 512;
/*     */ 
/*     */   
/*     */   protected final StateManager<Block, BlockState> stateManager;
/*     */ 
/*     */   
/*     */   private BlockState defaultState;
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Item cachedItem;
/*     */ 
/*     */   
/*     */   private static final int FACE_CULL_MAP_SIZE = 256;
/*     */ 
/*     */   
/*     */   private static final ThreadLocal<Object2ByteLinkedOpenHashMap<VoxelShapePair>> FACE_CULL_MAP;
/*     */ 
/*     */ 
/*     */   
/*     */   protected MapCodec<? extends Block> getCodec() {
/* 190 */     return CODEC;
/*     */   }
/*     */   
/*     */   public static int getRawIdFromState(@Nullable BlockState state) {
/* 194 */     if (state == null) {
/* 195 */       return 0;
/*     */     }
/* 197 */     int i = STATE_IDS.getRawId(state);
/* 198 */     return (i == -1) ? 0 : i;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockState getStateFromRawId(int stateId) {
/* 203 */     BlockState blockState = (BlockState)STATE_IDS.get(stateId);
/* 204 */     return (blockState == null) ? Blocks.AIR.getDefaultState() : blockState;
/*     */   }
/*     */   
/*     */   public static Block getBlockFromItem(@Nullable Item item) {
/* 208 */     return (item instanceof BlockItem) ? ((BlockItem)item).getBlock() : Blocks.AIR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BlockState pushEntitiesUpBeforeBlockChange(BlockState from, BlockState to, WorldAccess world, BlockPos pos) {
/* 219 */     VoxelShape voxelShape = VoxelShapes.combine(from.getCollisionShape((BlockView)world, pos), to.getCollisionShape((BlockView)world, pos), BooleanBiFunction.ONLY_SECOND).offset((Vec3i)pos);
/* 220 */     if (voxelShape.isEmpty()) {
/* 221 */       return to;
/*     */     }
/* 223 */     List<Entity> list = world.getOtherEntities(null, voxelShape.getBoundingBox()); for (Entity entity : list) {
/* 224 */       double d = VoxelShapes.calculateMaxOffset(Direction.Axis.Y, entity.getBoundingBox().offset(0.0D, 1.0D, 0.0D), List.of(voxelShape), -1.0D);
/* 225 */       entity.requestTeleportOffset(0.0D, 1.0D + d, 0.0D);
/*     */     } 
/*     */     
/* 228 */     return to;
/*     */   }
/*     */ 
/*     */   
/*     */   public static VoxelShape createCuboidShape(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
/* 233 */     return VoxelShapes.cuboid(minX / 16.0D, minY / 16.0D, minZ / 16.0D, maxX / 16.0D, maxY / 16.0D, maxZ / 16.0D);
/*     */   }
/*     */   
/*     */   public static VoxelShape[] createShapeArray(int size, IntFunction<VoxelShape> indexToShape) {
/* 237 */     return (VoxelShape[])IntStream.rangeClosed(0, size).<VoxelShape>mapToObj(indexToShape).toArray(i -> new VoxelShape[i]);
/*     */   }
/*     */   
/*     */   public static VoxelShape createCubeShape(double size) {
/* 241 */     return createCuboidShape(size, size, size);
/*     */   }
/*     */   
/*     */   public static VoxelShape createCuboidShape(double sizeX, double sizeY, double sizeZ) {
/* 245 */     double d = sizeY / 2.0D;
/* 246 */     return createColumnShape(sizeX, sizeZ, 8.0D - d, 8.0D + d);
/*     */   }
/*     */   
/*     */   public static VoxelShape createColumnShape(double sizeXz, double minY, double maxY) {
/* 250 */     return createColumnShape(sizeXz, sizeXz, minY, maxY);
/*     */   }
/*     */   
/*     */   public static VoxelShape createColumnShape(double sizeX, double sizeZ, double minY, double maxY) {
/* 254 */     double d = sizeX / 2.0D;
/* 255 */     double e = sizeZ / 2.0D;
/* 256 */     return createCuboidShape(8.0D - d, minY, 8.0D - e, 8.0D + d, maxY, 8.0D + e);
/*     */   }
/*     */   
/*     */   public static VoxelShape createCuboidZShape(double sizeXy, double minZ, double maxZ) {
/* 260 */     return createCuboidZShape(sizeXy, sizeXy, minZ, maxZ);
/*     */   }
/*     */   
/*     */   public static VoxelShape createCuboidZShape(double sizeX, double sizeY, double minZ, double maxZ) {
/* 264 */     double d = sizeY / 2.0D;
/* 265 */     return createCuboidZShape(sizeX, 8.0D - d, 8.0D + d, minZ, maxZ);
/*     */   }
/*     */   
/*     */   public static VoxelShape createCuboidZShape(double sizeX, double minY, double maxY, double minZ, double maxZ) {
/* 269 */     double d = sizeX / 2.0D;
/* 270 */     return createCuboidShape(8.0D - d, minY, minZ, 8.0D + d, maxY, maxZ);
/*     */   }
/*     */   
/*     */   public static BlockState postProcessState(BlockState state, WorldAccess world, BlockPos pos) {
/* 274 */     BlockState blockState = state;
/* 275 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 277 */     for (Direction direction : DIRECTIONS) {
/* 278 */       mutable.set((Vec3i)pos, direction);
/* 279 */       blockState = blockState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, pos, direction, (BlockPos)mutable, world.getBlockState((BlockPos)mutable), world.getRandom());
/*     */     } 
/*     */     
/* 282 */     return blockState;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void replace(BlockState state, BlockState newState, WorldAccess world, BlockPos pos, int flags) {
/* 300 */     replace(state, newState, world, pos, flags, 512);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void replace(BlockState state, BlockState newState, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 319 */     if (newState != state) {
/* 320 */       if (newState.isAir()) {
/* 321 */         if (!world.isClient()) {
/* 322 */           world.breakBlock(pos, ((flags & 0x20) == 0), null, maxUpdateDepth);
/*     */         }
/*     */       } else {
/* 325 */         world.setBlockState(pos, newState, flags & 0xFFFFFFDF, maxUpdateDepth);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public Block(AbstractBlock.Settings settings) {
/* 331 */     super(settings); this.registryEntry = Registries.BLOCK.createEntry(this);
/* 332 */     StateManager.Builder<Block, BlockState> builder = new StateManager.Builder(this);
/* 333 */     appendProperties(builder);
/* 334 */     this.stateManager = builder.build(Block::getDefaultState, BlockState::new);
/* 335 */     setDefaultState((BlockState)this.stateManager.getDefaultState());
/* 336 */     if (SharedConstants.isDevelopment) {
/* 337 */       String string = getClass().getSimpleName();
/* 338 */       if (!string.endsWith("Block")) {
/* 339 */         LOGGER.error("Block classes should end with Block and {} doesn't.", string);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean cannotConnect(BlockState state) {
/* 345 */     return (state.getBlock() instanceof LeavesBlock || state
/* 346 */       .isOf(Blocks.BARRIER) || state
/* 347 */       .isOf(Blocks.CARVED_PUMPKIN) || state
/* 348 */       .isOf(Blocks.JACK_O_LANTERN) || state
/* 349 */       .isOf(Blocks.MELON) || state
/* 350 */       .isOf(Blocks.PUMPKIN) || state
/* 351 */       .isIn(BlockTags.SHULKER_BOXES));
/*     */   }
/*     */   
/*     */   public static boolean shouldDrawSide(BlockState state, BlockState otherState, Direction side) {
/* 355 */     VoxelShape voxelShape = otherState.getCullingFace(side.getOpposite());
/* 356 */     if (voxelShape == VoxelShapes.fullCube())
/* 357 */       return false; 
/* 358 */     if (state.isSideInvisible(otherState, side))
/* 359 */       return false; 
/* 360 */     if (voxelShape == VoxelShapes.empty()) {
/* 361 */       return true;
/*     */     }
/* 363 */     VoxelShape voxelShape2 = state.getCullingFace(side);
/* 364 */     if (voxelShape2 == VoxelShapes.empty()) {
/* 365 */       return true;
/*     */     }
/* 367 */     VoxelShapePair voxelShapePair = new VoxelShapePair(voxelShape2, voxelShape);
/* 368 */     Object2ByteLinkedOpenHashMap<VoxelShapePair> object2ByteLinkedOpenHashMap = FACE_CULL_MAP.get();
/* 369 */     byte b = object2ByteLinkedOpenHashMap.getAndMoveToFirst(voxelShapePair);
/* 370 */     if (b != Byte.MAX_VALUE) {
/* 371 */       return (b != 0);
/*     */     }
/* 373 */     boolean bl = VoxelShapes.matchesAnywhere(voxelShape2, voxelShape, BooleanBiFunction.ONLY_FIRST);
/* 374 */     if (object2ByteLinkedOpenHashMap.size() == 256) {
/* 375 */       object2ByteLinkedOpenHashMap.removeLastByte();
/*     */     }
/*     */     
/* 378 */     object2ByteLinkedOpenHashMap.putAndMoveToFirst(voxelShapePair, (byte)(bl ? 1 : 0));
/* 379 */     return bl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean hasTopRim(BlockView world, BlockPos pos) {
/* 386 */     return world.getBlockState(pos).isSideSolid(world, pos, Direction.UP, SideShapeType.RIGID);
/*     */   }
/*     */   
/*     */   public static boolean sideCoversSmallSquare(WorldView world, BlockPos pos, Direction side) {
/* 390 */     BlockState blockState = world.getBlockState(pos);
/* 391 */     return (side == Direction.DOWN && blockState.isIn(BlockTags.UNSTABLE_BOTTOM_CENTER)) ? false : blockState.isSideSolid((BlockView)world, pos, side, SideShapeType.CENTER);
/*     */   }
/*     */   
/*     */   public static boolean isFaceFullSquare(VoxelShape shape, Direction side) {
/* 395 */     VoxelShape voxelShape = shape.getFace(side);
/* 396 */     return isShapeFullCube(voxelShape);
/*     */   }
/*     */   
/*     */   public static boolean isShapeFullCube(VoxelShape shape) {
/* 400 */     return ((Boolean)FULL_CUBE_SHAPE_CACHE.getUnchecked(shape)).booleanValue();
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
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onBroken(WorldAccess world, BlockPos pos, BlockState state) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<ItemStack> getDroppedStacks(BlockState state, ServerWorld world, BlockPos pos, @Nullable BlockEntity blockEntity) {
/* 433 */     LootWorldContext.Builder builder = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).add(LootContextParameters.TOOL, ItemStack.EMPTY).addOptional(LootContextParameters.BLOCK_ENTITY, blockEntity);
/* 434 */     return state.getDroppedStacks(builder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<ItemStack> getDroppedStacks(BlockState state, ServerWorld world, BlockPos pos, @Nullable BlockEntity blockEntity, @Nullable Entity entity, ItemStack stack) {
/* 444 */     LootWorldContext.Builder builder = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).add(LootContextParameters.TOOL, stack).addOptional(LootContextParameters.THIS_ENTITY, entity).addOptional(LootContextParameters.BLOCK_ENTITY, blockEntity);
/* 445 */     return state.getDroppedStacks(builder);
/*     */   }
/*     */   
/*     */   public static void dropStacks(BlockState state, World world, BlockPos pos) {
/* 449 */     if (world instanceof ServerWorld) {
/* 450 */       getDroppedStacks(state, (ServerWorld)world, pos, (BlockEntity)null).forEach(stack -> dropStack(world, blockPos, stack));
/* 451 */       state.onStacksDropped((ServerWorld)world, pos, ItemStack.EMPTY, true);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dropStacks(BlockState state, WorldAccess world, BlockPos pos, @Nullable BlockEntity blockEntity) {
/* 456 */     if (world instanceof ServerWorld) {
/* 457 */       getDroppedStacks(state, (ServerWorld)world, pos, blockEntity).forEach(stack -> dropStack((World)worldAccess, blockPos, stack));
/* 458 */       state.onStacksDropped((ServerWorld)world, pos, ItemStack.EMPTY, true);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dropStacks(BlockState state, World world, BlockPos pos, @Nullable BlockEntity blockEntity, @Nullable Entity entity, ItemStack tool) {
/* 463 */     if (world instanceof ServerWorld) {
/* 464 */       getDroppedStacks(state, (ServerWorld)world, pos, blockEntity, entity, tool).forEach(stack -> dropStack(world, blockPos, stack));
/* 465 */       state.onStacksDropped((ServerWorld)world, pos, tool, true);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void dropStack(World world, BlockPos pos, ItemStack stack) {
/* 470 */     double d = EntityType.ITEM.getHeight() / 2.0D;
/* 471 */     double e = pos.getX() + 0.5D + MathHelper.nextDouble(world.random, -0.25D, 0.25D);
/* 472 */     double f = pos.getY() + 0.5D + MathHelper.nextDouble(world.random, -0.25D, 0.25D) - d;
/* 473 */     double g = pos.getZ() + 0.5D + MathHelper.nextDouble(world.random, -0.25D, 0.25D);
/* 474 */     dropStack(world, () -> new ItemEntity(world, d, e, f, itemStack), stack);
/*     */   }
/*     */   
/*     */   public static void dropStack(World world, BlockPos pos, Direction direction, ItemStack stack) {
/* 478 */     int i = direction.getOffsetX();
/* 479 */     int j = direction.getOffsetY();
/* 480 */     int k = direction.getOffsetZ();
/* 481 */     double d = EntityType.ITEM.getWidth() / 2.0D;
/* 482 */     double e = EntityType.ITEM.getHeight() / 2.0D;
/* 483 */     double f = pos.getX() + 0.5D + ((i == 0) ? MathHelper.nextDouble(world.random, -0.25D, 0.25D) : (i * (0.5D + d)));
/* 484 */     double g = pos.getY() + 0.5D + ((j == 0) ? MathHelper.nextDouble(world.random, -0.25D, 0.25D) : (j * (0.5D + e))) - e;
/* 485 */     double h = pos.getZ() + 0.5D + ((k == 0) ? MathHelper.nextDouble(world.random, -0.25D, 0.25D) : (k * (0.5D + d)));
/* 486 */     double l = (i == 0) ? MathHelper.nextDouble(world.random, -0.1D, 0.1D) : (i * 0.1D);
/* 487 */     double m = (j == 0) ? MathHelper.nextDouble(world.random, 0.0D, 0.1D) : (j * 0.1D + 0.1D);
/* 488 */     double n = (k == 0) ? MathHelper.nextDouble(world.random, -0.1D, 0.1D) : (k * 0.1D);
/* 489 */     dropStack(world, () -> new ItemEntity(world, d, e, f, itemStack, g, h, i), stack);
/*     */   }
/*     */   
/*     */   private static void dropStack(World world, Supplier<ItemEntity> itemEntitySupplier, ItemStack stack) {
/* 493 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!stack.isEmpty() && serverWorld.getGameRules().getBoolean(GameRules.DO_TILE_DROPS)) {
/* 494 */         ItemEntity itemEntity = itemEntitySupplier.get();
/* 495 */         itemEntity.setToDefaultPickupDelay();
/* 496 */         world.spawnEntity((Entity)itemEntity);
/*     */         return;
/*     */       }  }
/*     */   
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
/*     */   protected void dropExperience(ServerWorld world, BlockPos pos, int size) {
/* 511 */     if (world.getGameRules().getBoolean(GameRules.DO_TILE_DROPS)) {
/* 512 */       ExperienceOrbEntity.spawn(world, Vec3d.ofCenter((Vec3i)pos), size);
/*     */     }
/*     */   }
/*     */   
/*     */   public float getBlastResistance() {
/* 517 */     return this.resistance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onDestroyedByExplosion(ServerWorld world, BlockPos pos, Explosion explosion) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 542 */     return getDefaultState();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
/* 562 */     player.incrementStat(Stats.MINED.getOrCreateStat(this));
/* 563 */     player.addExhaustion(0.005F);
/* 564 */     dropStacks(state, world, pos, blockEntity, (Entity)player, tool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canMobSpawnInside(BlockState state) {
/* 584 */     return (!state.isSolid() && !state.isLiquid());
/*     */   }
/*     */   
/*     */   public MutableText getName() {
/* 588 */     return Text.translatable(getTranslationKey());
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
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 603 */     entity.handleFallDamage(fallDistance, 1.0F, entity.getDamageSources().fall());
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
/*     */   public void onEntityLand(BlockView world, Entity entity) {
/* 617 */     entity.setVelocity(entity.getVelocity().multiply(1.0D, 0.0D, 1.0D));
/*     */   }
/*     */   
/*     */   public float getSlipperiness() {
/* 621 */     return this.slipperiness;
/*     */   }
/*     */   
/*     */   public float getVelocityMultiplier() {
/* 625 */     return this.velocityMultiplier;
/*     */   }
/*     */   
/*     */   public float getJumpVelocityMultiplier() {
/* 629 */     return this.jumpVelocityMultiplier;
/*     */   }
/*     */   
/*     */   protected void spawnBreakParticles(World world, PlayerEntity player, BlockPos pos, BlockState state) {
/* 633 */     world.syncWorldEvent((Entity)player, 2001, pos, getRawIdFromState(state));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 657 */     spawnBreakParticles(world, player, pos, state);
/* 658 */     if (state.isIn(BlockTags.GUARDED_BY_PIGLINS) && world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 659 */       PiglinBrain.onGuardedBlockInteracted(serverWorld, player, false); }
/*     */ 
/*     */     
/* 662 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DESTROY, pos, GameEvent.Emitter.of((Entity)player, state));
/* 663 */     return state;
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
/*     */   
/*     */   public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) {}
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
/*     */   public boolean shouldDropItemsOnExplosion(Explosion explosion) {
/* 692 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StateManager<Block, BlockState> getStateManager() {
/* 704 */     return this.stateManager;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setDefaultState(BlockState state) {
/* 713 */     this.defaultState = state;
/*     */   }
/*     */   
/*     */   public final BlockState getDefaultState() {
/* 717 */     return this.defaultState;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final BlockState getStateWithProperties(BlockState state) {
/* 724 */     BlockState blockState = getDefaultState();
/*     */     
/* 726 */     for (Property<?> property : (Iterable<Property<?>>)state.getBlock().getStateManager().getProperties()) {
/* 727 */       if (blockState.contains(property)) {
/* 728 */         blockState = copyProperty(state, blockState, property);
/*     */       }
/*     */     } 
/*     */     
/* 732 */     return blockState;
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> BlockState copyProperty(BlockState source, BlockState target, Property<T> property) {
/* 736 */     return (BlockState)target.with(property, source.get(property));
/*     */   }
/*     */ 
/*     */   
/*     */   public Item asItem() {
/* 741 */     if (this.cachedItem == null) {
/* 742 */       this.cachedItem = Item.fromBlock(this);
/*     */     }
/*     */     
/* 745 */     return this.cachedItem;
/*     */   }
/*     */   
/*     */   public boolean hasDynamicBounds() {
/* 749 */     return this.dynamicBounds;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 753 */     return "Block{" + Registries.BLOCK.getEntry(this).getIdAsString() + "}";
/*     */   }
/*     */ 
/*     */   
/*     */   protected Block asBlock() {
/* 758 */     return this;
/*     */   }
/*     */   
/*     */   protected Function<BlockState, VoxelShape> createShapeFunction(Function<BlockState, VoxelShape> stateToShape) {
/* 762 */     Objects.requireNonNull((ImmutableMap)this.stateManager.getStates().stream().collect(ImmutableMap.toImmutableMap(Function.identity(), stateToShape))); return (ImmutableMap)this.stateManager.getStates().stream().collect(ImmutableMap.toImmutableMap(Function.identity(), stateToShape))::get;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Function<BlockState, VoxelShape> createShapeFunction(Function<BlockState, VoxelShape> stateToShape, Property<?>... properties) {
/* 767 */     Map<? extends Property<?>, Object> map = (Map<? extends Property<?>, Object>)Arrays.<Property<?>>stream(properties).collect(Collectors.toMap(property -> property, property -> property.getValues().getFirst()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 772 */     ImmutableMap<BlockState, VoxelShape> immutableMap = (ImmutableMap<BlockState, VoxelShape>)this.stateManager.getStates().stream().filter(state -> map.entrySet().stream().allMatch(())).collect(ImmutableMap.toImmutableMap(Function.identity(), stateToShape));
/* 773 */     return state -> {
/*     */         for (Map.Entry<? extends Property<?>, Object> entry : (Iterable<Map.Entry<? extends Property<?>, Object>>)map.entrySet()) {
/*     */           state = applyValueToState(state, (Property<Comparable>)entry.getKey(), entry.getValue());
/*     */         }
/*     */         return (VoxelShape)immutableMap.get(state);
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   private static <S extends net.minecraft.state.State<?, S>, T extends Comparable<T>> S applyValueToState(S state, Property<T> property, Object value) {
/* 783 */     return (S)state.with(property, (Comparable)value);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public RegistryEntry.Reference<Block> getRegistryEntry() {
/* 788 */     return this.registryEntry;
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
/*     */   protected void dropExperienceWhenMined(ServerWorld world, BlockPos pos, ItemStack tool, IntProvider experience) {
/* 803 */     int i = EnchantmentHelper.getBlockExperience(world, tool, experience.get(world.getRandom()));
/* 804 */     if (i > 0)
/* 805 */       dropExperience(world, pos, i); 
/*     */   } static { FACE_CULL_MAP = ThreadLocal.withInitial(() -> {
/*     */           Object2ByteLinkedOpenHashMap<VoxelShapePair> object2ByteLinkedOpenHashMap = new Object2ByteLinkedOpenHashMap<VoxelShapePair>(256, 0.25F) { protected void rehash(int newN) {} }
/*     */             ;
/*     */           object2ByteLinkedOpenHashMap.defaultReturnValue(127);
/*     */           return (Supplier)object2ByteLinkedOpenHashMap;
/* 811 */         }); } private static final class VoxelShapePair extends Record { private final VoxelShape first; public boolean equals(Object o) { if (o instanceof VoxelShapePair) { VoxelShapePair voxelShapePair = (VoxelShapePair)o; if (this.first == voxelShapePair.first && this.second == voxelShapePair.second); }  return false; } private final VoxelShape second; VoxelShapePair(VoxelShape voxelShape, VoxelShape voxelShape2) {
/*     */       this.first = voxelShape;
/*     */       this.second = voxelShape2;
/*     */     } public int hashCode() {
/* 815 */       return System.identityHashCode(this.first) * 31 + System.identityHashCode(this.second);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/Block$VoxelShapePair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/Block$VoxelShapePair;
/*     */     }
/*     */     
/*     */     public VoxelShape first() {
/*     */       return this.first;
/*     */     }
/*     */     
/*     */     public VoxelShape second() {
/*     */       return this.second;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Block.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */