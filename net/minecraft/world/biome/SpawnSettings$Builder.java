/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*  69 */   private final Map<SpawnGroup, Pool.Builder<SpawnSettings.SpawnEntry>> spawners = Util.mapEnum(SpawnGroup.class, group -> Pool.builder()); private final Map<EntityType<?>, SpawnSettings.SpawnDensity> spawnCosts = Maps.newLinkedHashMap(); private float creatureSpawnProbability = 0.1F;
/*     */ 
/*     */ 
/*     */   
/*     */   public Builder spawn(SpawnGroup spawnGroup, int weight, SpawnSettings.SpawnEntry entry) {
/*  74 */     ((Pool.Builder)this.spawners.get(spawnGroup)).add(entry, weight);
/*  75 */     return this;
/*     */   }
/*     */   
/*     */   public Builder spawnCost(EntityType<?> entityType, double mass, double gravityLimit) {
/*  79 */     this.spawnCosts.put(entityType, new SpawnSettings.SpawnDensity(gravityLimit, mass));
/*  80 */     return this;
/*     */   }
/*     */   
/*     */   public Builder creatureSpawnProbability(float probability) {
/*  84 */     this.creatureSpawnProbability = probability;
/*  85 */     return this;
/*     */   }
/*     */   
/*     */   public SpawnSettings build() {
/*  89 */     return new SpawnSettings(this.creatureSpawnProbability, (Map<SpawnGroup, Pool<SpawnSettings.SpawnEntry>>)this.spawners
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  94 */         .entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, spawner -> ((Pool.Builder)spawner.getValue()).build())), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 138 */         (Map<EntityType<?>, SpawnSettings.SpawnDensity>)ImmutableMap.copyOf(this.spawnCosts));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\SpawnSettings$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */