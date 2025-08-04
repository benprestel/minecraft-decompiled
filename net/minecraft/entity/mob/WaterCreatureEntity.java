/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public abstract class WaterCreatureEntity
/*    */   extends PathAwareEntity {
/*    */   protected WaterCreatureEntity(EntityType<? extends WaterCreatureEntity> entityType, World world) {
/* 19 */     super((EntityType)entityType, world);
/* 20 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*    */   }
/*    */   public static final int MIN_AMBIENT_SOUND_DELAY = 120;
/*    */   
/*    */   public boolean canSpawn(WorldView world) {
/* 25 */     return world.doesNotIntersectEntities((Entity)this);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMinAmbientSoundDelay() {
/* 30 */     return 120;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getExperienceToDrop(ServerWorld world) {
/* 35 */     return 1 + this.random.nextInt(3);
/*    */   }
/*    */   
/*    */   protected void tickWaterBreathingAir(ServerWorld world, int air) {
/* 39 */     if (isAlive() && !isTouchingWater()) {
/* 40 */       setAir(air - 1);
/* 41 */       if (getAir() == -20) {
/* 42 */         setAir(0);
/* 43 */         damage(world, getDamageSources().drown(), 2.0F);
/*    */       } 
/*    */     } else {
/* 46 */       setAir(300);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void baseTick() {
/* 52 */     int i = getAir();
/* 53 */     super.baseTick();
/* 54 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 55 */       tickWaterBreathingAir(serverWorld, i); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPushedByFluids() {
/* 61 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBeLeashed() {
/* 66 */     return false;
/*    */   }
/*    */   
/*    */   public static boolean canSpawn(EntityType<? extends WaterCreatureEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 70 */     int i = world.getSeaLevel();
/* 71 */     int j = i - 13;
/* 72 */     return (pos.getY() >= j && pos.getY() <= i && world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world.getBlockState(pos.up()).isOf(Blocks.WATER));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\WaterCreatureEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */