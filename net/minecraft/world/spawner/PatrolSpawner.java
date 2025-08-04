/*    */ package net.minecraft.world.spawner;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.mob.PatrolEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BiomeTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.SpawnHelper;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class PatrolSpawner
/*    */   implements SpecialSpawner
/*    */ {
/*    */   private int cooldown;
/*    */   
/*    */   public void spawn(ServerWorld world, boolean spawnMonsters, boolean spawnAnimals) {
/* 29 */     if (!spawnMonsters)
/* 30 */       return;  if (!world.getGameRules().getBoolean(GameRules.DO_PATROL_SPAWNING))
/* 31 */       return;  Random random = world.random;
/* 32 */     this.cooldown--;
/* 33 */     if (this.cooldown > 0)
/* 34 */       return;  this.cooldown += 12000 + random.nextInt(1200);
/* 35 */     long l = world.getTimeOfDay() / 24000L;
/* 36 */     if (l < 5L || !world.isDay())
/* 37 */       return;  if (random.nextInt(5) != 0)
/* 38 */       return;  int i = world.getPlayers().size();
/* 39 */     if (i < 1)
/* 40 */       return;  PlayerEntity playerEntity = world.getPlayers().get(random.nextInt(i));
/* 41 */     if (playerEntity.isSpectator())
/* 42 */       return;  if (world.isNearOccupiedPointOfInterest(playerEntity.getBlockPos(), 2))
/* 43 */       return;  int j = (24 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
/* 44 */     int k = (24 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
/* 45 */     BlockPos.Mutable mutable = playerEntity.getBlockPos().mutableCopy().move(j, 0, k);
/* 46 */     int m = 10;
/* 47 */     if (!world.isRegionLoaded(mutable.getX() - 10, mutable.getZ() - 10, mutable.getX() + 10, mutable.getZ() + 10))
/* 48 */       return;  RegistryEntry<Biome> registryEntry = world.getBiome((BlockPos)mutable);
/* 49 */     if (registryEntry.isIn(BiomeTags.WITHOUT_PATROL_SPAWNS))
/* 50 */       return;  int n = (int)Math.ceil(world.getLocalDifficulty((BlockPos)mutable).getLocalDifficulty()) + 1;
/*    */     
/* 52 */     for (int o = 0; o < n; o++) {
/* 53 */       mutable.setY(world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (BlockPos)mutable).getY());
/* 54 */       if (o == 0) {
/* 55 */         if (!spawnPillager(world, (BlockPos)mutable, random, true)) {
/*    */           break;
/*    */         }
/*    */       } else {
/* 59 */         spawnPillager(world, (BlockPos)mutable, random, false);
/*    */       } 
/*    */       
/* 62 */       mutable.setX(mutable.getX() + random.nextInt(5) - random.nextInt(5));
/* 63 */       mutable.setZ(mutable.getZ() + random.nextInt(5) - random.nextInt(5));
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean spawnPillager(ServerWorld world, BlockPos pos, Random random, boolean captain) {
/* 81 */     BlockState blockState = world.getBlockState(pos);
/* 82 */     if (!SpawnHelper.isClearForSpawn((BlockView)world, pos, blockState, blockState.getFluidState(), EntityType.PILLAGER))
/* 83 */       return false; 
/* 84 */     if (!PatrolEntity.canSpawn(EntityType.PILLAGER, (WorldAccess)world, SpawnReason.PATROL, pos, random)) {
/* 85 */       return false;
/*    */     }
/* 87 */     PatrolEntity patrolEntity = (PatrolEntity)EntityType.PILLAGER.create((World)world, SpawnReason.PATROL);
/* 88 */     if (patrolEntity != null) {
/* 89 */       if (captain) {
/* 90 */         patrolEntity.setPatrolLeader(true);
/* 91 */         patrolEntity.setRandomPatrolTarget();
/*    */       } 
/*    */       
/* 94 */       patrolEntity.setPosition(pos.getX(), pos.getY(), pos.getZ());
/* 95 */       patrolEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(pos), SpawnReason.PATROL, null);
/* 96 */       world.spawnEntityAndPassengers((Entity)patrolEntity);
/* 97 */       return true;
/*    */     } 
/* 99 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\spawner\PatrolSpawner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */