/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.CampfireBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.recipe.CampfireCookingRecipe;
/*     */ import net.minecraft.recipe.RecipePropertySet;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CampfireBlock extends BlockWithEntity implements Waterloggable {
/*  57 */   public static final BooleanProperty LIT = Properties.LIT; public static final MapCodec<CampfireBlock> CODEC; public static final BooleanProperty SIGNAL_FIRE = Properties.SIGNAL_FIRE; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING; private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 7.0D); private static final VoxelShape SMOKEY_SHAPE = Block.createColumnShape(4.0D, 0.0D, 16.0D); private static final int field_31049 = 5; private final boolean emitsParticles; private final int fireDamage; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("spawn_particles").forGetter(()), (App)Codec.intRange(0, 1000).fieldOf("fire_damage").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CampfireBlock::new)); }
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
/*     */   public MapCodec<CampfireBlock> getCodec() {
/*  79 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CampfireBlock(boolean emitsParticles, int fireDamage, AbstractBlock.Settings settings) {
/*  83 */     super(settings);
/*  84 */     this.emitsParticles = emitsParticles;
/*  85 */     this.fireDamage = fireDamage;
/*  86 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LIT, Boolean.valueOf(true))).with((Property)SIGNAL_FIRE, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  91 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CampfireBlockEntity) { CampfireBlockEntity campfireBlockEntity = (CampfireBlockEntity)blockEntity;
/*  92 */       ItemStack itemStack = player.getStackInHand(hand);
/*  93 */       if (world.getRecipeManager().getPropertySet(RecipePropertySet.CAMPFIRE_INPUT).canUse(itemStack)) {
/*  94 */         if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (campfireBlockEntity.addItem(serverWorld, (LivingEntity)player, itemStack)) {
/*  95 */             player.incrementStat(Stats.INTERACT_WITH_CAMPFIRE);
/*  96 */             return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */           }  }
/*     */         
/*  99 */         return (ActionResult)ActionResult.CONSUME;
/*     */       }  }
/*     */ 
/*     */     
/* 103 */     return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 108 */     if (((Boolean)state.get((Property)LIT)).booleanValue() && entity instanceof LivingEntity) {
/* 109 */       entity.serverDamage(world.getDamageSources().campfire(), this.fireDamage);
/*     */     }
/*     */     
/* 112 */     super.onEntityCollision(state, world, pos, entity, handler);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 118 */     World world = ctx.getWorld();
/* 119 */     BlockPos blockPos = ctx.getBlockPos();
/* 120 */     boolean bl = (world.getFluidState(blockPos).getFluid() == Fluids.WATER);
/* 121 */     return (BlockState)((BlockState)((BlockState)((BlockState)getDefaultState()
/* 122 */       .with((Property)WATERLOGGED, Boolean.valueOf(bl)))
/* 123 */       .with((Property)SIGNAL_FIRE, Boolean.valueOf(isSignalFireBaseBlock(world.getBlockState(blockPos.down())))))
/* 124 */       .with((Property)LIT, Boolean.valueOf(!bl)))
/* 125 */       .with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing());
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
/* 139 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 140 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 143 */     if (direction == Direction.DOWN)
/* 144 */       return (BlockState)state.with((Property)SIGNAL_FIRE, Boolean.valueOf(isSignalFireBaseBlock(neighborState))); 
/* 145 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   private boolean isSignalFireBaseBlock(BlockState state) {
/* 149 */     return state.isOf(Blocks.HAY_BLOCK);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 154 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 159 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/* 160 */       return;  if (random.nextInt(10) == 0) {
/* 161 */       world.playSoundClient(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_CAMPFIRE_CRACKLE, SoundCategory.BLOCKS, 0.5F + random.nextFloat(), random.nextFloat() * 0.7F + 0.6F, false);
/*     */     }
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
/* 173 */     if (this.emitsParticles && random.nextInt(5) == 0) {
/* 174 */       for (int i = 0; i < random.nextInt(1) + 1; i++) {
/* 175 */         world.addParticleClient((ParticleEffect)ParticleTypes.LAVA, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, (random.nextFloat() / 2.0F), 5.0E-5D, (random.nextFloat() / 2.0F));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void extinguish(@Nullable Entity entity, WorldAccess world, BlockPos pos, BlockState state) {
/* 184 */     if (world.isClient()) {
/* 185 */       for (int i = 0; i < 20; i++) {
/* 186 */         spawnSmokeParticle((World)world, pos, ((Boolean)state.get((Property)SIGNAL_FIRE)).booleanValue(), true);
/*     */       }
/*     */     }
/*     */     
/* 190 */     world.emitGameEvent(entity, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 195 */     if (!((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue() && fluidState.getFluid() == Fluids.WATER) {
/* 196 */       boolean bl = ((Boolean)state.get((Property)LIT)).booleanValue();
/* 197 */       if (bl) {
/* 198 */         if (!world.isClient()) {
/* 199 */           world.playSound(null, pos, SoundEvents.ENTITY_GENERIC_EXTINGUISH_FIRE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */         }
/*     */         
/* 202 */         extinguish((Entity)null, world, pos, state);
/*     */       } 
/*     */       
/* 205 */       world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)WATERLOGGED, Boolean.valueOf(true))).with((Property)LIT, Boolean.valueOf(false)), 3);
/* 206 */       world.scheduleFluidTick(pos, fluidState.getFluid(), fluidState.getFluid().getTickRate((WorldView)world));
/* 207 */       return true;
/*     */     } 
/* 209 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 215 */     BlockPos blockPos = hit.getBlockPos();
/* 216 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (projectile.isOnFire() && projectile.canModifyAt(serverWorld, blockPos) && !((Boolean)state.get((Property)LIT)).booleanValue() && !((Boolean)state.get((Property)WATERLOGGED)).booleanValue())
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 221 */         world.setBlockState(blockPos, (BlockState)state.with((Property)Properties.LIT, Boolean.valueOf(true)), 11); }  }
/*     */   
/*     */   }
/*     */   
/*     */   public static void spawnSmokeParticle(World world, BlockPos pos, boolean isSignal, boolean lotsOfSmoke) {
/* 226 */     Random random = world.getRandom();
/* 227 */     SimpleParticleType simpleParticleType = isSignal ? ParticleTypes.CAMPFIRE_SIGNAL_SMOKE : ParticleTypes.CAMPFIRE_COSY_SMOKE;
/* 228 */     world.addImportantParticleClient((ParticleEffect)simpleParticleType, true, pos
/*     */ 
/*     */         
/* 231 */         .getX() + 0.5D + random.nextDouble() / 3.0D * (random.nextBoolean() ? true : -1), pos
/* 232 */         .getY() + random.nextDouble() + random.nextDouble(), pos
/* 233 */         .getZ() + 0.5D + random.nextDouble() / 3.0D * (random.nextBoolean() ? true : -1), 0.0D, 0.07D, 0.0D);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 238 */     if (lotsOfSmoke) {
/* 239 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, pos
/*     */           
/* 241 */           .getX() + 0.5D + random.nextDouble() / 4.0D * (random.nextBoolean() ? true : -1), pos
/* 242 */           .getY() + 0.4D, pos
/* 243 */           .getZ() + 0.5D + random.nextDouble() / 4.0D * (random.nextBoolean() ? true : -1), 0.0D, 0.005D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLitCampfireInRange(World world, BlockPos pos) {
/* 252 */     for (int i = 1; i <= 5; i++) {
/* 253 */       BlockPos blockPos = pos.down(i);
/* 254 */       BlockState blockState = world.getBlockState(blockPos);
/* 255 */       if (isLitCampfire(blockState)) {
/* 256 */         return true;
/*     */       }
/*     */       
/* 259 */       boolean bl = VoxelShapes.matchesAnywhere(SMOKEY_SHAPE, blockState.getCollisionShape((BlockView)world, pos, ShapeContext.absent()), BooleanBiFunction.AND);
/* 260 */       if (bl) {
/* 261 */         BlockState blockState2 = world.getBlockState(blockPos.down());
/* 262 */         return isLitCampfire(blockState2);
/*     */       } 
/*     */     } 
/*     */     
/* 266 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean isLitCampfire(BlockState state) {
/* 270 */     return (state.contains((Property)LIT) && state.isIn(BlockTags.CAMPFIRES) && ((Boolean)state.get((Property)LIT)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 275 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 280 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 285 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 290 */     builder.add(new Property[] { (Property)LIT, (Property)SIGNAL_FIRE, (Property)WATERLOGGED, (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 295 */     return (BlockEntity)new CampfireBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 301 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 302 */       if (((Boolean)state.get((Property)LIT)).booleanValue()) {
/*     */         
/* 304 */         ServerRecipeManager.MatchGetter<SingleStackRecipeInput, CampfireCookingRecipe> matchGetter = ServerRecipeManager.createCachedMatchGetter(RecipeType.CAMPFIRE_COOKING);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 309 */         return validateTicker(type, BlockEntityType.CAMPFIRE, (world, pos, state, blockEntity) -> CampfireBlockEntity.litServerTick(serverWorld, pos, state, blockEntity, matchGetter));
/*     */       } 
/*     */       
/* 312 */       return validateTicker(type, BlockEntityType.CAMPFIRE, CampfireBlockEntity::unlitServerTick); }
/*     */ 
/*     */     
/* 315 */     return ((Boolean)state.get((Property)LIT)).booleanValue() ? validateTicker(type, BlockEntityType.CAMPFIRE, CampfireBlockEntity::clientTick) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 321 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean canBeLit(BlockState state) {
/* 325 */     return (state.isIn(BlockTags.CAMPFIRES, statex -> (statex.contains((Property)WATERLOGGED) && statex.contains((Property)LIT))) && !((Boolean)state.get((Property)WATERLOGGED)).booleanValue() && !((Boolean)state.get((Property)LIT)).booleanValue());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CampfireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */