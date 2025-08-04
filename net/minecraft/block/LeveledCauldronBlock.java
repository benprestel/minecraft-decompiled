/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.block.cauldron.CauldronBehavior;
/*     */ import net.minecraft.entity.CollisionEvent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class LeveledCauldronBlock extends AbstractCauldronBlock {
/*     */   public static final MapCodec<LeveledCauldronBlock> CODEC;
/*  30 */   public static final IntProperty LEVEL = Properties.LEVEL_3; public static final int MIN_LEVEL = 1; public static final int MAX_LEVEL = 3; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Biome.Precipitation.CODEC.fieldOf("precipitation").forGetter(()), (App)CauldronBehavior.CODEC.fieldOf("interactions").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, LeveledCauldronBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int BASE_FLUID_HEIGHT = 6;
/*     */ 
/*     */ 
/*     */   
/*     */   private static final double FLUID_HEIGHT_PER_LEVEL = 3.0D;
/*     */ 
/*     */ 
/*     */   
/*  44 */   private static final VoxelShape[] INSIDE_COLLISION_SHAPE_BY_LEVEL = (VoxelShape[])Util.make(() -> Block.createShapeArray(2, ()));
/*     */ 
/*     */   
/*     */   private final Biome.Precipitation precipitation;
/*     */ 
/*     */   
/*     */   public MapCodec<LeveledCauldronBlock> getCodec() {
/*  51 */     return CODEC;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LeveledCauldronBlock(Biome.Precipitation precipitation, CauldronBehavior.CauldronBehaviorMap behaviorMap, AbstractBlock.Settings settings) {
/*  58 */     super(settings, behaviorMap);
/*  59 */     this.precipitation = precipitation;
/*  60 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LEVEL, Integer.valueOf(1)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFull(BlockState state) {
/*  65 */     return (((Integer)state.get((Property)LEVEL)).intValue() == 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canBeFilledByDripstone(Fluid fluid) {
/*  70 */     return (fluid == Fluids.WATER && this.precipitation == Biome.Precipitation.RAIN);
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getFluidHeight(BlockState state) {
/*  75 */     return getFluidHeight(((Integer)state.get((Property)LEVEL)).intValue()) / 16.0D;
/*     */   }
/*     */   
/*     */   private static double getFluidHeight(int level) {
/*  79 */     return 6.0D + level * 3.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/*  84 */     return INSIDE_COLLISION_SHAPE_BY_LEVEL[((Integer)state.get((Property)LEVEL)).intValue() - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  89 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  90 */       BlockPos blockPos = pos.toImmutable();
/*  91 */       handler.addPreCallback(CollisionEvent.EXTINGUISH, collidedEntity -> {
/*     */             if (collidedEntity.isOnFire() && collidedEntity.canModifyAt(serverWorld, blockPos)) {
/*     */               onFireCollision(blockState, world, blockPos);
/*     */             }
/*     */           }); }
/*     */ 
/*     */     
/*  98 */     handler.addEvent(CollisionEvent.EXTINGUISH);
/*     */   }
/*     */   
/*     */   private void onFireCollision(BlockState state, World world, BlockPos pos) {
/* 102 */     if (this.precipitation == Biome.Precipitation.SNOW) {
/* 103 */       decrementFluidLevel((BlockState)Blocks.WATER_CAULDRON.getDefaultState().with((Property)LEVEL, state.get((Property)LEVEL)), world, pos);
/*     */     } else {
/* 105 */       decrementFluidLevel(state, world, pos);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void decrementFluidLevel(BlockState state, World world, BlockPos pos) {
/* 110 */     int i = ((Integer)state.get((Property)LEVEL)).intValue() - 1;
/* 111 */     BlockState blockState = (i == 0) ? Blocks.CAULDRON.getDefaultState() : (BlockState)state.with((Property)LEVEL, Integer.valueOf(i));
/* 112 */     world.setBlockState(pos, blockState);
/* 113 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/*     */   }
/*     */ 
/*     */   
/*     */   public void precipitationTick(BlockState state, World world, BlockPos pos, Biome.Precipitation precipitation) {
/* 118 */     if (!CauldronBlock.canFillWithPrecipitation(world, precipitation) || ((Integer)state.get((Property)LEVEL)).intValue() == 3 || precipitation != this.precipitation)
/* 119 */       return;  BlockState blockState = (BlockState)state.cycle((Property)LEVEL);
/* 120 */     world.setBlockState(pos, blockState);
/* 121 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 127 */     return ((Integer)state.get((Property)LEVEL)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 132 */     builder.add(new Property[] { (Property)LEVEL });
/*     */   }
/*     */ 
/*     */   
/*     */   protected void fillFromDripstone(BlockState state, World world, BlockPos pos, Fluid fluid) {
/* 137 */     if (isFull(state))
/* 138 */       return;  BlockState blockState = (BlockState)state.with((Property)LEVEL, Integer.valueOf(((Integer)state.get((Property)LEVEL)).intValue() + 1));
/* 139 */     world.setBlockState(pos, blockState);
/* 140 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/* 141 */     world.syncWorldEvent(1047, pos, 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LeveledCauldronBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */