/*     */ package net.minecraft.fluid;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FluidBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.CollisionEvent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class WaterFluid extends FlowableFluid {
/*     */   public Fluid getFlowing() {
/*  35 */     return Fluids.FLOWING_WATER;
/*     */   }
/*     */ 
/*     */   
/*     */   public Fluid getStill() {
/*  40 */     return Fluids.WATER;
/*     */   }
/*     */ 
/*     */   
/*     */   public Item getBucketItem() {
/*  45 */     return Items.WATER_BUCKET;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) {
/*  50 */     if (!state.isStill() && !((Boolean)state.get((Property)FALLING)).booleanValue()) {
/*  51 */       if (random.nextInt(64) == 0) {
/*  52 */         world.playSoundClient(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_WATER_AMBIENT, SoundCategory.AMBIENT, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*  63 */     else if (random.nextInt(10) == 0) {
/*  64 */       world.addParticleClient((ParticleEffect)ParticleTypes.UNDERWATER, pos.getX() + random.nextDouble(), pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ParticleEffect getParticle() {
/*  73 */     return (ParticleEffect)ParticleTypes.DRIPPING_WATER;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isInfinite(ServerWorld world) {
/*  78 */     return world.getGameRules().getBoolean(GameRules.WATER_SOURCE_CONVERSION);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) {
/*  83 */     BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
/*  84 */     Block.dropStacks(state, world, pos, blockEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  89 */     handler.addEvent(CollisionEvent.EXTINGUISH);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxFlowDistance(WorldView world) {
/*  94 */     return 4;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState toBlockState(FluidState state) {
/*  99 */     return (BlockState)Blocks.WATER.getDefaultState().with((Property)FluidBlock.LEVEL, Integer.valueOf(getBlockStateLevel(state)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matchesType(Fluid fluid) {
/* 104 */     return (fluid == Fluids.WATER || fluid == Fluids.FLOWING_WATER);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLevelDecreasePerBlock(WorldView world) {
/* 109 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTickRate(WorldView world) {
/* 114 */     return 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) {
/* 119 */     return (direction == Direction.DOWN && !fluid.isIn(FluidTags.WATER));
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getBlastResistance() {
/* 124 */     return 100.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 129 */     return Optional.of(SoundEvents.ITEM_BUCKET_FILL);
/*     */   }
/*     */   
/*     */   public static class Flowing
/*     */     extends WaterFluid {
/*     */     protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
/* 135 */       super.appendProperties(builder);
/* 136 */       builder.add(new Property[] { (Property)LEVEL });
/*     */     }
/*     */ 
/*     */     
/*     */     public int getLevel(FluidState state) {
/* 141 */       return ((Integer)state.get((Property)LEVEL)).intValue();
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
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isStill(FluidState state)
/*     */     {
/* 158 */       return false; } } public static class Still extends WaterFluid { public boolean isStill(FluidState state) { return true; }
/*     */ 
/*     */     
/*     */     public int getLevel(FluidState state) {
/*     */       return 8;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\WaterFluid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */