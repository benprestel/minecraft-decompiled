/*     */ package net.minecraft.entity.mob;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collections;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockRenderType;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.WardenAngerManager;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.task.SonicBoomTask;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeNavigator;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffectUtil;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.EntityPositionSource;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.event.listener.EntityGameEventHandler;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Contract;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WardenEntity extends HostileEntity implements Vibrations {
/*     */   private static final int field_38142 = 40;
/*     */   private static final int field_38860 = 200;
/*     */   private static final int MAX_HEALTH = 500;
/*     */   private static final float MOVEMENT_SPEED = 0.3F;
/*     */   private static final float KNOCKBACK_RESISTANCE = 1.0F;
/*     */   private static final float ATTACK_KNOCKBACK = 1.5F;
/*     */   private static final int ATTACK_DAMAGE = 30;
/*     */   private static final int FOLLOW_RANGE = 24;
/*     */   private static final TrackedData<Integer> ANGER = DataTracker.registerData(WardenEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final int field_38149 = 200;
/*     */   private static final int DARKNESS_EFFECT_DURATION = 260;
/*     */   private static final int field_38151 = 20;
/*     */   private static final int field_38152 = 120;
/*     */   private static final int field_38153 = 20;
/*     */   private static final int ANGRINESS_AMOUNT = 35;
/*     */   private static final int field_38156 = 10;
/*     */   private static final int field_39117 = 20;
/*     */   private static final int field_38157 = 100;
/*     */   private static final int field_38158 = 20;
/*     */   private static final int field_38159 = 30;
/*     */   private static final float field_38160 = 4.5F;
/*     */   private static final float field_38161 = 0.7F;
/*     */   private static final int field_39305 = 30;
/*     */   private int tendrilAlpha;
/*     */   private int lastTendrilAlpha;
/*     */   private int heartbeatCooldown;
/*     */   private int lastHeartbeatCooldown;
/*     */   public AnimationState roaringAnimationState;
/*     */   public AnimationState sniffingAnimationState;
/*     */   public AnimationState emergingAnimationState;
/*     */   public AnimationState diggingAnimationState;
/*     */   public AnimationState attackingAnimationState;
/*     */   public AnimationState chargingSonicBoomAnimationState;
/*     */   private final EntityGameEventHandler<Vibrations.VibrationListener> gameEventHandler;
/*     */   private final Vibrations.Callback vibrationCallback;
/*     */   private Vibrations.ListenerData vibrationListenerData;
/*     */   WardenAngerManager angerManager;
/*     */   
/*     */   public WardenEntity(EntityType<? extends HostileEntity> entityType, World world) {
/* 116 */     super(entityType, world); this.roaringAnimationState = new AnimationState(); this.sniffingAnimationState = new AnimationState(); this.emergingAnimationState = new AnimationState(); this.diggingAnimationState = new AnimationState(); this.attackingAnimationState = new AnimationState(); this.chargingSonicBoomAnimationState = new AnimationState(); this.angerManager = new WardenAngerManager(this::isValidTarget, Collections.emptyList());
/* 117 */     this.vibrationCallback = new VibrationCallback(this);
/* 118 */     this.vibrationListenerData = new Vibrations.ListenerData();
/* 119 */     this.gameEventHandler = new EntityGameEventHandler((GameEventListener)new Vibrations.VibrationListener(this));
/* 120 */     this.experiencePoints = 5;
/* 121 */     getNavigation().setCanSwim(true);
/* 122 */     setPathfindingPenalty(PathNodeType.UNPASSABLE_RAIL, 0.0F);
/* 123 */     setPathfindingPenalty(PathNodeType.DAMAGE_OTHER, 8.0F);
/* 124 */     setPathfindingPenalty(PathNodeType.POWDER_SNOW, 8.0F);
/* 125 */     setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
/* 126 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
/* 127 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 132 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket((Entity)this, entityTrackerEntry, isInPose(EntityPose.EMERGING) ? 1 : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 137 */     super.onSpawnPacket(packet);
/* 138 */     if (packet.getEntityData() == 1) {
/* 139 */       setPose(EntityPose.EMERGING);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 145 */     return (super.canSpawn(world) && world.isSpaceEmpty((Entity)this, getType().getDimensions().getBoxAt(getPos())));
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 150 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/* 155 */     return (isDiggingOrEmerging() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) ? true : super.isInvulnerableTo(world, source);
/*     */   }
/*     */   
/*     */   boolean isDiggingOrEmerging() {
/* 159 */     return (isInPose(EntityPose.DIGGING) || isInPose(EntityPose.EMERGING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canStartRiding(Entity entity) {
/* 164 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWeaponDisableBlockingForSeconds() {
/* 169 */     return 5.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float calculateNextStepSoundDistance() {
/* 174 */     return this.distanceTraveled + 0.55F;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder addAttributes() {
/* 178 */     return HostileEntity.createHostileAttributes()
/* 179 */       .add(EntityAttributes.MAX_HEALTH, 500.0D)
/* 180 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 181 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0D)
/* 182 */       .add(EntityAttributes.ATTACK_KNOCKBACK, 1.5D)
/* 183 */       .add(EntityAttributes.ATTACK_DAMAGE, 30.0D)
/* 184 */       .add(EntityAttributes.FOLLOW_RANGE, 24.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean occludeVibrationSignals() {
/* 189 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 194 */     return 4.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 200 */     return (isInPose(EntityPose.ROARING) || isDiggingOrEmerging()) ? null : getAngriness().getSound();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 205 */     return SoundEvents.ENTITY_WARDEN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 210 */     return SoundEvents.ENTITY_WARDEN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 215 */     playSound(SoundEvents.ENTITY_WARDEN_STEP, 10.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 220 */     world.sendEntityStatus((Entity)this, (byte)4);
/* 221 */     playSound(SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, 10.0F, getSoundPitch());
/* 222 */     SonicBoomTask.cooldown(this, 40);
/* 223 */     return super.tryAttack(world, target);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 228 */     super.initDataTracker(builder);
/* 229 */     builder.add(ANGER, Integer.valueOf(0));
/*     */   }
/*     */   
/*     */   public int getAnger() {
/* 233 */     return ((Integer)this.dataTracker.get(ANGER)).intValue();
/*     */   }
/*     */   
/*     */   private void updateAnger() {
/* 237 */     this.dataTracker.set(ANGER, Integer.valueOf(getAngerAtTarget()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 242 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 243 */       Vibrations.Ticker.tick((World)serverWorld, this.vibrationListenerData, this.vibrationCallback);
/* 244 */       if (isPersistent() || cannotDespawn()) {
/* 245 */         WardenBrain.resetDigCooldown(this);
/*     */       } }
/*     */ 
/*     */     
/* 249 */     super.tick();
/* 250 */     if (getWorld().isClient()) {
/* 251 */       if (this.age % getHeartRate() == 0) {
/* 252 */         this.heartbeatCooldown = 10;
/* 253 */         if (!isSilent()) {
/* 254 */           getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_WARDEN_HEARTBEAT, getSoundCategory(), 5.0F, getSoundPitch(), false);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 259 */       this.lastTendrilAlpha = this.tendrilAlpha;
/* 260 */       if (this.tendrilAlpha > 0) {
/* 261 */         this.tendrilAlpha--;
/*     */       }
/*     */       
/* 264 */       this.lastHeartbeatCooldown = this.heartbeatCooldown;
/* 265 */       if (this.heartbeatCooldown > 0) {
/* 266 */         this.heartbeatCooldown--;
/*     */       }
/*     */       
/* 269 */       switch (null.field_38170[getPose().ordinal()]) {
/*     */         case 1:
/* 271 */           addDigParticles(this.emergingAnimationState);
/*     */           break;
/*     */         case 2:
/* 274 */           addDigParticles(this.diggingAnimationState);
/*     */           break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 281 */     Profiler profiler = Profilers.get();
/* 282 */     profiler.push("wardenBrain");
/* 283 */     getBrain().tick(world, this);
/* 284 */     profiler.pop();
/* 285 */     super.mobTick(world);
/* 286 */     if ((this.age + getId()) % 120 == 0) {
/* 287 */       addDarknessToClosePlayers(world, getPos(), (Entity)this, 20);
/*     */     }
/*     */     
/* 290 */     if (this.age % 20 == 0) {
/* 291 */       this.angerManager.tick(world, this::isValidTarget);
/* 292 */       updateAnger();
/*     */     } 
/*     */     
/* 295 */     WardenBrain.updateActivities(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 300 */     if (status == 4) {
/* 301 */       this.roaringAnimationState.stop();
/* 302 */       this.attackingAnimationState.start(this.age);
/* 303 */     } else if (status == 61) {
/* 304 */       this.tendrilAlpha = 10;
/* 305 */     } else if (status == 62) {
/* 306 */       this.chargingSonicBoomAnimationState.start(this.age);
/*     */     } else {
/* 308 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getHeartRate() {
/* 313 */     float f = getAnger() / Angriness.ANGRY.getThreshold();
/* 314 */     return 40 - MathHelper.floor(MathHelper.clamp(f, 0.0F, 1.0F) * 30.0F);
/*     */   }
/*     */   
/*     */   public float getTendrilAlpha(float tickProgress) {
/* 318 */     return MathHelper.lerp(tickProgress, this.lastTendrilAlpha, this.tendrilAlpha) / 10.0F;
/*     */   }
/*     */   
/*     */   public float getHeartAlpha(float tickProgress) {
/* 322 */     return MathHelper.lerp(tickProgress, this.lastHeartbeatCooldown, this.heartbeatCooldown) / 10.0F;
/*     */   }
/*     */   
/*     */   private void addDigParticles(AnimationState animationState) {
/* 326 */     if ((float)animationState.getTimeInMilliseconds(this.age) < 4500.0F) {
/* 327 */       Random random = getRandom();
/* 328 */       BlockState blockState = getSteppingBlockState();
/* 329 */       if (blockState.getRenderType() != BlockRenderType.INVISIBLE) {
/* 330 */         for (int i = 0; i < 30; i++) {
/* 331 */           double d = getX() + MathHelper.nextBetween(random, -0.7F, 0.7F);
/* 332 */           double e = getY();
/* 333 */           double f = getZ() + MathHelper.nextBetween(random, -0.7F, 0.7F);
/* 334 */           getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), d, e, f, 0.0D, 0.0D, 0.0D);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 342 */     if (POSE.equals(data))
/* 343 */       switch (null.field_38170[getPose().ordinal()])
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 3:
/* 351 */           this.roaringAnimationState.start(this.age);
/*     */           break;
/*     */         case 4:
/* 354 */           this.sniffingAnimationState.start(this.age); break;
/*     */         case 1:
/*     */           this.emergingAnimationState.start(this.age); break;
/*     */         case 2:
/* 358 */           this.diggingAnimationState.start(this.age); break; }   super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isImmuneToExplosion(Explosion explosion) {
/* 363 */     return isDiggingOrEmerging();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 368 */     return WardenBrain.create(this, dynamic);
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<WardenEntity> getBrain() {
/* 373 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 378 */     super.sendAiDebugData();
/* 379 */     DebugInfoSender.sendBrainDebugData(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) {
/* 384 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 385 */       callback.accept(this.gameEventHandler, serverWorld); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Contract("null->false")
/*     */   public boolean isValidTarget(@Nullable Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: instanceof net/minecraft/entity/LivingEntity
/*     */     //   4: ifeq -> 98
/*     */     //   7: aload_1
/*     */     //   8: checkcast net/minecraft/entity/LivingEntity
/*     */     //   11: astore_2
/*     */     //   12: aload_0
/*     */     //   13: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   16: aload_1
/*     */     //   17: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   20: if_acmpne -> 98
/*     */     //   23: getstatic net/minecraft/predicate/entity/EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR : Ljava/util/function/Predicate;
/*     */     //   26: aload_1
/*     */     //   27: invokeinterface test : (Ljava/lang/Object;)Z
/*     */     //   32: ifeq -> 98
/*     */     //   35: aload_0
/*     */     //   36: aload_1
/*     */     //   37: invokevirtual isTeammate : (Lnet/minecraft/entity/Entity;)Z
/*     */     //   40: ifne -> 98
/*     */     //   43: aload_2
/*     */     //   44: invokevirtual getType : ()Lnet/minecraft/entity/EntityType;
/*     */     //   47: getstatic net/minecraft/entity/EntityType.ARMOR_STAND : Lnet/minecraft/entity/EntityType;
/*     */     //   50: if_acmpeq -> 98
/*     */     //   53: aload_2
/*     */     //   54: invokevirtual getType : ()Lnet/minecraft/entity/EntityType;
/*     */     //   57: getstatic net/minecraft/entity/EntityType.WARDEN : Lnet/minecraft/entity/EntityType;
/*     */     //   60: if_acmpeq -> 98
/*     */     //   63: aload_2
/*     */     //   64: invokevirtual isInvulnerable : ()Z
/*     */     //   67: ifne -> 98
/*     */     //   70: aload_2
/*     */     //   71: invokevirtual isDead : ()Z
/*     */     //   74: ifne -> 98
/*     */     //   77: aload_0
/*     */     //   78: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   81: invokevirtual getWorldBorder : ()Lnet/minecraft/world/border/WorldBorder;
/*     */     //   84: aload_2
/*     */     //   85: invokevirtual getBoundingBox : ()Lnet/minecraft/util/math/Box;
/*     */     //   88: invokevirtual contains : (Lnet/minecraft/util/math/Box;)Z
/*     */     //   91: ifeq -> 98
/*     */     //   94: iconst_1
/*     */     //   95: goto -> 99
/*     */     //   98: iconst_0
/*     */     //   99: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #399	-> 0
/*     */     //   #391	-> 7
/*     */     //   #392	-> 13
/*     */     //   #393	-> 27
/*     */     //   #394	-> 37
/*     */     //   #395	-> 44
/*     */     //   #396	-> 54
/*     */     //   #397	-> 64
/*     */     //   #398	-> 71
/*     */     //   #399	-> 78
/*     */     //   #391	-> 99
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	100	0	this	Lnet/minecraft/entity/mob/WardenEntity;
/*     */     //   0	100	1	entity	Lnet/minecraft/entity/Entity;
/*     */     //   12	86	2	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void addDarknessToClosePlayers(ServerWorld world, Vec3d pos, @Nullable Entity entity, int range) {
/* 403 */     StatusEffectInstance statusEffectInstance = new StatusEffectInstance(StatusEffects.DARKNESS, 260, 0, false, false);
/* 404 */     StatusEffectUtil.addEffectToPlayersWithinDistance(world, entity, pos, range, statusEffectInstance, 200);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 409 */     super.writeCustomData(view);
/* 410 */     view.put("anger", WardenAngerManager.createCodec(this::isValidTarget), this.angerManager);
/* 411 */     view.put("listener", Vibrations.ListenerData.CODEC, this.vibrationListenerData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 416 */     super.readCustomData(view);
/* 417 */     this
/* 418 */       .angerManager = view.read("anger", WardenAngerManager.createCodec(this::isValidTarget)).orElseGet(() -> new WardenAngerManager(this::isValidTarget, Collections.emptyList()));
/* 419 */     updateAnger();
/* 420 */     this.vibrationListenerData = view.read("listener", Vibrations.ListenerData.CODEC).orElseGet(net.minecraft.world.event.Vibrations.ListenerData::new);
/*     */   }
/*     */   
/*     */   private void playListeningSound() {
/* 424 */     if (!isInPose(EntityPose.ROARING)) {
/* 425 */       playSound(getAngriness().getListeningSound(), 10.0F, getSoundPitch());
/*     */     }
/*     */   }
/*     */   
/*     */   public Angriness getAngriness() {
/* 430 */     return Angriness.getForAnger(getAngerAtTarget());
/*     */   }
/*     */   
/*     */   private int getAngerAtTarget() {
/* 434 */     return this.angerManager.getAngerFor((Entity)getTarget());
/*     */   }
/*     */   
/*     */   public void removeSuspect(Entity entity) {
/* 438 */     this.angerManager.removeSuspect(entity);
/*     */   }
/*     */   
/*     */   public void increaseAngerAt(@Nullable Entity entity) {
/* 442 */     increaseAngerAt(entity, 35, true);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void increaseAngerAt(@Nullable Entity entity, int amount, boolean listening) {
/* 447 */     if (!isAiDisabled() && isValidTarget(entity)) {
/* 448 */       WardenBrain.resetDigCooldown(this);
/* 449 */       boolean bl = !(getTarget() instanceof net.minecraft.entity.player.PlayerEntity);
/* 450 */       int i = this.angerManager.increaseAngerAt(entity, amount);
/* 451 */       if (entity instanceof net.minecraft.entity.player.PlayerEntity && bl && Angriness.getForAnger(i).isAngry()) {
/* 452 */         getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/*     */       }
/*     */       
/* 455 */       if (listening) {
/* 456 */         playListeningSound();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Optional<LivingEntity> getPrimeSuspect() {
/* 462 */     return getAngriness().isAngry() ? this.angerManager.getPrimeSuspect() : Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 468 */     return getTargetInBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 473 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 479 */     getBrain().remember(MemoryModuleType.DIG_COOLDOWN, Unit.INSTANCE, 1200L);
/* 480 */     if (spawnReason == SpawnReason.TRIGGERED) {
/* 481 */       setPose(EntityPose.EMERGING);
/* 482 */       getBrain().remember(MemoryModuleType.IS_EMERGING, Unit.INSTANCE, WardenBrain.EMERGE_DURATION);
/* 483 */       playSound(SoundEvents.ENTITY_WARDEN_AGITATED, 5.0F, 1.0F);
/*     */     } 
/*     */     
/* 486 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 491 */     boolean bl = super.damage(world, source, amount);
/* 492 */     if (!isAiDisabled() && !isDiggingOrEmerging()) {
/* 493 */       Entity entity = source.getAttacker();
/* 494 */       increaseAngerAt(entity, Angriness.ANGRY.getThreshold() + 20, false);
/* 495 */       if (this.brain.getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).isEmpty() && entity instanceof LivingEntity) {
/* 496 */         LivingEntity livingEntity = (LivingEntity)entity; if (source
/* 497 */           .isDirect() || isInRange((Entity)livingEntity, 5.0D)) {
/* 498 */           updateAttackTarget(livingEntity);
/*     */         }
/*     */       } 
/*     */     } 
/* 502 */     return bl;
/*     */   }
/*     */   
/*     */   public void updateAttackTarget(LivingEntity target) {
/* 506 */     getBrain().forget(MemoryModuleType.ROAR_TARGET);
/* 507 */     getBrain().remember(MemoryModuleType.ATTACK_TARGET, target);
/* 508 */     getBrain().forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 509 */     SonicBoomTask.cooldown(this, 200);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 514 */     EntityDimensions entityDimensions = super.getBaseDimensions(pose);
/* 515 */     return isDiggingOrEmerging() ? EntityDimensions.fixed(entityDimensions.width(), 1.0F) : entityDimensions;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 520 */     return (!isDiggingOrEmerging() && super.isPushable());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void pushAway(Entity entity) {
/* 525 */     if (!isAiDisabled() && !getBrain().hasMemoryModule(MemoryModuleType.TOUCH_COOLDOWN)) {
/* 526 */       getBrain().remember(MemoryModuleType.TOUCH_COOLDOWN, Unit.INSTANCE, 20L);
/* 527 */       increaseAngerAt(entity);
/* 528 */       WardenBrain.lookAtDisturbance(this, entity.getBlockPos());
/*     */     } 
/*     */     
/* 531 */     super.pushAway(entity);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public WardenAngerManager getAngerManager() {
/* 536 */     return this.angerManager;
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 541 */     return (EntityNavigation)new MobNavigation(this, this, world)
/*     */       {
/*     */         protected PathNodeNavigator createPathNodeNavigator(int range) {
/* 544 */           this.nodeMaker = (PathNodeMaker)new LandPathNodeMaker();
/* 545 */           return new PathNodeNavigator(this, this.nodeMaker, range)
/*     */             {
/*     */               protected float getDistance(PathNode a, PathNode b) {
/* 548 */                 return a.getHorizontalDistance(b);
/*     */               }
/*     */             };
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.ListenerData getVibrationListenerData() {
/* 557 */     return this.vibrationListenerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.Callback getVibrationCallback() {
/* 562 */     return this.vibrationCallback;
/*     */   }
/*     */   
/*     */   private class VibrationCallback implements Vibrations.Callback { private static final int RANGE = 16;
/*     */     private final PositionSource positionSource = (PositionSource)new EntityPositionSource((Entity)this.field_44600, this.field_44600.getStandingEyeHeight());
/*     */     
/*     */     VibrationCallback(WardenEntity wardenEntity) {}
/*     */     
/*     */     public int getRange() {
/* 571 */       return 16;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/* 576 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public TagKey<GameEvent> getTag() {
/* 581 */       return GameEventTags.WARDEN_CAN_LISTEN;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean triggersAvoidCriterion() {
/* 586 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) {
/* 591 */       if (this.field_44600.isAiDisabled() || this.field_44600
/* 592 */         .isDead() || this.field_44600
/* 593 */         .getBrain().hasMemoryModule(MemoryModuleType.VIBRATION_COOLDOWN) || this.field_44600
/* 594 */         .isDiggingOrEmerging() || 
/* 595 */         !world.getWorldBorder().contains(pos))
/*     */       {
/* 597 */         return false; }  Entity entity = emitter.sourceEntity();
/*     */       if (entity instanceof LivingEntity) {
/*     */         LivingEntity livingEntity = (LivingEntity)entity;
/*     */         if (this.field_44600.isValidTarget((Entity)livingEntity));
/*     */         return false;
/* 602 */       }  } public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable Entity sourceEntity, @Nullable Entity entity, float distance) { if (this.field_44600.isDead())
/* 603 */         return;  WardenEntity.method_51302(this.field_44600).remember(MemoryModuleType.VIBRATION_COOLDOWN, Unit.INSTANCE, 40L);
/* 604 */       world.sendEntityStatus((Entity)this.field_44600, (byte)61);
/* 605 */       this.field_44600.playSound(SoundEvents.ENTITY_WARDEN_TENDRIL_CLICKS, 5.0F, this.field_44600.getSoundPitch());
/* 606 */       BlockPos blockPos = pos;
/* 607 */       if (entity != null) {
/* 608 */         if (this.field_44600.isInRange(entity, 30.0D)) {
/* 609 */           if (this.field_44600.getBrain().hasMemoryModule(MemoryModuleType.RECENT_PROJECTILE)) {
/* 610 */             if (this.field_44600.isValidTarget(entity)) {
/* 611 */               blockPos = entity.getBlockPos();
/*     */             }
/*     */             
/* 614 */             this.field_44600.increaseAngerAt(entity);
/*     */           } else {
/* 616 */             this.field_44600.increaseAngerAt(entity, 10, true);
/*     */           } 
/*     */         }
/*     */         
/* 620 */         this.field_44600.getBrain().remember(MemoryModuleType.RECENT_PROJECTILE, Unit.INSTANCE, 100L);
/*     */       } else {
/* 622 */         this.field_44600.increaseAngerAt(sourceEntity);
/*     */       } 
/*     */       
/* 625 */       if (!this.field_44600.getAngriness().isAngry()) {
/* 626 */         Optional<LivingEntity> optional = this.field_44600.angerManager.getPrimeSuspect();
/* 627 */         if (entity != null || optional.isEmpty() || optional.get() == sourceEntity)
/* 628 */           WardenBrain.lookAtDisturbance(this.field_44600, blockPos); 
/*     */       }  }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\WardenEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */