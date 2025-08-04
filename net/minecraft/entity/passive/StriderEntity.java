/*     */ package net.minecraft.entity.passive;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FluidBlock;
/*     */ import net.minecraft.block.ShapeContext;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SaddledComponent;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeNavigator;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.ZombieEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StriderEntity extends AnimalEntity implements ItemSteerable {
/*     */   private static final Identifier SUFFOCATING_MODIFIER_ID = Identifier.ofVanilla("suffocating");
/*     */   private static final EntityAttributeModifier SUFFOCATING_MODIFIER = new EntityAttributeModifier(SUFFOCATING_MODIFIER_ID, -0.3400000035762787D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE);
/*     */   private static final float COLD_SADDLED_SPEED = 0.35F;
/*     */   private static final float DEFAULT_SADDLED_SPEED = 0.55F;
/*     */   private static final TrackedData<Integer> BOOST_TIME = DataTracker.registerData(StriderEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Boolean> COLD = DataTracker.registerData(StriderEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private final SaddledComponent saddledComponent;
/*     */   @Nullable
/*     */   private TemptGoal temptGoal;
/*     */   
/*     */   public StriderEntity(EntityType<? extends StriderEntity> entityType, World world) {
/*  86 */     super((EntityType)entityType, world); this.saddledComponent = new SaddledComponent(this.dataTracker, BOOST_TIME);
/*  87 */     this.intersectionChecked = true;
/*  88 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*  89 */     setPathfindingPenalty(PathNodeType.LAVA, 0.0F);
/*  90 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
/*  91 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<StriderEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  95 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/*     */     do {
/*  98 */       mutable.move(Direction.UP);
/*  99 */     } while (world.getFluidState((BlockPos)mutable).isIn(FluidTags.LAVA));
/*     */     
/* 101 */     return world.getBlockState((BlockPos)mutable).isAir();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 106 */     if (BOOST_TIME.equals(data) && (getWorld()).isClient) {
/* 107 */       this.saddledComponent.boost();
/*     */     }
/*     */     
/* 110 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 115 */     super.initDataTracker(builder);
/* 116 */     builder.add(BOOST_TIME, Integer.valueOf(0));
/* 117 */     builder.add(COLD, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 122 */     return (slot == EquipmentSlot.SADDLE) ? ((isAlive() && !isBaby())) : super.canUseSlot(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 127 */     return (slot == EquipmentSlot.SADDLE || super.canDispenserEquipSlot(slot));
/*     */   }
/*     */ 
/*     */   
/*     */   protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
/* 132 */     return (RegistryEntry<SoundEvent>)((slot == EquipmentSlot.SADDLE) ? SoundEvents.ENTITY_STRIDER_SADDLE : super.getEquipSound(slot, stack, equippableComponent));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 137 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 1.65D));
/* 138 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D));
/* 139 */     this.temptGoal = new TemptGoal(this, 1.4D, stack -> stack.isIn(ItemTags.STRIDER_TEMPT_ITEMS), false);
/* 140 */     this.goalSelector.add(3, (Goal)this.temptGoal);
/* 141 */     this.goalSelector.add(4, (Goal)new GoBackToLavaGoal(this, 1.0D));
/* 142 */     this.goalSelector.add(5, (Goal)new FollowParentGoal(this, 1.0D));
/* 143 */     this.goalSelector.add(7, (Goal)new WanderAroundGoal(this, 1.0D, 60));
/* 144 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/* 145 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/* 146 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal((MobEntity)this, StriderEntity.class, 8.0F));
/*     */   }
/*     */   
/*     */   public void setCold(boolean cold) {
/* 150 */     this.dataTracker.set(COLD, Boolean.valueOf(cold));
/* 151 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 152 */     if (entityAttributeInstance != null) {
/* 153 */       if (cold) {
/* 154 */         entityAttributeInstance.updateModifier(SUFFOCATING_MODIFIER);
/*     */       } else {
/* 156 */         entityAttributeInstance.removeModifier(SUFFOCATING_MODIFIER_ID);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isCold() {
/* 162 */     return ((Boolean)this.dataTracker.get(COLD)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canWalkOnFluid(FluidState state) {
/* 167 */     return state.isIn(FluidTags.LAVA);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 172 */     if (!getWorld().isClient()) {
/* 173 */       return super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor);
/*     */     }
/* 175 */     float f = Math.min(0.25F, this.limbAnimator.getSpeed());
/* 176 */     float g = this.limbAnimator.getAnimationProgress();
/* 177 */     float h = 0.12F * MathHelper.cos(g * 1.5F) * 2.0F * f;
/* 178 */     return super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor).add(0.0D, (h * scaleFactor), 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 184 */     return world.doesNotIntersectEntities((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getControllingPassenger() {
/* 190 */     if (hasSaddleEquipped()) { Entity entity = getFirstPassenger(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (playerEntity.isHolding(Items.WARPED_FUNGUS_ON_A_STICK))
/*     */         {
/*     */           
/* 193 */           return (LivingEntity)playerEntity; }  }  }
/* 194 */      return super.getControllingPassenger();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/* 204 */     Vec3d[] vec3ds = { getPassengerDismountOffset(getWidth(), passenger.getWidth(), passenger.getYaw()), getPassengerDismountOffset(getWidth(), passenger.getWidth(), passenger.getYaw() - 22.5F), getPassengerDismountOffset(getWidth(), passenger.getWidth(), passenger.getYaw() + 22.5F), getPassengerDismountOffset(getWidth(), passenger.getWidth(), passenger.getYaw() - 45.0F), getPassengerDismountOffset(getWidth(), passenger.getWidth(), passenger.getYaw() + 45.0F) };
/*     */     
/* 206 */     Set<BlockPos> set = Sets.newLinkedHashSet();
/* 207 */     double d = (getBoundingBox()).maxY;
/* 208 */     double e = (getBoundingBox()).minY - 0.5D;
/* 209 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 211 */     for (Vec3d vec3d : vec3ds) {
/* 212 */       mutable.set(getX() + vec3d.x, d, getZ() + vec3d.z);
/*     */       double f;
/* 214 */       for (f = d; f > e; f--) {
/* 215 */         set.add(mutable.toImmutable());
/* 216 */         mutable.move(Direction.DOWN);
/*     */       } 
/*     */     } 
/*     */     
/* 220 */     for (BlockPos blockPos : set) {
/* 221 */       if (getWorld().getFluidState(blockPos).isIn(FluidTags.LAVA))
/* 222 */         continue;  double g = getWorld().getDismountHeight(blockPos);
/* 223 */       if (Dismounting.canDismountInBlock(g)) {
/* 224 */         Vec3d vec3d2 = Vec3d.ofCenter((Vec3i)blockPos, g);
/*     */         
/* 226 */         for (UnmodifiableIterator<EntityPose> unmodifiableIterator = passenger.getPoses().iterator(); unmodifiableIterator.hasNext(); ) { EntityPose entityPose = unmodifiableIterator.next();
/* 227 */           Box box = passenger.getBoundingBox(entityPose);
/* 228 */           if (Dismounting.canPlaceEntityAt((CollisionView)getWorld(), passenger, box.offset(vec3d2))) {
/* 229 */             passenger.setPose(entityPose);
/* 230 */             return vec3d2;
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 237 */     return new Vec3d(getX(), (getBoundingBox()).maxY, getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 242 */     setRotation(controllingPlayer.getYaw(), controllingPlayer.getPitch() * 0.5F);
/* 243 */     this.lastYaw = this.bodyYaw = this.headYaw = getYaw();
/* 244 */     this.saddledComponent.tickBoost();
/* 245 */     super.tickControlled(controllingPlayer, movementInput);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 250 */     return new Vec3d(0.0D, 0.0D, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
/* 255 */     return (float)(getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * (isCold() ? 0.35F : 0.55F) * this.saddledComponent.getMovementSpeedMultiplier());
/*     */   }
/*     */ 
/*     */   
/*     */   protected float calculateNextStepSoundDistance() {
/* 260 */     return this.distanceTraveled + 0.6F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 265 */     playSound(isInLava() ? SoundEvents.ENTITY_STRIDER_STEP_LAVA : SoundEvents.ENTITY_STRIDER_STEP, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean consumeOnAStickItem() {
/* 270 */     return this.saddledComponent.boost(getRandom());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
/* 275 */     if (isInLava()) {
/* 276 */       onLanding(); return;
/*     */     } 
/* 278 */     super.fall(heightDifference, onGround, state, landedPosition);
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
/*     */   public void tick() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual isBeingTempted : ()Z
/*     */     //   4: ifeq -> 32
/*     */     //   7: aload_0
/*     */     //   8: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   11: sipush #140
/*     */     //   14: invokeinterface nextInt : (I)I
/*     */     //   19: ifne -> 32
/*     */     //   22: aload_0
/*     */     //   23: getstatic net/minecraft/sound/SoundEvents.ENTITY_STRIDER_HAPPY : Lnet/minecraft/sound/SoundEvent;
/*     */     //   26: invokevirtual playSound : (Lnet/minecraft/sound/SoundEvent;)V
/*     */     //   29: goto -> 60
/*     */     //   32: aload_0
/*     */     //   33: invokevirtual isPanicking : ()Z
/*     */     //   36: ifeq -> 60
/*     */     //   39: aload_0
/*     */     //   40: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   43: bipush #60
/*     */     //   45: invokeinterface nextInt : (I)I
/*     */     //   50: ifne -> 60
/*     */     //   53: aload_0
/*     */     //   54: getstatic net/minecraft/sound/SoundEvents.ENTITY_STRIDER_RETREAT : Lnet/minecraft/sound/SoundEvent;
/*     */     //   57: invokevirtual playSound : (Lnet/minecraft/sound/SoundEvent;)V
/*     */     //   60: aload_0
/*     */     //   61: invokevirtual isAiDisabled : ()Z
/*     */     //   64: ifne -> 176
/*     */     //   67: aload_0
/*     */     //   68: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   71: aload_0
/*     */     //   72: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   75: invokevirtual getBlockState : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;
/*     */     //   78: astore_1
/*     */     //   79: aload_0
/*     */     //   80: invokevirtual getLandingBlockState : ()Lnet/minecraft/block/BlockState;
/*     */     //   83: astore_2
/*     */     //   84: aload_1
/*     */     //   85: getstatic net/minecraft/registry/tag/BlockTags.STRIDER_WARM_BLOCKS : Lnet/minecraft/registry/tag/TagKey;
/*     */     //   88: invokevirtual isIn : (Lnet/minecraft/registry/tag/TagKey;)Z
/*     */     //   91: ifne -> 116
/*     */     //   94: aload_2
/*     */     //   95: getstatic net/minecraft/registry/tag/BlockTags.STRIDER_WARM_BLOCKS : Lnet/minecraft/registry/tag/TagKey;
/*     */     //   98: invokevirtual isIn : (Lnet/minecraft/registry/tag/TagKey;)Z
/*     */     //   101: ifne -> 116
/*     */     //   104: aload_0
/*     */     //   105: getstatic net/minecraft/registry/tag/FluidTags.LAVA : Lnet/minecraft/registry/tag/TagKey;
/*     */     //   108: invokevirtual getFluidHeight : (Lnet/minecraft/registry/tag/TagKey;)D
/*     */     //   111: dconst_0
/*     */     //   112: dcmpl
/*     */     //   113: ifle -> 120
/*     */     //   116: iconst_1
/*     */     //   117: goto -> 121
/*     */     //   120: iconst_0
/*     */     //   121: istore_3
/*     */     //   122: aload_0
/*     */     //   123: invokevirtual getVehicle : ()Lnet/minecraft/entity/Entity;
/*     */     //   126: astore #6
/*     */     //   128: aload #6
/*     */     //   130: instanceof net/minecraft/entity/passive/StriderEntity
/*     */     //   133: ifeq -> 155
/*     */     //   136: aload #6
/*     */     //   138: checkcast net/minecraft/entity/passive/StriderEntity
/*     */     //   141: astore #5
/*     */     //   143: aload #5
/*     */     //   145: invokevirtual isCold : ()Z
/*     */     //   148: ifeq -> 155
/*     */     //   151: iconst_1
/*     */     //   152: goto -> 156
/*     */     //   155: iconst_0
/*     */     //   156: istore #4
/*     */     //   158: aload_0
/*     */     //   159: iload_3
/*     */     //   160: ifeq -> 168
/*     */     //   163: iload #4
/*     */     //   165: ifeq -> 172
/*     */     //   168: iconst_1
/*     */     //   169: goto -> 173
/*     */     //   172: iconst_0
/*     */     //   173: invokevirtual setCold : (Z)V
/*     */     //   176: aload_0
/*     */     //   177: invokespecial tick : ()V
/*     */     //   180: aload_0
/*     */     //   181: invokevirtual updateFloating : ()V
/*     */     //   184: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #284	-> 0
/*     */     //   #285	-> 22
/*     */     //   #286	-> 32
/*     */     //   #287	-> 53
/*     */     //   #290	-> 60
/*     */     //   #291	-> 67
/*     */     //   #292	-> 79
/*     */     //   #293	-> 84
/*     */     //   #294	-> 122
/*     */     //   #295	-> 158
/*     */     //   #298	-> 176
/*     */     //   #299	-> 180
/*     */     //   #300	-> 184
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	185	0	this	Lnet/minecraft/entity/passive/StriderEntity;
/*     */     //   79	97	1	blockState	Lnet/minecraft/block/BlockState;
/*     */     //   84	92	2	blockState2	Lnet/minecraft/block/BlockState;
/*     */     //   122	54	3	bl	Z
/*     */     //   143	12	5	striderEntity	Lnet/minecraft/entity/passive/StriderEntity;
/*     */     //   158	18	4	bl2	Z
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
/*     */   private boolean isBeingTempted() {
/* 303 */     return (this.temptGoal != null && this.temptGoal.isActive());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean movesIndependently() {
/* 308 */     return true;
/*     */   }
/*     */   
/*     */   private void updateFloating() {
/* 312 */     if (isInLava()) {
/* 313 */       ShapeContext shapeContext = ShapeContext.of((Entity)this);
/* 314 */       if (!shapeContext.isAbove(FluidBlock.COLLISION_SHAPE, getBlockPos(), true) || getWorld().getFluidState(getBlockPos().up()).isIn(FluidTags.LAVA)) {
/*     */ 
/*     */ 
/*     */         
/* 318 */         setVelocity(getVelocity().multiply(0.5D).add(0.0D, 0.05D, 0.0D));
/*     */       } else {
/*     */         setOnGround(true);
/*     */       } 
/*     */     } 
/*     */   } public static DefaultAttributeContainer.Builder createStriderAttributes() {
/* 324 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.17499999701976776D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 329 */     return (isPanicking() || isBeingTempted()) ? null : SoundEvents.ENTITY_STRIDER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 334 */     return SoundEvents.ENTITY_STRIDER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 339 */     return SoundEvents.ENTITY_STRIDER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 344 */     return (!hasPassengers() && !isSubmergedIn(FluidTags.LAVA));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hurtByWater() {
/* 349 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnFire() {
/* 354 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 359 */     return (EntityNavigation)new Navigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 364 */     if (world.getBlockState(pos).getFluidState().isIn(FluidTags.LAVA)) {
/* 365 */       return 10.0F;
/*     */     }
/* 367 */     return isInLava() ? Float.NEGATIVE_INFINITY : 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public StriderEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 373 */     return (StriderEntity)EntityType.STRIDER.create((World)serverWorld, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 378 */     return stack.isIn(ItemTags.STRIDER_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 383 */     boolean bl = isBreedingItem(player.getStackInHand(hand));
/* 384 */     if (!bl && hasSaddleEquipped() && !hasPassengers() && !player.shouldCancelInteraction()) {
/* 385 */       if (!(getWorld()).isClient) {
/* 386 */         player.startRiding((Entity)this);
/*     */       }
/*     */       
/* 389 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 391 */     ActionResult actionResult = super.interactMob(player, hand);
/* 392 */     if (!actionResult.isAccepted()) {
/* 393 */       ItemStack itemStack = player.getStackInHand(hand);
/* 394 */       return (ActionResult)(canEquip(itemStack, EquipmentSlot.SADDLE) ? itemStack.useOnEntity(player, (LivingEntity)this, hand) : ActionResult.PASS);
/*     */     } 
/* 396 */     if (bl && !isSilent()) {
/* 397 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_STRIDER_EAT, getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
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
/*     */     
/* 410 */     return actionResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 417 */     return new Vec3d(0.0D, (0.6F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 423 */     if (isBaby()) {
/* 424 */       return super.initialize(world, difficulty, spawnReason, entityData);
/*     */     }
/* 426 */     Random random = world.getRandom();
/* 427 */     if (random.nextInt(30) == 0) {
/* 428 */       MobEntity mobEntity = (MobEntity)EntityType.ZOMBIFIED_PIGLIN.create((World)world.toServerWorld(), SpawnReason.JOCKEY);
/* 429 */       if (mobEntity != null) {
/* 430 */         entityData = initializeRider(world, difficulty, mobEntity, (EntityData)new ZombieEntity.ZombieData(ZombieEntity.shouldBeBaby(random), false));
/* 431 */         mobEntity.equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.WARPED_FUNGUS_ON_A_STICK));
/* 432 */         equipStack(EquipmentSlot.SADDLE, new ItemStack((ItemConvertible)Items.SADDLE));
/* 433 */         setDropGuaranteed(EquipmentSlot.SADDLE);
/*     */       } 
/* 435 */     } else if (random.nextInt(10) == 0) {
/* 436 */       PassiveEntity passiveEntity = (PassiveEntity)EntityType.STRIDER.create((World)world.toServerWorld(), SpawnReason.JOCKEY);
/* 437 */       if (passiveEntity != null) {
/* 438 */         passiveEntity.setBreedingAge(-24000);
/* 439 */         entityData = initializeRider(world, difficulty, (MobEntity)passiveEntity, (EntityData)null);
/*     */       } 
/*     */     } else {
/* 442 */       entityData = new PassiveEntity.PassiveData(0.5F);
/*     */     } 
/*     */     
/* 445 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   private EntityData initializeRider(ServerWorldAccess world, LocalDifficulty difficulty, MobEntity rider, @Nullable EntityData entityData) {
/* 450 */     rider.refreshPositionAndAngles(getX(), getY(), getZ(), getYaw(), 0.0F);
/* 451 */     rider.initialize(world, difficulty, SpawnReason.JOCKEY, entityData);
/* 452 */     rider.startRiding((Entity)this, true);
/* 453 */     return new PassiveEntity.PassiveData(0.0F);
/*     */   }
/*     */   
/*     */   private static class GoBackToLavaGoal extends MoveToTargetPosGoal {
/*     */     private final StriderEntity strider;
/*     */     
/*     */     GoBackToLavaGoal(StriderEntity strider, double speed) {
/* 460 */       super(strider, speed, 8, 2);
/* 461 */       this.strider = strider;
/*     */     }
/*     */ 
/*     */     
/*     */     public BlockPos getTargetPos() {
/* 466 */       return this.targetPos;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 471 */       return (!this.strider.isInLava() && isTargetPos((WorldView)this.strider.getWorld(), this.targetPos));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 476 */       return (!this.strider.isInLava() && super.canStart());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldResetPath() {
/* 481 */       return (this.tryingTime % 20 == 0);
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
/*     */     protected boolean isTargetPos(WorldView world, BlockPos pos)
/*     */     {
/* 508 */       return (world.getBlockState(pos).isOf(Blocks.LAVA) && world.getBlockState(pos.up()).canPathfindThrough(NavigationType.LAND)); } } private static class Navigation extends MobNavigation { public boolean isValidPosition(BlockPos pos) { return (this.world.getBlockState(pos).isOf(Blocks.LAVA) || super.isValidPosition(pos)); }
/*     */ 
/*     */     
/*     */     Navigation(StriderEntity entity, World world) {
/*     */       super((MobEntity)entity, world);
/*     */     }
/*     */     
/*     */     protected PathNodeNavigator createPathNodeNavigator(int range) {
/*     */       this.nodeMaker = (PathNodeMaker)new LandPathNodeMaker();
/*     */       return new PathNodeNavigator(this.nodeMaker, range);
/*     */     }
/*     */     
/*     */     protected boolean canWalkOnPath(PathNodeType pathType) {
/*     */       return (pathType == PathNodeType.LAVA || pathType == PathNodeType.DAMAGE_FIRE || pathType == PathNodeType.DANGER_FIRE) ? true : super.canWalkOnPath(pathType);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\StriderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */