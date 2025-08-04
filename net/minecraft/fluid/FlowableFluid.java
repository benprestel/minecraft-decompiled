/*     */ package net.minecraft.fluid;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FluidFillable;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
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
/*     */ public abstract class FlowableFluid
/*     */   extends Fluid
/*     */ {
/*     */   public static final BooleanProperty FALLING = Properties.FALLING;
/*     */   public static final IntProperty LEVEL = Properties.LEVEL_1_8;
/*     */   private static final int field_31726 = 200;
/*     */   private static final ThreadLocal<Object2ByteLinkedOpenHashMap<NeighborGroup>> field_15901;
/*     */   private final Map<FluidState, VoxelShape> shapeCache = Maps.newIdentityHashMap();
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
/*  55 */     builder.add(new Property[] { (Property)FALLING });
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getVelocity(BlockView world, BlockPos pos, FluidState state) {
/*  60 */     double d = 0.0D;
/*  61 */     double e = 0.0D;
/*  62 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  64 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*  65 */       mutable.set((Vec3i)pos, direction);
/*  66 */       FluidState fluidState = world.getFluidState((BlockPos)mutable);
/*  67 */       if (!isEmptyOrThis(fluidState))
/*  68 */         continue;  float f = fluidState.getHeight();
/*  69 */       float g = 0.0F;
/*  70 */       if (f == 0.0F) {
/*  71 */         if (!world.getBlockState((BlockPos)mutable).blocksMovement()) {
/*  72 */           BlockPos blockPos = mutable.down();
/*  73 */           FluidState fluidState2 = world.getFluidState(blockPos);
/*  74 */           if (isEmptyOrThis(fluidState2)) {
/*  75 */             f = fluidState2.getHeight();
/*  76 */             if (f > 0.0F) {
/*  77 */               g = state.getHeight() - f - 0.8888889F;
/*     */             }
/*     */           } 
/*     */         } 
/*  81 */       } else if (f > 0.0F) {
/*  82 */         g = state.getHeight() - f;
/*     */       } 
/*     */       
/*  85 */       if (g != 0.0F) {
/*  86 */         d += (direction.getOffsetX() * g);
/*  87 */         e += (direction.getOffsetZ() * g);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  92 */     Vec3d vec3d = new Vec3d(d, 0.0D, e);
/*  93 */     if (((Boolean)state.get((Property)FALLING)).booleanValue()) {
/*  94 */       for (Direction direction2 : Direction.Type.HORIZONTAL) {
/*  95 */         mutable.set((Vec3i)pos, direction2);
/*  96 */         if (isFlowBlocked(world, (BlockPos)mutable, direction2) || isFlowBlocked(world, mutable.up(), direction2)) {
/*  97 */           vec3d = vec3d.normalize().add(0.0D, -6.0D, 0.0D);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 103 */     return vec3d.normalize();
/*     */   }
/*     */   
/*     */   private boolean isEmptyOrThis(FluidState state) {
/* 107 */     return (state.isEmpty() || state.getFluid().matchesType(this));
/*     */   }
/*     */   
/*     */   protected boolean isFlowBlocked(BlockView world, BlockPos pos, Direction direction) {
/* 111 */     BlockState blockState = world.getBlockState(pos);
/* 112 */     FluidState fluidState = world.getFluidState(pos);
/* 113 */     if (fluidState.getFluid().matchesType(this))
/* 114 */       return false; 
/* 115 */     if (direction == Direction.UP) {
/* 116 */       return true;
/*     */     }
/* 118 */     return (blockState.getBlock() instanceof net.minecraft.block.IceBlock) ? false : blockState.isSideSolidFullSquare(world, pos, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tryFlow(ServerWorld world, BlockPos fluidPos, BlockState blockState, FluidState fluidState) {
/* 123 */     if (fluidState.isEmpty())
/* 124 */       return;  BlockPos blockPos = fluidPos.down();
/* 125 */     BlockState blockState2 = world.getBlockState(blockPos);
/* 126 */     FluidState fluidState2 = blockState2.getFluidState();
/* 127 */     if (canFlowThrough((BlockView)world, fluidPos, blockState, Direction.DOWN, blockPos, blockState2, fluidState2)) {
/* 128 */       FluidState fluidState3 = getUpdatedState(world, blockPos, blockState2);
/* 129 */       Fluid fluid = fluidState3.getFluid();
/* 130 */       if (fluidState2.canBeReplacedWith((BlockView)world, blockPos, fluid, Direction.DOWN) && canFillWithFluid((BlockView)world, blockPos, blockState2, fluid)) {
/* 131 */         flow((WorldAccess)world, blockPos, blockState2, Direction.DOWN, fluidState3);
/* 132 */         if (countNeighboringSources((WorldView)world, fluidPos) >= 3) {
/* 133 */           flowToSides(world, fluidPos, fluidState, blockState);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/* 140 */     if (fluidState.isStill() || !canFlowDownTo((BlockView)world, fluidPos, blockState, blockPos, blockState2)) {
/* 141 */       flowToSides(world, fluidPos, fluidState, blockState);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void flowToSides(ServerWorld world, BlockPos pos, FluidState fluidState, BlockState blockState) {
/* 147 */     int i = fluidState.getLevel() - getLevelDecreasePerBlock((WorldView)world);
/* 148 */     if (((Boolean)fluidState.get((Property)FALLING)).booleanValue()) {
/* 149 */       i = 7;
/*     */     }
/*     */     
/* 152 */     if (i <= 0)
/* 153 */       return;  Map<Direction, FluidState> map = getSpread(world, pos, blockState);
/*     */     
/* 155 */     for (Map.Entry<Direction, FluidState> entry : map.entrySet()) {
/* 156 */       Direction direction = entry.getKey();
/* 157 */       FluidState fluidState2 = entry.getValue();
/* 158 */       BlockPos blockPos = pos.offset(direction);
/* 159 */       flow((WorldAccess)world, blockPos, world.getBlockState(blockPos), direction, fluidState2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getUpdatedState(ServerWorld world, BlockPos pos, BlockState state) {
/* 165 */     int i = 0;
/* 166 */     int j = 0;
/* 167 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 169 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 170 */       BlockPos.Mutable mutable2 = mutable.set((Vec3i)pos, direction);
/* 171 */       BlockState blockState = world.getBlockState((BlockPos)mutable2);
/* 172 */       FluidState fluidState = blockState.getFluidState();
/* 173 */       if (fluidState.getFluid().matchesType(this) && receivesFlow(direction, (BlockView)world, pos, state, (BlockPos)mutable2, blockState)) {
/* 174 */         if (fluidState.isStill()) {
/* 175 */           j++;
/*     */         }
/*     */         
/* 178 */         i = Math.max(i, fluidState.getLevel());
/*     */       } 
/*     */     } 
/*     */     
/* 182 */     if (j >= 2 && isInfinite(world)) {
/* 183 */       BlockState blockState2 = world.getBlockState((BlockPos)mutable.set((Vec3i)pos, Direction.DOWN));
/* 184 */       FluidState fluidState2 = blockState2.getFluidState();
/* 185 */       if (blockState2.isSolid() || isMatchingAndStill(fluidState2)) {
/* 186 */         return getStill(false);
/*     */       }
/*     */     } 
/*     */     
/* 190 */     BlockPos.Mutable mutable1 = mutable.set((Vec3i)pos, Direction.UP);
/* 191 */     BlockState blockState3 = world.getBlockState((BlockPos)mutable1);
/* 192 */     FluidState fluidState3 = blockState3.getFluidState();
/* 193 */     if (!fluidState3.isEmpty() && fluidState3.getFluid().matchesType(this) && receivesFlow(Direction.UP, (BlockView)world, pos, state, (BlockPos)mutable1, blockState3)) {
/* 194 */       return getFlowing(8, true);
/*     */     }
/* 196 */     int k = i - getLevelDecreasePerBlock((WorldView)world);
/* 197 */     return (k <= 0) ? Fluids.EMPTY.getDefaultState() : getFlowing(k, false);
/*     */   }
/*     */   private static boolean receivesFlow(Direction face, BlockView world, BlockPos pos, BlockState state, BlockPos fromPos, BlockState fromState) {
/*     */     Object2ByteLinkedOpenHashMap<NeighborGroup> object2ByteLinkedOpenHashMap;
/*     */     NeighborGroup neighborGroup;
/* 202 */     VoxelShape voxelShape = fromState.getCollisionShape(world, fromPos);
/* 203 */     if (voxelShape == VoxelShapes.fullCube()) {
/* 204 */       return false;
/*     */     }
/* 206 */     VoxelShape voxelShape2 = state.getCollisionShape(world, pos);
/* 207 */     if (voxelShape2 == VoxelShapes.fullCube())
/* 208 */       return false; 
/* 209 */     if (voxelShape2 == VoxelShapes.empty() && voxelShape == VoxelShapes.empty()) {
/* 210 */       return true;
/*     */     }
/*     */     
/* 213 */     if (state.getBlock().hasDynamicBounds() || fromState.getBlock().hasDynamicBounds()) {
/*     */ 
/*     */       
/* 216 */       object2ByteLinkedOpenHashMap = null;
/*     */     } else {
/*     */       object2ByteLinkedOpenHashMap = field_15901.get();
/*     */     } 
/* 220 */     if (object2ByteLinkedOpenHashMap != null) {
/* 221 */       neighborGroup = new NeighborGroup(state, fromState, face);
/* 222 */       byte b = object2ByteLinkedOpenHashMap.getAndMoveToFirst(neighborGroup);
/* 223 */       if (b != Byte.MAX_VALUE) {
/* 224 */         return (b != 0);
/*     */       }
/*     */     } else {
/* 227 */       neighborGroup = null;
/*     */     } 
/*     */     
/* 230 */     boolean bl = !VoxelShapes.adjacentSidesCoverSquare(voxelShape2, voxelShape, face);
/* 231 */     if (object2ByteLinkedOpenHashMap != null) {
/* 232 */       if (object2ByteLinkedOpenHashMap.size() == 200) {
/* 233 */         object2ByteLinkedOpenHashMap.removeLastByte();
/*     */       }
/*     */       
/* 236 */       object2ByteLinkedOpenHashMap.putAndMoveToFirst(neighborGroup, (byte)(bl ? 1 : 0));
/*     */     } 
/*     */     
/* 239 */     return bl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FluidState getFlowing(int level, boolean falling) {
/* 247 */     return (FluidState)((FluidState)getFlowing().getDefaultState().with((Property)LEVEL, Integer.valueOf(level))).with((Property)FALLING, Boolean.valueOf(falling));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FluidState getStill(boolean falling) {
/* 253 */     return (FluidState)getStill().getDefaultState().with((Property)FALLING, Boolean.valueOf(falling));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void flow(WorldAccess world, BlockPos pos, BlockState state, Direction direction, FluidState fluidState) {
/* 259 */     Block block = state.getBlock(); if (block instanceof FluidFillable) { FluidFillable fluidFillable = (FluidFillable)block;
/* 260 */       fluidFillable.tryFillWithFluid(world, pos, state, fluidState); }
/*     */     else
/* 262 */     { if (!state.isAir()) {
/* 263 */         beforeBreakingBlock(world, pos, state);
/*     */       }
/*     */       
/* 266 */       world.setBlockState(pos, fluidState.getBlockState(), 3); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getMinFlowDownDistance(WorldView world, BlockPos pos, int i, Direction direction, BlockState state, SpreadCache spreadCache) {
/* 276 */     int j = 1000;
/*     */     
/* 278 */     for (Direction direction2 : Direction.Type.HORIZONTAL) {
/* 279 */       if (direction2 == direction)
/* 280 */         continue;  BlockPos blockPos = pos.offset(direction2);
/* 281 */       BlockState blockState = spreadCache.getBlockState(blockPos);
/* 282 */       FluidState fluidState = blockState.getFluidState();
/* 283 */       if (canFlowThrough((BlockView)world, getFlowing(), pos, state, direction2, blockPos, blockState, fluidState)) {
/* 284 */         if (spreadCache.canFlowDownTo(blockPos)) {
/* 285 */           return i;
/*     */         }
/*     */         
/* 288 */         if (i < getMaxFlowDistance(world)) {
/* 289 */           int k = getMinFlowDownDistance(world, blockPos, i + 1, direction2.getOpposite(), blockState, spreadCache);
/* 290 */           if (k < j) {
/* 291 */             j = k;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 298 */     return j;
/*     */   }
/*     */   
/*     */   boolean canFlowDownTo(BlockView world, BlockPos pos, BlockState state, BlockPos fromPos, BlockState fromState) {
/* 302 */     if (!receivesFlow(Direction.DOWN, world, pos, state, fromPos, fromState)) {
/* 303 */       return false;
/*     */     }
/* 305 */     return fromState.getFluidState().getFluid().matchesType(this) ? true : canFill(world, fromPos, fromState, getFlowing());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean canFlowThrough(BlockView world, Fluid fluid, BlockPos pos, BlockState state, Direction face, BlockPos fromPos, BlockState fromState, FluidState fluidState) {
/* 312 */     return (canFlowThrough(world, pos, state, face, fromPos, fromState, fluidState) && canFillWithFluid(world, fromPos, fromState, fluid));
/*     */   }
/*     */   
/*     */   private boolean canFlowThrough(BlockView world, BlockPos pos, BlockState state, Direction face, BlockPos fromPos, BlockState fromState, FluidState fluidState) {
/* 316 */     return (!isMatchingAndStill(fluidState) && canFill(fromState) && receivesFlow(face, world, pos, state, fromPos, fromState));
/*     */   }
/*     */   
/*     */   private boolean isMatchingAndStill(FluidState state) {
/* 320 */     return (state.getFluid().matchesType(this) && state.isStill());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int countNeighboringSources(WorldView world, BlockPos pos) {
/* 329 */     int i = 0;
/*     */     
/* 331 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 332 */       BlockPos blockPos = pos.offset(direction);
/* 333 */       FluidState fluidState = world.getFluidState(blockPos);
/* 334 */       if (isMatchingAndStill(fluidState)) {
/* 335 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 339 */     return i;
/*     */   }
/*     */   
/*     */   protected Map<Direction, FluidState> getSpread(ServerWorld world, BlockPos pos, BlockState state) {
/* 343 */     int i = 1000;
/* 344 */     Map<Direction, FluidState> map = Maps.newEnumMap(Direction.class);
/* 345 */     SpreadCache spreadCache = null;
/*     */     
/* 347 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 348 */       int j; BlockPos blockPos = pos.offset(direction);
/* 349 */       BlockState blockState = world.getBlockState(blockPos);
/* 350 */       FluidState fluidState = blockState.getFluidState();
/* 351 */       if (!canFlowThrough((BlockView)world, pos, state, direction, blockPos, blockState, fluidState))
/* 352 */         continue;  FluidState fluidState2 = getUpdatedState(world, blockPos, blockState);
/* 353 */       if (!canFillWithFluid((BlockView)world, blockPos, blockState, fluidState2.getFluid()))
/* 354 */         continue;  if (spreadCache == null) {
/* 355 */         spreadCache = new SpreadCache(this, (BlockView)world, pos);
/*     */       }
/*     */ 
/*     */       
/* 359 */       if (spreadCache.canFlowDownTo(blockPos)) {
/* 360 */         j = 0;
/*     */       } else {
/* 362 */         j = getMinFlowDownDistance((WorldView)world, blockPos, 1, direction.getOpposite(), blockState, spreadCache);
/*     */       } 
/*     */       
/* 365 */       if (j < i) {
/* 366 */         map.clear();
/*     */       }
/*     */       
/* 369 */       if (j <= i) {
/* 370 */         if (fluidState.canBeReplacedWith((BlockView)world, blockPos, fluidState2.getFluid(), direction)) {
/* 371 */           map.put(direction, fluidState2);
/*     */         }
/*     */         
/* 374 */         i = j;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 380 */     return map;
/*     */   }
/*     */   
/*     */   private static boolean canFill(BlockState state) {
/* 384 */     Block block = state.getBlock();
/* 385 */     if (block instanceof FluidFillable) {
/* 386 */       return true;
/*     */     }
/* 388 */     if (state.blocksMovement())
/* 389 */       return false; 
/* 390 */     return (!(block instanceof net.minecraft.block.DoorBlock) && 
/* 391 */       !state.isIn(BlockTags.SIGNS) && 
/* 392 */       !state.isOf(Blocks.LADDER) && 
/* 393 */       !state.isOf(Blocks.SUGAR_CANE) && 
/* 394 */       !state.isOf(Blocks.BUBBLE_COLUMN) && 
/* 395 */       !state.isOf(Blocks.NETHER_PORTAL) && 
/* 396 */       !state.isOf(Blocks.END_PORTAL) && 
/* 397 */       !state.isOf(Blocks.END_GATEWAY) && 
/* 398 */       !state.isOf(Blocks.STRUCTURE_VOID));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canFill(BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 403 */     return (canFill(state) && canFillWithFluid(world, pos, state, fluid));
/*     */   }
/*     */   
/*     */   private static boolean canFillWithFluid(BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 407 */     Block block = state.getBlock(); if (block instanceof FluidFillable) { FluidFillable fluidFillable = (FluidFillable)block; return fluidFillable.canFillWithFluid(null, world, pos, state, fluid); }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getNextTickDelay(World world, BlockPos pos, FluidState oldState, FluidState newState) {
/* 413 */     return getTickRate((WorldView)world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onScheduledTick(ServerWorld world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/* 418 */     if (!fluidState.isStill()) {
/* 419 */       FluidState fluidState2 = getUpdatedState(world, pos, world.getBlockState(pos));
/* 420 */       int i = getNextTickDelay((World)world, pos, fluidState, fluidState2);
/* 421 */       if (fluidState2.isEmpty()) {
/* 422 */         fluidState = fluidState2;
/* 423 */         blockState = Blocks.AIR.getDefaultState();
/* 424 */         world.setBlockState(pos, blockState, 3);
/* 425 */       } else if (fluidState2 != fluidState) {
/* 426 */         fluidState = fluidState2;
/* 427 */         blockState = fluidState.getBlockState();
/* 428 */         world.setBlockState(pos, blockState, 3);
/* 429 */         world.scheduleFluidTick(pos, fluidState.getFluid(), i);
/*     */       } 
/*     */     } 
/*     */     
/* 433 */     tryFlow(world, pos, blockState, fluidState);
/*     */   }
/*     */   
/*     */   protected static int getBlockStateLevel(FluidState state) {
/* 437 */     return state.isStill() ? 0 : (8 - Math.min(state.getLevel(), 8) + (((Boolean)state.get((Property)FALLING)).booleanValue() ? 8 : 0));
/*     */   }
/*     */   
/*     */   private static boolean isFluidAboveEqual(FluidState state, BlockView world, BlockPos pos) {
/* 441 */     return state.getFluid().matchesType(world.getFluidState(pos.up()).getFluid());
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeight(FluidState state, BlockView world, BlockPos pos) {
/* 446 */     return isFluidAboveEqual(state, world, pos) ? 1.0F : state.getHeight(); }
/*     */   private static final class NeighborGroup extends Record {
/*     */     private final BlockState self;
/*     */     private final BlockState other;
/*     */     private final Direction facing;
/*     */     NeighborGroup(BlockState self, BlockState other, Direction facing) { this.self = self; this.other = other; this.facing = facing; } public boolean equals(Object o) { if (o instanceof NeighborGroup) { NeighborGroup neighborGroup = (NeighborGroup)o; if (this.self == neighborGroup.self && this.other == neighborGroup.other && this.facing == neighborGroup.facing); }  return false; } public int hashCode() { i = System.identityHashCode(this.self); i = 31 * i + System.identityHashCode(this.other); return 31 * i + this.facing.hashCode(); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/fluid/FlowableFluid$NeighborGroup;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 451 */       //   0	7	0	this	Lnet/minecraft/fluid/FlowableFluid$NeighborGroup; } public BlockState self() { return this.self; } public BlockState other() { return this.other; } public Direction facing() { return this.facing; } } public float getHeight(FluidState state) { return state.getLevel() / 9.0F; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VoxelShape getShape(FluidState state, BlockView world, BlockPos pos) {
/* 459 */     if (state.getLevel() == 9 && isFluidAboveEqual(state, world, pos)) {
/* 460 */       return VoxelShapes.fullCube();
/*     */     }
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
/* 510 */     return this.shapeCache.computeIfAbsent(state, state2 -> VoxelShapes.cuboid(0.0D, 0.0D, 0.0D, 1.0D, state2.getHeight(blockView, blockPos), 1.0D)); } protected class SpreadCache { private short pack(BlockPos pos) { int i = pos.getX() - this.startPos.getX(); int j = pos.getZ() - this.startPos.getZ(); return (short)((i + 128 & 0xFF) << 8 | j + 128 & 0xFF); }
/*     */ 
/*     */     
/*     */     private final BlockView world;
/*     */     private final BlockPos startPos;
/*     */     private final Short2ObjectMap<BlockState> stateCache;
/*     */     private final Short2BooleanMap flowDownCache;
/*     */     
/*     */     SpreadCache(FlowableFluid flowableFluid, BlockView world, BlockPos startPos) {
/*     */       this.stateCache = (Short2ObjectMap<BlockState>)new Short2ObjectOpenHashMap();
/*     */       this.flowDownCache = (Short2BooleanMap)new Short2BooleanOpenHashMap();
/*     */       this.world = world;
/*     */       this.startPos = startPos;
/*     */     }
/*     */     
/*     */     public BlockState getBlockState(BlockPos pos) {
/*     */       return getBlockState(pos, pack(pos));
/*     */     }
/*     */     
/*     */     private BlockState getBlockState(BlockPos pos, short packed) {
/*     */       return (BlockState)this.stateCache.computeIfAbsent(packed, packedPos -> this.world.getBlockState(blockPos));
/*     */     }
/*     */     
/*     */     public boolean canFlowDownTo(BlockPos pos) {
/*     */       return this.flowDownCache.computeIfAbsent(pack(pos), packed -> {
/*     */             BlockState blockState = getBlockState(blockPos, packed);
/*     */             BlockPos blockPos2 = blockPos.down();
/*     */             BlockState blockState2 = this.world.getBlockState(blockPos2);
/*     */             return this.field_52659.canFlowDownTo(this.world, blockPos, blockState, blockPos2, blockState2);
/*     */           });
/*     */     } }
/*     */ 
/*     */   
/*     */   public abstract Fluid getFlowing();
/*     */   
/*     */   public abstract Fluid getStill();
/*     */   
/*     */   protected abstract boolean isInfinite(ServerWorld paramServerWorld);
/*     */   
/*     */   protected abstract void beforeBreakingBlock(WorldAccess paramWorldAccess, BlockPos paramBlockPos, BlockState paramBlockState);
/*     */   
/*     */   protected abstract int getMaxFlowDistance(WorldView paramWorldView);
/*     */   
/*     */   protected abstract int getLevelDecreasePerBlock(WorldView paramWorldView);
/*     */   
/*     */   public abstract int getLevel(FluidState paramFluidState);
/*     */   
/*     */   static {
/*     */     field_15901 = ThreadLocal.withInitial(() -> {
/*     */           Object2ByteLinkedOpenHashMap<NeighborGroup> object2ByteLinkedOpenHashMap = new Object2ByteLinkedOpenHashMap<NeighborGroup>(200) {
/*     */               protected void rehash(int i) {}
/*     */             };
/*     */           object2ByteLinkedOpenHashMap.defaultReturnValue(127);
/*     */           return (Supplier)object2ByteLinkedOpenHashMap;
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\FlowableFluid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */