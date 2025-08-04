/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.thrown.PotionEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EndermanEntity extends HostileEntity implements Angerable {
/*     */   private static final Identifier ATTACKING_SPEED_MODIFIER_ID = Identifier.ofVanilla("attacking");
/*     */   private static final EntityAttributeModifier ATTACKING_SPEED_BOOST = new EntityAttributeModifier(ATTACKING_SPEED_MODIFIER_ID, 0.15000000596046448D, EntityAttributeModifier.Operation.ADD_VALUE);
/*     */   private static final int field_30462 = 400;
/*     */   private static final int field_30461 = 600;
/*     */   private static final TrackedData<Optional<BlockState>> CARRIED_BLOCK = DataTracker.registerData(EndermanEntity.class, TrackedDataHandlerRegistry.OPTIONAL_BLOCK_STATE);
/*     */   private static final TrackedData<Boolean> ANGRY = DataTracker.registerData(EndermanEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> PROVOKED = DataTracker.registerData(EndermanEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private int lastAngrySoundAge;
/*     */   private int ageWhenTargetSet;
/*     */   private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
/*     */   private int angerTime;
/*     */   @Nullable
/*     */   private UUID angryAt;
/*     */   
/*     */   public EndermanEntity(EntityType<? extends EndermanEntity> entityType, World world) {
/*  87 */     super((EntityType)entityType, world); this.lastAngrySoundAge = Integer.MIN_VALUE;
/*  88 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  93 */     this.goalSelector.add(0, (Goal)new SwimGoal(this));
/*  94 */     this.goalSelector.add(1, new ChasePlayerGoal(this));
/*  95 */     this.goalSelector.add(2, (Goal)new MeleeAttackGoal(this, 1.0D, false));
/*  96 */     this.goalSelector.add(7, (Goal)new WanderAroundFarGoal(this, 1.0D, 0.0F));
/*  97 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  98 */     this.goalSelector.add(8, (Goal)new LookAroundGoal(this));
/*  99 */     this.goalSelector.add(10, new PlaceBlockGoal(this));
/* 100 */     this.goalSelector.add(11, new PickUpBlockGoal(this));
/* 101 */     this.targetSelector.add(1, (Goal)new TeleportTowardsPlayerGoal(this, this::shouldAngerAt));
/* 102 */     this.targetSelector.add(2, (Goal)new RevengeGoal(this, new Class[0]));
/* 103 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, EndermiteEntity.class, true, false));
/* 104 */     this.targetSelector.add(4, (Goal)new UniversalAngerGoal(this, false));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createEndermanAttributes() {
/* 108 */     return HostileEntity.createHostileAttributes()
/* 109 */       .add(EntityAttributes.MAX_HEALTH, 40.0D)
/* 110 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 111 */       .add(EntityAttributes.ATTACK_DAMAGE, 7.0D)
/* 112 */       .add(EntityAttributes.FOLLOW_RANGE, 64.0D)
/* 113 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTarget(@Nullable LivingEntity target) {
/* 118 */     super.setTarget(target);
/* 119 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 120 */     if (target == null) {
/* 121 */       this.ageWhenTargetSet = 0;
/* 122 */       this.dataTracker.set(ANGRY, Boolean.valueOf(false));
/* 123 */       this.dataTracker.set(PROVOKED, Boolean.valueOf(false));
/* 124 */       entityAttributeInstance.removeModifier(ATTACKING_SPEED_MODIFIER_ID);
/*     */     } else {
/* 126 */       this.ageWhenTargetSet = this.age;
/* 127 */       this.dataTracker.set(ANGRY, Boolean.valueOf(true));
/* 128 */       if (!entityAttributeInstance.hasModifier(ATTACKING_SPEED_MODIFIER_ID)) {
/* 129 */         entityAttributeInstance.addTemporaryModifier(ATTACKING_SPEED_BOOST);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 136 */     super.initDataTracker(builder);
/* 137 */     builder.add(CARRIED_BLOCK, Optional.empty());
/* 138 */     builder.add(ANGRY, Boolean.valueOf(false));
/* 139 */     builder.add(PROVOKED, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void chooseRandomAngerTime() {
/* 144 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngerTime(int angerTime) {
/* 149 */     this.angerTime = angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAngerTime() {
/* 154 */     return this.angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngryAt(@Nullable UUID angryAt) {
/* 159 */     this.angryAt = angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getAngryAt() {
/* 165 */     return this.angryAt;
/*     */   }
/*     */   
/*     */   public void playAngrySound() {
/* 169 */     if (this.age >= this.lastAngrySoundAge + 400) {
/* 170 */       this.lastAngrySoundAge = this.age;
/* 171 */       if (!isSilent()) {
/* 172 */         getWorld().playSoundClient(getX(), getEyeY(), getZ(), SoundEvents.ENTITY_ENDERMAN_STARE, getSoundCategory(), 2.5F, 1.0F, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 179 */     if (ANGRY.equals(data) && isProvoked() && (getWorld()).isClient) {
/* 180 */       playAngrySound();
/*     */     }
/*     */     
/* 183 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 188 */     super.writeCustomData(view);
/* 189 */     BlockState blockState = getCarriedBlock();
/* 190 */     if (blockState != null) {
/* 191 */       view.put("carriedBlockState", BlockState.CODEC, blockState);
/*     */     }
/*     */     
/* 194 */     writeAngerToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 199 */     super.readCustomData(view);
/* 200 */     setCarriedBlock(view.read("carriedBlockState", BlockState.CODEC).filter(blockState -> !blockState.isAir()).orElse(null));
/* 201 */     readAngerFromData(getWorld(), view);
/*     */   }
/*     */   
/*     */   boolean isPlayerStaring(PlayerEntity player) {
/* 205 */     if (!LivingEntity.NOT_WEARING_GAZE_DISGUISE_PREDICATE.test(player))
/* 206 */       return false; 
/* 207 */     return isEntityLookingAtMe((LivingEntity)player, 0.025D, true, false, new double[] { getEyeY() });
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 212 */     if ((getWorld()).isClient) {
/* 213 */       for (int i = 0; i < 2; i++) {
/* 214 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.PORTAL, getParticleX(0.5D), getRandomBodyY() - 0.25D, getParticleZ(0.5D), (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
/*     */       }
/*     */     }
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
/* 227 */     this.jumping = false;
/* 228 */     if (!(getWorld()).isClient) {
/* 229 */       tickAngerLogic((ServerWorld)getWorld(), true);
/*     */     }
/*     */     
/* 232 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hurtByWater() {
/* 237 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 242 */     if (world.isDay() && this.age >= this.ageWhenTargetSet + 600) {
/* 243 */       float f = getBrightnessAtEyes();
/* 244 */       if (f > 0.5F && world.isSkyVisible(getBlockPos()) && this.random.nextFloat() * 30.0F < (f - 0.4F) * 2.0F) {
/* 245 */         setTarget((LivingEntity)null);
/* 246 */         teleportRandomly();
/*     */       } 
/*     */     } 
/*     */     
/* 250 */     super.mobTick(world);
/*     */   }
/*     */   
/*     */   protected boolean teleportRandomly() {
/* 254 */     if (getWorld().isClient() || !isAlive())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 260 */       return false; } 
/*     */     double d = getX() + (this.random.nextDouble() - 0.5D) * 64.0D;
/*     */     double e = getY() + (this.random.nextInt(64) - 32);
/*     */     double f = getZ() + (this.random.nextDouble() - 0.5D) * 64.0D;
/*     */     return teleportTo(d, e, f); } boolean teleportTo(Entity entity) {
/* 265 */     Vec3d vec3d = new Vec3d(getX() - entity.getX(), getBodyY(0.5D) - entity.getEyeY(), getZ() - entity.getZ());
/* 266 */     vec3d = vec3d.normalize();
/* 267 */     double d = 16.0D;
/* 268 */     double e = getX() + (this.random.nextDouble() - 0.5D) * 8.0D - vec3d.x * 16.0D;
/* 269 */     double f = getY() + (this.random.nextInt(16) - 8) - vec3d.y * 16.0D;
/* 270 */     double g = getZ() + (this.random.nextDouble() - 0.5D) * 8.0D - vec3d.z * 16.0D;
/* 271 */     return teleportTo(e, f, g);
/*     */   }
/*     */   
/*     */   private boolean teleportTo(double x, double y, double z) {
/* 275 */     BlockPos.Mutable mutable = new BlockPos.Mutable(x, y, z);
/*     */     
/* 277 */     while (mutable.getY() > getWorld().getBottomY() && !getWorld().getBlockState((BlockPos)mutable).blocksMovement()) {
/* 278 */       mutable.move(Direction.DOWN);
/*     */     }
/*     */     
/* 281 */     BlockState blockState = getWorld().getBlockState((BlockPos)mutable);
/* 282 */     boolean bl = blockState.blocksMovement();
/* 283 */     boolean bl2 = blockState.getFluidState().isIn(FluidTags.WATER);
/* 284 */     if (!bl || bl2)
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
/* 297 */       return false; }  Vec3d vec3d = getPos(); boolean bl3 = teleport(x, y, z, true); if (bl3) {
/*     */       getWorld().emitGameEvent((RegistryEntry)GameEvent.TELEPORT, vec3d, GameEvent.Emitter.of((Entity)this)); if (!isSilent()) {
/*     */         getWorld().playSound(null, this.lastX, this.lastY, this.lastZ, SoundEvents.ENTITY_ENDERMAN_TELEPORT, getSoundCategory(), 1.0F, 1.0F);
/*     */         playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
/*     */       } 
/*     */     } 
/* 303 */     return bl3; } protected SoundEvent getAmbientSound() { return isAngry() ? SoundEvents.ENTITY_ENDERMAN_SCREAM : SoundEvents.ENTITY_ENDERMAN_AMBIENT; }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 308 */     return SoundEvents.ENTITY_ENDERMAN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 313 */     return SoundEvents.ENTITY_ENDERMAN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 318 */     super.dropEquipment(world, source, causedByPlayer);
/* 319 */     BlockState blockState = getCarriedBlock();
/* 320 */     if (blockState != null) {
/* 321 */       ItemStack itemStack = new ItemStack((ItemConvertible)Items.DIAMOND_AXE);
/*     */       
/* 323 */       EnchantmentHelper.applyEnchantmentProvider(itemStack, world.getRegistryManager(), EnchantmentProviders.ENDERMAN_LOOT_DROP, world.getLocalDifficulty(getBlockPos()), getRandom());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 328 */       LootWorldContext.Builder builder = (new LootWorldContext.Builder((ServerWorld)getWorld())).add(LootContextParameters.ORIGIN, getPos()).add(LootContextParameters.TOOL, itemStack).addOptional(LootContextParameters.THIS_ENTITY, this);
/*     */       
/* 330 */       List<ItemStack> list = blockState.getDroppedStacks(builder); for (ItemStack itemStack2 : list) {
/* 331 */         dropStack(world, itemStack2);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setCarriedBlock(@Nullable BlockState state) {
/* 337 */     this.dataTracker.set(CARRIED_BLOCK, Optional.ofNullable(state));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockState getCarriedBlock() {
/* 342 */     return ((Optional<BlockState>)this.dataTracker.get(CARRIED_BLOCK)).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 347 */     if (isInvulnerableTo(world, source)) {
/* 348 */       return false;
/*     */     }
/* 350 */     Entity entity = source.getSource(); PotionEntity potionEntity = (PotionEntity)entity, potionEntity2 = (entity instanceof PotionEntity) ? potionEntity : null;
/* 351 */     if (source.isIn(DamageTypeTags.IS_PROJECTILE) || potionEntity2 != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 359 */       boolean bool = (potionEntity2 != null && damageFromPotion(world, source, potionEntity2, amount));
/*     */       
/* 361 */       for (int i = 0; i < 64; i++) {
/* 362 */         if (teleportRandomly()) {
/* 363 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 367 */       return bool;
/*     */     } 
/*     */     boolean bl = super.damage(world, source, amount);
/*     */     if (!(source.getAttacker() instanceof LivingEntity) && this.random.nextInt(10) != 0)
/*     */       teleportRandomly(); 
/*     */     return bl; } private boolean damageFromPotion(ServerWorld world, DamageSource source, PotionEntity potion, float amount) {
/* 373 */     ItemStack itemStack = potion.getStack();
/* 374 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/* 375 */     return potionContentsComponent.matches(Potions.WATER) ? super.damage(world, source, amount) : false;
/*     */   }
/*     */   
/*     */   public boolean isAngry() {
/* 379 */     return ((Boolean)this.dataTracker.get(ANGRY)).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean isProvoked() {
/* 383 */     return ((Boolean)this.dataTracker.get(PROVOKED)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setProvoked() {
/* 387 */     this.dataTracker.set(PROVOKED, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean cannotDespawn() {
/* 392 */     return (super.cannotDespawn() || getCarriedBlock() != null);
/*     */   }
/*     */   
/*     */   private static class ChasePlayerGoal extends Goal {
/*     */     private final EndermanEntity enderman;
/*     */     @Nullable
/*     */     private LivingEntity target;
/*     */     
/*     */     public ChasePlayerGoal(EndermanEntity enderman) {
/* 401 */       this.enderman = enderman;
/* 402 */       setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/*     */       PlayerEntity playerEntity;
/* 407 */       this.target = this.enderman.getTarget();
/* 408 */       LivingEntity livingEntity = this.target; if (livingEntity instanceof PlayerEntity) { playerEntity = (PlayerEntity)livingEntity; }
/*     */       
/*     */       else
/*     */       
/* 412 */       { return false; }
/*     */       
/*     */       double d = this.target.squaredDistanceTo((Entity)this.enderman);
/*     */       return (d > 256.0D) ? false : this.enderman.isPlayerStaring(playerEntity);
/*     */     }
/*     */     public void start() {
/* 418 */       this.enderman.getNavigation().stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 423 */       this.enderman.getLookControl().lookAt(this.target.getX(), this.target.getEyeY(), this.target.getZ());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class PickUpBlockGoal extends Goal {
/*     */     private final EndermanEntity enderman;
/*     */     
/*     */     public PickUpBlockGoal(EndermanEntity enderman) {
/* 431 */       this.enderman = enderman;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 436 */       if (this.enderman.getCarriedBlock() != null) {
/* 437 */         return false;
/*     */       }
/* 439 */       if (!getServerWorld((Entity)this.enderman).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/* 440 */         return false; 
/* 441 */       return (this.enderman.getRandom().nextInt(toGoalTicks(20)) == 0);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void tick() {
/* 447 */       Random random = this.enderman.getRandom();
/* 448 */       World world = this.enderman.getWorld();
/* 449 */       int i = MathHelper.floor(this.enderman.getX() - 2.0D + random.nextDouble() * 4.0D);
/* 450 */       int j = MathHelper.floor(this.enderman.getY() + random.nextDouble() * 3.0D);
/* 451 */       int k = MathHelper.floor(this.enderman.getZ() - 2.0D + random.nextDouble() * 4.0D);
/* 452 */       BlockPos blockPos = new BlockPos(i, j, k);
/* 453 */       BlockState blockState = world.getBlockState(blockPos);
/* 454 */       Vec3d vec3d = new Vec3d(this.enderman.getBlockX() + 0.5D, j + 0.5D, this.enderman.getBlockZ() + 0.5D);
/* 455 */       Vec3d vec3d2 = new Vec3d(i + 0.5D, j + 0.5D, k + 0.5D);
/* 456 */       BlockHitResult blockHitResult = world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)this.enderman));
/*     */ 
/*     */       
/* 459 */       boolean bl = blockHitResult.getBlockPos().equals(blockPos);
/* 460 */       if (blockState.isIn(BlockTags.ENDERMAN_HOLDABLE) && bl) {
/* 461 */         world.removeBlock(blockPos, false);
/* 462 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DESTROY, blockPos, GameEvent.Emitter.of((Entity)this.enderman, blockState));
/* 463 */         this.enderman.setCarriedBlock(blockState.getBlock().getDefaultState());
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class PlaceBlockGoal extends Goal {
/*     */     private final EndermanEntity enderman;
/*     */     
/*     */     public PlaceBlockGoal(EndermanEntity enderman) {
/* 472 */       this.enderman = enderman;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 477 */       if (this.enderman.getCarriedBlock() == null) {
/* 478 */         return false;
/*     */       }
/* 480 */       if (!getServerWorld((Entity)this.enderman).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/* 481 */         return false; 
/* 482 */       return (this.enderman.getRandom().nextInt(toGoalTicks(2000)) == 0);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void tick() {
/* 488 */       Random random = this.enderman.getRandom();
/* 489 */       World world = this.enderman.getWorld();
/* 490 */       int i = MathHelper.floor(this.enderman.getX() - 1.0D + random.nextDouble() * 2.0D);
/* 491 */       int j = MathHelper.floor(this.enderman.getY() + random.nextDouble() * 2.0D);
/* 492 */       int k = MathHelper.floor(this.enderman.getZ() - 1.0D + random.nextDouble() * 2.0D);
/* 493 */       BlockPos blockPos = new BlockPos(i, j, k);
/* 494 */       BlockState blockState = world.getBlockState(blockPos);
/* 495 */       BlockPos blockPos2 = blockPos.down();
/* 496 */       BlockState blockState2 = world.getBlockState(blockPos2);
/* 497 */       BlockState blockState3 = this.enderman.getCarriedBlock();
/* 498 */       if (blockState3 == null)
/* 499 */         return;  blockState3 = Block.postProcessState(blockState3, (WorldAccess)this.enderman.getWorld(), blockPos);
/* 500 */       if (canPlaceOn(world, blockPos, blockState3, blockState, blockState2, blockPos2)) {
/* 501 */         world.setBlockState(blockPos, blockState3, 3);
/* 502 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, blockPos, GameEvent.Emitter.of((Entity)this.enderman, blockState3));
/* 503 */         this.enderman.setCarriedBlock((BlockState)null);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean canPlaceOn(World world, BlockPos posAbove, BlockState carriedState, BlockState stateAbove, BlockState state, BlockPos pos) {
/* 509 */       return (stateAbove.isAir() && !state.isAir() && !state.isOf(Blocks.BEDROCK) && state.isFullCube((BlockView)world, pos) && carriedState.canPlaceAt((WorldView)world, posAbove) && world
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 514 */         .getOtherEntities((Entity)this.enderman, Box.from(Vec3d.of((Vec3i)posAbove))).isEmpty());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TeleportTowardsPlayerGoal extends ActiveTargetGoal<PlayerEntity> {
/*     */     private final EndermanEntity enderman;
/*     */     @Nullable
/*     */     private PlayerEntity targetPlayer;
/*     */     private int lookAtPlayerWarmup;
/*     */     private int ticksSinceUnseenTeleport;
/*     */     private final TargetPredicate staringPlayerPredicate;
/*     */     private final TargetPredicate validTargetPredicate;
/*     */     private final TargetPredicate.EntityPredicate angerPredicate;
/*     */     
/*     */     public TeleportTowardsPlayerGoal(EndermanEntity enderman, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 529 */       super(enderman, PlayerEntity.class, 10, false, false, targetPredicate); this.validTargetPredicate = TargetPredicate.createAttackable().ignoreVisibility();
/* 530 */       this.enderman = enderman;
/* 531 */       this.angerPredicate = ((playerEntity, world) -> ((endermanEntity.isPlayerStaring((PlayerEntity)playerEntity) || endermanEntity.shouldAngerAt(playerEntity, world)) && !endermanEntity.hasPassengerDeep((Entity)playerEntity)));
/*     */       
/* 533 */       this.staringPlayerPredicate = TargetPredicate.createAttackable().setBaseMaxDistance(getFollowRange()).setPredicate(this.angerPredicate);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 538 */       this.targetPlayer = getServerWorld((Entity)this.enderman).getClosestPlayer(this.staringPlayerPredicate.setBaseMaxDistance(getFollowRange()), this.enderman);
/* 539 */       return (this.targetPlayer != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 544 */       this.lookAtPlayerWarmup = getTickCount(5);
/* 545 */       this.ticksSinceUnseenTeleport = 0;
/* 546 */       this.enderman.setProvoked();
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 551 */       this.targetPlayer = null;
/* 552 */       super.stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 557 */       if (this.targetPlayer != null) {
/* 558 */         if (!this.angerPredicate.test((LivingEntity)this.targetPlayer, getServerWorld((Entity)this.enderman))) {
/* 559 */           return false;
/*     */         }
/* 561 */         this.enderman.lookAtEntity((Entity)this.targetPlayer, 10.0F, 10.0F);
/* 562 */         return true;
/*     */       } 
/*     */       
/* 565 */       if (this.targetEntity != null) {
/* 566 */         if (this.enderman.hasPassengerDeep((Entity)this.targetEntity)) {
/* 567 */           return false;
/*     */         }
/*     */         
/* 570 */         if (this.validTargetPredicate.test(getServerWorld((Entity)this.enderman), this.enderman, this.targetEntity)) {
/* 571 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 575 */       return super.shouldContinue();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void tick() {
/* 581 */       if (this.enderman.getTarget() == null) {
/* 582 */         setTargetEntity(null);
/*     */       }
/*     */       
/* 585 */       if (this.targetPlayer != null) {
/* 586 */         if (--this.lookAtPlayerWarmup <= 0) {
/* 587 */           this.targetEntity = (LivingEntity)this.targetPlayer;
/* 588 */           this.targetPlayer = null;
/* 589 */           super.start();
/*     */         } 
/*     */       } else {
/* 592 */         if (this.targetEntity != null && !this.enderman.hasVehicle()) {
/* 593 */           if (this.enderman.isPlayerStaring((PlayerEntity)this.targetEntity)) {
/* 594 */             if (this.targetEntity.squaredDistanceTo((Entity)this.enderman) < 16.0D) {
/* 595 */               this.enderman.teleportRandomly();
/*     */             }
/*     */             
/* 598 */             this.ticksSinceUnseenTeleport = 0;
/* 599 */           } else if (this.targetEntity.squaredDistanceTo((Entity)this.enderman) > 256.0D && 
/* 600 */             this.ticksSinceUnseenTeleport++ >= getTickCount(30) && 
/* 601 */             this.enderman.teleportTo((Entity)this.targetEntity)) {
/* 602 */             this.ticksSinceUnseenTeleport = 0;
/*     */           } 
/*     */         }
/*     */         
/* 606 */         super.tick();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EndermanEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */