/*      */ package net.minecraft.entity.passive;
/*      */ 
/*      */ import com.mojang.serialization.Codec;
/*      */ import io.netty.buffer.ByteBuf;
/*      */ import java.util.EnumSet;
/*      */ import java.util.List;
/*      */ import java.util.Optional;
/*      */ import java.util.function.IntFunction;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.CaveVines;
/*      */ import net.minecraft.block.SweetBerryBushBlock;
/*      */ import net.minecraft.component.ComponentType;
/*      */ import net.minecraft.component.ComponentsAccess;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityData;
/*      */ import net.minecraft.entity.EntityDimensions;
/*      */ import net.minecraft.entity.EntityPose;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.ExperienceOrbEntity;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.LazyEntityReference;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.ai.TargetPredicate;
/*      */ import net.minecraft.entity.ai.control.LookControl;
/*      */ import net.minecraft.entity.ai.control.MoveControl;
/*      */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*      */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*      */ import net.minecraft.entity.ai.goal.DiveJumpingGoal;
/*      */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*      */ import net.minecraft.entity.ai.goal.EscapeSunlightGoal;
/*      */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*      */ import net.minecraft.entity.ai.goal.Goal;
/*      */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*      */ import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
/*      */ import net.minecraft.entity.ai.goal.PounceAtTargetGoal;
/*      */ import net.minecraft.entity.ai.goal.PowderSnowJumpGoal;
/*      */ import net.minecraft.entity.ai.goal.SwimGoal;
/*      */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*      */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.network.codec.PacketCodec;
/*      */ import net.minecraft.network.codec.PacketCodecs;
/*      */ import net.minecraft.particle.ItemStackParticleEffect;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.predicate.entity.EntityPredicates;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.BiomeTags;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.stat.Stats;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.StringIdentifiable;
/*      */ import net.minecraft.util.function.ValueLists;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.BlockRenderView;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.LocalDifficulty;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.entity.EntityQueriable;
/*      */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class FoxEntity
/*      */   extends AnimalEntity
/*      */ {
/*  110 */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(FoxEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final TrackedData<Byte> FOX_FLAGS = DataTracker.registerData(FoxEntity.class, TrackedDataHandlerRegistry.BYTE); private static final int SITTING_FLAG = 1; public static final int CROUCHING_FLAG = 4; public static final int ROLLING_HEAD_FLAG = 8; public static final int CHASING_FLAG = 16; private static final int SLEEPING_FLAG = 32; private static final int WALKING_FLAG = 64; private static final int AGGRESSIVE_FLAG = 128; private static final TrackedData<Optional<LazyEntityReference<LivingEntity>>> OWNER = DataTracker.registerData(FoxEntity.class, TrackedDataHandlerRegistry.LAZY_ENTITY_REFERENCE); private static final TrackedData<Optional<LazyEntityReference<LivingEntity>>> OTHER_TRUSTED = DataTracker.registerData(FoxEntity.class, TrackedDataHandlerRegistry.LAZY_ENTITY_REFERENCE); static final Predicate<ItemEntity> PICKABLE_DROP_FILTER; private static final Predicate<Entity> JUST_ATTACKED_SOMETHING_FILTER; static final Predicate<Entity> CHICKEN_AND_RABBIT_FILTER; private static final Predicate<Entity> NOTICEABLE_PLAYER_FILTER; private static final int EATING_DURATION = 600; static { PICKABLE_DROP_FILTER = (item -> (!item.cannotPickup() && item.isAlive())); JUST_ATTACKED_SOMETHING_FILTER = (entity -> {
/*      */         if (entity instanceof LivingEntity)
/*      */         { LivingEntity livingEntity = (LivingEntity)entity;
/*  113 */           return (livingEntity.getAttacking() != null && livingEntity.getLastAttackTime() < livingEntity.age + 600); }  return false;
/*  114 */       }); CHICKEN_AND_RABBIT_FILTER = (entity -> (entity instanceof ChickenEntity || entity instanceof RabbitEntity));
/*  115 */     NOTICEABLE_PLAYER_FILTER = (entity -> (!entity.isSneaky() && EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(entity))); } private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.FOX.getDimensions().scaled(0.5F).withEyeHeight(0.2975F); private static final Codec<List<LazyEntityReference<LivingEntity>>> TRUSTED_ENTITIES_CODEC = LazyEntityReference.createCodec().listOf();
/*      */   
/*      */   private static final boolean DEFAULT_SLEEPING = false;
/*      */   
/*      */   private static final boolean DEFAULT_SITTING = false;
/*      */   
/*      */   private static final boolean DEFAULT_CROUCHING = false;
/*      */   private Goal followChickenAndRabbitGoal;
/*      */   private Goal followBabyTurtleGoal;
/*      */   private Goal followFishGoal;
/*      */   private float headRollProgress;
/*      */   private float lastHeadRollProgress;
/*      */   float extraRollingHeight;
/*      */   float lastExtraRollingHeight;
/*      */   private int eatingTime;
/*      */   
/*      */   public FoxEntity(EntityType<? extends FoxEntity> entityType, World world) {
/*  132 */     super((EntityType)entityType, world);
/*  133 */     this.lookControl = new FoxLookControl(this);
/*  134 */     this.moveControl = new FoxMoveControl(this);
/*  135 */     setPathfindingPenalty(PathNodeType.DANGER_OTHER, 0.0F);
/*  136 */     setPathfindingPenalty(PathNodeType.DAMAGE_OTHER, 0.0F);
/*  137 */     setCanPickUpLoot(true);
/*  138 */     getNavigation().setMaxFollowRange(32.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  143 */     super.initDataTracker(builder);
/*  144 */     builder.add(OWNER, Optional.empty());
/*  145 */     builder.add(OTHER_TRUSTED, Optional.empty());
/*  146 */     builder.add(VARIANT, Integer.valueOf(Variant.DEFAULT.getIndex()));
/*  147 */     builder.add(FOX_FLAGS, Byte.valueOf((byte)0));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void initGoals() {
/*  153 */     this.followChickenAndRabbitGoal = (Goal)new ActiveTargetGoal((MobEntity)this, AnimalEntity.class, 10, false, false, (entity, world) -> (entity instanceof ChickenEntity || entity instanceof RabbitEntity));
/*      */     
/*  155 */     this.followBabyTurtleGoal = (Goal)new ActiveTargetGoal((MobEntity)this, TurtleEntity.class, 10, false, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER);
/*  156 */     this.followFishGoal = (Goal)new ActiveTargetGoal((MobEntity)this, FishEntity.class, 20, false, false, (entity, world) -> entity instanceof SchoolingFishEntity);
/*  157 */     this.goalSelector.add(0, (Goal)new FoxSwimGoal(this));
/*  158 */     this.goalSelector.add(0, (Goal)new PowderSnowJumpGoal((MobEntity)this, getWorld()));
/*  159 */     this.goalSelector.add(1, new StopWanderingGoal(this));
/*  160 */     this.goalSelector.add(2, (Goal)new EscapeWhenNotAggressiveGoal(this, 2.2D));
/*  161 */     this.goalSelector.add(3, (Goal)new MateGoal(this, 1.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  166 */     this.goalSelector.add(4, (Goal)new FleeEntityGoal(this, PlayerEntity.class, 16.0F, 1.6D, 1.4D, entity -> (NOTICEABLE_PLAYER_FILTER.test(entity) && !canTrust(entity) && !isAggressive())));
/*      */ 
/*      */     
/*  169 */     this.goalSelector.add(4, (Goal)new FleeEntityGoal(this, WolfEntity.class, 8.0F, 1.6D, 1.4D, entity -> (!((WolfEntity)entity).isTamed() && !isAggressive())));
/*  170 */     this.goalSelector.add(4, (Goal)new FleeEntityGoal(this, PolarBearEntity.class, 8.0F, 1.6D, 1.4D, entity -> !isAggressive()));
/*  171 */     this.goalSelector.add(5, new MoveToHuntGoal(this));
/*  172 */     this.goalSelector.add(6, (Goal)new JumpChasingGoal(this));
/*  173 */     this.goalSelector.add(6, (Goal)new AvoidDaylightGoal(this, 1.25D));
/*  174 */     this.goalSelector.add(7, (Goal)new AttackGoal(this, 1.2000000476837158D, true));
/*  175 */     this.goalSelector.add(7, new DelayedCalmDownGoal(this));
/*  176 */     this.goalSelector.add(8, (Goal)new FollowParentGoal(this, 1.25D));
/*  177 */     this.goalSelector.add(9, (Goal)new GoToVillageGoal(this, 32, 200));
/*  178 */     this.goalSelector.add(10, (Goal)new EatBerriesGoal(this, 1.2000000476837158D, 12, 1));
/*  179 */     this.goalSelector.add(10, (Goal)new PounceAtTargetGoal((MobEntity)this, 0.4F));
/*  180 */     this.goalSelector.add(11, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  181 */     this.goalSelector.add(11, new PickupItemGoal(this));
/*  182 */     this.goalSelector.add(12, (Goal)new LookAtEntityGoal(this, (MobEntity)this, (Class)PlayerEntity.class, 24.0F));
/*  183 */     this.goalSelector.add(13, new SitDownAndLookAroundGoal(this));
/*      */ 
/*      */ 
/*      */     
/*  187 */     this.targetSelector.add(3, (Goal)new DefendFriendGoal(this, LivingEntity.class, false, false, (entity, world) -> (JUST_ATTACKED_SOMETHING_FILTER.test(entity) && !canTrust(entity))));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*  193 */     if (!(getWorld()).isClient && isAlive() && canActVoluntarily()) {
/*  194 */       this.eatingTime++;
/*  195 */       ItemStack itemStack = getEquippedStack(EquipmentSlot.MAINHAND);
/*  196 */       if (canEat(itemStack)) {
/*  197 */         if (this.eatingTime > 600) {
/*  198 */           ItemStack itemStack2 = itemStack.finishUsing(getWorld(), (LivingEntity)this);
/*  199 */           if (!itemStack2.isEmpty()) {
/*  200 */             equipStack(EquipmentSlot.MAINHAND, itemStack2);
/*      */           }
/*      */           
/*  203 */           this.eatingTime = 0;
/*  204 */         } else if (this.eatingTime > 560 && this.random.nextFloat() < 0.1F) {
/*  205 */           playEatSound();
/*  206 */           getWorld().sendEntityStatus((Entity)this, (byte)45);
/*      */         } 
/*      */       }
/*      */       
/*  210 */       LivingEntity livingEntity = getTarget();
/*  211 */       if (livingEntity == null || !livingEntity.isAlive()) {
/*  212 */         setCrouching(false);
/*  213 */         setRollingHead(false);
/*      */       } 
/*      */     } 
/*      */     
/*  217 */     if (isSleeping() || isImmobile()) {
/*  218 */       this.jumping = false;
/*  219 */       this.sidewaysSpeed = 0.0F;
/*  220 */       this.forwardSpeed = 0.0F;
/*      */     } 
/*      */     
/*  223 */     super.tickMovement();
/*  224 */     if (isAggressive() && this.random.nextFloat() < 0.05F) {
/*  225 */       playSound(SoundEvents.ENTITY_FOX_AGGRO, 1.0F, 1.0F);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isImmobile() {
/*  231 */     return isDead();
/*      */   }
/*      */   
/*      */   private boolean canEat(ItemStack stack) {
/*  235 */     return (stack.contains(DataComponentTypes.FOOD) && getTarget() == null && isOnGround() && !isSleeping());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/*  240 */     if (random.nextFloat() < 0.2F) {
/*  241 */       ItemStack itemStack; float f = random.nextFloat();
/*      */       
/*  243 */       if (f < 0.05F) {
/*  244 */         itemStack = new ItemStack((ItemConvertible)Items.EMERALD);
/*  245 */       } else if (f < 0.2F) {
/*  246 */         itemStack = new ItemStack((ItemConvertible)Items.EGG);
/*  247 */       } else if (f < 0.4F) {
/*  248 */         itemStack = random.nextBoolean() ? new ItemStack((ItemConvertible)Items.RABBIT_FOOT) : new ItemStack((ItemConvertible)Items.RABBIT_HIDE);
/*  249 */       } else if (f < 0.6F) {
/*  250 */         itemStack = new ItemStack((ItemConvertible)Items.WHEAT);
/*  251 */       } else if (f < 0.8F) {
/*  252 */         itemStack = new ItemStack((ItemConvertible)Items.LEATHER);
/*      */       } else {
/*  254 */         itemStack = new ItemStack((ItemConvertible)Items.FEATHER);
/*      */       } 
/*      */       
/*  257 */       equipStack(EquipmentSlot.MAINHAND, itemStack);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void handleStatus(byte status) {
/*  263 */     if (status == 45) {
/*  264 */       ItemStack itemStack = getEquippedStack(EquipmentSlot.MAINHAND);
/*  265 */       if (!itemStack.isEmpty()) {
/*  266 */         for (int i = 0; i < 8; i++)
/*      */         {
/*      */           
/*  269 */           Vec3d vec3d = (new Vec3d((this.random.nextFloat() - 0.5D) * 0.1D, Math.random() * 0.1D + 0.1D, 0.0D)).rotateX(-getPitch() * 0.017453292F).rotateY(-getYaw() * 0.017453292F);
/*  270 */           getWorld().addParticleClient((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, itemStack), getX() + (getRotationVector()).x / 2.0D, getY(), getZ() + (getRotationVector()).z / 2.0D, vec3d.x, vec3d.y + 0.05D, vec3d.z);
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */       
/*  283 */       super.handleStatus(status);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createFoxAttributes() {
/*  288 */     return AnimalEntity.createAnimalAttributes()
/*  289 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/*  290 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/*  291 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D)
/*  292 */       .add(EntityAttributes.SAFE_FALL_DISTANCE, 5.0D)
/*  293 */       .add(EntityAttributes.FOLLOW_RANGE, 32.0D);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public FoxEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*  298 */     FoxEntity foxEntity = (FoxEntity)EntityType.FOX.create((World)serverWorld, SpawnReason.BREEDING);
/*  299 */     if (foxEntity != null) {
/*  300 */       foxEntity.setVariant(this.random.nextBoolean() ? getVariant() : ((FoxEntity)passiveEntity).getVariant());
/*      */     }
/*      */     
/*  303 */     return foxEntity;
/*      */   }
/*      */   
/*      */   public static boolean canSpawn(EntityType<FoxEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  307 */     return (world.getBlockState(pos.down()).isIn(BlockTags.FOXES_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  313 */     RegistryEntry<Biome> registryEntry = world.getBiome(getBlockPos());
/*  314 */     Variant variant = Variant.fromBiome(registryEntry);
/*  315 */     boolean bl = false;
/*  316 */     if (entityData instanceof FoxData) { FoxData foxData = (FoxData)entityData;
/*  317 */       variant = foxData.type;
/*  318 */       if (foxData.getSpawnedCount() >= 2) {
/*  319 */         bl = true;
/*      */       } }
/*      */     else
/*  322 */     { entityData = new FoxData(variant); }
/*      */ 
/*      */     
/*  325 */     setVariant(variant);
/*  326 */     if (bl) {
/*  327 */       setBreedingAge(-24000);
/*      */     }
/*      */     
/*  330 */     if (world instanceof ServerWorld) {
/*  331 */       addTypeSpecificGoals();
/*      */     }
/*      */     
/*  334 */     initEquipment(world.getRandom(), difficulty);
/*  335 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*      */   }
/*      */   
/*      */   private void addTypeSpecificGoals() {
/*  339 */     if (getVariant() == Variant.RED) {
/*  340 */       this.targetSelector.add(4, this.followChickenAndRabbitGoal);
/*  341 */       this.targetSelector.add(4, this.followBabyTurtleGoal);
/*  342 */       this.targetSelector.add(6, this.followFishGoal);
/*      */     } else {
/*  344 */       this.targetSelector.add(4, this.followFishGoal);
/*  345 */       this.targetSelector.add(6, this.followChickenAndRabbitGoal);
/*  346 */       this.targetSelector.add(6, this.followBabyTurtleGoal);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void playEatSound() {
/*  352 */     playSound(SoundEvents.ENTITY_FOX_EAT, 1.0F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/*  357 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*      */   }
/*      */   
/*      */   public Variant getVariant() {
/*  361 */     return Variant.byIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*      */   }
/*      */   
/*      */   private void setVariant(Variant variant) {
/*  365 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.getIndex()));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T get(ComponentType<? extends T> type) {
/*  371 */     return (T)((type == DataComponentTypes.FOX_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void copyComponentsFrom(ComponentsAccess from) {
/*  376 */     copyComponentFrom(from, DataComponentTypes.FOX_VARIANT);
/*  377 */     super.copyComponentsFrom(from);
/*      */   }
/*      */ 
/*      */   
/*      */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/*  382 */     if (type == DataComponentTypes.FOX_VARIANT) {
/*  383 */       setVariant((Variant)castComponentValue(DataComponentTypes.FOX_VARIANT, value));
/*  384 */       return true;
/*      */     } 
/*  386 */     return super.setApplicableComponent(type, value);
/*      */   }
/*      */ 
/*      */   
/*      */   Stream<LazyEntityReference<LivingEntity>> getTrustedEntities() {
/*  391 */     return Stream.concat(((Optional<? extends LazyEntityReference<LivingEntity>>)this.dataTracker.get(OWNER)).stream(), ((Optional<? extends LazyEntityReference<LivingEntity>>)this.dataTracker.get(OTHER_TRUSTED)).stream());
/*      */   }
/*      */   
/*      */   void trust(LivingEntity entity) {
/*  395 */     trust(new LazyEntityReference((UniquelyIdentifiable)entity));
/*      */   }
/*      */   
/*      */   private void trust(LazyEntityReference<LivingEntity> entity) {
/*  399 */     if (((Optional)this.dataTracker.get(OWNER)).isPresent()) {
/*  400 */       this.dataTracker.set(OTHER_TRUSTED, Optional.of(entity));
/*      */     } else {
/*  402 */       this.dataTracker.set(OWNER, Optional.of(entity));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  408 */     super.writeCustomData(view);
/*  409 */     view.put("Trusted", TRUSTED_ENTITIES_CODEC, getTrustedEntities().toList());
/*  410 */     view.putBoolean("Sleeping", isSleeping());
/*  411 */     view.put("Type", (Codec)Variant.CODEC, getVariant());
/*  412 */     view.putBoolean("Sitting", isSitting());
/*  413 */     view.putBoolean("Crouching", isInSneakingPose());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  418 */     super.readCustomData(view);
/*  419 */     clearTrusted();
/*  420 */     ((List)view.read("Trusted", TRUSTED_ENTITIES_CODEC).orElse(List.of())).forEach(this::trust);
/*  421 */     setSleeping(view.getBoolean("Sleeping", false));
/*  422 */     setVariant(view.read("Type", (Codec)Variant.CODEC).orElse(Variant.DEFAULT));
/*  423 */     setSitting(view.getBoolean("Sitting", false));
/*  424 */     setCrouching(view.getBoolean("Crouching", false));
/*  425 */     if (getWorld() instanceof ServerWorld) {
/*  426 */       addTypeSpecificGoals();
/*      */     }
/*      */   }
/*      */   
/*      */   private void clearTrusted() {
/*  431 */     this.dataTracker.set(OWNER, Optional.empty());
/*  432 */     this.dataTracker.set(OTHER_TRUSTED, Optional.empty());
/*      */   }
/*      */   
/*      */   public boolean isSitting() {
/*  436 */     return getFoxFlag(1);
/*      */   }
/*      */   
/*      */   public void setSitting(boolean sitting) {
/*  440 */     setFoxFlag(1, sitting);
/*      */   }
/*      */   
/*      */   public boolean isWalking() {
/*  444 */     return getFoxFlag(64);
/*      */   }
/*      */   
/*      */   void setWalking(boolean walking) {
/*  448 */     setFoxFlag(64, walking);
/*      */   }
/*      */   
/*      */   boolean isAggressive() {
/*  452 */     return getFoxFlag(128);
/*      */   }
/*      */   
/*      */   void setAggressive(boolean aggressive) {
/*  456 */     setFoxFlag(128, aggressive);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isSleeping() {
/*  461 */     return getFoxFlag(32);
/*      */   }
/*      */   
/*      */   void setSleeping(boolean sleeping) {
/*  465 */     setFoxFlag(32, sleeping);
/*      */   }
/*      */   
/*      */   private void setFoxFlag(int mask, boolean value) {
/*  469 */     if (value) {
/*  470 */       this.dataTracker.set(FOX_FLAGS, Byte.valueOf((byte)(((Byte)this.dataTracker.get(FOX_FLAGS)).byteValue() | mask)));
/*      */     } else {
/*  472 */       this.dataTracker.set(FOX_FLAGS, Byte.valueOf((byte)(((Byte)this.dataTracker.get(FOX_FLAGS)).byteValue() & (mask ^ 0xFFFFFFFF))));
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean getFoxFlag(int bitmask) {
/*  477 */     return ((((Byte)this.dataTracker.get(FOX_FLAGS)).byteValue() & bitmask) != 0);
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/*  482 */     return (slot == EquipmentSlot.MAINHAND && canPickUpLoot());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canPickupItem(ItemStack stack) {
/*  487 */     ItemStack itemStack = getEquippedStack(EquipmentSlot.MAINHAND);
/*  488 */     return (itemStack.isEmpty() || (this.eatingTime > 0 && stack.contains(DataComponentTypes.FOOD) && !itemStack.contains(DataComponentTypes.FOOD)));
/*      */   }
/*      */   
/*      */   private void spit(ItemStack stack) {
/*  492 */     if (stack.isEmpty() || (getWorld()).isClient)
/*      */       return; 
/*  494 */     ItemEntity itemEntity = new ItemEntity(getWorld(), getX() + (getRotationVector()).x, getY() + 1.0D, getZ() + (getRotationVector()).z, stack);
/*      */     
/*  496 */     itemEntity.setPickupDelay(40);
/*  497 */     itemEntity.setThrower((Entity)this);
/*  498 */     playSound(SoundEvents.ENTITY_FOX_SPIT, 1.0F, 1.0F);
/*  499 */     getWorld().spawnEntity((Entity)itemEntity);
/*      */   }
/*      */ 
/*      */   
/*      */   private void dropItem(ItemStack stack) {
/*  504 */     ItemEntity itemEntity = new ItemEntity(getWorld(), getX(), getY(), getZ(), stack);
/*  505 */     getWorld().spawnEntity((Entity)itemEntity);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/*  510 */     ItemStack itemStack = itemEntity.getStack();
/*  511 */     if (canPickupItem(itemStack)) {
/*  512 */       int i = itemStack.getCount();
/*  513 */       if (i > 1) {
/*  514 */         dropItem(itemStack.split(i - 1));
/*      */       }
/*      */       
/*  517 */       spit(getEquippedStack(EquipmentSlot.MAINHAND));
/*  518 */       triggerItemPickedUpByEntityCriteria(itemEntity);
/*  519 */       equipStack(EquipmentSlot.MAINHAND, itemStack.split(1));
/*  520 */       setDropGuaranteed(EquipmentSlot.MAINHAND);
/*  521 */       sendPickup((Entity)itemEntity, itemStack.getCount());
/*  522 */       itemEntity.discard();
/*  523 */       this.eatingTime = 0;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  529 */     super.tick();
/*  530 */     if (canActVoluntarily()) {
/*  531 */       boolean bl = isTouchingWater();
/*  532 */       if (bl || getTarget() != null || getWorld().isThundering()) {
/*  533 */         stopSleeping();
/*      */       }
/*      */       
/*  536 */       if (bl || isSleeping()) {
/*  537 */         setSitting(false);
/*      */       }
/*      */       
/*  540 */       if (isWalking() && (getWorld()).random.nextFloat() < 0.2F) {
/*  541 */         BlockPos blockPos = getBlockPos();
/*  542 */         BlockState blockState = getWorld().getBlockState(blockPos);
/*  543 */         getWorld().syncWorldEvent(2001, blockPos, Block.getRawIdFromState(blockState));
/*      */       } 
/*      */     } 
/*      */     
/*  547 */     this.lastHeadRollProgress = this.headRollProgress;
/*  548 */     if (isRollingHead()) {
/*  549 */       this.headRollProgress += (1.0F - this.headRollProgress) * 0.4F;
/*      */     } else {
/*  551 */       this.headRollProgress += (0.0F - this.headRollProgress) * 0.4F;
/*      */     } 
/*      */     
/*  554 */     this.lastExtraRollingHeight = this.extraRollingHeight;
/*  555 */     if (isInSneakingPose()) {
/*  556 */       this.extraRollingHeight += 0.2F;
/*  557 */       if (this.extraRollingHeight > 3.0F) {
/*  558 */         this.extraRollingHeight = 3.0F;
/*      */       }
/*      */     } else {
/*  561 */       this.extraRollingHeight = 0.0F;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBreedingItem(ItemStack stack) {
/*  567 */     return stack.isIn(ItemTags.FOX_FOOD);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onPlayerSpawnedChild(PlayerEntity player, MobEntity child) {
/*  572 */     ((FoxEntity)child).trust((LivingEntity)player);
/*      */   }
/*      */   
/*      */   public boolean isChasing() {
/*  576 */     return getFoxFlag(16);
/*      */   }
/*      */   
/*      */   public void setChasing(boolean chasing) {
/*  580 */     setFoxFlag(16, chasing);
/*      */   }
/*      */   
/*      */   public boolean isFullyCrouched() {
/*  584 */     return (this.extraRollingHeight == 3.0F);
/*      */   }
/*      */   
/*      */   public void setCrouching(boolean crouching) {
/*  588 */     setFoxFlag(4, crouching);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInSneakingPose() {
/*  593 */     return getFoxFlag(4);
/*      */   }
/*      */   
/*      */   public void setRollingHead(boolean rollingHead) {
/*  597 */     setFoxFlag(8, rollingHead);
/*      */   }
/*      */   
/*      */   public boolean isRollingHead() {
/*  601 */     return getFoxFlag(8);
/*      */   }
/*      */   
/*      */   public float getHeadRoll(float tickProgress) {
/*  605 */     return MathHelper.lerp(tickProgress, this.lastHeadRollProgress, this.headRollProgress) * 0.11F * 3.1415927F;
/*      */   }
/*      */   
/*      */   public float getBodyRotationHeightOffset(float tickProgress) {
/*  609 */     return MathHelper.lerp(tickProgress, this.lastExtraRollingHeight, this.extraRollingHeight);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTarget(@Nullable LivingEntity target) {
/*  614 */     if (isAggressive() && target == null) {
/*  615 */       setAggressive(false);
/*      */     }
/*      */     
/*  618 */     super.setTarget(target);
/*      */   }
/*      */   
/*      */   void stopSleeping() {
/*  622 */     setSleeping(false);
/*      */   }
/*      */   
/*      */   void stopActions() {
/*  626 */     setRollingHead(false);
/*  627 */     setCrouching(false);
/*  628 */     setSitting(false);
/*  629 */     setSleeping(false);
/*  630 */     setAggressive(false);
/*  631 */     setWalking(false);
/*      */   }
/*      */   
/*      */   boolean wantsToPickupItem() {
/*  635 */     return (!isSleeping() && !isSitting() && !isWalking());
/*      */   }
/*      */ 
/*      */   
/*      */   public void playAmbientSound() {
/*  640 */     SoundEvent soundEvent = getAmbientSound();
/*  641 */     if (soundEvent == SoundEvents.ENTITY_FOX_SCREECH) {
/*  642 */       playSound(soundEvent, 2.0F, getSoundPitch());
/*      */     } else {
/*  644 */       super.playAmbientSound();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getAmbientSound() {
/*  651 */     if (isSleeping()) {
/*  652 */       return SoundEvents.ENTITY_FOX_SLEEP;
/*      */     }
/*  654 */     if (!getWorld().isDay() && this.random.nextFloat() < 0.1F) {
/*  655 */       List<PlayerEntity> list = getWorld().getEntitiesByClass(PlayerEntity.class, getBoundingBox().expand(16.0D, 16.0D, 16.0D), EntityPredicates.EXCEPT_SPECTATOR);
/*      */       
/*  657 */       if (list.isEmpty()) {
/*  658 */         return SoundEvents.ENTITY_FOX_SCREECH;
/*      */       }
/*      */     } 
/*      */     
/*  662 */     return SoundEvents.ENTITY_FOX_AMBIENT;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getHurtSound(DamageSource source) {
/*  669 */     return SoundEvents.ENTITY_FOX_HURT;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getDeathSound() {
/*  675 */     return SoundEvents.ENTITY_FOX_DEATH;
/*      */   }
/*      */   
/*      */   boolean canTrust(LivingEntity entity) {
/*  679 */     return getTrustedEntities().anyMatch(trusted -> trusted.uuidEquals((UniquelyIdentifiable)livingEntity));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drop(ServerWorld world, DamageSource damageSource) {
/*  684 */     ItemStack itemStack = getEquippedStack(EquipmentSlot.MAINHAND);
/*  685 */     if (!itemStack.isEmpty()) {
/*  686 */       dropStack(world, itemStack);
/*  687 */       equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/*      */     } 
/*      */     
/*  690 */     super.drop(world, damageSource);
/*      */   }
/*      */   
/*      */   public static boolean canJumpChase(FoxEntity fox, LivingEntity chasedEntity) {
/*  694 */     double d = chasedEntity.getZ() - fox.getZ();
/*  695 */     double e = chasedEntity.getX() - fox.getX();
/*  696 */     double f = d / e;
/*  697 */     int i = 6;
/*      */     
/*  699 */     for (int j = 0; j < 6; j++) {
/*  700 */       double g = (f == 0.0D) ? 0.0D : (d * (j / 6.0F));
/*  701 */       double h = (f == 0.0D) ? (e * (j / 6.0F)) : (g / f);
/*      */       
/*  703 */       for (int k = 1; k < 4; k++) {
/*  704 */         if (!fox.getWorld().getBlockState(BlockPos.ofFloored(fox.getX() + h, fox.getY() + k, fox.getZ() + g)).isReplaceable()) {
/*  705 */           return false;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  710 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d getLeashOffset() {
/*  715 */     return new Vec3d(0.0D, (0.55F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*      */   }
/*      */   
/*      */   private class AttackGoal extends MeleeAttackGoal {
/*      */     public AttackGoal(FoxEntity foxEntity, double speed, boolean pauseWhenIdle) {
/*  720 */       super(foxEntity, speed, pauseWhenIdle);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void attack(LivingEntity target) {
/*  725 */       if (canAttack(target)) {
/*  726 */         resetCooldown();
/*  727 */         this.mob.tryAttack(getServerWorld((Entity)this.mob), (Entity)target);
/*  728 */         this.field_17980.playSound(SoundEvents.ENTITY_FOX_BITE, 1.0F, 1.0F);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  734 */       this.field_17980.setRollingHead(false);
/*  735 */       super.start();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  740 */       return (!this.field_17980.isSitting() && !this.field_17980.isSleeping() && !this.field_17980.isInSneakingPose() && !this.field_17980.isWalking() && super.canStart());
/*      */     }
/*      */   }
/*      */   
/*      */   private class AvoidDaylightGoal extends EscapeSunlightGoal {
/*      */     private int timer;
/*      */     
/*      */     public AvoidDaylightGoal(FoxEntity foxEntity, double speed) {
/*  748 */       super(foxEntity, speed); this.timer = toGoalTicks(100);
/*      */     }
/*      */     
/*      */     public boolean canStart()
/*      */     {
/*  753 */       if (this.field_17991.isSleeping() || this.mob.getTarget() != null)
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  768 */         return false; }  if (this.field_17991.getWorld().isThundering() && this.field_17991.getWorld().isSkyVisible(this.mob.getBlockPos()))
/*      */         return targetShadedPos();  if (this.timer > 0) {
/*      */         this.timer--; return false;
/*      */       } 
/*      */       this.timer = 100;
/*      */       BlockPos blockPos = this.mob.getBlockPos();
/*  774 */       return (this.field_17991.getWorld().isDay() && this.field_17991.getWorld().isSkyVisible(blockPos) && !((ServerWorld)this.field_17991.getWorld()).isNearOccupiedPointOfInterest(blockPos) && targetShadedPos()); } public void start() { this.field_17991.stopActions();
/*  775 */       super.start(); }
/*      */   
/*      */   }
/*      */   
/*      */   private abstract class CalmDownGoal
/*      */     extends Goal {
/*      */     private final TargetPredicate WORRIABLE_ENTITY_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(12.0D).ignoreVisibility().setPredicate(new FoxEntity.WorriableEntityFilter(this.field_17972));
/*      */     
/*      */     CalmDownGoal(FoxEntity foxEntity) {}
/*      */     
/*      */     protected boolean isAtFavoredLocation() {
/*  786 */       BlockPos blockPos = BlockPos.ofFloored(this.field_17972.getX(), (this.field_17972.getBoundingBox()).maxY, this.field_17972.getZ());
/*  787 */       return (!this.field_17972.getWorld().isSkyVisible(blockPos) && this.field_17972.getPathfindingFavor(blockPos) >= 0.0F);
/*      */     }
/*      */     
/*      */     protected boolean canCalmDown() {
/*  791 */       return !castToServerWorld(this.field_17972.getWorld()).getTargets(LivingEntity.class, this.WORRIABLE_ENTITY_PREDICATE, (LivingEntity)this.field_17972, this.field_17972.getBoundingBox().expand(12.0D, 6.0D, 12.0D)).isEmpty();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private class DefendFriendGoal
/*      */     extends ActiveTargetGoal<LivingEntity>
/*      */   {
/*      */     @Nullable
/*      */     private LivingEntity offender;
/*      */     
/*      */     @Nullable
/*      */     private LivingEntity friend;
/*      */     
/*      */     private int lastAttackedTime;
/*      */ 
/*      */     
/*      */     public DefendFriendGoal(FoxEntity foxEntity, Class<LivingEntity> targetEntityClass, boolean checkVisibility, @Nullable boolean checkCanNavigate, TargetPredicate.EntityPredicate targetPredicate) {
/*  810 */       super((MobEntity)foxEntity, targetEntityClass, 10, checkVisibility, checkCanNavigate, targetPredicate);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  815 */       if (this.reciprocalChance > 0 && this.mob.getRandom().nextInt(this.reciprocalChance) != 0) {
/*  816 */         return false;
/*      */       }
/*  818 */       ServerWorld serverWorld = castToServerWorld(this.field_17965.getWorld());
/*      */       
/*  820 */       for (LazyEntityReference<LivingEntity> lazyEntityReference : this.field_17965.getTrustedEntities().toList()) {
/*  821 */         LivingEntity livingEntity = (LivingEntity)lazyEntityReference.resolve((EntityQueriable)serverWorld, LivingEntity.class);
/*  822 */         if (livingEntity != null) {
/*  823 */           this.friend = livingEntity;
/*  824 */           this.offender = livingEntity.getAttacker();
/*  825 */           int i = livingEntity.getLastAttackedTime();
/*  826 */           return (i != this.lastAttackedTime && canTrack(this.offender, this.targetPredicate));
/*      */         } 
/*      */       } 
/*      */       
/*  830 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void start() {
/*  836 */       setTargetEntity(this.offender);
/*  837 */       this.targetEntity = this.offender;
/*  838 */       if (this.friend != null) {
/*  839 */         this.lastAttackedTime = this.friend.getLastAttackedTime();
/*      */       }
/*      */       
/*  842 */       this.field_17965.playSound(SoundEvents.ENTITY_FOX_AGGRO, 1.0F, 1.0F);
/*  843 */       this.field_17965.setAggressive(true);
/*  844 */       this.field_17965.stopSleeping();
/*  845 */       super.start();
/*      */     }
/*      */   }
/*      */   
/*      */   private class DelayedCalmDownGoal extends CalmDownGoal {
/*      */     private static final int MAX_CALM_DOWN_TIME = toGoalTicks(140);
/*      */     private int timer;
/*      */     
/*      */     public DelayedCalmDownGoal(FoxEntity foxEntity) {
/*  854 */       super(foxEntity); this.timer = FoxEntity.method_18287(foxEntity).nextInt(MAX_CALM_DOWN_TIME); setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK, Goal.Control.JUMP));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  859 */       if (this.field_17993.sidewaysSpeed != 0.0F || this.field_17993.upwardSpeed != 0.0F || this.field_17993.forwardSpeed != 0.0F)
/*      */       {
/*  861 */         return false; } 
/*      */       return (canNotCalmDown() || this.field_17993.isSleeping());
/*      */     }
/*      */     
/*      */     public boolean shouldContinue() {
/*  866 */       return canNotCalmDown();
/*      */     }
/*      */     
/*      */     private boolean canNotCalmDown() {
/*  870 */       if (this.timer > 0) {
/*  871 */         this.timer--;
/*  872 */         return false;
/*      */       } 
/*  874 */       return (this.field_17993.getWorld().isDay() && isAtFavoredLocation() && !canCalmDown() && !this.field_17993.inPowderSnow);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void stop() {
/*  880 */       this.timer = FoxEntity.method_18288(this.field_17993).nextInt(MAX_CALM_DOWN_TIME);
/*  881 */       this.field_17993.stopActions();
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  886 */       this.field_17993.setSitting(false);
/*  887 */       this.field_17993.setCrouching(false);
/*  888 */       this.field_17993.setRollingHead(false);
/*  889 */       this.field_17993.setJumping(false);
/*  890 */       this.field_17993.setSleeping(true);
/*  891 */       this.field_17993.getNavigation().stop();
/*  892 */       this.field_17993.getMoveControl().moveTo(this.field_17993.getX(), this.field_17993.getY(), this.field_17993.getZ(), 0.0D);
/*      */     }
/*      */   }
/*      */   
/*      */   public class EatBerriesGoal extends MoveToTargetPosGoal {
/*      */     private static final int EATING_TIME = 40;
/*      */     protected int timer;
/*      */     
/*      */     public EatBerriesGoal(FoxEntity foxEntity, double speed, int range, int maxYDifference) {
/*  901 */       super(foxEntity, speed, range, maxYDifference);
/*      */     }
/*      */ 
/*      */     
/*      */     public double getDesiredDistanceToTarget() {
/*  906 */       return 2.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldResetPath() {
/*  911 */       return (this.tryingTime % 100 == 0);
/*      */     }
/*      */ 
/*      */     
/*      */     protected boolean isTargetPos(WorldView world, BlockPos pos) {
/*  916 */       BlockState blockState = world.getBlockState(pos);
/*  917 */       return ((blockState.isOf(Blocks.SWEET_BERRY_BUSH) && ((Integer)blockState.get((Property)SweetBerryBushBlock.AGE)).intValue() >= 2) || CaveVines.hasBerries(blockState));
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/*  922 */       if (hasReached()) {
/*  923 */         if (this.timer >= 40) {
/*  924 */           eatBerries();
/*      */         } else {
/*  926 */           this.timer++;
/*      */         } 
/*  928 */       } else if (!hasReached() && FoxEntity.method_18290(this.field_17975).nextFloat() < 0.05F) {
/*  929 */         this.field_17975.playSound(SoundEvents.ENTITY_FOX_SNIFF, 1.0F, 1.0F);
/*      */       } 
/*      */       
/*  932 */       super.tick();
/*      */     }
/*      */     
/*      */     protected void eatBerries() {
/*  936 */       if (!castToServerWorld(this.field_17975.getWorld()).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/*  937 */         return;  BlockState blockState = this.field_17975.getWorld().getBlockState(this.targetPos);
/*  938 */       if (blockState.isOf(Blocks.SWEET_BERRY_BUSH)) {
/*  939 */         pickSweetBerries(blockState);
/*  940 */       } else if (CaveVines.hasBerries(blockState)) {
/*  941 */         pickGlowBerries(blockState);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private void pickGlowBerries(BlockState state) {
/*  947 */       CaveVines.pickBerries((Entity)this.field_17975, state, this.field_17975.getWorld(), this.targetPos);
/*      */     }
/*      */     
/*      */     private void pickSweetBerries(BlockState state) {
/*  951 */       int i = ((Integer)state.get((Property)SweetBerryBushBlock.AGE)).intValue();
/*  952 */       state.with((Property)SweetBerryBushBlock.AGE, Integer.valueOf(1));
/*  953 */       int j = 1 + (this.field_17975.getWorld()).random.nextInt(2) + ((i == 3) ? 1 : 0);
/*  954 */       ItemStack itemStack = this.field_17975.getEquippedStack(EquipmentSlot.MAINHAND);
/*  955 */       if (itemStack.isEmpty()) {
/*  956 */         this.field_17975.equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.SWEET_BERRIES));
/*  957 */         j--;
/*      */       } 
/*      */       
/*  960 */       if (j > 0) {
/*  961 */         Block.dropStack(this.field_17975.getWorld(), this.targetPos, new ItemStack((ItemConvertible)Items.SWEET_BERRIES, j));
/*      */       }
/*      */       
/*  964 */       this.field_17975.playSound(SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, 1.0F, 1.0F);
/*  965 */       this.field_17975.getWorld().setBlockState(this.targetPos, (BlockState)state.with((Property)SweetBerryBushBlock.AGE, Integer.valueOf(1)), 2);
/*  966 */       this.field_17975.getWorld().emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, this.targetPos, GameEvent.Emitter.of((Entity)this.field_17975));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/*  971 */       return (!this.field_17975.isSleeping() && super.canStart());
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/*  976 */       this.timer = 0;
/*  977 */       this.field_17975.setSitting(false);
/*  978 */       super.start();
/*      */     }
/*      */   }
/*      */   
/*      */   private class EscapeWhenNotAggressiveGoal extends EscapeDangerGoal {
/*      */     public EscapeWhenNotAggressiveGoal(FoxEntity foxEntity, double speed) {
/*  984 */       super(foxEntity, speed);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isInDanger() {
/*  989 */       return (!this.field_17983.isAggressive() && super.isInDanger());
/*      */     }
/*      */   }
/*      */   
/*      */   private static class FollowParentGoal extends net.minecraft.entity.ai.goal.FollowParentGoal {
/*      */     private final FoxEntity fox;
/*      */     
/*      */     public FollowParentGoal(FoxEntity fox, double speed) {
/*  997 */       super(fox, speed);
/*  998 */       this.fox = fox;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1003 */       return (!this.fox.isAggressive() && super.canStart());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/* 1008 */       return (!this.fox.isAggressive() && super.shouldContinue());
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/* 1013 */       this.fox.stopActions();
/* 1014 */       super.start();
/*      */     }
/*      */   }
/*      */   
/*      */   public static class FoxData extends PassiveEntity.PassiveData {
/*      */     public final FoxEntity.Variant type;
/*      */     
/*      */     public FoxData(FoxEntity.Variant type) {
/* 1022 */       super(false);
/* 1023 */       this.type = type;
/*      */     }
/*      */   }
/*      */   
/*      */   public class FoxLookControl extends LookControl {
/*      */     public FoxLookControl(FoxEntity foxEntity) {
/* 1029 */       super((MobEntity)foxEntity);
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/* 1034 */       if (!this.field_17979.isSleeping()) {
/* 1035 */         super.tick();
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*      */     protected boolean shouldStayHorizontal() {
/* 1041 */       return (!this.field_17979.isChasing() && !this.field_17979.isInSneakingPose() && !this.field_17979.isRollingHead() && !this.field_17979.isWalking());
/*      */     }
/*      */   }
/*      */   
/*      */   private class FoxMoveControl extends MoveControl {
/*      */     public FoxMoveControl(FoxEntity foxEntity) {
/* 1047 */       super((MobEntity)foxEntity);
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/* 1052 */       if (this.field_17981.wantsToPickupItem())
/* 1053 */         super.tick(); 
/*      */     }
/*      */   }
/*      */   
/*      */   private class FoxSwimGoal
/*      */     extends SwimGoal {
/*      */     public FoxSwimGoal(FoxEntity foxEntity) {
/* 1060 */       super((MobEntity)foxEntity);
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/* 1065 */       super.start();
/* 1066 */       this.field_17976.stopActions();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1071 */       return ((this.field_17976.isTouchingWater() && this.field_17976.getFluidHeight(FluidTags.WATER) > 0.25D) || this.field_17976.isInLava());
/*      */     }
/*      */   }
/*      */   
/*      */   private class GoToVillageGoal extends net.minecraft.entity.ai.goal.GoToVillageGoal {
/*      */     public GoToVillageGoal(FoxEntity foxEntity, int unused, int searchRange) {
/* 1077 */       super(foxEntity, searchRange);
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/* 1082 */       this.field_17982.stopActions();
/* 1083 */       super.start();
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1088 */       return (super.canStart() && canGoToVillage());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean shouldContinue() {
/* 1093 */       return (super.shouldContinue() && canGoToVillage());
/*      */     }
/*      */     
/*      */     private boolean canGoToVillage() {
/* 1097 */       return (!this.field_17982.isSleeping() && !this.field_17982.isSitting() && !this.field_17982.isAggressive() && this.field_17982.getTarget() == null);
/*      */     }
/*      */   }
/*      */   
/*      */   public class JumpChasingGoal extends DiveJumpingGoal {
/*      */     public JumpChasingGoal(FoxEntity foxEntity) {}
/*      */     
/* 1104 */     public boolean canStart() { if (!this.field_17984.isFullyCrouched()) {
/* 1105 */         return false;
/*      */       }
/* 1107 */       LivingEntity livingEntity = this.field_17984.getTarget();
/* 1108 */       if (livingEntity == null || !livingEntity.isAlive())
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1122 */         return false; }  if (livingEntity.getMovementDirection() != livingEntity.getHorizontalFacing())
/*      */         return false;  boolean bl = FoxEntity.canJumpChase(this.field_17984, livingEntity);
/*      */       if (!bl) {
/*      */         this.field_17984.getNavigation().findPathTo((Entity)livingEntity, 0);
/*      */         this.field_17984.setCrouching(false);
/*      */         this.field_17984.setRollingHead(false);
/*      */       } 
/* 1129 */       return bl; } public boolean shouldContinue() { LivingEntity livingEntity = this.field_17984.getTarget();
/* 1130 */       if (livingEntity == null || !livingEntity.isAlive())
/*      */       {
/*      */ 
/*      */         
/* 1134 */         return false; } 
/*      */       double d = (this.field_17984.getVelocity()).y;
/*      */       return ((d * d >= 0.05000000074505806D || Math.abs(this.field_17984.getPitch()) >= 15.0F || !this.field_17984.isOnGround()) && !this.field_17984.isWalking()); }
/*      */ 
/*      */     
/*      */     public boolean canStop() {
/* 1140 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public void start() {
/* 1145 */       this.field_17984.setJumping(true);
/* 1146 */       this.field_17984.setChasing(true);
/* 1147 */       this.field_17984.setRollingHead(false);
/* 1148 */       LivingEntity livingEntity = this.field_17984.getTarget();
/* 1149 */       if (livingEntity != null) {
/* 1150 */         this.field_17984.getLookControl().lookAt((Entity)livingEntity, 60.0F, 30.0F);
/*      */         
/* 1152 */         Vec3d vec3d = (new Vec3d(livingEntity.getX() - this.field_17984.getX(), livingEntity.getY() - this.field_17984.getY(), livingEntity.getZ() - this.field_17984.getZ())).normalize();
/*      */ 
/*      */         
/* 1155 */         this.field_17984.setVelocity(this.field_17984.getVelocity().add(vec3d.x * 0.8D, 0.9D, vec3d.z * 0.8D));
/*      */       } 
/*      */       
/* 1158 */       this.field_17984.getNavigation().stop();
/*      */     }
/*      */ 
/*      */     
/*      */     public void stop() {
/* 1163 */       this.field_17984.setCrouching(false);
/* 1164 */       this.field_17984.extraRollingHeight = 0.0F;
/* 1165 */       this.field_17984.lastExtraRollingHeight = 0.0F;
/* 1166 */       this.field_17984.setRollingHead(false);
/* 1167 */       this.field_17984.setChasing(false);
/*      */     }
/*      */ 
/*      */     
/*      */     public void tick() {
/* 1172 */       LivingEntity livingEntity = this.field_17984.getTarget();
/* 1173 */       if (livingEntity != null) {
/* 1174 */         this.field_17984.getLookControl().lookAt((Entity)livingEntity, 60.0F, 30.0F);
/*      */       }
/*      */       
/* 1177 */       if (!this.field_17984.isWalking()) {
/* 1178 */         Vec3d vec3d = this.field_17984.getVelocity();
/* 1179 */         if (vec3d.y * vec3d.y < 0.029999999329447746D && this.field_17984.getPitch() != 0.0F) {
/* 1180 */           this.field_17984.setPitch(MathHelper.lerpAngleDegrees(0.2F, this.field_17984.getPitch(), 0.0F));
/*      */         } else {
/* 1182 */           double d = vec3d.horizontalLength();
/* 1183 */           double e = Math.signum(-vec3d.y) * Math.acos(d / vec3d.length()) * 57.2957763671875D;
/* 1184 */           this.field_17984.setPitch((float)e);
/*      */         } 
/*      */       } 
/*      */       
/* 1188 */       if (livingEntity != null && this.field_17984.distanceTo((Entity)livingEntity) <= 2.0F) {
/* 1189 */         this.field_17984.tryAttack(castToServerWorld(this.field_17984.getWorld()), (Entity)livingEntity);
/* 1190 */       } else if (this.field_17984.getPitch() > 0.0F && this.field_17984.isOnGround() && (float)(this.field_17984.getVelocity()).y != 0.0F) {
/*      */ 
/*      */         
/* 1193 */         if (this.field_17984.getWorld().getBlockState(this.field_17984.getBlockPos()).isOf(Blocks.SNOW)) {
/* 1194 */           this.field_17984.setPitch(60.0F);
/* 1195 */           this.field_17984.setTarget((LivingEntity)null);
/* 1196 */           this.field_17984.setWalking(true);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private class LookAtEntityGoal extends net.minecraft.entity.ai.goal.LookAtEntityGoal { public LookAtEntityGoal(FoxEntity foxEntity, MobEntity fox, Class<? extends LivingEntity> targetType, float range) {
/* 1203 */       super(fox, targetType, range);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean canStart() {
/* 1208 */       return (super.canStart() && !this.field_19261.isWalking() && !this.field_19261.isRollingHead());
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean shouldContinue()
/*      */     {
/* 1514 */       return (super.shouldContinue() && !this.field_19261.isWalking() && !this.field_19261.isRollingHead()); } } private class MateGoal extends AnimalMateGoal { public MateGoal(FoxEntity fox, double chance) { super(fox, chance); } public void start() { ((FoxEntity)this.animal).stopActions(); ((FoxEntity)this.mate).stopActions(); super.start(); } protected void breed() { ServerWorld serverWorld = this.world; FoxEntity foxEntity = (FoxEntity)this.animal.createChild(serverWorld, this.mate); if (foxEntity == null) return;  ServerPlayerEntity serverPlayerEntity = this.animal.getLovingPlayer(); ServerPlayerEntity serverPlayerEntity2 = this.mate.getLovingPlayer(); ServerPlayerEntity serverPlayerEntity3 = serverPlayerEntity; if (serverPlayerEntity != null) { foxEntity.trust((LivingEntity)serverPlayerEntity); } else { serverPlayerEntity3 = serverPlayerEntity2; }  if (serverPlayerEntity2 != null && serverPlayerEntity != serverPlayerEntity2) foxEntity.trust((LivingEntity)serverPlayerEntity2);  if (serverPlayerEntity3 != null) { serverPlayerEntity3.incrementStat(Stats.ANIMALS_BRED); Criteria.BRED_ANIMALS.trigger(serverPlayerEntity3, this.animal, this.mate, foxEntity); }  this.animal.setBreedingAge(6000); this.mate.setBreedingAge(6000); this.animal.resetLoveTicks(); this.mate.resetLoveTicks(); foxEntity.setBreedingAge(-24000); foxEntity.refreshPositionAndAngles(this.animal.getX(), this.animal.getY(), this.animal.getZ(), 0.0F, 0.0F); serverWorld.spawnEntityAndPassengers((Entity)foxEntity); this.world.sendEntityStatus((Entity)this.animal, (byte)18); if (serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) this.world.spawnEntity((Entity)new ExperienceOrbEntity((World)this.world, this.animal.getX(), this.animal.getY(), this.animal.getZ(), this.animal.getRandom().nextInt(7) + 1));  } } private class MoveToHuntGoal extends Goal { public MoveToHuntGoal(FoxEntity foxEntity) { setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK)); } public boolean canStart() { if (this.field_17995.isSleeping()) return false;  LivingEntity livingEntity = this.field_17995.getTarget(); return (livingEntity != null && livingEntity.isAlive() && FoxEntity.CHICKEN_AND_RABBIT_FILTER.test(livingEntity) && this.field_17995.squaredDistanceTo((Entity)livingEntity) > 36.0D && !this.field_17995.isInSneakingPose() && !this.field_17995.isRollingHead() && !FoxEntity.method_36636(this.field_17995)); } public void start() { this.field_17995.setSitting(false); this.field_17995.setWalking(false); } public void stop() { LivingEntity livingEntity = this.field_17995.getTarget(); if (livingEntity != null && FoxEntity.canJumpChase(this.field_17995, livingEntity)) { this.field_17995.setRollingHead(true); this.field_17995.setCrouching(true); this.field_17995.getNavigation().stop(); this.field_17995.getLookControl().lookAt((Entity)livingEntity, this.field_17995.getMaxHeadRotation(), this.field_17995.getMaxLookPitchChange()); } else { this.field_17995.setRollingHead(false); this.field_17995.setCrouching(false); }  } public void tick() { LivingEntity livingEntity = this.field_17995.getTarget(); if (livingEntity == null) return;  this.field_17995.getLookControl().lookAt((Entity)livingEntity, this.field_17995.getMaxHeadRotation(), this.field_17995.getMaxLookPitchChange()); if (this.field_17995.squaredDistanceTo((Entity)livingEntity) <= 36.0D) { this.field_17995.setRollingHead(true); this.field_17995.setCrouching(true); this.field_17995.getNavigation().stop(); } else { this.field_17995.getNavigation().startMovingTo((Entity)livingEntity, 1.5D); }  } } private class PickupItemGoal extends Goal { public PickupItemGoal(FoxEntity foxEntity) { setControls(EnumSet.of(Goal.Control.MOVE)); } public boolean canStart() { if (!this.field_17985.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty()) return false;  if (this.field_17985.getTarget() != null || this.field_17985.getAttacker() != null) return false;  if (!this.field_17985.wantsToPickupItem()) return false;  if (this.field_17985.getRandom().nextInt(toGoalTicks(10)) != 0) return false;  List<ItemEntity> list = this.field_17985.getWorld().getEntitiesByClass(ItemEntity.class, this.field_17985.getBoundingBox().expand(8.0D, 8.0D, 8.0D), FoxEntity.PICKABLE_DROP_FILTER); return (!list.isEmpty() && this.field_17985.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty()); } public void tick() { List<ItemEntity> list = this.field_17985.getWorld().getEntitiesByClass(ItemEntity.class, this.field_17985.getBoundingBox().expand(8.0D, 8.0D, 8.0D), FoxEntity.PICKABLE_DROP_FILTER); ItemStack itemStack = this.field_17985.getEquippedStack(EquipmentSlot.MAINHAND); if (itemStack.isEmpty() && !list.isEmpty()) this.field_17985.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);  } public void start() { List<ItemEntity> list = this.field_17985.getWorld().getEntitiesByClass(ItemEntity.class, this.field_17985.getBoundingBox().expand(8.0D, 8.0D, 8.0D), FoxEntity.PICKABLE_DROP_FILTER); if (!list.isEmpty()) this.field_17985.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);  } } private class SitDownAndLookAroundGoal extends CalmDownGoal { private double lookX; private double lookZ; private int timer; private int counter; public SitDownAndLookAroundGoal(FoxEntity foxEntity) { super(foxEntity); setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK)); } public boolean canStart() { return (this.field_17986.getAttacker() == null && this.field_17986.getRandom().nextFloat() < 0.02F && !this.field_17986.isSleeping() && this.field_17986.getTarget() == null && this.field_17986.getNavigation().isIdle() && !canCalmDown() && !this.field_17986.isChasing() && !this.field_17986.isInSneakingPose()); } public boolean shouldContinue() { return (this.counter > 0); } public void start() { chooseNewAngle(); this.counter = 2 + this.field_17986.getRandom().nextInt(3); this.field_17986.setSitting(true); this.field_17986.getNavigation().stop(); } public void stop() { this.field_17986.setSitting(false); } public void tick() { this.timer--; if (this.timer <= 0) { this.counter--; chooseNewAngle(); }  this.field_17986.getLookControl().lookAt(this.field_17986.getX() + this.lookX, this.field_17986.getEyeY(), this.field_17986.getZ() + this.lookZ, this.field_17986.getMaxHeadRotation(), this.field_17986.getMaxLookPitchChange()); } private void chooseNewAngle() { double d = 6.283185307179586D * this.field_17986.getRandom().nextDouble(); this.lookX = Math.cos(d); this.lookZ = Math.sin(d); this.timer = getTickCount(80 + this.field_17986.getRandom().nextInt(20)); } } private class StopWanderingGoal extends Goal { int timer; public StopWanderingGoal(FoxEntity foxEntity) { setControls(EnumSet.of(Goal.Control.LOOK, Goal.Control.JUMP, Goal.Control.MOVE)); } public boolean canStart() { return this.field_17970.isWalking(); } public boolean shouldContinue() { return (canStart() && this.timer > 0); } public void start() { this.timer = getTickCount(40); } public void stop() { this.field_17970.setWalking(false); } public void tick() { this.timer--; } } public enum Variant implements StringIdentifiable { RED(0, "red"), SNOW(1, "snow"); public static final Variant DEFAULT = RED; public static final StringIdentifiable.EnumCodec<Variant> CODEC = StringIdentifiable.createCodec(Variant::values); private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex); private final int index; private final String id; Variant(int index, String id) { this.index = index; this.id = id; } public String asString() { return this.id; } public int getIndex() { return this.index; } public static Variant byIndex(int index) { return INDEX_MAPPER.apply(index); } public static Variant fromBiome(RegistryEntry<Biome> biome) { return biome.isIn(BiomeTags.SPAWNS_SNOW_FOXES) ? SNOW : RED; } static {  } } public class WorriableEntityFilter implements TargetPredicate.EntityPredicate { public boolean test(LivingEntity livingEntity, ServerWorld serverWorld) { if (livingEntity instanceof FoxEntity) return false;  if (livingEntity instanceof ChickenEntity || livingEntity instanceof RabbitEntity || livingEntity instanceof net.minecraft.entity.mob.HostileEntity) return true;  if (livingEntity instanceof TameableEntity) return !((TameableEntity)livingEntity).isTamed();  if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (playerEntity.isSpectator() || playerEntity.isCreative()) return false;  }  return this.field_17971.canTrust(livingEntity) ? false : ((!livingEntity.isSleeping() && !livingEntity.isSneaky())); }
/*      */ 
/*      */     
/*      */     public WorriableEntityFilter(FoxEntity foxEntity) {} }
/*      */ 
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FoxEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */