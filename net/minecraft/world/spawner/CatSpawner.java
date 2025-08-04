/*    */ package net.minecraft.world.spawner;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.SpawnRestriction;
/*    */ import net.minecraft.entity.passive.CatEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.StructureTags;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.poi.PointOfInterestStorage;
/*    */ import net.minecraft.world.poi.PointOfInterestTypes;
/*    */ 
/*    */ public class CatSpawner
/*    */   implements SpecialSpawner
/*    */ {
/*    */   private static final int SPAWN_INTERVAL = 1200;
/*    */   private int cooldown;
/*    */   
/*    */   public void spawn(ServerWorld world, boolean spawnMonsters, boolean spawnAnimals) {
/* 30 */     if (!spawnAnimals || !world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING))
/* 31 */       return;  this.cooldown--;
/* 32 */     if (this.cooldown > 0)
/* 33 */       return;  this.cooldown = 1200;
/* 34 */     ServerPlayerEntity serverPlayerEntity = world.getRandomAlivePlayer();
/* 35 */     if (serverPlayerEntity == null)
/* 36 */       return;  Random random = world.random;
/* 37 */     int i = (8 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
/* 38 */     int j = (8 + random.nextInt(24)) * (random.nextBoolean() ? -1 : 1);
/* 39 */     BlockPos blockPos = serverPlayerEntity.getBlockPos().add(i, 0, j);
/* 40 */     int k = 10;
/* 41 */     if (!world.isRegionLoaded(blockPos.getX() - 10, blockPos.getZ() - 10, blockPos.getX() + 10, blockPos.getZ() + 10))
/* 42 */       return;  if (SpawnRestriction.isSpawnPosAllowed(EntityType.CAT, (WorldView)world, blockPos)) {
/* 43 */       if (world.isNearOccupiedPointOfInterest(blockPos, 2)) {
/* 44 */         spawnInHouse(world, blockPos);
/* 45 */       } else if (world.getStructureAccessor().getStructureContaining(blockPos, StructureTags.CATS_SPAWN_IN).hasChildren()) {
/* 46 */         spawnInStructure(world, blockPos);
/*    */       } 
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
/*    */   private void spawnInHouse(ServerWorld world, BlockPos pos) {
/* 61 */     int i = 48;
/*    */     
/* 63 */     if (world.getPointOfInterestStorage().count(entry -> entry.matchesKey(PointOfInterestTypes.HOME), pos, 48, PointOfInterestStorage.OccupationStatus.IS_OCCUPIED) > 4L) {
/*    */       
/* 65 */       List<CatEntity> list = world.getNonSpectatingEntities(CatEntity.class, (new Box(pos)).expand(48.0D, 8.0D, 48.0D));
/* 66 */       if (list.size() < 5) {
/* 67 */         spawn(pos, world, false);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void spawnInStructure(ServerWorld world, BlockPos pos) {
/* 78 */     int i = 16;
/* 79 */     List<CatEntity> list = world.getNonSpectatingEntities(CatEntity.class, (new Box(pos)).expand(16.0D, 8.0D, 16.0D));
/* 80 */     if (list.isEmpty()) {
/* 81 */       spawn(pos, world, true);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void spawn(BlockPos pos, ServerWorld world, boolean persistent) {
/* 89 */     CatEntity catEntity = (CatEntity)EntityType.CAT.create((World)world, SpawnReason.NATURAL);
/* 90 */     if (catEntity == null)
/* 91 */       return;  catEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(pos), SpawnReason.NATURAL, null);
/* 92 */     if (persistent) {
/* 93 */       catEntity.setPersistent();
/*    */     }
/*    */     
/* 96 */     catEntity.refreshPositionAndAngles(pos, 0.0F, 0.0F);
/* 97 */     world.spawnEntityAndPassengers((Entity)catEntity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\spawner\CatSpawner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */