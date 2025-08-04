/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TripwireHookBlock extends Block {
/*     */   public static final MapCodec<TripwireHookBlock> CODEC = createCodec(TripwireHookBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   public static final BooleanProperty ATTACHED = Properties.ATTACHED;
/*     */   protected static final int field_31268 = 1;
/*     */   protected static final int field_31269 = 42;
/*     */   private static final int SCHEDULED_TICK_DELAY = 10;
/*     */   private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(6.0D, 0.0D, 10.0D, 10.0D, 16.0D));
/*     */   
/*     */   public MapCodec<TripwireHookBlock> getCodec() {
/*  47 */     return CODEC;
/*     */   }
/*     */   
/*     */   public TripwireHookBlock(AbstractBlock.Settings settings) {
/*  51 */     super(settings);
/*  52 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)ATTACHED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  57 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  62 */     Direction direction = (Direction)state.get((Property)FACING);
/*  63 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/*  64 */     BlockState blockState = world.getBlockState(blockPos);
/*  65 */     return (direction.getAxis().isHorizontal() && blockState.isSideSolidFullSquare((BlockView)world, blockPos, direction));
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
/*  79 */     if (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos))
/*  80 */       return Blocks.AIR.getDefaultState(); 
/*  81 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  87 */     BlockState blockState = (BlockState)((BlockState)getDefaultState().with((Property)POWERED, Boolean.valueOf(false))).with((Property)ATTACHED, Boolean.valueOf(false));
/*  88 */     World world = ctx.getWorld();
/*  89 */     BlockPos blockPos = ctx.getBlockPos();
/*  90 */     Direction[] directions = ctx.getPlacementDirections();
/*     */     
/*  92 */     for (Direction direction : directions) {
/*  93 */       if (direction.getAxis().isHorizontal()) {
/*  94 */         Direction direction2 = direction.getOpposite();
/*  95 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction2);
/*  96 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/*  97 */           return blockState;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/* 107 */     update(world, pos, state, false, false, -1, (BlockState)null);
/*     */   }
/*     */   public static void update(World world, BlockPos pos, BlockState state, boolean bl, boolean bl2, int i, @Nullable BlockState blockState) {
/*     */     int n;
/* 111 */     Optional<Direction> optional = state.getOrEmpty((Property)FACING);
/* 112 */     if (!optional.isPresent())
/* 113 */       return;  Direction direction = optional.get();
/* 114 */     int bl3 = ((Boolean)state.getOrEmpty((Property)ATTACHED).orElse(Boolean.valueOf(false))).booleanValue();
/* 115 */     boolean bl4 = ((Boolean)state.getOrEmpty((Property)POWERED).orElse(Boolean.valueOf(false))).booleanValue();
/* 116 */     Block block = state.getBlock();
/* 117 */     boolean bl5 = !bl;
/* 118 */     boolean bl6 = false;
/* 119 */     int j = 0;
/* 120 */     BlockState[] blockStates = new BlockState[42];
/*     */     
/* 122 */     for (int k = 1; k < 42; k++) {
/* 123 */       BlockPos blockPos = pos.offset(direction, k);
/* 124 */       BlockState blockState2 = world.getBlockState(blockPos);
/* 125 */       if (blockState2.isOf(Blocks.TRIPWIRE_HOOK)) {
/* 126 */         if (blockState2.get((Property)FACING) == direction.getOpposite()) {
/* 127 */           j = k;
/*     */         }
/*     */         
/*     */         break;
/*     */       } 
/* 132 */       if (blockState2.isOf(Blocks.TRIPWIRE) || k == i) {
/*     */ 
/*     */ 
/*     */         
/* 136 */         if (k == i) {
/* 137 */           blockState2 = (BlockState)MoreObjects.firstNonNull(blockState, blockState2);
/*     */         }
/*     */         
/* 140 */         boolean bl7 = !((Boolean)blockState2.get((Property)TripwireBlock.DISARMED)).booleanValue();
/* 141 */         boolean bl8 = ((Boolean)blockState2.get((Property)TripwireBlock.POWERED)).booleanValue();
/* 142 */         n = bl6 | ((bl7 && bl8) ? 1 : 0);
/* 143 */         blockStates[k] = blockState2;
/* 144 */         if (k == i) {
/* 145 */           world.scheduleBlockTick(pos, block, 10);
/* 146 */           bl5 &= bl7;
/*     */         } 
/*     */       } else {
/*     */         blockStates[k] = null; bl5 = false;
/*     */       } 
/* 151 */     }  int m = bl5 & ((j > 1) ? 1 : 0);
/* 152 */     n &= m;
/* 153 */     BlockState blockState3 = (BlockState)((BlockState)block.getDefaultState().withIfExists((Property)ATTACHED, Boolean.valueOf(m))).withIfExists((Property)POWERED, Boolean.valueOf(n));
/* 154 */     if (j > 0) {
/* 155 */       BlockPos blockPos = pos.offset(direction, j);
/* 156 */       Direction direction2 = direction.getOpposite();
/* 157 */       world.setBlockState(blockPos, (BlockState)blockState3.with((Property)FACING, (Comparable)direction2), 3);
/* 158 */       updateNeighborsOnAxis(block, world, blockPos, direction2);
/* 159 */       playSound(world, blockPos, m, n, bl3, bl4);
/*     */     } 
/*     */     
/* 162 */     playSound(world, pos, m, n, bl3, bl4);
/* 163 */     if (!bl) {
/* 164 */       world.setBlockState(pos, (BlockState)blockState3.with((Property)FACING, (Comparable)direction), 3);
/* 165 */       if (bl2) {
/* 166 */         updateNeighborsOnAxis(block, world, pos, direction);
/*     */       }
/*     */     } 
/*     */     
/* 170 */     if (bl3 != m) {
/* 171 */       for (int l = 1; l < j; l++) {
/* 172 */         BlockPos blockPos2 = pos.offset(direction, l);
/* 173 */         BlockState blockState4 = blockStates[l];
/* 174 */         if (blockState4 != null) {
/* 175 */           BlockState blockState5 = world.getBlockState(blockPos2);
/* 176 */           if (blockState5.isOf(Blocks.TRIPWIRE) || blockState5.isOf(Blocks.TRIPWIRE_HOOK)) {
/* 177 */             world.setBlockState(blockPos2, (BlockState)blockState4.withIfExists((Property)ATTACHED, Boolean.valueOf(m)), 3);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 187 */     update((World)world, pos, state, false, true, -1, (BlockState)null);
/*     */   }
/*     */   
/*     */   private static void playSound(World world, BlockPos pos, boolean attached, boolean on, boolean detached, boolean off) {
/* 191 */     if (on && !off) {
/* 192 */       world.playSound(null, pos, SoundEvents.BLOCK_TRIPWIRE_CLICK_ON, SoundCategory.BLOCKS, 0.4F, 0.6F);
/* 193 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_ACTIVATE, pos);
/* 194 */     } else if (!on && off) {
/* 195 */       world.playSound(null, pos, SoundEvents.BLOCK_TRIPWIRE_CLICK_OFF, SoundCategory.BLOCKS, 0.4F, 0.5F);
/* 196 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_DEACTIVATE, pos);
/* 197 */     } else if (attached && !detached) {
/* 198 */       world.playSound(null, pos, SoundEvents.BLOCK_TRIPWIRE_ATTACH, SoundCategory.BLOCKS, 0.4F, 0.7F);
/* 199 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_ATTACH, pos);
/* 200 */     } else if (!attached && detached) {
/* 201 */       world.playSound(null, pos, SoundEvents.BLOCK_TRIPWIRE_DETACH, SoundCategory.BLOCKS, 0.4F, 1.2F / (world.random.nextFloat() * 0.2F + 0.9F));
/* 202 */       world.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_DETACH, pos);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void updateNeighborsOnAxis(Block block, World world, BlockPos pos, Direction direction) {
/* 207 */     Direction direction2 = direction.getOpposite();
/* 208 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, direction2, Direction.UP);
/* 209 */     world.updateNeighborsAlways(pos, block, wireOrientation);
/* 210 */     world.updateNeighborsAlways(pos.offset(direction2), block, wireOrientation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 215 */     if (moved)
/* 216 */       return;  boolean bl = ((Boolean)state.get((Property)ATTACHED)).booleanValue();
/* 217 */     boolean bl2 = ((Boolean)state.get((Property)POWERED)).booleanValue();
/* 218 */     if (bl || bl2) {
/* 219 */       update((World)world, pos, state, true, false, -1, (BlockState)null);
/*     */     }
/*     */     
/* 222 */     if (bl2) {
/* 223 */       updateNeighborsOnAxis(this, (World)world, pos, (Direction)state.get((Property)FACING));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 230 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 235 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 236 */       return 0;
/*     */     }
/* 238 */     return (state.get((Property)FACING) == direction) ? 15 : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 244 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 249 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 254 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 259 */     builder.add(new Property[] { (Property)FACING, (Property)POWERED, (Property)ATTACHED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TripwireHookBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */