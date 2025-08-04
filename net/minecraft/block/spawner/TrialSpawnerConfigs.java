/*     */ package net.minecraft.block.spawner;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentTable;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TrialSpawnerConfigs
/*     */ {
/*     */   private static final ConfigKeyPair BREEZE = ConfigKeyPair.of("trial_chamber/breeze");
/*     */   private static final ConfigKeyPair MELEE_HUSK = ConfigKeyPair.of("trial_chamber/melee/husk");
/*     */   private static final ConfigKeyPair MELEE_SPIDER = ConfigKeyPair.of("trial_chamber/melee/spider");
/*     */   private static final ConfigKeyPair MELEE_ZOMBIE = ConfigKeyPair.of("trial_chamber/melee/zombie");
/*     */   private static final ConfigKeyPair RANGED_POISON_SKELETON = ConfigKeyPair.of("trial_chamber/ranged/poison_skeleton");
/*     */   private static final ConfigKeyPair RANGED_SKELETON = ConfigKeyPair.of("trial_chamber/ranged/skeleton");
/*     */   private static final ConfigKeyPair RANGED_STRAY = ConfigKeyPair.of("trial_chamber/ranged/stray");
/*     */   private static final ConfigKeyPair SLOW_RANGED_POISON_SKELETON = ConfigKeyPair.of("trial_chamber/slow_ranged/poison_skeleton");
/*     */   private static final ConfigKeyPair SLOW_RANGED_SKELETON = ConfigKeyPair.of("trial_chamber/slow_ranged/skeleton");
/*     */   private static final ConfigKeyPair SLOW_RANGED_STRAY = ConfigKeyPair.of("trial_chamber/slow_ranged/stray");
/*     */   private static final ConfigKeyPair SMALL_MELEE_BABY_ZOMBIE = ConfigKeyPair.of("trial_chamber/small_melee/baby_zombie");
/*     */   private static final ConfigKeyPair SMALL_MELEE_CAVE_SPIDER = ConfigKeyPair.of("trial_chamber/small_melee/cave_spider");
/*     */   private static final ConfigKeyPair SMALL_MELEE_SILVERFISH = ConfigKeyPair.of("trial_chamber/small_melee/silverfish");
/*     */   private static final ConfigKeyPair SMALL_MELEE_SLIME = ConfigKeyPair.of("trial_chamber/small_melee/slime");
/*     */   
/*     */   public static void bootstrap(Registerable<TrialSpawnerConfig> registry) {
/*  38 */     register(registry, BREEZE, 
/*     */ 
/*     */         
/*  41 */         TrialSpawnerConfig.builder()
/*  42 */         .simultaneousMobs(1.0F)
/*  43 */         .simultaneousMobsAddedPerPlayer(0.5F)
/*  44 */         .ticksBetweenSpawn(20)
/*  45 */         .totalMobs(2.0F)
/*  46 */         .totalMobsAddedPerPlayer(1.0F)
/*  47 */         .spawnPotentials(Pool.of(createEntry(EntityType.BREEZE)))
/*  48 */         .build(), 
/*  49 */         TrialSpawnerConfig.builder()
/*  50 */         .simultaneousMobsAddedPerPlayer(0.5F)
/*  51 */         .ticksBetweenSpawn(20)
/*  52 */         .totalMobs(4.0F)
/*  53 */         .totalMobsAddedPerPlayer(1.0F)
/*  54 */         .spawnPotentials(Pool.of(createEntry(EntityType.BREEZE)))
/*  55 */         .lootTablesToEject(
/*  56 */           Pool.builder()
/*  57 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/*  58 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/*  59 */           .build())
/*     */         
/*  61 */         .build());
/*     */     
/*  63 */     register(registry, MELEE_HUSK, 
/*     */ 
/*     */         
/*  66 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.HUSK))).build(), 
/*  67 */         genericBuilder()
/*  68 */         .spawnPotentials(Pool.of(createEntry(EntityType.HUSK, LootTables.TRIAL_CHAMBER_MELEE_EQUIPMENT)))
/*  69 */         .lootTablesToEject(
/*  70 */           Pool.builder()
/*  71 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/*  72 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/*  73 */           .build())
/*     */         
/*  75 */         .build());
/*     */     
/*  77 */     register(registry, MELEE_SPIDER, 
/*     */ 
/*     */         
/*  80 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.SPIDER))).build(), 
/*  81 */         ominousMeleeBuilder()
/*  82 */         .spawnPotentials(Pool.of(createEntry(EntityType.SPIDER)))
/*  83 */         .lootTablesToEject(
/*  84 */           Pool.builder()
/*  85 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/*  86 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/*  87 */           .build())
/*     */         
/*  89 */         .build());
/*     */     
/*  91 */     register(registry, MELEE_ZOMBIE, 
/*     */ 
/*     */         
/*  94 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.ZOMBIE))).build(), 
/*  95 */         genericBuilder()
/*  96 */         .lootTablesToEject(
/*  97 */           Pool.builder()
/*  98 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/*  99 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 100 */           .build())
/*     */         
/* 102 */         .spawnPotentials(Pool.of(createEntry(EntityType.ZOMBIE, LootTables.TRIAL_CHAMBER_MELEE_EQUIPMENT)))
/* 103 */         .build());
/*     */     
/* 105 */     register(registry, RANGED_POISON_SKELETON, 
/*     */ 
/*     */         
/* 108 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.BOGGED))).build(), 
/* 109 */         genericBuilder()
/* 110 */         .lootTablesToEject(
/* 111 */           Pool.builder()
/* 112 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 113 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 114 */           .build())
/*     */         
/* 116 */         .spawnPotentials(Pool.of(createEntry(EntityType.BOGGED, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 117 */         .build());
/*     */     
/* 119 */     register(registry, RANGED_SKELETON, 
/*     */ 
/*     */         
/* 122 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.SKELETON))).build(), 
/* 123 */         genericBuilder()
/* 124 */         .lootTablesToEject(
/* 125 */           Pool.builder()
/* 126 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 127 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 128 */           .build())
/*     */         
/* 130 */         .spawnPotentials(Pool.of(createEntry(EntityType.SKELETON, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 131 */         .build());
/*     */     
/* 133 */     register(registry, RANGED_STRAY, 
/*     */ 
/*     */         
/* 136 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.STRAY))).build(), 
/* 137 */         genericBuilder()
/* 138 */         .lootTablesToEject(
/* 139 */           Pool.builder()
/* 140 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 141 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 142 */           .build())
/*     */         
/* 144 */         .spawnPotentials(Pool.of(createEntry(EntityType.STRAY, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 145 */         .build());
/*     */     
/* 147 */     register(registry, SLOW_RANGED_POISON_SKELETON, 
/*     */ 
/*     */         
/* 150 */         slowRangedBuilder().spawnPotentials(Pool.of(createEntry(EntityType.BOGGED))).build(), 
/* 151 */         slowRangedBuilder()
/* 152 */         .lootTablesToEject(
/* 153 */           Pool.builder()
/* 154 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 155 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 156 */           .build())
/*     */         
/* 158 */         .spawnPotentials(Pool.of(createEntry(EntityType.BOGGED, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 159 */         .build());
/*     */     
/* 161 */     register(registry, SLOW_RANGED_SKELETON, 
/*     */ 
/*     */         
/* 164 */         slowRangedBuilder().spawnPotentials(Pool.of(createEntry(EntityType.SKELETON))).build(), 
/* 165 */         slowRangedBuilder()
/* 166 */         .lootTablesToEject(
/* 167 */           Pool.builder()
/* 168 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 169 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 170 */           .build())
/*     */         
/* 172 */         .spawnPotentials(Pool.of(createEntry(EntityType.SKELETON, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 173 */         .build());
/*     */     
/* 175 */     register(registry, SLOW_RANGED_STRAY, 
/*     */ 
/*     */         
/* 178 */         slowRangedBuilder().spawnPotentials(Pool.of(createEntry(EntityType.STRAY))).build(), 
/* 179 */         slowRangedBuilder()
/* 180 */         .lootTablesToEject(
/* 181 */           Pool.builder()
/* 182 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 183 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 184 */           .build())
/*     */         
/* 186 */         .spawnPotentials(Pool.of(createEntry(EntityType.STRAY, LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT)))
/* 187 */         .build());
/*     */     
/* 189 */     register(registry, SMALL_MELEE_BABY_ZOMBIE, 
/*     */ 
/*     */         
/* 192 */         TrialSpawnerConfig.builder()
/* 193 */         .simultaneousMobsAddedPerPlayer(0.5F)
/* 194 */         .ticksBetweenSpawn(20)
/* 195 */         .spawnPotentials(Pool.of(createEntry(EntityType.ZOMBIE, nbt -> nbt.putBoolean("IsBaby", true), null)))
/* 196 */         .build(), 
/* 197 */         TrialSpawnerConfig.builder()
/* 198 */         .simultaneousMobsAddedPerPlayer(0.5F)
/* 199 */         .ticksBetweenSpawn(20)
/* 200 */         .lootTablesToEject(
/* 201 */           Pool.builder()
/* 202 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 203 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 204 */           .build())
/*     */         
/* 206 */         .spawnPotentials(Pool.of(createEntry(EntityType.ZOMBIE, nbt -> nbt.putBoolean("IsBaby", true), LootTables.TRIAL_CHAMBER_MELEE_EQUIPMENT)))
/* 207 */         .build());
/*     */     
/* 209 */     register(registry, SMALL_MELEE_CAVE_SPIDER, 
/*     */ 
/*     */         
/* 212 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.CAVE_SPIDER))).build(), 
/* 213 */         ominousMeleeBuilder()
/* 214 */         .lootTablesToEject(
/* 215 */           Pool.builder()
/* 216 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 217 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 218 */           .build())
/*     */         
/* 220 */         .spawnPotentials(Pool.of(createEntry(EntityType.CAVE_SPIDER)))
/* 221 */         .build());
/*     */     
/* 223 */     register(registry, SMALL_MELEE_SILVERFISH, 
/*     */ 
/*     */         
/* 226 */         genericBuilder().spawnPotentials(Pool.of(createEntry(EntityType.SILVERFISH))).build(), 
/* 227 */         ominousMeleeBuilder()
/* 228 */         .lootTablesToEject(
/* 229 */           Pool.builder()
/* 230 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 231 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 232 */           .build())
/*     */         
/* 234 */         .spawnPotentials(Pool.of(createEntry(EntityType.SILVERFISH)))
/* 235 */         .build());
/*     */     
/* 237 */     register(registry, SMALL_MELEE_SLIME, 
/*     */ 
/*     */         
/* 240 */         genericBuilder()
/* 241 */         .spawnPotentials(
/* 242 */           Pool.builder()
/* 243 */           .add(createEntry(EntityType.SLIME, nbt -> nbt.putByte("Size", (byte)1)), 3)
/* 244 */           .add(createEntry(EntityType.SLIME, nbt -> nbt.putByte("Size", (byte)2)), 1)
/* 245 */           .build())
/*     */         
/* 247 */         .build(), 
/* 248 */         ominousMeleeBuilder()
/* 249 */         .lootTablesToEject(
/* 250 */           Pool.builder()
/* 251 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 3)
/* 252 */           .add(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 7)
/* 253 */           .build())
/*     */         
/* 255 */         .spawnPotentials(
/* 256 */           Pool.builder()
/* 257 */           .add(createEntry(EntityType.SLIME, nbt -> nbt.putByte("Size", (byte)1)), 3)
/* 258 */           .add(createEntry(EntityType.SLIME, nbt -> nbt.putByte("Size", (byte)2)), 1)
/* 259 */           .build())
/*     */         
/* 261 */         .build());
/*     */   }
/*     */ 
/*     */   
/*     */   private static <T extends net.minecraft.entity.Entity> MobSpawnerEntry createEntry(EntityType<T> entityType) {
/* 266 */     return createEntry(entityType, nbt -> {  }null);
/*     */   }
/*     */   
/*     */   private static <T extends net.minecraft.entity.Entity> MobSpawnerEntry createEntry(EntityType<T> entityType, Consumer<NbtCompound> nbtConsumer) {
/* 270 */     return createEntry(entityType, nbtConsumer, null);
/*     */   }
/*     */   
/*     */   private static <T extends net.minecraft.entity.Entity> MobSpawnerEntry createEntry(EntityType<T> entityType, RegistryKey<LootTable> equipmentTable) {
/* 274 */     return createEntry(entityType, nbt -> {  }equipmentTable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends net.minecraft.entity.Entity> MobSpawnerEntry createEntry(EntityType<T> entityType, Consumer<NbtCompound> nbtConsumer, @Nullable RegistryKey<LootTable> equipmentTable) {
/* 280 */     NbtCompound nbtCompound = new NbtCompound();
/* 281 */     nbtCompound.putString("id", Registries.ENTITY_TYPE.getId(entityType).toString());
/* 282 */     nbtConsumer.accept(nbtCompound);
/* 283 */     Optional<EquipmentTable> optional = Optional.<RegistryKey<LootTable>>ofNullable(equipmentTable).map(lootTable -> new EquipmentTable(lootTable, 0.0F));
/* 284 */     return new MobSpawnerEntry(nbtCompound, Optional.empty(), optional);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void register(Registerable<TrialSpawnerConfig> registry, ConfigKeyPair configPair, TrialSpawnerConfig normalConfig, TrialSpawnerConfig ominousConfig) {
/* 290 */     registry.register(configPair.normal, normalConfig);
/* 291 */     registry.register(configPair.ominous, ominousConfig);
/*     */   }
/*     */   
/*     */   static RegistryKey<TrialSpawnerConfig> keyOf(String id) {
/* 295 */     return RegistryKey.of(RegistryKeys.TRIAL_SPAWNER, Identifier.ofVanilla(id));
/*     */   }
/*     */   
/*     */   private static TrialSpawnerConfig.Builder ominousMeleeBuilder() {
/* 299 */     return TrialSpawnerConfig.builder().simultaneousMobs(4.0F).simultaneousMobsAddedPerPlayer(0.5F).ticksBetweenSpawn(20).totalMobs(12.0F);
/*     */   }
/*     */   
/*     */   private static TrialSpawnerConfig.Builder slowRangedBuilder() {
/* 303 */     return TrialSpawnerConfig.builder().simultaneousMobs(4.0F).simultaneousMobsAddedPerPlayer(2.0F).ticksBetweenSpawn(160);
/*     */   }
/*     */   
/*     */   private static TrialSpawnerConfig.Builder genericBuilder() {
/* 307 */     return TrialSpawnerConfig.builder().simultaneousMobs(3.0F).simultaneousMobsAddedPerPlayer(0.5F)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 313 */       .ticksBetweenSpawn(20); } private static final class ConfigKeyPair extends Record { public static ConfigKeyPair of(String id) { return new ConfigKeyPair(TrialSpawnerConfigs.keyOf(id + "/normal"), TrialSpawnerConfigs.keyOf(id + "/ominous")); }
/*     */ 
/*     */     
/*     */     final RegistryKey<TrialSpawnerConfig> normal;
/*     */     final RegistryKey<TrialSpawnerConfig> ominous;
/*     */     
/*     */     private ConfigKeyPair(RegistryKey<TrialSpawnerConfig> registryKey, RegistryKey<TrialSpawnerConfig> registryKey2) {
/*     */       this.normal = registryKey;
/*     */       this.ominous = registryKey2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/spawner/TrialSpawnerConfigs$ConfigKeyPair;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryKey<TrialSpawnerConfig> normal() {
/*     */       return this.normal;
/*     */     }
/*     */     
/*     */     public RegistryKey<TrialSpawnerConfig> ominous() {
/*     */       return this.ominous;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerConfigs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */