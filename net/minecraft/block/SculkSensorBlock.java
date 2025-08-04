/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.SculkSensorBlockEntity;
/*     */ import net.minecraft.block.enums.SculkSensorPhase;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.DustColorTransitionParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SculkSensorBlock
/*     */   extends BlockWithEntity implements Waterloggable {
/*     */   public static final MapCodec<SculkSensorBlock> CODEC = createCodec(SculkSensorBlock::new);
/*     */   public static final int field_31239 = 30;
/*     */   public static final int field_44607 = 10;
/*     */   public static final EnumProperty<SculkSensorPhase> SCULK_SENSOR_PHASE = Properties.SCULK_SENSOR_PHASE;
/*     */   public static final IntProperty POWER = Properties.POWER;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape OUTLINE_SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D);
/*     */   private static final float[] RESONATION_NOTE_PITCHES;
/*     */   
/*     */   public MapCodec<? extends SculkSensorBlock> getCodec() {
/*  59 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SculkSensorBlock(AbstractBlock.Settings settings) {
/*  63 */     super(settings);
/*  64 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)SCULK_SENSOR_PHASE, (Comparable)SculkSensorPhase.INACTIVE)).with((Property)POWER, Integer.valueOf(0))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  70 */     BlockPos blockPos = ctx.getBlockPos();
/*  71 */     FluidState fluidState = ctx.getWorld().getFluidState(blockPos);
/*  72 */     return (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  77 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  82 */     if (getPhase(state) != SculkSensorPhase.ACTIVE) {
/*  83 */       if (getPhase(state) == SculkSensorPhase.COOLDOWN) {
/*  84 */         world.setBlockState(pos, (BlockState)state.with((Property)SCULK_SENSOR_PHASE, (Comparable)SculkSensorPhase.INACTIVE), 3);
/*  85 */         if (!((Boolean)state.get((Property)WATERLOGGED)).booleanValue())
/*  86 */           world.playSound(null, pos, SoundEvents.BLOCK_SCULK_SENSOR_CLICKING_STOP, SoundCategory.BLOCKS, 1.0F, world.random.nextFloat() * 0.2F + 0.8F); 
/*     */       } 
/*     */       return;
/*     */     } 
/*  90 */     setCooldown((World)world, pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/*  96 */     if (!world.isClient() && isInactive(state) && entity.getType() != EntityType.WARDEN) {
/*     */ 
/*     */       
/*  99 */       BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SculkSensorBlockEntity) { SculkSensorBlockEntity sculkSensorBlockEntity = (SculkSensorBlockEntity)blockEntity; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*     */           
/* 101 */           if (sculkSensorBlockEntity.getVibrationCallback().accepts(serverWorld, pos, (RegistryEntry)GameEvent.STEP, GameEvent.Emitter.of(state)))
/* 102 */             sculkSensorBlockEntity.getEventListener().forceListen(serverWorld, (RegistryEntry)GameEvent.STEP, GameEvent.Emitter.of(entity), entity.getPos());  }
/*     */          }
/*     */     
/* 105 */     }  super.onSteppedOn(world, pos, state, entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 110 */     if (world.isClient() || state.isOf(oldState.getBlock()))
/* 111 */       return;  if (((Integer)state.get((Property)POWER)).intValue() > 0 && !world.getBlockTickScheduler().isQueued(pos, this)) {
/* 112 */       world.setBlockState(pos, (BlockState)state.with((Property)POWER, Integer.valueOf(0)), 18);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 119 */     if (getPhase(state) == SculkSensorPhase.ACTIVE) {
/* 120 */       updateNeighbors((World)world, pos, state);
/*     */     }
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
/* 135 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 136 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 139 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   private static void updateNeighbors(World world, BlockPos pos, BlockState state) {
/* 143 */     Block block = state.getBlock();
/* 144 */     world.updateNeighbors(pos, block);
/* 145 */     world.updateNeighbors(pos.down(), block);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 151 */     return (BlockEntity)new SculkSensorBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 157 */     if (!world.isClient)
/*     */     {
/*     */ 
/*     */       
/* 161 */       return validateTicker(type, BlockEntityType.SCULK_SENSOR, (worldx, pos, statex, blockEntity) -> Vibrations.Ticker.tick(worldx, blockEntity.getVibrationListenerData(), blockEntity.getVibrationCallback()));
/*     */     }
/* 163 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 168 */     return OUTLINE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 173 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 178 */     return ((Integer)state.get((Property)POWER)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 183 */     return (direction == Direction.UP) ? state.getWeakRedstonePower(world, pos, direction) : 0;
/*     */   }
/*     */   
/*     */   public static SculkSensorPhase getPhase(BlockState state) {
/* 187 */     return (SculkSensorPhase)state.get((Property)SCULK_SENSOR_PHASE);
/*     */   }
/*     */   
/*     */   public static boolean isInactive(BlockState state) {
/* 191 */     return (getPhase(state) == SculkSensorPhase.INACTIVE);
/*     */   }
/*     */   
/*     */   public static void setCooldown(World world, BlockPos pos, BlockState state) {
/* 195 */     world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)SCULK_SENSOR_PHASE, (Comparable)SculkSensorPhase.COOLDOWN)).with((Property)POWER, Integer.valueOf(0)), 3);
/* 196 */     world.scheduleBlockTick(pos, state.getBlock(), 10);
/* 197 */     updateNeighbors(world, pos, state);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public int getCooldownTime() {
/* 202 */     return 30;
/*     */   }
/*     */   
/*     */   public void setActive(@Nullable Entity sourceEntity, World world, BlockPos pos, BlockState state, int power, int frequency) {
/* 206 */     world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)SCULK_SENSOR_PHASE, (Comparable)SculkSensorPhase.ACTIVE)).with((Property)POWER, Integer.valueOf(power)), 3);
/* 207 */     world.scheduleBlockTick(pos, state.getBlock(), getCooldownTime());
/* 208 */     updateNeighbors(world, pos, state);
/* 209 */     tryResonate(sourceEntity, world, pos, frequency);
/* 210 */     world.emitGameEvent(sourceEntity, (RegistryEntry)GameEvent.SCULK_SENSOR_TENDRILS_CLICKING, pos);
/* 211 */     if (!((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 212 */       world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_SCULK_SENSOR_CLICKING, SoundCategory.BLOCKS, 1.0F, world.random.nextFloat() * 0.2F + 0.8F);
/*     */     }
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
/*     */   public static void tryResonate(@Nullable Entity sourceEntity, World world, BlockPos pos, int frequency) {
/* 226 */     for (Direction direction : Direction.values()) {
/* 227 */       BlockPos blockPos = pos.offset(direction);
/* 228 */       BlockState blockState = world.getBlockState(blockPos);
/* 229 */       if (blockState.isIn(BlockTags.VIBRATION_RESONATORS)) {
/* 230 */         world.emitGameEvent(Vibrations.getResonation(frequency), blockPos, GameEvent.Emitter.of(sourceEntity, blockState));
/* 231 */         float f = RESONATION_NOTE_PITCHES[frequency];
/* 232 */         world.playSound(null, blockPos, SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE, SoundCategory.BLOCKS, 1.0F, f);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 239 */     if (getPhase(state) != SculkSensorPhase.ACTIVE)
/* 240 */       return;  Direction direction = Direction.random(random);
/* 241 */     if (direction == Direction.UP || direction == Direction.DOWN)
/* 242 */       return;  double d = pos.getX() + 0.5D + ((direction.getOffsetX() == 0) ? (0.5D - random.nextDouble()) : (direction.getOffsetX() * 0.6D));
/* 243 */     double e = pos.getY() + 0.25D;
/* 244 */     double f = pos.getZ() + 0.5D + ((direction.getOffsetZ() == 0) ? (0.5D - random.nextDouble()) : (direction.getOffsetZ() * 0.6D));
/* 245 */     double g = random.nextFloat() * 0.04D;
/* 246 */     world.addParticleClient((ParticleEffect)DustColorTransitionParticleEffect.DEFAULT, d, e, f, 0.0D, g, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 253 */     builder.add(new Property[] { (Property)SCULK_SENSOR_PHASE, (Property)POWER, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 258 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 263 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SculkSensorBlockEntity) { SculkSensorBlockEntity sculkSensorBlockEntity = (SculkSensorBlockEntity)blockEntity;
/* 264 */       return (getPhase(state) == SculkSensorPhase.ACTIVE) ? sculkSensorBlockEntity.getLastVibrationFrequency() : 0; }
/*     */     
/* 266 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 272 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/* 277 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 282 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 283 */     if (dropExperience)
/* 284 */       dropExperienceWhenMined(world, pos, tool, (IntProvider)ConstantIntProvider.create(5)); 
/*     */   }
/*     */   
/*     */   static {
/*     */     RESONATION_NOTE_PITCHES = (float[])Util.make(new float[16], frequency -> {
/*     */           int[] is = { 
/*     */               0, 0, 2, 4, 6, 7, 9, 10, 12, 14, 
/*     */               15, 18, 19, 21, 22, 24 };
/*     */           for (int i = 0; i < 16; i++)
/*     */             frequency[i] = NoteBlock.getNotePitch(is[i]); 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkSensorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */