/*    */ package net.minecraft.entity.passive;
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
/*    */ public abstract class WaterAnimalEntity extends PassiveEntity {
/*    */   protected WaterAnimalEntity(EntityType<? extends WaterAnimalEntity> entityType, World world) {
/* 17 */     super((EntityType)entityType, world);
/* 18 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSpawn(WorldView world) {
/* 23 */     return world.doesNotIntersectEntities((Entity)this);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMinAmbientSoundDelay() {
/* 28 */     return 120;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getExperienceToDrop(ServerWorld world) {
/* 33 */     return 1 + this.random.nextInt(3);
/*    */   }
/*    */   
/*    */   protected void tickBreathing(int air) {
/* 37 */     if (isAlive() && !isTouchingWater()) {
/* 38 */       setAir(air - 1);
/* 39 */       if (getAir() == -20) {
/* 40 */         setAir(0);
/* 41 */         serverDamage(getDamageSources().drown(), 2.0F);
/*    */       } 
/*    */     } else {
/* 44 */       setAir(300);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void baseTick() {
/* 50 */     int i = getAir();
/* 51 */     super.baseTick();
/* 52 */     tickBreathing(i);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPushedByFluids() {
/* 57 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBeLeashed() {
/* 62 */     return false;
/*    */   }
/*    */   
/*    */   public static boolean canSpawn(EntityType<? extends WaterAnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 66 */     int i = world.getSeaLevel();
/* 67 */     int j = i - 13;
/* 68 */     return (pos.getY() >= j && pos.getY() <= i && world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world.getBlockState(pos.up()).isOf(Blocks.WATER));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WaterAnimalEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */