/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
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
/*     */ public class FireBlock
/*     */   extends AbstractFireBlock
/*     */ {
/*  41 */   public static final MapCodec<FireBlock> CODEC = createCodec(FireBlock::new); public static final int field_31093 = 15; public static final IntProperty AGE = Properties.AGE_15; public static final BooleanProperty NORTH = ConnectingBlock.NORTH; public static final BooleanProperty EAST = ConnectingBlock.EAST; public static final BooleanProperty SOUTH = ConnectingBlock.SOUTH; public static final BooleanProperty WEST = ConnectingBlock.WEST; public static final BooleanProperty UP = ConnectingBlock.UP; public static final Map<Direction, BooleanProperty> DIRECTION_PROPERTIES; private final Function<BlockState, VoxelShape> shapeFunction; private static final int field_31085 = 60; static { DIRECTION_PROPERTIES = (Map<Direction, BooleanProperty>)ConnectingBlock.FACING_PROPERTIES.entrySet().stream().filter(entry -> (entry.getKey() != Direction.DOWN)).collect(Util.toMap()); }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int field_31086 = 30;
/*     */   
/*     */   private static final int field_31087 = 15;
/*     */   private static final int field_31088 = 5;
/*     */   private static final int field_31089 = 100;
/*     */   private static final int field_31090 = 60;
/*     */   private static final int field_31091 = 20;
/*     */   private static final int field_31092 = 5;
/*     */   private final Object2IntMap<Block> burnChances;
/*     */   private final Object2IntMap<Block> spreadChances;
/*     */   
/*     */   public MapCodec<FireBlock> getCodec() {
/*  57 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FireBlock(AbstractBlock.Settings settings) {
/*  61 */     super(settings, 1.0F); this.burnChances = (Object2IntMap<Block>)new Object2IntOpenHashMap(); this.spreadChances = (Object2IntMap<Block>)new Object2IntOpenHashMap();
/*  62 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0))).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false))).with((Property)UP, Boolean.valueOf(false)));
/*     */ 
/*     */     
/*  65 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  69 */     Map<Direction, VoxelShape> map = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 1.0D));
/*  70 */     return createShapeFunction(state -> { VoxelShape voxelShape = VoxelShapes.empty(); for (Map.Entry<Direction, BooleanProperty> entry : DIRECTION_PROPERTIES.entrySet()) { if (((Boolean)state.get((Property)entry.getValue())).booleanValue()) voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map.get(entry.getKey()));  }  return voxelShape.isEmpty() ? BASE_SHAPE : voxelShape; }(Property<?>[])new Property[] { (Property)AGE });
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
/*  94 */     return canPlaceAt(state, world, pos) ? getStateWithAge(world, pos, ((Integer)state.get((Property)AGE)).intValue()) : Blocks.AIR.getDefaultState();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  99 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 104 */     return getStateForPosition((BlockView)ctx.getWorld(), ctx.getBlockPos());
/*     */   }
/*     */   
/*     */   protected BlockState getStateForPosition(BlockView world, BlockPos pos) {
/* 108 */     BlockPos blockPos = pos.down();
/* 109 */     BlockState blockState = world.getBlockState(blockPos);
/* 110 */     if (isFlammable(blockState) || blockState.isSideSolidFullSquare(world, blockPos, Direction.UP))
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
/* 122 */       return getDefaultState(); }  BlockState blockState2 = getDefaultState();
/*     */     for (Direction direction : Direction.values()) {
/*     */       BooleanProperty booleanProperty = DIRECTION_PROPERTIES.get(direction);
/*     */       if (booleanProperty != null)
/*     */         blockState2 = (BlockState)blockState2.with((Property)booleanProperty, Boolean.valueOf(isFlammable(world.getBlockState(pos.offset(direction))))); 
/*     */     } 
/* 128 */     return blockState2; } protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) { BlockPos blockPos = pos.down();
/* 129 */     return (world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP) || areBlocksAroundFlammable((BlockView)world, pos)); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 134 */     world.scheduleBlockTick(pos, this, getFireTickDelay(world.random));
/* 135 */     if (!world.getGameRules().getBoolean(GameRules.DO_FIRE_TICK))
/* 136 */       return;  if (!world.getGameRules().getBoolean(GameRules.ALLOW_FIRE_TICKS_AWAY_FROM_PLAYER) && !world.shouldTickBlockAt(pos))
/* 137 */       return;  if (!state.canPlaceAt((WorldView)world, pos)) {
/* 138 */       world.removeBlock(pos, false);
/*     */     }
/*     */     
/* 141 */     BlockState blockState = world.getBlockState(pos.down());
/* 142 */     boolean bl = blockState.isIn(world.getDimension().infiniburn());
/* 143 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/* 144 */     if (!bl && world.isRaining() && isRainingAround((World)world, pos) && random.nextFloat() < 0.2F + i * 0.03F) {
/* 145 */       world.removeBlock(pos, false); return;
/*     */     } 
/* 147 */     int j = Math.min(15, i + random.nextInt(3) / 2);
/* 148 */     if (i != j) {
/* 149 */       state = (BlockState)state.with((Property)AGE, Integer.valueOf(j));
/* 150 */       world.setBlockState(pos, state, 260);
/*     */     } 
/*     */     
/* 153 */     if (!bl) {
/* 154 */       if (!areBlocksAroundFlammable((BlockView)world, pos)) {
/* 155 */         BlockPos blockPos = pos.down();
/* 156 */         if (!world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP) || i > 3) {
/* 157 */           world.removeBlock(pos, false);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 163 */       if (i == 15 && random.nextInt(4) == 0 && !isFlammable(world.getBlockState(pos.down()))) {
/* 164 */         world.removeBlock(pos, false);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 169 */     boolean bl2 = world.getBiome(pos).isIn(BiomeTags.INCREASED_FIRE_BURNOUT);
/* 170 */     int k = bl2 ? -50 : 0;
/* 171 */     trySpreadingFire((World)world, pos.east(), 300 + k, random, i);
/* 172 */     trySpreadingFire((World)world, pos.west(), 300 + k, random, i);
/* 173 */     trySpreadingFire((World)world, pos.down(), 250 + k, random, i);
/* 174 */     trySpreadingFire((World)world, pos.up(), 250 + k, random, i);
/* 175 */     trySpreadingFire((World)world, pos.north(), 300 + k, random, i);
/* 176 */     trySpreadingFire((World)world, pos.south(), 300 + k, random, i);
/* 177 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 179 */     for (int l = -1; l <= 1; l++) {
/* 180 */       for (int m = -1; m <= 1; m++) {
/* 181 */         for (int n = -1; n <= 4; n++) {
/* 182 */           if (l != 0 || n != 0 || m != 0) {
/* 183 */             int o = 100;
/* 184 */             if (n > 1) {
/* 185 */               o += (n - 1) * 100;
/*     */             }
/*     */             
/* 188 */             mutable.set((Vec3i)pos, l, n, m);
/* 189 */             int p = getBurnChance((WorldView)world, (BlockPos)mutable);
/* 190 */             if (p > 0) {
/* 191 */               int q = (p + 40 + world.getDifficulty().getId() * 7) / (i + 30);
/* 192 */               if (bl2) {
/* 193 */                 q /= 2;
/*     */               }
/*     */               
/* 196 */               if (q > 0 && random.nextInt(o) <= q && (!world.isRaining() || !isRainingAround((World)world, (BlockPos)mutable))) {
/* 197 */                 int r = Math.min(15, i + random.nextInt(5) / 4);
/* 198 */                 world.setBlockState((BlockPos)mutable, getStateWithAge((WorldView)world, (BlockPos)mutable, r), 3);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isRainingAround(World world, BlockPos pos) {
/* 211 */     return (world.hasRain(pos) || world.hasRain(pos.west()) || world.hasRain(pos.east()) || world.hasRain(pos.north()) || world.hasRain(pos.south()));
/*     */   }
/*     */   
/*     */   private int getSpreadChance(BlockState state) {
/* 215 */     return (state.contains((Property)Properties.WATERLOGGED) && ((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue()) ? 0 : this.spreadChances.getInt(state.getBlock());
/*     */   }
/*     */   
/*     */   private int getBurnChance(BlockState state) {
/* 219 */     return (state.contains((Property)Properties.WATERLOGGED) && ((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue()) ? 0 : this.burnChances.getInt(state.getBlock());
/*     */   }
/*     */   
/*     */   private void trySpreadingFire(World world, BlockPos pos, int spreadFactor, Random random, int currentAge) {
/* 223 */     int i = getSpreadChance(world.getBlockState(pos));
/* 224 */     if (random.nextInt(spreadFactor) < i) {
/* 225 */       BlockState blockState = world.getBlockState(pos);
/* 226 */       if (random.nextInt(currentAge + 10) < 5 && !world.hasRain(pos)) {
/* 227 */         int j = Math.min(currentAge + random.nextInt(5) / 4, 15);
/* 228 */         world.setBlockState(pos, getStateWithAge((WorldView)world, pos, j), 3);
/*     */       } else {
/* 230 */         world.removeBlock(pos, false);
/*     */       } 
/*     */       
/* 233 */       Block block = blockState.getBlock();
/* 234 */       if (block instanceof TntBlock) {
/* 235 */         TntBlock.primeTnt(world, pos);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private BlockState getStateWithAge(WorldView world, BlockPos pos, int age) {
/* 241 */     BlockState blockState = getState((BlockView)world, pos);
/* 242 */     return blockState.isOf(Blocks.FIRE) ? (BlockState)blockState.with((Property)AGE, Integer.valueOf(age)) : blockState;
/*     */   }
/*     */   
/*     */   private boolean areBlocksAroundFlammable(BlockView world, BlockPos pos) {
/* 246 */     for (Direction direction : Direction.values()) {
/* 247 */       if (isFlammable(world.getBlockState(pos.offset(direction)))) {
/* 248 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 252 */     return false;
/*     */   }
/*     */   
/*     */   private int getBurnChance(WorldView world, BlockPos pos) {
/* 256 */     if (!world.isAir(pos)) {
/* 257 */       return 0;
/*     */     }
/* 259 */     int i = 0;
/*     */     
/* 261 */     for (Direction direction : Direction.values()) {
/* 262 */       BlockState blockState = world.getBlockState(pos.offset(direction));
/* 263 */       i = Math.max(getBurnChance(blockState), i);
/*     */     } 
/*     */     
/* 266 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isFlammable(BlockState state) {
/* 272 */     return (getBurnChance(state) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 277 */     super.onBlockAdded(state, world, pos, oldState, notify);
/* 278 */     world.scheduleBlockTick(pos, this, getFireTickDelay(world.random));
/*     */   }
/*     */   
/*     */   private static int getFireTickDelay(Random random) {
/* 282 */     return 30 + random.nextInt(10);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 287 */     builder.add(new Property[] { (Property)AGE, (Property)NORTH, (Property)EAST, (Property)SOUTH, (Property)WEST, (Property)UP });
/*     */   }
/*     */   
/*     */   public void registerFlammableBlock(Block block, int burnChance, int spreadChance) {
/* 291 */     this.burnChances.put(block, burnChance);
/* 292 */     this.spreadChances.put(block, spreadChance);
/*     */   }
/*     */   
/*     */   public static void registerDefaultFlammables() {
/* 296 */     FireBlock fireBlock = (FireBlock)Blocks.FIRE;
/* 297 */     fireBlock.registerFlammableBlock(Blocks.OAK_PLANKS, 5, 20);
/* 298 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_PLANKS, 5, 20);
/* 299 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_PLANKS, 5, 20);
/* 300 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_PLANKS, 5, 20);
/* 301 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_PLANKS, 5, 20);
/* 302 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_PLANKS, 5, 20);
/* 303 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_PLANKS, 5, 20);
/* 304 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_PLANKS, 5, 20);
/* 305 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_PLANKS, 5, 20);
/* 306 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_PLANKS, 5, 20);
/* 307 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_MOSAIC, 5, 20);
/* 308 */     fireBlock.registerFlammableBlock(Blocks.OAK_SLAB, 5, 20);
/* 309 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_SLAB, 5, 20);
/* 310 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_SLAB, 5, 20);
/* 311 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_SLAB, 5, 20);
/* 312 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_SLAB, 5, 20);
/* 313 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_SLAB, 5, 20);
/* 314 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_SLAB, 5, 20);
/* 315 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_SLAB, 5, 20);
/* 316 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_SLAB, 5, 20);
/* 317 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_SLAB, 5, 20);
/* 318 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_MOSAIC_SLAB, 5, 20);
/* 319 */     fireBlock.registerFlammableBlock(Blocks.OAK_FENCE_GATE, 5, 20);
/* 320 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_FENCE_GATE, 5, 20);
/* 321 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_FENCE_GATE, 5, 20);
/* 322 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_FENCE_GATE, 5, 20);
/* 323 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_FENCE_GATE, 5, 20);
/* 324 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_FENCE_GATE, 5, 20);
/* 325 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_FENCE_GATE, 5, 20);
/* 326 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_FENCE_GATE, 5, 20);
/* 327 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_FENCE_GATE, 5, 20);
/* 328 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_FENCE_GATE, 5, 20);
/* 329 */     fireBlock.registerFlammableBlock(Blocks.OAK_FENCE, 5, 20);
/* 330 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_FENCE, 5, 20);
/* 331 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_FENCE, 5, 20);
/* 332 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_FENCE, 5, 20);
/* 333 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_FENCE, 5, 20);
/* 334 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_FENCE, 5, 20);
/* 335 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_FENCE, 5, 20);
/* 336 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_FENCE, 5, 20);
/* 337 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_FENCE, 5, 20);
/* 338 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_FENCE, 5, 20);
/* 339 */     fireBlock.registerFlammableBlock(Blocks.OAK_STAIRS, 5, 20);
/* 340 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_STAIRS, 5, 20);
/* 341 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_STAIRS, 5, 20);
/* 342 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_STAIRS, 5, 20);
/* 343 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_STAIRS, 5, 20);
/* 344 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_STAIRS, 5, 20);
/* 345 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_STAIRS, 5, 20);
/* 346 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_STAIRS, 5, 20);
/* 347 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_STAIRS, 5, 20);
/* 348 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_STAIRS, 5, 20);
/* 349 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_MOSAIC_STAIRS, 5, 20);
/* 350 */     fireBlock.registerFlammableBlock(Blocks.OAK_LOG, 5, 5);
/* 351 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_LOG, 5, 5);
/* 352 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_LOG, 5, 5);
/* 353 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_LOG, 5, 5);
/* 354 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_LOG, 5, 5);
/* 355 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_LOG, 5, 5);
/* 356 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_LOG, 5, 5);
/* 357 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_LOG, 5, 5);
/* 358 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_LOG, 5, 5);
/* 359 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO_BLOCK, 5, 5);
/* 360 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_OAK_LOG, 5, 5);
/* 361 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_SPRUCE_LOG, 5, 5);
/* 362 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_BIRCH_LOG, 5, 5);
/* 363 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_JUNGLE_LOG, 5, 5);
/* 364 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_ACACIA_LOG, 5, 5);
/* 365 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_CHERRY_LOG, 5, 5);
/* 366 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_DARK_OAK_LOG, 5, 5);
/* 367 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_PALE_OAK_LOG, 5, 5);
/* 368 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_MANGROVE_LOG, 5, 5);
/* 369 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_BAMBOO_BLOCK, 5, 5);
/* 370 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_OAK_WOOD, 5, 5);
/* 371 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_SPRUCE_WOOD, 5, 5);
/* 372 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_BIRCH_WOOD, 5, 5);
/* 373 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_JUNGLE_WOOD, 5, 5);
/* 374 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_ACACIA_WOOD, 5, 5);
/* 375 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_CHERRY_WOOD, 5, 5);
/* 376 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_DARK_OAK_WOOD, 5, 5);
/* 377 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_PALE_OAK_WOOD, 5, 5);
/* 378 */     fireBlock.registerFlammableBlock(Blocks.STRIPPED_MANGROVE_WOOD, 5, 5);
/* 379 */     fireBlock.registerFlammableBlock(Blocks.OAK_WOOD, 5, 5);
/* 380 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_WOOD, 5, 5);
/* 381 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_WOOD, 5, 5);
/* 382 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_WOOD, 5, 5);
/* 383 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_WOOD, 5, 5);
/* 384 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_WOOD, 5, 5);
/* 385 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_WOOD, 5, 5);
/* 386 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_WOOD, 5, 5);
/* 387 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_WOOD, 5, 5);
/* 388 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_ROOTS, 5, 20);
/* 389 */     fireBlock.registerFlammableBlock(Blocks.OAK_LEAVES, 30, 60);
/* 390 */     fireBlock.registerFlammableBlock(Blocks.SPRUCE_LEAVES, 30, 60);
/* 391 */     fireBlock.registerFlammableBlock(Blocks.BIRCH_LEAVES, 30, 60);
/* 392 */     fireBlock.registerFlammableBlock(Blocks.JUNGLE_LEAVES, 30, 60);
/* 393 */     fireBlock.registerFlammableBlock(Blocks.ACACIA_LEAVES, 30, 60);
/* 394 */     fireBlock.registerFlammableBlock(Blocks.CHERRY_LEAVES, 30, 60);
/* 395 */     fireBlock.registerFlammableBlock(Blocks.DARK_OAK_LEAVES, 30, 60);
/* 396 */     fireBlock.registerFlammableBlock(Blocks.PALE_OAK_LEAVES, 30, 60);
/* 397 */     fireBlock.registerFlammableBlock(Blocks.MANGROVE_LEAVES, 30, 60);
/* 398 */     fireBlock.registerFlammableBlock(Blocks.BOOKSHELF, 30, 20);
/* 399 */     fireBlock.registerFlammableBlock(Blocks.TNT, 15, 100);
/* 400 */     fireBlock.registerFlammableBlock(Blocks.SHORT_GRASS, 60, 100);
/* 401 */     fireBlock.registerFlammableBlock(Blocks.FERN, 60, 100);
/* 402 */     fireBlock.registerFlammableBlock(Blocks.DEAD_BUSH, 60, 100);
/* 403 */     fireBlock.registerFlammableBlock(Blocks.SHORT_DRY_GRASS, 60, 100);
/* 404 */     fireBlock.registerFlammableBlock(Blocks.TALL_DRY_GRASS, 60, 100);
/* 405 */     fireBlock.registerFlammableBlock(Blocks.SUNFLOWER, 60, 100);
/* 406 */     fireBlock.registerFlammableBlock(Blocks.LILAC, 60, 100);
/* 407 */     fireBlock.registerFlammableBlock(Blocks.ROSE_BUSH, 60, 100);
/* 408 */     fireBlock.registerFlammableBlock(Blocks.PEONY, 60, 100);
/* 409 */     fireBlock.registerFlammableBlock(Blocks.TALL_GRASS, 60, 100);
/* 410 */     fireBlock.registerFlammableBlock(Blocks.LARGE_FERN, 60, 100);
/* 411 */     fireBlock.registerFlammableBlock(Blocks.DANDELION, 60, 100);
/* 412 */     fireBlock.registerFlammableBlock(Blocks.POPPY, 60, 100);
/* 413 */     fireBlock.registerFlammableBlock(Blocks.OPEN_EYEBLOSSOM, 60, 100);
/* 414 */     fireBlock.registerFlammableBlock(Blocks.CLOSED_EYEBLOSSOM, 60, 100);
/* 415 */     fireBlock.registerFlammableBlock(Blocks.BLUE_ORCHID, 60, 100);
/* 416 */     fireBlock.registerFlammableBlock(Blocks.ALLIUM, 60, 100);
/* 417 */     fireBlock.registerFlammableBlock(Blocks.AZURE_BLUET, 60, 100);
/* 418 */     fireBlock.registerFlammableBlock(Blocks.RED_TULIP, 60, 100);
/* 419 */     fireBlock.registerFlammableBlock(Blocks.ORANGE_TULIP, 60, 100);
/* 420 */     fireBlock.registerFlammableBlock(Blocks.WHITE_TULIP, 60, 100);
/* 421 */     fireBlock.registerFlammableBlock(Blocks.PINK_TULIP, 60, 100);
/* 422 */     fireBlock.registerFlammableBlock(Blocks.OXEYE_DAISY, 60, 100);
/* 423 */     fireBlock.registerFlammableBlock(Blocks.CORNFLOWER, 60, 100);
/* 424 */     fireBlock.registerFlammableBlock(Blocks.LILY_OF_THE_VALLEY, 60, 100);
/* 425 */     fireBlock.registerFlammableBlock(Blocks.TORCHFLOWER, 60, 100);
/* 426 */     fireBlock.registerFlammableBlock(Blocks.PITCHER_PLANT, 60, 100);
/* 427 */     fireBlock.registerFlammableBlock(Blocks.WITHER_ROSE, 60, 100);
/* 428 */     fireBlock.registerFlammableBlock(Blocks.PINK_PETALS, 60, 100);
/* 429 */     fireBlock.registerFlammableBlock(Blocks.WILDFLOWERS, 60, 100);
/* 430 */     fireBlock.registerFlammableBlock(Blocks.LEAF_LITTER, 60, 100);
/* 431 */     fireBlock.registerFlammableBlock(Blocks.CACTUS_FLOWER, 60, 100);
/* 432 */     fireBlock.registerFlammableBlock(Blocks.WHITE_WOOL, 30, 60);
/* 433 */     fireBlock.registerFlammableBlock(Blocks.ORANGE_WOOL, 30, 60);
/* 434 */     fireBlock.registerFlammableBlock(Blocks.MAGENTA_WOOL, 30, 60);
/* 435 */     fireBlock.registerFlammableBlock(Blocks.LIGHT_BLUE_WOOL, 30, 60);
/* 436 */     fireBlock.registerFlammableBlock(Blocks.YELLOW_WOOL, 30, 60);
/* 437 */     fireBlock.registerFlammableBlock(Blocks.LIME_WOOL, 30, 60);
/* 438 */     fireBlock.registerFlammableBlock(Blocks.PINK_WOOL, 30, 60);
/* 439 */     fireBlock.registerFlammableBlock(Blocks.GRAY_WOOL, 30, 60);
/* 440 */     fireBlock.registerFlammableBlock(Blocks.LIGHT_GRAY_WOOL, 30, 60);
/* 441 */     fireBlock.registerFlammableBlock(Blocks.CYAN_WOOL, 30, 60);
/* 442 */     fireBlock.registerFlammableBlock(Blocks.PURPLE_WOOL, 30, 60);
/* 443 */     fireBlock.registerFlammableBlock(Blocks.BLUE_WOOL, 30, 60);
/* 444 */     fireBlock.registerFlammableBlock(Blocks.BROWN_WOOL, 30, 60);
/* 445 */     fireBlock.registerFlammableBlock(Blocks.GREEN_WOOL, 30, 60);
/* 446 */     fireBlock.registerFlammableBlock(Blocks.RED_WOOL, 30, 60);
/* 447 */     fireBlock.registerFlammableBlock(Blocks.BLACK_WOOL, 30, 60);
/* 448 */     fireBlock.registerFlammableBlock(Blocks.VINE, 15, 100);
/* 449 */     fireBlock.registerFlammableBlock(Blocks.COAL_BLOCK, 5, 5);
/* 450 */     fireBlock.registerFlammableBlock(Blocks.HAY_BLOCK, 60, 20);
/* 451 */     fireBlock.registerFlammableBlock(Blocks.TARGET, 15, 20);
/* 452 */     fireBlock.registerFlammableBlock(Blocks.WHITE_CARPET, 60, 20);
/* 453 */     fireBlock.registerFlammableBlock(Blocks.ORANGE_CARPET, 60, 20);
/* 454 */     fireBlock.registerFlammableBlock(Blocks.MAGENTA_CARPET, 60, 20);
/* 455 */     fireBlock.registerFlammableBlock(Blocks.LIGHT_BLUE_CARPET, 60, 20);
/* 456 */     fireBlock.registerFlammableBlock(Blocks.YELLOW_CARPET, 60, 20);
/* 457 */     fireBlock.registerFlammableBlock(Blocks.LIME_CARPET, 60, 20);
/* 458 */     fireBlock.registerFlammableBlock(Blocks.PINK_CARPET, 60, 20);
/* 459 */     fireBlock.registerFlammableBlock(Blocks.GRAY_CARPET, 60, 20);
/* 460 */     fireBlock.registerFlammableBlock(Blocks.LIGHT_GRAY_CARPET, 60, 20);
/* 461 */     fireBlock.registerFlammableBlock(Blocks.CYAN_CARPET, 60, 20);
/* 462 */     fireBlock.registerFlammableBlock(Blocks.PURPLE_CARPET, 60, 20);
/* 463 */     fireBlock.registerFlammableBlock(Blocks.BLUE_CARPET, 60, 20);
/* 464 */     fireBlock.registerFlammableBlock(Blocks.BROWN_CARPET, 60, 20);
/* 465 */     fireBlock.registerFlammableBlock(Blocks.GREEN_CARPET, 60, 20);
/* 466 */     fireBlock.registerFlammableBlock(Blocks.RED_CARPET, 60, 20);
/* 467 */     fireBlock.registerFlammableBlock(Blocks.BLACK_CARPET, 60, 20);
/* 468 */     fireBlock.registerFlammableBlock(Blocks.PALE_MOSS_BLOCK, 5, 100);
/* 469 */     fireBlock.registerFlammableBlock(Blocks.PALE_MOSS_CARPET, 5, 100);
/* 470 */     fireBlock.registerFlammableBlock(Blocks.PALE_HANGING_MOSS, 5, 100);
/* 471 */     fireBlock.registerFlammableBlock(Blocks.DRIED_KELP_BLOCK, 30, 60);
/* 472 */     fireBlock.registerFlammableBlock(Blocks.BAMBOO, 60, 60);
/* 473 */     fireBlock.registerFlammableBlock(Blocks.SCAFFOLDING, 60, 60);
/* 474 */     fireBlock.registerFlammableBlock(Blocks.LECTERN, 30, 20);
/* 475 */     fireBlock.registerFlammableBlock(Blocks.COMPOSTER, 5, 20);
/* 476 */     fireBlock.registerFlammableBlock(Blocks.SWEET_BERRY_BUSH, 60, 100);
/* 477 */     fireBlock.registerFlammableBlock(Blocks.BEEHIVE, 5, 20);
/* 478 */     fireBlock.registerFlammableBlock(Blocks.BEE_NEST, 30, 20);
/* 479 */     fireBlock.registerFlammableBlock(Blocks.AZALEA_LEAVES, 30, 60);
/* 480 */     fireBlock.registerFlammableBlock(Blocks.FLOWERING_AZALEA_LEAVES, 30, 60);
/* 481 */     fireBlock.registerFlammableBlock(Blocks.CAVE_VINES, 15, 60);
/* 482 */     fireBlock.registerFlammableBlock(Blocks.CAVE_VINES_PLANT, 15, 60);
/* 483 */     fireBlock.registerFlammableBlock(Blocks.SPORE_BLOSSOM, 60, 100);
/* 484 */     fireBlock.registerFlammableBlock(Blocks.AZALEA, 30, 60);
/* 485 */     fireBlock.registerFlammableBlock(Blocks.FLOWERING_AZALEA, 30, 60);
/* 486 */     fireBlock.registerFlammableBlock(Blocks.BIG_DRIPLEAF, 60, 100);
/* 487 */     fireBlock.registerFlammableBlock(Blocks.BIG_DRIPLEAF_STEM, 60, 100);
/* 488 */     fireBlock.registerFlammableBlock(Blocks.SMALL_DRIPLEAF, 60, 100);
/* 489 */     fireBlock.registerFlammableBlock(Blocks.HANGING_ROOTS, 30, 60);
/* 490 */     fireBlock.registerFlammableBlock(Blocks.GLOW_LICHEN, 15, 100);
/* 491 */     fireBlock.registerFlammableBlock(Blocks.FIREFLY_BUSH, 60, 100);
/* 492 */     fireBlock.registerFlammableBlock(Blocks.BUSH, 60, 100);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */