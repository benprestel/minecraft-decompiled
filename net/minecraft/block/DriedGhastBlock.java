/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.passive.HappyGhastEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DriedGhastBlock extends HorizontalFacingBlock implements Waterloggable {
/*     */   public static final MapCodec<DriedGhastBlock> CODEC = createCodec(DriedGhastBlock::new);
/*     */   public static final int MAX_HYDRATION = 3;
/*     */   public static final IntProperty HYDRATION = Properties.HYDRATION;
/*     */   
/*     */   public MapCodec<DriedGhastBlock> getCodec() {
/*  45 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final int HYDRATION_TICK_TIME = 5000; private static final VoxelShape SHAPE = Block.createColumnShape(10.0D, 10.0D, 0.0D, 10.0D);
/*     */   public DriedGhastBlock(AbstractBlock.Settings settings) {
/*  49 */     super(settings);
/*  50 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)HYDRATION, Integer.valueOf(0))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  55 */     builder.add(new Property[] { (Property)FACING, (Property)HYDRATION, (Property)WATERLOGGED });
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
/*  69 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  70 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  73 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     return SHAPE;
/*     */   }
/*     */   
/*     */   public int getHydration(BlockState state) {
/*  82 */     return ((Integer)state.get((Property)HYDRATION)).intValue();
/*     */   }
/*     */   
/*     */   private boolean isFullyHydrated(BlockState state) {
/*  86 */     return (getHydration(state) == 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  91 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  92 */       tickHydration(state, world, pos, random); return;
/*     */     } 
/*  94 */     int i = getHydration(state);
/*  95 */     if (i > 0) {
/*  96 */       world.setBlockState(pos, (BlockState)state.with((Property)HYDRATION, Integer.valueOf(i - 1)), 2);
/*  97 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void tickHydration(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 103 */     if (!isFullyHydrated(state)) {
/* 104 */       world.playSound(null, pos, SoundEvents.BLOCK_DRIED_GHAST_TRANSITION, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 105 */       world.setBlockState(pos, (BlockState)state.with((Property)HYDRATION, Integer.valueOf(getHydration(state) + 1)), 2);
/* 106 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
/*     */     } else {
/* 108 */       spawnGhastling(world, pos, state);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void spawnGhastling(ServerWorld world, BlockPos pos, BlockState state) {
/* 113 */     world.removeBlock(pos, false);
/* 114 */     HappyGhastEntity happyGhastEntity = (HappyGhastEntity)EntityType.HAPPY_GHAST.create((World)world, SpawnReason.BREEDING);
/* 115 */     if (happyGhastEntity != null) {
/* 116 */       Vec3d vec3d = pos.toBottomCenterPos();
/* 117 */       happyGhastEntity.setBaby(true);
/* 118 */       float f = Direction.getHorizontalDegreesOrThrow((Direction)state.get((Property)FACING));
/* 119 */       happyGhastEntity.setHeadYaw(f);
/* 120 */       happyGhastEntity.refreshPositionAndAngles(vec3d.getX(), vec3d.getY(), vec3d.getZ(), f, 0.0F);
/* 121 */       world.spawnEntity((Entity)happyGhastEntity);
/* 122 */       world.playSoundFromEntity(null, (Entity)happyGhastEntity, SoundEvents.ENTITY_GHASTLING_SPAWN, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 128 */     double d = pos.getX() + 0.5D;
/* 129 */     double e = pos.getY() + 0.5D;
/* 130 */     double f = pos.getZ() + 0.5D;
/* 131 */     if (!((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 132 */       if (random.nextInt(40) == 0 && world.getBlockState(pos.down()).isIn(BlockTags.TRIGGERS_AMBIENT_DRIED_GHAST_BLOCK_SOUNDS)) {
/* 133 */         world.playSoundClient(d, e, f, SoundEvents.BLOCK_DRIED_GHAST_AMBIENT, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*     */       }
/*     */       
/* 136 */       if (random.nextInt(6) == 0) {
/* 137 */         world.addParticleClient((ParticleEffect)ParticleTypes.WHITE_SMOKE, d, e, f, 0.0D, 0.02D, 0.0D);
/*     */       }
/*     */     } else {
/* 140 */       if (random.nextInt(40) == 0) {
/* 141 */         world.playSoundClient(d, e, f, SoundEvents.BLOCK_DRIED_GHAST_AMBIENT_WATER, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*     */       }
/*     */       
/* 144 */       if (random.nextInt(6) == 0) {
/* 145 */         world.addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, d + ((random.nextFloat() * 2.0F - 1.0F) / 3.0F), e + 0.4D, f + ((random.nextFloat() * 2.0F - 1.0F) / 3.0F), 0.0D, random.nextFloat(), 0.0D);
/*     */       }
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
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 160 */     if ((((Boolean)state.get((Property)WATERLOGGED)).booleanValue() || ((Integer)state.get((Property)HYDRATION)).intValue() > 0) && !world.getBlockTickScheduler().isQueued(pos, this)) {
/* 161 */       world.scheduleBlockTick(pos, this, 5000);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 167 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 168 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/* 169 */     return (BlockState)((BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl))).with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 174 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */   
/*     */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState)
/*     */   {
/* 179 */     if (((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue() || fluidState.getFluid() != Fluids.WATER)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 188 */       return false; } 
/*     */     if (!world.isClient()) {
/*     */       world.setBlockState(pos, (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true)), 3);
/*     */       world.scheduleFluidTick(pos, fluidState.getFluid(), fluidState.getFluid().getTickRate((WorldView)world));
/*     */       world.playSound(null, pos, SoundEvents.BLOCK_DRIED_GHAST_PLACE_IN_WATER, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/* 194 */     return true; } public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) { super.onPlaced(world, pos, state, placer, itemStack);
/* 195 */     world.playSound(null, pos, ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? SoundEvents.BLOCK_DRIED_GHAST_PLACE_IN_WATER : SoundEvents.BLOCK_DRIED_GHAST_PLACE, SoundCategory.BLOCKS, 1.0F, 1.0F); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 202 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DriedGhastBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */