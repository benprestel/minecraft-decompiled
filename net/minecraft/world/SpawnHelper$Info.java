/*     */ package net.minecraft.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.GravityField;
/*     */ import net.minecraft.world.biome.SpawnSettings;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ public class Info
/*     */ {
/*     */   private final int spawningChunkCount;
/*     */   private final Object2IntOpenHashMap<SpawnGroup> groupToCount;
/*     */   private final GravityField densityField;
/*     */   private final Object2IntMap<SpawnGroup> groupToCountView;
/*     */   private final SpawnDensityCapper densityCapper;
/*     */   @Nullable
/*     */   private BlockPos cachedPos;
/*     */   @Nullable
/*     */   private EntityType<?> cachedEntityType;
/*     */   private double cachedDensityMass;
/*     */   
/*     */   Info(int spawningChunkCount, Object2IntOpenHashMap<SpawnGroup> groupToCount, GravityField densityField, SpawnDensityCapper densityCapper) {
/* 434 */     this.spawningChunkCount = spawningChunkCount;
/* 435 */     this.groupToCount = groupToCount;
/* 436 */     this.densityField = densityField;
/* 437 */     this.densityCapper = densityCapper;
/* 438 */     this.groupToCountView = Object2IntMaps.unmodifiable((Object2IntMap)groupToCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean test(EntityType<?> type, BlockPos pos, Chunk chunk) {
/* 445 */     this.cachedPos = pos;
/* 446 */     this.cachedEntityType = type;
/* 447 */     SpawnSettings.SpawnDensity spawnDensity = SpawnHelper.getBiomeDirectly(pos, chunk).getSpawnSettings().getSpawnDensity(type);
/* 448 */     if (spawnDensity == null) {
/* 449 */       this.cachedDensityMass = 0.0D;
/* 450 */       return true;
/*     */     } 
/* 452 */     double d = spawnDensity.mass();
/* 453 */     this.cachedDensityMass = d;
/* 454 */     double e = this.densityField.calculate(pos, d);
/* 455 */     return (e <= spawnDensity.gravityLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void run(MobEntity entity, Chunk chunk) {
/*     */     double d;
/* 463 */     EntityType<?> entityType = entity.getType();
/* 464 */     BlockPos blockPos = entity.getBlockPos();
/*     */     
/* 466 */     if (blockPos.equals(this.cachedPos) && entityType == this.cachedEntityType) {
/* 467 */       d = this.cachedDensityMass;
/*     */     } else {
/* 469 */       SpawnSettings.SpawnDensity spawnDensity = SpawnHelper.getBiomeDirectly(blockPos, chunk).getSpawnSettings().getSpawnDensity(entityType);
/* 470 */       if (spawnDensity != null) {
/* 471 */         d = spawnDensity.mass();
/*     */       } else {
/* 473 */         d = 0.0D;
/*     */       } 
/*     */     } 
/*     */     
/* 477 */     this.densityField.addPoint(blockPos, d);
/* 478 */     SpawnGroup spawnGroup = entityType.getSpawnGroup();
/* 479 */     this.groupToCount.addTo(spawnGroup, 1);
/* 480 */     this.densityCapper.increaseDensity(new ChunkPos(blockPos), spawnGroup);
/*     */   }
/*     */   
/*     */   public int getSpawningChunkCount() {
/* 484 */     return this.spawningChunkCount;
/*     */   }
/*     */   
/*     */   public Object2IntMap<SpawnGroup> getGroupToCount() {
/* 488 */     return this.groupToCountView;
/*     */   }
/*     */   
/*     */   boolean isBelowCap(SpawnGroup group) {
/* 492 */     int i = group.getCapacity() * this.spawningChunkCount / SpawnHelper.CHUNK_AREA;
/* 493 */     return (this.groupToCount.getInt(group) < i);
/*     */   }
/*     */   
/*     */   boolean canSpawn(SpawnGroup group, ChunkPos chunkPos) {
/* 497 */     if (!this.densityCapper.canSpawn(group, chunkPos)) return false; 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SpawnHelper$Info.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */