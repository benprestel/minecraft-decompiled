/*     */ package net.minecraft.entity.raid;
/*     */ import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.MoveToRaidCenterGoal;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.IllagerEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.mob.PatrolEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class RaiderEntity extends PatrolEntity {
/*  48 */   protected static final TrackedData<Boolean> CELEBRATING = DataTracker.registerData(RaiderEntity.class, TrackedDataHandlerRegistry.BOOLEAN); static final Predicate<ItemEntity> OBTAINABLE_OMINOUS_BANNER_PREDICATE; static { OBTAINABLE_OMINOUS_BANNER_PREDICATE = (itemEntity -> (!itemEntity.cannotPickup() && itemEntity.isAlive() && ItemStack.areEqual(itemEntity.getStack(), Raid.createOminousBanner((RegistryEntryLookup)itemEntity.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN))))); }
/*     */ 
/*     */   
/*     */   private static final int DEFAULT_WAVE = 0;
/*     */   private static final boolean DEFAULT_ABLE_TO_JOIN_RAID = false;
/*     */   @Nullable
/*     */   protected Raid raid;
/*     */   private int wave;
/*     */   private boolean ableToJoinRaid;
/*     */   private int outOfRaidCounter;
/*     */   
/*     */   protected RaiderEntity(EntityType<? extends RaiderEntity> entityType, World world) {
/*  60 */     super(entityType, world); this.wave = 0; this.ableToJoinRaid = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  65 */     super.initGoals();
/*  66 */     this.goalSelector.add(1, new PickUpBannerAsLeaderGoal<>(this, this));
/*  67 */     this.goalSelector.add(3, (Goal)new MoveToRaidCenterGoal(this));
/*  68 */     this.goalSelector.add(4, new AttackHomeGoal(this, 1.0499999523162842D, 1));
/*  69 */     this.goalSelector.add(5, new CelebrateGoal(this, this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  74 */     super.initDataTracker(builder);
/*  75 */     builder.add(CELEBRATING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canJoinRaid() {
/*  81 */     return this.ableToJoinRaid;
/*     */   }
/*     */   
/*     */   public void setAbleToJoinRaid(boolean ableToJoinRaid) {
/*  85 */     this.ableToJoinRaid = ableToJoinRaid;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  90 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive()) {
/*  91 */         Raid raid = getRaid();
/*  92 */         if (canJoinRaid()) {
/*  93 */           if (raid == null) {
/*  94 */             if (getWorld().getTime() % 20L == 0L) {
/*  95 */               Raid raid2 = serverWorld.getRaidAt(getBlockPos());
/*  96 */               if (raid2 != null && RaidManager.isValidRaiderFor(this)) {
/*  97 */                 raid2.addRaider(serverWorld, raid2.getGroupsSpawned(), this, null, true);
/*     */               }
/*     */             } 
/*     */           } else {
/* 101 */             LivingEntity livingEntity = getTarget();
/* 102 */             if (livingEntity != null && (livingEntity.getType() == EntityType.PLAYER || livingEntity.getType() == EntityType.IRON_GOLEM)) {
/* 103 */               this.despawnCounter = 0;
/*     */             }
/*     */           } 
/*     */         }
/*     */       }  }
/*     */     
/* 109 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateDespawnCounter() {
/* 114 */     this.despawnCounter += 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 119 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 120 */       Entity entity = damageSource.getAttacker();
/* 121 */       Raid raid = getRaid();
/* 122 */       if (raid != null) {
/* 123 */         if (isPatrolLeader()) {
/* 124 */           raid.removeLeader(getWave());
/*     */         }
/*     */         
/* 127 */         if (entity != null && entity.getType() == EntityType.PLAYER) {
/* 128 */           raid.addHero(entity);
/*     */         }
/*     */         
/* 131 */         raid.removeFromWave(serverWorld, this, false);
/*     */       }  }
/*     */ 
/*     */     
/* 135 */     super.onDeath(damageSource);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasNoRaid() {
/* 140 */     return !hasActiveRaid();
/*     */   }
/*     */   
/*     */   public void setRaid(@Nullable Raid raid) {
/* 144 */     this.raid = raid;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Raid getRaid() {
/* 149 */     return this.raid;
/*     */   }
/*     */   
/*     */   public boolean isCaptain() {
/* 153 */     ItemStack itemStack = getEquippedStack(EquipmentSlot.HEAD);
/* 154 */     boolean bl = (!itemStack.isEmpty() && ItemStack.areEqual(itemStack, Raid.createOminousBanner((RegistryEntryLookup)getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN))));
/*     */     
/* 156 */     boolean bl2 = isPatrolLeader();
/* 157 */     return (bl && bl2);
/*     */   }
/*     */   public boolean hasRaid() {
/*     */     ServerWorld serverWorld;
/* 161 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return false; }  return (getRaid() != null || serverWorld.getRaidAt(getBlockPos()) != null);
/*     */   }
/*     */   
/*     */   public boolean hasActiveRaid() {
/* 165 */     return (getRaid() != null && getRaid().isActive());
/*     */   }
/*     */   
/*     */   public void setWave(int wave) {
/* 169 */     this.wave = wave;
/*     */   }
/*     */   
/*     */   public int getWave() {
/* 173 */     return this.wave;
/*     */   }
/*     */   
/*     */   public boolean isCelebrating() {
/* 177 */     return ((Boolean)this.dataTracker.get(CELEBRATING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setCelebrating(boolean celebrating) {
/* 181 */     this.dataTracker.set(CELEBRATING, Boolean.valueOf(celebrating));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 186 */     super.writeCustomData(view);
/* 187 */     view.putInt("Wave", this.wave);
/* 188 */     view.putBoolean("CanJoinRaid", this.ableToJoinRaid);
/* 189 */     if (this.raid != null) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 190 */         serverWorld.getRaidManager().getRaidId(this.raid).ifPresent(raidId -> writeView.putInt("RaidId", raidId)); }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 196 */     super.readCustomData(view);
/* 197 */     this.wave = view.getInt("Wave", 0);
/* 198 */     this.ableToJoinRaid = view.getBoolean("CanJoinRaid", false);
/* 199 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 200 */       view.getOptionalInt("RaidId").ifPresent(raidId -> {
/*     */             this.raid = serverWorld.getRaidManager().getRaid(raidId.intValue());
/*     */             if (this.raid != null) {
/*     */               this.raid.addToWave(serverWorld, this.wave, this, false);
/*     */               if (isPatrolLeader()) {
/*     */                 this.raid.setWaveCaptain(this.wave, this);
/*     */               }
/*     */             } 
/*     */           }); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 214 */     ItemStack itemStack = itemEntity.getStack();
/* 215 */     boolean bl = (hasActiveRaid() && getRaid().getCaptain(getWave()) != null);
/* 216 */     if (hasActiveRaid() && !bl && ItemStack.areEqual(itemStack, Raid.createOminousBanner((RegistryEntryLookup)getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN)))) {
/*     */ 
/*     */       
/* 219 */       EquipmentSlot equipmentSlot = EquipmentSlot.HEAD;
/* 220 */       ItemStack itemStack2 = getEquippedStack(equipmentSlot);
/* 221 */       double d = getEquipmentDropChances().get(equipmentSlot);
/* 222 */       if (!itemStack2.isEmpty() && Math.max(this.random.nextFloat() - 0.1F, 0.0F) < d) {
/* 223 */         dropStack(world, itemStack2);
/*     */       }
/*     */       
/* 226 */       triggerItemPickedUpByEntityCriteria(itemEntity);
/* 227 */       equipStack(equipmentSlot, itemStack);
/* 228 */       sendPickup((Entity)itemEntity, itemStack.getCount());
/* 229 */       itemEntity.discard();
/* 230 */       getRaid().setWaveCaptain(getWave(), this);
/* 231 */       setPatrolLeader(true);
/*     */     } else {
/* 233 */       super.loot(world, itemEntity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 239 */     return (getRaid() == null) ? super.canImmediatelyDespawn(distanceSquared) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean cannotDespawn() {
/* 244 */     return (super.cannotDespawn() || getRaid() != null);
/*     */   }
/*     */   
/*     */   public int getOutOfRaidCounter() {
/* 248 */     return this.outOfRaidCounter;
/*     */   }
/*     */   
/*     */   public void setOutOfRaidCounter(int outOfRaidCounter) {
/* 252 */     this.outOfRaidCounter = outOfRaidCounter;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 257 */     if (hasActiveRaid()) {
/* 258 */       getRaid().updateBar();
/*     */     }
/*     */     
/* 261 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 267 */     setAbleToJoinRaid((getType() != EntityType.WITCH || spawnReason != SpawnReason.NATURAL));
/* 268 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   public abstract void addBonusForWave(ServerWorld paramServerWorld, int paramInt, boolean paramBoolean);
/*     */   
/*     */   public abstract SoundEvent getCelebratingSound();
/*     */   
/*     */   private static class AttackHomeGoal extends Goal { private final RaiderEntity raider;
/*     */     private final double speed;
/*     */     private BlockPos home;
/*     */     private final List<BlockPos> lastHomes;
/*     */     private final int distance;
/*     */     private boolean finished;
/*     */     
/*     */     public AttackHomeGoal(RaiderEntity raider, double speed, int distance) {
/* 282 */       this.lastHomes = Lists.newArrayList(); this.raider = raider;
/* 283 */       this.speed = speed;
/* 284 */       this.distance = distance;
/* 285 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 290 */       purgeMemory();
/* 291 */       return (isRaiding() && tryFindHome() && this.raider.getTarget() == null);
/*     */     }
/*     */     
/*     */     private boolean isRaiding() {
/* 295 */       return (this.raider.hasActiveRaid() && !this.raider.getRaid().isFinished());
/*     */     }
/*     */     
/*     */     private boolean tryFindHome() {
/* 299 */       ServerWorld serverWorld = (ServerWorld)this.raider.getWorld();
/* 300 */       BlockPos blockPos = this.raider.getBlockPos();
/*     */ 
/*     */       
/* 303 */       Optional<BlockPos> optional = serverWorld.getPointOfInterestStorage().getPosition(poi -> poi.matchesKey(PointOfInterestTypes.HOME), this::canLootHome, PointOfInterestStorage.OccupationStatus.ANY, blockPos, 48, RaiderEntity.method_36668(this.raider));
/*     */       
/* 305 */       if (optional.isEmpty()) {
/* 306 */         return false;
/*     */       }
/* 308 */       this.home = ((BlockPos)optional.get()).toImmutable();
/* 309 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 315 */       if (this.raider.getNavigation().isIdle())
/* 316 */         return false; 
/* 317 */       return (this.raider.getTarget() == null && !this.home.isWithinDistance((Position)this.raider.getPos(), (this.raider.getWidth() + this.distance)) && !this.finished);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 322 */       if (this.home.isWithinDistance((Position)this.raider.getPos(), this.distance)) {
/* 323 */         this.lastHomes.add(this.home);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 329 */       super.start();
/* 330 */       this.raider.setDespawnCounter(0);
/* 331 */       this.raider.getNavigation().startMovingTo(this.home.getX(), this.home.getY(), this.home.getZ(), this.speed);
/* 332 */       this.finished = false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 337 */       if (this.raider.getNavigation().isIdle()) {
/* 338 */         Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.home);
/* 339 */         Vec3d vec3d2 = NoPenaltyTargeting.findTo((PathAwareEntity)this.raider, 16, 7, vec3d, 0.3141592741012573D);
/* 340 */         if (vec3d2 == null) {
/* 341 */           vec3d2 = NoPenaltyTargeting.findTo((PathAwareEntity)this.raider, 8, 7, vec3d, 1.5707963705062866D);
/*     */         }
/*     */         
/* 344 */         if (vec3d2 == null) {
/* 345 */           this.finished = true;
/*     */           
/*     */           return;
/*     */         } 
/* 349 */         this.raider.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */       } 
/*     */     }
/*     */     
/*     */     private boolean canLootHome(BlockPos pos) {
/* 354 */       for (BlockPos blockPos : this.lastHomes) {
/* 355 */         if (Objects.equals(pos, blockPos)) {
/* 356 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 360 */       return true;
/*     */     }
/*     */     
/*     */     private void purgeMemory() {
/* 364 */       if (this.lastHomes.size() > 2)
/* 365 */         this.lastHomes.remove(0); 
/*     */     } }
/*     */ 
/*     */   
/*     */   public class CelebrateGoal
/*     */     extends Goal {
/*     */     private final RaiderEntity raider;
/*     */     
/*     */     CelebrateGoal(RaiderEntity raiderEntity, RaiderEntity raider) {
/* 374 */       this.raider = raider;
/* 375 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 380 */       Raid raid = this.raider.getRaid();
/* 381 */       return (this.raider.isAlive() && this.raider.getTarget() == null && raid != null && raid.hasLost());
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 386 */       this.raider.setCelebrating(true);
/* 387 */       super.start();
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 392 */       this.raider.setCelebrating(false);
/* 393 */       super.stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 398 */       if (!this.raider.isSilent() && RaiderEntity.method_20029(this.raider).nextInt(getTickCount(100)) == 0) {
/* 399 */         this.field_19033.playSound(this.field_19033.getCelebratingSound());
/*     */       }
/*     */       
/* 402 */       if (!this.raider.hasVehicle() && RaiderEntity.method_20032(this.raider).nextInt(getTickCount(50)) == 0) {
/* 403 */         this.raider.getJumpControl().setActive();
/*     */       }
/*     */       
/* 406 */       super.tick();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static class PatrolApproachGoal
/*     */     extends Goal
/*     */   {
/*     */     private final RaiderEntity raider;
/*     */     
/*     */     private final float squaredDistance;
/*     */     
/* 419 */     public final TargetPredicate closeRaiderPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(8.0D).ignoreVisibility().ignoreDistanceScalingFactor(); public PatrolApproachGoal(IllagerEntity raider, float distance) { this.raider = (RaiderEntity)raider;
/* 420 */       this.squaredDistance = distance * distance;
/* 421 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK)); }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 426 */       LivingEntity livingEntity = this.raider.getAttacker();
/* 427 */       return (this.raider.getRaid() == null && RaiderEntity.method_19632(this.raider) && this.raider.getTarget() != null && !this.raider.isAttacking() && (livingEntity == null || livingEntity.getType() != EntityType.PLAYER));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 436 */       super.start();
/* 437 */       this.raider.getNavigation().stop();
/*     */       
/* 439 */       List<RaiderEntity> list = getServerWorld((Entity)this.raider).getTargets(RaiderEntity.class, this.closeRaiderPredicate, (LivingEntity)this.raider, this.raider.getBoundingBox().expand(8.0D, 8.0D, 8.0D));
/* 440 */       for (RaiderEntity raiderEntity : list) {
/* 441 */         raiderEntity.setTarget(this.raider.getTarget());
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 447 */       super.stop();
/* 448 */       LivingEntity livingEntity = this.raider.getTarget();
/* 449 */       if (livingEntity != null) {
/* 450 */         List<RaiderEntity> list = getServerWorld((Entity)this.raider).getTargets(RaiderEntity.class, this.closeRaiderPredicate, (LivingEntity)this.raider, this.raider.getBoundingBox().expand(8.0D, 8.0D, 8.0D));
/* 451 */         for (RaiderEntity raiderEntity : list) {
/* 452 */           raiderEntity.setTarget(livingEntity);
/* 453 */           raiderEntity.setAttacking(true);
/*     */         } 
/*     */         
/* 456 */         this.raider.setAttacking(true);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 462 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 467 */       LivingEntity livingEntity = this.raider.getTarget();
/* 468 */       if (livingEntity == null)
/* 469 */         return;  if (this.raider.squaredDistanceTo((Entity)livingEntity) > this.squaredDistance) {
/* 470 */         this.raider.getLookControl().lookAt((Entity)livingEntity, 30.0F, 30.0F);
/* 471 */         if (RaiderEntity.method_20035(this.raider).nextInt(50) == 0) {
/* 472 */           this.raider.playAmbientSound();
/*     */         }
/*     */       } else {
/* 475 */         this.raider.setAttacking(true);
/*     */       } 
/*     */       
/* 478 */       super.tick();
/*     */     }
/*     */   }
/*     */   
/*     */   public class PickUpBannerAsLeaderGoal<T extends RaiderEntity>
/*     */     extends Goal {
/*     */     private final T actor;
/*     */     private Int2LongOpenHashMap bannerItemCache;
/*     */     @Nullable
/*     */     private Path path;
/*     */     @Nullable
/*     */     private ItemEntity bannerItemEntity;
/*     */     
/*     */     public PickUpBannerAsLeaderGoal(RaiderEntity raiderEntity, T actor) {
/* 492 */       this.bannerItemCache = new Int2LongOpenHashMap(); this.actor = actor;
/* 493 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 498 */       if (shouldStop()) {
/* 499 */         return false;
/*     */       }
/* 501 */       Int2LongOpenHashMap int2LongOpenHashMap = new Int2LongOpenHashMap();
/* 502 */       double d = this.field_52512.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*     */       
/* 504 */       List<ItemEntity> list = this.actor.getWorld().getEntitiesByClass(ItemEntity.class, this.actor.getBoundingBox().expand(d, 8.0D, d), RaiderEntity.OBTAINABLE_OMINOUS_BANNER_PREDICATE);
/*     */       
/* 506 */       for (ItemEntity itemEntity : list) {
/* 507 */         long l = this.bannerItemCache.getOrDefault(itemEntity.getId(), Long.MIN_VALUE);
/* 508 */         if (this.field_52512.getWorld().getTime() < l) {
/* 509 */           int2LongOpenHashMap.put(itemEntity.getId(), l); continue;
/*     */         } 
/* 511 */         Path path = this.actor.getNavigation().findPathTo((Entity)itemEntity, 1);
/* 512 */         if (path != null && path.reachesTarget()) {
/* 513 */           this.path = path;
/* 514 */           this.bannerItemEntity = itemEntity;
/* 515 */           return true;
/*     */         } 
/*     */         
/* 518 */         int2LongOpenHashMap.put(itemEntity.getId(), this.field_52512.getWorld().getTime() + 600L);
/*     */       } 
/*     */ 
/*     */       
/* 522 */       this.bannerItemCache = int2LongOpenHashMap;
/* 523 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 529 */       if (this.bannerItemEntity == null || this.path == null)
/* 530 */         return false; 
/* 531 */       if (this.bannerItemEntity.isRemoved()) {
/* 532 */         return false;
/*     */       }
/* 534 */       return this.path.isFinished() ? false : (!shouldStop());
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean shouldStop() {
/* 539 */       if (!this.actor.hasActiveRaid())
/* 540 */         return true; 
/* 541 */       if (this.actor.getRaid().isFinished())
/* 542 */         return true; 
/* 543 */       if (!this.actor.canLead()) {
/* 544 */         return true;
/*     */       }
/* 546 */       if (ItemStack.areEqual(this.actor.getEquippedStack(EquipmentSlot.HEAD), Raid.createOminousBanner((RegistryEntryLookup)this.actor.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN))))
/*     */       {
/* 548 */         return true;
/*     */       }
/* 550 */       RaiderEntity raiderEntity = this.field_52512.raid.getCaptain(this.actor.getWave());
/* 551 */       return (raiderEntity != null && raiderEntity.isAlive());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 557 */       this.actor.getNavigation().startMovingAlong(this.path, 1.149999976158142D);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 562 */       this.path = null;
/* 563 */       this.bannerItemEntity = null;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 568 */       if (this.bannerItemEntity != null && this.bannerItemEntity.isInRange((Entity)this.actor, 1.414D))
/* 569 */         this.actor.loot(castToServerWorld(this.field_52512.getWorld()), this.bannerItemEntity); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\raid\RaiderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */