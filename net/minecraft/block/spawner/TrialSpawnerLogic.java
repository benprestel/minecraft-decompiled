/*     */ package net.minecraft.block.spawner;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.TrialSpawnerBlock;
/*     */ import net.minecraft.block.enums.TrialSpawnerState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.SpawnRestriction;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public final class TrialSpawnerLogic {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final int field_47358 = 40;
/*     */   private static final int DEFAULT_COOLDOWN_LENGTH = 36000;
/*     */   private static final int DEFAULT_ENTITY_DETECTION_RANGE = 14;
/*     */   private static final int MAX_ENTITY_DISTANCE = 47;
/*     */   private static final int MAX_ENTITY_DISTANCE_SQUARED = MathHelper.square(47);
/*     */   private static final float SOUND_RATE_PER_TICK = 0.02F;
/*     */   private final TrialSpawnerData data;
/*     */   private FullConfig fullConfig;
/*     */   private final TrialSpawner trialSpawner;
/*     */   private EntityDetector entityDetector;
/*     */   private final EntityDetector.Selector entitySelector;
/*     */   private boolean forceActivate;
/*     */   private boolean ominous;
/*     */   
/*     */   public TrialSpawnerLogic(FullConfig fullConfig, TrialSpawner trialSpawner, EntityDetector entityDetector, EntityDetector.Selector entitySelector) {
/*  73 */     this.data = new TrialSpawnerData(); this.fullConfig = fullConfig;
/*  74 */     this.trialSpawner = trialSpawner;
/*  75 */     this.entityDetector = entityDetector;
/*  76 */     this.entitySelector = entitySelector;
/*     */   }
/*     */   
/*     */   public TrialSpawnerConfig getConfig() {
/*  80 */     return this.ominous ? (TrialSpawnerConfig)this.fullConfig.ominous().value() : (TrialSpawnerConfig)this.fullConfig.normal.value();
/*     */   }
/*     */   
/*     */   public TrialSpawnerConfig getNormalConfig() {
/*  84 */     return (TrialSpawnerConfig)this.fullConfig.normal.value();
/*     */   }
/*     */   
/*     */   public TrialSpawnerConfig getOminousConfig() {
/*  88 */     return (TrialSpawnerConfig)this.fullConfig.ominous.value();
/*     */   }
/*     */   
/*     */   public void readData(ReadView view) {
/*  92 */     Objects.requireNonNull(this.data); view.read(TrialSpawnerData.Packed.CODEC).ifPresent(this.data::unpack);
/*  93 */     this.fullConfig = view.read(FullConfig.CODEC).orElse(FullConfig.DEFAULT);
/*     */   }
/*     */   
/*     */   public void writeData(WriteView view) {
/*  97 */     view.put(TrialSpawnerData.Packed.CODEC, this.data.pack());
/*  98 */     view.put(FullConfig.CODEC, this.fullConfig);
/*     */   }
/*     */   
/*     */   public void setOminous(ServerWorld world, BlockPos pos) {
/* 102 */     world.setBlockState(pos, (BlockState)world.getBlockState(pos).with((Property)TrialSpawnerBlock.OMINOUS, Boolean.valueOf(true)), 3);
/* 103 */     world.syncWorldEvent(3020, pos, 1);
/* 104 */     this.ominous = true;
/* 105 */     this.data.resetAndClearMobs(this, world);
/*     */   }
/*     */   
/*     */   public void setNotOminous(ServerWorld world, BlockPos pos) {
/* 109 */     world.setBlockState(pos, (BlockState)world.getBlockState(pos).with((Property)TrialSpawnerBlock.OMINOUS, Boolean.valueOf(false)), 3);
/* 110 */     this.ominous = false;
/*     */   }
/*     */   
/*     */   public boolean isOminous() {
/* 114 */     return this.ominous;
/*     */   }
/*     */   
/*     */   public int getCooldownLength() {
/* 118 */     return this.fullConfig.targetCooldownLength;
/*     */   }
/*     */   
/*     */   public int getDetectionRadius() {
/* 122 */     return this.fullConfig.requiredPlayerRange;
/*     */   }
/*     */   
/*     */   public TrialSpawnerState getSpawnerState() {
/* 126 */     return this.trialSpawner.getSpawnerState();
/*     */   }
/*     */   
/*     */   public TrialSpawnerData getData() {
/* 130 */     return this.data;
/*     */   }
/*     */   
/*     */   public void setSpawnerState(World world, TrialSpawnerState spawnerState) {
/* 134 */     this.trialSpawner.setSpawnerState(world, spawnerState);
/*     */   }
/*     */   
/*     */   public void updateListeners() {
/* 138 */     this.trialSpawner.updateListeners();
/*     */   }
/*     */   
/*     */   public EntityDetector getEntityDetector() {
/* 142 */     return this.entityDetector;
/*     */   }
/*     */   
/*     */   public EntityDetector.Selector getEntitySelector() {
/* 146 */     return this.entitySelector;
/*     */   }
/*     */   
/*     */   public boolean canActivate(ServerWorld world) {
/* 150 */     if (this.forceActivate) {
/* 151 */       return true;
/*     */     }
/* 153 */     return (world.getDifficulty() == Difficulty.PEACEFUL) ? false : world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING);
/*     */   }
/*     */   
/*     */   public Optional<UUID> trySpawnMob(ServerWorld world, BlockPos pos)
/*     */   {
/* 158 */     Random random = world.getRandom();
/* 159 */     MobSpawnerEntry mobSpawnerEntry = this.data.getSpawnData(this, world.getRandom());
/*     */ 
/*     */     
/* 162 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(() -> "spawner@" + String.valueOf(blockPos), LOGGER); 
/* 163 */     try { ReadView readView = NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)world.getRegistryManager(), mobSpawnerEntry.entity());
/* 164 */       Optional<EntityType<?>> optional = EntityType.fromData(readView);
/* 165 */       if (optional.isEmpty()) {
/* 166 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 169 */       Vec3d vec3d = readView.read("Pos", Vec3d.CODEC).orElseGet(() -> {
/*     */             TrialSpawnerConfig trialSpawnerConfig = getConfig();
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             return new Vec3d(blockPos.getX() + (random.nextDouble() - random.nextDouble()) * trialSpawnerConfig.spawnRange() + 0.5D, (blockPos.getY() + random.nextInt(3) - 1), blockPos.getZ() + (random.nextDouble() - random.nextDouble()) * trialSpawnerConfig.spawnRange() + 0.5D);
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 180 */       if (!world.isSpaceEmpty(((EntityType)optional.get()).getSpawnBox(vec3d.x, vec3d.y, vec3d.z))) {
/* 181 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 184 */       if (!hasLineOfSight((World)world, pos.toCenterPos(), vec3d)) {
/* 185 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 188 */       BlockPos blockPos = BlockPos.ofFloored((Position)vec3d);
/* 189 */       if (!SpawnRestriction.canSpawn(optional.get(), (ServerWorldAccess)world, SpawnReason.TRIAL_SPAWNER, blockPos, world.getRandom())) {
/* 190 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 193 */       if (mobSpawnerEntry.getCustomSpawnRules().isPresent()) {
/* 194 */         MobSpawnerEntry.CustomSpawnRules customSpawnRules = mobSpawnerEntry.getCustomSpawnRules().get();
/* 195 */         if (!customSpawnRules.canSpawn(blockPos, world)) {
/* 196 */           Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */         } 
/*     */       } 
/*     */       
/* 200 */       Entity entity = EntityType.loadEntityWithPassengers(readView, (World)world, SpawnReason.TRIAL_SPAWNER, entity -> {
/*     */             entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, random.nextFloat() * 360.0F, 0.0F);
/*     */             return entity;
/*     */           });
/* 204 */       if (entity == null) {
/* 205 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 208 */       if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 209 */         if (!mobEntity.canSpawn((WorldView)world)) {
/* 210 */           Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */         } 
/*     */         
/* 213 */         boolean bl = (mobSpawnerEntry.getNbt().getSize() == 1 && mobSpawnerEntry.getNbt().getString("id").isPresent());
/* 214 */         if (bl) {
/* 215 */           mobEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(mobEntity.getBlockPos()), SpawnReason.TRIAL_SPAWNER, null);
/*     */         }
/*     */         
/* 218 */         mobEntity.setPersistent();
/* 219 */         Objects.requireNonNull(mobEntity); mobSpawnerEntry.getEquipment().ifPresent(mobEntity::setEquipmentFromTable); }
/*     */ 
/*     */       
/* 222 */       if (!world.spawnNewEntityAndPassengers(entity)) {
/* 223 */         Optional<?> optional2 = Optional.empty(); logging.close(); return (Optional)optional2;
/*     */       } 
/*     */       
/* 226 */       Type type = this.ominous ? Type.OMINOUS : Type.NORMAL;
/* 227 */       world.syncWorldEvent(3011, pos, type.getIndex());
/* 228 */       world.syncWorldEvent(3012, blockPos, type.getIndex());
/* 229 */       world.emitGameEvent(entity, (RegistryEntry)GameEvent.ENTITY_PLACE, blockPos);
/*     */ 
/*     */ 
/*     */       
/* 233 */       Optional<UUID> optional1 = Optional.of(entity.getUuid()); logging.close(); return optional1; }
/*     */     catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 237 */      } public void ejectLootTable(ServerWorld world, BlockPos pos, RegistryKey<LootTable> lootTable) { LootTable lootTable2 = world.getServer().getReloadableRegistries().getLootTable(lootTable);
/* 238 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).build(LootContextTypes.EMPTY);
/* 239 */     ObjectArrayList<ItemStack> objectArrayList = lootTable2.generateLoot(lootWorldContext);
/* 240 */     if (!objectArrayList.isEmpty()) {
/* 241 */       for (ObjectListIterator<ItemStack> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { ItemStack itemStack = objectListIterator.next();
/* 242 */         ItemDispenserBehavior.spawnItem((World)world, itemStack, 2, Direction.UP, (Position)Vec3d.ofBottomCenter((Vec3i)pos).offset(Direction.UP, 1.2D)); }
/*     */ 
/*     */       
/* 245 */       world.syncWorldEvent(3014, pos, 0);
/*     */     }  }
/*     */ 
/*     */   
/*     */   public void tickClient(World world, BlockPos pos, boolean ominous) {
/* 250 */     TrialSpawnerState trialSpawnerState = getSpawnerState();
/* 251 */     trialSpawnerState.emitParticles(world, pos, ominous);
/* 252 */     if (trialSpawnerState.doesDisplayRotate()) {
/* 253 */       double d = Math.max(0L, this.data.nextMobSpawnsAt - world.getTime());
/* 254 */       this.data.lastDisplayEntityRotation = this.data.displayEntityRotation;
/* 255 */       this.data.displayEntityRotation = (this.data.displayEntityRotation + trialSpawnerState.getDisplayRotationSpeed() / (d + 200.0D)) % 360.0D;
/*     */     } 
/*     */     
/* 258 */     if (trialSpawnerState.playsSound()) {
/* 259 */       Random random = world.getRandom();
/* 260 */       if (random.nextFloat() <= 0.02F) {
/* 261 */         SoundEvent soundEvent = ominous ? SoundEvents.BLOCK_TRIAL_SPAWNER_AMBIENT_OMINOUS : SoundEvents.BLOCK_TRIAL_SPAWNER_AMBIENT;
/* 262 */         world.playSoundAtBlockCenterClient(pos, soundEvent, SoundCategory.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void tickServer(ServerWorld world, BlockPos pos, boolean ominous) {
/* 268 */     this.ominous = ominous;
/* 269 */     TrialSpawnerState trialSpawnerState = getSpawnerState();
/* 270 */     if (this.data.spawnedMobsAlive.removeIf(uuid -> shouldRemoveMobFromData(serverWorld, blockPos, uuid))) {
/* 271 */       this.data.nextMobSpawnsAt = world.getTime() + getConfig().ticksBetweenSpawn();
/*     */     }
/*     */     
/* 274 */     TrialSpawnerState trialSpawnerState2 = trialSpawnerState.tick(pos, this, world);
/* 275 */     if (trialSpawnerState2 != trialSpawnerState) {
/* 276 */       setSpawnerState((World)world, trialSpawnerState2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean shouldRemoveMobFromData(ServerWorld world, BlockPos pos, UUID uuid) {
/* 281 */     Entity entity = world.getEntity(uuid);
/* 282 */     return (entity == null || 
/* 283 */       !entity.isAlive() || 
/* 284 */       !entity.getWorld().getRegistryKey().equals(world.getRegistryKey()) || entity
/* 285 */       .getBlockPos().getSquaredDistance((Vec3i)pos) > MAX_ENTITY_DISTANCE_SQUARED);
/*     */   }
/*     */   
/*     */   private static boolean hasLineOfSight(World world, Vec3d spawnerPos, Vec3d spawnPos) {
/* 289 */     BlockHitResult blockHitResult = world.raycast(new RaycastContext(spawnPos, spawnerPos, RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, ShapeContext.absent()));
/*     */ 
/*     */     
/* 292 */     return (blockHitResult.getBlockPos().equals(BlockPos.ofFloored((Position)spawnerPos)) || blockHitResult.getType() == HitResult.Type.MISS);
/*     */   }
/*     */   
/*     */   public static void addMobSpawnParticles(World world, BlockPos pos, Random random, SimpleParticleType particle) {
/* 296 */     for (int i = 0; i < 20; i++) {
/* 297 */       double d = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 298 */       double e = pos.getY() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 299 */       double f = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 300 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, 0.0D, 0.0D, 0.0D);
/* 301 */       world.addParticleClient((ParticleEffect)particle, d, e, f, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addTrialOmenParticles(World world, BlockPos pos, Random random) {
/* 306 */     for (int i = 0; i < 20; i++) {
/* 307 */       double d = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 308 */       double e = pos.getY() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 309 */       double f = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 2.0D;
/* 310 */       double g = random.nextGaussian() * 0.02D;
/* 311 */       double h = random.nextGaussian() * 0.02D;
/* 312 */       double j = random.nextGaussian() * 0.02D;
/* 313 */       world.addParticleClient((ParticleEffect)ParticleTypes.TRIAL_OMEN, d, e, f, g, h, j);
/* 314 */       world.addParticleClient((ParticleEffect)ParticleTypes.SOUL_FIRE_FLAME, d, e, f, g, h, j);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addDetectionParticles(World world, BlockPos pos, Random random, int playerCount, ParticleEffect particle) {
/* 319 */     for (int i = 0; i < 30 + Math.min(playerCount, 10) * 5; i++) {
/* 320 */       double d = (2.0F * random.nextFloat() - 1.0F) * 0.65D;
/* 321 */       double e = (2.0F * random.nextFloat() - 1.0F) * 0.65D;
/* 322 */       double f = pos.getX() + 0.5D + d;
/* 323 */       double g = pos.getY() + 0.1D + random.nextFloat() * 0.8D;
/* 324 */       double h = pos.getZ() + 0.5D + e;
/* 325 */       world.addParticleClient(particle, f, g, h, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addEjectItemParticles(World world, BlockPos pos, Random random) {
/* 330 */     for (int i = 0; i < 20; i++) {
/* 331 */       double d = pos.getX() + 0.4D + random.nextDouble() * 0.2D;
/* 332 */       double e = pos.getY() + 0.4D + random.nextDouble() * 0.2D;
/* 333 */       double f = pos.getZ() + 0.4D + random.nextDouble() * 0.2D;
/* 334 */       double g = random.nextGaussian() * 0.02D;
/* 335 */       double h = random.nextGaussian() * 0.02D;
/* 336 */       double j = random.nextGaussian() * 0.02D;
/* 337 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMALL_FLAME, d, e, f, g, h, j * 0.25D);
/* 338 */       world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, g, h, j);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setEntityType(EntityType<?> entityType, World world) {
/* 343 */     this.data.reset();
/* 344 */     this.fullConfig = this.fullConfig.withEntityType(entityType);
/* 345 */     setSpawnerState(world, TrialSpawnerState.INACTIVE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   @VisibleForTesting
/*     */   public void setEntityDetector(EntityDetector detector) {
/* 353 */     this.entityDetector = detector;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   @VisibleForTesting
/*     */   public void forceActivate() {
/* 361 */     this.forceActivate = true;
/*     */   }
/*     */   public static final class FullConfig extends Record { final RegistryEntry<TrialSpawnerConfig> normal;
/*     */     final RegistryEntry<TrialSpawnerConfig> ominous;
/*     */     final int targetCooldownLength;
/*     */     final int requiredPlayerRange;
/*     */     public static final MapCodec<FullConfig> CODEC;
/* 368 */     public static final FullConfig DEFAULT = new FullConfig(RegistryEntry.of(TrialSpawnerConfig.DEFAULT), RegistryEntry.of(TrialSpawnerConfig.DEFAULT), 36000, 14); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TrialSpawnerConfig.ENTRY_CODEC.optionalFieldOf("normal_config", RegistryEntry.of(TrialSpawnerConfig.DEFAULT)).forGetter(FullConfig::normal), (App)TrialSpawnerConfig.ENTRY_CODEC.optionalFieldOf("ominous_config", RegistryEntry.of(TrialSpawnerConfig.DEFAULT)).forGetter(FullConfig::ominous), (App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("target_cooldown_length", Integer.valueOf(36000)).forGetter(FullConfig::targetCooldownLength), (App)Codec.intRange(1, 128).optionalFieldOf("required_player_range", Integer.valueOf(14)).forGetter(FullConfig::requiredPlayerRange)).apply((Applicative)instance, FullConfig::new)); }
/*     */     public int requiredPlayerRange() { return this.requiredPlayerRange; }
/*     */     public int targetCooldownLength() { return this.targetCooldownLength; }
/*     */     public RegistryEntry<TrialSpawnerConfig> ominous() { return this.ominous; }
/*     */     public RegistryEntry<TrialSpawnerConfig> normal() {
/*     */       return this.normal;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/spawner/TrialSpawnerLogic$FullConfig;
/*     */     } public FullConfig(RegistryEntry<TrialSpawnerConfig> registryEntry, RegistryEntry<TrialSpawnerConfig> registryEntry2, int i, int j) {
/*     */       this.normal = registryEntry;
/*     */       this.ominous = registryEntry2;
/*     */       this.targetCooldownLength = i;
/*     */       this.requiredPlayerRange = j;
/* 385 */     } public FullConfig withEntityType(EntityType<?> entityType) { return new FullConfig(
/* 386 */           RegistryEntry.of(((TrialSpawnerConfig)this.normal.value()).withSpawnPotential(entityType)), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 418 */           RegistryEntry.of(((TrialSpawnerConfig)this.ominous.value()).withSpawnPotential(entityType)), this.targetCooldownLength, this.requiredPlayerRange); } } public static interface TrialSpawner { void setSpawnerState(World param1World, TrialSpawnerState param1TrialSpawnerState); TrialSpawnerState getSpawnerState(); void updateListeners(); } public enum Type { public int getIndex() { return ordinal(); }
/*     */ 
/*     */     
/*     */     NORMAL((String)ParticleTypes.FLAME),
/*     */     OMINOUS((String)ParticleTypes.SOUL_FIRE_FLAME);
/*     */     public final SimpleParticleType particle;
/*     */     
/*     */     Type(SimpleParticleType particle) {
/*     */       this.particle = particle;
/*     */     }
/*     */     
/*     */     public static Type fromIndex(int index) {
/*     */       Type[] types = values();
/*     */       return (index > types.length || index < 0) ? NORMAL : types[index];
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerLogic.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */