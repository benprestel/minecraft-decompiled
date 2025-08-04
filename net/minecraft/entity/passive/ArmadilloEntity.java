/*     */ package net.minecraft.entity.passive;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ArmadilloEntity extends AnimalEntity {
/*     */   public static final float field_47778 = 0.6F;
/*     */   public static final float field_48332 = 32.5F;
/*     */   public static final int field_47779 = 80;
/*     */   private static final double field_48333 = 7.0D;
/*     */   private static final double field_48334 = 2.0D;
/*     */   private static final TrackedData<State> STATE = DataTracker.registerData(ArmadilloEntity.class, TrackedDataHandlerRegistry.ARMADILLO_STATE);
/*     */   private long currentStateTicks;
/*     */   public final AnimationState unrollingAnimationState;
/*     */   public final AnimationState rollingAnimationState;
/*     */   public final AnimationState scaredAnimationState;
/*     */   private int nextScuteShedCooldown;
/*     */   private boolean peeking;
/*     */   
/*     */   public ArmadilloEntity(EntityType<? extends AnimalEntity> entityType, World world) {
/*  67 */     super(entityType, world); this.currentStateTicks = 0L; this.unrollingAnimationState = new AnimationState(); this.rollingAnimationState = new AnimationState(); this.scaredAnimationState = new AnimationState(); this.peeking = false;
/*  68 */     getNavigation().setCanSwim(true);
/*  69 */     this.nextScuteShedCooldown = getNextScuteShedCooldown();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/*  75 */     return (PassiveEntity)EntityType.ARMADILLO.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createArmadilloAttributes() {
/*  79 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MAX_HEALTH, 12.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.14D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  84 */     super.initDataTracker(builder);
/*  85 */     builder.add(STATE, State.IDLE);
/*     */   }
/*     */   
/*     */   public boolean isNotIdle() {
/*  89 */     return (this.dataTracker.get(STATE) != State.IDLE);
/*     */   }
/*     */   
/*     */   public boolean isRolledUp() {
/*  93 */     return getState().isRolledUp(this.currentStateTicks);
/*     */   }
/*     */   
/*     */   public boolean shouldSwitchToScaredState() {
/*  97 */     return (getState() == State.ROLLING && this.currentStateTicks > State.ROLLING.getLengthInTicks());
/*     */   }
/*     */   
/*     */   public State getState() {
/* 101 */     return (State)this.dataTracker.get(STATE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 106 */     super.sendAiDebugData();
/* 107 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */   
/*     */   public void setState(State state) {
/* 111 */     this.dataTracker.set(STATE, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 116 */     if (STATE.equals(data)) {
/* 117 */       this.currentStateTicks = 0L;
/*     */     }
/*     */     
/* 120 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<ArmadilloEntity> createBrainProfile() {
/* 125 */     return ArmadilloBrain.createBrainProfile();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 130 */     return ArmadilloBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 135 */     Profiler profiler = Profilers.get();
/* 136 */     profiler.push("armadilloBrain");
/* 137 */     this.brain.tick(world, (LivingEntity)this);
/* 138 */     profiler.pop();
/* 139 */     profiler.push("armadilloActivityUpdate");
/* 140 */     ArmadilloBrain.updateActivities(this);
/* 141 */     profiler.pop();
/* 142 */     if (isAlive() && !isBaby() && --this.nextScuteShedCooldown <= 0) {
/* 143 */       if (forEachGiftedItem(world, LootTables.ARMADILLO_SHED_GAMEPLAY, this::dropStack)) {
/* 144 */         playSound(SoundEvents.ENTITY_ARMADILLO_SCUTE_DROP, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/* 145 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE);
/*     */       } 
/*     */       
/* 148 */       this.nextScuteShedCooldown = getNextScuteShedCooldown();
/*     */     } 
/*     */     
/* 151 */     super.mobTick(world);
/*     */   }
/*     */   
/*     */   private int getNextScuteShedCooldown() {
/* 155 */     return this.random.nextInt(20 * TimeHelper.MINUTE_IN_SECONDS * 5) + 20 * TimeHelper.MINUTE_IN_SECONDS * 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 160 */     super.tick();
/* 161 */     if (getWorld().isClient()) {
/* 162 */       updateAnimationStates();
/*     */     }
/*     */     
/* 165 */     if (isNotIdle()) {
/* 166 */       clampHeadYaw();
/*     */     }
/*     */     
/* 169 */     this.currentStateTicks++;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleFactor() {
/* 174 */     return isBaby() ? 0.6F : 1.0F;
/*     */   }
/*     */   
/*     */   private void updateAnimationStates() {
/* 178 */     switch (getState().ordinal()) {
/*     */       case 0:
/* 180 */         this.unrollingAnimationState.stop();
/* 181 */         this.rollingAnimationState.stop();
/* 182 */         this.scaredAnimationState.stop();
/*     */         break;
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
/*     */       case 3:
/* 205 */         this.unrollingAnimationState.startIfNotRunning(this.age);
/* 206 */         this.rollingAnimationState.stop();
/* 207 */         this.scaredAnimationState.stop(); break;
/*     */       case 1:
/*     */         this.unrollingAnimationState.stop(); this.rollingAnimationState.startIfNotRunning(this.age); this.scaredAnimationState.stop(); break;
/*     */       case 2:
/*     */         this.unrollingAnimationState.stop(); this.rollingAnimationState.stop(); if (this.peeking) { this.scaredAnimationState.stop(); this.peeking = false; }  if (this.currentStateTicks == 0L) { this.scaredAnimationState.start(this.age); this.scaredAnimationState.skip(State.SCARED.getLengthInTicks(), 1.0F); break; }
/*     */          this.scaredAnimationState.startIfNotRunning(this.age); break;
/* 213 */     }  } public void handleStatus(byte status) { if (status == 64 && (getWorld()).isClient) {
/* 214 */       this.peeking = true;
/* 215 */       getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_ARMADILLO_PEEK, getSoundCategory(), 1.0F, 1.0F, false);
/*     */     } else {
/* 217 */       super.handleStatus(status);
/*     */     }  }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 223 */     return stack.isIn(ItemTags.ARMADILLO_FOOD);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<ArmadilloEntity> entityType, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 227 */     return (world.getBlockState(pos.down()).isIn(BlockTags.ARMADILLO_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */   
/*     */   public boolean isEntityThreatening(LivingEntity entity) {
/* 231 */     if (!getBoundingBox().expand(7.0D, 2.0D, 7.0D).intersects(entity.getBoundingBox()))
/* 232 */       return false; 
/* 233 */     if (entity.getType().isIn(EntityTypeTags.UNDEAD))
/* 234 */       return true; 
/* 235 */     if (getAttacker() == entity)
/* 236 */       return true; 
/* 237 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 238 */       return playerEntity.isSpectator() ? false : ((playerEntity.isSprinting() || playerEntity.hasVehicle())); }
/*     */     
/* 240 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 246 */     super.writeCustomData(view);
/* 247 */     view.put("state", State.CODEC, getState());
/* 248 */     view.putInt("scute_time", this.nextScuteShedCooldown);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 253 */     super.readCustomData(view);
/* 254 */     setState(view.read("state", State.CODEC).orElse(State.IDLE));
/* 255 */     view.getOptionalInt("scute_time").ifPresent(scuteTime -> this.nextScuteShedCooldown = scuteTime.intValue());
/*     */   }
/*     */   
/*     */   public void startRolling() {
/* 259 */     if (isNotIdle())
/* 260 */       return;  stopMovement();
/* 261 */     resetLoveTicks();
/* 262 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 263 */     playSound(SoundEvents.ENTITY_ARMADILLO_ROLL);
/* 264 */     setState(State.ROLLING);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unroll() {
/* 269 */     if (!isNotIdle())
/* 270 */       return;  emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 271 */     playSound(SoundEvents.ENTITY_ARMADILLO_UNROLL_FINISH);
/* 272 */     setState(State.IDLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 278 */     if (isNotIdle()) {
/* 279 */       amount = (amount - 1.0F) / 2.0F;
/*     */     }
/*     */     
/* 282 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/* 287 */     super.applyDamage(world, source, amount);
/* 288 */     if (isAiDisabled() || isDead())
/* 289 */       return;  if (source.getAttacker() instanceof LivingEntity) {
/* 290 */       getBrain().remember(MemoryModuleType.DANGER_DETECTED_RECENTLY, Boolean.valueOf(true), 80L);
/* 291 */       if (canRollUp()) {
/* 292 */         startRolling();
/*     */       }
/* 294 */     } else if (source.isIn(DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES)) {
/* 295 */       unroll();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 302 */     ItemStack itemStack = player.getStackInHand(hand);
/* 303 */     if (itemStack.isOf(Items.BRUSH) && brushScute()) {
/* 304 */       itemStack.damage(16, (LivingEntity)player, getSlotForHand(hand));
/* 305 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 307 */     return (ActionResult)(isNotIdle() ? ActionResult.FAIL : super.interactMob(player, hand));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean brushScute() {
/* 312 */     if (isBaby()) {
/* 313 */       return false;
/*     */     }
/* 315 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 316 */       dropStack(serverWorld, new ItemStack((ItemConvertible)Items.ARMADILLO_SCUTE));
/* 317 */       emitGameEvent((RegistryEntry)GameEvent.ENTITY_INTERACT);
/* 318 */       playSoundIfNotSilent(SoundEvents.ENTITY_ARMADILLO_BRUSH); }
/*     */ 
/*     */     
/* 321 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canRollUp() {
/* 326 */     return (!isPanicking() && !isInFluid() && !isLeashed() && !hasVehicle() && !hasPassengers());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canEat() {
/* 331 */     return (super.canEat() && !isNotIdle());
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 336 */     return isNotIdle() ? null : SoundEvents.ENTITY_ARMADILLO_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playEatSound() {
/* 341 */     playSound(SoundEvents.ENTITY_ARMADILLO_EAT);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 346 */     return SoundEvents.ENTITY_ARMADILLO_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 351 */     return isNotIdle() ? SoundEvents.ENTITY_ARMADILLO_HURT_REDUCED : SoundEvents.ENTITY_ARMADILLO_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 356 */     playSound(SoundEvents.ENTITY_ARMADILLO_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 361 */     return isNotIdle() ? 0 : 32;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/* 366 */     return new BodyControl(this, (MobEntity)this)
/*     */       {
/*     */         public void tick() {
/* 369 */           if (!this.field_47788.isNotIdle())
/* 370 */             super.tick(); 
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public enum State
/*     */     implements StringIdentifiable
/*     */   {
/*     */     IDLE("idle", false, 0, 0) {
/*     */       public boolean isRolledUp(long currentStateTicks) {
/* 380 */         return false;
/*     */       }
/*     */     },
/*     */     ROLLING("rolling", true, 10, 1)
/*     */     {
/*     */       public boolean isRolledUp(long currentStateTicks) {
/* 386 */         return (currentStateTicks > 5L);
/*     */       }
/*     */     },
/*     */     SCARED("scared", true, 50, 2)
/*     */     {
/*     */       public boolean isRolledUp(long currentStateTicks) {
/* 392 */         return true;
/*     */       }
/*     */     },
/*     */     UNROLLING("unrolling", true, 30, 3)
/*     */     {
/*     */       public boolean isRolledUp(long currentStateTicks) {
/* 398 */         return (currentStateTicks < 26L);
/*     */       }
/*     */     };
/*     */ 
/*     */     
/*     */     static final Codec<State> CODEC = (Codec<State>)StringIdentifiable.createCodec(State::values);
/*     */     
/*     */     private static final IntFunction<State> INDEX_TO_VALUE = ValueLists.createIndexToValueFunction(State::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     public static final PacketCodec<ByteBuf, State> PACKET_CODEC = PacketCodecs.indexed(INDEX_TO_VALUE, State::getIndex);
/*     */     private final String name;
/*     */     private final boolean runRollUpTask;
/*     */     private final int lengthInTicks;
/*     */     private final int index;
/*     */     
/*     */     State(String name, boolean runRollUpTask, int lengthInTicks, int index) {
/* 413 */       this.name = name;
/* 414 */       this.runRollUpTask = runRollUpTask;
/* 415 */       this.lengthInTicks = lengthInTicks;
/* 416 */       this.index = index;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 421 */       return this.name;
/*     */     }
/*     */     
/*     */     private int getIndex() {
/* 425 */       return this.index;
/*     */     }
/*     */     
/*     */     public abstract boolean isRolledUp(long param1Long);
/*     */     
/*     */     public boolean shouldRunRollUpTask() {
/* 431 */       return this.runRollUpTask;
/*     */     }
/*     */     
/*     */     public int getLengthInTicks() {
/* 435 */       return this.lengthInTicks;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public boolean isRolledUp(long currentStateTicks) {
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public boolean isRolledUp(long currentStateTicks) {
/*     */       return (currentStateTicks > 5L);
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public boolean isRolledUp(long currentStateTicks) {
/*     */       return true;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public boolean isRolledUp(long currentStateTicks) {
/*     */       return (currentStateTicks < 26L);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ArmadilloEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */