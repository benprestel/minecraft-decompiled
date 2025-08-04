/*     */ package net.minecraft.block.spawner;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.enums.TrialSpawnerState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TrialSpawnerData {
/*     */   private static final String SPAWN_DATA_KEY = "spawn_data";
/*     */   private static final String NEXT_MOB_SPAWNS_AT_KEY = "next_mob_spawns_at";
/*     */   private static final int field_50190 = 20;
/*     */   private static final int field_50191 = 18000;
/*     */   final Set<UUID> players = new HashSet<>();
/*     */   final Set<UUID> spawnedMobsAlive = new HashSet<>();
/*     */   long cooldownEnd;
/*     */   long nextMobSpawnsAt;
/*     */   int totalSpawnedMobs;
/*     */   Optional<MobSpawnerEntry> spawnData = Optional.empty();
/*     */   Optional<RegistryKey<LootTable>> rewardLootTable = Optional.empty();
/*     */   @Nullable
/*     */   private Entity displayEntity;
/*     */   @Nullable
/*     */   private Pool<ItemStack> itemsToDropWhenOminous;
/*     */   double displayEntityRotation;
/*     */   double lastDisplayEntityRotation;
/*     */   
/*     */   public Packed pack() {
/*  61 */     return new Packed(
/*  62 */         Set.copyOf(this.players), 
/*  63 */         Set.copyOf(this.spawnedMobsAlive), this.cooldownEnd, this.nextMobSpawnsAt, this.totalSpawnedMobs, this.spawnData, this.rewardLootTable);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unpack(Packed packed) {
/*  73 */     this.players.clear();
/*  74 */     this.players.addAll(packed.detectedPlayers);
/*  75 */     this.spawnedMobsAlive.clear();
/*  76 */     this.spawnedMobsAlive.addAll(packed.currentMobs);
/*  77 */     this.cooldownEnd = packed.cooldownEndsAt;
/*  78 */     this.nextMobSpawnsAt = packed.nextMobSpawnsAt;
/*  79 */     this.totalSpawnedMobs = packed.totalMobsSpawned;
/*  80 */     this.spawnData = packed.nextSpawnData;
/*  81 */     this.rewardLootTable = packed.ejectingLootTable;
/*     */   }
/*     */   
/*     */   public void reset() {
/*  85 */     this.spawnedMobsAlive.clear();
/*  86 */     this.spawnData = Optional.empty();
/*  87 */     deactivate();
/*     */   }
/*     */   
/*     */   public void deactivate() {
/*  91 */     this.players.clear();
/*  92 */     this.totalSpawnedMobs = 0;
/*  93 */     this.nextMobSpawnsAt = 0L;
/*  94 */     this.cooldownEnd = 0L;
/*     */   }
/*     */   
/*     */   public boolean hasSpawnData(TrialSpawnerLogic logic, Random random) {
/*  98 */     boolean bl = getSpawnData(logic, random).getNbt().getString("id").isPresent();
/*  99 */     return (bl || !logic.getConfig().spawnPotentials().isEmpty());
/*     */   }
/*     */   
/*     */   public boolean hasSpawnedAllMobs(TrialSpawnerConfig config, int additionalPlayers) {
/* 103 */     return (this.totalSpawnedMobs >= config.getTotalMobs(additionalPlayers));
/*     */   }
/*     */   
/*     */   public boolean areMobsDead() {
/* 107 */     return this.spawnedMobsAlive.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean canSpawnMore(ServerWorld world, TrialSpawnerConfig config, int additionalPlayers) {
/* 111 */     return (world.getTime() >= this.nextMobSpawnsAt && this.spawnedMobsAlive.size() < config.getSimultaneousMobs(additionalPlayers));
/*     */   }
/*     */   
/*     */   public int getAdditionalPlayers(BlockPos pos) {
/* 115 */     if (this.players.isEmpty()) {
/* 116 */       Util.logErrorOrPause("Trial Spawner at " + String.valueOf(pos) + " has no detected players");
/*     */     }
/*     */     
/* 119 */     return Math.max(0, this.players.size() - 1);
/*     */   }
/*     */   
/*     */   public void updatePlayers(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic) {
/* 123 */     boolean bl2, bl = ((pos.asLong() + world.getTime()) % 20L != 0L);
/* 124 */     if (bl)
/* 125 */       return;  if (logic.getSpawnerState().equals(TrialSpawnerState.COOLDOWN) && logic.isOminous())
/* 126 */       return;  List<UUID> list = logic.getEntityDetector().detect(world, logic.getEntitySelector(), pos, logic.getDetectionRadius(), true);
/*     */     
/* 128 */     if (logic.isOminous() || list.isEmpty())
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 141 */       bl2 = false; } else { Optional<Pair<PlayerEntity, RegistryEntry<StatusEffect>>> optional = findPlayerWithOmen(world, list); optional.ifPresent(pair -> { PlayerEntity playerEntity = (PlayerEntity)pair.getFirst(); if (pair.getSecond() == StatusEffects.BAD_OMEN)
/*     */               applyTrialOmen(playerEntity);  serverWorld.syncWorldEvent(3020, BlockPos.ofFloored((Position)playerEntity.getEyePos()), 0); trialSpawnerLogic.setOminous(serverWorld, blockPos);
/*     */           }); bl2 = optional.isPresent(); }
/* 144 */      if (logic.getSpawnerState().equals(TrialSpawnerState.COOLDOWN) && !bl2)
/* 145 */       return;  boolean bl3 = (logic.getData()).players.isEmpty();
/* 146 */     List<UUID> list2 = bl3 ? list : logic.getEntityDetector().detect(world, logic.getEntitySelector(), pos, logic.getDetectionRadius(), false);
/* 147 */     if (this.players.addAll(list2)) {
/* 148 */       this.nextMobSpawnsAt = Math.max(world.getTime() + 40L, this.nextMobSpawnsAt);
/* 149 */       if (!bl2) {
/* 150 */         int i = logic.isOminous() ? 3019 : 3013;
/* 151 */         world.syncWorldEvent(i, pos, this.players.size());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Pair<PlayerEntity, RegistryEntry<StatusEffect>>> findPlayerWithOmen(ServerWorld world, List<UUID> players) {
/* 160 */     PlayerEntity playerEntity = null;
/*     */     
/* 162 */     for (UUID uUID : players) {
/* 163 */       PlayerEntity playerEntity2 = world.getPlayerByUuid(uUID);
/* 164 */       if (playerEntity2 == null)
/* 165 */         continue;  RegistryEntry<StatusEffect> registryEntry = StatusEffects.TRIAL_OMEN;
/* 166 */       if (playerEntity2.hasStatusEffect(registryEntry)) {
/* 167 */         return Optional.of(Pair.of(playerEntity2, registryEntry));
/*     */       }
/*     */       
/* 170 */       if (playerEntity2.hasStatusEffect(StatusEffects.BAD_OMEN)) {
/* 171 */         playerEntity = playerEntity2;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 176 */     return Optional.<PlayerEntity>ofNullable(playerEntity).map(player -> Pair.of(player, StatusEffects.BAD_OMEN));
/*     */   }
/*     */   
/*     */   public void resetAndClearMobs(TrialSpawnerLogic logic, ServerWorld world) {
/* 180 */     Objects.requireNonNull(world); this.spawnedMobsAlive.stream().map(world::getEntity).forEach(entity -> {
/*     */           if (entity == null)
/*     */             return; 
/*     */           serverWorld.syncWorldEvent(3012, entity.getBlockPos(), TrialSpawnerLogic.Type.NORMAL.getIndex());
/*     */           if (entity instanceof MobEntity) {
/*     */             MobEntity mobEntity = (MobEntity)entity;
/*     */             mobEntity.dropAllForeignEquipment(serverWorld);
/*     */           } 
/*     */           entity.remove(Entity.RemovalReason.DISCARDED);
/*     */         });
/* 190 */     if (!logic.getOminousConfig().spawnPotentials().isEmpty()) {
/* 191 */       this.spawnData = Optional.empty();
/*     */     }
/*     */     
/* 194 */     this.totalSpawnedMobs = 0;
/* 195 */     this.spawnedMobsAlive.clear();
/* 196 */     this.nextMobSpawnsAt = world.getTime() + logic.getOminousConfig().ticksBetweenSpawn();
/* 197 */     logic.updateListeners();
/* 198 */     this.cooldownEnd = world.getTime() + logic.getOminousConfig().getCooldownLength();
/*     */   }
/*     */   
/*     */   private static void applyTrialOmen(PlayerEntity player) {
/* 202 */     StatusEffectInstance statusEffectInstance = player.getStatusEffect(StatusEffects.BAD_OMEN);
/* 203 */     if (statusEffectInstance == null)
/* 204 */       return;  int i = statusEffectInstance.getAmplifier() + 1;
/* 205 */     int j = 18000 * i;
/* 206 */     player.removeStatusEffect(StatusEffects.BAD_OMEN);
/* 207 */     player.addStatusEffect(new StatusEffectInstance(StatusEffects.TRIAL_OMEN, j, 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCooldownPast(ServerWorld world, float f, int i) {
/* 212 */     long l = this.cooldownEnd - i;
/* 213 */     return ((float)world.getTime() >= (float)l + f);
/*     */   }
/*     */   
/*     */   public boolean isCooldownAtRepeating(ServerWorld world, float f, int i) {
/* 217 */     long l = this.cooldownEnd - i;
/* 218 */     return ((float)(world.getTime() - l) % f == 0.0F);
/*     */   }
/*     */   
/*     */   public boolean isCooldownOver(ServerWorld world) {
/* 222 */     return (world.getTime() >= this.cooldownEnd);
/*     */   }
/*     */   
/*     */   protected MobSpawnerEntry getSpawnData(TrialSpawnerLogic logic, Random random) {
/* 226 */     if (this.spawnData.isPresent()) {
/* 227 */       return this.spawnData.get();
/*     */     }
/* 229 */     Pool<MobSpawnerEntry> pool = logic.getConfig().spawnPotentials();
/* 230 */     Optional<MobSpawnerEntry> optional = pool.isEmpty() ? this.spawnData : pool.getOrEmpty(random);
/* 231 */     this.spawnData = Optional.of(optional.orElseGet(MobSpawnerEntry::new));
/* 232 */     logic.updateListeners();
/* 233 */     return this.spawnData.get();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity setDisplayEntity(TrialSpawnerLogic logic, World world, TrialSpawnerState state) {
/* 239 */     if (!state.doesDisplayRotate()) {
/* 240 */       return null;
/*     */     }
/* 242 */     if (this.displayEntity == null) {
/* 243 */       NbtCompound nbtCompound = getSpawnData(logic, world.getRandom()).getNbt();
/* 244 */       if (nbtCompound.getString("id").isPresent()) {
/* 245 */         this.displayEntity = EntityType.loadEntityWithPassengers(nbtCompound, world, SpawnReason.TRIAL_SPAWNER, Function.identity());
/*     */       }
/*     */     } 
/*     */     
/* 249 */     return this.displayEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound getSpawnDataNbt(TrialSpawnerState state) {
/* 254 */     NbtCompound nbtCompound = new NbtCompound();
/* 255 */     if (state == TrialSpawnerState.ACTIVE) {
/* 256 */       nbtCompound.putLong("next_mob_spawns_at", this.nextMobSpawnsAt);
/*     */     }
/*     */     
/* 259 */     this.spawnData.ifPresent(spawnData -> nbtCompound.put("spawn_data", MobSpawnerEntry.CODEC, spawnData));
/* 260 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   public double getDisplayEntityRotation() {
/* 264 */     return this.displayEntityRotation;
/*     */   }
/*     */   
/*     */   public double getLastDisplayEntityRotation() {
/* 268 */     return this.lastDisplayEntityRotation;
/*     */   }
/*     */   
/*     */   Pool<ItemStack> getItemsToDropWhenOminous(ServerWorld world, TrialSpawnerConfig config, BlockPos pos) {
/* 272 */     if (this.itemsToDropWhenOminous != null) {
/* 273 */       return this.itemsToDropWhenOminous;
/*     */     }
/* 275 */     LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(config.itemsToDropWhenOminous());
/* 276 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).build(LootContextTypes.EMPTY);
/* 277 */     long l = getLootSeed(world, pos);
/* 278 */     ObjectArrayList<ItemStack> objectArrayList = lootTable.generateLoot(lootWorldContext, l);
/* 279 */     if (objectArrayList.isEmpty()) {
/* 280 */       return Pool.empty();
/*     */     }
/* 282 */     Pool.Builder<ItemStack> builder = Pool.builder();
/*     */     
/* 284 */     for (ObjectListIterator<ItemStack> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { ItemStack itemStack = objectListIterator.next();
/* 285 */       builder.add(itemStack.copyWithCount(1), itemStack.getCount()); }
/*     */ 
/*     */     
/* 288 */     this.itemsToDropWhenOminous = builder.build();
/* 289 */     return this.itemsToDropWhenOminous;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static long getLootSeed(ServerWorld world, BlockPos pos) {
/* 295 */     BlockPos blockPos = new BlockPos(MathHelper.floor(pos.getX() / 30.0F), MathHelper.floor(pos.getY() / 20.0F), MathHelper.floor(pos.getZ() / 30.0F));
/* 296 */     return world.getSeed() + blockPos.asLong();
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class Packed
/*     */     extends Record
/*     */   {
/*     */     final Set<UUID> detectedPlayers;
/*     */     final Set<UUID> currentMobs;
/*     */     final long cooldownEndsAt;
/*     */     final long nextMobSpawnsAt;
/*     */     
/*     */     static {
/* 309 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Uuids.SET_CODEC.lenientOptionalFieldOf("registered_players", Set.of()).forGetter(Packed::detectedPlayers), (App)Uuids.SET_CODEC.lenientOptionalFieldOf("current_mobs", Set.of()).forGetter(Packed::currentMobs), (App)Codec.LONG.lenientOptionalFieldOf("cooldown_ends_at", Long.valueOf(0L)).forGetter(Packed::cooldownEndsAt), (App)Codec.LONG.lenientOptionalFieldOf("next_mob_spawns_at", Long.valueOf(0L)).forGetter(Packed::nextMobSpawnsAt), (App)Codec.intRange(0, 2147483647).lenientOptionalFieldOf("total_mobs_spawned", Integer.valueOf(0)).forGetter(Packed::totalMobsSpawned), (App)MobSpawnerEntry.CODEC.lenientOptionalFieldOf("spawn_data").forGetter(Packed::nextSpawnData), (App)LootTable.TABLE_KEY.lenientOptionalFieldOf("ejecting_loot_table").forGetter(Packed::ejectingLootTable)).apply((Applicative)instance, Packed::new));
/*     */     }
/*     */     
/*     */     final int totalMobsSpawned;
/*     */     final Optional<MobSpawnerEntry> nextSpawnData;
/*     */     final Optional<RegistryKey<LootTable>> ejectingLootTable;
/*     */     public static final MapCodec<Packed> CODEC;
/*     */     
/*     */     public Packed(Set<UUID> set, Set<UUID> set2, long l, long m, int i, Optional<MobSpawnerEntry> optional, Optional<RegistryKey<LootTable>> optional2) {
/*     */       this.detectedPlayers = set;
/*     */       this.currentMobs = set2;
/*     */       this.cooldownEndsAt = l;
/*     */       this.nextMobSpawnsAt = m;
/*     */       this.totalMobsSpawned = i;
/*     */       this.nextSpawnData = optional;
/*     */       this.ejectingLootTable = optional2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/spawner/TrialSpawnerData$Packed;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Set<UUID> detectedPlayers() {
/*     */       return this.detectedPlayers;
/*     */     }
/*     */     
/*     */     public Set<UUID> currentMobs() {
/*     */       return this.currentMobs;
/*     */     }
/*     */     
/*     */     public long cooldownEndsAt() {
/*     */       return this.cooldownEndsAt;
/*     */     }
/*     */     
/*     */     public long nextMobSpawnsAt() {
/*     */       return this.nextMobSpawnsAt;
/*     */     }
/*     */     
/*     */     public int totalMobsSpawned() {
/*     */       return this.totalMobsSpawned;
/*     */     }
/*     */     
/*     */     public Optional<MobSpawnerEntry> nextSpawnData() {
/*     */       return this.nextSpawnData;
/*     */     }
/*     */     
/*     */     public Optional<RegistryKey<LootTable>> ejectingLootTable() {
/*     */       return this.ejectingLootTable;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */