/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.enums.DoorHinge;
/*     */ import net.minecraft.block.enums.DoubleBlockHalf;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DoorBlock extends Block {
/*     */   public static final MapCodec<DoorBlock> CODEC;
/*  43 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final EnumProperty<DoubleBlockHalf> HALF = Properties.DOUBLE_BLOCK_HALF; public static final EnumProperty<DoorHinge> HINGE = Properties.DOOR_HINGE; public static final BooleanProperty OPEN = Properties.OPEN; public static final BooleanProperty POWERED = Properties.POWERED; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 13.0D, 16.0D)); private final BlockSetType blockSetType; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(DoorBlock::getBlockSetType), (App)createSettingsCodec()).apply((Applicative)instance, DoorBlock::new)); }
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
/*     */   public MapCodec<? extends DoorBlock> getCodec() {
/*  56 */     return CODEC;
/*     */   }
/*     */   
/*     */   public DoorBlock(BlockSetType type, AbstractBlock.Settings settings) {
/*  60 */     super(settings.sounds(type.soundType()));
/*  61 */     this.blockSetType = type;
/*  62 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)OPEN, Boolean.valueOf(false))).with((Property)HINGE, (Comparable)DoorHinge.LEFT)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)HALF, (Comparable)DoubleBlockHalf.LOWER));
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
/*     */   public BlockSetType getBlockSetType() {
/*  74 */     return this.blockSetType;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  79 */     Direction direction = (Direction)state.get((Property)FACING);
/*  80 */     Direction direction2 = ((Boolean)state.get((Property)OPEN)).booleanValue() ? ((state.get((Property)HINGE) == DoorHinge.RIGHT) ? direction.rotateYCounterclockwise() : direction.rotateYClockwise()) : direction;
/*     */ 
/*     */     
/*  83 */     return SHAPES_BY_DIRECTION.get(direction2);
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
/*  97 */     DoubleBlockHalf doubleBlockHalf = (DoubleBlockHalf)state.get((Property)HALF);
/*  98 */     if (direction.getAxis() == Direction.Axis.Y) if (((doubleBlockHalf == DoubleBlockHalf.LOWER) ? true : false) == ((direction == Direction.UP) ? true : false)) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 103 */         if (neighborState.getBlock() instanceof DoorBlock && neighborState.get((Property)HALF) != doubleBlockHalf)
/* 104 */           return (BlockState)neighborState.with((Property)HALF, (Comparable)doubleBlockHalf); 
/* 105 */         return Blocks.AIR.getDefaultState();
/*     */       }  
/*     */     if (doubleBlockHalf == DoubleBlockHalf.LOWER && direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/*     */       return Blocks.AIR.getDefaultState(); 
/*     */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   } protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 111 */     if (explosion.canTriggerBlocks() && state.get((Property)HALF) == DoubleBlockHalf.LOWER && this.blockSetType.canOpenByWindCharge() && !((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 112 */       setOpen((Entity)null, (World)world, state, pos, !isOpen(state));
/*     */     }
/*     */     
/* 115 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 120 */     if (!world.isClient && (player.shouldSkipBlockDrops() || !player.canHarvest(state))) {
/* 121 */       TallPlantBlock.onBreakInCreative(world, pos, state, player);
/*     */     }
/*     */     
/* 124 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 129 */     switch (null.field_10947[type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 138 */     BlockPos blockPos = ctx.getBlockPos();
/* 139 */     World world = ctx.getWorld();
/* 140 */     if (blockPos.getY() < world.getTopYInclusive() && world.getBlockState(blockPos.up()).canReplace(ctx)) {
/* 141 */       boolean bl = (world.isReceivingRedstonePower(blockPos) || world.isReceivingRedstonePower(blockPos.up()));
/* 142 */       return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing())).with((Property)HINGE, (Comparable)getHinge(ctx))).with((Property)POWERED, Boolean.valueOf(bl))).with((Property)OPEN, Boolean.valueOf(bl))).with((Property)HALF, (Comparable)DoubleBlockHalf.LOWER);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/* 155 */     world.setBlockState(pos.up(), (BlockState)state.with((Property)HALF, (Comparable)DoubleBlockHalf.UPPER), 3);
/*     */   }
/*     */   
/*     */   private DoorHinge getHinge(ItemPlacementContext ctx) {
/* 159 */     World world = ctx.getWorld();
/* 160 */     BlockPos blockPos = ctx.getBlockPos();
/* 161 */     Direction direction = ctx.getHorizontalPlayerFacing();
/* 162 */     BlockPos blockPos2 = blockPos.up();
/* 163 */     Direction direction2 = direction.rotateYCounterclockwise();
/* 164 */     BlockPos blockPos3 = blockPos.offset(direction2);
/* 165 */     BlockState blockState = world.getBlockState(blockPos3);
/* 166 */     BlockPos blockPos4 = blockPos2.offset(direction2);
/* 167 */     BlockState blockState2 = world.getBlockState(blockPos4);
/* 168 */     Direction direction3 = direction.rotateYClockwise();
/* 169 */     BlockPos blockPos5 = blockPos.offset(direction3);
/* 170 */     BlockState blockState3 = world.getBlockState(blockPos5);
/* 171 */     BlockPos blockPos6 = blockPos2.offset(direction3);
/* 172 */     BlockState blockState4 = world.getBlockState(blockPos6);
/*     */ 
/*     */ 
/*     */     
/* 176 */     int i = (blockState.isFullCube((BlockView)world, blockPos3) ? -1 : 0) + (blockState2.isFullCube((BlockView)world, blockPos4) ? -1 : 0) + (blockState3.isFullCube((BlockView)world, blockPos5) ? 1 : 0) + (blockState4.isFullCube((BlockView)world, blockPos6) ? 1 : 0);
/* 177 */     boolean bl = (blockState.getBlock() instanceof DoorBlock && blockState.get((Property)HALF) == DoubleBlockHalf.LOWER);
/* 178 */     boolean bl2 = (blockState3.getBlock() instanceof DoorBlock && blockState3.get((Property)HALF) == DoubleBlockHalf.LOWER);
/* 179 */     if ((bl && !bl2) || i > 0)
/*     */     {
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
/* 191 */       return DoorHinge.RIGHT; }  if ((bl2 && !bl) || i < 0)
/*     */       return DoorHinge.LEFT;  int j = direction.getOffsetX();
/*     */     int k = direction.getOffsetZ();
/*     */     Vec3d vec3d = ctx.getHitPos();
/*     */     double d = vec3d.x - blockPos.getX();
/*     */     double e = vec3d.z - blockPos.getZ();
/* 197 */     return ((j < 0 && e < 0.5D) || (j > 0 && e > 0.5D) || (k < 0 && d > 0.5D) || (k > 0 && d < 0.5D)) ? DoorHinge.RIGHT : DoorHinge.LEFT; } protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { if (!this.blockSetType.canOpenByHand()) {
/* 198 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 200 */     state = (BlockState)state.cycle((Property)OPEN);
/* 201 */     world.setBlockState(pos, state, 10);
/* 202 */     playOpenCloseSound((Entity)player, world, pos, ((Boolean)state.get((Property)OPEN)).booleanValue());
/* 203 */     world.emitGameEvent((Entity)player, isOpen(state) ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/* 204 */     return (ActionResult)ActionResult.SUCCESS; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOpen(BlockState state) {
/* 209 */     return ((Boolean)state.get((Property)OPEN)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setOpen(@Nullable Entity entity, World world, BlockState state, BlockPos pos, boolean open) {
/* 213 */     if (!state.isOf(this) || ((Boolean)state.get((Property)OPEN)).booleanValue() == open)
/* 214 */       return;  world.setBlockState(pos, (BlockState)state.with((Property)OPEN, Boolean.valueOf(open)), 10);
/* 215 */     playOpenCloseSound(entity, world, pos, open);
/* 216 */     world.emitGameEvent(entity, open ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 222 */     boolean bl = (world.isReceivingRedstonePower(pos) || world.isReceivingRedstonePower(pos.offset((state.get((Property)HALF) == DoubleBlockHalf.LOWER) ? Direction.UP : Direction.DOWN)));
/*     */     
/* 224 */     if (!getDefaultState().isOf(sourceBlock) && bl != ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 225 */       if (bl != ((Boolean)state.get((Property)OPEN)).booleanValue()) {
/* 226 */         playOpenCloseSound((Entity)null, world, pos, bl);
/* 227 */         world.emitGameEvent(null, bl ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/*     */       } 
/*     */       
/* 230 */       world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)POWERED, Boolean.valueOf(bl))).with((Property)OPEN, Boolean.valueOf(bl)), 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 236 */     BlockPos blockPos = pos.down();
/* 237 */     BlockState blockState = world.getBlockState(blockPos);
/* 238 */     return (state.get((Property)HALF) == DoubleBlockHalf.LOWER) ? blockState.isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP) : blockState.isOf(this);
/*     */   }
/*     */   
/*     */   private void playOpenCloseSound(@Nullable Entity entity, World world, BlockPos pos, boolean open) {
/* 242 */     world.playSound(entity, pos, open ? this.blockSetType.doorOpen() : this.blockSetType.doorClose(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 249 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 254 */     return (mirror == BlockMirror.NONE) ? state : (BlockState)state.rotate(mirror.getRotation((Direction)state.get((Property)FACING))).cycle((Property)HINGE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected long getRenderingSeed(BlockState state, BlockPos pos) {
/* 259 */     return MathHelper.hashCode(pos.getX(), pos.down((state.get((Property)HALF) == DoubleBlockHalf.LOWER) ? 0 : 1).getY(), pos.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 264 */     builder.add(new Property[] { (Property)HALF, (Property)FACING, (Property)OPEN, (Property)HINGE, (Property)POWERED });
/*     */   }
/*     */   
/*     */   public static boolean canOpenByHand(World world, BlockPos pos) {
/* 268 */     return canOpenByHand(world.getBlockState(pos));
/*     */   }
/*     */   
/*     */   public static boolean canOpenByHand(BlockState state) {
/* 272 */     Block block = state.getBlock(); if (block instanceof DoorBlock) { DoorBlock doorBlock = (DoorBlock)block; if (doorBlock.getBlockSetType().canOpenByHand()); }  return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DoorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */