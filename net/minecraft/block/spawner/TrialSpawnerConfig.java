/*     */ package net.minecraft.block.spawner;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function9;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ 
/*     */ public final class TrialSpawnerConfig extends Record {
/*     */   private final int spawnRange;
/*     */   private final float totalMobs;
/*     */   private final float simultaneousMobs;
/*     */   private final float totalMobsAddedPerPlayer;
/*     */   private final float simultaneousMobsAddedPerPlayer;
/*     */   private final int ticksBetweenSpawn;
/*     */   private final Pool<MobSpawnerEntry> spawnPotentials;
/*     */   private final Pool<RegistryKey<LootTable>> lootTablesToEject;
/*     */   private final RegistryKey<LootTable> itemsToDropWhenOminous;
/*  30 */   public static final TrialSpawnerConfig DEFAULT = builder().build(); public static final Codec<TrialSpawnerConfig> CODEC; public static final Codec<RegistryEntry<TrialSpawnerConfig>> ENTRY_CODEC = (Codec<RegistryEntry<TrialSpawnerConfig>>)RegistryElementCodec.of(RegistryKeys.TRIAL_SPAWNER, CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(1, 128).optionalFieldOf("spawn_range", Integer.valueOf(DEFAULT.spawnRange)).forGetter(TrialSpawnerConfig::spawnRange), (App)Codec.floatRange(0.0F, Float.MAX_VALUE).optionalFieldOf("total_mobs", Float.valueOf(DEFAULT.totalMobs)).forGetter(TrialSpawnerConfig::totalMobs), (App)Codec.floatRange(0.0F, Float.MAX_VALUE).optionalFieldOf("simultaneous_mobs", Float.valueOf(DEFAULT.simultaneousMobs)).forGetter(TrialSpawnerConfig::simultaneousMobs), (App)Codec.floatRange(0.0F, Float.MAX_VALUE).optionalFieldOf("total_mobs_added_per_player", Float.valueOf(DEFAULT.totalMobsAddedPerPlayer)).forGetter(TrialSpawnerConfig::totalMobsAddedPerPlayer), (App)Codec.floatRange(0.0F, Float.MAX_VALUE).optionalFieldOf("simultaneous_mobs_added_per_player", Float.valueOf(DEFAULT.simultaneousMobsAddedPerPlayer)).forGetter(TrialSpawnerConfig::simultaneousMobsAddedPerPlayer), (App)Codec.intRange(0, 2147483647).optionalFieldOf("ticks_between_spawn", Integer.valueOf(DEFAULT.ticksBetweenSpawn)).forGetter(TrialSpawnerConfig::ticksBetweenSpawn), (App)MobSpawnerEntry.DATA_POOL_CODEC.optionalFieldOf("spawn_potentials", Pool.empty()).forGetter(TrialSpawnerConfig::spawnPotentials), (App)Pool.createCodec(LootTable.TABLE_KEY).optionalFieldOf("loot_tables_to_eject", DEFAULT.lootTablesToEject).forGetter(TrialSpawnerConfig::lootTablesToEject), (App)LootTable.TABLE_KEY.optionalFieldOf("items_to_drop_when_ominous", DEFAULT.itemsToDropWhenOminous).forGetter(TrialSpawnerConfig::itemsToDropWhenOminous)).apply((Applicative)instance, TrialSpawnerConfig::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTotalMobs(int additionalPlayers) {
/*  50 */     return (int)Math.floor((this.totalMobs + this.totalMobsAddedPerPlayer * additionalPlayers));
/*     */   }
/*     */   
/*     */   public int getSimultaneousMobs(int additionalPlayers) {
/*  54 */     return (int)Math.floor((this.simultaneousMobs + this.simultaneousMobsAddedPerPlayer * additionalPlayers));
/*     */   }
/*     */   
/*     */   public long getCooldownLength() {
/*  58 */     return 160L;
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  62 */     return new Builder();
/*     */   }
/*     */   
/*     */   public TrialSpawnerConfig withSpawnPotential(EntityType<?> entityType) {
/*  66 */     NbtCompound nbtCompound = new NbtCompound();
/*  67 */     nbtCompound.putString("id", Registries.ENTITY_TYPE.getId(entityType).toString());
/*  68 */     MobSpawnerEntry mobSpawnerEntry = new MobSpawnerEntry(nbtCompound, Optional.empty(), Optional.empty());
/*     */     
/*  70 */     return new TrialSpawnerConfig(this.spawnRange, this.totalMobs, this.simultaneousMobs, this.totalMobsAddedPerPlayer, this.simultaneousMobsAddedPerPlayer, this.ticksBetweenSpawn, Pool.of(mobSpawnerEntry), this.lootTablesToEject, this.itemsToDropWhenOminous);
/*     */   }
/*     */   public TrialSpawnerConfig(int i, float f, float g, float h, float j, int k, Pool<MobSpawnerEntry> pool, Pool<RegistryKey<LootTable>> pool2, RegistryKey<LootTable> registryKey) { this.spawnRange = i;
/*     */     this.totalMobs = f;
/*     */     this.simultaneousMobs = g;
/*     */     this.totalMobsAddedPerPlayer = h;
/*     */     this.simultaneousMobsAddedPerPlayer = j;
/*     */     this.ticksBetweenSpawn = k;
/*     */     this.spawnPotentials = pool;
/*     */     this.lootTablesToEject = pool2;
/*     */     this.itemsToDropWhenOminous = registryKey; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/TrialSpawnerConfig;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfig; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/TrialSpawnerConfig;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfig; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/TrialSpawnerConfig;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfig;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public int spawnRange() { return this.spawnRange; } public float totalMobs() { return this.totalMobs; } public float simultaneousMobs() { return this.simultaneousMobs; } public float totalMobsAddedPerPlayer() { return this.totalMobsAddedPerPlayer; } public float simultaneousMobsAddedPerPlayer() {
/*     */     return this.simultaneousMobsAddedPerPlayer;
/*     */   } public int ticksBetweenSpawn() {
/*     */     return this.ticksBetweenSpawn;
/*     */   } public Pool<MobSpawnerEntry> spawnPotentials() {
/*     */     return this.spawnPotentials;
/*     */   } public Pool<RegistryKey<LootTable>> lootTablesToEject() {
/*     */     return this.lootTablesToEject;
/*     */   } public RegistryKey<LootTable> itemsToDropWhenOminous() {
/*     */     return this.itemsToDropWhenOminous;
/*     */   } public static class Builder
/*     */   {
/*     */     private int spawnRange = 4; private float totalMobs = 6.0F; private float simultaneousMobs = 2.0F; private float totalMobsAddedPerPlayer = 2.0F; public Builder spawnRange(int spawnRange) {
/*  97 */       this.spawnRange = spawnRange;
/*  98 */       return this;
/*     */     }
/*     */     private float simultaneousMobsAddedPerPlayer = 1.0F; private int ticksBetweenSpawn = 40; private Pool<MobSpawnerEntry> spawnPotentials = Pool.empty(); private Pool<RegistryKey<LootTable>> lootTablesToEject = Pool.builder().add(LootTables.TRIAL_CHAMBER_CONSUMABLES_SPAWNER).add(LootTables.TRIAL_CHAMBER_KEY_SPAWNER).build(); private RegistryKey<LootTable> itemsToDropWhenOminous = LootTables.TRIAL_CHAMBER_ITEMS_TO_DROP_WHEN_OMINOUS_SPAWNER;
/*     */     public Builder totalMobs(float totalMobs) {
/* 102 */       this.totalMobs = totalMobs;
/* 103 */       return this;
/*     */     }
/*     */     
/*     */     public Builder simultaneousMobs(float simultaneousMobs) {
/* 107 */       this.simultaneousMobs = simultaneousMobs;
/* 108 */       return this;
/*     */     }
/*     */     
/*     */     public Builder totalMobsAddedPerPlayer(float totalMobsAddedPerPlayer) {
/* 112 */       this.totalMobsAddedPerPlayer = totalMobsAddedPerPlayer;
/* 113 */       return this;
/*     */     }
/*     */     
/*     */     public Builder simultaneousMobsAddedPerPlayer(float simultaneousMobsAddedPerPlayer) {
/* 117 */       this.simultaneousMobsAddedPerPlayer = simultaneousMobsAddedPerPlayer;
/* 118 */       return this;
/*     */     }
/*     */     
/*     */     public Builder ticksBetweenSpawn(int ticksBetweenSpawn) {
/* 122 */       this.ticksBetweenSpawn = ticksBetweenSpawn;
/* 123 */       return this;
/*     */     }
/*     */     
/*     */     public Builder spawnPotentials(Pool<MobSpawnerEntry> spawnPotentials) {
/* 127 */       this.spawnPotentials = spawnPotentials;
/* 128 */       return this;
/*     */     }
/*     */     
/*     */     public Builder lootTablesToEject(Pool<RegistryKey<LootTable>> lootTablesToEject) {
/* 132 */       this.lootTablesToEject = lootTablesToEject;
/* 133 */       return this;
/*     */     }
/*     */     
/*     */     public Builder itemsToDropWhenOminous(RegistryKey<LootTable> itemsToDropWhenOminous) {
/* 137 */       this.itemsToDropWhenOminous = itemsToDropWhenOminous;
/* 138 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public TrialSpawnerConfig build() {
/* 143 */       return new TrialSpawnerConfig(this.spawnRange, this.totalMobs, this.simultaneousMobs, this.totalMobsAddedPerPlayer, this.simultaneousMobsAddedPerPlayer, this.ticksBetweenSpawn, this.spawnPotentials, this.lootTablesToEject, this.itemsToDropWhenOminous);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */