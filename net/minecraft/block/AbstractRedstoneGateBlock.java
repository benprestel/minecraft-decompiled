/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RedstoneView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.TickPriority;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractRedstoneGateBlock
/*     */   extends HorizontalFacingBlock {
/*     */   protected AbstractRedstoneGateBlock(AbstractBlock.Settings settings) {
/*  29 */     super(settings);
/*     */   }
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 2.0D);
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractRedstoneGateBlock> getCodec();
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  37 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  42 */     BlockPos blockPos = pos.down();
/*  43 */     return canPlaceAbove(world, blockPos, world.getBlockState(blockPos));
/*     */   }
/*     */   
/*     */   protected boolean canPlaceAbove(WorldView world, BlockPos pos, BlockState state) {
/*  47 */     return state.isSideSolid((BlockView)world, pos, Direction.UP, SideShapeType.RIGID);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  52 */     if (isLocked((WorldView)world, pos, state))
/*  53 */       return;  boolean bl = ((Boolean)state.get((Property)POWERED)).booleanValue();
/*  54 */     boolean bl2 = hasPower((World)world, pos, state);
/*  55 */     if (bl && !bl2) {
/*  56 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)), 2);
/*  57 */     } else if (!bl) {
/*  58 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)), 2);
/*  59 */       if (!bl2) {
/*  60 */         world.scheduleBlockTick(pos, this, getUpdateDelayInternal(state), TickPriority.VERY_HIGH);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  68 */     return state.getWeakRedstonePower(world, pos, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  73 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  74 */       return 0;
/*     */     }
/*  76 */     return (state.get((Property)FACING) == direction) ? getOutputLevel(world, pos, state) : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  82 */     if (state.canPlaceAt((WorldView)world, pos)) {
/*  83 */       updatePowered(world, pos, state); return;
/*     */     } 
/*  85 */     BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
/*  86 */     dropStacks(state, (WorldAccess)world, pos, blockEntity);
/*  87 */     world.removeBlock(pos, false);
/*     */     
/*  89 */     for (Direction direction : Direction.values()) {
/*  90 */       world.updateNeighbors(pos.offset(direction), this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updatePowered(World world, BlockPos pos, BlockState state) {
/*  96 */     if (isLocked((WorldView)world, pos, state))
/*  97 */       return;  boolean bl = ((Boolean)state.get((Property)POWERED)).booleanValue();
/*  98 */     boolean bl2 = hasPower(world, pos, state);
/*  99 */     if (bl != bl2 && !world.getBlockTickScheduler().isTicking(pos, this)) {
/* 100 */       TickPriority tickPriority = TickPriority.HIGH;
/* 101 */       if (isTargetNotAligned((BlockView)world, pos, state)) {
/* 102 */         tickPriority = TickPriority.EXTREMELY_HIGH;
/* 103 */       } else if (bl) {
/* 104 */         tickPriority = TickPriority.VERY_HIGH;
/*     */       } 
/*     */       
/* 107 */       world.scheduleBlockTick(pos, this, getUpdateDelayInternal(state), tickPriority);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLocked(WorldView world, BlockPos pos, BlockState state) {
/* 113 */     return false;
/*     */   }
/*     */   
/*     */   protected boolean hasPower(World world, BlockPos pos, BlockState state) {
/* 117 */     return (getPower(world, pos, state) > 0);
/*     */   }
/*     */   
/*     */   protected int getPower(World world, BlockPos pos, BlockState state) {
/* 121 */     Direction direction = (Direction)state.get((Property)FACING);
/* 122 */     BlockPos blockPos = pos.offset(direction);
/* 123 */     int i = world.getEmittedRedstonePower(blockPos, direction);
/* 124 */     if (i >= 15) {
/* 125 */       return i;
/*     */     }
/* 127 */     BlockState blockState = world.getBlockState(blockPos);
/* 128 */     return Math.max(i, blockState.isOf(Blocks.REDSTONE_WIRE) ? ((Integer)blockState.get((Property)RedstoneWireBlock.POWER)).intValue() : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getMaxInputLevelSides(RedstoneView world, BlockPos pos, BlockState state) {
/* 133 */     Direction direction = (Direction)state.get((Property)FACING);
/* 134 */     Direction direction2 = direction.rotateYClockwise();
/* 135 */     Direction direction3 = direction.rotateYCounterclockwise();
/* 136 */     boolean bl = getSideInputFromGatesOnly();
/* 137 */     return Math.max(world.getEmittedRedstonePower(pos.offset(direction2), direction2, bl), world.getEmittedRedstonePower(pos.offset(direction3), direction3, bl));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 142 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 147 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/* 152 */     if (hasPower(world, pos, state)) {
/* 153 */       world.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 159 */     updateTarget(world, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 164 */     if (!moved) {
/* 165 */       updateTarget((World)world, pos, state);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void updateTarget(World world, BlockPos pos, BlockState state) {
/* 170 */     Direction direction = (Direction)state.get((Property)FACING);
/* 171 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/* 172 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, direction.getOpposite(), Direction.UP);
/* 173 */     world.updateNeighbor(blockPos, this, wireOrientation);
/* 174 */     world.updateNeighborsExcept(blockPos, this, direction, wireOrientation);
/*     */   }
/*     */   
/*     */   protected boolean getSideInputFromGatesOnly() {
/* 178 */     return false;
/*     */   }
/*     */   
/*     */   protected int getOutputLevel(BlockView world, BlockPos pos, BlockState state) {
/* 182 */     return 15;
/*     */   }
/*     */   
/*     */   public static boolean isRedstoneGate(BlockState state) {
/* 186 */     return state.getBlock() instanceof AbstractRedstoneGateBlock;
/*     */   }
/*     */   
/*     */   public boolean isTargetNotAligned(BlockView world, BlockPos pos, BlockState state) {
/* 190 */     Direction direction = ((Direction)state.get((Property)FACING)).getOpposite();
/* 191 */     BlockState blockState = world.getBlockState(pos.offset(direction));
/* 192 */     return (isRedstoneGate(blockState) && blockState.get((Property)FACING) != direction);
/*     */   }
/*     */   
/*     */   protected abstract int getUpdateDelayInternal(BlockState paramBlockState);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractRedstoneGateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */