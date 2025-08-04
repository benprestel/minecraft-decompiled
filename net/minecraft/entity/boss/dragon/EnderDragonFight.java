/*     */ package net.minecraft.entity.boss.dragon;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ContiguousSet;
/*     */ import com.google.common.collect.DiscreteDomain;
/*     */ import com.google.common.collect.Range;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.BlockPattern;
/*     */ import net.minecraft.block.pattern.BlockPatternBuilder;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.boss.BossBar;
/*     */ import net.minecraft.entity.boss.ServerBossBar;
/*     */ import net.minecraft.entity.boss.dragon.phase.PhaseType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*     */ import net.minecraft.predicate.block.BlockPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ChunkLevelType;
/*     */ import net.minecraft.server.world.ChunkTicketType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.EndConfiguredFeatures;
/*     */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*     */ import net.minecraft.world.gen.feature.EndSpikeFeature;
/*     */ import net.minecraft.world.gen.feature.FeatureConfig;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class EnderDragonFight {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int CHECK_DRAGON_SEEN_INTERVAL = 1200;
/*     */   private static final int CRYSTAL_COUNTING_INTERVAL = 100;
/*     */   public static final int field_31445 = 20;
/*     */   private static final int ISLAND_SIZE = 8;
/*     */   public static final int field_31441 = 9;
/*     */   private static final int PLAYER_COUNTING_INTERVAL = 20;
/*     */   private static final int field_31448 = 96;
/*     */   public static final int SPAWN_Y = 128;
/*     */   private final Predicate<Entity> showBossBarPredicate;
/*     */   private final ServerBossBar bossBar;
/*     */   private final ServerWorld world;
/*     */   private final BlockPos origin;
/*     */   private final ObjectArrayList<Integer> gateways;
/*     */   private final BlockPattern endPortalPattern;
/*     */   private int dragonSeenTimer;
/*     */   private int endCrystalsAlive;
/*     */   private int crystalCountTimer;
/*     */   private int playerUpdateTimer;
/*     */   private boolean dragonKilled;
/*     */   private boolean previouslyKilled;
/*     */   private boolean skipChunksLoadedCheck;
/*     */   @Nullable
/*     */   private UUID dragonUuid;
/*     */   private boolean doLegacyCheck;
/*     */   @Nullable
/*     */   private BlockPos exitPortalLocation;
/*     */   @Nullable
/*     */   private EnderDragonSpawnState dragonSpawnState;
/*     */   private int spawnStateTimer;
/*     */   @Nullable
/*     */   private List<EndCrystalEntity> crystals;
/*     */   
/*     */   public EnderDragonFight(ServerWorld world, long gatewaysSeed, Data data) {
/* 102 */     this(world, gatewaysSeed, data, BlockPos.ORIGIN);
/*     */   }
/*     */   
/*     */   public EnderDragonFight(ServerWorld world, long gatewaysSeed, Data data, BlockPos origin) {
/* 106 */     this.bossBar = (ServerBossBar)(new ServerBossBar((Text)Text.translatable("entity.minecraft.ender_dragon"), BossBar.Color.PINK, BossBar.Style.PROGRESS)).setDragonMusic(true).setThickenFog(true); this.gateways = new ObjectArrayList(); this.playerUpdateTimer = 21; this.skipChunksLoadedCheck = false; this.doLegacyCheck = true; this.world = world;
/* 107 */     this.origin = origin;
/* 108 */     this.showBossBarPredicate = EntityPredicates.VALID_ENTITY.and(EntityPredicates.maxDistance(origin.getX(), (128 + origin.getY()), origin.getZ(), 192.0D));
/* 109 */     this.doLegacyCheck = data.needsStateScanning;
/* 110 */     this.dragonUuid = data.dragonUUID.orElse(null);
/* 111 */     this.dragonKilled = data.dragonKilled;
/* 112 */     this.previouslyKilled = data.previouslyKilled;
/* 113 */     if (data.isRespawning) {
/* 114 */       this.dragonSpawnState = EnderDragonSpawnState.START;
/*     */     }
/*     */     
/* 117 */     this.exitPortalLocation = data.exitPortalLocation.orElse(null);
/* 118 */     this.gateways.addAll(data.gateways.orElseGet(() -> {
/*     */             ObjectArrayList<Integer> objectArrayList = new ObjectArrayList((Collection)ContiguousSet.create(Range.closedOpen(Integer.valueOf(0), Integer.valueOf(20)), DiscreteDomain.integers()));
/*     */             Util.shuffle((List)objectArrayList, Random.create(l));
/*     */             return (List)objectArrayList;
/*     */           }));
/* 123 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 130 */       .endPortalPattern = BlockPatternBuilder.start().aisle(new String[] { "       ", "       ", "       ", "   #   ", "       ", "       ", "       " }).aisle(new String[] { "       ", "       ", "       ", "   #   ", "       ", "       ", "       " }).aisle(new String[] { "       ", "       ", "       ", "   #   ", "       ", "       ", "       " }).aisle(new String[] { "  ###  ", " #   # ", "#     #", "#  #  #", "#     #", " #   # ", "  ###  " }).aisle(new String[] { "       ", "  ###  ", " ##### ", " ##### ", " ##### ", "  ###  ", "       " }).where('#', CachedBlockPosition.matchesBlockState((Predicate)BlockPredicate.make(Blocks.BEDROCK))).build();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @VisibleForTesting
/*     */   public void setSkipChunksLoadedCheck() {
/* 136 */     this.skipChunksLoadedCheck = true;
/*     */   }
/*     */   
/*     */   public Data toData() {
/* 140 */     return new Data(this.doLegacyCheck, this.dragonKilled, this.previouslyKilled, false, 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 145 */         Optional.ofNullable(this.dragonUuid), 
/* 146 */         Optional.ofNullable(this.exitPortalLocation), 
/* 147 */         (Optional)Optional.of(this.gateways));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 152 */     this.bossBar.setVisible(!this.dragonKilled);
/* 153 */     if (++this.playerUpdateTimer >= 20) {
/* 154 */       updatePlayers();
/* 155 */       this.playerUpdateTimer = 0;
/*     */     } 
/*     */     
/* 158 */     if (!this.bossBar.getPlayers().isEmpty()) {
/* 159 */       this.world.getChunkManager().addTicket(ChunkTicketType.DRAGON, new ChunkPos(0, 0), 9);
/* 160 */       boolean bl = areChunksLoaded();
/* 161 */       if (this.doLegacyCheck && bl) {
/* 162 */         convertFromLegacy();
/* 163 */         this.doLegacyCheck = false;
/*     */       } 
/*     */       
/* 166 */       if (this.dragonSpawnState != null) {
/* 167 */         if (this.crystals == null && bl) {
/* 168 */           this.dragonSpawnState = null;
/* 169 */           respawnDragon();
/*     */         } 
/*     */         
/* 172 */         this.dragonSpawnState.run(this.world, this, this.crystals, this.spawnStateTimer++, this.exitPortalLocation);
/*     */       } 
/*     */       
/* 175 */       if (!this.dragonKilled) {
/* 176 */         if ((this.dragonUuid == null || ++this.dragonSeenTimer >= 1200) && bl) {
/* 177 */           checkDragonSeen();
/* 178 */           this.dragonSeenTimer = 0;
/*     */         } 
/*     */         
/* 181 */         if (++this.crystalCountTimer >= 100 && bl) {
/* 182 */           countAliveCrystals();
/* 183 */           this.crystalCountTimer = 0;
/*     */         } 
/*     */       } 
/*     */     } else {
/* 187 */       this.world.getChunkManager().removeTicket(ChunkTicketType.DRAGON, new ChunkPos(0, 0), 9);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void convertFromLegacy() {
/* 192 */     LOGGER.info("Scanning for legacy world dragon fight...");
/* 193 */     boolean bl = worldContainsEndPortal();
/* 194 */     if (bl) {
/* 195 */       LOGGER.info("Found that the dragon has been killed in this world already.");
/* 196 */       this.previouslyKilled = true;
/*     */     } else {
/* 198 */       LOGGER.info("Found that the dragon has not yet been killed in this world.");
/* 199 */       this.previouslyKilled = false;
/* 200 */       if (findEndPortal() == null) {
/* 201 */         generateEndPortal(false);
/*     */       }
/*     */     } 
/*     */     
/* 205 */     List<? extends EnderDragonEntity> list = this.world.getAliveEnderDragons();
/* 206 */     if (list.isEmpty()) {
/* 207 */       this.dragonKilled = true;
/*     */     } else {
/* 209 */       EnderDragonEntity enderDragonEntity = list.get(0);
/* 210 */       this.dragonUuid = enderDragonEntity.getUuid();
/* 211 */       LOGGER.info("Found that there's a dragon still alive ({})", enderDragonEntity);
/* 212 */       this.dragonKilled = false;
/* 213 */       if (!bl) {
/* 214 */         LOGGER.info("But we didn't have a portal, let's remove it.");
/* 215 */         enderDragonEntity.discard();
/* 216 */         this.dragonUuid = null;
/*     */       } 
/*     */     } 
/*     */     
/* 220 */     if (!this.previouslyKilled && this.dragonKilled) {
/* 221 */       this.dragonKilled = false;
/*     */     }
/*     */   }
/*     */   
/*     */   private void checkDragonSeen() {
/* 226 */     List<? extends EnderDragonEntity> list = this.world.getAliveEnderDragons();
/* 227 */     if (list.isEmpty()) {
/* 228 */       LOGGER.debug("Haven't seen the dragon, respawning it");
/* 229 */       createDragon();
/*     */     } else {
/* 231 */       LOGGER.debug("Haven't seen our dragon, but found another one to use.");
/* 232 */       this.dragonUuid = ((EnderDragonEntity)list.get(0)).getUuid();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void setSpawnState(EnderDragonSpawnState spawnState) {
/* 237 */     if (this.dragonSpawnState == null) {
/* 238 */       throw new IllegalStateException("Dragon respawn isn't in progress, can't skip ahead in the animation.");
/*     */     }
/* 240 */     this.spawnStateTimer = 0;
/* 241 */     if (spawnState == EnderDragonSpawnState.END) {
/* 242 */       this.dragonSpawnState = null;
/* 243 */       this.dragonKilled = false;
/* 244 */       EnderDragonEntity enderDragonEntity = createDragon();
/* 245 */       if (enderDragonEntity != null) {
/* 246 */         for (ServerPlayerEntity serverPlayerEntity : this.bossBar.getPlayers()) {
/* 247 */           Criteria.SUMMONED_ENTITY.trigger(serverPlayerEntity, (Entity)enderDragonEntity);
/*     */         }
/*     */       }
/*     */     } else {
/* 251 */       this.dragonSpawnState = spawnState;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean worldContainsEndPortal() {
/* 257 */     for (int i = -8; i <= 8; i++) {
/* 258 */       for (int j = -8; j <= 8; j++) {
/* 259 */         WorldChunk worldChunk = this.world.getChunk(i, j);
/*     */         
/* 261 */         for (BlockEntity blockEntity : worldChunk.getBlockEntities().values()) {
/* 262 */           if (blockEntity instanceof net.minecraft.block.entity.EndPortalBlockEntity) {
/* 263 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 269 */     return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockPattern.Result findEndPortal() {
/* 274 */     ChunkPos chunkPos = new ChunkPos(this.origin);
/*     */     
/* 276 */     for (int i = -8 + chunkPos.x; i <= 8 + chunkPos.x; i++) {
/* 277 */       for (int m = -8 + chunkPos.z; m <= 8 + chunkPos.z; m++) {
/* 278 */         WorldChunk worldChunk = this.world.getChunk(i, m);
/*     */         
/* 280 */         for (BlockEntity blockEntity : worldChunk.getBlockEntities().values()) {
/* 281 */           if (blockEntity instanceof net.minecraft.block.entity.EndPortalBlockEntity) {
/* 282 */             BlockPattern.Result result = this.endPortalPattern.searchAround((WorldView)this.world, blockEntity.getPos());
/* 283 */             if (result != null) {
/* 284 */               BlockPos blockPos = result.translate(3, 3, 3).getBlockPos();
/* 285 */               if (this.exitPortalLocation == null) {
/* 286 */                 this.exitPortalLocation = blockPos;
/*     */               }
/*     */               
/* 289 */               return result;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 296 */     BlockPos blockPos2 = EndPortalFeature.offsetOrigin(this.origin);
/* 297 */     int j = this.world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, blockPos2).getY();
/*     */     
/* 299 */     for (int k = j; k >= this.world.getBottomY(); k--) {
/* 300 */       BlockPattern.Result result2 = this.endPortalPattern.searchAround((WorldView)this.world, new BlockPos(blockPos2.getX(), k, blockPos2.getZ()));
/* 301 */       if (result2 != null) {
/* 302 */         if (this.exitPortalLocation == null) {
/* 303 */           this.exitPortalLocation = result2.translate(3, 3, 3).getBlockPos();
/*     */         }
/*     */         
/* 306 */         return result2;
/*     */       } 
/*     */     } 
/*     */     
/* 310 */     return null;
/*     */   }
/*     */   
/*     */   private boolean areChunksLoaded() {
/* 314 */     if (this.skipChunksLoadedCheck) {
/* 315 */       return true;
/*     */     }
/* 317 */     ChunkPos chunkPos = new ChunkPos(this.origin);
/*     */     
/* 319 */     for (int i = -8 + chunkPos.x; i <= 8 + chunkPos.x; i++) {
/* 320 */       for (int j = 8 + chunkPos.z; j <= 8 + chunkPos.z; j++) {
/* 321 */         Chunk chunk = this.world.getChunk(i, j, ChunkStatus.FULL, false);
/* 322 */         if (!(chunk instanceof WorldChunk)) {
/* 323 */           return false;
/*     */         }
/*     */         
/* 326 */         ChunkLevelType chunkLevelType = ((WorldChunk)chunk).getLevelType();
/* 327 */         if (!chunkLevelType.isAfter(ChunkLevelType.BLOCK_TICKING)) {
/* 328 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 333 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePlayers() {
/* 338 */     Set<ServerPlayerEntity> set = Sets.newHashSet();
/*     */     
/* 340 */     for (ServerPlayerEntity serverPlayerEntity : this.world.getPlayers(this.showBossBarPredicate)) {
/* 341 */       this.bossBar.addPlayer(serverPlayerEntity);
/* 342 */       set.add(serverPlayerEntity);
/*     */     } 
/*     */     
/* 345 */     Set<ServerPlayerEntity> set2 = Sets.newHashSet(this.bossBar.getPlayers());
/* 346 */     set2.removeAll(set);
/*     */     
/* 348 */     for (ServerPlayerEntity serverPlayerEntity2 : set2) {
/* 349 */       this.bossBar.removePlayer(serverPlayerEntity2);
/*     */     }
/*     */   }
/*     */   
/*     */   private void countAliveCrystals() {
/* 354 */     this.crystalCountTimer = 0;
/* 355 */     this.endCrystalsAlive = 0;
/*     */     
/* 357 */     for (EndSpikeFeature.Spike spike : EndSpikeFeature.getSpikes((StructureWorldAccess)this.world)) {
/* 358 */       this.endCrystalsAlive += this.world.getNonSpectatingEntities(EndCrystalEntity.class, spike.getBoundingBox()).size();
/*     */     }
/*     */     
/* 361 */     LOGGER.debug("Found {} end crystals still alive", Integer.valueOf(this.endCrystalsAlive));
/*     */   }
/*     */   
/*     */   public void dragonKilled(EnderDragonEntity dragon) {
/* 365 */     if (dragon.getUuid().equals(this.dragonUuid)) {
/* 366 */       this.bossBar.setPercent(0.0F);
/* 367 */       this.bossBar.setVisible(false);
/* 368 */       generateEndPortal(true);
/* 369 */       generateNewEndGateway();
/* 370 */       if (!this.previouslyKilled) {
/* 371 */         this.world.setBlockState(this.world.getTopPosition(Heightmap.Type.MOTION_BLOCKING, EndPortalFeature.offsetOrigin(this.origin)), Blocks.DRAGON_EGG.getDefaultState());
/*     */       }
/*     */ 
/*     */       
/* 375 */       this.previouslyKilled = true;
/* 376 */       this.dragonKilled = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @VisibleForTesting
/*     */   public void clearGatewaysList() {
/* 383 */     this.gateways.clear();
/*     */   }
/*     */   
/*     */   private void generateNewEndGateway() {
/* 387 */     if (this.gateways.isEmpty())
/* 388 */       return;  int i = ((Integer)this.gateways.remove(this.gateways.size() - 1)).intValue();
/* 389 */     int j = MathHelper.floor(96.0D * Math.cos(2.0D * (-3.141592653589793D + 0.15707963267948966D * i)));
/* 390 */     int k = MathHelper.floor(96.0D * Math.sin(2.0D * (-3.141592653589793D + 0.15707963267948966D * i)));
/* 391 */     generateEndGateway(new BlockPos(j, 75, k));
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateEndGateway(BlockPos pos) {
/* 396 */     this.world.syncWorldEvent(3000, pos, 0);
/* 397 */     this.world.getRegistryManager().getOptional(RegistryKeys.CONFIGURED_FEATURE)
/*     */ 
/*     */       
/* 400 */       .flatMap(registry -> registry.getOptional(EndConfiguredFeatures.END_GATEWAY_DELAYED))
/* 401 */       .ifPresent(reference -> ((ConfiguredFeature)reference.value()).generate((StructureWorldAccess)this.world, this.world.getChunkManager().getChunkGenerator(), Random.create(), blockPos));
/*     */   }
/*     */   
/*     */   private void generateEndPortal(boolean previouslyKilled) {
/* 405 */     EndPortalFeature endPortalFeature = new EndPortalFeature(previouslyKilled);
/* 406 */     if (this.exitPortalLocation == null) {
/* 407 */       this.exitPortalLocation = this.world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.origin)).down();
/*     */       
/* 409 */       while (this.world.getBlockState(this.exitPortalLocation).isOf(Blocks.BEDROCK) && this.exitPortalLocation.getY() > 63) {
/* 410 */         this.exitPortalLocation = this.exitPortalLocation.down();
/*     */       }
/*     */       
/* 413 */       this.exitPortalLocation = this.exitPortalLocation.withY(Math.max(this.world.getBottomY() + 1, this.exitPortalLocation.getY()));
/*     */     } 
/*     */     
/* 416 */     if (endPortalFeature.generateIfValid((FeatureConfig)FeatureConfig.DEFAULT, (StructureWorldAccess)this.world, this.world.getChunkManager().getChunkGenerator(), Random.create(), this.exitPortalLocation)) {
/*     */ 
/*     */       
/* 419 */       int i = MathHelper.ceilDiv(4, 16);
/* 420 */       (this.world.getChunkManager()).chunkLoadingManager.forceLighting(new ChunkPos(this.exitPortalLocation), i);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private EnderDragonEntity createDragon() {
/* 426 */     this.world.getWorldChunk(new BlockPos(this.origin.getX(), 128 + this.origin.getY(), this.origin.getZ()));
/* 427 */     EnderDragonEntity enderDragonEntity = (EnderDragonEntity)EntityType.ENDER_DRAGON.create((World)this.world, SpawnReason.EVENT);
/* 428 */     if (enderDragonEntity != null) {
/* 429 */       enderDragonEntity.setFight(this);
/* 430 */       enderDragonEntity.setFightOrigin(this.origin);
/* 431 */       enderDragonEntity.getPhaseManager().setPhase(PhaseType.HOLDING_PATTERN);
/* 432 */       enderDragonEntity.refreshPositionAndAngles(this.origin.getX(), (128 + this.origin.getY()), this.origin.getZ(), this.world.random.nextFloat() * 360.0F, 0.0F);
/* 433 */       this.world.spawnEntity((Entity)enderDragonEntity);
/* 434 */       this.dragonUuid = enderDragonEntity.getUuid();
/*     */     } 
/*     */     
/* 437 */     return enderDragonEntity;
/*     */   }
/*     */   
/*     */   public void updateFight(EnderDragonEntity dragon) {
/* 441 */     if (dragon.getUuid().equals(this.dragonUuid)) {
/* 442 */       this.bossBar.setPercent(dragon.getHealth() / dragon.getMaxHealth());
/* 443 */       this.dragonSeenTimer = 0;
/* 444 */       if (dragon.hasCustomName()) {
/* 445 */         this.bossBar.setName(dragon.getDisplayName());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getAliveEndCrystals() {
/* 451 */     return this.endCrystalsAlive;
/*     */   }
/*     */   
/*     */   public void crystalDestroyed(EndCrystalEntity enderCrystal, DamageSource source) {
/* 455 */     if (this.dragonSpawnState != null && this.crystals.contains(enderCrystal)) {
/* 456 */       LOGGER.debug("Aborting respawn sequence");
/* 457 */       this.dragonSpawnState = null;
/* 458 */       this.spawnStateTimer = 0;
/* 459 */       resetEndCrystals();
/* 460 */       generateEndPortal(true);
/*     */     } else {
/* 462 */       countAliveCrystals();
/* 463 */       Entity entity = this.world.getEntity(this.dragonUuid); if (entity instanceof EnderDragonEntity) { EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
/* 464 */         enderDragonEntity.crystalDestroyed(this.world, enderCrystal, enderCrystal.getBlockPos(), source); }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasPreviouslyKilled() {
/* 470 */     return this.previouslyKilled;
/*     */   }
/*     */   
/*     */   public void respawnDragon() {
/* 474 */     if (this.dragonKilled && this.dragonSpawnState == null) {
/* 475 */       BlockPos blockPos = this.exitPortalLocation;
/* 476 */       if (blockPos == null) {
/* 477 */         LOGGER.debug("Tried to respawn, but need to find the portal first.");
/* 478 */         BlockPattern.Result result = findEndPortal();
/* 479 */         if (result == null) {
/* 480 */           LOGGER.debug("Couldn't find a portal, so we made one.");
/* 481 */           generateEndPortal(true);
/*     */         } else {
/* 483 */           LOGGER.debug("Found the exit portal & saved its location for next time.");
/*     */         } 
/*     */         
/* 486 */         blockPos = this.exitPortalLocation;
/*     */       } 
/*     */       
/* 489 */       List<EndCrystalEntity> list = Lists.newArrayList();
/* 490 */       BlockPos blockPos2 = blockPos.up(1);
/*     */       
/* 492 */       for (Direction direction : Direction.Type.HORIZONTAL) {
/* 493 */         List<EndCrystalEntity> list2 = this.world.getNonSpectatingEntities(EndCrystalEntity.class, new Box(blockPos2.offset(direction, 2)));
/* 494 */         if (list2.isEmpty()) {
/*     */           return;
/*     */         }
/*     */         
/* 498 */         list.addAll(list2);
/*     */       } 
/*     */       
/* 501 */       LOGGER.debug("Found all crystals, respawning dragon.");
/* 502 */       respawnDragon(list);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void respawnDragon(List<EndCrystalEntity> crystals) {
/* 507 */     if (this.dragonKilled && this.dragonSpawnState == null) {
/* 508 */       for (BlockPattern.Result result = findEndPortal(); result != null; result = findEndPortal()) {
/* 509 */         for (int i = 0; i < this.endPortalPattern.getWidth(); i++) {
/* 510 */           for (int j = 0; j < this.endPortalPattern.getHeight(); j++) {
/* 511 */             for (int k = 0; k < this.endPortalPattern.getDepth(); k++) {
/* 512 */               CachedBlockPosition cachedBlockPosition = result.translate(i, j, k);
/* 513 */               if (cachedBlockPosition.getBlockState().isOf(Blocks.BEDROCK) || cachedBlockPosition.getBlockState().isOf(Blocks.END_PORTAL)) {
/* 514 */                 this.world.setBlockState(cachedBlockPosition.getBlockPos(), Blocks.END_STONE.getDefaultState());
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 521 */       this.dragonSpawnState = EnderDragonSpawnState.START;
/* 522 */       this.spawnStateTimer = 0;
/* 523 */       generateEndPortal(false);
/* 524 */       this.crystals = crystals;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void resetEndCrystals() {
/* 529 */     for (EndSpikeFeature.Spike spike : EndSpikeFeature.getSpikes((StructureWorldAccess)this.world)) {
/* 530 */       List<EndCrystalEntity> list = this.world.getNonSpectatingEntities(EndCrystalEntity.class, spike.getBoundingBox()); for (EndCrystalEntity endCrystalEntity : list) {
/* 531 */         endCrystalEntity.setInvulnerable(false);
/* 532 */         endCrystalEntity.setBeamTarget(null);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public static final class Data extends Record { final boolean needsStateScanning; final boolean dragonKilled; final boolean previouslyKilled; final boolean isRespawning; final Optional<UUID> dragonUUID; final Optional<BlockPos> exitPortalLocation; final Optional<List<Integer>> gateways; public static final Codec<Data> CODEC;
/*     */     public Data(boolean bl, boolean bl2, boolean bl3, boolean bl4, Optional<UUID> optional, Optional<BlockPos> optional2, Optional<List<Integer>> optional3) {
/*     */       this.needsStateScanning = bl;
/*     */       this.dragonKilled = bl2;
/*     */       this.previouslyKilled = bl3;
/*     */       this.isRespawning = bl4;
/*     */       this.dragonUUID = optional;
/*     */       this.exitPortalLocation = optional2;
/*     */       this.gateways = optional3;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;
/*     */     }
/* 552 */     public static final Data DEFAULT = new Data(true, false, false, false, Optional.empty(), Optional.empty(), Optional.empty()); public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/boss/dragon/EnderDragonFight$Data;
/* 552 */       //   0	8	1	object	Ljava/lang/Object; } public boolean needsStateScanning() { return this.needsStateScanning; } public boolean dragonKilled() { return this.dragonKilled; } public boolean previouslyKilled() { return this.previouslyKilled; } public boolean isRespawning() { return this.isRespawning; } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.fieldOf("NeedsStateScanning").orElse(Boolean.valueOf(true)).forGetter(Data::needsStateScanning), (App)Codec.BOOL.fieldOf("DragonKilled").orElse(Boolean.valueOf(false)).forGetter(Data::dragonKilled), (App)Codec.BOOL.fieldOf("PreviouslyKilled").orElse(Boolean.valueOf(false)).forGetter(Data::previouslyKilled), (App)Codec.BOOL.lenientOptionalFieldOf("IsRespawning", Boolean.valueOf(false)).forGetter(Data::isRespawning), (App)Uuids.INT_STREAM_CODEC.lenientOptionalFieldOf("Dragon").forGetter(Data::dragonUUID), (App)BlockPos.CODEC.lenientOptionalFieldOf("ExitPortalLocation").forGetter(Data::exitPortalLocation), (App)Codec.list((Codec)Codec.INT).lenientOptionalFieldOf("Gateways").forGetter(Data::gateways)).apply((Applicative)instance, Data::new)); }
/*     */      public Optional<UUID> dragonUUID() {
/*     */       return this.dragonUUID;
/*     */     } public Optional<BlockPos> exitPortalLocation() {
/*     */       return this.exitPortalLocation;
/*     */     } public Optional<List<Integer>> gateways() {
/*     */       return this.gateways;
/*     */     } } @Nullable
/*     */   public UUID getDragonUuid() {
/* 561 */     return this.dragonUuid;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonFight.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */