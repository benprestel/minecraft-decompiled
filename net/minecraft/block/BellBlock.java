/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BellBlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.enums.Attachment;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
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
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BellBlock
/*     */   extends BlockWithEntity
/*     */ {
/*     */   public static final MapCodec<BellBlock> CODEC = createCodec(BellBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final EnumProperty<Attachment> ATTACHMENT = Properties.ATTACHMENT;
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   private static final VoxelShape BELL_SHAPE = VoxelShapes.union(Block.createColumnShape(6.0D, 6.0D, 13.0D), Block.createColumnShape(8.0D, 4.0D, 6.0D));
/*     */   private static final VoxelShape CEILING_SHAPE = VoxelShapes.union(BELL_SHAPE, Block.createColumnShape(2.0D, 13.0D, 16.0D));
/*     */   private static final Map<Direction.Axis, VoxelShape> FLOOR_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(Block.createCuboidShape(16.0D, 16.0D, 8.0D));
/*     */   private static final Map<Direction.Axis, VoxelShape> DOUBLE_WALL_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(VoxelShapes.union(BELL_SHAPE, Block.createColumnShape(2.0D, 16.0D, 13.0D, 15.0D)));
/*     */   private static final Map<Direction, VoxelShape> SINGLE_WALL_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.union(BELL_SHAPE, Block.createCuboidZShape(2.0D, 13.0D, 15.0D, 0.0D, 13.0D)));
/*     */   public static final int field_31014 = 1;
/*     */   
/*     */   public MapCodec<BellBlock> getCodec() {
/*  61 */     return CODEC;
/*     */   }
/*     */   
/*     */   public BellBlock(AbstractBlock.Settings settings) {
/*  65 */     super(settings);
/*  66 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)ATTACHMENT, (Comparable)Attachment.FLOOR)).with((Property)POWERED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  71 */     boolean bl = world.isReceivingRedstonePower(pos);
/*  72 */     if (bl != ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  73 */       if (bl) {
/*  74 */         ring(world, pos, (Direction)null);
/*     */       }
/*     */       
/*  77 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/*  83 */     Entity entity = projectile.getOwner(); PlayerEntity playerEntity = (PlayerEntity)entity, playerEntity2 = (entity instanceof PlayerEntity) ? playerEntity : null;
/*  84 */     ring(world, state, hit, playerEntity2, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  89 */     return ring(world, state, hit, player, true) ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.PASS;
/*     */   }
/*     */   
/*     */   public boolean ring(World world, BlockState state, BlockHitResult hitResult, @Nullable PlayerEntity player, boolean checkHitPos) {
/*  93 */     Direction direction = hitResult.getSide();
/*  94 */     BlockPos blockPos = hitResult.getBlockPos();
/*  95 */     boolean bl = (!checkHitPos || isPointOnBell(state, direction, (hitResult.getPos()).y - blockPos.getY()));
/*  96 */     if (bl) {
/*  97 */       boolean bl2 = ring((Entity)player, world, blockPos, direction);
/*  98 */       if (bl2 && player != null) {
/*  99 */         player.incrementStat(Stats.BELL_RING);
/*     */       }
/*     */       
/* 102 */       return true;
/*     */     } 
/* 104 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isPointOnBell(BlockState state, Direction side, double y) {
/* 109 */     if (side.getAxis() == Direction.Axis.Y || y > 0.8123999834060669D)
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
/*     */ 
/*     */ 
/*     */       
/* 124 */       return false; }  Direction direction = (Direction)state.get((Property)FACING); Attachment attachment = (Attachment)state.get((Property)ATTACHMENT); switch (null.field_16327[attachment.ordinal()]) { case 1: return (direction.getAxis() == side.getAxis());
/*     */       case 2:
/*     */       case 3:
/*     */         return (direction.getAxis() != side.getAxis());
/*     */       case 4:
/* 129 */         return true; }  return false; } public boolean ring(World world, BlockPos pos, @Nullable Direction direction) { return ring((Entity)null, world, pos, direction); }
/*     */ 
/*     */   
/*     */   public boolean ring(@Nullable Entity entity, World world, BlockPos pos, @Nullable Direction direction) {
/* 133 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 134 */     if (!world.isClient && blockEntity instanceof BellBlockEntity) {
/* 135 */       if (direction == null) {
/* 136 */         direction = (Direction)world.getBlockState(pos).get((Property)FACING);
/*     */       }
/*     */       
/* 139 */       ((BellBlockEntity)blockEntity).activate(direction);
/* 140 */       world.playSound(null, pos, SoundEvents.BLOCK_BELL_USE, SoundCategory.BLOCKS, 2.0F, 1.0F);
/* 141 */       world.emitGameEvent(entity, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/* 142 */       return true;
/*     */     } 
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private VoxelShape getShape(BlockState state) {
/* 149 */     Direction direction = (Direction)state.get((Property)FACING);
/*     */     
/* 151 */     switch (null.field_16327[((Attachment)state.get((Property)ATTACHMENT)).ordinal()]) { default: throw new MatchException(null, null);case 1: case 4: case 2: case 3: break; }  return 
/*     */ 
/*     */       
/* 154 */       DOUBLE_WALL_SHAPES.get(direction.getAxis());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 161 */     return getShape(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 166 */     return getShape(state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 172 */     Direction direction = ctx.getSide();
/* 173 */     BlockPos blockPos = ctx.getBlockPos();
/* 174 */     World world = ctx.getWorld();
/* 175 */     Direction.Axis axis = direction.getAxis();
/* 176 */     if (axis == Direction.Axis.Y) {
/* 177 */       BlockState blockState = (BlockState)((BlockState)getDefaultState().with((Property)ATTACHMENT, (direction == Direction.DOWN) ? (Comparable)Attachment.CEILING : (Comparable)Attachment.FLOOR)).with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing());
/*     */ 
/*     */       
/* 180 */       if (blockState.canPlaceAt((WorldView)ctx.getWorld(), blockPos)) {
/* 181 */         return blockState;
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 188 */       boolean bl = ((axis == Direction.Axis.X && world.getBlockState(blockPos.west()).isSideSolidFullSquare((BlockView)world, blockPos.west(), Direction.EAST) && world.getBlockState(blockPos.east()).isSideSolidFullSquare((BlockView)world, blockPos.east(), Direction.WEST)) || (axis == Direction.Axis.Z && world.getBlockState(blockPos.north()).isSideSolidFullSquare((BlockView)world, blockPos.north(), Direction.SOUTH) && world.getBlockState(blockPos.south()).isSideSolidFullSquare((BlockView)world, blockPos.south(), Direction.NORTH)));
/*     */       
/* 190 */       BlockState blockState = (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)direction.getOpposite())).with((Property)ATTACHMENT, bl ? (Comparable)Attachment.DOUBLE_WALL : (Comparable)Attachment.SINGLE_WALL);
/* 191 */       if (blockState.canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos())) {
/* 192 */         return blockState;
/*     */       }
/*     */       
/* 195 */       boolean bl2 = world.getBlockState(blockPos.down()).isSideSolidFullSquare((BlockView)world, blockPos.down(), Direction.UP);
/* 196 */       blockState = (BlockState)blockState.with((Property)ATTACHMENT, bl2 ? (Comparable)Attachment.FLOOR : (Comparable)Attachment.CEILING);
/* 197 */       if (blockState.canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos())) {
/* 198 */         return blockState;
/*     */       }
/*     */     } 
/*     */     
/* 202 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 207 */     if (explosion.canTriggerBlocks()) {
/* 208 */       ring((World)world, pos, (Direction)null);
/*     */     }
/*     */     
/* 211 */     super.onExploded(state, world, pos, explosion, stackMerger);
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
/* 225 */     Attachment attachment = (Attachment)state.get((Property)ATTACHMENT);
/* 226 */     Direction direction2 = getPlacementSide(state).getOpposite();
/* 227 */     if (direction2 == direction && !state.canPlaceAt(world, pos) && attachment != Attachment.DOUBLE_WALL) {
/* 228 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 230 */     if (direction.getAxis() == ((Direction)state.get((Property)FACING)).getAxis()) {
/* 231 */       if (attachment == Attachment.DOUBLE_WALL && !neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction)) {
/* 232 */         return (BlockState)((BlockState)state.with((Property)ATTACHMENT, (Comparable)Attachment.SINGLE_WALL)).with((Property)FACING, (Comparable)direction.getOpposite());
/*     */       }
/*     */       
/* 235 */       if (attachment == Attachment.SINGLE_WALL && direction2.getOpposite() == direction && neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, (Direction)state.get((Property)FACING)))
/*     */       {
/*     */         
/* 238 */         return (BlockState)state.with((Property)ATTACHMENT, (Comparable)Attachment.DOUBLE_WALL);
/*     */       }
/*     */     } 
/*     */     
/* 242 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 248 */     Direction direction = getPlacementSide(state).getOpposite();
/* 249 */     return (direction == Direction.UP) ? Block.sideCoversSmallSquare(world, pos.up(), Direction.DOWN) : WallMountedBlock.canPlaceAt(world, pos, direction);
/*     */   }
/*     */   
/*     */   private static Direction getPlacementSide(BlockState state) {
/* 253 */     switch (null.field_16327[((Attachment)state.get((Property)ATTACHMENT)).ordinal()])
/*     */     
/*     */     { 
/*     */       case 4:
/* 257 */         return Direction.DOWN;
/*     */       case 1:
/* 259 */         return Direction.UP; }  return ((Direction)state.get((Property)FACING)).getOpposite();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 265 */     builder.add(new Property[] { (Property)FACING, (Property)ATTACHMENT, (Property)POWERED });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 271 */     return (BlockEntity)new BellBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 277 */     return validateTicker(type, BlockEntityType.BELL, world.isClient ? BellBlockEntity::clientTick : BellBlockEntity::serverTick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 282 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/* 287 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 292 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BellBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */