/*     */ package net.minecraft.block.spawner;
/*     */ 
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.RegistryKey;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   private int spawnRange = 4;
/*     */   private float totalMobs = 6.0F;
/*     */   private float simultaneousMobs = 2.0F;
/*     */   private float totalMobsAddedPerPlayer = 2.0F;
/*     */   private float simultaneousMobsAddedPerPlayer = 1.0F;
/*     */   private int ticksBetweenSpawn = 40;
/*     */   private Pool<MobSpawnerEntry> spawnPotentials = Pool.empty();
/*     */   private Pool<RegistryKey<LootTable>> lootTablesToEject = Pool.builder().add(LootTables.TRIAL_CHAMBER_CONSUMABLES_SPAWNER).add(LootTables.TRIAL_CHAMBER_KEY_SPAWNER).build();
/*     */   private RegistryKey<LootTable> itemsToDropWhenOminous = LootTables.TRIAL_CHAMBER_ITEMS_TO_DROP_WHEN_OMINOUS_SPAWNER;
/*     */   
/*     */   public Builder spawnRange(int spawnRange) {
/*  97 */     this.spawnRange = spawnRange;
/*  98 */     return this;
/*     */   }
/*     */   
/*     */   public Builder totalMobs(float totalMobs) {
/* 102 */     this.totalMobs = totalMobs;
/* 103 */     return this;
/*     */   }
/*     */   
/*     */   public Builder simultaneousMobs(float simultaneousMobs) {
/* 107 */     this.simultaneousMobs = simultaneousMobs;
/* 108 */     return this;
/*     */   }
/*     */   
/*     */   public Builder totalMobsAddedPerPlayer(float totalMobsAddedPerPlayer) {
/* 112 */     this.totalMobsAddedPerPlayer = totalMobsAddedPerPlayer;
/* 113 */     return this;
/*     */   }
/*     */   
/*     */   public Builder simultaneousMobsAddedPerPlayer(float simultaneousMobsAddedPerPlayer) {
/* 117 */     this.simultaneousMobsAddedPerPlayer = simultaneousMobsAddedPerPlayer;
/* 118 */     return this;
/*     */   }
/*     */   
/*     */   public Builder ticksBetweenSpawn(int ticksBetweenSpawn) {
/* 122 */     this.ticksBetweenSpawn = ticksBetweenSpawn;
/* 123 */     return this;
/*     */   }
/*     */   
/*     */   public Builder spawnPotentials(Pool<MobSpawnerEntry> spawnPotentials) {
/* 127 */     this.spawnPotentials = spawnPotentials;
/* 128 */     return this;
/*     */   }
/*     */   
/*     */   public Builder lootTablesToEject(Pool<RegistryKey<LootTable>> lootTablesToEject) {
/* 132 */     this.lootTablesToEject = lootTablesToEject;
/* 133 */     return this;
/*     */   }
/*     */   
/*     */   public Builder itemsToDropWhenOminous(RegistryKey<LootTable> itemsToDropWhenOminous) {
/* 137 */     this.itemsToDropWhenOminous = itemsToDropWhenOminous;
/* 138 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public TrialSpawnerConfig build() {
/* 143 */     return new TrialSpawnerConfig(this.spawnRange, this.totalMobs, this.simultaneousMobs, this.totalMobsAddedPerPlayer, this.simultaneousMobsAddedPerPlayer, this.ticksBetweenSpawn, this.spawnPotentials, this.lootTablesToEject, this.itemsToDropWhenOminous);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerConfig$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */