/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.enums.BlockHalf;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TrapdoorBlock extends HorizontalFacingBlock implements Waterloggable {
/*  38 */   public static final BooleanProperty OPEN = Properties.OPEN; public static final MapCodec<TrapdoorBlock> CODEC; public static final EnumProperty<BlockHalf> HALF = Properties.BLOCK_HALF; public static final BooleanProperty POWERED = Properties.POWERED; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final Map<Direction, VoxelShape> shapeByDirection = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 13.0D, 16.0D)); private final BlockSetType blockSetType; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, TrapdoorBlock::new)); }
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
/*     */   public MapCodec<? extends TrapdoorBlock> getCodec() {
/*  50 */     return CODEC;
/*     */   }
/*     */   
/*     */   public TrapdoorBlock(BlockSetType type, AbstractBlock.Settings settings) {
/*  54 */     super(settings.sounds(type.soundType()));
/*  55 */     this.blockSetType = type;
/*  56 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)OPEN, Boolean.valueOf(false))).with((Property)HALF, (Comparable)BlockHalf.BOTTOM)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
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
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  69 */     return shapeByDirection.get(((Boolean)state.get((Property)OPEN)).booleanValue() ? state.get((Property)FACING) : ((state.get((Property)HALF) == BlockHalf.TOP) ? Direction.DOWN : Direction.UP));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  74 */     switch (null.field_11634[type.ordinal()]) {
/*     */       case 1:
/*  76 */         return ((Boolean)state.get((Property)OPEN)).booleanValue();
/*     */       case 2:
/*  78 */         return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue();
/*     */       case 3:
/*  80 */         return ((Boolean)state.get((Property)OPEN)).booleanValue();
/*     */     } 
/*  82 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  88 */     if (!this.blockSetType.canOpenByHand()) {
/*  89 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  91 */     flip(state, world, pos, player);
/*  92 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/*  98 */     if (explosion.canTriggerBlocks() && this.blockSetType.canOpenByWindCharge() && !((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  99 */       flip(state, (World)world, pos, (PlayerEntity)null);
/*     */     }
/*     */     
/* 102 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */   
/*     */   private void flip(BlockState state, World world, BlockPos pos, @Nullable PlayerEntity player) {
/* 106 */     BlockState blockState = (BlockState)state.cycle((Property)OPEN);
/* 107 */     world.setBlockState(pos, blockState, 2);
/* 108 */     if (((Boolean)blockState.get((Property)WATERLOGGED)).booleanValue()) {
/* 109 */       world.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate((WorldView)world));
/*     */     }
/*     */     
/* 112 */     playToggleSound(player, world, pos, ((Boolean)blockState.get((Property)OPEN)).booleanValue());
/*     */   }
/*     */   
/*     */   protected void playToggleSound(@Nullable PlayerEntity player, World world, BlockPos pos, boolean open) {
/* 116 */     world.playSound((Entity)player, pos, open ? this.blockSetType.trapdoorOpen() : this.blockSetType.trapdoorClose(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     world.emitGameEvent((Entity)player, open ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 129 */     if (world.isClient)
/* 130 */       return;  boolean bl = world.isReceivingRedstonePower(pos);
/* 131 */     if (bl != ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 132 */       if (((Boolean)state.get((Property)OPEN)).booleanValue() != bl) {
/* 133 */         state = (BlockState)state.with((Property)OPEN, Boolean.valueOf(bl));
/* 134 */         playToggleSound((PlayerEntity)null, world, pos, bl);
/*     */       } 
/*     */       
/* 137 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl)), 2);
/* 138 */       if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 139 */         world.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate((WorldView)world));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 147 */     BlockState blockState = getDefaultState();
/* 148 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 149 */     Direction direction = ctx.getSide();
/* 150 */     if (ctx.canReplaceExisting() || !direction.getAxis().isHorizontal()) {
/*     */ 
/*     */       
/* 153 */       blockState = (BlockState)((BlockState)blockState.with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite())).with((Property)HALF, (direction == Direction.UP) ? (Comparable)BlockHalf.BOTTOM : (Comparable)BlockHalf.TOP);
/*     */     } else {
/*     */       blockState = (BlockState)((BlockState)blockState.with((Property)FACING, (Comparable)direction)).with((Property)HALF, ((ctx.getHitPos()).y - ctx.getBlockPos().getY() > 0.5D) ? (Comparable)BlockHalf.TOP : (Comparable)BlockHalf.BOTTOM);
/* 156 */     }  if (ctx.getWorld().isReceivingRedstonePower(ctx.getBlockPos())) {
/* 157 */       blockState = (BlockState)((BlockState)blockState.with((Property)OPEN, Boolean.valueOf(true))).with((Property)POWERED, Boolean.valueOf(true));
/*     */     }
/*     */     
/* 160 */     return (BlockState)blockState.with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 165 */     builder.add(new Property[] { (Property)FACING, (Property)OPEN, (Property)HALF, (Property)POWERED, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 170 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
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
/* 184 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 185 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 188 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   protected BlockSetType getBlockSetType() {
/* 192 */     return this.blockSetType;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TrapdoorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */