/*     */ package net.minecraft.entity.passive;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.Flutterer;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.control.FlightMoveControl;
/*     */ import net.minecraft.entity.ai.goal.FlyGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowMobGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowOwnerGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.SitGoal;
/*     */ import net.minecraft.entity.ai.goal.SitOnOwnerShoulderGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.pathing.BirdNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ParrotEntity extends TameableShoulderEntity implements Flutterer {
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(ParrotEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   
/*     */   private static final Predicate<MobEntity> CAN_IMITATE = new Predicate<MobEntity>() {
/*     */       public boolean test(@Nullable MobEntity mobEntity) {
/*  78 */         return (mobEntity != null && ParrotEntity.MOB_SOUNDS.containsKey(mobEntity.getType()));
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final Map<EntityType<?>, SoundEvent> MOB_SOUNDS;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float flapProgress;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float maxWingDeviation;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float lastMaxWingDeviation;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float lastFlapProgress;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float flapSpeed;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float field_28640;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean songPlaying;
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private BlockPos songSource;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParrotEntity(EntityType<? extends ParrotEntity> entityType, World world) {
/* 132 */     super((EntityType)entityType, world); this.flapSpeed = 1.0F; this.field_28640 = 1.0F;
/* 133 */     this.moveControl = (MoveControl)new FlightMoveControl((MobEntity)this, 10, false);
/* 134 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0F);
/* 135 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
/* 136 */     setPathfindingPenalty(PathNodeType.COCOA, -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 142 */     setVariant((Variant)Util.getRandom((Object[])Variant.values(), world.getRandom()));
/* 143 */     if (entityData == null) {
/* 144 */       entityData = new PassiveEntity.PassiveData(false);
/*     */     }
/*     */     
/* 147 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 152 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 157 */     this.goalSelector.add(0, (Goal)new TameableEntity.TameableEscapeDangerGoal(this, 1.25D));
/* 158 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/* 159 */     this.goalSelector.add(1, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/* 160 */     this.goalSelector.add(2, (Goal)new SitGoal(this));
/* 161 */     this.goalSelector.add(2, (Goal)new FollowOwnerGoal(this, 1.0D, 5.0F, 1.0F));
/* 162 */     this.goalSelector.add(2, (Goal)new FlyOntoTreeGoal(this, 1.0D));
/* 163 */     this.goalSelector.add(3, (Goal)new SitOnOwnerShoulderGoal(this));
/* 164 */     this.goalSelector.add(3, (Goal)new FollowMobGoal((MobEntity)this, 1.0D, 3.0F, 7.0F));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createParrotAttributes() {
/* 168 */     return AnimalEntity.createAnimalAttributes()
/* 169 */       .add(EntityAttributes.MAX_HEALTH, 6.0D)
/* 170 */       .add(EntityAttributes.FLYING_SPEED, 0.4000000059604645D)
/* 171 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D)
/* 172 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 177 */     BirdNavigation birdNavigation = new BirdNavigation((MobEntity)this, world);
/* 178 */     birdNavigation.setCanOpenDoors(false);
/* 179 */     birdNavigation.setCanSwim(true);
/* 180 */     return (EntityNavigation)birdNavigation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 185 */     if (this.songSource == null || !this.songSource.isWithinDistance((Position)getPos(), 3.46D) || !getWorld().getBlockState(this.songSource).isOf(Blocks.JUKEBOX)) {
/*     */ 
/*     */       
/* 188 */       this.songPlaying = false;
/* 189 */       this.songSource = null;
/*     */     } 
/*     */     
/* 192 */     if ((getWorld()).random.nextInt(400) == 0) {
/* 193 */       imitateNearbyMob(getWorld(), (Entity)this);
/*     */     }
/*     */     
/* 196 */     super.tickMovement();
/* 197 */     flapWings();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNearbySongPlaying(BlockPos songPosition, boolean playing) {
/* 202 */     this.songSource = songPosition;
/* 203 */     this.songPlaying = playing;
/*     */   }
/*     */   
/*     */   public boolean isSongPlaying() {
/* 207 */     return this.songPlaying;
/*     */   }
/*     */   
/*     */   private void flapWings() {
/* 211 */     this.lastFlapProgress = this.flapProgress;
/* 212 */     this.lastMaxWingDeviation = this.maxWingDeviation;
/* 213 */     this.maxWingDeviation += ((isOnGround() || hasVehicle()) ? -1 : 4) * 0.3F;
/* 214 */     this.maxWingDeviation = MathHelper.clamp(this.maxWingDeviation, 0.0F, 1.0F);
/* 215 */     if (!isOnGround() && this.flapSpeed < 1.0F) {
/* 216 */       this.flapSpeed = 1.0F;
/*     */     }
/*     */     
/* 219 */     this.flapSpeed *= 0.9F;
/* 220 */     Vec3d vec3d = getVelocity();
/* 221 */     if (!isOnGround() && vec3d.y < 0.0D) {
/* 222 */       setVelocity(vec3d.multiply(1.0D, 0.6D, 1.0D));
/*     */     }
/*     */     
/* 225 */     this.flapProgress += this.flapSpeed * 2.0F;
/*     */   }
/*     */   
/*     */   public static boolean imitateNearbyMob(World world, Entity parrot) {
/* 229 */     if (!parrot.isAlive() || parrot.isSilent() || world.random.nextInt(2) != 0)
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
/*     */       
/* 242 */       return false; }  List<MobEntity> list = world.getEntitiesByClass(MobEntity.class, parrot.getBoundingBox().expand(20.0D), CAN_IMITATE); if (!list.isEmpty()) {
/*     */       MobEntity mobEntity = list.get(world.random.nextInt(list.size())); if (!mobEntity.isSilent()) {
/*     */         SoundEvent soundEvent = getSound(mobEntity.getType()); world.playSound(null, parrot.getX(), parrot.getY(), parrot.getZ(), soundEvent, parrot.getSoundCategory(), 0.7F, getSoundPitch(world.random));
/*     */         return true;
/*     */       } 
/*     */     } 
/* 248 */     return false; } public ActionResult interactMob(PlayerEntity player, Hand hand) { ItemStack itemStack = player.getStackInHand(hand);
/* 249 */     if (!isTamed() && itemStack.isIn(ItemTags.PARROT_FOOD)) {
/* 250 */       eat(player, hand, itemStack);
/* 251 */       if (!isSilent()) {
/* 252 */         getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PARROT_EAT, getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
/*     */       }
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
/* 265 */       if (!(getWorld()).isClient) {
/* 266 */         if (this.random.nextInt(10) == 0) {
/* 267 */           setTamedBy(player);
/* 268 */           getWorld().sendEntityStatus((Entity)this, (byte)7);
/*     */         } else {
/* 270 */           getWorld().sendEntityStatus((Entity)this, (byte)6);
/*     */         } 
/*     */       }
/*     */       
/* 274 */       return (ActionResult)ActionResult.SUCCESS;
/* 275 */     }  if (itemStack.isIn(ItemTags.PARROT_POISONOUS_FOOD)) {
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
/* 286 */       eat(player, hand, itemStack);
/* 287 */       addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 900));
/* 288 */       if (player.isCreative() || !isInvulnerable()) {
/* 289 */         serverDamage(getDamageSources().playerAttack(player), Float.MAX_VALUE);
/*     */       }
/*     */       
/* 292 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     }  if (!isInAir() && isTamed() && isOwner((LivingEntity)player)) {
/*     */       if (!(getWorld()).isClient)
/*     */         setSitting(!isSitting()); 
/*     */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 298 */     return super.interactMob(player, hand); } public boolean isBreedingItem(ItemStack stack) { return false; }
/*     */ 
/*     */   
/*     */   public static boolean canSpawn(EntityType<ParrotEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 302 */     return (world.getBlockState(pos.down()).isIn(BlockTags.PARROTS_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/* 311 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 317 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public SoundEvent getAmbientSound() {
/* 323 */     return getRandomSound(getWorld(), (getWorld()).random);
/*     */   }
/*     */   
/*     */   public static SoundEvent getRandomSound(World world, Random random) {
/* 327 */     if (world.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(1000) == 0) {
/* 328 */       List<EntityType<?>> list = Lists.newArrayList(MOB_SOUNDS.keySet());
/* 329 */       return getSound(list.get(random.nextInt(list.size())));
/*     */     } 
/* 331 */     return SoundEvents.ENTITY_PARROT_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   private static SoundEvent getSound(EntityType<?> imitate) {
/* 336 */     return MOB_SOUNDS.getOrDefault(imitate, SoundEvents.ENTITY_PARROT_AMBIENT);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 341 */     return SoundEvents.ENTITY_PARROT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 346 */     return SoundEvents.ENTITY_PARROT_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 351 */     playSound(SoundEvents.ENTITY_PARROT_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isFlappingWings() {
/* 356 */     return (this.speed > this.field_28640);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addFlapEffects() {
/* 361 */     playSound(SoundEvents.ENTITY_PARROT_FLY, 0.15F, 1.0F);
/* 362 */     this.field_28640 = this.speed + this.maxWingDeviation / 2.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSoundPitch() {
/* 367 */     return getSoundPitch(this.random);
/*     */   }
/*     */   
/*     */   public static float getSoundPitch(Random random) {
/* 371 */     return (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 376 */     return SoundCategory.NEUTRAL;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 381 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void pushAway(Entity entity) {
/* 386 */     if (entity instanceof PlayerEntity)
/* 387 */       return;  super.pushAway(entity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 393 */     if (isInvulnerableTo(world, source)) {
/* 394 */       return false;
/*     */     }
/* 396 */     setSitting(false);
/* 397 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public Variant getVariant() {
/* 402 */     return Variant.byIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 406 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.index));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 412 */     return (T)((type == DataComponentTypes.PARROT_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 417 */     copyComponentFrom(from, DataComponentTypes.PARROT_VARIANT);
/* 418 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 423 */     if (type == DataComponentTypes.PARROT_VARIANT) {
/* 424 */       setVariant((Variant)castComponentValue(DataComponentTypes.PARROT_VARIANT, value));
/* 425 */       return true;
/*     */     } 
/* 427 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 433 */     super.initDataTracker(builder);
/* 434 */     builder.add(VARIANT, Integer.valueOf(Variant.DEFAULT.index));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 439 */     super.writeCustomData(view);
/* 440 */     view.put("Variant", Variant.INDEX_CODEC, getVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 445 */     super.readCustomData(view);
/* 446 */     setVariant(view.read("Variant", Variant.INDEX_CODEC).orElse(Variant.DEFAULT));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInAir() {
/* 451 */     return !isOnGround();
/*     */   }
/*     */   
/*     */   protected boolean canTeleportOntoLeaves()
/*     */   {
/* 456 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 461 */     return new Vec3d(0.0D, (0.5F * getStandingEyeHeight()), (getWidth() * 0.4F)); } static { MOB_SOUNDS = (Map<EntityType<?>, SoundEvent>)Util.make(Maps.newHashMap(), map -> {
/*     */           map.put(EntityType.BLAZE, SoundEvents.ENTITY_PARROT_IMITATE_BLAZE); map.put(EntityType.BOGGED, SoundEvents.ENTITY_PARROT_IMITATE_BOGGED); map.put(EntityType.BREEZE, SoundEvents.ENTITY_PARROT_IMITATE_BREEZE); map.put(EntityType.CAVE_SPIDER, SoundEvents.ENTITY_PARROT_IMITATE_SPIDER); map.put(EntityType.CREAKING, SoundEvents.ENTITY_PARROT_IMITATE_CREAKING); map.put(EntityType.CREEPER, SoundEvents.ENTITY_PARROT_IMITATE_CREEPER); map.put(EntityType.DROWNED, SoundEvents.ENTITY_PARROT_IMITATE_DROWNED); map.put(EntityType.ELDER_GUARDIAN, SoundEvents.ENTITY_PARROT_IMITATE_ELDER_GUARDIAN); map.put(EntityType.ENDER_DRAGON, SoundEvents.ENTITY_PARROT_IMITATE_ENDER_DRAGON); map.put(EntityType.ENDERMITE, SoundEvents.ENTITY_PARROT_IMITATE_ENDERMITE); map.put(EntityType.EVOKER, SoundEvents.ENTITY_PARROT_IMITATE_EVOKER); map.put(EntityType.GHAST, SoundEvents.ENTITY_PARROT_IMITATE_GHAST); map.put(EntityType.HAPPY_GHAST, SoundEvents.INTENTIONALLY_EMPTY); map.put(EntityType.GUARDIAN, SoundEvents.ENTITY_PARROT_IMITATE_GUARDIAN); map.put(EntityType.HOGLIN, SoundEvents.ENTITY_PARROT_IMITATE_HOGLIN); map.put(EntityType.HUSK, SoundEvents.ENTITY_PARROT_IMITATE_HUSK); map.put(EntityType.ILLUSIONER, SoundEvents.ENTITY_PARROT_IMITATE_ILLUSIONER); map.put(EntityType.MAGMA_CUBE, SoundEvents.ENTITY_PARROT_IMITATE_MAGMA_CUBE); map.put(EntityType.PHANTOM, SoundEvents.ENTITY_PARROT_IMITATE_PHANTOM); map.put(EntityType.PIGLIN, SoundEvents.ENTITY_PARROT_IMITATE_PIGLIN); map.put(EntityType.PIGLIN_BRUTE, SoundEvents.ENTITY_PARROT_IMITATE_PIGLIN_BRUTE); map.put(EntityType.PILLAGER, SoundEvents.ENTITY_PARROT_IMITATE_PILLAGER); map.put(EntityType.RAVAGER, SoundEvents.ENTITY_PARROT_IMITATE_RAVAGER); map.put(EntityType.SHULKER, SoundEvents.ENTITY_PARROT_IMITATE_SHULKER); map.put(EntityType.SILVERFISH, SoundEvents.ENTITY_PARROT_IMITATE_SILVERFISH); map.put(EntityType.SKELETON, SoundEvents.ENTITY_PARROT_IMITATE_SKELETON); map.put(EntityType.SLIME, SoundEvents.ENTITY_PARROT_IMITATE_SLIME); map.put(EntityType.SPIDER, SoundEvents.ENTITY_PARROT_IMITATE_SPIDER); map.put(EntityType.STRAY, SoundEvents.ENTITY_PARROT_IMITATE_STRAY); map.put(EntityType.VEX, SoundEvents.ENTITY_PARROT_IMITATE_VEX); map.put(EntityType.VINDICATOR, SoundEvents.ENTITY_PARROT_IMITATE_VINDICATOR); map.put(EntityType.WARDEN, SoundEvents.ENTITY_PARROT_IMITATE_WARDEN); map.put(EntityType.WITCH, SoundEvents.ENTITY_PARROT_IMITATE_WITCH); map.put(EntityType.WITHER, SoundEvents.ENTITY_PARROT_IMITATE_WITHER); map.put(EntityType.WITHER_SKELETON, SoundEvents.ENTITY_PARROT_IMITATE_WITHER_SKELETON); map.put(EntityType.ZOGLIN, SoundEvents.ENTITY_PARROT_IMITATE_ZOGLIN);
/*     */           map.put(EntityType.ZOMBIE, SoundEvents.ENTITY_PARROT_IMITATE_ZOMBIE);
/*     */           map.put(EntityType.ZOMBIE_VILLAGER, SoundEvents.ENTITY_PARROT_IMITATE_ZOMBIE_VILLAGER);
/*     */         }); } private static class FlyOntoTreeGoal extends FlyGoal {
/* 466 */     public FlyOntoTreeGoal(PathAwareEntity pathAwareEntity, double d) { super(pathAwareEntity, d); }
/*     */ 
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     protected Vec3d getWanderTarget() {
/* 472 */       Vec3d vec3d = null;
/* 473 */       if (this.mob.isTouchingWater()) {
/* 474 */         vec3d = FuzzyTargeting.find(this.mob, 15, 15);
/*     */       }
/*     */       
/* 477 */       if (this.mob.getRandom().nextFloat() >= this.probability) {
/* 478 */         vec3d = locateTree();
/*     */       }
/*     */       
/* 481 */       return (vec3d == null) ? super.getWanderTarget() : vec3d;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private Vec3d locateTree() {
/* 486 */       BlockPos blockPos = this.mob.getBlockPos();
/* 487 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 488 */       BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/*     */       
/* 490 */       Iterable<BlockPos> iterable = BlockPos.iterate(MathHelper.floor(this.mob.getX() - 3.0D), MathHelper.floor(this.mob.getY() - 6.0D), MathHelper.floor(this.mob.getZ() - 3.0D), MathHelper.floor(this.mob.getX() + 3.0D), MathHelper.floor(this.mob.getY() + 6.0D), MathHelper.floor(this.mob.getZ() + 3.0D)); for (BlockPos blockPos2 : iterable) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 498 */         if (blockPos.equals(blockPos2))
/* 499 */           continue;  BlockState blockState = this.mob.getWorld().getBlockState((BlockPos)mutable2.set((Vec3i)blockPos2, Direction.DOWN));
/* 500 */         boolean bl = (blockState.getBlock() instanceof net.minecraft.block.LeavesBlock || blockState.isIn(BlockTags.LOGS));
/* 501 */         if (bl && this.mob.getWorld().isAir(blockPos2) && this.mob.getWorld().isAir((BlockPos)mutable.set((Vec3i)blockPos2, Direction.UP))) {
/* 502 */           return Vec3d.ofBottomCenter((Vec3i)blockPos2);
/*     */         }
/*     */       } 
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
/* 544 */       return null; } } public enum Variant implements StringIdentifiable { RED_BLUE(0, "red_blue"), BLUE(1, "blue"), GREEN(2, "green"), YELLOW_BLUE(3, "yellow_blue"), GRAY(4, "gray"); public static final Variant DEFAULT = RED_BLUE; private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.CLAMP); public static final Codec<Variant> CODEC = (Codec<Variant>)StringIdentifiable.createCodec(Variant::values); @Deprecated public static final Codec<Variant> INDEX_CODEC = Codec.INT.xmap(INDEX_MAPPER::apply, Variant::getIndex); public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex); final int index; private final String id; Variant(int index, String id) { this.index = index; this.id = id; } public int getIndex() { return this.index; } public static Variant byIndex(int index) { return INDEX_MAPPER.apply(index); } public String asString() { return this.id; }
/*     */ 
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ParrotEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */