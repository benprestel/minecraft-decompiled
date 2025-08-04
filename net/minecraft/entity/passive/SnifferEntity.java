/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockRenderType;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ public class SnifferEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   private static final int field_42656 = 1700;
/*     */   private static final int field_42657 = 6000;
/*     */   private static final int field_42658 = 30;
/*     */   private static final int field_42659 = 120;
/*     */   private static final int field_42661 = 48000;
/*     */   private static final float field_44785 = 0.4F;
/*     */   private static final EntityDimensions DIMENSIONS = EntityDimensions.changing(EntityType.SNIFFER.getWidth(), EntityType.SNIFFER.getHeight() - 0.4F).withEyeHeight(0.81F);
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSnifferAttributes() {
/*  80 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.10000000149011612D).add(EntityAttributes.MAX_HEALTH, 14.0D);
/*     */   }
/*     */   private static final TrackedData<State> STATE = DataTracker.registerData(SnifferEntity.class, TrackedDataHandlerRegistry.SNIFFER_STATE); private static final TrackedData<Integer> FINISH_DIG_TIME = DataTracker.registerData(SnifferEntity.class, TrackedDataHandlerRegistry.INTEGER); public final AnimationState feelingHappyAnimationState; public final AnimationState scentingAnimationState; public final AnimationState sniffingAnimationState; public final AnimationState diggingAnimationState; public final AnimationState risingAnimationState;
/*     */   public SnifferEntity(EntityType<? extends AnimalEntity> entityType, World world) {
/*  84 */     super(entityType, world); this.feelingHappyAnimationState = new AnimationState(); this.scentingAnimationState = new AnimationState(); this.sniffingAnimationState = new AnimationState(); this.diggingAnimationState = new AnimationState(); this.risingAnimationState = new AnimationState();
/*  85 */     getNavigation().setCanSwim(true);
/*  86 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*  87 */     setPathfindingPenalty(PathNodeType.DANGER_POWDER_SNOW, -1.0F);
/*  88 */     setPathfindingPenalty(PathNodeType.DAMAGE_CAUTIOUS, -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  93 */     super.initDataTracker(builder);
/*  94 */     builder.add(STATE, State.IDLING);
/*  95 */     builder.add(FINISH_DIG_TIME, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStartPathfinding() {
/* 100 */     super.onStartPathfinding();
/* 101 */     if (isOnFire() || isTouchingWater()) {
/* 102 */       setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onFinishPathfinding() {
/* 108 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 113 */     return (getState() == State.DIGGING) ? DIMENSIONS.scaled(getScaleFactor()) : super.getBaseDimensions(pose);
/*     */   }
/*     */   
/*     */   public boolean isSearching() {
/* 117 */     return (getState() == State.SEARCHING);
/*     */   }
/*     */   
/*     */   public boolean isTempted() {
/* 121 */     return ((Boolean)this.brain.getOptionalRegisteredMemory(MemoryModuleType.IS_TEMPTED).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean canTryToDig() {
/* 125 */     return (!isTempted() && !isPanicking() && !isTouchingWater() && !isInLove() && isOnGround() && !hasVehicle() && !isLeashed());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDiggingOrSearching() {
/* 135 */     return (getState() == State.DIGGING || getState() == State.SEARCHING);
/*     */   }
/*     */   
/*     */   private BlockPos getDigPos() {
/* 139 */     Vec3d vec3d = getDigLocation();
/* 140 */     return BlockPos.ofFloored(vec3d.getX(), getY() + 0.20000000298023224D, vec3d.getZ());
/*     */   }
/*     */   
/*     */   private Vec3d getDigLocation() {
/* 144 */     return getPos().add(getRotationVecClient().multiply(2.25D));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseQuadLeashAttachmentPoint() {
/* 149 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d[] getQuadLeashOffsets() {
/* 154 */     return Leashable.createQuadLeashOffsets((Entity)this, -0.01D, 0.63D, 0.38D, 1.15D);
/*     */   }
/*     */   
/*     */   private State getState() {
/* 158 */     return (State)this.dataTracker.get(STATE);
/*     */   }
/*     */   
/*     */   private SnifferEntity setState(State state) {
/* 162 */     this.dataTracker.set(STATE, state);
/* 163 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 168 */     if (STATE.equals(data)) {
/* 169 */       State state = getState();
/* 170 */       stopAnimations();
/* 171 */       switch (state.ordinal()) {
/*     */ 
/*     */ 
/*     */         
/*     */         case 2:
/* 176 */           this.scentingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */         case 3:
/* 179 */           this.sniffingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */ 
/*     */         
/*     */         case 5:
/* 184 */           this.diggingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */         case 6:
/* 187 */           this.risingAnimationState.startIfNotRunning(this.age); break;
/*     */         case 1:
/*     */           this.feelingHappyAnimationState.startIfNotRunning(this.age); break;
/* 190 */       }  calculateDimensions();
/*     */     } 
/*     */     
/* 193 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   private void stopAnimations() {
/* 197 */     this.diggingAnimationState.stop();
/* 198 */     this.sniffingAnimationState.stop();
/* 199 */     this.risingAnimationState.stop();
/* 200 */     this.feelingHappyAnimationState.stop();
/* 201 */     this.scentingAnimationState.stop();
/*     */   }
/*     */   
/*     */   public SnifferEntity startState(State state) {
/* 205 */     switch (state.ordinal()) {
/*     */       case 0:
/* 207 */         setState(State.IDLING);
/*     */         break;
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 214 */         setState(State.SCENTING).playScentingSound();
/*     */         break;
/*     */       case 3:
/* 217 */         playSound(SoundEvents.ENTITY_SNIFFER_SNIFFING, 1.0F, 1.0F);
/* 218 */         setState(State.SNIFFING);
/*     */         break;
/*     */       case 4:
/* 221 */         setState(State.SEARCHING);
/*     */         break;
/*     */       case 5:
/* 224 */         setState(State.DIGGING).setDigging();
/*     */         break;
/*     */       case 6:
/* 227 */         playSound(SoundEvents.ENTITY_SNIFFER_DIGGING_STOP, 1.0F, 1.0F);
/* 228 */         setState(State.RISING); break;
/*     */       case 1:
/*     */         playSound(SoundEvents.ENTITY_SNIFFER_HAPPY, 1.0F, 1.0F); setState(State.FEELING_HAPPY); break;
/* 231 */     }  return this;
/*     */   }
/*     */   
/*     */   private SnifferEntity playScentingSound() {
/* 235 */     playSound(SoundEvents.ENTITY_SNIFFER_SCENTING, 1.0F, isBaby() ? 1.3F : 1.0F);
/* 236 */     return this;
/*     */   }
/*     */   
/*     */   private SnifferEntity setDigging() {
/* 240 */     this.dataTracker.set(FINISH_DIG_TIME, Integer.valueOf(this.age + 120));
/* 241 */     getWorld().sendEntityStatus((Entity)this, (byte)63);
/* 242 */     return this;
/*     */   }
/*     */   
/*     */   public SnifferEntity finishDigging(boolean explored) {
/* 246 */     if (explored) {
/* 247 */       addExploredPosition(getSteppingPos());
/*     */     }
/*     */     
/* 250 */     return this;
/*     */   }
/*     */   
/*     */   Optional<BlockPos> findSniffingTargetPos() {
/* 254 */     return IntStream.range(0, 5)
/* 255 */       .mapToObj(i -> FuzzyTargeting.find(this, 10 + 2 * i, 3))
/* 256 */       .filter(Objects::nonNull)
/* 257 */       .map(BlockPos::ofFloored)
/* 258 */       .filter(pos -> getWorld().getWorldBorder().contains(pos))
/* 259 */       .map(BlockPos::down)
/* 260 */       .filter(this::isDiggable)
/* 261 */       .findFirst();
/*     */   }
/*     */   
/*     */   boolean canDig() {
/* 265 */     return (!isPanicking() && !isTempted() && !isBaby() && !isTouchingWater() && isOnGround() && !hasVehicle() && isDiggable(getDigPos().down()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isDiggable(BlockPos pos) {
/* 275 */     return (getWorld().getBlockState(pos).isIn(BlockTags.SNIFFER_DIGGABLE_BLOCK) && 
/* 276 */       getExploredPositions().noneMatch(globalPos -> GlobalPos.create(getWorld().getRegistryKey(), blockPos).equals(globalPos)) && (
/* 277 */       (Boolean)Optional.<Path>ofNullable(getNavigation().findPathTo(pos, 1)).map(Path::reachesTarget).orElse(Boolean.valueOf(false))).booleanValue());
/*     */   }
/*     */   
/*     */   private void dropSeeds() {
/* 281 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (((Integer)this.dataTracker.get(FINISH_DIG_TIME)).intValue() == this.age) {
/* 282 */         BlockPos blockPos = getDigPos();
/* 283 */         forEachGiftedItem(serverWorld, LootTables.SNIFFER_DIGGING_GAMEPLAY, (serverWorld, itemStack) -> {
/*     */               ItemEntity itemEntity = new ItemEntity(getWorld(), blockPos.getX(), blockPos.getY(), blockPos.getZ(), itemStack);
/*     */               itemEntity.setToDefaultPickupDelay();
/*     */               serverWorld.spawnEntity((Entity)itemEntity);
/*     */             });
/* 288 */         playSound(SoundEvents.ENTITY_SNIFFER_DROP_SEED, 1.0F, 1.0F);
/*     */         return;
/*     */       }  }
/*     */   
/*     */   } private SnifferEntity spawnDiggingParticles(AnimationState diggingAnimationState) {
/* 293 */     boolean bl = (diggingAnimationState.getTimeInMilliseconds(this.age) > 1700L && diggingAnimationState.getTimeInMilliseconds(this.age) < 6000L);
/* 294 */     if (bl) {
/* 295 */       BlockPos blockPos = getDigPos();
/* 296 */       BlockState blockState = getWorld().getBlockState(blockPos.down());
/* 297 */       if (blockState.getRenderType() != BlockRenderType.INVISIBLE) {
/* 298 */         for (int i = 0; i < 30; i++) {
/* 299 */           Vec3d vec3d = Vec3d.ofCenter((Vec3i)blockPos).add(0.0D, -0.6499999761581421D, 0.0D);
/* 300 */           getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), vec3d.x, vec3d.y, vec3d.z, 0.0D, 0.0D, 0.0D);
/*     */         } 
/*     */         
/* 303 */         if (this.age % 10 == 0) {
/* 304 */           getWorld().playSoundClient(getX(), getY(), getZ(), blockState.getSoundGroup().getHitSound(), getSoundCategory(), 0.5F, 0.5F, false);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 310 */     if (this.age % 10 == 0) {
/* 311 */       getWorld().emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION, getDigPos(), GameEvent.Emitter.of((Entity)this));
/*     */     }
/*     */     
/* 314 */     return this;
/*     */   }
/*     */   
/*     */   private SnifferEntity addExploredPosition(BlockPos pos) {
/* 318 */     List<GlobalPos> list = (List<GlobalPos>)getExploredPositions().limit(20L).collect(Collectors.toList());
/* 319 */     list.add(0, GlobalPos.create(getWorld().getRegistryKey(), pos));
/* 320 */     getBrain().remember(MemoryModuleType.SNIFFER_EXPLORED_POSITIONS, list);
/* 321 */     return this;
/*     */   }
/*     */   
/*     */   private Stream<GlobalPos> getExploredPositions() {
/* 325 */     return getBrain().getOptionalRegisteredMemory(MemoryModuleType.SNIFFER_EXPLORED_POSITIONS).stream().flatMap(Collection::stream);
/*     */   }
/*     */ 
/*     */   
/*     */   public void jump() {
/* 330 */     super.jump();
/* 331 */     double d = this.moveControl.getSpeed();
/* 332 */     if (d > 0.0D) {
/* 333 */       double e = getVelocity().horizontalLengthSquared();
/* 334 */       if (e < 0.01D) {
/* 335 */         updateVelocity(0.1F, new Vec3d(0.0D, 0.0D, 1.0D));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void breed(ServerWorld world, AnimalEntity other) {
/* 342 */     ItemStack itemStack = new ItemStack((ItemConvertible)Items.SNIFFER_EGG);
/* 343 */     ItemEntity itemEntity = new ItemEntity((World)world, getPos().getX(), getPos().getY(), getPos().getZ(), itemStack);
/* 344 */     itemEntity.setToDefaultPickupDelay();
/* 345 */     breed(world, other, (PassiveEntity)null);
/* 346 */     playSound(SoundEvents.BLOCK_SNIFFER_EGG_PLOP, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 0.5F);
/* 347 */     world.spawnEntity((Entity)itemEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 352 */     startState(State.IDLING);
/* 353 */     super.onDeath(damageSource);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 358 */     switch (getState().ordinal()) {
/*     */ 
/*     */ 
/*     */       
/*     */       case 5:
/* 363 */         spawnDiggingParticles(this.diggingAnimationState).dropSeeds(); break;
/*     */       case 4:
/*     */         playSearchingSound(); break;
/* 366 */     }  super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 371 */     ItemStack itemStack = player.getStackInHand(hand);
/* 372 */     boolean bl = isBreedingItem(itemStack);
/* 373 */     ActionResult actionResult = super.interactMob(player, hand);
/* 374 */     if (actionResult.isAccepted() && bl) {
/* 375 */       playEatSound();
/*     */     }
/*     */     
/* 378 */     return actionResult;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playEatSound() {
/* 383 */     getWorld().playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_SNIFFER_EAT, SoundCategory.NEUTRAL, 1.0F, MathHelper.nextBetween((getWorld()).random, 0.8F, 1.2F));
/*     */   }
/*     */ 
/*     */   
/*     */   private void playSearchingSound() {
/* 388 */     if (getWorld().isClient() && this.age % 20 == 0) {
/* 389 */       getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_SNIFFER_SEARCHING, getSoundCategory(), 1.0F, 1.0F, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 395 */     playSound(SoundEvents.ENTITY_SNIFFER_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 400 */     return Set.<State>of(State.DIGGING, State.SEARCHING).contains(getState()) ? null : SoundEvents.ENTITY_SNIFFER_IDLE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 405 */     return SoundEvents.ENTITY_SNIFFER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 410 */     return SoundEvents.ENTITY_SNIFFER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 415 */     return 50;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {
/* 420 */     setBreedingAge(baby ? -48000 : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 425 */     return (PassiveEntity)EntityType.SNIFFER.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/* 430 */     if (other instanceof SnifferEntity) { SnifferEntity snifferEntity = (SnifferEntity)other;
/*     */ 
/*     */       
/* 433 */       Set<State> set = Set.of(State.IDLING, State.SCENTING, State.FEELING_HAPPY);
/* 434 */       return (set.contains(getState()) && set.contains(snifferEntity.getState()) && super.canBreedWith(other)); }
/*     */     
/*     */     return false;
/*     */   }
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 440 */     return stack.isIn(ItemTags.SNIFFER_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 445 */     return SnifferBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<SnifferEntity> getBrain() {
/* 450 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<SnifferEntity> createBrainProfile() {
/* 455 */     return Brain.createProfile(SnifferBrain.MEMORY_MODULES, SnifferBrain.SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 460 */     Profiler profiler = Profilers.get();
/* 461 */     profiler.push("snifferBrain");
/* 462 */     getBrain().tick(world, (LivingEntity)this);
/* 463 */     profiler.swap("snifferActivityUpdate");
/* 464 */     SnifferBrain.updateActivities(this);
/* 465 */     profiler.pop();
/* 466 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 471 */     super.sendAiDebugData();
/* 472 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public enum State
/*     */   {
/*     */     IDLING(0),
/*     */     FEELING_HAPPY(1),
/*     */     SCENTING(2),
/*     */     SNIFFING(3),
/*     */     SEARCHING(4),
/*     */     DIGGING(5),
/*     */     RISING(6);
/*     */     
/*     */     public static final IntFunction<State> INDEX_TO_VALUE = ValueLists.createIndexToValueFunction(State::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     public static final PacketCodec<ByteBuf, State> PACKET_CODEC = PacketCodecs.indexed(INDEX_TO_VALUE, State::getIndex);
/*     */     private final int index;
/*     */     
/*     */     State(int index) {
/* 491 */       this.index = index;
/*     */     }
/*     */     
/*     */     public int getIndex() {
/* 495 */       return this.index;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SnifferEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */