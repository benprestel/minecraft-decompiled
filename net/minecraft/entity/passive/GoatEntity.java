/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.GoatHornItem;
/*     */ import net.minecraft.item.Instrument;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsage;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.InstrumentTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class GoatEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   public static final EntityDimensions LONG_JUMPING_DIMENSIONS = EntityDimensions.changing(0.9F, 1.3F).scaled(0.7F);
/*     */   private static final int DEFAULT_ATTACK_DAMAGE = 2;
/*     */   private static final int BABY_ATTACK_DAMAGE = 1;
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super GoatEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.NEAREST_ITEMS, SensorType.NEAREST_ADULT, SensorType.HURT_BY, SensorType.GOAT_TEMPTATIONS);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATE_RECENTLY, MemoryModuleType.BREED_TARGET, MemoryModuleType.LONG_JUMP_COOLING_DOWN, MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, (Object[])new MemoryModuleType[] { MemoryModuleType.IS_TEMPTED, MemoryModuleType.RAM_COOLDOWN_TICKS, MemoryModuleType.RAM_TARGET, MemoryModuleType.IS_PANICKING });
/*     */   public static final int FALL_DAMAGE_SUBTRACTOR = 10;
/*     */   public static final double SCREAMING_CHANCE = 0.02D;
/*     */   public static final double field_39046 = 0.10000000149011612D;
/*     */   private static final TrackedData<Boolean> SCREAMING = DataTracker.registerData(GoatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> LEFT_HORN = DataTracker.registerData(GoatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> RIGHT_HORN = DataTracker.registerData(GoatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_SCREAMING = false;
/*     */   private static final boolean DEFAULT_LEFT_HORN = true;
/*     */   private static final boolean DEFAULT_RIGHT_HORN = true;
/*     */   private boolean preparingRam;
/*     */   private int headPitch;
/*     */   
/*     */   public GoatEntity(EntityType<? extends GoatEntity> entityType, World world) {
/*  99 */     super((EntityType)entityType, world);
/* 100 */     getNavigation().setCanSwim(true);
/* 101 */     setPathfindingPenalty(PathNodeType.POWDER_SNOW, -1.0F);
/* 102 */     setPathfindingPenalty(PathNodeType.DANGER_POWDER_SNOW, -1.0F);
/*     */   }
/*     */   
/*     */   public ItemStack getGoatHornStack() {
/* 106 */     Random random = Random.create(getUuid().hashCode());
/* 107 */     TagKey<Instrument> tagKey = isScreaming() ? InstrumentTags.SCREAMING_GOAT_HORNS : InstrumentTags.REGULAR_GOAT_HORNS;
/* 108 */     return getWorld().getRegistryManager().getOrThrow(RegistryKeys.INSTRUMENT)
/*     */ 
/*     */       
/* 111 */       .getRandomEntry(tagKey, random)
/* 112 */       .map(instrument -> GoatHornItem.getStackForInstrument(Items.GOAT_HORN, instrument))
/* 113 */       .orElseGet(() -> new ItemStack((ItemConvertible)Items.GOAT_HORN));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<GoatEntity> createBrainProfile() {
/* 118 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 123 */     return GoatBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createGoatAttributes() {
/* 127 */     return AnimalEntity.createAnimalAttributes()
/* 128 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 129 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D)
/* 130 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onGrowUp() {
/* 135 */     if (isBaby()) {
/* 136 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(1.0D);
/* 137 */       removeHorns();
/*     */     } else {
/* 139 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(2.0D);
/* 140 */       addHorns();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected int computeFallDamage(double fallDistance, float damagePerDistance) {
/* 146 */     return super.computeFallDamage(fallDistance, damagePerDistance) - 10;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 151 */     return isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_AMBIENT : SoundEvents.ENTITY_GOAT_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 156 */     return isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_HURT : SoundEvents.ENTITY_GOAT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 161 */     return isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_DEATH : SoundEvents.ENTITY_GOAT_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 166 */     playSound(SoundEvents.ENTITY_GOAT_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   protected SoundEvent getMilkingSound() {
/* 170 */     return isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_MILK : SoundEvents.ENTITY_GOAT_MILK;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public GoatEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*     */     // Byte code:
/*     */     //   0: getstatic net/minecraft/entity/EntityType.GOAT : Lnet/minecraft/entity/EntityType;
/*     */     //   3: aload_1
/*     */     //   4: getstatic net/minecraft/entity/SpawnReason.BREEDING : Lnet/minecraft/entity/SpawnReason;
/*     */     //   7: invokevirtual create : (Lnet/minecraft/world/World;Lnet/minecraft/entity/SpawnReason;)Lnet/minecraft/entity/Entity;
/*     */     //   10: checkcast net/minecraft/entity/passive/GoatEntity
/*     */     //   13: astore_3
/*     */     //   14: aload_3
/*     */     //   15: ifnull -> 97
/*     */     //   18: aload_3
/*     */     //   19: aload_1
/*     */     //   20: invokevirtual getRandom : ()Lnet/minecraft/util/math/random/Random;
/*     */     //   23: invokestatic resetLongJumpCooldown : (Lnet/minecraft/entity/passive/GoatEntity;Lnet/minecraft/util/math/random/Random;)V
/*     */     //   26: aload_1
/*     */     //   27: invokevirtual getRandom : ()Lnet/minecraft/util/math/random/Random;
/*     */     //   30: invokeinterface nextBoolean : ()Z
/*     */     //   35: ifeq -> 42
/*     */     //   38: aload_0
/*     */     //   39: goto -> 43
/*     */     //   42: aload_2
/*     */     //   43: astore #4
/*     */     //   45: aload #4
/*     */     //   47: instanceof net/minecraft/entity/passive/GoatEntity
/*     */     //   50: ifeq -> 68
/*     */     //   53: aload #4
/*     */     //   55: checkcast net/minecraft/entity/passive/GoatEntity
/*     */     //   58: astore #6
/*     */     //   60: aload #6
/*     */     //   62: invokevirtual isScreaming : ()Z
/*     */     //   65: ifne -> 84
/*     */     //   68: aload_1
/*     */     //   69: invokevirtual getRandom : ()Lnet/minecraft/util/math/random/Random;
/*     */     //   72: invokeinterface nextDouble : ()D
/*     */     //   77: ldc2_w 0.02
/*     */     //   80: dcmpg
/*     */     //   81: ifge -> 88
/*     */     //   84: iconst_1
/*     */     //   85: goto -> 89
/*     */     //   88: iconst_0
/*     */     //   89: istore #5
/*     */     //   91: aload_3
/*     */     //   92: iload #5
/*     */     //   94: invokevirtual setScreaming : (Z)V
/*     */     //   97: aload_3
/*     */     //   98: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #175	-> 0
/*     */     //   #176	-> 14
/*     */     //   #177	-> 18
/*     */     //   #178	-> 26
/*     */     //   #179	-> 45
/*     */     //   #180	-> 91
/*     */     //   #183	-> 97
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	99	0	this	Lnet/minecraft/entity/passive/GoatEntity;
/*     */     //   0	99	1	serverWorld	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	99	2	passiveEntity	Lnet/minecraft/entity/passive/PassiveEntity;
/*     */     //   14	85	3	goatEntity	Lnet/minecraft/entity/passive/GoatEntity;
/*     */     //   45	52	4	passiveEntity2	Lnet/minecraft/entity/passive/PassiveEntity;
/*     */     //   60	8	6	goatEntity2	Lnet/minecraft/entity/passive/GoatEntity;
/*     */     //   91	6	5	bl	Z
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Brain<GoatEntity> getBrain() {
/* 188 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 193 */     Profiler profiler = Profilers.get();
/* 194 */     profiler.push("goatBrain");
/* 195 */     getBrain().tick(world, (LivingEntity)this);
/* 196 */     profiler.pop();
/* 197 */     profiler.push("goatActivityUpdate");
/* 198 */     GoatBrain.updateActivities(this);
/* 199 */     profiler.pop();
/* 200 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 205 */     return 15;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHeadYaw(float headYaw) {
/* 210 */     int i = getMaxHeadRotation();
/* 211 */     float f = MathHelper.subtractAngles(this.bodyYaw, headYaw);
/* 212 */     float g = MathHelper.clamp(f, -i, i);
/* 213 */     super.setHeadYaw(this.bodyYaw + g);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playEatSound() {
/* 218 */     getWorld().playSoundFromEntity(null, (Entity)this, isScreaming() ? SoundEvents.ENTITY_GOAT_SCREAMING_EAT : SoundEvents.ENTITY_GOAT_EAT, SoundCategory.NEUTRAL, 1.0F, MathHelper.nextBetween((getWorld()).random, 0.8F, 1.2F));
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
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 231 */     return stack.isIn(ItemTags.GOAT_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 236 */     ItemStack itemStack = player.getStackInHand(hand);
/* 237 */     if (itemStack.isOf(Items.BUCKET) && !isBaby()) {
/* 238 */       player.playSound(getMilkingSound(), 1.0F, 1.0F);
/* 239 */       ItemStack itemStack2 = ItemUsage.exchangeStack(itemStack, player, Items.MILK_BUCKET.getDefaultStack());
/* 240 */       player.setStackInHand(hand, itemStack2);
/* 241 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 243 */     ActionResult actionResult = super.interactMob(player, hand);
/* 244 */     if (actionResult.isAccepted() && isBreedingItem(itemStack)) {
/* 245 */       playEatSound();
/*     */     }
/*     */     
/* 248 */     return actionResult;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 254 */     Random random = world.getRandom();
/* 255 */     GoatBrain.resetLongJumpCooldown(this, random);
/* 256 */     setScreaming((random.nextDouble() < 0.02D));
/* 257 */     onGrowUp();
/* 258 */     if (!isBaby() && random.nextFloat() < 0.10000000149011612D) {
/* 259 */       TrackedData<Boolean> trackedData = random.nextBoolean() ? LEFT_HORN : RIGHT_HORN;
/* 260 */       this.dataTracker.set(trackedData, Boolean.valueOf(false));
/*     */     } 
/*     */     
/* 263 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 268 */     super.sendAiDebugData();
/* 269 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 274 */     return (pose == EntityPose.LONG_JUMPING) ? LONG_JUMPING_DIMENSIONS.scaled(getScaleFactor()) : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 279 */     super.writeCustomData(view);
/* 280 */     view.putBoolean("IsScreamingGoat", isScreaming());
/* 281 */     view.putBoolean("HasLeftHorn", hasLeftHorn());
/* 282 */     view.putBoolean("HasRightHorn", hasRightHorn());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 287 */     super.readCustomData(view);
/* 288 */     setScreaming(view.getBoolean("IsScreamingGoat", false));
/* 289 */     this.dataTracker.set(LEFT_HORN, Boolean.valueOf(view.getBoolean("HasLeftHorn", true)));
/* 290 */     this.dataTracker.set(RIGHT_HORN, Boolean.valueOf(view.getBoolean("HasRightHorn", true)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 295 */     if (status == 58) {
/* 296 */       this.preparingRam = true;
/* 297 */     } else if (status == 59) {
/* 298 */       this.preparingRam = false;
/*     */     } else {
/* 300 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 306 */     if (this.preparingRam) {
/* 307 */       this.headPitch++;
/*     */     } else {
/* 309 */       this.headPitch -= 2;
/*     */     } 
/*     */     
/* 312 */     this.headPitch = MathHelper.clamp(this.headPitch, 0, 20);
/* 313 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 318 */     super.initDataTracker(builder);
/* 319 */     builder.add(SCREAMING, Boolean.valueOf(false));
/* 320 */     builder.add(LEFT_HORN, Boolean.valueOf(true));
/* 321 */     builder.add(RIGHT_HORN, Boolean.valueOf(true));
/*     */   }
/*     */   
/*     */   public boolean hasLeftHorn() {
/* 325 */     return ((Boolean)this.dataTracker.get(LEFT_HORN)).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean hasRightHorn() {
/* 329 */     return ((Boolean)this.dataTracker.get(RIGHT_HORN)).booleanValue();
/*     */   }
/*     */   public boolean dropHorn() {
/*     */     TrackedData<Boolean> trackedData;
/* 333 */     boolean bl = hasLeftHorn();
/* 334 */     boolean bl2 = hasRightHorn();
/* 335 */     if (!bl && !bl2) {
/* 336 */       return false;
/*     */     }
/*     */     
/* 339 */     if (!bl) {
/* 340 */       trackedData = RIGHT_HORN;
/* 341 */     } else if (!bl2) {
/* 342 */       trackedData = LEFT_HORN;
/*     */     } else {
/* 344 */       trackedData = this.random.nextBoolean() ? LEFT_HORN : RIGHT_HORN;
/*     */     } 
/*     */     
/* 347 */     this.dataTracker.set(trackedData, Boolean.valueOf(false));
/* 348 */     Vec3d vec3d = getPos();
/* 349 */     ItemStack itemStack = getGoatHornStack();
/* 350 */     double d = MathHelper.nextBetween(this.random, -0.2F, 0.2F);
/* 351 */     double e = MathHelper.nextBetween(this.random, 0.3F, 0.7F);
/* 352 */     double f = MathHelper.nextBetween(this.random, -0.2F, 0.2F);
/* 353 */     ItemEntity itemEntity = new ItemEntity(getWorld(), vec3d.getX(), vec3d.getY(), vec3d.getZ(), itemStack, d, e, f);
/* 354 */     getWorld().spawnEntity((Entity)itemEntity);
/* 355 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addHorns() {
/* 360 */     this.dataTracker.set(LEFT_HORN, Boolean.valueOf(true));
/* 361 */     this.dataTracker.set(RIGHT_HORN, Boolean.valueOf(true));
/*     */   }
/*     */   
/*     */   public void removeHorns() {
/* 365 */     this.dataTracker.set(LEFT_HORN, Boolean.valueOf(false));
/* 366 */     this.dataTracker.set(RIGHT_HORN, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public boolean isScreaming() {
/* 370 */     return ((Boolean)this.dataTracker.get(SCREAMING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setScreaming(boolean screaming) {
/* 374 */     this.dataTracker.set(SCREAMING, Boolean.valueOf(screaming));
/*     */   }
/*     */   
/*     */   public float getHeadPitch() {
/* 378 */     return this.headPitch / 20.0F * 30.0F * 0.017453292F;
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends AnimalEntity> entityType, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 382 */     return (world.getBlockState(pos.down()).isIn(BlockTags.GOATS_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\GoatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */