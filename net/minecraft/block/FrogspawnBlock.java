/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.passive.TadpoleEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class FrogspawnBlock extends Block {
/*     */   public static final MapCodec<FrogspawnBlock> CODEC = createCodec(FrogspawnBlock::new);
/*     */   private static final int MIN_TADPOLES = 2;
/*     */   private static final int MAX_TADPOLES = 5;
/*     */   private static final int MIN_HATCH_TIME = 3600;
/*     */   private static final int MAX_HATCH_TIME = 12000;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 1.5D);
/*     */   private static int minHatchTime = 3600;
/*     */   private static int maxHatchTime = 12000;
/*     */   
/*     */   public MapCodec<FrogspawnBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FrogspawnBlock(AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  46 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  51 */     return canLayAt((BlockView)world, pos.down());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  56 */     world.scheduleBlockTick(pos, this, getHatchTime(world.getRandom()));
/*     */   }
/*     */   
/*     */   private static int getHatchTime(Random random) {
/*  60 */     return random.nextBetweenExclusive(minHatchTime, maxHatchTime);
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
/*  74 */     if (!canPlaceAt(state, world, pos))
/*  75 */       return Blocks.AIR.getDefaultState(); 
/*  76 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  81 */     if (!canPlaceAt(state, (WorldView)world, pos)) {
/*  82 */       breakWithoutDrop((World)world, pos); return;
/*     */     } 
/*  84 */     hatch(world, pos, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  90 */     if (entity.getType().equals(EntityType.FALLING_BLOCK)) {
/*  91 */       breakWithoutDrop(world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean canLayAt(BlockView world, BlockPos pos) {
/*  96 */     FluidState fluidState = world.getFluidState(pos);
/*  97 */     FluidState fluidState2 = world.getFluidState(pos.up());
/*  98 */     return (fluidState.getFluid() == Fluids.WATER && fluidState2.getFluid() == Fluids.EMPTY);
/*     */   }
/*     */   
/*     */   private void hatch(ServerWorld world, BlockPos pos, Random random) {
/* 102 */     breakWithoutDrop((World)world, pos);
/* 103 */     world.playSound(null, pos, SoundEvents.BLOCK_FROGSPAWN_HATCH, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 104 */     spawnTadpoles(world, pos, random);
/*     */   }
/*     */   
/*     */   private void breakWithoutDrop(World world, BlockPos pos) {
/* 108 */     world.breakBlock(pos, false);
/*     */   }
/*     */   
/*     */   private void spawnTadpoles(ServerWorld world, BlockPos pos, Random random) {
/* 112 */     int i = random.nextBetweenExclusive(2, 6);
/*     */     
/* 114 */     for (int j = 1; j <= i; j++) {
/* 115 */       TadpoleEntity tadpoleEntity = (TadpoleEntity)EntityType.TADPOLE.create((World)world, SpawnReason.BREEDING);
/* 116 */       if (tadpoleEntity != null) {
/* 117 */         double d = pos.getX() + getSpawnOffset(random);
/* 118 */         double e = pos.getZ() + getSpawnOffset(random);
/* 119 */         int k = random.nextBetweenExclusive(1, 361);
/* 120 */         tadpoleEntity.refreshPositionAndAngles(d, pos.getY() - 0.5D, e, k, 0.0F);
/* 121 */         tadpoleEntity.setPersistent();
/* 122 */         world.spawnEntity((Entity)tadpoleEntity);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private double getSpawnOffset(Random random) {
/* 128 */     double d = 0.20000000298023224D;
/* 129 */     return MathHelper.clamp(random.nextDouble(), 0.20000000298023224D, 0.7999999970197678D);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public static void setHatchTimeRange(int min, int max) {
/* 134 */     minHatchTime = min;
/* 135 */     maxHatchTime = max;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public static void resetHatchTimeRange() {
/* 140 */     minHatchTime = 3600;
/* 141 */     maxHatchTime = 12000;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FrogspawnBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */