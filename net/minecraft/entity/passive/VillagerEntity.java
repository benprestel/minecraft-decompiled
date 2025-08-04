/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiPredicate;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityInteraction;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.InteractionObserver;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LargeEntitySpawnHelper;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.Schedule;
/*     */ import net.minecraft.entity.ai.brain.sensor.GolemLastSeenSensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.VillagerTaskListProvider;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.WitchEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.village.TradeOffer;
/*     */ import net.minecraft.village.TradeOfferList;
/*     */ import net.minecraft.village.TradeOffers;
/*     */ import net.minecraft.village.VillagerData;
/*     */ import net.minecraft.village.VillagerDataContainer;
/*     */ import net.minecraft.village.VillagerGossipType;
/*     */ import net.minecraft.village.VillagerGossips;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ import net.minecraft.village.VillagerType;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VillagerEntity
/*     */   extends MerchantEntity
/*     */   implements InteractionObserver, VillagerDataContainer
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final TrackedData<VillagerData> VILLAGER_DATA = DataTracker.registerData(VillagerEntity.class, TrackedDataHandlerRegistry.VILLAGER_DATA);
/*     */   public static final int field_30602 = 12;
/*     */   public static final Map<Item, Integer> ITEM_FOOD_VALUES = (Map<Item, Integer>)ImmutableMap.of(Items.BREAD, Integer.valueOf(4), Items.POTATO, Integer.valueOf(1), Items.CARROT, Integer.valueOf(1), Items.BEETROOT, Integer.valueOf(1));
/*     */   private static final int field_30604 = 2;
/*     */   private static final int field_30605 = 10;
/*     */   private static final int field_30606 = 1200;
/*     */   private static final int field_30607 = 24000;
/*     */   private static final int field_30609 = 10;
/*     */   private static final int field_30610 = 5;
/*     */   private static final long field_30611 = 24000L;
/*     */   @VisibleForTesting
/*     */   public static final float field_30603 = 0.5F;
/*     */   private static final int field_57709 = 0;
/*     */   private static final byte field_57710 = 0;
/*     */   private static final int field_57711 = 0;
/*     */   private static final int field_57712 = 0;
/*     */   private static final int field_57713 = 0;
/*     */   private static final boolean DEFAULT_NATURAL = false;
/*     */   private int levelUpTimer;
/*     */   private boolean levelingUp;
/*     */   @Nullable
/*     */   private PlayerEntity lastCustomer;
/*     */   private boolean field_30612;
/*     */   private int foodLevel;
/*     */   private final VillagerGossips gossip;
/*     */   private long gossipStartTime;
/*     */   private long lastGossipDecayTime;
/*     */   private int experience;
/*     */   private long lastRestockTime;
/*     */   private int restocksToday;
/*     */   private long lastRestockCheckTime;
/*     */   private boolean natural;
/*     */   private static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.HOME, MemoryModuleType.JOB_SITE, MemoryModuleType.POTENTIAL_JOB_SITE, MemoryModuleType.MEETING_POINT, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.VISIBLE_VILLAGER_BABIES, MemoryModuleType.NEAREST_PLAYERS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM, MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, (Object[])new MemoryModuleType[] { 
/*     */         MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.BREED_TARGET, MemoryModuleType.PATH, MemoryModuleType.DOORS_TO_CLOSE, MemoryModuleType.NEAREST_BED, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.NEAREST_HOSTILE, 
/*     */         MemoryModuleType.SECONDARY_JOB_SITE, MemoryModuleType.HIDING_PLACE, MemoryModuleType.HEARD_BELL_TIME, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.LAST_SLEPT, MemoryModuleType.LAST_WOKEN, MemoryModuleType.LAST_WORKED_AT_POI, MemoryModuleType.GOLEM_DETECTED_RECENTLY });
/*     */   private static final ImmutableList<SensorType<? extends Sensor<? super VillagerEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.NEAREST_ITEMS, SensorType.NEAREST_BED, SensorType.HURT_BY, SensorType.VILLAGER_HOSTILES, SensorType.VILLAGER_BABIES, SensorType.SECONDARY_POIS, SensorType.GOLEM_DETECTED);
/*     */   public static final Map<MemoryModuleType<GlobalPos>, BiPredicate<VillagerEntity, RegistryEntry<PointOfInterestType>>> POINTS_OF_INTEREST;
/*     */   
/*     */   public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world) {
/* 189 */     this(entityType, world, VillagerType.PLAINS);
/*     */   }
/*     */   
/*     */   public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world, RegistryKey<VillagerType> type) {
/* 193 */     this(entityType, world, (RegistryEntry<VillagerType>)world.getRegistryManager().getEntryOrThrow(type));
/*     */   }
/*     */   
/*     */   public VillagerEntity(EntityType<? extends VillagerEntity> entityType, World world, RegistryEntry<VillagerType> type) {
/* 197 */     super((EntityType)entityType, world); this.foodLevel = 0; this.gossip = new VillagerGossips(); this.lastGossipDecayTime = 0L; this.experience = 0; this.lastRestockTime = 0L; this.restocksToday = 0; this.natural = false;
/* 198 */     getNavigation().setCanOpenDoors(true);
/* 199 */     getNavigation().setCanSwim(true);
/* 200 */     getNavigation().setMaxFollowRange(48.0F);
/* 201 */     setCanPickUpLoot(true);
/* 202 */     setVillagerData(getVillagerData().withType(type).withProfession((RegistryEntryLookup.RegistryLookup)world.getRegistryManager(), VillagerProfession.NONE));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<VillagerEntity> getBrain() {
/* 207 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<VillagerEntity> createBrainProfile() {
/* 212 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 217 */     Brain<VillagerEntity> brain = createBrainProfile().deserialize(dynamic);
/* 218 */     initBrain(brain);
/* 219 */     return brain;
/*     */   }
/*     */   
/*     */   public void reinitializeBrain(ServerWorld world) {
/* 223 */     Brain<VillagerEntity> brain = getBrain();
/* 224 */     brain.stopAllTasks(world, (LivingEntity)this);
/* 225 */     this.brain = brain.copy();
/* 226 */     initBrain(getBrain());
/*     */   }
/*     */   
/*     */   private void initBrain(Brain<VillagerEntity> brain) {
/* 230 */     RegistryEntry<VillagerProfession> registryEntry = getVillagerData().profession();
/* 231 */     if (isBaby()) {
/* 232 */       brain.setSchedule(Schedule.VILLAGER_BABY);
/* 233 */       brain.setTaskList(Activity.PLAY, VillagerTaskListProvider.createPlayTasks(0.5F));
/*     */     } else {
/* 235 */       brain.setSchedule(Schedule.VILLAGER_DEFAULT);
/* 236 */       brain.setTaskList(Activity.WORK, VillagerTaskListProvider.createWorkTasks(registryEntry, 0.5F), (Set)ImmutableSet.of(Pair.of(MemoryModuleType.JOB_SITE, MemoryModuleState.VALUE_PRESENT)));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     brain.setTaskList(Activity.CORE, VillagerTaskListProvider.createCoreTasks(registryEntry, 0.5F));
/* 244 */     brain.setTaskList(Activity.MEET, VillagerTaskListProvider.createMeetTasks(registryEntry, 0.5F), (Set)ImmutableSet.of(Pair.of(MemoryModuleType.MEETING_POINT, MemoryModuleState.VALUE_PRESENT)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 249 */     brain.setTaskList(Activity.REST, VillagerTaskListProvider.createRestTasks(registryEntry, 0.5F));
/* 250 */     brain.setTaskList(Activity.IDLE, VillagerTaskListProvider.createIdleTasks(registryEntry, 0.5F));
/* 251 */     brain.setTaskList(Activity.PANIC, VillagerTaskListProvider.createPanicTasks(registryEntry, 0.5F));
/* 252 */     brain.setTaskList(Activity.PRE_RAID, VillagerTaskListProvider.createPreRaidTasks(registryEntry, 0.5F));
/* 253 */     brain.setTaskList(Activity.RAID, VillagerTaskListProvider.createRaidTasks(registryEntry, 0.5F));
/* 254 */     brain.setTaskList(Activity.HIDE, VillagerTaskListProvider.createHideTasks(registryEntry, 0.5F));
/* 255 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 256 */     brain.setDefaultActivity(Activity.IDLE);
/* 257 */     brain.doExclusively(Activity.IDLE);
/* 258 */     brain.refreshActivities(getWorld().getTimeOfDay(), getWorld().getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onGrowUp() {
/* 263 */     super.onGrowUp();
/* 264 */     if (getWorld() instanceof ServerWorld) {
/* 265 */       reinitializeBrain((ServerWorld)getWorld());
/*     */     }
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createVillagerAttributes() {
/* 270 */     return MobEntity.createMobAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.5D);
/*     */   }
/*     */   
/*     */   public boolean isNatural() {
/* 274 */     return this.natural;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 279 */     Profiler profiler = Profilers.get();
/* 280 */     profiler.push("villagerBrain");
/* 281 */     getBrain().tick(world, (LivingEntity)this);
/* 282 */     profiler.pop();
/* 283 */     if (this.natural) {
/* 284 */       this.natural = false;
/*     */     }
/*     */     
/* 287 */     if (!hasCustomer() && this.levelUpTimer > 0) {
/* 288 */       this.levelUpTimer--;
/* 289 */       if (this.levelUpTimer <= 0) {
/* 290 */         if (this.levelingUp) {
/* 291 */           levelUp();
/* 292 */           this.levelingUp = false;
/*     */         } 
/*     */         
/* 295 */         addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 0));
/*     */       } 
/*     */     } 
/*     */     
/* 299 */     if (this.lastCustomer != null) {
/* 300 */       world.handleInteraction(EntityInteraction.TRADE, (Entity)this.lastCustomer, this);
/* 301 */       world.sendEntityStatus((Entity)this, (byte)14);
/* 302 */       this.lastCustomer = null;
/*     */     } 
/*     */     
/* 305 */     if (!isAiDisabled() && this.random.nextInt(100) == 0) {
/* 306 */       Raid raid = world.getRaidAt(getBlockPos());
/* 307 */       if (raid != null && raid.isActive() && !raid.isFinished()) {
/* 308 */         world.sendEntityStatus((Entity)this, (byte)42);
/*     */       }
/*     */     } 
/*     */     
/* 312 */     if (getVillagerData().profession().matchesKey(VillagerProfession.NONE) && hasCustomer()) {
/* 313 */       resetCustomer();
/*     */     }
/*     */     
/* 316 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 321 */     super.tick();
/* 322 */     if (getHeadRollingTimeLeft() > 0) {
/* 323 */       setHeadRollingTimeLeft(getHeadRollingTimeLeft() - 1);
/*     */     }
/*     */     
/* 326 */     decayGossip();
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 331 */     ItemStack itemStack = player.getStackInHand(hand);
/* 332 */     if (!itemStack.isOf(Items.VILLAGER_SPAWN_EGG) && isAlive() && !hasCustomer() && !isSleeping()) {
/*     */       
/* 334 */       if (isBaby()) {
/* 335 */         sayNo();
/* 336 */         return (ActionResult)ActionResult.SUCCESS;
/*     */       } 
/* 338 */       if (!(getWorld()).isClient) {
/* 339 */         boolean bl = getOffers().isEmpty();
/* 340 */         if (hand == Hand.MAIN_HAND) {
/* 341 */           if (bl) {
/* 342 */             sayNo();
/*     */           }
/*     */           
/* 345 */           player.incrementStat(Stats.TALKED_TO_VILLAGER);
/*     */         } 
/*     */         
/* 348 */         if (bl) {
/* 349 */           return (ActionResult)ActionResult.CONSUME;
/*     */         }
/*     */         
/* 352 */         beginTradeWith(player);
/*     */       } 
/*     */       
/* 355 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*     */     return super.interactMob(player, hand);
/*     */   }
/*     */   private void sayNo() {
/* 360 */     setHeadRollingTimeLeft(40);
/* 361 */     if (!getWorld().isClient()) {
/* 362 */       playSound(SoundEvents.ENTITY_VILLAGER_NO);
/*     */     }
/*     */   }
/*     */   
/*     */   private void beginTradeWith(PlayerEntity customer) {
/* 367 */     prepareOffersFor(customer);
/* 368 */     setCustomer(customer);
/* 369 */     sendOffers(customer, getDisplayName(), getVillagerData().level());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomer(@Nullable PlayerEntity customer) {
/* 374 */     boolean bl = (getCustomer() != null && customer == null);
/* 375 */     super.setCustomer(customer);
/* 376 */     if (bl) {
/* 377 */       resetCustomer();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resetCustomer() {
/* 383 */     super.resetCustomer();
/* 384 */     clearSpecialPrices();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void clearSpecialPrices() {
/* 391 */     if (getWorld().isClient())
/* 392 */       return;  for (TradeOffer tradeOffer : getOffers()) {
/* 393 */       tradeOffer.clearSpecialPrice();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canRefreshTrades() {
/* 400 */     return true;
/*     */   }
/*     */   
/*     */   public void restock() {
/* 404 */     updateDemandBonus();
/*     */     
/* 406 */     for (TradeOffer tradeOffer : getOffers()) {
/* 407 */       tradeOffer.resetUses();
/*     */     }
/*     */     
/* 410 */     sendOffersToCustomer();
/* 411 */     this.lastRestockTime = getWorld().getTime();
/* 412 */     this.restocksToday++;
/*     */   }
/*     */   
/*     */   private void sendOffersToCustomer() {
/* 416 */     TradeOfferList tradeOfferList = getOffers();
/* 417 */     PlayerEntity playerEntity = getCustomer();
/* 418 */     if (playerEntity != null && !tradeOfferList.isEmpty()) {
/* 419 */       playerEntity.sendTradeOffers(playerEntity.currentScreenHandler.syncId, tradeOfferList, getVillagerData().level(), getExperience(), isLeveledMerchant(), canRefreshTrades());
/*     */     }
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
/*     */   private boolean needsRestock() {
/* 436 */     for (TradeOffer tradeOffer : getOffers()) {
/* 437 */       if (tradeOffer.hasBeenUsed()) {
/* 438 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 442 */     return false;
/*     */   }
/*     */   
/*     */   private boolean canRestock() {
/* 446 */     return (this.restocksToday == 0 || (this.restocksToday < 2 && getWorld().getTime() > this.lastRestockTime + 2400L));
/*     */   }
/*     */   public boolean shouldRestock() {
/*     */     int i;
/* 450 */     long l = this.lastRestockTime + 12000L;
/* 451 */     long m = getWorld().getTime();
/* 452 */     boolean bl = (m > l);
/* 453 */     long n = getWorld().getTimeOfDay();
/* 454 */     if (this.lastRestockCheckTime > 0L) {
/* 455 */       long o = this.lastRestockCheckTime / 24000L;
/* 456 */       long p = n / 24000L;
/* 457 */       i = bl | ((p > o) ? 1 : 0);
/*     */     } 
/*     */     
/* 460 */     this.lastRestockCheckTime = n;
/* 461 */     if (i != 0) {
/* 462 */       this.lastRestockTime = m;
/* 463 */       clearDailyRestockCount();
/*     */     } 
/*     */     
/* 466 */     return (canRestock() && needsRestock());
/*     */   }
/*     */   
/*     */   private void restockAndUpdateDemandBonus() {
/* 470 */     int i = 2 - this.restocksToday;
/* 471 */     if (i > 0) {
/* 472 */       for (TradeOffer tradeOffer : getOffers()) {
/* 473 */         tradeOffer.resetUses();
/*     */       }
/*     */     }
/*     */     
/* 477 */     for (int j = 0; j < i; j++) {
/* 478 */       updateDemandBonus();
/*     */     }
/*     */     
/* 481 */     sendOffersToCustomer();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateDemandBonus() {
/* 488 */     for (TradeOffer tradeOffer : getOffers()) {
/* 489 */       tradeOffer.updateDemandBonus();
/*     */     }
/*     */   }
/*     */   
/*     */   private void prepareOffersFor(PlayerEntity player) {
/* 494 */     int i = getReputation(player);
/* 495 */     if (i != 0) {
/* 496 */       for (TradeOffer tradeOffer : getOffers()) {
/* 497 */         tradeOffer.increaseSpecialPrice(-MathHelper.floor(i * tradeOffer.getPriceMultiplier()));
/*     */       }
/*     */     }
/*     */     
/* 501 */     if (player.hasStatusEffect(StatusEffects.HERO_OF_THE_VILLAGE)) {
/* 502 */       StatusEffectInstance statusEffectInstance = player.getStatusEffect(StatusEffects.HERO_OF_THE_VILLAGE);
/* 503 */       int j = statusEffectInstance.getAmplifier();
/*     */       
/* 505 */       for (TradeOffer tradeOffer2 : getOffers()) {
/* 506 */         double d = 0.3D + 0.0625D * j;
/* 507 */         int k = (int)Math.floor(d * tradeOffer2.getOriginalFirstBuyItem().getCount());
/* 508 */         tradeOffer2.increaseSpecialPrice(-Math.max(k, 1));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 515 */     super.initDataTracker(builder);
/* 516 */     builder.add(VILLAGER_DATA, createVillagerData());
/*     */   }
/*     */   
/*     */   public static VillagerData createVillagerData() {
/* 520 */     return new VillagerData((RegistryEntry)Registries.VILLAGER_TYPE.getOrThrow(VillagerType.PLAINS), (RegistryEntry)Registries.VILLAGER_PROFESSION.getOrThrow(VillagerProfession.NONE), 1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 525 */     super.writeCustomData(view);
/* 526 */     view.put("VillagerData", VillagerData.CODEC, getVillagerData());
/* 527 */     view.putByte("FoodLevel", (byte)this.foodLevel);
/* 528 */     view.put("Gossips", VillagerGossips.CODEC, this.gossip);
/* 529 */     view.putInt("Xp", this.experience);
/* 530 */     view.putLong("LastRestock", this.lastRestockTime);
/* 531 */     view.putLong("LastGossipDecay", this.lastGossipDecayTime);
/* 532 */     view.putInt("RestocksToday", this.restocksToday);
/* 533 */     if (this.natural) {
/* 534 */       view.putBoolean("AssignProfessionWhenSpawned", true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 540 */     super.readCustomData(view);
/* 541 */     this.dataTracker.set(VILLAGER_DATA, view.read("VillagerData", VillagerData.CODEC).orElseGet(VillagerEntity::createVillagerData));
/* 542 */     this.foodLevel = view.getByte("FoodLevel", (byte)0);
/* 543 */     this.gossip.clear();
/* 544 */     Objects.requireNonNull(this.gossip); view.read("Gossips", VillagerGossips.CODEC).ifPresent(this.gossip::add);
/* 545 */     this.experience = view.getInt("Xp", 0);
/* 546 */     this.lastRestockTime = view.getLong("LastRestock", 0L);
/* 547 */     this.lastGossipDecayTime = view.getLong("LastGossipDecay", 0L);
/* 548 */     if (getWorld() instanceof ServerWorld) {
/* 549 */       reinitializeBrain((ServerWorld)getWorld());
/*     */     }
/*     */     
/* 552 */     this.restocksToday = view.getInt("RestocksToday", 0);
/* 553 */     this.natural = view.getBoolean("AssignProfessionWhenSpawned", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 558 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 564 */     if (isSleeping()) {
/* 565 */       return null;
/*     */     }
/* 567 */     return hasCustomer() ? SoundEvents.ENTITY_VILLAGER_TRADE : SoundEvents.ENTITY_VILLAGER_AMBIENT;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 573 */     return SoundEvents.ENTITY_VILLAGER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 578 */     return SoundEvents.ENTITY_VILLAGER_DEATH;
/*     */   }
/*     */   
/*     */   public void playWorkSound() {
/* 582 */     playSound(((VillagerProfession)getVillagerData().profession().value()).workSound());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVillagerData(VillagerData villagerData) {
/* 587 */     VillagerData villagerData2 = getVillagerData();
/* 588 */     if (!villagerData2.profession().equals(villagerData.profession())) {
/* 589 */       this.offers = null;
/*     */     }
/*     */     
/* 592 */     this.dataTracker.set(VILLAGER_DATA, villagerData);
/*     */   }
/*     */ 
/*     */   
/*     */   public VillagerData getVillagerData() {
/* 597 */     return (VillagerData)this.dataTracker.get(VILLAGER_DATA);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void afterUsing(TradeOffer offer) {
/* 602 */     int i = 3 + this.random.nextInt(4);
/* 603 */     this.experience += offer.getMerchantExperience();
/* 604 */     this.lastCustomer = getCustomer();
/* 605 */     if (canLevelUp()) {
/* 606 */       this.levelUpTimer = 40;
/* 607 */       this.levelingUp = true;
/* 608 */       i += 5;
/*     */     } 
/*     */     
/* 611 */     if (offer.shouldRewardPlayerExperience()) {
/* 612 */       getWorld().spawnEntity((Entity)new ExperienceOrbEntity(getWorld(), getX(), getY() + 0.5D, getZ(), i));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAttacker(@Nullable LivingEntity attacker) {
/* 618 */     if (attacker != null && getWorld() instanceof ServerWorld) {
/* 619 */       ((ServerWorld)getWorld()).handleInteraction(EntityInteraction.VILLAGER_HURT, (Entity)attacker, this);
/* 620 */       if (isAlive() && attacker instanceof PlayerEntity) {
/* 621 */         getWorld().sendEntityStatus((Entity)this, (byte)13);
/*     */       }
/*     */     } 
/*     */     
/* 625 */     super.setAttacker(attacker);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 630 */     LOGGER.info("Villager {} died, message: '{}'", this, damageSource.getDeathMessage((LivingEntity)this).getString());
/* 631 */     Entity entity = damageSource.getAttacker();
/* 632 */     if (entity != null) {
/* 633 */       notifyDeath(entity);
/*     */     }
/*     */     
/* 636 */     releaseAllTickets();
/* 637 */     super.onDeath(damageSource);
/*     */   }
/*     */   
/*     */   private void releaseAllTickets() {
/* 641 */     releaseTicketFor(MemoryModuleType.HOME);
/* 642 */     releaseTicketFor(MemoryModuleType.JOB_SITE);
/* 643 */     releaseTicketFor(MemoryModuleType.POTENTIAL_JOB_SITE);
/* 644 */     releaseTicketFor(MemoryModuleType.MEETING_POINT);
/*     */   }
/*     */   private void notifyDeath(Entity killer) {
/*     */     ServerWorld serverWorld;
/* 648 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 649 */      Optional<LivingTargetCache> optional = this.brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS);
/* 650 */     if (optional.isEmpty())
/* 651 */       return;  Objects.requireNonNull(InteractionObserver.class); ((LivingTargetCache)optional.get()).iterate(InteractionObserver.class::isInstance)
/*     */       
/* 653 */       .forEach(observer -> serverWorld.handleInteraction(EntityInteraction.VILLAGER_KILLED, entity, (InteractionObserver)observer));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void releaseTicketFor(MemoryModuleType<GlobalPos> pos) {
/* 659 */     if (!(getWorld() instanceof ServerWorld))
/* 660 */       return;  MinecraftServer minecraftServer = ((ServerWorld)getWorld()).getServer();
/* 661 */     this.brain.getOptionalRegisteredMemory(pos).ifPresent(posx -> {
/*     */           ServerWorld serverWorld = minecraftServer.getWorld(posx.dimension());
/*     */           if (serverWorld == null) {
/*     */             return;
/*     */           }
/*     */           PointOfInterestStorage pointOfInterestStorage = serverWorld.getPointOfInterestStorage();
/*     */           Optional<RegistryEntry<PointOfInterestType>> optional = pointOfInterestStorage.getType(posx.pos());
/*     */           BiPredicate<VillagerEntity, RegistryEntry<PointOfInterestType>> biPredicate = POINTS_OF_INTEREST.get(memoryModuleType);
/*     */           if (optional.isPresent() && biPredicate.test(this, optional.get())) {
/*     */             pointOfInterestStorage.releaseTicket(posx.pos());
/*     */             DebugInfoSender.sendPointOfInterest(serverWorld, posx.pos());
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isReadyToBreed() {
/* 684 */     return (this.foodLevel + getAvailableFood() >= 12 && !isSleeping() && getBreedingAge() == 0);
/*     */   }
/*     */   
/*     */   private boolean canEatFood() {
/* 688 */     return (this.foodLevel < 12);
/*     */   }
/*     */   
/*     */   private void consumeAvailableFood() {
/* 692 */     if (!canEatFood() || getAvailableFood() == 0)
/* 693 */       return;  for (int i = 0; i < getInventory().size(); i++) {
/* 694 */       ItemStack itemStack = getInventory().getStack(i);
/* 695 */       if (!itemStack.isEmpty()) {
/* 696 */         Integer integer = ITEM_FOOD_VALUES.get(itemStack.getItem());
/* 697 */         if (integer != null) {
/* 698 */           int j = itemStack.getCount();
/*     */           
/* 700 */           for (int k = j; k > 0; k--) {
/* 701 */             this.foodLevel += integer.intValue();
/* 702 */             getInventory().removeStack(i, 1);
/* 703 */             if (!canEatFood()) {
/*     */               return;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getReputation(PlayerEntity player) {
/* 714 */     return this.gossip.getReputationFor(player.getUuid(), gossipType -> true);
/*     */   }
/*     */   
/*     */   private void depleteFood(int amount) {
/* 718 */     this.foodLevel -= amount;
/*     */   }
/*     */   
/*     */   public void eatForBreeding() {
/* 722 */     consumeAvailableFood();
/* 723 */     depleteFood(12);
/*     */   }
/*     */   
/*     */   public void setOffers(TradeOfferList offers) {
/* 727 */     this.offers = offers;
/*     */   }
/*     */   
/*     */   private boolean canLevelUp() {
/* 731 */     int i = getVillagerData().level();
/* 732 */     return (VillagerData.canLevelUp(i) && this.experience >= VillagerData.getUpperLevelExperience(i));
/*     */   }
/*     */   
/*     */   private void levelUp() {
/* 736 */     setVillagerData(getVillagerData().withLevel(getVillagerData().level() + 1));
/* 737 */     fillRecipes();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getDefaultName() {
/* 742 */     return ((VillagerProfession)getVillagerData().profession().value()).id();
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 747 */     if (status == 12) {
/* 748 */       produceParticles((ParticleEffect)ParticleTypes.HEART);
/* 749 */     } else if (status == 13) {
/* 750 */       produceParticles((ParticleEffect)ParticleTypes.ANGRY_VILLAGER);
/* 751 */     } else if (status == 14) {
/* 752 */       produceParticles((ParticleEffect)ParticleTypes.HAPPY_VILLAGER);
/* 753 */     } else if (status == 42) {
/* 754 */       produceParticles((ParticleEffect)ParticleTypes.SPLASH);
/*     */     } else {
/* 756 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 763 */     if (spawnReason == SpawnReason.BREEDING) {
/* 764 */       setVillagerData(getVillagerData().withProfession((RegistryEntryLookup.RegistryLookup)world.getRegistryManager(), VillagerProfession.NONE));
/*     */     }
/*     */     
/* 767 */     if (spawnReason == SpawnReason.COMMAND || spawnReason == SpawnReason.SPAWN_ITEM_USE || SpawnReason.isAnySpawner(spawnReason) || spawnReason == SpawnReason.DISPENSER)
/*     */     {
/*     */ 
/*     */       
/* 771 */       setVillagerData(getVillagerData().withType((RegistryEntryLookup.RegistryLookup)world.getRegistryManager(), VillagerType.forBiome(world.getBiome(getBlockPos()))));
/*     */     }
/*     */     
/* 774 */     if (spawnReason == SpawnReason.STRUCTURE) {
/* 775 */       this.natural = true;
/*     */     }
/*     */     
/* 778 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   @Nullable
/*     */   public VillagerEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*     */     RegistryEntry<VillagerType> registryEntry;
/* 783 */     double d = this.random.nextDouble();
/*     */     
/* 785 */     if (d < 0.5D) {
/* 786 */       RegistryEntry.Reference reference = serverWorld.getRegistryManager().getEntryOrThrow(VillagerType.forBiome(serverWorld.getBiome(getBlockPos())));
/* 787 */     } else if (d < 0.75D) {
/* 788 */       registryEntry = getVillagerData().type();
/*     */     } else {
/* 790 */       registryEntry = ((VillagerEntity)passiveEntity).getVillagerData().type();
/*     */     } 
/*     */     
/* 793 */     VillagerEntity villagerEntity = new VillagerEntity(EntityType.VILLAGER, (World)serverWorld, registryEntry);
/* 794 */     villagerEntity.initialize((ServerWorldAccess)serverWorld, serverWorld.getLocalDifficulty(villagerEntity.getBlockPos()), SpawnReason.BREEDING, (EntityData)null);
/* 795 */     return villagerEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/* 800 */     if (world.getDifficulty() != Difficulty.PEACEFUL) {
/* 801 */       LOGGER.info("Villager {} was struck by lightning {}.", this, lightning);
/* 802 */       WitchEntity witchEntity = (WitchEntity)convertTo(EntityType.WITCH, EntityConversionContext.create((MobEntity)this, false, false), witch -> {
/*     */             witch.initialize((ServerWorldAccess)serverWorld, serverWorld.getLocalDifficulty(witch.getBlockPos()), SpawnReason.CONVERSION, null);
/*     */             witch.setPersistent();
/*     */             releaseAllTickets();
/*     */           });
/* 807 */       if (witchEntity == null) {
/* 808 */         super.onStruckByLightning(world, lightning);
/*     */       }
/*     */     } else {
/* 811 */       super.onStruckByLightning(world, lightning);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 817 */     InventoryOwner.pickUpItem(world, (MobEntity)this, this, itemEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 822 */     Item item = stack.getItem();
/* 823 */     return ((stack.isIn(ItemTags.VILLAGER_PICKS_UP) || ((VillagerProfession)getVillagerData().profession().value()).gatherableItems().contains(item)) && getInventory().canInsert(stack));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canShareFoodForBreeding() {
/* 828 */     return (getAvailableFood() >= 24);
/*     */   }
/*     */   
/*     */   public boolean needsFoodForBreeding() {
/* 832 */     return (getAvailableFood() < 12);
/*     */   }
/*     */   
/*     */   private int getAvailableFood() {
/* 836 */     SimpleInventory simpleInventory = getInventory();
/* 837 */     return ITEM_FOOD_VALUES.entrySet().stream().mapToInt(item -> simpleInventory.count((Item)item.getKey()) * ((Integer)item.getValue()).intValue()).sum();
/*     */   }
/*     */   
/*     */   public boolean hasSeedToPlant() {
/* 841 */     return getInventory().containsAny(stack -> stack.isIn(ItemTags.VILLAGER_PLANTABLE_SEEDS));
/*     */   }
/*     */   
/*     */   protected void fillRecipes() {
/*     */     Int2ObjectMap<TradeOffers.Factory[]> int2ObjectMap2;
/* 846 */     VillagerData villagerData = getVillagerData();
/* 847 */     RegistryKey<VillagerProfession> registryKey = villagerData.profession().getKey().orElse(null);
/* 848 */     if (registryKey == null)
/*     */       return; 
/* 850 */     if (getWorld().getEnabledFeatures().contains(FeatureFlags.TRADE_REBALANCE)) {
/* 851 */       Int2ObjectMap<TradeOffers.Factory[]> int2ObjectMap = (Int2ObjectMap<TradeOffers.Factory[]>)TradeOffers.REBALANCED_PROFESSION_TO_LEVELED_TRADE.get(registryKey);
/*     */       
/* 853 */       int2ObjectMap2 = (int2ObjectMap != null) ? int2ObjectMap : (Int2ObjectMap<TradeOffers.Factory[]>)TradeOffers.PROFESSION_TO_LEVELED_TRADE.get(registryKey);
/*     */     } else {
/* 855 */       int2ObjectMap2 = (Int2ObjectMap<TradeOffers.Factory[]>)TradeOffers.PROFESSION_TO_LEVELED_TRADE.get(registryKey);
/*     */     } 
/*     */     
/* 858 */     if (int2ObjectMap2 == null || int2ObjectMap2.isEmpty())
/* 859 */       return;  TradeOffers.Factory[] factorys = (TradeOffers.Factory[])int2ObjectMap2.get(villagerData.level());
/* 860 */     if (factorys == null)
/* 861 */       return;  TradeOfferList tradeOfferList = getOffers();
/* 862 */     fillRecipesFromPool(tradeOfferList, factorys, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void talkWithVillager(ServerWorld world, VillagerEntity villager, long time) {
/* 869 */     if ((time >= this.gossipStartTime && time < this.gossipStartTime + 1200L) || (time >= villager.gossipStartTime && time < villager.gossipStartTime + 1200L))
/* 870 */       return;  this.gossip.shareGossipFrom(villager.gossip, this.random, 10);
/* 871 */     this.gossipStartTime = time;
/* 872 */     villager.gossipStartTime = time;
/* 873 */     summonGolem(world, time, 5);
/*     */   }
/*     */ 
/*     */   
/*     */   private void decayGossip() {
/* 878 */     long l = getWorld().getTime();
/* 879 */     if (this.lastGossipDecayTime == 0L) {
/* 880 */       this.lastGossipDecayTime = l; return;
/* 881 */     }  if (l < this.lastGossipDecayTime + 24000L)
/* 882 */       return;  this.gossip.decay();
/* 883 */     this.lastGossipDecayTime = l;
/*     */   }
/*     */ 
/*     */   
/*     */   public void summonGolem(ServerWorld world, long time, int requiredCount) {
/* 888 */     if (!canSummonGolem(time))
/* 889 */       return;  Box box = getBoundingBox().expand(10.0D, 10.0D, 10.0D);
/* 890 */     List<VillagerEntity> list = world.getNonSpectatingEntities(VillagerEntity.class, box);
/* 891 */     List<VillagerEntity> list2 = list.stream().filter(villager -> villager.canSummonGolem(l)).limit(5L).toList();
/* 892 */     if (list2.size() < requiredCount)
/*     */       return; 
/* 894 */     if (LargeEntitySpawnHelper.trySpawnAt(EntityType.IRON_GOLEM, SpawnReason.MOB_SUMMONED, world, getBlockPos(), 10, 8, 6, LargeEntitySpawnHelper.Requirements.IRON_GOLEM, false).isEmpty()) {
/*     */       return;
/*     */     }
/* 897 */     list.forEach(GolemLastSeenSensor::rememberIronGolem);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canSummonGolem(long time) {
/* 904 */     return !hasRecentlySlept(getWorld().getTime()) ? false : (!this.brain.hasMemoryModule(MemoryModuleType.GOLEM_DETECTED_RECENTLY));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInteractionWith(EntityInteraction interaction, Entity entity) {
/* 909 */     if (interaction == EntityInteraction.ZOMBIE_VILLAGER_CURED) {
/* 910 */       this.gossip.startGossip(entity.getUuid(), VillagerGossipType.MAJOR_POSITIVE, 20);
/* 911 */       this.gossip.startGossip(entity.getUuid(), VillagerGossipType.MINOR_POSITIVE, 25);
/* 912 */     } else if (interaction == EntityInteraction.TRADE) {
/* 913 */       this.gossip.startGossip(entity.getUuid(), VillagerGossipType.TRADING, 2);
/* 914 */     } else if (interaction == EntityInteraction.VILLAGER_HURT) {
/* 915 */       this.gossip.startGossip(entity.getUuid(), VillagerGossipType.MINOR_NEGATIVE, 25);
/* 916 */     } else if (interaction == EntityInteraction.VILLAGER_KILLED) {
/* 917 */       this.gossip.startGossip(entity.getUuid(), VillagerGossipType.MAJOR_NEGATIVE, 25);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getExperience() {
/* 923 */     return this.experience;
/*     */   }
/*     */   
/*     */   public void setExperience(int experience) {
/* 927 */     this.experience = experience;
/*     */   }
/*     */   
/*     */   private void clearDailyRestockCount() {
/* 931 */     restockAndUpdateDemandBonus();
/* 932 */     this.restocksToday = 0;
/*     */   }
/*     */   
/*     */   public VillagerGossips getGossip() {
/* 936 */     return this.gossip;
/*     */   }
/*     */   
/*     */   public void readGossipData(VillagerGossips gossips) {
/* 940 */     this.gossip.add(gossips);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 945 */     super.sendAiDebugData();
/* 946 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sleep(BlockPos pos) {
/* 951 */     super.sleep(pos);
/* 952 */     this.brain.remember(MemoryModuleType.LAST_SLEPT, Long.valueOf(getWorld().getTime()));
/* 953 */     this.brain.forget(MemoryModuleType.WALK_TARGET);
/* 954 */     this.brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void wakeUp() {
/* 959 */     super.wakeUp();
/* 960 */     this.brain.remember(MemoryModuleType.LAST_WOKEN, Long.valueOf(getWorld().getTime()));
/*     */   }
/*     */   
/*     */   private boolean hasRecentlySlept(long worldTime) {
/* 964 */     Optional<Long> optional = this.brain.getOptionalRegisteredMemory(MemoryModuleType.LAST_SLEPT);
/* 965 */     return optional.filter(lastSlept -> (l - lastSlept.longValue() < 24000L)).isPresent();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 971 */     return (T)((type == DataComponentTypes.VILLAGER_VARIANT) ? castComponentValue(type, getVillagerData().type()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 976 */     copyComponentFrom(from, DataComponentTypes.VILLAGER_VARIANT);
/* 977 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 982 */     if (type == DataComponentTypes.VILLAGER_VARIANT) {
/* 983 */       RegistryEntry<VillagerType> registryEntry = (RegistryEntry<VillagerType>)castComponentValue(DataComponentTypes.VILLAGER_VARIANT, value);
/* 984 */       setVillagerData(getVillagerData().withType(registryEntry));
/* 985 */       return true;
/*     */     } 
/* 987 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */   
/*     */   static {
/*     */     POINTS_OF_INTEREST = (Map<MemoryModuleType<GlobalPos>, BiPredicate<VillagerEntity, RegistryEntry<PointOfInterestType>>>)ImmutableMap.of(MemoryModuleType.HOME, (villager, registryEntry) -> registryEntry.matchesKey(PointOfInterestTypes.HOME), MemoryModuleType.JOB_SITE, (villager, registryEntry) -> ((VillagerProfession)villager.getVillagerData().profession().value()).heldWorkstation().test(registryEntry), MemoryModuleType.POTENTIAL_JOB_SITE, (villager, registryEntry) -> VillagerProfession.IS_ACQUIRABLE_JOB_SITE.test(registryEntry), MemoryModuleType.MEETING_POINT, (villager, registryEntry) -> registryEntry.matchesKey(PointOfInterestTypes.MEETING));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\VillagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */