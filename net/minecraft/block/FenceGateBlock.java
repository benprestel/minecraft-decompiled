/*     */ package net.minecraft.block;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class FenceGateBlock extends HorizontalFacingBlock {
/*  38 */   public static final BooleanProperty OPEN = Properties.OPEN; public static final MapCodec<FenceGateBlock> CODEC; public static final BooleanProperty POWERED = Properties.POWERED; public static final BooleanProperty IN_WALL = Properties.IN_WALL; private static final Map<Direction.Axis, VoxelShape> REGULAR_OUTLINE_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(Block.createCuboidShape(16.0D, 16.0D, 4.0D)); private static final Map<Direction.Axis, VoxelShape> IN_WALL_OUTLINE_SHAPES; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)WoodType.CODEC.fieldOf("wood_type").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, FenceGateBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  48 */   private static final Map<Direction.Axis, VoxelShape> CLOSED_COLLISION_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(Block.createColumnShape(16.0D, 4.0D, 0.0D, 24.0D)); private static final Map<Direction.Axis, VoxelShape> CLOSED_SIDES_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(Block.createColumnShape(16.0D, 4.0D, 5.0D, 24.0D)); private static final Map<Direction.Axis, VoxelShape> REGULAR_CULLING_SHAPES = VoxelShapes.createHorizontalAxisShapeMap(VoxelShapes.union(Block.createCuboidShape(0.0D, 5.0D, 7.0D, 2.0D, 16.0D, 9.0D), Block.createCuboidShape(14.0D, 5.0D, 7.0D, 16.0D, 16.0D, 9.0D))); private static final Map<Direction.Axis, VoxelShape> IN_WALL_CULLING_SHAPES; private final WoodType type; static { IN_WALL_OUTLINE_SHAPES = Maps.newEnumMap(Util.transformMapValues(REGULAR_OUTLINE_SHAPES, shape -> VoxelShapes.combineAndSimplify(shape, Block.createColumnShape(16.0D, 13.0D, 16.0D), BooleanBiFunction.ONLY_FIRST))); }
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
/*     */   static {
/*  61 */     IN_WALL_CULLING_SHAPES = Maps.newEnumMap(Util.transformMapValues(REGULAR_CULLING_SHAPES, shape -> shape.offset(0.0D, -0.1875D, 0.0D).simplify()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<FenceGateBlock> getCodec() {
/*  67 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FenceGateBlock(WoodType type, AbstractBlock.Settings settings) {
/*  71 */     super(settings.sounds(type.soundType()));
/*  72 */     this.type = type;
/*  73 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)OPEN, Boolean.valueOf(false))).with((Property)POWERED, Boolean.valueOf(false))).with((Property)IN_WALL, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     Direction.Axis axis = ((Direction)state.get((Property)FACING)).getAxis();
/*  79 */     return (((Boolean)state.get((Property)IN_WALL)).booleanValue() ? IN_WALL_OUTLINE_SHAPES : REGULAR_OUTLINE_SHAPES).get(axis);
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
/*  93 */     Direction.Axis axis = direction.getAxis();
/*  94 */     if (((Direction)state.get((Property)FACING)).rotateYClockwise().getAxis() == axis) {
/*     */ 
/*     */       
/*  97 */       boolean bl = (isWall(neighborState) || isWall(world.getBlockState(pos.offset(direction.getOpposite()))));
/*  98 */       return (BlockState)state.with((Property)IN_WALL, Boolean.valueOf(bl));
/*     */     } 
/*     */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/* 104 */     Direction.Axis axis = ((Direction)state.get((Property)FACING)).getAxis();
/* 105 */     return ((Boolean)state.get((Property)OPEN)).booleanValue() ? VoxelShapes.empty() : CLOSED_SIDES_SHAPES.get(axis);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 110 */     Direction.Axis axis = ((Direction)state.get((Property)FACING)).getAxis();
/* 111 */     return ((Boolean)state.get((Property)OPEN)).booleanValue() ? VoxelShapes.empty() : CLOSED_COLLISION_SHAPES.get(axis);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/* 116 */     Direction.Axis axis = ((Direction)state.get((Property)FACING)).getAxis();
/* 117 */     return (((Boolean)state.get((Property)IN_WALL)).booleanValue() ? IN_WALL_CULLING_SHAPES : REGULAR_CULLING_SHAPES).get(axis);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 122 */     switch (null.field_11029[type.ordinal()]) {
/*     */       case 1:
/* 124 */         return ((Boolean)state.get((Property)OPEN)).booleanValue();
/*     */       case 2:
/* 126 */         return false;
/*     */       case 3:
/* 128 */         return ((Boolean)state.get((Property)OPEN)).booleanValue();
/*     */     } 
/* 130 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 136 */     World world = ctx.getWorld();
/* 137 */     BlockPos blockPos = ctx.getBlockPos();
/* 138 */     boolean bl = world.isReceivingRedstonePower(blockPos);
/* 139 */     Direction direction = ctx.getHorizontalPlayerFacing();
/* 140 */     Direction.Axis axis = direction.getAxis();
/*     */     
/* 142 */     boolean bl2 = ((axis == Direction.Axis.Z && (isWall(world.getBlockState(blockPos.west())) || isWall(world.getBlockState(blockPos.east())))) || (axis == Direction.Axis.X && (isWall(world.getBlockState(blockPos.north())) || isWall(world.getBlockState(blockPos.south())))));
/* 143 */     return (BlockState)((BlockState)((BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)direction)).with((Property)OPEN, Boolean.valueOf(bl))).with((Property)POWERED, Boolean.valueOf(bl))).with((Property)IN_WALL, Boolean.valueOf(bl2));
/*     */   }
/*     */   
/*     */   private boolean isWall(BlockState state) {
/* 147 */     return state.isIn(BlockTags.WALLS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 152 */     if (((Boolean)state.get((Property)OPEN)).booleanValue()) {
/* 153 */       state = (BlockState)state.with((Property)OPEN, Boolean.valueOf(false));
/* 154 */       world.setBlockState(pos, state, 10);
/*     */     } else {
/* 156 */       Direction direction = player.getHorizontalFacing();
/* 157 */       if (state.get((Property)FACING) == direction.getOpposite()) {
/* 158 */         state = (BlockState)state.with((Property)FACING, (Comparable)direction);
/*     */       }
/*     */       
/* 161 */       state = (BlockState)state.with((Property)OPEN, Boolean.valueOf(true));
/* 162 */       world.setBlockState(pos, state, 10);
/*     */     } 
/*     */     
/* 165 */     boolean bl = ((Boolean)state.get((Property)OPEN)).booleanValue();
/* 166 */     world.playSound((Entity)player, pos, bl ? this.type.fenceGateOpen() : this.type.fenceGateClose(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
/*     */ 
/*     */     
/* 169 */     world.emitGameEvent((Entity)player, bl ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/* 170 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 175 */     if (explosion.canTriggerBlocks() && !((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 176 */       boolean bl = ((Boolean)state.get((Property)OPEN)).booleanValue();
/* 177 */       world.setBlockState(pos, (BlockState)state.with((Property)OPEN, Boolean.valueOf(!bl)));
/* 178 */       world.playSound(null, pos, bl ? this.type.fenceGateClose() : this.type.fenceGateOpen(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
/*     */ 
/*     */       
/* 181 */       world.emitGameEvent(bl ? (RegistryEntry)GameEvent.BLOCK_CLOSE : (RegistryEntry)GameEvent.BLOCK_OPEN, pos, GameEvent.Emitter.of(state));
/*     */     } 
/*     */     
/* 184 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 189 */     if (world.isClient)
/* 190 */       return;  boolean bl = world.isReceivingRedstonePower(pos);
/* 191 */     if (((Boolean)state.get((Property)POWERED)).booleanValue() != bl) {
/* 192 */       world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)POWERED, Boolean.valueOf(bl))).with((Property)OPEN, Boolean.valueOf(bl)), 2);
/* 193 */       if (((Boolean)state.get((Property)OPEN)).booleanValue() != bl) {
/* 194 */         world.playSound(null, pos, bl ? this.type.fenceGateOpen() : this.type.fenceGateClose(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
/*     */ 
/*     */         
/* 197 */         world.emitGameEvent(null, bl ? (RegistryEntry)GameEvent.BLOCK_OPEN : (RegistryEntry)GameEvent.BLOCK_CLOSE, pos);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 205 */     builder.add(new Property[] { (Property)FACING, (Property)OPEN, (Property)POWERED, (Property)IN_WALL });
/*     */   }
/*     */   
/*     */   public static boolean canWallConnect(BlockState state, Direction side) {
/* 209 */     return (((Direction)state.get((Property)FACING)).getAxis() == side.rotateYClockwise().getAxis());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FenceGateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */