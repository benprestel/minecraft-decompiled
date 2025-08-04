/*     */ package net.minecraft.world;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnLocation;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.SpawnRestriction;
/*     */ import net.minecraft.entity.passive.TraderLlamaEntity;
/*     */ import net.minecraft.entity.passive.WanderingTraderEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.level.ServerWorldProperties;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ import net.minecraft.world.spawner.SpecialSpawner;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WanderingTraderManager
/*     */   implements SpecialSpawner
/*     */ {
/*     */   private static final int DEFAULT_SPAWN_TIMER = 1200;
/*     */   public static final int DEFAULT_SPAWN_DELAY = 24000;
/*     */   private static final int MIN_SPAWN_CHANCE = 25;
/*     */   private static final int MAX_SPAWN_CHANCE = 75;
/*     */   private static final int DEFAULT_SPAWN_CHANCE = 25;
/*     */   private static final int field_30635 = 10;
/*     */   
/*     */   public WanderingTraderManager(ServerWorldProperties properties) {
/*  37 */     this.random = Random.create(); this.properties = properties;
/*  38 */     this.spawnTimer = 1200;
/*  39 */     this.spawnDelay = properties.getWanderingTraderSpawnDelay();
/*  40 */     this.spawnChance = properties.getWanderingTraderSpawnChance();
/*  41 */     if (this.spawnDelay == 0 && this.spawnChance == 0) {
/*  42 */       this.spawnDelay = 24000;
/*  43 */       properties.setWanderingTraderSpawnDelay(this.spawnDelay);
/*  44 */       this.spawnChance = 25;
/*  45 */       properties.setWanderingTraderSpawnChance(this.spawnChance);
/*     */     } 
/*     */   }
/*     */   private static final int field_30636 = 10; private final Random random; private final ServerWorldProperties properties; private int spawnTimer; private int spawnDelay; private int spawnChance;
/*     */   
/*     */   public void spawn(ServerWorld world, boolean spawnMonsters, boolean spawnAnimals) {
/*  51 */     if (!world.getGameRules().getBoolean(GameRules.DO_TRADER_SPAWNING))
/*  52 */       return;  if (--this.spawnTimer > 0)
/*  53 */       return;  this.spawnTimer = 1200;
/*  54 */     this.spawnDelay -= 1200;
/*  55 */     this.properties.setWanderingTraderSpawnDelay(this.spawnDelay);
/*  56 */     if (this.spawnDelay > 0)
/*  57 */       return;  this.spawnDelay = 24000;
/*  58 */     if (!world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING))
/*  59 */       return;  int i = this.spawnChance;
/*  60 */     this.spawnChance = MathHelper.clamp(this.spawnChance + 25, 25, 75);
/*  61 */     this.properties.setWanderingTraderSpawnChance(this.spawnChance);
/*  62 */     if (this.random.nextInt(100) > i)
/*  63 */       return;  if (trySpawn(world)) {
/*  64 */       this.spawnChance = 25;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean trySpawn(ServerWorld world) {
/*  74 */     ServerPlayerEntity serverPlayerEntity = world.getRandomAlivePlayer();
/*  75 */     if (serverPlayerEntity == null)
/*  76 */       return true; 
/*  77 */     if (this.random.nextInt(10) != 0) {
/*  78 */       return false;
/*     */     }
/*  80 */     BlockPos blockPos = serverPlayerEntity.getBlockPos();
/*  81 */     int i = 48;
/*  82 */     PointOfInterestStorage pointOfInterestStorage = world.getPointOfInterestStorage();
/*     */     
/*  84 */     Optional<BlockPos> optional = pointOfInterestStorage.getPosition(poiType -> poiType.matchesKey(PointOfInterestTypes.MEETING), pos -> true, blockPos, 48, PointOfInterestStorage.OccupationStatus.ANY);
/*     */     
/*  86 */     BlockPos blockPos2 = optional.orElse(blockPos);
/*  87 */     BlockPos blockPos3 = getNearbySpawnPos((WorldView)world, blockPos2, 48);
/*  88 */     if (blockPos3 != null && doesNotSuffocateAt((BlockView)world, blockPos3)) {
/*  89 */       if (world.getBiome(blockPos3).isIn(BiomeTags.WITHOUT_WANDERING_TRADER_SPAWNS)) {
/*  90 */         return false;
/*     */       }
/*     */       
/*  93 */       WanderingTraderEntity wanderingTraderEntity = (WanderingTraderEntity)EntityType.WANDERING_TRADER.spawn(world, blockPos3, SpawnReason.EVENT);
/*  94 */       if (wanderingTraderEntity != null) {
/*  95 */         for (int j = 0; j < 2; j++) {
/*  96 */           spawnLlama(world, wanderingTraderEntity, 4);
/*     */         }
/*     */         
/*  99 */         this.properties.setWanderingTraderId(wanderingTraderEntity.getUuid());
/* 100 */         wanderingTraderEntity.setDespawnDelay(48000);
/* 101 */         wanderingTraderEntity.setWanderTarget(blockPos2);
/* 102 */         wanderingTraderEntity.setPositionTarget(blockPos2, 16);
/* 103 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 107 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void spawnLlama(ServerWorld world, WanderingTraderEntity wanderingTrader, int range) {
/* 112 */     BlockPos blockPos = getNearbySpawnPos((WorldView)world, wanderingTrader.getBlockPos(), range);
/* 113 */     if (blockPos == null)
/* 114 */       return;  TraderLlamaEntity traderLlamaEntity = (TraderLlamaEntity)EntityType.TRADER_LLAMA.spawn(world, blockPos, SpawnReason.EVENT);
/* 115 */     if (traderLlamaEntity == null)
/* 116 */       return;  traderLlamaEntity.attachLeash((Entity)wanderingTrader, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockPos getNearbySpawnPos(WorldView world, BlockPos pos, int range) {
/* 123 */     BlockPos blockPos = null;
/* 124 */     SpawnLocation spawnLocation = SpawnRestriction.getLocation(EntityType.WANDERING_TRADER);
/*     */     
/* 126 */     for (int i = 0; i < 10; i++) {
/* 127 */       int j = pos.getX() + this.random.nextInt(range * 2) - range;
/* 128 */       int k = pos.getZ() + this.random.nextInt(range * 2) - range;
/* 129 */       int l = world.getTopY(Heightmap.Type.WORLD_SURFACE, j, k);
/* 130 */       BlockPos blockPos2 = new BlockPos(j, l, k);
/* 131 */       if (spawnLocation.isSpawnPositionOk(world, blockPos2, EntityType.WANDERING_TRADER)) {
/* 132 */         blockPos = blockPos2;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 137 */     return blockPos;
/*     */   }
/*     */   
/*     */   private boolean doesNotSuffocateAt(BlockView world, BlockPos pos) {
/* 141 */     for (BlockPos blockPos : BlockPos.iterate(pos, pos.add(1, 2, 1))) {
/* 142 */       if (!world.getBlockState(blockPos).getCollisionShape(world, blockPos).isEmpty()) {
/* 143 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 147 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\WanderingTraderManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */