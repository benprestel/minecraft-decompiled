/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.HangingSignBlockEntity;
/*     */ import net.minecraft.block.entity.SignBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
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
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WallHangingSignBlock extends AbstractSignBlock {
/*  39 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final MapCodec<WallHangingSignBlock> CODEC; private static final Map<Direction.Axis, VoxelShape> COLLISION_SHAPES_BY_AXIS = VoxelShapes.createHorizontalAxisShapeMap(Block.createColumnShape(16.0D, 4.0D, 14.0D, 16.0D)), OUTLINE_SHAPES_BY_AXIS = VoxelShapes.createHorizontalAxisShapeMap(VoxelShapes.union(COLLISION_SHAPES_BY_AXIS.get(Direction.Axis.Z), Block.createColumnShape(14.0D, 2.0D, 0.0D, 10.0D))); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)WoodType.CODEC.fieldOf("wood_type").forGetter(AbstractSignBlock::getWoodType), (App)createSettingsCodec()).apply((Applicative)instance, WallHangingSignBlock::new)); }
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
/*     */   public MapCodec<WallHangingSignBlock> getCodec() {
/*  52 */     return CODEC;
/*     */   }
/*     */   
/*     */   public WallHangingSignBlock(WoodType woodType, AbstractBlock.Settings settings) {
/*  56 */     super(woodType, settings.sounds(woodType.hangingSignSoundType()));
/*  57 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  62 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SignBlockEntity) { SignBlockEntity signBlockEntity = (SignBlockEntity)blockEntity;
/*  63 */       if (shouldTryAttaching(state, player, hit, signBlockEntity, stack))
/*  64 */         return (ActionResult)ActionResult.PASS;  }
/*  65 */      return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */   
/*     */   private boolean shouldTryAttaching(BlockState state, PlayerEntity player, BlockHitResult hitResult, SignBlockEntity sign, ItemStack stack) {
/*  69 */     return (!sign.canRunCommandClickEvent(sign.isPlayerFacingFront(player), player) && stack
/*  70 */       .getItem() instanceof net.minecraft.item.HangingSignItem && !isHitOnFacingAxis(hitResult, state));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isHitOnFacingAxis(BlockHitResult hitResult, BlockState state) {
/*  75 */     return (hitResult.getSide().getAxis() == ((Direction)state.get((Property)FACING)).getAxis());
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  80 */     return OUTLINE_SHAPES_BY_AXIS.get(((Direction)state.get((Property)FACING)).getAxis());
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/*  85 */     return getOutlineShape(state, world, pos, ShapeContext.absent());
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  90 */     return COLLISION_SHAPES_BY_AXIS.get(((Direction)state.get((Property)FACING)).getAxis());
/*     */   }
/*     */   
/*     */   public boolean canAttachAt(BlockState state, WorldView world, BlockPos pos) {
/*  94 */     Direction direction = ((Direction)state.get((Property)FACING)).rotateYClockwise();
/*  95 */     Direction direction2 = ((Direction)state.get((Property)FACING)).rotateYCounterclockwise();
/*  96 */     return (canAttachTo(world, state, pos.offset(direction), direction2) || canAttachTo(world, state, pos.offset(direction2), direction));
/*     */   }
/*     */   
/*     */   public boolean canAttachTo(WorldView world, BlockState state, BlockPos toPos, Direction direction) {
/* 100 */     BlockState blockState = world.getBlockState(toPos);
/* 101 */     if (blockState.isIn(BlockTags.WALL_HANGING_SIGNS))
/* 102 */       return ((Direction)blockState.get((Property)FACING)).getAxis().test((Direction)state.get((Property)FACING)); 
/* 103 */     return blockState.isSideSolid((BlockView)world, toPos, direction, SideShapeType.FULL);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 109 */     BlockState blockState = getDefaultState();
/* 110 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 111 */     World world = ctx.getWorld();
/* 112 */     BlockPos blockPos = ctx.getBlockPos();
/*     */     
/* 114 */     for (Direction direction : ctx.getPlacementDirections()) {
/* 115 */       if (direction.getAxis().isHorizontal() && !direction.getAxis().test(ctx.getSide())) {
/* 116 */         Direction direction2 = direction.getOpposite();
/* 117 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction2);
/* 118 */         if (blockState.canPlaceAt((WorldView)world, blockPos) && canAttachAt(blockState, (WorldView)world, blockPos)) {
/* 119 */           return (BlockState)blockState.with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 124 */     return null;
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
/* 138 */     if (direction.getAxis() == ((Direction)state.get((Property)FACING)).rotateYClockwise().getAxis() && !state.canPlaceAt(world, pos))
/* 139 */       return Blocks.AIR.getDefaultState(); 
/* 140 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotationDegrees(BlockState state) {
/* 145 */     return ((Direction)state.get((Property)FACING)).getPositiveHorizontalDegrees();
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 150 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 155 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 160 */     builder.add(new Property[] { (Property)FACING, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 165 */     return (BlockEntity)new HangingSignBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 170 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 176 */     return validateTicker(type, BlockEntityType.HANGING_SIGN, SignBlockEntity::tick);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallHangingSignBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */