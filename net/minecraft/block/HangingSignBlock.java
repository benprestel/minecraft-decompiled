/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.HangingSignBlockEntity;
/*     */ import net.minecraft.block.entity.SignBlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.RotationPropertyHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HangingSignBlock extends AbstractSignBlock {
/*     */   public static final MapCodec<HangingSignBlock> CODEC;
/*  44 */   public static final IntProperty ROTATION = Properties.ROTATION; public static final BooleanProperty ATTACHED = Properties.ATTACHED; private static final Map<Integer, VoxelShape> SHAPES_BY_ROTATION; private static final VoxelShape DEFAULT_SHAPE = Block.createColumnShape(10.0D, 0.0D, 16.0D); static { SHAPES_BY_ROTATION = (Map<Integer, VoxelShape>)VoxelShapes.createHorizontalFacingShapeMap(Block.createColumnShape(14.0D, 2.0D, 0.0D, 10.0D)).entrySet().stream().collect(Collectors.toMap(entry -> Integer.valueOf(RotationPropertyHelper.fromDirection((Direction)entry.getKey())), Map.Entry::getValue)); } static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)WoodType.CODEC.fieldOf("wood_type").forGetter(AbstractSignBlock::getWoodType), (App)createSettingsCodec()).apply((Applicative)instance, HangingSignBlock::new)); }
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
/*     */   public MapCodec<HangingSignBlock> getCodec() {
/*  59 */     return CODEC;
/*     */   }
/*     */   
/*     */   public HangingSignBlock(WoodType woodType, AbstractBlock.Settings settings) {
/*  63 */     super(woodType, settings.sounds(woodType.hangingSignSoundType()));
/*  64 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)ROTATION, Integer.valueOf(0))).with((Property)ATTACHED, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  69 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SignBlockEntity) { SignBlockEntity signBlockEntity = (SignBlockEntity)blockEntity; if (shouldTryAttaching(player, hit, signBlockEntity, stack))
/*  70 */         return (ActionResult)ActionResult.PASS;  }
/*  71 */      return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */   
/*     */   private boolean shouldTryAttaching(PlayerEntity player, BlockHitResult hitResult, SignBlockEntity sign, ItemStack stack) {
/*  75 */     return (!sign.canRunCommandClickEvent(sign.isPlayerFacingFront(player), player) && stack
/*  76 */       .getItem() instanceof net.minecraft.item.HangingSignItem && hitResult.getSide().equals(Direction.DOWN));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  82 */     return world.getBlockState(pos.up()).isSideSolid((BlockView)world, pos.up(), Direction.DOWN, SideShapeType.CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  87 */     World world = ctx.getWorld();
/*  88 */     FluidState fluidState = world.getFluidState(ctx.getBlockPos());
/*  89 */     BlockPos blockPos = ctx.getBlockPos().up();
/*  90 */     BlockState blockState = world.getBlockState(blockPos);
/*  91 */     boolean bl = blockState.isIn(BlockTags.ALL_HANGING_SIGNS);
/*  92 */     Direction direction = Direction.fromHorizontalDegrees(ctx.getPlayerYaw());
/*  93 */     boolean bl2 = (!Block.isFaceFullSquare(blockState.getCollisionShape((BlockView)world, blockPos), Direction.DOWN) || ctx.shouldCancelInteraction());
/*  94 */     if (bl && !ctx.shouldCancelInteraction()) {
/*  95 */       if (blockState.contains((Property)WallHangingSignBlock.FACING)) {
/*  96 */         Direction direction2 = (Direction)blockState.get((Property)WallHangingSignBlock.FACING);
/*  97 */         if (direction2.getAxis().test(direction)) {
/*  98 */           bl2 = false;
/*     */         }
/* 100 */       } else if (blockState.contains((Property)ROTATION)) {
/* 101 */         Optional<Direction> optional = RotationPropertyHelper.toDirection(((Integer)blockState.get((Property)ROTATION)).intValue());
/* 102 */         if (optional.isPresent() && ((Direction)optional.get()).getAxis().test(direction)) {
/* 103 */           bl2 = false;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 108 */     int i = !bl2 ? RotationPropertyHelper.fromDirection(direction.getOpposite()) : RotationPropertyHelper.fromYaw(ctx.getPlayerYaw() + 180.0F);
/* 109 */     return (BlockState)((BlockState)((BlockState)getDefaultState().with((Property)ATTACHED, Boolean.valueOf(bl2))).with((Property)ROTATION, Integer.valueOf(i))).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 114 */     return SHAPES_BY_ROTATION.getOrDefault(state.get((Property)ROTATION), DEFAULT_SHAPE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/* 119 */     return getOutlineShape(state, world, pos, ShapeContext.absent());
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
/* 133 */     if (direction == Direction.UP && !canPlaceAt(state, world, pos))
/* 134 */       return Blocks.AIR.getDefaultState(); 
/* 135 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotationDegrees(BlockState state) {
/* 140 */     return RotationPropertyHelper.toDegrees(((Integer)state.get((Property)ROTATION)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 145 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(rotation.rotate(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 150 */     return (BlockState)state.with((Property)ROTATION, Integer.valueOf(mirror.mirror(((Integer)state.get((Property)ROTATION)).intValue(), 16)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 155 */     builder.add(new Property[] { (Property)ROTATION, (Property)ATTACHED, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 160 */     return (BlockEntity)new HangingSignBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 166 */     return validateTicker(type, BlockEntityType.HANGING_SIGN, SignBlockEntity::tick);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HangingSignBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */