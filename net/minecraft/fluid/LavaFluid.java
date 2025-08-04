/*     */ package net.minecraft.fluid;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FluidBlock;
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
/*     */ public abstract class LavaFluid
/*     */   extends FlowableFluid
/*     */ {
/*     */   public static final float MIN_HEIGHT_TO_REPLACE = 0.44444445F;
/*     */   
/*     */   public Fluid getFlowing() {
/*  38 */     return Fluids.FLOWING_LAVA;
/*     */   }
/*     */ 
/*     */   
/*     */   public Fluid getStill() {
/*  43 */     return Fluids.LAVA;
/*     */   }
/*     */ 
/*     */   
/*     */   public Item getBucketItem() {
/*  48 */     return Items.LAVA_BUCKET;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(World world, BlockPos pos, FluidState state, Random random) {
/*  53 */     BlockPos blockPos = pos.up();
/*  54 */     if (world.getBlockState(blockPos).isAir() && !world.getBlockState(blockPos).isOpaqueFullCube()) {
/*  55 */       if (random.nextInt(100) == 0) {
/*  56 */         double d = pos.getX() + random.nextDouble();
/*  57 */         double e = pos.getY() + 1.0D;
/*  58 */         double f = pos.getZ() + random.nextDouble();
/*  59 */         world.addParticleClient((ParticleEffect)ParticleTypes.LAVA, d, e, f, 0.0D, 0.0D, 0.0D);
/*  60 */         world.playSoundClient(d, e, f, SoundEvents.BLOCK_LAVA_POP, SoundCategory.AMBIENT, 0.2F + random.nextFloat() * 0.2F, 0.9F + random.nextFloat() * 0.15F, false);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  65 */       if (random.nextInt(200) == 0) {
/*  66 */         world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_LAVA_AMBIENT, SoundCategory.AMBIENT, 0.2F + random.nextFloat() * 0.2F, 0.9F + random.nextFloat() * 0.15F, false);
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
/*     */   
/*     */   public void onRandomTick(ServerWorld world, BlockPos pos, FluidState state, Random random) {
/*  82 */     if (!world.getGameRules().getBoolean(GameRules.DO_FIRE_TICK))
/*  83 */       return;  if (!world.getGameRules().getBoolean(GameRules.ALLOW_FIRE_TICKS_AWAY_FROM_PLAYER) && !world.shouldTickBlockAt(pos))
/*  84 */       return;  int i = random.nextInt(3);
/*  85 */     if (i > 0) {
/*  86 */       BlockPos blockPos = pos;
/*     */       
/*  88 */       for (int j = 0; j < i; j++) {
/*  89 */         blockPos = blockPos.add(random.nextInt(3) - 1, 1, random.nextInt(3) - 1);
/*  90 */         if (!world.isPosLoaded(blockPos)) {
/*     */           return;
/*     */         }
/*     */         
/*  94 */         BlockState blockState = world.getBlockState(blockPos);
/*  95 */         if (blockState.isAir()) {
/*  96 */           if (canLightFire((WorldView)world, blockPos)) {
/*  97 */             world.setBlockState(blockPos, AbstractFireBlock.getState((BlockView)world, blockPos));
/*     */             return;
/*     */           } 
/* 100 */         } else if (blockState.blocksMovement()) {
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 105 */       for (int k = 0; k < 3; k++) {
/* 106 */         BlockPos blockPos2 = pos.add(random.nextInt(3) - 1, 0, random.nextInt(3) - 1);
/* 107 */         if (!world.isPosLoaded(blockPos2)) {
/*     */           return;
/*     */         }
/*     */         
/* 111 */         if (world.isAir(blockPos2.up()) && hasBurnableBlock((WorldView)world, blockPos2)) {
/* 112 */           world.setBlockState(blockPos2.up(), AbstractFireBlock.getState((BlockView)world, blockPos2));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 122 */     handler.addEvent(CollisionEvent.LAVA_IGNITE);
/* 123 */     handler.addPostCallback(CollisionEvent.LAVA_IGNITE, Entity::setOnFireFromLava);
/*     */   }
/*     */   
/*     */   private boolean canLightFire(WorldView world, BlockPos pos) {
/* 127 */     for (Direction direction : Direction.values()) {
/* 128 */       if (hasBurnableBlock(world, pos.offset(direction))) {
/* 129 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     return false;
/*     */   }
/*     */   
/*     */   private boolean hasBurnableBlock(WorldView world, BlockPos pos) {
/* 137 */     return (world.isInHeightLimit(pos.getY()) && !world.isChunkLoaded(pos)) ? false : world.getBlockState(pos).isBurnable();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ParticleEffect getParticle() {
/* 143 */     return (ParticleEffect)ParticleTypes.DRIPPING_LAVA;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) {
/* 148 */     playExtinguishEvent(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxFlowDistance(WorldView world) {
/* 153 */     return world.getDimension().ultrawarm() ? 4 : 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState toBlockState(FluidState state) {
/* 158 */     return (BlockState)Blocks.LAVA.getDefaultState().with((Property)FluidBlock.LEVEL, Integer.valueOf(getBlockStateLevel(state)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matchesType(Fluid fluid) {
/* 163 */     return (fluid == Fluids.LAVA || fluid == Fluids.FLOWING_LAVA);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLevelDecreasePerBlock(WorldView world) {
/* 168 */     return world.getDimension().ultrawarm() ? 1 : 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) {
/* 173 */     return (state.getHeight(world, pos) >= 0.44444445F && fluid.isIn(FluidTags.WATER));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTickRate(WorldView world) {
/* 178 */     return world.getDimension().ultrawarm() ? 10 : 30;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNextTickDelay(World world, BlockPos pos, FluidState oldState, FluidState newState) {
/* 183 */     int i = getTickRate((WorldView)world);
/* 184 */     if (!oldState.isEmpty() && !newState.isEmpty() && !((Boolean)oldState.get((Property)FALLING)).booleanValue() && !((Boolean)newState.get((Property)FALLING)).booleanValue() && newState.getHeight((BlockView)world, pos) > oldState.getHeight((BlockView)world, pos) && world.getRandom().nextInt(4) != 0)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 190 */       i *= 4;
/*     */     }
/*     */     
/* 193 */     return i;
/*     */   }
/*     */   
/*     */   private void playExtinguishEvent(WorldAccess world, BlockPos pos) {
/* 197 */     world.syncWorldEvent(1501, pos, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isInfinite(ServerWorld world) {
/* 202 */     return world.getGameRules().getBoolean(GameRules.LAVA_SOURCE_CONVERSION);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void flow(WorldAccess world, BlockPos pos, BlockState state, Direction direction, FluidState fluidState) {
/* 207 */     if (direction == Direction.DOWN) {
/* 208 */       FluidState fluidState2 = world.getFluidState(pos);
/* 209 */       if (isIn(FluidTags.LAVA) && fluidState2.isIn(FluidTags.WATER)) {
/* 210 */         if (state.getBlock() instanceof FluidBlock) {
/* 211 */           world.setBlockState(pos, Blocks.STONE.getDefaultState(), 3);
/*     */         }
/*     */         
/* 214 */         playExtinguishEvent(world, pos);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 219 */     super.flow(world, pos, state, direction, fluidState);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks() {
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getBlastResistance() {
/* 229 */     return 100.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 234 */     return Optional.of(SoundEvents.ITEM_BUCKET_FILL_LAVA);
/*     */   }
/*     */   
/*     */   public static class Flowing
/*     */     extends LavaFluid {
/*     */     protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
/* 240 */       super.appendProperties(builder);
/* 241 */       builder.add(new Property[] { (Property)LEVEL });
/*     */     }
/*     */ 
/*     */     
/*     */     public int getLevel(FluidState state) {
/* 246 */       return ((Integer)state.get((Property)LEVEL)).intValue();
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
/* 263 */       return false; } } public static class Still extends LavaFluid { public boolean isStill(FluidState state) { return true; }
/*     */ 
/*     */     
/*     */     public int getLevel(FluidState state) {
/*     */       return 8;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\LavaFluid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */