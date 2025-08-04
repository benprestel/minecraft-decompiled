/*     */ package net.minecraft.block;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.enums.Thickness;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.FallingBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.fluid.FlowableFluid;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PointedDripstoneBlock extends Block implements Falling, Waterloggable {
/*     */   public static final MapCodec<PointedDripstoneBlock> CODEC = createCodec(PointedDripstoneBlock::new);
/*     */   public static final EnumProperty<Direction> VERTICAL_DIRECTION = Properties.VERTICAL_DIRECTION;
/*     */   public static final EnumProperty<Thickness> THICKNESS = Properties.THICKNESS;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final int field_31205 = 11;
/*     */   private static final int field_31207 = 2;
/*     */   private static final float field_31208 = 0.02F;
/*     */   private static final float field_31209 = 0.12F;
/*     */   private static final int field_31210 = 11;
/*     */   private static final float WATER_DRIP_CHANCE = 0.17578125F;
/*     */   private static final float LAVA_DRIP_CHANCE = 0.05859375F;
/*     */   private static final double field_31213 = 0.6D;
/*     */   private static final float field_31214 = 1.0F;
/*     */   private static final int field_31215 = 40;
/*     */   private static final int field_31200 = 6;
/*     */   private static final float field_31201 = 2.5F;
/*     */   private static final int field_31202 = 2;
/*     */   private static final float field_33566 = 5.0F;
/*     */   private static final float field_33567 = 0.011377778F;
/*     */   private static final int MAX_STALACTITE_GROWTH = 7;
/*     */   private static final int STALACTITE_FLOOR_SEARCH_RANGE = 10;
/*     */   private static final VoxelShape TIP_MERGE_SHAPE = Block.createColumnShape(6.0D, 0.0D, 16.0D);
/*     */   private static final VoxelShape UP_TIP_SHAPE = Block.createColumnShape(6.0D, 0.0D, 11.0D);
/*     */   private static final VoxelShape DOWN_TIP_SHAPE = Block.createColumnShape(6.0D, 5.0D, 16.0D);
/*     */   private static final VoxelShape BASE_SHAPE = Block.createColumnShape(8.0D, 0.0D, 16.0D);
/*     */   private static final VoxelShape FRUSTUM_SHAPE = Block.createColumnShape(10.0D, 0.0D, 16.0D);
/*     */   private static final VoxelShape MIDDLE_SHAPE = Block.createColumnShape(12.0D, 0.0D, 16.0D);
/*     */   private static final double DOWN_TIP_Y = DOWN_TIP_SHAPE.getMin(Direction.Axis.Y);
/*     */   private static final float MAX_HORIZONTAL_MODEL_OFFSET = (float)MIDDLE_SHAPE.getMin(Direction.Axis.X);
/*     */   private static final VoxelShape DRIP_COLLISION_SHAPE = Block.createColumnShape(4.0D, 0.0D, 16.0D);
/*     */   
/*     */   public MapCodec<PointedDripstoneBlock> getCodec() {
/*  78 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PointedDripstoneBlock(AbstractBlock.Settings settings) {
/*  82 */     super(settings);
/*  83 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)VERTICAL_DIRECTION, (Comparable)Direction.UP)).with((Property)THICKNESS, (Comparable)Thickness.TIP)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  88 */     builder.add(new Property[] { (Property)VERTICAL_DIRECTION, (Property)THICKNESS, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  93 */     return canPlaceAtWithDirection(world, pos, (Direction)state.get((Property)VERTICAL_DIRECTION));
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
/* 111 */     if (direction != Direction.UP && direction != Direction.DOWN) {
/* 112 */       return state;
/*     */     }
/* 114 */     Direction direction2 = (Direction)state.get((Property)VERTICAL_DIRECTION);
/* 115 */     if (direction2 == Direction.DOWN && tickView.getBlockTickScheduler().isQueued(pos, this))
/* 116 */       return state; 
/* 117 */     if (direction == direction2.getOpposite() && !canPlaceAt(state, world, pos)) {
/* 118 */       if (direction2 == Direction.DOWN) {
/* 119 */         tickView.scheduleBlockTick(pos, this, 2);
/*     */       } else {
/* 121 */         tickView.scheduleBlockTick(pos, this, 1);
/*     */       } 
/*     */       
/* 124 */       return state;
/*     */     } 
/* 126 */     boolean bl = (state.get((Property)THICKNESS) == Thickness.TIP_MERGE);
/* 127 */     Thickness thickness = getThickness(world, pos, direction2, bl);
/* 128 */     return (BlockState)state.with((Property)THICKNESS, (Comparable)thickness);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 135 */     if (world.isClient)
/* 136 */       return;  BlockPos blockPos = hit.getBlockPos();
/* 137 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (projectile.canModifyAt(serverWorld, blockPos) && projectile.canBreakBlocks(serverWorld) && projectile instanceof net.minecraft.entity.projectile.TridentEntity && projectile.getVelocity().length() > 0.6D)
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 142 */         world.breakBlock(blockPos, true);
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 149 */     if (state.get((Property)VERTICAL_DIRECTION) == Direction.UP && state.get((Property)THICKNESS) == Thickness.TIP) {
/* 150 */       entity.handleFallDamage(fallDistance + 2.5D, 2.0F, world.getDamageSources().stalagmite());
/*     */     } else {
/* 152 */       super.onLandedUpon(world, state, pos, entity, fallDistance);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 158 */     if (!canDrip(state))
/* 159 */       return;  float f = random.nextFloat();
/* 160 */     if (f > 0.12F)
/* 161 */       return;  getFluid(world, pos, state).filter(fluid -> (f < 0.02F || isFluidLiquid(fluid.fluid))).ifPresent(fluid -> createParticle(world, blockPos, blockState, fluid.fluid));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 168 */     if (isPointingUp(state) && !canPlaceAt(state, (WorldView)world, pos)) {
/* 169 */       world.breakBlock(pos, true);
/*     */     } else {
/* 171 */       spawnFallingBlock(state, world, pos);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 177 */     dripTick(state, world, pos, random.nextFloat());
/* 178 */     if (random.nextFloat() < 0.011377778F && isHeldByPointedDripstone(state, (WorldView)world, pos))
/* 179 */       tryGrow(state, world, pos, random); 
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public static void dripTick(BlockState state, ServerWorld world, BlockPos pos, float dripChance) {
/*     */     float f;
/* 185 */     if (dripChance > 0.17578125F && dripChance > 0.05859375F)
/* 186 */       return;  if (!isHeldByPointedDripstone(state, (WorldView)world, pos))
/* 187 */       return;  Optional<DrippingFluid> optional = getFluid((World)world, pos, state);
/* 188 */     if (optional.isEmpty())
/* 189 */       return;  Fluid fluid = ((DrippingFluid)optional.get()).fluid;
/*     */     
/* 191 */     if (fluid == Fluids.WATER) {
/* 192 */       f = 0.17578125F;
/*     */     }
/* 194 */     else if (fluid == Fluids.LAVA) {
/*     */ 
/*     */ 
/*     */       
/* 198 */       f = 0.05859375F;
/*     */     } else {
/*     */       return;
/* 201 */     }  if (dripChance >= f)
/* 202 */       return;  BlockPos blockPos = getTipPos(state, (WorldAccess)world, pos, 11, false);
/* 203 */     if (blockPos == null)
/* 204 */       return;  if (((DrippingFluid)optional.get()).sourceState.isOf(Blocks.MUD) && fluid == Fluids.WATER) {
/* 205 */       BlockState blockState = Blocks.CLAY.getDefaultState();
/* 206 */       world.setBlockState(((DrippingFluid)optional.get()).pos, blockState);
/*     */       
/* 208 */       Block.pushEntitiesUpBeforeBlockChange(((DrippingFluid)optional.get()).sourceState, blockState, (WorldAccess)world, ((DrippingFluid)optional.get()).pos);
/*     */       
/* 210 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, ((DrippingFluid)optional.get()).pos, GameEvent.Emitter.of(blockState));
/* 211 */       world.syncWorldEvent(1504, blockPos, 0); return;
/*     */     } 
/* 213 */     BlockPos blockPos2 = getCauldronPos((World)world, blockPos, fluid);
/* 214 */     if (blockPos2 == null)
/* 215 */       return;  world.syncWorldEvent(1504, blockPos, 0);
/* 216 */     int i = blockPos.getY() - blockPos2.getY();
/* 217 */     int j = 50 + i;
/* 218 */     BlockState blockState2 = world.getBlockState(blockPos2);
/* 219 */     world.scheduleBlockTick(blockPos2, blockState2.getBlock(), j);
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
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 232 */     World world = ctx.getWorld();
/* 233 */     BlockPos blockPos = ctx.getBlockPos();
/* 234 */     Direction direction = ctx.getVerticalPlayerLookDirection().getOpposite();
/* 235 */     Direction direction2 = getDirectionToPlaceAt((WorldView)world, blockPos, direction);
/* 236 */     if (direction2 == null) {
/* 237 */       return null;
/*     */     }
/* 239 */     boolean bl = !ctx.shouldCancelInteraction();
/* 240 */     Thickness thickness = getThickness((WorldView)world, blockPos, direction2, bl);
/* 241 */     if (thickness == null)
/* 242 */       return null; 
/* 243 */     return (BlockState)((BlockState)((BlockState)getDefaultState()
/* 244 */       .with((Property)VERTICAL_DIRECTION, (Comparable)direction2))
/* 245 */       .with((Property)THICKNESS, (Comparable)thickness))
/* 246 */       .with((Property)WATERLOGGED, Boolean.valueOf((world.getFluidState(blockPos).getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 252 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/* 257 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 262 */     switch (null.field_55786[((Thickness)state.get((Property)THICKNESS)).ordinal()]) { default: throw new MatchException(null, null);
/*     */       
/*     */       case 1:
/*     */       
/*     */       case 2:
/* 267 */         voxelShape = (state.get((Property)VERTICAL_DIRECTION) == Direction.DOWN) ? DOWN_TIP_SHAPE : UP_TIP_SHAPE;
/*     */         
/* 269 */         return voxelShape.offset(state.getModelOffset(pos));case 3: case 4: case 5: break; }  VoxelShape voxelShape = MIDDLE_SHAPE; return voxelShape.offset(state.getModelOffset(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) {
/* 274 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getMaxHorizontalModelOffset() {
/* 279 */     return MAX_HORIZONTAL_MODEL_OFFSET;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
/* 284 */     if (!fallingBlockEntity.isSilent()) {
/* 285 */       world.syncWorldEvent(1045, pos, 0);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public DamageSource getDamageSource(Entity attacker) {
/* 291 */     return attacker.getDamageSources().fallingStalactite(attacker);
/*     */   }
/*     */   
/*     */   private static void spawnFallingBlock(BlockState state, ServerWorld world, BlockPos pos) {
/* 295 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 296 */     BlockState blockState = state;
/*     */     
/* 298 */     while (isPointingDown(blockState)) {
/* 299 */       FallingBlockEntity fallingBlockEntity = FallingBlockEntity.spawnFromBlock((World)world, (BlockPos)mutable, blockState);
/* 300 */       if (isTip(blockState, true)) {
/* 301 */         int i = Math.max(1 + pos.getY() - mutable.getY(), 6);
/* 302 */         float f = 1.0F * i;
/* 303 */         fallingBlockEntity.setHurtEntities(f, 40);
/*     */         
/*     */         break;
/*     */       } 
/* 307 */       mutable.move(Direction.DOWN);
/* 308 */       blockState = world.getBlockState((BlockPos)mutable);
/*     */     } 
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public static void tryGrow(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 314 */     BlockState blockState = world.getBlockState(pos.up(1));
/* 315 */     BlockState blockState2 = world.getBlockState(pos.up(2));
/* 316 */     if (!canGrow(blockState, blockState2))
/* 317 */       return;  BlockPos blockPos = getTipPos(state, (WorldAccess)world, pos, 7, false);
/* 318 */     if (blockPos == null)
/* 319 */       return;  BlockState blockState3 = world.getBlockState(blockPos);
/* 320 */     if (!canDrip(blockState3) || !canGrow(blockState3, world, blockPos))
/* 321 */       return;  if (random.nextBoolean()) {
/* 322 */       tryGrow(world, blockPos, Direction.DOWN);
/*     */     } else {
/* 324 */       tryGrowStalagmite(world, blockPos);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void tryGrowStalagmite(ServerWorld world, BlockPos pos) {
/* 332 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/* 334 */     for (int i = 0; i < 10; i++) {
/* 335 */       mutable.move(Direction.DOWN);
/* 336 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 337 */       if (!blockState.getFluidState().isEmpty()) {
/*     */         return;
/*     */       }
/*     */       
/* 341 */       if (isTip(blockState, Direction.UP) && canGrow(blockState, world, (BlockPos)mutable)) {
/* 342 */         tryGrow(world, (BlockPos)mutable, Direction.UP);
/*     */         
/*     */         return;
/*     */       } 
/* 346 */       if (canPlaceAtWithDirection((WorldView)world, (BlockPos)mutable, Direction.UP) && !world.isWater(mutable.down())) {
/* 347 */         tryGrow(world, mutable.down(), Direction.UP);
/*     */         
/*     */         return;
/*     */       } 
/* 351 */       if (!canDripThrough((BlockView)world, (BlockPos)mutable, blockState)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void tryGrow(ServerWorld world, BlockPos pos, Direction direction) {
/* 358 */     BlockPos blockPos = pos.offset(direction);
/* 359 */     BlockState blockState = world.getBlockState(blockPos);
/* 360 */     if (isTip(blockState, direction.getOpposite())) {
/* 361 */       growMerged(blockState, (WorldAccess)world, blockPos);
/* 362 */     } else if (blockState.isAir() || blockState.isOf(Blocks.WATER)) {
/* 363 */       place((WorldAccess)world, blockPos, direction, Thickness.TIP);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void place(WorldAccess world, BlockPos pos, Direction direction, Thickness thickness) {
/* 372 */     BlockState blockState = (BlockState)((BlockState)((BlockState)Blocks.POINTED_DRIPSTONE.getDefaultState().with((Property)VERTICAL_DIRECTION, (Comparable)direction)).with((Property)THICKNESS, (Comparable)thickness)).with((Property)WATERLOGGED, Boolean.valueOf((world.getFluidState(pos).getFluid() == Fluids.WATER)));
/* 373 */     world.setBlockState(pos, blockState, 3);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void growMerged(BlockState state, WorldAccess world, BlockPos pos) {
/*     */     BlockPos blockPos2, blockPos;
/* 379 */     if (state.get((Property)VERTICAL_DIRECTION) == Direction.UP) {
/* 380 */       blockPos = pos;
/* 381 */       blockPos2 = pos.up();
/*     */     } else {
/* 383 */       blockPos2 = pos;
/* 384 */       blockPos = pos.down();
/*     */     } 
/*     */     
/* 387 */     place(world, blockPos2, Direction.DOWN, Thickness.TIP_MERGE);
/* 388 */     place(world, blockPos, Direction.UP, Thickness.TIP_MERGE);
/*     */   }
/*     */   
/*     */   public static void createParticle(World world, BlockPos pos, BlockState state) {
/* 392 */     getFluid(world, pos, state).ifPresent(fluid -> createParticle(world, blockPos, blockState, fluid.fluid));
/*     */   }
/*     */   
/*     */   private static void createParticle(World world, BlockPos pos, BlockState state, Fluid fluid) {
/* 396 */     Vec3d vec3d = state.getModelOffset(pos);
/* 397 */     double d = 0.0625D;
/* 398 */     double e = pos.getX() + 0.5D + vec3d.x;
/* 399 */     double f = pos.getY() + DOWN_TIP_Y - 0.0625D;
/* 400 */     double g = pos.getZ() + 0.5D + vec3d.z;
/* 401 */     Fluid fluid2 = getDripFluid(world, fluid);
/* 402 */     SimpleParticleType simpleParticleType = fluid2.isIn(FluidTags.LAVA) ? ParticleTypes.DRIPPING_DRIPSTONE_LAVA : ParticleTypes.DRIPPING_DRIPSTONE_WATER;
/* 403 */     world.addParticleClient((ParticleEffect)simpleParticleType, e, f, g, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos getTipPos(BlockState state, WorldAccess world, BlockPos pos, int range, boolean allowMerged) {
/* 408 */     if (isTip(state, allowMerged)) {
/* 409 */       return pos;
/*     */     }
/* 411 */     Direction direction = (Direction)state.get((Property)VERTICAL_DIRECTION);
/* 412 */     BiPredicate<BlockPos, BlockState> biPredicate = (posx, statex) -> (statex.isOf(Blocks.POINTED_DRIPSTONE) && statex.get((Property)VERTICAL_DIRECTION) == direction);
/* 413 */     return searchInDirection(world, pos, direction.getDirection(), biPredicate, statex -> isTip(statex, bl), range).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Direction getDirectionToPlaceAt(WorldView world, BlockPos pos, Direction direction) {
/*     */     Direction direction2;
/* 420 */     if (canPlaceAtWithDirection(world, pos, direction)) {
/* 421 */       direction2 = direction;
/*     */     }
/* 423 */     else if (canPlaceAtWithDirection(world, pos, direction.getOpposite())) {
/*     */ 
/*     */ 
/*     */       
/* 427 */       direction2 = direction.getOpposite();
/*     */     } else {
/*     */       return null;
/* 430 */     }  return direction2;
/*     */   }
/*     */   
/*     */   private static Thickness getThickness(WorldView world, BlockPos pos, Direction direction, boolean tryMerge) {
/* 434 */     Direction direction2 = direction.getOpposite();
/* 435 */     BlockState blockState = world.getBlockState(pos.offset(direction));
/* 436 */     if (isPointedDripstoneFacingDirection(blockState, direction2))
/* 437 */       return (tryMerge || blockState.get((Property)THICKNESS) == Thickness.TIP_MERGE) ? Thickness.TIP_MERGE : Thickness.TIP; 
/* 438 */     if (!isPointedDripstoneFacingDirection(blockState, direction)) {
/* 439 */       return Thickness.TIP;
/*     */     }
/* 441 */     Thickness thickness = (Thickness)blockState.get((Property)THICKNESS);
/* 442 */     if (thickness == Thickness.TIP || thickness == Thickness.TIP_MERGE)
/*     */     {
/*     */ 
/*     */       
/* 446 */       return Thickness.FRUSTUM; } 
/*     */     BlockState blockState2 = world.getBlockState(pos.offset(direction2));
/*     */     return !isPointedDripstoneFacingDirection(blockState2, direction) ? Thickness.BASE : Thickness.MIDDLE;
/*     */   }
/*     */   
/*     */   public static boolean canDrip(BlockState state) {
/* 452 */     return (isPointingDown(state) && state.get((Property)THICKNESS) == Thickness.TIP && !((Boolean)state.get((Property)WATERLOGGED)).booleanValue());
/*     */   }
/*     */   
/*     */   private static boolean canGrow(BlockState state, ServerWorld world, BlockPos pos) {
/* 456 */     Direction direction = (Direction)state.get((Property)VERTICAL_DIRECTION);
/* 457 */     BlockPos blockPos = pos.offset(direction);
/* 458 */     BlockState blockState = world.getBlockState(blockPos);
/* 459 */     if (!blockState.getFluidState().isEmpty()) {
/* 460 */       return false;
/*     */     }
/* 462 */     return blockState.isAir() ? true : isTip(blockState, direction.getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<BlockPos> getSupportingPos(World world, BlockPos pos, BlockState state, int range) {
/* 467 */     Direction direction = (Direction)state.get((Property)VERTICAL_DIRECTION);
/* 468 */     BiPredicate<BlockPos, BlockState> biPredicate = (posx, statex) -> (statex.isOf(Blocks.POINTED_DRIPSTONE) && statex.get((Property)VERTICAL_DIRECTION) == direction);
/* 469 */     return searchInDirection((WorldAccess)world, pos, direction.getOpposite().getDirection(), biPredicate, statex -> !statex.isOf(Blocks.POINTED_DRIPSTONE), range);
/*     */   }
/*     */   
/*     */   private static boolean canPlaceAtWithDirection(WorldView world, BlockPos pos, Direction direction) {
/* 473 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/* 474 */     BlockState blockState = world.getBlockState(blockPos);
/* 475 */     return (blockState.isSideSolidFullSquare((BlockView)world, blockPos, direction) || isPointedDripstoneFacingDirection(blockState, direction));
/*     */   }
/*     */   
/*     */   private static boolean isTip(BlockState state, boolean allowMerged) {
/* 479 */     if (!state.isOf(Blocks.POINTED_DRIPSTONE)) {
/* 480 */       return false;
/*     */     }
/* 482 */     Thickness thickness = (Thickness)state.get((Property)THICKNESS);
/* 483 */     return (thickness == Thickness.TIP || (allowMerged && thickness == Thickness.TIP_MERGE));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isTip(BlockState state, Direction direction) {
/* 488 */     return (isTip(state, false) && state.get((Property)VERTICAL_DIRECTION) == direction);
/*     */   }
/*     */   
/*     */   private static boolean isPointingDown(BlockState state) {
/* 492 */     return isPointedDripstoneFacingDirection(state, Direction.DOWN);
/*     */   }
/*     */   
/*     */   private static boolean isPointingUp(BlockState state) {
/* 496 */     return isPointedDripstoneFacingDirection(state, Direction.UP);
/*     */   }
/*     */   
/*     */   private static boolean isHeldByPointedDripstone(BlockState state, WorldView world, BlockPos pos) {
/* 500 */     return (isPointingDown(state) && !world.getBlockState(pos.up()).isOf(Blocks.POINTED_DRIPSTONE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 505 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean isPointedDripstoneFacingDirection(BlockState state, Direction direction) {
/* 509 */     return (state.isOf(Blocks.POINTED_DRIPSTONE) && state.get((Property)VERTICAL_DIRECTION) == direction);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos getCauldronPos(World world, BlockPos pos, Fluid fluid) {
/* 514 */     Predicate<BlockState> predicate = state -> (state.getBlock() instanceof AbstractCauldronBlock && ((AbstractCauldronBlock)state.getBlock()).canBeFilledByDripstone(fluid));
/*     */     
/* 516 */     BiPredicate<BlockPos, BlockState> biPredicate = (posx, state) -> canDripThrough((BlockView)world, posx, state);
/* 517 */     return searchInDirection((WorldAccess)world, pos, Direction.DOWN.getDirection(), biPredicate, predicate, 11).orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static BlockPos getDripPos(World world, BlockPos pos) {
/* 522 */     BiPredicate<BlockPos, BlockState> biPredicate = (posx, state) -> canDripThrough((BlockView)world, posx, state);
/* 523 */     return searchInDirection((WorldAccess)world, pos, Direction.UP.getDirection(), biPredicate, PointedDripstoneBlock::canDrip, 11).orElse(null);
/*     */   }
/*     */   
/*     */   public static Fluid getDripFluid(ServerWorld world, BlockPos pos) {
/* 527 */     return getFluid((World)world, pos, world.getBlockState(pos)).<Fluid>map(fluid -> fluid.fluid).filter(PointedDripstoneBlock::isFluidLiquid).orElse(Fluids.EMPTY);
/*     */   }
/*     */   
/*     */   private static Optional<DrippingFluid> getFluid(World world, BlockPos pos, BlockState state) {
/* 531 */     return !isPointingDown(state) ? Optional.empty() : getSupportingPos(world, pos, state, 11).map(posx -> {
/*     */           Fluid fluid;
/*     */           BlockPos blockPos = posx.up();
/*     */           BlockState blockState = world.getBlockState(blockPos);
/*     */           if (blockState.isOf(Blocks.MUD) && !world.getDimension().ultrawarm()) {
/*     */             FlowableFluid flowableFluid = Fluids.WATER;
/*     */           } else {
/*     */             fluid = world.getFluidState(blockPos).getFluid();
/*     */           } 
/*     */           return new DrippingFluid(blockPos, fluid, blockState);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isFluidLiquid(Fluid fluid) {
/* 549 */     return (fluid == Fluids.LAVA || fluid == Fluids.WATER);
/*     */   }
/*     */   
/*     */   private static boolean canGrow(BlockState dripstoneBlockState, BlockState waterState) {
/* 553 */     return (dripstoneBlockState.isOf(Blocks.DRIPSTONE_BLOCK) && waterState.isOf(Blocks.WATER) && waterState.getFluidState().isStill());
/*     */   }
/*     */   
/*     */   private static Fluid getDripFluid(World world, Fluid fluid) {
/* 557 */     if (fluid.matchesType(Fluids.EMPTY)) {
/* 558 */       return world.getDimension().ultrawarm() ? (Fluid)Fluids.LAVA : (Fluid)Fluids.WATER;
/*     */     }
/* 560 */     return fluid;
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
/*     */   private static Optional<BlockPos> searchInDirection(WorldAccess world, BlockPos pos, Direction.AxisDirection direction, BiPredicate<BlockPos, BlockState> continuePredicate, Predicate<BlockState> stopPredicate, int range) {
/* 572 */     Direction direction2 = Direction.get(direction, Direction.Axis.Y);
/* 573 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/* 575 */     for (int i = 1; i < range; i++) {
/* 576 */       mutable.move(direction2);
/* 577 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 578 */       if (stopPredicate.test(blockState)) {
/* 579 */         return Optional.of(mutable.toImmutable());
/*     */       }
/*     */       
/* 582 */       if (world.isOutOfHeightLimit(mutable.getY()) || !continuePredicate.test(mutable, blockState)) {
/* 583 */         return Optional.empty();
/*     */       }
/*     */     } 
/*     */     
/* 587 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canDripThrough(BlockView world, BlockPos pos, BlockState state)
/*     */   {
/* 597 */     if (state.isAir())
/* 598 */       return true; 
/* 599 */     if (state.isOpaqueFullCube())
/* 600 */       return false; 
/* 601 */     if (!state.getFluidState().isEmpty()) {
/* 602 */       return false;
/*     */     }
/* 604 */     VoxelShape voxelShape = state.getCollisionShape(world, pos);
/* 605 */     return !VoxelShapes.matchesAnywhere(DRIP_COLLISION_SHAPE, voxelShape, BooleanBiFunction.AND); } static final class DrippingFluid extends Record { final BlockPos pos; final Fluid fluid; final BlockState sourceState; DrippingFluid(BlockPos blockPos, Fluid fluid, BlockState blockState) { this.pos = blockPos; this.fluid = fluid; this.sourceState = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #605	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 605 */       //   0	7	0	this	Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid; } public BlockPos pos() { return this.pos; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #605	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #605	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/PointedDripstoneBlock$DrippingFluid;
/* 605 */       //   0	8	1	object	Ljava/lang/Object; } public Fluid fluid() { return this.fluid; } public BlockState sourceState() { return this.sourceState; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PointedDripstoneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */