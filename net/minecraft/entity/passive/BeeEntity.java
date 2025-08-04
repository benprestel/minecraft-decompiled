/*      */ package net.minecraft.entity.passive;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*      */ import java.util.Comparator;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Optional;
/*      */ import java.util.UUID;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.CropBlock;
/*      */ import net.minecraft.block.Fertilizable;
/*      */ import net.minecraft.block.FlowerBlock;
/*      */ import net.minecraft.block.StemBlock;
/*      */ import net.minecraft.block.SweetBerryBushBlock;
/*      */ import net.minecraft.block.TallPlantBlock;
/*      */ import net.minecraft.block.entity.BeehiveBlockEntity;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.BlockEntityType;
/*      */ import net.minecraft.block.enums.DoubleBlockHalf;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.Flutterer;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.ai.AboveGroundTargeting;
/*      */ import net.minecraft.entity.ai.NoPenaltySolidTargeting;
/*      */ import net.minecraft.entity.ai.NoWaterTargeting;
/*      */ import net.minecraft.entity.ai.control.FlightMoveControl;
/*      */ import net.minecraft.entity.ai.control.LookControl;
/*      */ import net.minecraft.entity.ai.control.MoveControl;
/*      */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*      */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*      */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*      */ import net.minecraft.entity.ai.goal.Goal;
/*      */ import net.minecraft.entity.ai.goal.GoalSelector;
/*      */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*      */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*      */ import net.minecraft.entity.ai.goal.SwimGoal;
/*      */ import net.minecraft.entity.ai.goal.TemptGoal;
/*      */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*      */ import net.minecraft.entity.ai.pathing.BirdNavigation;
/*      */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*      */ import net.minecraft.entity.ai.pathing.Path;
/*      */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.effect.StatusEffectInstance;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.entity.mob.Angerable;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.mob.PathAwareEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.item.BlockItem;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.server.network.DebugInfoSender;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.state.property.Properties;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.TimeHelper;
/*      */ import net.minecraft.util.annotation.Debug;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Position;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.poi.PointOfInterest;
/*      */ import net.minecraft.world.poi.PointOfInterestStorage;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class BeeEntity
/*      */   extends AnimalEntity
/*      */   implements Angerable, Flutterer
/*      */ {
/*      */   public static final float field_30271 = 120.32113F;
/*      */   public static final int field_28638 = MathHelper.ceil(1.4959966F);
/*      */   private static final TrackedData<Byte> BEE_FLAGS = DataTracker.registerData(BeeEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   private static final TrackedData<Integer> ANGER = DataTracker.registerData(BeeEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final int NEAR_TARGET_FLAG = 2;
/*      */   private static final int HAS_STUNG_FLAG = 4;
/*      */   private static final int HAS_NECTAR_FLAG = 8;
/*      */   private static final int MAX_LIFETIME_AFTER_STINGING = 1200;
/*      */   private static final int FLOWER_NAVIGATION_START_TICKS = 600;
/*      */   private static final int POLLINATION_FAIL_TICKS = 3600;
/*      */   private static final int field_30287 = 4;
/*      */   private static final int MAX_POLLINATED_CROPS = 10;
/*      */   private static final int NORMAL_DIFFICULTY_STING_POISON_DURATION = 10;
/*      */   private static final int HARD_DIFFICULTY_STING_POISON_DURATION = 18;
/*      */   private static final int TOO_FAR_DISTANCE = 48;
/*      */   private static final int field_30292 = 2;
/*      */   private static final int field_52456 = 24;
/*      */   private static final int field_52457 = 16;
/*      */   private static final int MIN_HIVE_RETURN_DISTANCE = 16;
/*      */   private static final int field_30294 = 20;
/*      */   public static final String CROPS_GROWN_SINCE_POLLINATION_KEY = "CropsGrownSincePollination";
/*      */   public static final String CANNOT_ENTER_HIVE_TICKS_KEY = "CannotEnterHiveTicks";
/*      */   public static final String TICKS_SINCE_POLLINATION_KEY = "TicksSincePollination";
/*      */   public static final String HAS_STUNG_KEY = "HasStung";
/*      */   public static final String HAS_NECTAR_KEY = "HasNectar";
/*      */   public static final String FLOWER_POS_KEY = "flower_pos";
/*      */   public static final String HIVE_POS_KEY = "hive_pos";
/*      */   public static final boolean DEFAULT_HAS_NECTAR = false;
/*      */   private static final boolean DEFAULT_HAS_STUNG = false;
/*      */   private static final int DEFAULT_TICKS_SINCE_POLLINATION = 0;
/*      */   private static final int DEFAULT_CANNOT_ENTER_HIVE_TICKS = 0;
/*      */   private static final int DEFAULT_CROPS_GROWN_SINCE_POLLINATION = 0;
/*      */   private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
/*      */   @Nullable
/*      */   private UUID angryAt;
/*      */   private float currentPitch;
/*      */   private float lastPitch;
/*      */   private int ticksSinceSting;
/*      */   int ticksSincePollination;
/*      */   private int cannotEnterHiveTicks;
/*      */   private int cropsGrownSincePollination;
/*      */   private static final int field_30274 = 200;
/*      */   int ticksLeftToFindHive;
/*      */   private static final int field_30275 = 200;
/*      */   private static final int field_52454 = 20;
/*      */   private static final int field_52455 = 60;
/*      */   int ticksUntilCanPollinate;
/*      */   @Nullable
/*      */   BlockPos flowerPos;
/*      */   @Nullable
/*      */   BlockPos hivePos;
/*      */   PollinateGoal pollinateGoal;
/*      */   MoveToHiveGoal moveToHiveGoal;
/*      */   private MoveToFlowerGoal moveToFlowerGoal;
/*      */   private int ticksInsideWater;
/*      */   
/*      */   public BeeEntity(EntityType<? extends BeeEntity> entityType, World world) {
/*  164 */     super((EntityType)entityType, world); this.ticksSincePollination = 0; this.cannotEnterHiveTicks = 0; this.cropsGrownSincePollination = 0; this.ticksUntilCanPollinate = MathHelper.nextInt(this.random, 20, 60);
/*  165 */     this.moveControl = (MoveControl)new FlightMoveControl((MobEntity)this, 20, true);
/*  166 */     this.lookControl = new BeeLookControl(this, (MobEntity)this);
/*  167 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0F);
/*  168 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*  169 */     setPathfindingPenalty(PathNodeType.WATER_BORDER, 16.0F);
/*  170 */     setPathfindingPenalty(PathNodeType.COCOA, -1.0F);
/*  171 */     setPathfindingPenalty(PathNodeType.FENCE, -1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  176 */     super.initDataTracker(builder);
/*  177 */     builder.add(BEE_FLAGS, Byte.valueOf((byte)0));
/*  178 */     builder.add(ANGER, Integer.valueOf(0));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/*  183 */     return world.getBlockState(pos).isAir() ? 10.0F : 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initGoals() {
/*  188 */     this.goalSelector.add(0, (Goal)new StingGoal(this, this, 1.399999976158142D, true));
/*  189 */     this.goalSelector.add(1, new EnterHiveGoal(this));
/*  190 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D));
/*  191 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.25D, stack -> stack.isIn(ItemTags.BEE_FOOD), false));
/*  192 */     this.goalSelector.add(3, new ValidateHiveGoal(this));
/*  193 */     this.goalSelector.add(3, new ValidateFlowerGoal(this));
/*  194 */     this.pollinateGoal = new PollinateGoal(this);
/*  195 */     this.goalSelector.add(4, this.pollinateGoal);
/*  196 */     this.goalSelector.add(5, (Goal)new FollowParentGoal(this, 1.25D));
/*  197 */     this.goalSelector.add(5, new FindHiveGoal(this));
/*  198 */     this.moveToHiveGoal = new MoveToHiveGoal(this);
/*  199 */     this.goalSelector.add(5, this.moveToHiveGoal);
/*  200 */     this.moveToFlowerGoal = new MoveToFlowerGoal(this);
/*  201 */     this.goalSelector.add(6, this.moveToFlowerGoal);
/*  202 */     this.goalSelector.add(7, new GrowCropsGoal(this));
/*  203 */     this.goalSelector.add(8, new BeeWanderAroundGoal(this));
/*  204 */     this.goalSelector.add(9, (Goal)new SwimGoal((MobEntity)this));
/*  205 */     this.targetSelector.add(1, (Goal)(new BeeRevengeGoal(this, this)).setGroupRevenge(new Class[0]));
/*  206 */     this.targetSelector.add(2, (Goal)new StingTargetGoal(this));
/*  207 */     this.targetSelector.add(3, (Goal)new UniversalAngerGoal((MobEntity)this, true));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  212 */     super.writeCustomData(view);
/*  213 */     view.putNullable("hive_pos", BlockPos.CODEC, this.hivePos);
/*  214 */     view.putNullable("flower_pos", BlockPos.CODEC, this.flowerPos);
/*  215 */     view.putBoolean("HasNectar", hasNectar());
/*  216 */     view.putBoolean("HasStung", hasStung());
/*  217 */     view.putInt("TicksSincePollination", this.ticksSincePollination);
/*  218 */     view.putInt("CannotEnterHiveTicks", this.cannotEnterHiveTicks);
/*  219 */     view.putInt("CropsGrownSincePollination", this.cropsGrownSincePollination);
/*  220 */     writeAngerToData(view);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  225 */     super.readCustomData(view);
/*  226 */     setHasNectar(view.getBoolean("HasNectar", false));
/*  227 */     setHasStung(view.getBoolean("HasStung", false));
/*  228 */     this.ticksSincePollination = view.getInt("TicksSincePollination", 0);
/*  229 */     this.cannotEnterHiveTicks = view.getInt("CannotEnterHiveTicks", 0);
/*  230 */     this.cropsGrownSincePollination = view.getInt("CropsGrownSincePollination", 0);
/*  231 */     this.hivePos = view.read("hive_pos", BlockPos.CODEC).orElse(null);
/*  232 */     this.flowerPos = view.read("flower_pos", BlockPos.CODEC).orElse(null);
/*  233 */     readAngerFromData(getWorld(), view);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean tryAttack(ServerWorld world, Entity target) {
/*  238 */     DamageSource damageSource = getDamageSources().sting((LivingEntity)this);
/*  239 */     boolean bl = target.damage(world, damageSource, (int)getAttributeValue(EntityAttributes.ATTACK_DAMAGE));
/*  240 */     if (bl) {
/*  241 */       EnchantmentHelper.onTargetDamaged(world, target, damageSource);
/*  242 */       if (target instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)target;
/*  243 */         livingEntity.setStingerCount(livingEntity.getStingerCount() + 1);
/*  244 */         int i = 0;
/*  245 */         if (getWorld().getDifficulty() == Difficulty.NORMAL) {
/*  246 */           i = 10;
/*  247 */         } else if (getWorld().getDifficulty() == Difficulty.HARD) {
/*  248 */           i = 18;
/*      */         } 
/*      */         
/*  251 */         if (i > 0) {
/*  252 */           livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, i * 20, 0), (Entity)this);
/*      */         } }
/*      */ 
/*      */       
/*  256 */       setHasStung(true);
/*  257 */       stopAnger();
/*  258 */       playSound(SoundEvents.ENTITY_BEE_STING, 1.0F, 1.0F);
/*      */     } 
/*      */     
/*  261 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  266 */     super.tick();
/*  267 */     if (hasNectar() && getCropsGrownSincePollination() < 10 && this.random.nextFloat() < 0.05F) {
/*  268 */       for (int i = 0; i < this.random.nextInt(2) + 1; i++) {
/*  269 */         addParticle(getWorld(), getX() - 0.30000001192092896D, getX() + 0.30000001192092896D, getZ() - 0.30000001192092896D, getZ() + 0.30000001192092896D, getBodyY(0.5D), (ParticleEffect)ParticleTypes.FALLING_NECTAR);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  275 */     updateBodyPitch();
/*      */   }
/*      */   
/*      */   private void addParticle(World world, double lastX, double x, double lastZ, double z, double y, ParticleEffect effect) {
/*  279 */     world.addParticleClient(effect, MathHelper.lerp(world.random.nextDouble(), lastX, x), y, MathHelper.lerp(world.random.nextDouble(), lastZ, z), 0.0D, 0.0D, 0.0D);
/*      */   }
/*      */   
/*      */   void startMovingTo(BlockPos pos) {
/*  283 */     Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)pos);
/*  284 */     int i = 0;
/*  285 */     BlockPos blockPos = getBlockPos();
/*  286 */     int j = (int)vec3d.y - blockPos.getY();
/*  287 */     if (j > 2) {
/*  288 */       i = 4;
/*  289 */     } else if (j < -2) {
/*  290 */       i = -4;
/*      */     } 
/*      */     
/*  293 */     int k = 6;
/*  294 */     int l = 8;
/*  295 */     int m = blockPos.getManhattanDistance((Vec3i)pos);
/*  296 */     if (m < 15) {
/*  297 */       k = m / 2;
/*  298 */       l = m / 2;
/*      */     } 
/*      */     
/*  301 */     Vec3d vec3d2 = NoWaterTargeting.find(this, k, l, i, vec3d, 0.3141592741012573D);
/*  302 */     if (vec3d2 == null)
/*  303 */       return;  this.navigation.setRangeMultiplier(0.5F);
/*  304 */     this.navigation.startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, 1.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public BlockPos getFlowerPos() {
/*  310 */     return this.flowerPos;
/*      */   }
/*      */   
/*      */   public boolean hasFlower() {
/*  314 */     return (this.flowerPos != null);
/*      */   }
/*      */   
/*      */   public void setFlowerPos(BlockPos flowerPos) {
/*  318 */     this.flowerPos = flowerPos;
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public int getMoveGoalTicks() {
/*  323 */     return Math.max(this.moveToHiveGoal.ticks, this.moveToFlowerGoal.ticks);
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public List<BlockPos> getPossibleHives() {
/*  328 */     return this.moveToHiveGoal.possibleHives;
/*      */   }
/*      */   
/*      */   private boolean failedPollinatingTooLong() {
/*  332 */     return (this.ticksSincePollination > 3600);
/*      */   }
/*      */   
/*      */   void clearHivePos() {
/*  336 */     this.hivePos = null;
/*  337 */     this.ticksLeftToFindHive = 200;
/*      */   }
/*      */   
/*      */   void clearFlowerPos() {
/*  341 */     this.flowerPos = null;
/*  342 */     this.ticksUntilCanPollinate = MathHelper.nextInt(this.random, 20, 60);
/*      */   }
/*      */   
/*      */   boolean canEnterHive() {
/*  346 */     if (this.cannotEnterHiveTicks > 0 || this.pollinateGoal.isRunning() || hasStung() || getTarget() != null)
/*      */     {
/*      */ 
/*      */       
/*  350 */       return false; } 
/*      */     boolean bl = (failedPollinatingTooLong() || isNightOrRaining(getWorld()) || hasNectar());
/*      */     return (bl && !isHiveNearFire());
/*      */   }
/*      */   public static boolean isNightOrRaining(World world) {
/*  355 */     return (world.getDimension().hasSkyLight() && (world.isNight() || world.isRaining()));
/*      */   }
/*      */   
/*      */   public void setCannotEnterHiveTicks(int cannotEnterHiveTicks) {
/*  359 */     this.cannotEnterHiveTicks = cannotEnterHiveTicks;
/*      */   }
/*      */   
/*      */   public float getBodyPitch(float tickProgress) {
/*  363 */     return MathHelper.lerp(tickProgress, this.lastPitch, this.currentPitch);
/*      */   }
/*      */   
/*      */   private void updateBodyPitch() {
/*  367 */     this.lastPitch = this.currentPitch;
/*  368 */     if (isNearTarget()) {
/*  369 */       this.currentPitch = Math.min(1.0F, this.currentPitch + 0.2F);
/*      */     } else {
/*  371 */       this.currentPitch = Math.max(0.0F, this.currentPitch - 0.24F);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void mobTick(ServerWorld world) {
/*  377 */     boolean bl = hasStung();
/*  378 */     if (isTouchingWater()) {
/*  379 */       this.ticksInsideWater++;
/*      */     } else {
/*  381 */       this.ticksInsideWater = 0;
/*      */     } 
/*      */     
/*  384 */     if (this.ticksInsideWater > 20) {
/*  385 */       damage(world, getDamageSources().drown(), 1.0F);
/*      */     }
/*      */     
/*  388 */     if (bl) {
/*  389 */       this.ticksSinceSting++;
/*  390 */       if (this.ticksSinceSting % 5 == 0 && this.random.nextInt(MathHelper.clamp(1200 - this.ticksSinceSting, 1, 1200)) == 0) {
/*  391 */         damage(world, getDamageSources().generic(), getHealth());
/*      */       }
/*      */     } 
/*      */     
/*  395 */     if (!hasNectar()) {
/*  396 */       this.ticksSincePollination++;
/*      */     }
/*      */     
/*  399 */     tickAngerLogic(world, false);
/*      */   }
/*      */   
/*      */   public void resetPollinationTicks() {
/*  403 */     this.ticksSincePollination = 0;
/*      */   }
/*      */   
/*      */   private boolean isHiveNearFire() {
/*  407 */     BeehiveBlockEntity beehiveBlockEntity = getHive();
/*  408 */     return (beehiveBlockEntity != null && beehiveBlockEntity.isNearFire());
/*      */   }
/*      */ 
/*      */   
/*      */   public int getAngerTime() {
/*  413 */     return ((Integer)this.dataTracker.get(ANGER)).intValue();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAngerTime(int angerTime) {
/*  418 */     this.dataTracker.set(ANGER, Integer.valueOf(angerTime));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public UUID getAngryAt() {
/*  424 */     return this.angryAt;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setAngryAt(@Nullable UUID angryAt) {
/*  429 */     this.angryAt = angryAt;
/*      */   }
/*      */ 
/*      */   
/*      */   public void chooseRandomAngerTime() {
/*  434 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*      */   }
/*      */   
/*      */   private boolean doesHiveHaveSpace(BlockPos pos) {
/*  438 */     BlockEntity blockEntity = getWorld().getBlockEntity(pos);
/*  439 */     return (blockEntity instanceof BeehiveBlockEntity) ? (!((BeehiveBlockEntity)blockEntity).isFullOfBees()) : false;
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public boolean hasHivePos() {
/*  444 */     return (this.hivePos != null);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   @Debug
/*      */   public BlockPos getHivePos() {
/*  450 */     return this.hivePos;
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public GoalSelector getGoalSelector() {
/*  455 */     return this.goalSelector;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void sendAiDebugData() {
/*  460 */     super.sendAiDebugData();
/*  461 */     DebugInfoSender.sendBeeDebugData(this);
/*      */   }
/*      */   
/*      */   int getCropsGrownSincePollination() {
/*  465 */     return this.cropsGrownSincePollination;
/*      */   }
/*      */   
/*      */   private void resetCropCounter() {
/*  469 */     this.cropsGrownSincePollination = 0;
/*      */   }
/*      */   
/*      */   void addCropCounter() {
/*  473 */     this.cropsGrownSincePollination++;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*  478 */     super.tickMovement();
/*  479 */     if (!(getWorld()).isClient) {
/*  480 */       if (this.cannotEnterHiveTicks > 0) {
/*  481 */         this.cannotEnterHiveTicks--;
/*      */       }
/*      */       
/*  484 */       if (this.ticksLeftToFindHive > 0) {
/*  485 */         this.ticksLeftToFindHive--;
/*      */       }
/*      */       
/*  488 */       if (this.ticksUntilCanPollinate > 0) {
/*  489 */         this.ticksUntilCanPollinate--;
/*      */       }
/*      */       
/*  492 */       boolean bl = (hasAngerTime() && !hasStung() && getTarget() != null && getTarget().squaredDistanceTo((Entity)this) < 4.0D);
/*  493 */       setNearTarget(bl);
/*  494 */       if (this.age % 20 == 0 && !hasValidHive()) {
/*  495 */         this.hivePos = null;
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   BeehiveBlockEntity getHive() {
/*  502 */     if (this.hivePos == null) {
/*  503 */       return null;
/*      */     }
/*  505 */     return isTooFar(this.hivePos) ? null : getWorld().getBlockEntity(this.hivePos, BlockEntityType.BEEHIVE).orElse(null);
/*      */   }
/*      */ 
/*      */   
/*      */   boolean hasValidHive() {
/*  510 */     return (getHive() != null);
/*      */   }
/*      */   
/*      */   public boolean hasNectar() {
/*  514 */     return getBeeFlag(8);
/*      */   }
/*      */   
/*      */   void setHasNectar(boolean hasNectar) {
/*  518 */     if (hasNectar) {
/*  519 */       resetPollinationTicks();
/*      */     }
/*      */     
/*  522 */     setBeeFlag(8, hasNectar);
/*      */   }
/*      */   
/*      */   public boolean hasStung() {
/*  526 */     return getBeeFlag(4);
/*      */   }
/*      */   
/*      */   private void setHasStung(boolean hasStung) {
/*  530 */     setBeeFlag(4, hasStung);
/*      */   }
/*      */   
/*      */   private boolean isNearTarget() {
/*  534 */     return getBeeFlag(2);
/*      */   }
/*      */   
/*      */   private void setNearTarget(boolean nearTarget) {
/*  538 */     setBeeFlag(2, nearTarget);
/*      */   }
/*      */   
/*      */   boolean isTooFar(BlockPos pos) {
/*  542 */     return !isWithinDistance(pos, 48);
/*      */   }
/*      */   
/*      */   private void setBeeFlag(int bit, boolean value) {
/*  546 */     if (value) {
/*  547 */       this.dataTracker.set(BEE_FLAGS, Byte.valueOf((byte)(((Byte)this.dataTracker.get(BEE_FLAGS)).byteValue() | bit)));
/*      */     } else {
/*  549 */       this.dataTracker.set(BEE_FLAGS, Byte.valueOf((byte)(((Byte)this.dataTracker.get(BEE_FLAGS)).byteValue() & (bit ^ 0xFFFFFFFF))));
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean getBeeFlag(int location) {
/*  554 */     return ((((Byte)this.dataTracker.get(BEE_FLAGS)).byteValue() & location) != 0);
/*      */   }
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createBeeAttributes() {
/*  558 */     return AnimalEntity.createAnimalAttributes()
/*  559 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/*  560 */       .add(EntityAttributes.FLYING_SPEED, 0.6000000238418579D)
/*  561 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/*  562 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   protected EntityNavigation createNavigation(World world) {
/*  567 */     BirdNavigation birdNavigation = new BirdNavigation(this, (MobEntity)this, world)
/*      */       {
/*      */         public boolean isValidPosition(BlockPos pos) {
/*  570 */           return !this.world.getBlockState(pos.down()).isAir();
/*      */         }
/*      */ 
/*      */         
/*      */         public void tick() {
/*  575 */           if (this.field_20364.pollinateGoal.isRunning())
/*  576 */             return;  super.tick();
/*      */         }
/*      */       };
/*      */     
/*  580 */     birdNavigation.setCanOpenDoors(false);
/*  581 */     birdNavigation.setCanSwim(false);
/*  582 */     birdNavigation.setMaxFollowRange(48.0F);
/*  583 */     return (EntityNavigation)birdNavigation;
/*      */   }
/*      */ 
/*      */   
/*      */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/*  588 */     ItemStack itemStack = player.getStackInHand(hand);
/*  589 */     if (isBreedingItem(itemStack)) { Item item = itemStack.getItem(); if (item instanceof BlockItem) { BlockItem blockItem = (BlockItem)item; Block block = blockItem.getBlock(); if (block instanceof FlowerBlock) { FlowerBlock flowerBlock = (FlowerBlock)block;
/*  590 */           StatusEffectInstance statusEffectInstance = flowerBlock.getContactEffect();
/*  591 */           if (statusEffectInstance != null) {
/*  592 */             eat(player, hand, itemStack);
/*  593 */             if (!(getWorld()).isClient) {
/*  594 */               addStatusEffect(statusEffectInstance);
/*      */             }
/*      */             
/*  597 */             return (ActionResult)ActionResult.SUCCESS;
/*      */           }  }
/*      */          }
/*      */        }
/*  601 */      return super.interactMob(player, hand);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBreedingItem(ItemStack stack) {
/*  606 */     return stack.isIn(ItemTags.BEE_FOOD);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void playStepSound(BlockPos pos, BlockState state) {}
/*      */ 
/*      */   
/*      */   protected SoundEvent getAmbientSound() {
/*  615 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getHurtSound(DamageSource source) {
/*  620 */     return SoundEvents.ENTITY_BEE_HURT;
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getDeathSound() {
/*  625 */     return SoundEvents.ENTITY_BEE_DEATH;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getSoundVolume() {
/*  630 */     return 0.4F;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public BeeEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*  635 */     return (BeeEntity)EntityType.BEE.create((World)serverWorld, SpawnReason.BREEDING);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*      */ 
/*      */   
/*      */   public boolean isFlappingWings() {
/*  644 */     return (isInAir() && this.age % field_28638 == 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInAir() {
/*  649 */     return !isOnGround();
/*      */   }
/*      */   
/*      */   public void onHoneyDelivered() {
/*  653 */     setHasNectar(false);
/*  654 */     resetCropCounter();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  659 */     if (isInvulnerableTo(world, source)) {
/*  660 */       return false;
/*      */     }
/*  662 */     this.pollinateGoal.cancel();
/*  663 */     return super.damage(world, source, amount);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void swimUpward(TagKey<Fluid> fluid) {
/*  669 */     setVelocity(getVelocity().add(0.0D, 0.01D, 0.0D));
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d getLeashOffset() {
/*  674 */     return new Vec3d(0.0D, (0.5F * getStandingEyeHeight()), (getWidth() * 0.2F));
/*      */   }
/*      */   
/*      */   boolean isWithinDistance(BlockPos pos, int distance) {
/*  678 */     return pos.isWithinDistance((Vec3i)getBlockPos(), distance);
/*      */   }
/*      */   
/*      */   public void setHivePos(BlockPos pos) {
/*  682 */     this.hivePos = pos;
/*      */   }
/*      */   
/*      */   public static boolean isAttractive(BlockState state) {
/*  686 */     if (state.isIn(BlockTags.BEE_ATTRACTIVE)) {
/*  687 */       if (((Boolean)state.get((Property)Properties.WATERLOGGED, Boolean.valueOf(false))).booleanValue()) {
/*  688 */         return false;
/*      */       }
/*  690 */       return state.isOf(Blocks.SUNFLOWER) ? ((state.get((Property)TallPlantBlock.HALF) == DoubleBlockHalf.UPPER)) : true;
/*      */     } 
/*      */     
/*  693 */     return false;
/*      */   }
/*      */   
/*      */   private class BeeLookControl
/*      */     extends LookControl {
/*      */     BeeLookControl(BeeEntity beeEntity, MobEntity entity) {
/*  699 */       super(entity);
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/*  704 */       if (this.field_20376.hasAngerTime())
/*  705 */         return;  super.tick();
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected boolean shouldStayHorizontal() {
/*  711 */       return !this.field_20376.pollinateGoal.isRunning();
/*      */     }
/*      */   }
/*      */   
/*      */   private class BeeRevengeGoal extends RevengeGoal {
/*      */     BeeRevengeGoal(BeeEntity beeEntity, BeeEntity bee) {
/*  717 */       super(bee, new Class[0]);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/*  722 */       return (this.field_20374.hasAngerTime() && super.shouldContinue());
/*      */     }
/*      */ 
/*      */     
/*      */     protected void setMobEntityTarget(MobEntity mob, LivingEntity target) {
/*  727 */       if (mob instanceof BeeEntity && this.mob.canSee((Entity)target))
/*  728 */         mob.setTarget(target); 
/*      */     }
/*      */   }
/*      */   
/*      */   private class BeeWanderAroundGoal
/*      */     extends Goal {
/*      */     BeeWanderAroundGoal(BeeEntity beeEntity) {
/*  735 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  740 */       return (BeeEntity.method_36631(this.field_20380).isIdle() && BeeEntity.method_21765(this.field_20380).nextInt(10) == 0);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/*  745 */       return BeeEntity.method_36632(this.field_20380).isFollowingPath();
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  750 */       Vec3d vec3d = getRandomLocation();
/*  751 */       if (vec3d != null) {
/*  752 */         BeeEntity.method_36634(this.field_20380).startMovingAlong(BeeEntity.method_36633(this.field_20380).findPathTo(BlockPos.ofFloored((Position)vec3d), 1), 1.0D);
/*      */       }
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     private Vec3d getRandomLocation() {
/*      */       Vec3d vec3d2;
/*  759 */       if (this.field_20380.hasValidHive() && !this.field_20380.isWithinDistance(this.field_20380.hivePos, getMaxWanderDistance())) {
/*  760 */         Vec3d vec3d = Vec3d.ofCenter((Vec3i)this.field_20380.hivePos);
/*  761 */         vec3d2 = vec3d.subtract(this.field_20380.getPos()).normalize();
/*      */       } else {
/*  763 */         vec3d2 = this.field_20380.getRotationVec(0.0F);
/*      */       } 
/*      */       
/*  766 */       int i = 8;
/*  767 */       Vec3d vec3d3 = AboveGroundTargeting.find(this.field_20380, 8, 7, vec3d2.x, vec3d2.z, 1.5707964F, 3, 1);
/*  768 */       return (vec3d3 != null) ? vec3d3 : NoPenaltySolidTargeting.find(this.field_20380, 8, 4, -2, vec3d2.x, vec3d2.z, 1.5707963705062866D);
/*      */     }
/*      */     
/*      */     private int getMaxWanderDistance() {
/*  772 */       int i = (this.field_20380.hasHivePos() || this.field_20380.hasFlower()) ? 24 : 16;
/*  773 */       return 48 - i;
/*      */     } }
/*      */   private class EnterHiveGoal extends NotAngryGoal { EnterHiveGoal(BeeEntity beeEntity) {
/*      */       super(beeEntity);
/*      */     }
/*      */     
/*      */     public boolean canBeeStart() {
/*  780 */       if (this.field_20367.hivePos != null && this.field_20367.canEnterHive() && this.field_20367.hivePos.isWithinDistance((Position)this.field_20367.getPos(), 2.0D)) {
/*  781 */         BeehiveBlockEntity beehiveBlockEntity = this.field_20367.getHive();
/*  782 */         if (beehiveBlockEntity != null)
/*  783 */           if (beehiveBlockEntity.isFullOfBees()) {
/*      */ 
/*      */ 
/*      */             
/*  787 */             this.field_20367.hivePos = null;
/*      */           } else {
/*      */             return true;
/*      */           }  
/*  791 */       }  return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/*  796 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  801 */       BeehiveBlockEntity beehiveBlockEntity = this.field_20367.getHive();
/*  802 */       if (beehiveBlockEntity != null)
/*  803 */         beehiveBlockEntity.tryEnterHive(this.field_20367); 
/*      */     } }
/*      */ 
/*      */   
/*      */   private class FindHiveGoal
/*      */     extends NotAngryGoal
/*      */   {
/*      */     public boolean canBeeStart() {
/*  811 */       return (this.field_20375.ticksLeftToFindHive == 0 && !this.field_20375.hasHivePos() && this.field_20375.canEnterHive());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/*  816 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  821 */       this.field_20375.ticksLeftToFindHive = 200;
/*  822 */       List<BlockPos> list = getNearbyFreeHives();
/*  823 */       if (list.isEmpty())
/*  824 */         return;  for (BlockPos blockPos : list) {
/*  825 */         if (!this.field_20375.moveToHiveGoal.isPossibleHive(blockPos)) {
/*  826 */           this.field_20375.hivePos = blockPos;
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*  831 */       this.field_20375.moveToHiveGoal.clearPossibleHives();
/*  832 */       this.field_20375.hivePos = list.get(0);
/*      */     }
/*      */ 
/*      */     
/*      */     private List<BlockPos> getNearbyFreeHives() {
/*  837 */       BlockPos blockPos = this.field_20375.getBlockPos();
/*  838 */       PointOfInterestStorage pointOfInterestStorage = ((ServerWorld)this.field_20375.getWorld()).getPointOfInterestStorage();
/*      */       
/*  840 */       Stream<PointOfInterest> stream = pointOfInterestStorage.getInCircle(poiType -> poiType.isIn(PointOfInterestTypeTags.BEE_HOME), blockPos, 20, PointOfInterestStorage.OccupationStatus.ANY);
/*      */       
/*  842 */       return (List<BlockPos>)stream.map(PointOfInterest::getPos)
/*  843 */         .filter(this.field_20375::doesHiveHaveSpace)
/*  844 */         .sorted(Comparator.comparingDouble(blockPos2 -> blockPos2.getSquaredDistance((Vec3i)blockPos))).collect(Collectors.toList());
/*      */     }
/*      */     FindHiveGoal(BeeEntity beeEntity) {
/*      */       super(beeEntity);
/*      */     } }
/*      */   private class GrowCropsGoal extends NotAngryGoal { static final int field_30299 = 30;
/*      */     GrowCropsGoal(BeeEntity beeEntity) {
/*      */       super(beeEntity);
/*      */     }
/*      */     public boolean canBeeStart() {
/*  854 */       if (this.field_20373.getCropsGrownSincePollination() >= 10) {
/*  855 */         return false;
/*      */       }
/*  857 */       return (BeeEntity.method_21803(this.field_20373).nextFloat() < 0.3F) ? false : ((this.field_20373.hasNectar() && this.field_20373.hasValidHive()));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/*  863 */       return canBeeStart();
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/*  868 */       if (BeeEntity.method_36630(this.field_20373).nextInt(getTickCount(30)) != 0)
/*  869 */         return;  for (int i = 1; i <= 2; i++) {
/*  870 */         BlockPos blockPos = this.field_20373.getBlockPos().down(i);
/*  871 */         BlockState blockState = this.field_20373.getWorld().getBlockState(blockPos);
/*  872 */         Block block = blockState.getBlock();
/*  873 */         BlockState blockState2 = null;
/*  874 */         if (blockState.isIn(BlockTags.BEE_GROWABLES)) {
/*  875 */           if (block instanceof CropBlock) { CropBlock cropBlock = (CropBlock)block;
/*  876 */             if (!cropBlock.isMature(blockState)) {
/*  877 */               blockState2 = cropBlock.withAge(cropBlock.getAge(blockState) + 1);
/*      */             } }
/*  879 */           else if (block instanceof StemBlock)
/*  880 */           { int j = ((Integer)blockState.get((Property)StemBlock.AGE)).intValue();
/*  881 */             if (j < 7) {
/*  882 */               blockState2 = (BlockState)blockState.with((Property)StemBlock.AGE, Integer.valueOf(j + 1));
/*      */             } }
/*  884 */           else if (blockState.isOf(Blocks.SWEET_BERRY_BUSH))
/*  885 */           { int j = ((Integer)blockState.get((Property)SweetBerryBushBlock.AGE)).intValue();
/*  886 */             if (j < 3) {
/*  887 */               blockState2 = (BlockState)blockState.with((Property)SweetBerryBushBlock.AGE, Integer.valueOf(j + 1));
/*      */             } }
/*  889 */           else if (blockState.isOf(Blocks.CAVE_VINES) || blockState.isOf(Blocks.CAVE_VINES_PLANT))
/*  890 */           { Fertilizable fertilizable = (Fertilizable)blockState.getBlock();
/*  891 */             if (fertilizable.isFertilizable((WorldView)this.field_20373.getWorld(), blockPos, blockState)) {
/*  892 */               fertilizable.grow((ServerWorld)this.field_20373.getWorld(), BeeEntity.method_61460(this.field_20373), blockPos, blockState);
/*  893 */               blockState2 = this.field_20373.getWorld().getBlockState(blockPos);
/*      */             }  }
/*      */ 
/*      */           
/*  897 */           if (blockState2 != null) {
/*  898 */             this.field_20373.getWorld().syncWorldEvent(2011, blockPos, 15);
/*  899 */             this.field_20373.getWorld().setBlockState(blockPos, blockState2);
/*  900 */             this.field_20373.addCropCounter();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   public class MoveToFlowerGoal
/*      */     extends NotAngryGoal {
/*      */     private static final int MAX_FLOWER_NAVIGATION_TICKS = 2400;
/*      */     int ticks;
/*      */     
/*      */     MoveToFlowerGoal(BeeEntity beeEntity) {
/*  913 */       super(beeEntity); setControls(EnumSet.of(Goal.Control.MOVE));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeStart() {
/*  918 */       return (this.field_20372.flowerPos != null && 
/*  919 */         !this.field_20372.hasPositionTarget() && 
/*  920 */         shouldMoveToFlower() && 
/*  921 */         !this.field_20372.isWithinDistance(this.field_20372.flowerPos, 2));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/*  926 */       return canBeeStart();
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  931 */       this.ticks = 0;
/*  932 */       super.start();
/*      */     }
/*      */ 
/*      */     
/*      */     public void stop() {
/*  937 */       this.ticks = 0;
/*  938 */       BeeEntity.method_24001(this.field_20372).stop();
/*  939 */       BeeEntity.method_24002(this.field_20372).resetRangeMultiplier();
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/*  944 */       if (this.field_20372.flowerPos == null)
/*  945 */         return;  this.ticks++;
/*  946 */       if (this.ticks > getTickCount(2400)) {
/*  947 */         this.field_20372.clearFlowerPos(); return;
/*  948 */       }  if (BeeEntity.method_24003(this.field_20372).isFollowingPath())
/*  949 */         return;  if (this.field_20372.isTooFar(this.field_20372.flowerPos)) {
/*  950 */         this.field_20372.clearFlowerPos(); return;
/*      */       } 
/*  952 */       this.field_20372.startMovingTo(this.field_20372.flowerPos);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private boolean shouldMoveToFlower() {
/*  959 */       return (this.field_20372.ticksSincePollination > 600);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Debug
/*      */   public class MoveToHiveGoal
/*      */     extends NotAngryGoal
/*      */   {
/*      */     public static final int field_30295 = 2400;
/*      */     
/*      */     int ticks;
/*      */     
/*      */     private static final int field_30296 = 3;
/*      */     
/*  975 */     final List<BlockPos> possibleHives = Lists.newArrayList(); @Nullable private Path path; MoveToHiveGoal(BeeEntity beeEntity) { super(beeEntity); setControls(EnumSet.of(Goal.Control.MOVE)); }
/*      */     
/*      */     private static final int field_30297 = 60; private int ticksUntilLost;
/*      */     
/*      */     public boolean canBeeStart() {
/*  980 */       return (this.field_20371.hivePos != null && 
/*  981 */         !this.field_20371.isTooFar(this.field_20371.hivePos) && 
/*  982 */         !this.field_20371.hasPositionTarget() && this.field_20371
/*  983 */         .canEnterHive() && 
/*  984 */         !isCloseEnough(this.field_20371.hivePos) && this.field_20371
/*  985 */         .getWorld().getBlockState(this.field_20371.hivePos).isIn(BlockTags.BEEHIVES));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/*  990 */       return canBeeStart();
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  995 */       this.ticks = 0;
/*  996 */       this.ticksUntilLost = 0;
/*  997 */       super.start();
/*      */     }
/*      */ 
/*      */     
/*      */     public void stop() {
/* 1002 */       this.ticks = 0;
/* 1003 */       this.ticksUntilLost = 0;
/* 1004 */       BeeEntity.method_23989(this.field_20371).stop();
/* 1005 */       BeeEntity.method_23991(this.field_20371).resetRangeMultiplier();
/*      */     }
/*      */     
/*      */     public void tick()
/*      */     {
/* 1010 */       if (this.field_20371.hivePos == null)
/* 1011 */         return;  this.ticks++;
/* 1012 */       if (this.ticks > getTickCount(2400)) {
/* 1013 */         makeChosenHivePossibleHive(); return;
/* 1014 */       }  if (BeeEntity.method_36635(this.field_20371).isFollowingPath())
/* 1015 */         return;  if (this.field_20371.isWithinDistance(this.field_20371.hivePos, 16)) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1022 */         boolean bl = startMovingToFar(this.field_20371.hivePos);
/* 1023 */         if (!bl) {
/* 1024 */           makeChosenHivePossibleHive();
/* 1025 */         } else if (this.path != null && BeeEntity.method_23994(this.field_20371).getCurrentPath().equalsPath(this.path)) {
/* 1026 */           this.ticksUntilLost++;
/* 1027 */           if (this.ticksUntilLost > 60) {
/* 1028 */             this.field_20371.clearHivePos();
/* 1029 */             this.ticksUntilLost = 0;
/*      */           } 
/*      */         } else {
/* 1032 */           this.path = BeeEntity.method_23976(this.field_20371).getCurrentPath();
/*      */         } 
/*      */         return;
/*      */       } 
/*      */       if (this.field_20371.isTooFar(this.field_20371.hivePos)) {
/*      */         this.field_20371.clearHivePos();
/*      */         return;
/*      */       } 
/* 1040 */       this.field_20371.startMovingTo(this.field_20371.hivePos); } private boolean startMovingToFar(BlockPos pos) { int i = this.field_20371.isWithinDistance(pos, 3) ? 1 : 2;
/* 1041 */       BeeEntity.method_23999(this.field_20371).setRangeMultiplier(10.0F);
/* 1042 */       BeeEntity.method_23980(this.field_20371).startMovingTo(pos.getX(), pos.getY(), pos.getZ(), i, 1.0D);
/* 1043 */       return (BeeEntity.method_23982(this.field_20371).getCurrentPath() != null && BeeEntity.method_23985(this.field_20371).getCurrentPath().reachesTarget()); }
/*      */ 
/*      */     
/*      */     boolean isPossibleHive(BlockPos pos) {
/* 1047 */       return this.possibleHives.contains(pos);
/*      */     }
/*      */     
/*      */     private void addPossibleHive(BlockPos pos) {
/* 1051 */       this.possibleHives.add(pos);
/*      */       
/* 1053 */       while (this.possibleHives.size() > 3) {
/* 1054 */         this.possibleHives.remove(0);
/*      */       }
/*      */     }
/*      */     
/*      */     void clearPossibleHives() {
/* 1059 */       this.possibleHives.clear();
/*      */     }
/*      */     
/*      */     private void makeChosenHivePossibleHive() {
/* 1063 */       if (this.field_20371.hivePos != null) {
/* 1064 */         addPossibleHive(this.field_20371.hivePos);
/*      */       }
/*      */       
/* 1067 */       this.field_20371.clearHivePos();
/*      */     }
/*      */     
/*      */     private boolean isCloseEnough(BlockPos pos) {
/* 1071 */       if (this.field_20371.isWithinDistance(pos, 2)) {
/* 1072 */         return true;
/*      */       }
/* 1074 */       Path path = BeeEntity.method_24000(this.field_20371).getCurrentPath();
/* 1075 */       return (path != null && path.getTarget().equals(pos) && path.reachesTarget() && path.isFinished());
/*      */     }
/*      */   }
/*      */   
/*      */   private abstract class NotAngryGoal extends Goal {
/*      */     NotAngryGoal(BeeEntity beeEntity) {}
/*      */     
/*      */     public abstract boolean canBeeStart();
/*      */     
/*      */     public abstract boolean canBeeContinue();
/*      */     
/*      */     public boolean canStart() {
/* 1087 */       return (canBeeStart() && !this.field_20365.hasAngerTime());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/* 1092 */       return (canBeeContinue() && !this.field_20365.hasAngerTime());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private class PollinateGoal
/*      */     extends NotAngryGoal
/*      */   {
/*      */     private static final int field_30300 = 400;
/*      */     private static final double field_30303 = 0.1D;
/*      */     private static final int field_30304 = 25;
/*      */     private static final float field_30305 = 0.35F;
/*      */     private static final float field_30306 = 0.6F;
/*      */     private static final float field_30307 = 0.33333334F;
/*      */     private static final int field_52458 = 5;
/*      */     private int pollinationTicks;
/*      */     private int lastPollinationTick;
/*      */     private boolean running;
/*      */     @Nullable
/*      */     private Vec3d nextTarget;
/*      */     private int ticks;
/*      */     private static final int field_30308 = 600;
/* 1114 */     private Long2LongOpenHashMap unreachableFlowerPosCache = new Long2LongOpenHashMap(); PollinateGoal(BeeEntity beeEntity) { super(beeEntity); setControls(EnumSet.of(Goal.Control.MOVE)); }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean canBeeStart() {
/* 1119 */       if (this.field_20377.ticksUntilCanPollinate > 0)
/* 1120 */         return false; 
/* 1121 */       if (this.field_20377.hasNectar())
/* 1122 */         return false; 
/* 1123 */       if (this.field_20377.getWorld().isRaining()) {
/* 1124 */         return false;
/*      */       }
/* 1126 */       Optional<BlockPos> optional = getFlower();
/* 1127 */       if (optional.isPresent()) {
/* 1128 */         this.field_20377.flowerPos = optional.get();
/* 1129 */         BeeEntity.method_23967(this.field_20377).startMovingTo(this.field_20377.flowerPos.getX() + 0.5D, this.field_20377.flowerPos.getY() + 0.5D, this.field_20377.flowerPos.getZ() + 0.5D, 1.2000000476837158D);
/*      */         
/* 1131 */         return true;
/*      */       } 
/* 1133 */       this.field_20377.ticksUntilCanPollinate = MathHelper.nextInt(BeeEntity.method_21795(this.field_20377), 20, 60);
/* 1134 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/* 1141 */       if (!this.running)
/* 1142 */         return false; 
/* 1143 */       if (!this.field_20377.hasFlower())
/* 1144 */         return false; 
/* 1145 */       if (this.field_20377.getWorld().isRaining()) {
/* 1146 */         return false;
/*      */       }
/* 1148 */       return completedPollination() ? ((BeeEntity.method_21796(this.field_20377).nextFloat() < 0.2F)) : true;
/*      */     }
/*      */ 
/*      */     
/*      */     private boolean completedPollination() {
/* 1153 */       return (this.pollinationTicks > 400);
/*      */     }
/*      */     
/*      */     boolean isRunning() {
/* 1157 */       return this.running;
/*      */     }
/*      */     
/*      */     void cancel() {
/* 1161 */       this.running = false;
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/* 1166 */       this.pollinationTicks = 0;
/* 1167 */       this.ticks = 0;
/* 1168 */       this.lastPollinationTick = 0;
/* 1169 */       this.running = true;
/* 1170 */       this.field_20377.resetPollinationTicks();
/*      */     }
/*      */ 
/*      */     
/*      */     public void stop() {
/* 1175 */       if (completedPollination()) {
/* 1176 */         this.field_20377.setHasNectar(true);
/*      */       }
/*      */       
/* 1179 */       this.running = false;
/* 1180 */       BeeEntity.method_23993(this.field_20377).stop();
/* 1181 */       this.field_20377.ticksUntilCanPollinate = 200;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldRunEveryTick() {
/* 1186 */       return true;
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/* 1191 */       if (!this.field_20377.hasFlower())
/* 1192 */         return;  this.ticks++;
/* 1193 */       if (this.ticks > 600) {
/* 1194 */         this.field_20377.clearFlowerPos();
/* 1195 */         this.running = false;
/* 1196 */         this.field_20377.ticksUntilCanPollinate = 200; return;
/*      */       } 
/* 1198 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.field_20377.flowerPos).add(0.0D, 0.6000000238418579D, 0.0D);
/* 1199 */       if (vec3d.distanceTo(this.field_20377.getPos()) > 1.0D) {
/* 1200 */         this.nextTarget = vec3d;
/* 1201 */         moveToNextTarget(); return;
/*      */       } 
/* 1203 */       if (this.nextTarget == null) {
/* 1204 */         this.nextTarget = vec3d;
/*      */       }
/*      */       
/* 1207 */       boolean bl = (this.field_20377.getPos().distanceTo(this.nextTarget) <= 0.1D);
/* 1208 */       boolean bl2 = true;
/* 1209 */       if (!bl && this.ticks > 600) {
/* 1210 */         this.field_20377.clearFlowerPos(); return;
/*      */       } 
/* 1212 */       if (bl) {
/* 1213 */         boolean bl3 = (BeeEntity.method_23739(this.field_20377).nextInt(25) == 0);
/* 1214 */         if (bl3) {
/* 1215 */           this.nextTarget = new Vec3d(vec3d.getX() + getRandomOffset(), vec3d.getY(), vec3d.getZ() + getRandomOffset());
/* 1216 */           BeeEntity.method_23995(this.field_20377).stop();
/*      */         } else {
/* 1218 */           bl2 = false;
/*      */         } 
/*      */         
/* 1221 */         this.field_20377.getLookControl().lookAt(vec3d.getX(), vec3d.getY(), vec3d.getZ());
/*      */       } 
/*      */       
/* 1224 */       if (bl2) {
/* 1225 */         moveToNextTarget();
/*      */       }
/*      */       
/* 1228 */       this.pollinationTicks++;
/* 1229 */       if (BeeEntity.method_21798(this.field_20377).nextFloat() < 0.05F && this.pollinationTicks > this.lastPollinationTick + 60) {
/* 1230 */         this.lastPollinationTick = this.pollinationTicks;
/* 1231 */         this.field_20377.playSound(SoundEvents.ENTITY_BEE_POLLINATE, 1.0F, 1.0F);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private void moveToNextTarget() {
/* 1240 */       this.field_20377.getMoveControl().moveTo(this.nextTarget.getX(), this.nextTarget.getY(), this.nextTarget.getZ(), 0.3499999940395355D);
/*      */     }
/*      */     
/*      */     private float getRandomOffset() {
/* 1244 */       return (BeeEntity.method_23740(this.field_20377).nextFloat() * 2.0F - 1.0F) * 0.33333334F;
/*      */     }
/*      */     
/*      */     private Optional<BlockPos> getFlower() {
/* 1248 */       Iterable<BlockPos> iterable = BlockPos.iterateOutwards(this.field_20377.getBlockPos(), 5, 5, 5);
/* 1249 */       Long2LongOpenHashMap long2LongOpenHashMap = new Long2LongOpenHashMap();
/*      */       
/* 1251 */       for (BlockPos blockPos : iterable) {
/* 1252 */         long l = this.unreachableFlowerPosCache.getOrDefault(blockPos.asLong(), Long.MIN_VALUE);
/* 1253 */         if (this.field_20377.getWorld().getTime() < l) {
/* 1254 */           long2LongOpenHashMap.put(blockPos.asLong(), l); continue;
/* 1255 */         }  if (BeeEntity.isAttractive(this.field_20377.getWorld().getBlockState(blockPos))) {
/* 1256 */           Path path = BeeEntity.method_61459(this.field_20377).findPathTo(blockPos, 1);
/* 1257 */           if (path != null && path.reachesTarget()) {
/* 1258 */             return Optional.of(blockPos);
/*      */           }
/*      */           
/* 1261 */           long2LongOpenHashMap.put(blockPos.asLong(), this.field_20377.getWorld().getTime() + 600L);
/*      */         } 
/*      */       } 
/*      */       
/* 1265 */       this.unreachableFlowerPosCache = long2LongOpenHashMap;
/* 1266 */       return Optional.empty();
/*      */     }
/*      */   }
/*      */   
/*      */   private class StingGoal extends MeleeAttackGoal {
/*      */     StingGoal(BeeEntity beeEntity, PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) {
/* 1272 */       super(mob, speed, pauseWhenMobIdle);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1277 */       return (super.canStart() && this.field_20366.hasAngerTime() && !this.field_20366.hasStung());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/* 1282 */       return (super.shouldContinue() && this.field_20366.hasAngerTime() && !this.field_20366.hasStung());
/*      */     }
/*      */   }
/*      */   
/*      */   private static class StingTargetGoal extends ActiveTargetGoal<PlayerEntity> {
/*      */     StingTargetGoal(BeeEntity bee) {
/* 1288 */       super((MobEntity)bee, PlayerEntity.class, 10, true, false, bee::shouldAngerAt);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1293 */       return (canSting() && super.canStart());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/* 1298 */       boolean bl = canSting();
/* 1299 */       if (!bl || this.mob.getTarget() == null) {
/*      */ 
/*      */         
/* 1302 */         this.target = null;
/* 1303 */         return false;
/*      */       } 
/*      */       return super.shouldContinue();
/*      */     }
/*      */     private boolean canSting() {
/* 1308 */       BeeEntity beeEntity = (BeeEntity)this.mob;
/* 1309 */       return (beeEntity.hasAngerTime() && !beeEntity.hasStung());
/*      */     } }
/*      */   private class ValidateFlowerGoal extends NotAngryGoal { private final int ticksUntilNextValidate = MathHelper.nextInt(BeeEntity.method_61461(this.field_52460), 20, 40);
/*      */     private long lastValidateTime = -1L;
/*      */     
/*      */     ValidateFlowerGoal(BeeEntity beeEntity) {
/*      */       super(beeEntity);
/*      */     }
/*      */     
/*      */     public void start() {
/* 1319 */       if (this.field_52460.flowerPos != null && this.field_52460.getWorld().isPosLoaded(this.field_52460.flowerPos) && !isFlower(this.field_52460.flowerPos)) {
/* 1320 */         this.field_52460.clearFlowerPos();
/*      */       }
/*      */       
/* 1323 */       this.lastValidateTime = this.field_52460.getWorld().getTime();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeStart() {
/* 1328 */       return (this.field_52460.getWorld().getTime() > this.lastValidateTime + this.ticksUntilNextValidate);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/* 1333 */       return false;
/*      */     }
/*      */     
/*      */     private boolean isFlower(BlockPos pos) {
/* 1337 */       return BeeEntity.isAttractive(this.field_52460.getWorld().getBlockState(pos));
/*      */     } }
/*      */   private class ValidateHiveGoal extends NotAngryGoal { private final int ticksUntilNextValidate = MathHelper.nextInt(BeeEntity.method_61462(this.field_52463), 20, 40);
/*      */     private long lastValidateTime = -1L;
/*      */     
/*      */     ValidateHiveGoal(BeeEntity beeEntity) {
/*      */       super(beeEntity);
/*      */     }
/*      */     
/*      */     public void start() {
/* 1347 */       if (this.field_52463.hivePos != null && this.field_52463.getWorld().isPosLoaded(this.field_52463.hivePos) && !this.field_52463.hasValidHive()) {
/* 1348 */         this.field_52463.clearHivePos();
/*      */       }
/*      */       
/* 1351 */       this.lastValidateTime = this.field_52463.getWorld().getTime();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeStart() {
/* 1356 */       return (this.field_52463.getWorld().getTime() > this.lastValidateTime + this.ticksUntilNextValidate);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canBeeContinue() {
/* 1361 */       return false;
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\BeeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */