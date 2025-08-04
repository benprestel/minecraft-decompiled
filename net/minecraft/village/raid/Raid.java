/*     */ package net.minecraft.village.raid;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function12;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.block.entity.BannerPatterns;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BannerPatternsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnLocation;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.SpawnRestriction;
/*     */ import net.minecraft.entity.boss.BossBar;
/*     */ import net.minecraft.entity.boss.ServerBossBar;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Rarity;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Raid {
/*  65 */   public static final SpawnLocation RAVAGER_SPAWN_LOCATION = SpawnRestriction.getLocation(EntityType.RAVAGER); public static final MapCodec<Raid> CODEC; private static final int field_53977 = 7; private static final int field_30676 = 2; private static final int field_30680 = 32; private static final int field_30681 = 48000; private static final int field_30682 = 5; private static final Text OMINOUS_BANNER_TRANSLATION_KEY = (Text)Text.translatable("block.minecraft.ominous_banner"); private static final String RAIDERS_REMAINING_TRANSLATION_KEY = "event.minecraft.raid.raiders_remaining"; public static final int field_30669 = 16; private static final int field_30685 = 40; private static final int DEFAULT_PRE_RAID_TICKS = 300; public static final int MAX_DESPAWN_COUNTER = 2400; public static final int field_30671 = 600; private static final int field_30687 = 30; public static final int field_30672 = 24000; public static final int field_30673 = 5; private static final int field_30688 = 2; private static final Text EVENT_TEXT = (Text)Text.translatable("event.minecraft.raid"); private static final Text VICTORY_TITLE = (Text)Text.translatable("event.minecraft.raid.victory.full"); private static final Text DEFEAT_TITLE = (Text)Text.translatable("event.minecraft.raid.defeat.full"); private static final int MAX_ACTIVE_TICKS = 48000; private static final int field_53978 = 96; public static final int field_30674 = 9216; public static final int SQUARED_MAX_RAIDER_DISTANCE = 12544; private final Map<Integer, RaiderEntity> waveToCaptain; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("started").forGetter(()), (App)Codec.BOOL.fieldOf("active").forGetter(()), (App)Codec.LONG.fieldOf("ticks_active").forGetter(()), (App)Codec.INT.fieldOf("raid_omen_level").forGetter(()), (App)Codec.INT.fieldOf("groups_spawned").forGetter(()), (App)Codec.INT.fieldOf("cooldown_ticks").forGetter(()), (App)Codec.INT.fieldOf("post_raid_ticks").forGetter(()), (App)Codec.FLOAT.fieldOf("total_health").forGetter(()), (App)Codec.INT.fieldOf("group_count").forGetter(()), (App)Status.CODEC.fieldOf("status").forGetter(()), (App)BlockPos.CODEC.fieldOf("center").forGetter(()), (App)Uuids.SET_CODEC.fieldOf("heroes_of_the_village").forGetter(())).apply((Applicative)instance, Raid::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Map<Integer, Set<RaiderEntity>> waveToRaiders;
/*     */ 
/*     */   
/*     */   private final Set<UUID> heroesOfTheVillage;
/*     */ 
/*     */   
/*     */   private long ticksActive;
/*     */ 
/*     */   
/*     */   private BlockPos center;
/*     */ 
/*     */   
/*     */   private boolean started;
/*     */ 
/*     */   
/*     */   private float totalHealth;
/*     */ 
/*     */   
/*     */   private int raidOmenLevel;
/*     */ 
/*     */   
/*     */   private boolean active;
/*     */ 
/*     */   
/*     */   private int wavesSpawned;
/*     */ 
/*     */   
/*     */   private final ServerBossBar bar;
/*     */ 
/*     */   
/*     */   private int postRaidTicks;
/*     */ 
/*     */   
/*     */   private int preRaidTicks;
/*     */ 
/*     */   
/*     */   private final Random random;
/*     */ 
/*     */   
/*     */   private final int waveCount;
/*     */ 
/*     */   
/*     */   private Status status;
/*     */ 
/*     */   
/*     */   private int finishCooldown;
/*     */ 
/*     */   
/*     */   private Optional<BlockPos> preCalculatedRaidersSpawnLocation;
/*     */ 
/*     */ 
/*     */   
/*     */   public Raid(BlockPos center, Difficulty difficulty) {
/* 124 */     this.waveToCaptain = Maps.newHashMap(); this.waveToRaiders = Maps.newHashMap(); this.heroesOfTheVillage = Sets.newHashSet(); this.bar = new ServerBossBar(EVENT_TEXT, BossBar.Color.RED, BossBar.Style.NOTCHED_10); this.random = Random.create(); this.preCalculatedRaidersSpawnLocation = Optional.empty(); this.active = true;
/* 125 */     this.preRaidTicks = 300;
/* 126 */     this.bar.setPercent(0.0F);
/* 127 */     this.center = center;
/* 128 */     this.waveCount = getMaxWaves(difficulty);
/* 129 */     this.status = Status.ONGOING;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Raid(boolean started, boolean active, long ticksActive, int raidOmenLevel, int wavesSpawned, int preRaidTicks, int postRaidTicks, float totalHealth, int waveCount, Status status, BlockPos center, Set<UUID> heroesOfTheVillage) {
/* 146 */     this.waveToCaptain = Maps.newHashMap(); this.waveToRaiders = Maps.newHashMap(); this.heroesOfTheVillage = Sets.newHashSet(); this.bar = new ServerBossBar(EVENT_TEXT, BossBar.Color.RED, BossBar.Style.NOTCHED_10); this.random = Random.create(); this.preCalculatedRaidersSpawnLocation = Optional.empty(); this.started = started;
/* 147 */     this.active = active;
/* 148 */     this.ticksActive = ticksActive;
/* 149 */     this.raidOmenLevel = raidOmenLevel;
/* 150 */     this.wavesSpawned = wavesSpawned;
/* 151 */     this.preRaidTicks = preRaidTicks;
/* 152 */     this.postRaidTicks = postRaidTicks;
/* 153 */     this.totalHealth = totalHealth;
/* 154 */     this.center = center;
/* 155 */     this.waveCount = waveCount;
/* 156 */     this.status = status;
/* 157 */     this.heroesOfTheVillage.addAll(heroesOfTheVillage);
/*     */   }
/*     */   
/*     */   public boolean isFinished() {
/* 161 */     return (hasWon() || hasLost());
/*     */   }
/*     */   
/*     */   public boolean isPreRaid() {
/* 165 */     return (hasSpawned() && getRaiderCount() == 0 && this.preRaidTicks > 0);
/*     */   }
/*     */   
/*     */   public boolean hasSpawned() {
/* 169 */     return (this.wavesSpawned > 0);
/*     */   }
/*     */   
/*     */   public boolean hasStopped() {
/* 173 */     return (this.status == Status.STOPPED);
/*     */   }
/*     */   
/*     */   public boolean hasWon() {
/* 177 */     return (this.status == Status.VICTORY);
/*     */   }
/*     */   
/*     */   public boolean hasLost() {
/* 181 */     return (this.status == Status.LOSS);
/*     */   }
/*     */   
/*     */   public float getTotalHealth() {
/* 185 */     return this.totalHealth;
/*     */   }
/*     */   
/*     */   public Set<RaiderEntity> getAllRaiders() {
/* 189 */     Set<RaiderEntity> set = Sets.newHashSet();
/*     */     
/* 191 */     for (Set<RaiderEntity> set2 : this.waveToRaiders.values()) {
/* 192 */       set.addAll(set2);
/*     */     }
/*     */     
/* 195 */     return set;
/*     */   }
/*     */   
/*     */   public boolean hasStarted() {
/* 199 */     return this.started;
/*     */   }
/*     */   
/*     */   public int getGroupsSpawned() {
/* 203 */     return this.wavesSpawned;
/*     */   }
/*     */   
/*     */   private Predicate<ServerPlayerEntity> isInRaidDistance() {
/* 207 */     return player -> {
/*     */         BlockPos blockPos = player.getBlockPos();
/* 209 */         return (player.isAlive() && player.getWorld().getRaidAt(blockPos) == this);
/*     */       };
/*     */   }
/*     */   
/*     */   private void updateBarToPlayers(ServerWorld world) {
/* 214 */     Set<ServerPlayerEntity> set = Sets.newHashSet(this.bar.getPlayers());
/* 215 */     List<ServerPlayerEntity> list = world.getPlayers(isInRaidDistance());
/*     */     
/* 217 */     for (ServerPlayerEntity serverPlayerEntity : list) {
/* 218 */       if (!set.contains(serverPlayerEntity)) {
/* 219 */         this.bar.addPlayer(serverPlayerEntity);
/*     */       }
/*     */     } 
/*     */     
/* 223 */     for (ServerPlayerEntity serverPlayerEntity : set) {
/* 224 */       if (!list.contains(serverPlayerEntity)) {
/* 225 */         this.bar.removePlayer(serverPlayerEntity);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getMaxAcceptableBadOmenLevel() {
/* 231 */     return 5;
/*     */   }
/*     */   
/*     */   public int getBadOmenLevel() {
/* 235 */     return this.raidOmenLevel;
/*     */   }
/*     */   
/*     */   public void setBadOmenLevel(int badOmenLevel) {
/* 239 */     this.raidOmenLevel = badOmenLevel;
/*     */   }
/*     */   
/*     */   public boolean start(ServerPlayerEntity player) {
/* 243 */     StatusEffectInstance statusEffectInstance = player.getStatusEffect(StatusEffects.RAID_OMEN);
/* 244 */     if (statusEffectInstance == null) {
/* 245 */       return false;
/*     */     }
/* 247 */     this.raidOmenLevel += statusEffectInstance.getAmplifier() + 1;
/* 248 */     this.raidOmenLevel = MathHelper.clamp(this.raidOmenLevel, 0, getMaxAcceptableBadOmenLevel());
/* 249 */     if (!hasSpawned()) {
/* 250 */       player.incrementStat(Stats.RAID_TRIGGER);
/* 251 */       Criteria.VOLUNTARY_EXILE.trigger(player);
/*     */     } 
/*     */     
/* 254 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 259 */     this.active = false;
/* 260 */     this.bar.clearPlayers();
/* 261 */     this.status = Status.STOPPED;
/*     */   }
/*     */   
/*     */   public void tick(ServerWorld world) {
/* 265 */     if (hasStopped())
/* 266 */       return;  if (this.status == Status.ONGOING) {
/* 267 */       boolean bl = this.active;
/* 268 */       this.active = world.isChunkLoaded(this.center);
/* 269 */       if (world.getDifficulty() == Difficulty.PEACEFUL) {
/* 270 */         invalidate();
/*     */         
/*     */         return;
/*     */       } 
/* 274 */       if (bl != this.active) {
/* 275 */         this.bar.setVisible(this.active);
/*     */       }
/*     */       
/* 278 */       if (!this.active) {
/*     */         return;
/*     */       }
/*     */       
/* 282 */       if (!world.isNearOccupiedPointOfInterest(this.center)) {
/* 283 */         moveRaidCenter(world);
/*     */       }
/*     */       
/* 286 */       if (!world.isNearOccupiedPointOfInterest(this.center)) {
/* 287 */         if (this.wavesSpawned > 0) {
/* 288 */           this.status = Status.LOSS;
/*     */         } else {
/* 290 */           invalidate();
/*     */         } 
/*     */       }
/*     */       
/* 294 */       this.ticksActive++;
/* 295 */       if (this.ticksActive >= 48000L) {
/* 296 */         invalidate();
/*     */         
/*     */         return;
/*     */       } 
/* 300 */       int i = getRaiderCount();
/* 301 */       if (i == 0 && shouldSpawnMoreGroups())
/* 302 */         if (this.preRaidTicks > 0) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 309 */           boolean bool1 = this.preCalculatedRaidersSpawnLocation.isPresent();
/* 310 */           boolean bl3 = (!bool1 && this.preRaidTicks % 5 == 0);
/* 311 */           if (bool1 && !world.shouldTickEntityAt(this.preCalculatedRaidersSpawnLocation.get())) {
/* 312 */             bl3 = true;
/*     */           }
/*     */           
/* 315 */           if (bl3) {
/* 316 */             this.preCalculatedRaidersSpawnLocation = getRaidersSpawnLocation(world);
/*     */           }
/*     */           
/* 319 */           if (this.preRaidTicks == 300 || this.preRaidTicks % 20 == 0) {
/* 320 */             updateBarToPlayers(world);
/*     */           }
/*     */           
/* 323 */           this.preRaidTicks--;
/* 324 */           this.bar.setPercent(MathHelper.clamp((300 - this.preRaidTicks) / 300.0F, 0.0F, 1.0F));
/*     */         } else if (this.preRaidTicks == 0 && this.wavesSpawned > 0) {
/*     */           this.preRaidTicks = 300; this.bar.setName(EVENT_TEXT); return;
/*     */         }  
/* 328 */       if (this.ticksActive % 20L == 0L) {
/* 329 */         updateBarToPlayers(world);
/* 330 */         removeObsoleteRaiders(world);
/* 331 */         if (i > 0) {
/* 332 */           if (i <= 2) {
/* 333 */             this.bar.setName((Text)EVENT_TEXT.copy().append(" - ").append((Text)Text.translatable("event.minecraft.raid.raiders_remaining", new Object[] { Integer.valueOf(i) })));
/*     */           } else {
/* 335 */             this.bar.setName(EVENT_TEXT);
/*     */           } 
/*     */         } else {
/* 338 */           this.bar.setName(EVENT_TEXT);
/*     */         } 
/*     */       } 
/*     */       
/* 342 */       boolean bl2 = false;
/* 343 */       int j = 0;
/*     */       
/* 345 */       while (canSpawnRaiders()) {
/* 346 */         BlockPos blockPos = this.preCalculatedRaidersSpawnLocation.orElseGet(() -> findRandomRaidersSpawnLocation(serverWorld, 20));
/* 347 */         if (blockPos != null) {
/* 348 */           this.started = true;
/* 349 */           spawnNextWave(world, blockPos);
/* 350 */           if (!bl2) {
/* 351 */             playRaidHorn(world, blockPos);
/* 352 */             bl2 = true;
/*     */           } 
/*     */         } else {
/* 355 */           j++;
/*     */         } 
/*     */         
/* 358 */         if (j > 5) {
/* 359 */           invalidate();
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 364 */       if (hasStarted() && !shouldSpawnMoreGroups() && i == 0) {
/* 365 */         if (this.postRaidTicks < 40) {
/* 366 */           this.postRaidTicks++;
/*     */         } else {
/* 368 */           this.status = Status.VICTORY;
/*     */           
/* 370 */           for (UUID uUID : this.heroesOfTheVillage) {
/* 371 */             Entity entity = world.getEntity(uUID);
/* 372 */             if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (!entity.isSpectator()) {
/* 373 */                 livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.HERO_OF_THE_VILLAGE, 48000, this.raidOmenLevel - 1, false, false, true));
/* 374 */                 if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/* 375 */                   serverPlayerEntity.incrementStat(Stats.RAID_WIN);
/* 376 */                   Criteria.HERO_OF_THE_VILLAGE.trigger(serverPlayerEntity); }
/*     */               
/*     */               }  }
/*     */           
/*     */           } 
/*     */         } 
/*     */       }
/* 383 */       markDirty(world);
/* 384 */     } else if (isFinished()) {
/* 385 */       this.finishCooldown++;
/* 386 */       if (this.finishCooldown >= 600) {
/* 387 */         invalidate();
/*     */         
/*     */         return;
/*     */       } 
/* 391 */       if (this.finishCooldown % 20 == 0) {
/* 392 */         updateBarToPlayers(world);
/* 393 */         this.bar.setVisible(true);
/* 394 */         if (hasWon()) {
/* 395 */           this.bar.setPercent(0.0F);
/* 396 */           this.bar.setName(VICTORY_TITLE);
/*     */         } else {
/* 398 */           this.bar.setName(DEFEAT_TITLE);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void moveRaidCenter(ServerWorld world) {
/* 406 */     Stream<ChunkSectionPos> stream = ChunkSectionPos.stream(ChunkSectionPos.from(this.center), 2);
/* 407 */     Objects.requireNonNull(world); stream.filter(world::isNearOccupiedPointOfInterest)
/* 408 */       .map(ChunkSectionPos::getCenterPos)
/* 409 */       .min(Comparator.comparingDouble(pos -> pos.getSquaredDistance((Vec3i)this.center)))
/* 410 */       .ifPresent(this::setCenter);
/*     */   }
/*     */   
/*     */   private Optional<BlockPos> getRaidersSpawnLocation(ServerWorld world) {
/* 414 */     BlockPos blockPos = findRandomRaidersSpawnLocation(world, 8);
/* 415 */     return (blockPos != null) ? Optional.of(blockPos) : Optional.empty();
/*     */   }
/*     */   
/*     */   private boolean shouldSpawnMoreGroups() {
/* 419 */     return hasExtraWave() ? (!hasSpawnedExtraWave()) : (!hasSpawnedFinalWave());
/*     */   }
/*     */   
/*     */   private boolean hasSpawnedFinalWave() {
/* 423 */     return (getGroupsSpawned() == this.waveCount);
/*     */   }
/*     */   
/*     */   private boolean hasExtraWave() {
/* 427 */     return (this.raidOmenLevel > 1);
/*     */   }
/*     */   
/*     */   private boolean hasSpawnedExtraWave() {
/* 431 */     return (getGroupsSpawned() > this.waveCount);
/*     */   }
/*     */   
/*     */   private boolean isSpawningExtraWave() {
/* 435 */     return (hasSpawnedFinalWave() && getRaiderCount() == 0 && hasExtraWave());
/*     */   }
/*     */   
/*     */   private void removeObsoleteRaiders(ServerWorld world) {
/* 439 */     Iterator<Set<RaiderEntity>> iterator = this.waveToRaiders.values().iterator();
/* 440 */     Set<RaiderEntity> set = Sets.newHashSet();
/*     */     
/* 442 */     while (iterator.hasNext()) {
/* 443 */       Set<RaiderEntity> set2 = iterator.next();
/*     */       
/* 445 */       for (RaiderEntity raiderEntity : set2) {
/* 446 */         BlockPos blockPos = raiderEntity.getBlockPos();
/* 447 */         if (raiderEntity.isRemoved() || raiderEntity.getWorld().getRegistryKey() != world.getRegistryKey() || this.center.getSquaredDistance((Vec3i)blockPos) >= 12544.0D) {
/* 448 */           set.add(raiderEntity); continue;
/* 449 */         }  if (raiderEntity.age <= 600)
/* 450 */           continue;  if (world.getEntity(raiderEntity.getUuid()) == null) {
/* 451 */           set.add(raiderEntity);
/*     */         }
/*     */         
/* 454 */         if (!world.isNearOccupiedPointOfInterest(blockPos) && raiderEntity.getDespawnCounter() > 2400) {
/* 455 */           raiderEntity.setOutOfRaidCounter(raiderEntity.getOutOfRaidCounter() + 1);
/*     */         }
/*     */         
/* 458 */         if (raiderEntity.getOutOfRaidCounter() >= 30) {
/* 459 */           set.add(raiderEntity);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 465 */     for (RaiderEntity raiderEntity2 : set) {
/* 466 */       removeFromWave(world, raiderEntity2, true);
/* 467 */       if (raiderEntity2.isPatrolLeader()) {
/* 468 */         removeLeader(raiderEntity2.getWave());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void playRaidHorn(ServerWorld world, BlockPos pos) {
/* 474 */     float f = 13.0F;
/* 475 */     int i = 64;
/* 476 */     Collection<ServerPlayerEntity> collection = this.bar.getPlayers();
/* 477 */     long l = this.random.nextLong();
/*     */     
/* 479 */     for (ServerPlayerEntity serverPlayerEntity : world.getPlayers()) {
/* 480 */       Vec3d vec3d = serverPlayerEntity.getPos();
/* 481 */       Vec3d vec3d2 = Vec3d.ofCenter((Vec3i)pos);
/* 482 */       double d = Math.sqrt((vec3d2.x - vec3d.x) * (vec3d2.x - vec3d.x) + (vec3d2.z - vec3d.z) * (vec3d2.z - vec3d.z));
/* 483 */       double e = vec3d.x + 13.0D / d * (vec3d2.x - vec3d.x);
/* 484 */       double g = vec3d.z + 13.0D / d * (vec3d2.z - vec3d.z);
/* 485 */       if (d <= 64.0D || collection.contains(serverPlayerEntity)) {
/* 486 */         serverPlayerEntity.networkHandler.sendPacket((Packet)new PlaySoundS2CPacket((RegistryEntry)SoundEvents.EVENT_RAID_HORN, SoundCategory.NEUTRAL, e, serverPlayerEntity.getY(), g, 64.0F, 1.0F, l));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void spawnNextWave(ServerWorld world, BlockPos pos) {
/* 493 */     boolean bl = false;
/* 494 */     int i = this.wavesSpawned + 1;
/* 495 */     this.totalHealth = 0.0F;
/* 496 */     LocalDifficulty localDifficulty = world.getLocalDifficulty(pos);
/* 497 */     boolean bl2 = isSpawningExtraWave();
/*     */     
/* 499 */     for (Member member : Member.VALUES) {
/* 500 */       int j = getCount(member, i, bl2) + getBonusCount(member, this.random, i, localDifficulty, bl2);
/* 501 */       int k = 0;
/*     */       
/* 503 */       for (int l = 0; l < j; l++) {
/* 504 */         RaiderEntity raiderEntity = (RaiderEntity)member.type.create((World)world, SpawnReason.EVENT);
/* 505 */         if (raiderEntity == null) {
/*     */           break;
/*     */         }
/*     */         
/* 509 */         if (!bl && raiderEntity.canLead()) {
/* 510 */           raiderEntity.setPatrolLeader(true);
/* 511 */           setWaveCaptain(i, raiderEntity);
/* 512 */           bl = true;
/*     */         } 
/*     */         
/* 515 */         addRaider(world, i, raiderEntity, pos, false);
/* 516 */         if (member.type == EntityType.RAVAGER) {
/* 517 */           RaiderEntity raiderEntity2 = null;
/* 518 */           if (i == getMaxWaves(Difficulty.NORMAL)) {
/* 519 */             raiderEntity2 = (RaiderEntity)EntityType.PILLAGER.create((World)world, SpawnReason.EVENT);
/* 520 */           } else if (i >= getMaxWaves(Difficulty.HARD)) {
/* 521 */             if (k == 0) {
/* 522 */               raiderEntity2 = (RaiderEntity)EntityType.EVOKER.create((World)world, SpawnReason.EVENT);
/*     */             } else {
/* 524 */               raiderEntity2 = (RaiderEntity)EntityType.VINDICATOR.create((World)world, SpawnReason.EVENT);
/*     */             } 
/*     */           } 
/*     */           
/* 528 */           k++;
/* 529 */           if (raiderEntity2 != null) {
/* 530 */             addRaider(world, i, raiderEntity2, pos, false);
/* 531 */             raiderEntity2.refreshPositionAndAngles(pos, 0.0F, 0.0F);
/* 532 */             raiderEntity2.startRiding((Entity)raiderEntity);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 538 */     this.preCalculatedRaidersSpawnLocation = Optional.empty();
/* 539 */     this.wavesSpawned++;
/* 540 */     updateBar();
/* 541 */     markDirty(world);
/*     */   }
/*     */   
/*     */   public void addRaider(ServerWorld world, int wave, RaiderEntity raider, @Nullable BlockPos pos, boolean existing) {
/* 545 */     boolean bl = addToWave(world, wave, raider);
/* 546 */     if (bl) {
/* 547 */       raider.setRaid(this);
/* 548 */       raider.setWave(wave);
/* 549 */       raider.setAbleToJoinRaid(true);
/* 550 */       raider.setOutOfRaidCounter(0);
/* 551 */       if (!existing && pos != null) {
/* 552 */         raider.setPosition(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D);
/* 553 */         raider.initialize((ServerWorldAccess)world, world.getLocalDifficulty(pos), SpawnReason.EVENT, null);
/* 554 */         raider.addBonusForWave(world, wave, false);
/* 555 */         raider.setOnGround(true);
/* 556 */         world.spawnEntityAndPassengers((Entity)raider);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateBar() {
/* 562 */     this.bar.setPercent(MathHelper.clamp(getCurrentRaiderHealth() / this.totalHealth, 0.0F, 1.0F));
/*     */   }
/*     */   
/*     */   public float getCurrentRaiderHealth() {
/* 566 */     float f = 0.0F;
/*     */     
/* 568 */     for (Set<RaiderEntity> set : this.waveToRaiders.values()) {
/* 569 */       for (RaiderEntity raiderEntity : set) {
/* 570 */         f += raiderEntity.getHealth();
/*     */       }
/*     */     } 
/*     */     
/* 574 */     return f;
/*     */   }
/*     */   
/*     */   private boolean canSpawnRaiders() {
/* 578 */     return (this.preRaidTicks == 0 && (this.wavesSpawned < this.waveCount || isSpawningExtraWave()) && getRaiderCount() == 0);
/*     */   }
/*     */   
/*     */   public int getRaiderCount() {
/* 582 */     return this.waveToRaiders.values().stream().mapToInt(Set::size).sum();
/*     */   }
/*     */   
/*     */   public void removeFromWave(ServerWorld world, RaiderEntity raider, boolean countHealth) {
/* 586 */     Set<RaiderEntity> set = this.waveToRaiders.get(Integer.valueOf(raider.getWave()));
/* 587 */     if (set != null) {
/* 588 */       boolean bl = set.remove(raider);
/* 589 */       if (bl) {
/* 590 */         if (countHealth) {
/* 591 */           this.totalHealth -= raider.getHealth();
/*     */         }
/*     */         
/* 594 */         raider.setRaid(null);
/* 595 */         updateBar();
/* 596 */         markDirty(world);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void markDirty(ServerWorld world) {
/* 602 */     world.getRaidManager().markDirty();
/*     */   }
/*     */   
/*     */   public static ItemStack createOminousBanner(RegistryEntryLookup<BannerPattern> bannerPatternLookup) {
/* 606 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.WHITE_BANNER);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 616 */     BannerPatternsComponent bannerPatternsComponent = (new BannerPatternsComponent.Builder()).add(bannerPatternLookup, BannerPatterns.RHOMBUS, DyeColor.CYAN).add(bannerPatternLookup, BannerPatterns.STRIPE_BOTTOM, DyeColor.LIGHT_GRAY).add(bannerPatternLookup, BannerPatterns.STRIPE_CENTER, DyeColor.GRAY).add(bannerPatternLookup, BannerPatterns.BORDER, DyeColor.LIGHT_GRAY).add(bannerPatternLookup, BannerPatterns.STRIPE_MIDDLE, DyeColor.BLACK).add(bannerPatternLookup, BannerPatterns.HALF_HORIZONTAL, DyeColor.LIGHT_GRAY).add(bannerPatternLookup, BannerPatterns.CIRCLE, DyeColor.LIGHT_GRAY).add(bannerPatternLookup, BannerPatterns.BORDER, DyeColor.BLACK).build();
/* 617 */     itemStack.set(DataComponentTypes.BANNER_PATTERNS, bannerPatternsComponent);
/* 618 */     itemStack.set(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT.with(DataComponentTypes.BANNER_PATTERNS, true));
/* 619 */     itemStack.set(DataComponentTypes.ITEM_NAME, OMINOUS_BANNER_TRANSLATION_KEY);
/* 620 */     itemStack.set(DataComponentTypes.RARITY, Rarity.UNCOMMON);
/* 621 */     return itemStack;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public RaiderEntity getCaptain(int wave) {
/* 626 */     return this.waveToCaptain.get(Integer.valueOf(wave));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockPos findRandomRaidersSpawnLocation(ServerWorld world, int proximity) {
/* 631 */     int i = this.preRaidTicks / 20;
/* 632 */     float f = 0.22F * i - 0.24F;
/* 633 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 634 */     float g = world.random.nextFloat() * 6.2831855F;
/*     */     
/* 636 */     for (int j = 0; j < proximity; j++) {
/* 637 */       float h = g + 3.1415927F * j / 8.0F;
/* 638 */       int k = this.center.getX() + MathHelper.floor(MathHelper.cos(h) * 32.0F * f) + world.random.nextInt(3) * MathHelper.floor(f);
/* 639 */       int l = this.center.getZ() + MathHelper.floor(MathHelper.sin(h) * 32.0F * f) + world.random.nextInt(3) * MathHelper.floor(f);
/* 640 */       int m = world.getTopY(Heightmap.Type.WORLD_SURFACE, k, l);
/* 641 */       if (MathHelper.abs(m - this.center.getY()) <= 96) {
/* 642 */         mutable.set(k, m, l);
/* 643 */         if (!world.isNearOccupiedPointOfInterest((BlockPos)mutable) || i <= 7) {
/* 644 */           int n = 10;
/* 645 */           if (world.isRegionLoaded(mutable.getX() - 10, mutable.getZ() - 10, mutable.getX() + 10, mutable.getZ() + 10) && 
/* 646 */             world.shouldTickEntityAt((BlockPos)mutable))
/*     */           {
/* 648 */             if (RAVAGER_SPAWN_LOCATION.isSpawnPositionOk((WorldView)world, (BlockPos)mutable, EntityType.RAVAGER) || (world
/* 649 */               .getBlockState(mutable.down()).isOf(Blocks.SNOW) && world.getBlockState((BlockPos)mutable).isAir()))
/*     */             {
/* 651 */               return (BlockPos)mutable;
/*     */             }
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 657 */     return null;
/*     */   }
/*     */   
/*     */   private boolean addToWave(ServerWorld world, int wave, RaiderEntity raider) {
/* 661 */     return addToWave(world, wave, raider, true);
/*     */   }
/*     */   
/*     */   public boolean addToWave(ServerWorld world, int wave, RaiderEntity raider, boolean countHealth) {
/* 665 */     this.waveToRaiders.computeIfAbsent(Integer.valueOf(wave), wavex -> Sets.newHashSet());
/* 666 */     Set<RaiderEntity> set = this.waveToRaiders.get(Integer.valueOf(wave));
/* 667 */     RaiderEntity raiderEntity = null;
/*     */     
/* 669 */     for (RaiderEntity raiderEntity2 : set) {
/* 670 */       if (raiderEntity2.getUuid().equals(raider.getUuid())) {
/* 671 */         raiderEntity = raiderEntity2;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 676 */     if (raiderEntity != null) {
/* 677 */       set.remove(raiderEntity);
/* 678 */       set.add(raider);
/*     */     } 
/*     */     
/* 681 */     set.add(raider);
/* 682 */     if (countHealth) {
/* 683 */       this.totalHealth += raider.getHealth();
/*     */     }
/*     */     
/* 686 */     updateBar();
/* 687 */     markDirty(world);
/* 688 */     return true;
/*     */   }
/*     */   
/*     */   public void setWaveCaptain(int wave, RaiderEntity entity) {
/* 692 */     this.waveToCaptain.put(Integer.valueOf(wave), entity);
/* 693 */     entity.equipStack(EquipmentSlot.HEAD, createOminousBanner((RegistryEntryLookup<BannerPattern>)entity.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN)));
/* 694 */     entity.setEquipmentDropChance(EquipmentSlot.HEAD, 2.0F);
/*     */   }
/*     */   
/*     */   public void removeLeader(int wave) {
/* 698 */     this.waveToCaptain.remove(Integer.valueOf(wave));
/*     */   }
/*     */   
/*     */   public BlockPos getCenter() {
/* 702 */     return this.center;
/*     */   }
/*     */   
/*     */   private void setCenter(BlockPos center) {
/* 706 */     this.center = center;
/*     */   }
/*     */   
/*     */   private int getCount(Member member, int wave, boolean extra) {
/* 710 */     return extra ? member.countInWave[this.waveCount] : member.countInWave[wave];
/*     */   }
/*     */   private int getBonusCount(Member member, Random random, int wave, LocalDifficulty localDifficulty, boolean extra) {
/*     */     int i;
/* 714 */     Difficulty difficulty = localDifficulty.getGlobalDifficulty();
/* 715 */     boolean bl = (difficulty == Difficulty.EASY);
/* 716 */     boolean bl2 = (difficulty == Difficulty.NORMAL);
/*     */     
/* 718 */     switch (member.ordinal()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 733 */         if (!bl && wave > 2 && wave != 4)
/*     */         
/*     */         { 
/*     */           
/* 737 */           int j = 1; break; }  return 0;
/*     */       case 0: case 2: if (bl) { int j = random.nextInt(2); break; }  if (bl2) { int j = 1; break; }  i = 2; break;
/*     */       case 4:
/* 740 */         i = (!bl && extra) ? 1 : 0; break;
/*     */       default:
/*     */         return 0;
/* 743 */     }  return (i > 0) ? random.nextInt(i + 1) : 0;
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 747 */     return this.active;
/*     */   }
/*     */   
/*     */   public int getMaxWaves(Difficulty difficulty) {
/* 751 */     switch (null.field_16626[difficulty.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: break; }  return 
/*     */ 
/*     */ 
/*     */       
/* 755 */       7;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getEnchantmentChance() {
/* 760 */     int i = getBadOmenLevel();
/* 761 */     if (i == 2)
/* 762 */       return 0.1F; 
/* 763 */     if (i == 3)
/* 764 */       return 0.25F; 
/* 765 */     if (i == 4) {
/* 766 */       return 0.5F;
/*     */     }
/* 768 */     return (i == 5) ? 0.75F : 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addHero(Entity entity) {
/* 773 */     this.heroesOfTheVillage.add(entity.getUuid());
/*     */   }
/*     */   
/*     */   private enum Member
/*     */   {
/*     */     VINDICATOR((String)EntityType.VINDICATOR, new int[] { 0, 0, 2, 0, 1, 4, 2, 5 }),
/*     */     EVOKER((String)EntityType.EVOKER, new int[] { 0, 0, 0, 0, 0, 1, 1, 2 }),
/*     */     PILLAGER((String)EntityType.PILLAGER, new int[] { 0, 4, 3, 3, 4, 4, 4, 2 }),
/*     */     WITCH((String)EntityType.WITCH, new int[] { 0, 0, 0, 0, 3, 0, 0, 1 }),
/*     */     RAVAGER((String)EntityType.RAVAGER, new int[] { 0, 0, 0, 1, 0, 1, 0, 2 });
/*     */     static final Member[] VALUES = values();
/*     */     final EntityType<? extends RaiderEntity> type;
/*     */     final int[] countInWave;
/*     */     
/*     */     Member(EntityType<? extends RaiderEntity> type, int[] countInWave) {
/* 788 */       this.type = type;
/* 789 */       this.countInWave = countInWave;
/*     */     }
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   private enum Status implements StringIdentifiable { ONGOING("ongoing"),
/*     */     VICTORY("victory"),
/*     */     LOSS("loss"),
/*     */     STOPPED("stopped");
/*     */     public static final Codec<Status> CODEC = (Codec<Status>)StringIdentifiable.createCodec(Status::values);
/*     */     private final String id;
/*     */     
/*     */     Status(String id) {
/* 803 */       this.id = id;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 808 */       return this.id;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\raid\Raid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */