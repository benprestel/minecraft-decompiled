/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.objects.Object2FloatMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.SidedInventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComposterBlock
/*     */   extends Block
/*     */   implements InventoryProvider
/*     */ {
/*     */   public static final MapCodec<ComposterBlock> CODEC = createCodec(ComposterBlock::new);
/*     */   public static final int NUM_LEVELS = 8;
/*     */   public static final int MIN_LEVEL = 0;
/*     */   public static final int MAX_LEVEL = 7;
/*     */   public static final IntProperty LEVEL = Properties.LEVEL_8;
/*     */   public static final Object2FloatMap<ItemConvertible> ITEM_TO_LEVEL_INCREASE_CHANCE = (Object2FloatMap<ItemConvertible>)new Object2FloatOpenHashMap();
/*     */   private static final int field_55750 = 12;
/*     */   private static final VoxelShape[] COLLISION_SHAPES_BY_LEVEL;
/*     */   
/*     */   public MapCodec<ComposterBlock> getCodec() {
/*  64 */     return CODEC;
/*     */   }
/*     */   
/*     */   public static void registerDefaultCompostableItems() {
/*  68 */     ITEM_TO_LEVEL_INCREASE_CHANCE.defaultReturnValue(-1.0F);
/*  69 */     float f = 0.3F;
/*  70 */     float g = 0.5F;
/*  71 */     float h = 0.65F;
/*  72 */     float i = 0.85F;
/*  73 */     float j = 1.0F;
/*  74 */     registerCompostableItem(0.3F, (ItemConvertible)Items.JUNGLE_LEAVES);
/*  75 */     registerCompostableItem(0.3F, (ItemConvertible)Items.OAK_LEAVES);
/*  76 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SPRUCE_LEAVES);
/*  77 */     registerCompostableItem(0.3F, (ItemConvertible)Items.DARK_OAK_LEAVES);
/*  78 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PALE_OAK_LEAVES);
/*  79 */     registerCompostableItem(0.3F, (ItemConvertible)Items.ACACIA_LEAVES);
/*  80 */     registerCompostableItem(0.3F, (ItemConvertible)Items.CHERRY_LEAVES);
/*  81 */     registerCompostableItem(0.3F, (ItemConvertible)Items.BIRCH_LEAVES);
/*  82 */     registerCompostableItem(0.3F, (ItemConvertible)Items.AZALEA_LEAVES);
/*  83 */     registerCompostableItem(0.3F, (ItemConvertible)Items.MANGROVE_LEAVES);
/*  84 */     registerCompostableItem(0.3F, (ItemConvertible)Items.OAK_SAPLING);
/*  85 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SPRUCE_SAPLING);
/*  86 */     registerCompostableItem(0.3F, (ItemConvertible)Items.BIRCH_SAPLING);
/*  87 */     registerCompostableItem(0.3F, (ItemConvertible)Items.JUNGLE_SAPLING);
/*  88 */     registerCompostableItem(0.3F, (ItemConvertible)Items.ACACIA_SAPLING);
/*  89 */     registerCompostableItem(0.3F, (ItemConvertible)Items.CHERRY_SAPLING);
/*  90 */     registerCompostableItem(0.3F, (ItemConvertible)Items.DARK_OAK_SAPLING);
/*  91 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PALE_OAK_SAPLING);
/*  92 */     registerCompostableItem(0.3F, (ItemConvertible)Items.MANGROVE_PROPAGULE);
/*  93 */     registerCompostableItem(0.3F, (ItemConvertible)Items.BEETROOT_SEEDS);
/*  94 */     registerCompostableItem(0.3F, (ItemConvertible)Items.DRIED_KELP);
/*  95 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SHORT_GRASS);
/*  96 */     registerCompostableItem(0.3F, (ItemConvertible)Items.KELP);
/*  97 */     registerCompostableItem(0.3F, (ItemConvertible)Items.MELON_SEEDS);
/*  98 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PUMPKIN_SEEDS);
/*  99 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SEAGRASS);
/* 100 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SWEET_BERRIES);
/* 101 */     registerCompostableItem(0.3F, (ItemConvertible)Items.GLOW_BERRIES);
/* 102 */     registerCompostableItem(0.3F, (ItemConvertible)Items.WHEAT_SEEDS);
/* 103 */     registerCompostableItem(0.3F, (ItemConvertible)Items.MOSS_CARPET);
/* 104 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PALE_MOSS_CARPET);
/* 105 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PALE_HANGING_MOSS);
/* 106 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PINK_PETALS);
/* 107 */     registerCompostableItem(0.3F, (ItemConvertible)Items.WILDFLOWERS);
/* 108 */     registerCompostableItem(0.3F, (ItemConvertible)Items.LEAF_LITTER);
/* 109 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SMALL_DRIPLEAF);
/* 110 */     registerCompostableItem(0.3F, (ItemConvertible)Items.HANGING_ROOTS);
/* 111 */     registerCompostableItem(0.3F, (ItemConvertible)Items.MANGROVE_ROOTS);
/* 112 */     registerCompostableItem(0.3F, (ItemConvertible)Items.TORCHFLOWER_SEEDS);
/* 113 */     registerCompostableItem(0.3F, (ItemConvertible)Items.PITCHER_POD);
/* 114 */     registerCompostableItem(0.3F, (ItemConvertible)Items.FIREFLY_BUSH);
/* 115 */     registerCompostableItem(0.3F, (ItemConvertible)Items.BUSH);
/* 116 */     registerCompostableItem(0.3F, (ItemConvertible)Items.CACTUS_FLOWER);
/* 117 */     registerCompostableItem(0.3F, (ItemConvertible)Items.SHORT_DRY_GRASS);
/* 118 */     registerCompostableItem(0.3F, (ItemConvertible)Items.TALL_DRY_GRASS);
/* 119 */     registerCompostableItem(0.5F, (ItemConvertible)Items.DRIED_KELP_BLOCK);
/* 120 */     registerCompostableItem(0.5F, (ItemConvertible)Items.TALL_GRASS);
/* 121 */     registerCompostableItem(0.5F, (ItemConvertible)Items.FLOWERING_AZALEA_LEAVES);
/* 122 */     registerCompostableItem(0.5F, (ItemConvertible)Items.CACTUS);
/* 123 */     registerCompostableItem(0.5F, (ItemConvertible)Items.SUGAR_CANE);
/* 124 */     registerCompostableItem(0.5F, (ItemConvertible)Items.VINE);
/* 125 */     registerCompostableItem(0.5F, (ItemConvertible)Items.NETHER_SPROUTS);
/* 126 */     registerCompostableItem(0.5F, (ItemConvertible)Items.WEEPING_VINES);
/* 127 */     registerCompostableItem(0.5F, (ItemConvertible)Items.TWISTING_VINES);
/* 128 */     registerCompostableItem(0.5F, (ItemConvertible)Items.MELON_SLICE);
/* 129 */     registerCompostableItem(0.5F, (ItemConvertible)Items.GLOW_LICHEN);
/* 130 */     registerCompostableItem(0.65F, (ItemConvertible)Items.SEA_PICKLE);
/* 131 */     registerCompostableItem(0.65F, (ItemConvertible)Items.LILY_PAD);
/* 132 */     registerCompostableItem(0.65F, (ItemConvertible)Items.PUMPKIN);
/* 133 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CARVED_PUMPKIN);
/* 134 */     registerCompostableItem(0.65F, (ItemConvertible)Items.MELON);
/* 135 */     registerCompostableItem(0.65F, (ItemConvertible)Items.APPLE);
/* 136 */     registerCompostableItem(0.65F, (ItemConvertible)Items.BEETROOT);
/* 137 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CARROT);
/* 138 */     registerCompostableItem(0.65F, (ItemConvertible)Items.COCOA_BEANS);
/* 139 */     registerCompostableItem(0.65F, (ItemConvertible)Items.POTATO);
/* 140 */     registerCompostableItem(0.65F, (ItemConvertible)Items.WHEAT);
/* 141 */     registerCompostableItem(0.65F, (ItemConvertible)Items.BROWN_MUSHROOM);
/* 142 */     registerCompostableItem(0.65F, (ItemConvertible)Items.RED_MUSHROOM);
/* 143 */     registerCompostableItem(0.65F, (ItemConvertible)Items.MUSHROOM_STEM);
/* 144 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CRIMSON_FUNGUS);
/* 145 */     registerCompostableItem(0.65F, (ItemConvertible)Items.WARPED_FUNGUS);
/* 146 */     registerCompostableItem(0.65F, (ItemConvertible)Items.NETHER_WART);
/* 147 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CRIMSON_ROOTS);
/* 148 */     registerCompostableItem(0.65F, (ItemConvertible)Items.WARPED_ROOTS);
/* 149 */     registerCompostableItem(0.65F, (ItemConvertible)Items.SHROOMLIGHT);
/* 150 */     registerCompostableItem(0.65F, (ItemConvertible)Items.DANDELION);
/* 151 */     registerCompostableItem(0.65F, (ItemConvertible)Items.POPPY);
/* 152 */     registerCompostableItem(0.65F, (ItemConvertible)Items.BLUE_ORCHID);
/* 153 */     registerCompostableItem(0.65F, (ItemConvertible)Items.ALLIUM);
/* 154 */     registerCompostableItem(0.65F, (ItemConvertible)Items.AZURE_BLUET);
/* 155 */     registerCompostableItem(0.65F, (ItemConvertible)Items.RED_TULIP);
/* 156 */     registerCompostableItem(0.65F, (ItemConvertible)Items.ORANGE_TULIP);
/* 157 */     registerCompostableItem(0.65F, (ItemConvertible)Items.WHITE_TULIP);
/* 158 */     registerCompostableItem(0.65F, (ItemConvertible)Items.PINK_TULIP);
/* 159 */     registerCompostableItem(0.65F, (ItemConvertible)Items.OXEYE_DAISY);
/* 160 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CORNFLOWER);
/* 161 */     registerCompostableItem(0.65F, (ItemConvertible)Items.LILY_OF_THE_VALLEY);
/* 162 */     registerCompostableItem(0.65F, (ItemConvertible)Items.WITHER_ROSE);
/* 163 */     registerCompostableItem(0.65F, (ItemConvertible)Items.OPEN_EYEBLOSSOM);
/* 164 */     registerCompostableItem(0.65F, (ItemConvertible)Items.CLOSED_EYEBLOSSOM);
/* 165 */     registerCompostableItem(0.65F, (ItemConvertible)Items.FERN);
/* 166 */     registerCompostableItem(0.65F, (ItemConvertible)Items.SUNFLOWER);
/* 167 */     registerCompostableItem(0.65F, (ItemConvertible)Items.LILAC);
/* 168 */     registerCompostableItem(0.65F, (ItemConvertible)Items.ROSE_BUSH);
/* 169 */     registerCompostableItem(0.65F, (ItemConvertible)Items.PEONY);
/* 170 */     registerCompostableItem(0.65F, (ItemConvertible)Items.LARGE_FERN);
/* 171 */     registerCompostableItem(0.65F, (ItemConvertible)Items.SPORE_BLOSSOM);
/* 172 */     registerCompostableItem(0.65F, (ItemConvertible)Items.AZALEA);
/* 173 */     registerCompostableItem(0.65F, (ItemConvertible)Items.MOSS_BLOCK);
/* 174 */     registerCompostableItem(0.65F, (ItemConvertible)Items.PALE_MOSS_BLOCK);
/* 175 */     registerCompostableItem(0.65F, (ItemConvertible)Items.BIG_DRIPLEAF);
/* 176 */     registerCompostableItem(0.85F, (ItemConvertible)Items.HAY_BLOCK);
/* 177 */     registerCompostableItem(0.85F, (ItemConvertible)Items.BROWN_MUSHROOM_BLOCK);
/* 178 */     registerCompostableItem(0.85F, (ItemConvertible)Items.RED_MUSHROOM_BLOCK);
/* 179 */     registerCompostableItem(0.85F, (ItemConvertible)Items.NETHER_WART_BLOCK);
/* 180 */     registerCompostableItem(0.85F, (ItemConvertible)Items.WARPED_WART_BLOCK);
/* 181 */     registerCompostableItem(0.85F, (ItemConvertible)Items.FLOWERING_AZALEA);
/* 182 */     registerCompostableItem(0.85F, (ItemConvertible)Items.BREAD);
/* 183 */     registerCompostableItem(0.85F, (ItemConvertible)Items.BAKED_POTATO);
/* 184 */     registerCompostableItem(0.85F, (ItemConvertible)Items.COOKIE);
/* 185 */     registerCompostableItem(0.85F, (ItemConvertible)Items.TORCHFLOWER);
/* 186 */     registerCompostableItem(0.85F, (ItemConvertible)Items.PITCHER_PLANT);
/* 187 */     registerCompostableItem(1.0F, (ItemConvertible)Items.CAKE);
/* 188 */     registerCompostableItem(1.0F, (ItemConvertible)Items.PUMPKIN_PIE);
/*     */   }
/*     */   
/*     */   private static void registerCompostableItem(float levelIncreaseChance, ItemConvertible item) {
/* 192 */     ITEM_TO_LEVEL_INCREASE_CHANCE.put(item.asItem(), levelIncreaseChance);
/*     */   }
/*     */   
/*     */   public ComposterBlock(AbstractBlock.Settings settings) {
/* 196 */     super(settings);
/* 197 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LEVEL, Integer.valueOf(0)));
/*     */   }
/*     */   
/*     */   public static void playEffects(World world, BlockPos pos, boolean fill) {
/* 201 */     BlockState blockState = world.getBlockState(pos);
/* 202 */     world.playSoundAtBlockCenterClient(pos, fill ? SoundEvents.BLOCK_COMPOSTER_FILL_SUCCESS : SoundEvents.BLOCK_COMPOSTER_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*     */ 
/*     */     
/* 205 */     double d = blockState.getOutlineShape((BlockView)world, pos).getEndingCoord(Direction.Axis.Y, 0.5D, 0.5D) + 0.03125D;
/* 206 */     double e = 2.0D;
/* 207 */     double f = 0.1875D;
/* 208 */     double g = 0.625D;
/* 209 */     Random random = world.getRandom();
/*     */     
/* 211 */     for (int i = 0; i < 10; i++) {
/* 212 */       double h = random.nextGaussian() * 0.02D;
/* 213 */       double j = random.nextGaussian() * 0.02D;
/* 214 */       double k = random.nextGaussian() * 0.02D;
/* 215 */       world.addParticleClient((ParticleEffect)ParticleTypes.COMPOSTER, pos
/*     */           
/* 217 */           .getX() + 0.1875D + 0.625D * random.nextFloat(), pos
/* 218 */           .getY() + d + random.nextFloat() * (1.0D - d), pos
/* 219 */           .getZ() + 0.1875D + 0.625D * random.nextFloat(), h, j, k);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 229 */     return COLLISION_SHAPES_BY_LEVEL[((Integer)state.get((Property)LEVEL)).intValue()];
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) {
/* 234 */     return VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 239 */     return COLLISION_SHAPES_BY_LEVEL[0];
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 244 */     if (((Integer)state.get((Property)LEVEL)).intValue() == 7) {
/* 245 */       world.scheduleBlockTick(pos, state.getBlock(), 20);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 251 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 252 */     if (i < 8 && ITEM_TO_LEVEL_INCREASE_CHANCE.containsKey(stack.getItem())) {
/* 253 */       if (i < 7 && !world.isClient) {
/* 254 */         BlockState blockState = addToComposter((Entity)player, state, (WorldAccess)world, pos, stack);
/* 255 */         world.syncWorldEvent(1500, pos, (state != blockState) ? 1 : 0);
/* 256 */         player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/* 257 */         stack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */       } 
/*     */       
/* 260 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 262 */     return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 268 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 269 */     if (i == 8) {
/* 270 */       emptyFullComposter((Entity)player, state, world, pos);
/* 271 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 273 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockState compost(Entity user, BlockState state, ServerWorld world, ItemStack stack, BlockPos pos) {
/* 278 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 279 */     if (i < 7 && ITEM_TO_LEVEL_INCREASE_CHANCE.containsKey(stack.getItem())) {
/* 280 */       BlockState blockState = addToComposter(user, state, (WorldAccess)world, pos, stack);
/* 281 */       stack.decrement(1);
/* 282 */       return blockState;
/*     */     } 
/* 284 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockState emptyFullComposter(Entity user, BlockState state, World world, BlockPos pos) {
/* 289 */     if (!world.isClient) {
/* 290 */       Vec3d vec3d = Vec3d.add((Vec3i)pos, 0.5D, 1.01D, 0.5D).addRandom(world.random, 0.7F);
/* 291 */       ItemEntity itemEntity = new ItemEntity(world, vec3d.getX(), vec3d.getY(), vec3d.getZ(), new ItemStack((ItemConvertible)Items.BONE_MEAL));
/* 292 */       itemEntity.setToDefaultPickupDelay();
/* 293 */       world.spawnEntity((Entity)itemEntity);
/*     */     } 
/*     */     
/* 296 */     BlockState blockState = emptyComposter(user, state, (WorldAccess)world, pos);
/* 297 */     world.playSound(null, pos, SoundEvents.BLOCK_COMPOSTER_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 298 */     return blockState;
/*     */   }
/*     */   
/*     */   static BlockState emptyComposter(@Nullable Entity user, BlockState state, WorldAccess world, BlockPos pos) {
/* 302 */     BlockState blockState = (BlockState)state.with((Property)LEVEL, Integer.valueOf(0));
/* 303 */     world.setBlockState(pos, blockState, 3);
/* 304 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(user, blockState));
/* 305 */     return blockState;
/*     */   }
/*     */   
/*     */   static BlockState addToComposter(@Nullable Entity user, BlockState state, WorldAccess world, BlockPos pos, ItemStack stack) {
/* 309 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 310 */     float f = ITEM_TO_LEVEL_INCREASE_CHANCE.getFloat(stack.getItem());
/* 311 */     if ((i == 0 && f > 0.0F) || world.getRandom().nextDouble() < f) {
/*     */ 
/*     */       
/* 314 */       int j = i + 1;
/* 315 */       BlockState blockState = (BlockState)state.with((Property)LEVEL, Integer.valueOf(j));
/* 316 */       world.setBlockState(pos, blockState, 3);
/* 317 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(user, blockState));
/* 318 */       if (j == 7) {
/* 319 */         world.scheduleBlockTick(pos, state.getBlock(), 20);
/*     */       }
/*     */       
/* 322 */       return blockState;
/*     */     } 
/*     */     return state;
/*     */   }
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 328 */     if (((Integer)state.get((Property)LEVEL)).intValue() == 7) {
/* 329 */       world.setBlockState(pos, (BlockState)state.cycle((Property)LEVEL), 3);
/* 330 */       world.playSound(null, pos, SoundEvents.BLOCK_COMPOSTER_READY, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 336 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 341 */     return ((Integer)state.get((Property)LEVEL)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 346 */     builder.add(new Property[] { (Property)LEVEL });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 351 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SidedInventory getInventory(BlockState state, WorldAccess world, BlockPos pos) {
/* 356 */     int i = ((Integer)state.get((Property)LEVEL)).intValue();
/* 357 */     if (i == 8) {
/* 358 */       return new FullComposterInventory(state, world, pos, new ItemStack((ItemConvertible)Items.BONE_MEAL));
/*     */     }
/* 360 */     return (SidedInventory)((i < 7) ? new ComposterInventory(state, world, pos) : new DummyInventory());
/*     */   }
/*     */   static {
/*     */     COLLISION_SHAPES_BY_LEVEL = (VoxelShape[])Util.make(() -> {
/*     */           VoxelShape[] voxelShapes = Block.createShapeArray(8, ());
/*     */           voxelShapes[8] = voxelShapes[7];
/*     */           return (Supplier)voxelShapes;
/*     */         });
/*     */   }
/*     */   private static class ComposterInventory extends SimpleInventory implements SidedInventory { private final BlockState state; private final WorldAccess world;
/*     */     public ComposterInventory(BlockState state, WorldAccess world, BlockPos pos) {
/* 371 */       super(1);
/* 372 */       this.state = state;
/* 373 */       this.world = world;
/* 374 */       this.pos = pos;
/*     */     }
/*     */     private final BlockPos pos; private boolean dirty;
/*     */     
/*     */     public int getMaxCountPerStack() {
/* 379 */       return 1;
/*     */     }
/*     */ 
/*     */     
/*     */     public int[] getAvailableSlots(Direction side) {
/* 384 */       (new int[1])[0] = 0; return (side == Direction.UP) ? new int[1] : new int[0];
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 389 */       return (!this.dirty && dir == Direction.UP && ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.containsKey(stack.getItem()));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 394 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void markDirty() {
/* 399 */       ItemStack itemStack = getStack(0);
/* 400 */       if (!itemStack.isEmpty()) {
/* 401 */         this.dirty = true;
/* 402 */         BlockState blockState = ComposterBlock.addToComposter((Entity)null, this.state, this.world, this.pos, itemStack);
/* 403 */         this.world.syncWorldEvent(1500, this.pos, (blockState != this.state) ? 1 : 0);
/* 404 */         removeStack(0);
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class DummyInventory extends SimpleInventory implements SidedInventory {
/*     */     public DummyInventory() {
/* 411 */       super(0);
/*     */     }
/*     */ 
/*     */     
/*     */     public int[] getAvailableSlots(Direction side) {
/* 416 */       return new int[0];
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 421 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 426 */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FullComposterInventory extends SimpleInventory implements SidedInventory {
/*     */     private final BlockState state;
/*     */     private final WorldAccess world;
/*     */     private final BlockPos pos;
/*     */     private boolean dirty;
/*     */     
/*     */     public FullComposterInventory(BlockState state, WorldAccess world, BlockPos pos, ItemStack outputItem) {
/* 437 */       super(new ItemStack[] { outputItem });
/* 438 */       this.state = state;
/* 439 */       this.world = world;
/* 440 */       this.pos = pos;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getMaxCountPerStack() {
/* 445 */       return 1;
/*     */     }
/*     */ 
/*     */     
/*     */     public int[] getAvailableSlots(Direction side) {
/* 450 */       (new int[1])[0] = 0; return (side == Direction.DOWN) ? new int[1] : new int[0];
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 455 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 460 */       return (!this.dirty && dir == Direction.DOWN && stack.isOf(Items.BONE_MEAL));
/*     */     }
/*     */ 
/*     */     
/*     */     public void markDirty() {
/* 465 */       ComposterBlock.emptyComposter((Entity)null, this.state, this.world, this.pos);
/* 466 */       this.dirty = true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ComposterBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */