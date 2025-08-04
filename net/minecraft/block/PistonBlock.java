/*     */ package net.minecraft.block;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.PistonBlockEntity;
/*     */ import net.minecraft.block.enums.PistonType;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.block.piston.PistonHandler;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RedstoneView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PistonBlock extends FacingBlock {
/*     */   public static final MapCodec<PistonBlock> CODEC;
/*  44 */   public static final BooleanProperty EXTENDED = Properties.EXTENDED; public static final int field_31373 = 0; public static final int field_31374 = 1; public static final int field_31375 = 2; public static final int field_31376 = 4; private static final Map<Direction, VoxelShape> EXTENDED_SHAPES_BY_DIRECTION = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 4.0D, 16.0D)); private final boolean sticky; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("sticky").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, PistonBlock::new)); }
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
/*     */   public MapCodec<PistonBlock> getCodec() {
/*  56 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PistonBlock(boolean sticky, AbstractBlock.Settings settings) {
/*  60 */     super(settings);
/*  61 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)EXTENDED, Boolean.valueOf(false)));
/*  62 */     this.sticky = sticky;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  67 */     return ((Boolean)state.get((Property)EXTENDED)).booleanValue() ? EXTENDED_SHAPES_BY_DIRECTION.get(state.get((Property)FACING)) : VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/*  72 */     if (!world.isClient) {
/*  73 */       tryMove(world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  79 */     if (!world.isClient) {
/*  80 */       tryMove(world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  86 */     if (oldState.isOf(state.getBlock()))
/*  87 */       return;  if (!world.isClient && world.getBlockEntity(pos) == null) {
/*  88 */       tryMove(world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  95 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getPlayerLookDirection().getOpposite())).with((Property)EXTENDED, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   private void tryMove(World world, BlockPos pos, BlockState state) {
/*  99 */     Direction direction = (Direction)state.get((Property)FACING);
/* 100 */     boolean bl = shouldExtend((RedstoneView)world, pos, direction);
/* 101 */     if (bl && !((Boolean)state.get((Property)EXTENDED)).booleanValue()) {
/* 102 */       if ((new PistonHandler(world, pos, direction, true)).calculatePush()) {
/* 103 */         world.addSyncedBlockEvent(pos, this, 0, direction.getIndex());
/*     */       }
/* 105 */     } else if (!bl && ((Boolean)state.get((Property)EXTENDED)).booleanValue()) {
/* 106 */       BlockPos blockPos = pos.offset(direction, 2);
/* 107 */       BlockState blockState = world.getBlockState(blockPos);
/* 108 */       int i = 1;
/* 109 */       if (blockState.isOf(Blocks.MOVING_PISTON) && blockState.get((Property)FACING) == direction) {
/*     */         
/* 111 */         BlockEntity blockEntity = world.getBlockEntity(blockPos); if (blockEntity instanceof PistonBlockEntity) { PistonBlockEntity pistonBlockEntity = (PistonBlockEntity)blockEntity;
/* 112 */           if (pistonBlockEntity.isExtending() && (pistonBlockEntity.getProgress(0.0F) < 0.5F || world.getTime() == pistonBlockEntity.getSavedWorldTime() || ((ServerWorld)world).isInBlockTick()))
/*     */           {
/* 114 */             i = 2; }  }
/*     */       
/*     */       } 
/* 117 */       world.addSyncedBlockEvent(pos, this, i, direction.getIndex());
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean shouldExtend(RedstoneView world, BlockPos pos, Direction pistonFace) {
/* 122 */     for (Direction direction : Direction.values()) {
/* 123 */       if (direction != pistonFace && world.isEmittingRedstonePower(pos.offset(direction), direction)) {
/* 124 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 128 */     if (world.isEmittingRedstonePower(pos, Direction.DOWN)) {
/* 129 */       return true;
/*     */     }
/* 131 */     BlockPos blockPos = pos.up();
/*     */     
/* 133 */     for (Direction direction2 : Direction.values()) {
/* 134 */       if (direction2 != Direction.DOWN && world.isEmittingRedstonePower(blockPos.offset(direction2), direction2)) {
/* 135 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 139 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) {
/* 145 */     Direction direction = (Direction)state.get((Property)FACING);
/* 146 */     BlockState blockState = (BlockState)state.with((Property)EXTENDED, Boolean.valueOf(true));
/* 147 */     if (!world.isClient) {
/* 148 */       boolean bl = shouldExtend((RedstoneView)world, pos, direction);
/* 149 */       if (bl && (type == 1 || type == 2)) {
/* 150 */         world.setBlockState(pos, blockState, 2);
/* 151 */         return false;
/*     */       } 
/*     */       
/* 154 */       if (!bl && type == 0) {
/* 155 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 159 */     if (type == 0) {
/* 160 */       if (move(world, pos, direction, true))
/*     */       
/*     */       { 
/*     */         
/* 164 */         world.setBlockState(pos, blockState, 67);
/* 165 */         world.playSound(null, pos, SoundEvents.BLOCK_PISTON_EXTEND, SoundCategory.BLOCKS, 0.5F, world.random.nextFloat() * 0.25F + 0.6F);
/* 166 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_ACTIVATE, pos, GameEvent.Emitter.of(blockState)); } else { return false; } 
/* 167 */     } else if (type == 1 || type == 2) {
/* 168 */       BlockEntity blockEntity = world.getBlockEntity(pos.offset(direction));
/* 169 */       if (blockEntity instanceof PistonBlockEntity) {
/* 170 */         ((PistonBlockEntity)blockEntity).finish();
/*     */       }
/*     */       
/* 173 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.MOVING_PISTON.getDefaultState().with((Property)PistonExtensionBlock.FACING, (Comparable)direction)).with((Property)PistonExtensionBlock.TYPE, this.sticky ? (Comparable)PistonType.STICKY : (Comparable)PistonType.DEFAULT);
/*     */ 
/*     */ 
/*     */       
/* 177 */       world.setBlockState(pos, blockState2, 276);
/* 178 */       world.addBlockEntity(PistonExtensionBlock.createBlockEntityPiston(pos, blockState2, (BlockState)getDefaultState().with((Property)FACING, (Comparable)Direction.byIndex(data & 0x7)), direction, false, true));
/*     */ 
/*     */       
/* 181 */       world.updateNeighbors(pos, blockState2.getBlock());
/* 182 */       blockState2.updateNeighbors((WorldAccess)world, pos, 2);
/* 183 */       if (this.sticky) {
/* 184 */         BlockPos blockPos = pos.add(direction.getOffsetX() * 2, direction.getOffsetY() * 2, direction.getOffsetZ() * 2);
/* 185 */         BlockState blockState3 = world.getBlockState(blockPos);
/* 186 */         boolean bl2 = false;
/* 187 */         if (blockState3.isOf(Blocks.MOVING_PISTON)) {
/* 188 */           BlockEntity blockEntity2 = world.getBlockEntity(blockPos); if (blockEntity2 instanceof PistonBlockEntity) { PistonBlockEntity pistonBlockEntity = (PistonBlockEntity)blockEntity2;
/* 189 */             if (pistonBlockEntity.getFacing() == direction && pistonBlockEntity.isExtending()) {
/*     */               
/* 191 */               pistonBlockEntity.finish();
/* 192 */               bl2 = true;
/*     */             }  }
/*     */         
/* 195 */         }  if (!bl2)
/* 196 */           if (type == 1 && !blockState3.isAir() && isMovable(blockState3, world, blockPos, direction.getOpposite(), false, direction) && (blockState3.getPistonBehavior() == PistonBehavior.NORMAL || blockState3.isOf(Blocks.PISTON) || blockState3.isOf(Blocks.STICKY_PISTON)))
/*     */           
/*     */           { 
/*     */ 
/*     */ 
/*     */             
/* 202 */             move(world, pos, direction, false); }
/*     */           else { world.removeBlock(pos.offset(direction), false); }
/*     */            
/*     */       } else {
/* 206 */         world.removeBlock(pos.offset(direction), false);
/*     */       } 
/*     */       
/* 209 */       world.playSound(null, pos, SoundEvents.BLOCK_PISTON_CONTRACT, SoundCategory.BLOCKS, 0.5F, world.random.nextFloat() * 0.15F + 0.6F);
/* 210 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DEACTIVATE, pos, GameEvent.Emitter.of(blockState2));
/*     */     } 
/*     */     
/* 213 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean isMovable(BlockState state, World world, BlockPos pos, Direction direction, boolean canBreak, Direction pistonDir) {
/* 217 */     if (pos.getY() < world.getBottomY() || pos.getY() > world.getTopYInclusive() || !world.getWorldBorder().contains(pos))
/* 218 */       return false; 
/* 219 */     if (state.isAir())
/* 220 */       return true; 
/* 221 */     if (state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.CRYING_OBSIDIAN) || state.isOf(Blocks.RESPAWN_ANCHOR) || state.isOf(Blocks.REINFORCED_DEEPSLATE))
/* 222 */       return false; 
/* 223 */     if (direction == Direction.DOWN && pos.getY() == world.getBottomY())
/* 224 */       return false; 
/* 225 */     if (direction == Direction.UP && pos.getY() == world.getTopYInclusive()) {
/* 226 */       return false;
/*     */     }
/* 228 */     if (state.isOf(Blocks.PISTON) || state.isOf(Blocks.STICKY_PISTON))
/*     */     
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
/* 241 */       if (((Boolean)state.get((Property)EXTENDED)).booleanValue())
/* 242 */         return false;  } else { if (state.getHardness((BlockView)world, pos) == -1.0F)
/*     */         return false;  switch (null.field_12192[state.getPistonBehavior().ordinal()]) { case 1: return false;
/*     */         case 2: return canBreak;
/* 245 */         case 3: return (direction == pistonDir); }  }  return !state.hasBlockEntity();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean move(World world, BlockPos pos, Direction dir, boolean extend) {
/* 250 */     BlockPos blockPos = pos.offset(dir);
/* 251 */     if (!extend && world.getBlockState(blockPos).isOf(Blocks.PISTON_HEAD)) {
/* 252 */       world.setBlockState(blockPos, Blocks.AIR.getDefaultState(), 276);
/*     */     }
/*     */     
/* 255 */     PistonHandler pistonHandler = new PistonHandler(world, pos, dir, extend);
/* 256 */     if (!pistonHandler.calculatePush()) {
/* 257 */       return false;
/*     */     }
/* 259 */     Map<BlockPos, BlockState> map = Maps.newHashMap();
/* 260 */     List<BlockPos> list = pistonHandler.getMovedBlocks();
/* 261 */     List<BlockState> list2 = Lists.newArrayList();
/*     */     
/* 263 */     for (BlockPos blockPos2 : list) {
/* 264 */       BlockState blockState = world.getBlockState(blockPos2);
/* 265 */       list2.add(blockState);
/* 266 */       map.put(blockPos2, blockState);
/*     */     } 
/*     */     
/* 269 */     List<BlockPos> list3 = pistonHandler.getBrokenBlocks();
/* 270 */     BlockState[] blockStates = new BlockState[list.size() + list3.size()];
/* 271 */     Direction direction = extend ? dir : dir.getOpposite();
/* 272 */     int i = 0;
/*     */     int j;
/* 274 */     for (j = list3.size() - 1; j >= 0; j--) {
/* 275 */       BlockPos blockPos3 = list3.get(j);
/* 276 */       BlockState blockState2 = world.getBlockState(blockPos3);
/* 277 */       BlockEntity blockEntity = blockState2.hasBlockEntity() ? world.getBlockEntity(blockPos3) : null;
/* 278 */       dropStacks(blockState2, (WorldAccess)world, blockPos3, blockEntity);
/* 279 */       if (!blockState2.isIn(BlockTags.FIRE) && world.isClient()) {
/* 280 */         world.syncWorldEvent(2001, blockPos3, getRawIdFromState(blockState2));
/*     */       }
/*     */       
/* 283 */       world.setBlockState(blockPos3, Blocks.AIR.getDefaultState(), 18);
/* 284 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DESTROY, blockPos3, GameEvent.Emitter.of(blockState2));
/* 285 */       blockStates[i++] = blockState2;
/*     */     } 
/*     */     
/* 288 */     for (j = list.size() - 1; j >= 0; j--) {
/* 289 */       BlockPos blockPos3 = list.get(j);
/* 290 */       BlockState blockState2 = world.getBlockState(blockPos3);
/* 291 */       blockPos3 = blockPos3.offset(direction);
/* 292 */       map.remove(blockPos3);
/* 293 */       BlockState blockState3 = (BlockState)Blocks.MOVING_PISTON.getDefaultState().with((Property)FACING, (Comparable)dir);
/* 294 */       world.setBlockState(blockPos3, blockState3, 324);
/* 295 */       world.addBlockEntity(PistonExtensionBlock.createBlockEntityPiston(blockPos3, blockState3, list2.get(j), dir, extend, false));
/* 296 */       blockStates[i++] = blockState2;
/*     */     } 
/*     */     
/* 299 */     if (extend) {
/* 300 */       PistonType pistonType = this.sticky ? PistonType.STICKY : PistonType.DEFAULT;
/* 301 */       BlockState blockState4 = (BlockState)((BlockState)Blocks.PISTON_HEAD.getDefaultState().with((Property)PistonHeadBlock.FACING, (Comparable)dir)).with((Property)PistonHeadBlock.TYPE, (Comparable)pistonType);
/*     */ 
/*     */ 
/*     */       
/* 305 */       BlockState blockState2 = (BlockState)((BlockState)Blocks.MOVING_PISTON.getDefaultState().with((Property)PistonExtensionBlock.FACING, (Comparable)dir)).with((Property)PistonExtensionBlock.TYPE, this.sticky ? (Comparable)PistonType.STICKY : (Comparable)PistonType.DEFAULT);
/* 306 */       map.remove(blockPos);
/* 307 */       world.setBlockState(blockPos, blockState2, 324);
/* 308 */       world.addBlockEntity(PistonExtensionBlock.createBlockEntityPiston(blockPos, blockState2, blockState4, dir, true, true));
/*     */     } 
/*     */     
/* 311 */     BlockState blockState5 = Blocks.AIR.getDefaultState();
/*     */     
/* 313 */     for (BlockPos blockPos4 : map.keySet()) {
/* 314 */       world.setBlockState(blockPos4, blockState5, 82);
/*     */     }
/*     */     
/* 317 */     for (Map.Entry<BlockPos, BlockState> entry : map.entrySet()) {
/* 318 */       BlockPos blockPos5 = entry.getKey();
/* 319 */       BlockState blockState6 = entry.getValue();
/* 320 */       blockState6.prepare((WorldAccess)world, blockPos5, 2);
/* 321 */       blockState5.updateNeighbors((WorldAccess)world, blockPos5, 2);
/* 322 */       blockState5.prepare((WorldAccess)world, blockPos5, 2);
/*     */     } 
/*     */     
/* 325 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, pistonHandler.getMotionDirection(), null);
/* 326 */     i = 0;
/*     */     int k;
/* 328 */     for (k = list3.size() - 1; k >= 0; k--) {
/* 329 */       BlockState blockState3 = blockStates[i++];
/* 330 */       BlockPos blockPos6 = list3.get(k);
/* 331 */       if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 332 */         blockState3.onStateReplaced(serverWorld, blockPos6, false); }
/*     */ 
/*     */       
/* 335 */       blockState3.prepare((WorldAccess)world, blockPos6, 2);
/* 336 */       world.updateNeighborsAlways(blockPos6, blockState3.getBlock(), wireOrientation);
/*     */     } 
/*     */     
/* 339 */     for (k = list.size() - 1; k >= 0; k--) {
/* 340 */       world.updateNeighborsAlways(list.get(k), blockStates[i++].getBlock(), wireOrientation);
/*     */     }
/*     */     
/* 343 */     if (extend) {
/* 344 */       world.updateNeighborsAlways(blockPos, Blocks.PISTON_HEAD, wireOrientation);
/*     */     }
/*     */     
/* 347 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 353 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 358 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 363 */     builder.add(new Property[] { (Property)FACING, (Property)EXTENDED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/* 368 */     return ((Boolean)state.get((Property)EXTENDED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 373 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PistonBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */