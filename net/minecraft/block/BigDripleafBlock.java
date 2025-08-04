/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.Tilt;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class BigDripleafBlock
/*     */   extends HorizontalFacingBlock
/*     */   implements Fertilizable, Waterloggable
/*     */ {
/*     */   public static final MapCodec<BigDripleafBlock> CODEC = createCodec(BigDripleafBlock::new);
/*     */   private static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final EnumProperty<Tilt> TILT = Properties.TILT;
/*     */   private static final int field_31015 = -1;
/*     */   private static final Object2IntMap<Tilt> NEXT_TILT_DELAYS;
/*     */   private static final int field_31016 = 5;
/*     */   private static final int field_31018 = 11;
/*     */   private static final int field_31019 = 13;
/*     */   private static final Map<Tilt, VoxelShape> SHAPES_BY_TILT = Maps.newEnumMap(Map.of(Tilt.NONE, Block.createColumnShape(16.0D, 11.0D, 15.0D), Tilt.UNSTABLE, Block.createColumnShape(16.0D, 11.0D, 15.0D), Tilt.PARTIAL, Block.createColumnShape(16.0D, 11.0D, 13.0D), Tilt.FULL, VoxelShapes.empty()));
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   
/*     */   public MapCodec<BigDripleafBlock> getCodec() {
/*  74 */     return CODEC;
/*     */   }
/*     */   
/*     */   public BigDripleafBlock(AbstractBlock.Settings settings) {
/*  78 */     super(settings);
/*  79 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)TILT, (Comparable)Tilt.NONE));
/*  80 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  84 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createColumnShape(6.0D, 0.0D, 13.0D).offset(0.0D, 0.0D, 0.25D).simplify());
/*     */     
/*  86 */     return createShapeFunction(state -> VoxelShapes.union(SHAPES_BY_TILT.get(state.get((Property)TILT)), (VoxelShape)map.get(state.get((Property)FACING))), (Property<?>[])new Property[] { (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public static void grow(WorldAccess world, Random random, BlockPos pos, Direction direction) {
/*  91 */     int i = MathHelper.nextInt(random, 2, 5);
/*  92 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*  93 */     int j = 0;
/*     */     
/*  95 */     while (j < i && canGrowInto((HeightLimitView)world, (BlockPos)mutable, world.getBlockState((BlockPos)mutable))) {
/*  96 */       j++;
/*  97 */       mutable.move(Direction.UP);
/*     */     } 
/*     */     
/* 100 */     int k = pos.getY() + j - 1;
/* 101 */     mutable.setY(pos.getY());
/*     */     
/* 103 */     while (mutable.getY() < k) {
/* 104 */       BigDripleafStemBlock.placeStemAt(world, (BlockPos)mutable, world.getFluidState((BlockPos)mutable), direction);
/* 105 */       mutable.move(Direction.UP);
/*     */     } 
/*     */     
/* 108 */     placeDripleafAt(world, (BlockPos)mutable, world.getFluidState((BlockPos)mutable), direction);
/*     */   }
/*     */   
/*     */   private static boolean canGrowInto(BlockState state) {
/* 112 */     return (state.isAir() || state.isOf(Blocks.WATER) || state.isOf(Blocks.SMALL_DRIPLEAF));
/*     */   }
/*     */   
/*     */   protected static boolean canGrowInto(HeightLimitView world, BlockPos pos, BlockState state) {
/* 116 */     return (!world.isOutOfHeightLimit(pos) && canGrowInto(state));
/*     */   }
/*     */   
/*     */   protected static boolean placeDripleafAt(WorldAccess world, BlockPos pos, FluidState fluidState, Direction direction) {
/* 120 */     BlockState blockState = (BlockState)((BlockState)Blocks.BIG_DRIPLEAF.getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(fluidState.isEqualAndStill((Fluid)Fluids.WATER)))).with((Property)FACING, (Comparable)direction);
/* 121 */     return world.setBlockState(pos, blockState, 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 126 */     changeTilt(state, world, hit.getBlockPos(), Tilt.FULL, SoundEvents.BLOCK_BIG_DRIPLEAF_TILT_DOWN);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 131 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 136 */     BlockPos blockPos = pos.down();
/* 137 */     BlockState blockState = world.getBlockState(blockPos);
/* 138 */     return (blockState.isOf(this) || blockState.isOf(Blocks.BIG_DRIPLEAF_STEM) || blockState.isIn(BlockTags.BIG_DRIPLEAF_PLACEABLE));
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
/* 152 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos)) {
/* 153 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 155 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 156 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 159 */     if (direction == Direction.UP && neighborState.isOf(this))
/* 160 */       return Blocks.BIG_DRIPLEAF_STEM.getStateWithProperties(state); 
/* 161 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 167 */     BlockState blockState = world.getBlockState(pos.up());
/* 168 */     return canGrowInto(blockState);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 178 */     BlockPos blockPos = pos.up();
/* 179 */     BlockState blockState = world.getBlockState(blockPos);
/* 180 */     if (canGrowInto((HeightLimitView)world, blockPos, blockState)) {
/* 181 */       Direction direction = (Direction)state.get((Property)FACING);
/* 182 */       BigDripleafStemBlock.placeStemAt((WorldAccess)world, pos, state.getFluidState(), direction);
/* 183 */       placeDripleafAt((WorldAccess)world, blockPos, blockState.getFluidState(), direction);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 189 */     if (world.isClient)
/* 190 */       return;  if (state.get((Property)TILT) == Tilt.NONE && isEntityAbove(pos, entity) && !world.isReceivingRedstonePower(pos)) {
/* 191 */       changeTilt(state, world, pos, Tilt.UNSTABLE, (SoundEvent)null);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 198 */     if (world.isReceivingRedstonePower(pos)) {
/* 199 */       resetTilt(state, (World)world, pos); return;
/*     */     } 
/* 201 */     Tilt tilt = (Tilt)state.get((Property)TILT);
/* 202 */     if (tilt == Tilt.UNSTABLE) {
/* 203 */       changeTilt(state, (World)world, pos, Tilt.PARTIAL, SoundEvents.BLOCK_BIG_DRIPLEAF_TILT_DOWN);
/* 204 */     } else if (tilt == Tilt.PARTIAL) {
/* 205 */       changeTilt(state, (World)world, pos, Tilt.FULL, SoundEvents.BLOCK_BIG_DRIPLEAF_TILT_DOWN);
/* 206 */     } else if (tilt == Tilt.FULL) {
/* 207 */       resetTilt(state, (World)world, pos);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 214 */     if (world.isReceivingRedstonePower(pos)) {
/* 215 */       resetTilt(state, world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void playTiltSound(World world, BlockPos pos, SoundEvent soundEvent) {
/* 220 */     float f = MathHelper.nextBetween(world.random, 0.8F, 1.2F);
/* 221 */     world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, f);
/*     */   }
/*     */   
/*     */   private static boolean isEntityAbove(BlockPos pos, Entity entity) {
/* 225 */     return (entity.isOnGround() && (entity.getPos()).y > (pos.getY() + 0.6875F));
/*     */   }
/*     */   
/*     */   private void changeTilt(BlockState state, World world, BlockPos pos, Tilt tilt, @Nullable SoundEvent sound) {
/* 229 */     changeTilt(state, world, pos, tilt);
/* 230 */     if (sound != null) {
/* 231 */       playTiltSound(world, pos, sound);
/*     */     }
/*     */     
/* 234 */     int i = NEXT_TILT_DELAYS.getInt(tilt);
/* 235 */     if (i != -1) {
/* 236 */       world.scheduleBlockTick(pos, this, i);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void resetTilt(BlockState state, World world, BlockPos pos) {
/* 241 */     changeTilt(state, world, pos, Tilt.NONE);
/* 242 */     if (state.get((Property)TILT) != Tilt.NONE) {
/* 243 */       playTiltSound(world, pos, SoundEvents.BLOCK_BIG_DRIPLEAF_TILT_UP);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void changeTilt(BlockState state, World world, BlockPos pos, Tilt tilt) {
/* 248 */     Tilt tilt2 = (Tilt)state.get((Property)TILT);
/* 249 */     world.setBlockState(pos, (BlockState)state.with((Property)TILT, (Comparable)tilt), 2);
/* 250 */     if (tilt.isStable() && tilt != tilt2) {
/* 251 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 257 */     return SHAPES_BY_TILT.get(state.get((Property)TILT));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 262 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 267 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().down());
/* 268 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 269 */     boolean bl = (blockState.isOf(Blocks.BIG_DRIPLEAF) || blockState.isOf(Blocks.BIG_DRIPLEAF_STEM));
/* 270 */     return (BlockState)((BlockState)getDefaultState()
/* 271 */       .with((Property)WATERLOGGED, Boolean.valueOf(fluidState.isEqualAndStill((Fluid)Fluids.WATER))))
/* 272 */       .with((Property)FACING, bl ? blockState.get((Property)FACING) : (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 277 */     builder.add(new Property[] { (Property)WATERLOGGED, (Property)FACING, (Property)TILT });
/*     */   }
/*     */   
/*     */   static {
/*     */     NEXT_TILT_DELAYS = (Object2IntMap<Tilt>)Util.make(new Object2IntArrayMap(), delays -> {
/*     */           delays.defaultReturnValue(-1);
/*     */           delays.put(Tilt.UNSTABLE, 10);
/*     */           delays.put(Tilt.PARTIAL, 10);
/*     */           delays.put(Tilt.FULL, 100);
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BigDripleafBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */