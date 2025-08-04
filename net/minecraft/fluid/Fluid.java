/*     */ package net.minecraft.fluid;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.util.collection.IdList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Fluid
/*     */ {
/*     */   public static final IdList<FluidState> STATE_IDS = new IdList();
/*     */   protected final StateManager<Fluid, FluidState> stateManager;
/*     */   private FluidState defaultState;
/*  34 */   private final RegistryEntry.Reference<Fluid> registryEntry = Registries.FLUID.createEntry(this); protected Fluid() { StateManager.Builder<Fluid, FluidState> builder = new StateManager.Builder(this);
/*  35 */     appendProperties(builder);
/*  36 */     this.stateManager = builder.build(Fluid::getDefaultState, FluidState::new);
/*  37 */     setDefaultState((FluidState)this.stateManager.getDefaultState()); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {}
/*     */   
/*     */   public StateManager<Fluid, FluidState> getStateManager() {
/*  44 */     return this.stateManager;
/*     */   }
/*     */   
/*     */   protected final void setDefaultState(FluidState state) {
/*  48 */     this.defaultState = state;
/*     */   }
/*     */   
/*     */   public final FluidState getDefaultState() {
/*  52 */     return this.defaultState;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract Item getBucketItem();
/*     */ 
/*     */   
/*     */   protected void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) {}
/*     */ 
/*     */   
/*     */   protected void onScheduledTick(ServerWorld world, BlockPos pos, BlockState blockState, FluidState fluidState) {}
/*     */ 
/*     */   
/*     */   protected void onRandomTick(ServerWorld world, BlockPos pos, FluidState state, Random random) {}
/*     */   
/*     */   protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {}
/*     */   
/*     */   @Nullable
/*     */   protected ParticleEffect getParticle() {
/*  71 */     return null;
/*     */   }
/*     */   
/*     */   protected abstract boolean canBeReplacedWith(FluidState paramFluidState, BlockView paramBlockView, BlockPos paramBlockPos, Fluid paramFluid, Direction paramDirection);
/*     */   
/*     */   protected abstract Vec3d getVelocity(BlockView paramBlockView, BlockPos paramBlockPos, FluidState paramFluidState);
/*     */   
/*     */   public abstract int getTickRate(WorldView paramWorldView);
/*     */   
/*     */   protected boolean hasRandomTicks() {
/*  81 */     return false;
/*     */   }
/*     */   
/*     */   protected boolean isEmpty() {
/*  85 */     return false;
/*     */   }
/*     */   
/*     */   protected abstract float getBlastResistance();
/*     */   
/*     */   public abstract float getHeight(FluidState paramFluidState, BlockView paramBlockView, BlockPos paramBlockPos);
/*     */   
/*     */   public abstract float getHeight(FluidState paramFluidState);
/*     */   
/*     */   protected abstract BlockState toBlockState(FluidState paramFluidState);
/*     */   
/*     */   public abstract boolean isStill(FluidState paramFluidState);
/*     */   
/*     */   public abstract int getLevel(FluidState paramFluidState);
/*     */   
/*     */   public boolean matchesType(Fluid fluid) {
/* 101 */     return (fluid == this);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public boolean isIn(TagKey<Fluid> tag) {
/* 106 */     return this.registryEntry.isIn(tag);
/*     */   }
/*     */   
/*     */   public abstract VoxelShape getShape(FluidState paramFluidState, BlockView paramBlockView, BlockPos paramBlockPos);
/*     */   
/*     */   @Nullable
/*     */   public Box getCollisionBox(FluidState state, BlockView world, BlockPos pos) {
/* 113 */     if (isEmpty()) {
/* 114 */       return null;
/*     */     }
/* 116 */     float f = state.getHeight(world, pos);
/* 117 */     return new Box(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1.0D, (pos.getY() + f), pos.getZ() + 1.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 125 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public RegistryEntry.Reference<Fluid> getRegistryEntry() {
/* 130 */     return this.registryEntry;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\Fluid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */