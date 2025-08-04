/*     */ package net.minecraft.entity.passive;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SaddledComponent;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.ZombifiedPiglinEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.spawn.SpawnContext;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PigEntity extends AnimalEntity implements ItemSteerable {
/*     */   private static final TrackedData<Integer> BOOST_TIME = DataTracker.registerData(PigEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   
/*     */   public PigEntity(EntityType<? extends PigEntity> entityType, World world) {
/*  65 */     super((EntityType)entityType, world); this.saddledComponent = new SaddledComponent(this.dataTracker, BOOST_TIME);
/*     */   }
/*     */   private static final TrackedData<RegistryEntry<PigVariant>> VARIANT = DataTracker.registerData(PigEntity.class, TrackedDataHandlerRegistry.PIG_VARIANT); private final SaddledComponent saddledComponent;
/*     */   
/*     */   protected void initGoals() {
/*  70 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  71 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 1.25D));
/*  72 */     this.goalSelector.add(3, (Goal)new AnimalMateGoal(this, 1.0D));
/*  73 */     this.goalSelector.add(4, (Goal)new TemptGoal(this, 1.2D, stack -> stack.isOf(Items.CARROT_ON_A_STICK), false));
/*  74 */     this.goalSelector.add(4, (Goal)new TemptGoal(this, 1.2D, stack -> stack.isIn(ItemTags.PIG_FOOD), false));
/*  75 */     this.goalSelector.add(5, (Goal)new FollowParentGoal(this, 1.1D));
/*  76 */     this.goalSelector.add(6, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  77 */     this.goalSelector.add(7, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  78 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createPigAttributes() {
/*  82 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MAX_HEALTH, 10.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getControllingPassenger() {
/*  88 */     if (hasSaddleEquipped()) { Entity entity = getFirstPassenger(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (playerEntity.isHolding(Items.CARROT_ON_A_STICK))
/*     */         {
/*     */           
/*  91 */           return (LivingEntity)playerEntity; }  }  }
/*  92 */      return super.getControllingPassenger();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  97 */     if (BOOST_TIME.equals(data) && (getWorld()).isClient) {
/*  98 */       this.saddledComponent.boost();
/*     */     }
/*     */     
/* 101 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 106 */     super.initDataTracker(builder);
/* 107 */     builder.add(BOOST_TIME, Integer.valueOf(0));
/* 108 */     builder.add(VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), PigVariants.DEFAULT));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 113 */     super.writeCustomData(view);
/* 114 */     Variants.writeVariantToNbt(view, getVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 119 */     super.readCustomData(view);
/* 120 */     Variants.readVariantFromNbt(view, RegistryKeys.PIG_VARIANT).ifPresent(this::setVariant);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 125 */     return SoundEvents.ENTITY_PIG_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 130 */     return SoundEvents.ENTITY_PIG_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 135 */     return SoundEvents.ENTITY_PIG_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 140 */     playSound(SoundEvents.ENTITY_PIG_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 145 */     boolean bl = isBreedingItem(player.getStackInHand(hand));
/* 146 */     if (!bl && hasSaddleEquipped() && !hasPassengers() && !player.shouldCancelInteraction()) {
/* 147 */       if (!(getWorld()).isClient) {
/* 148 */         player.startRiding((Entity)this);
/*     */       }
/*     */       
/* 151 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 153 */     ActionResult actionResult = super.interactMob(player, hand);
/* 154 */     if (!actionResult.isAccepted()) {
/* 155 */       ItemStack itemStack = player.getStackInHand(hand);
/* 156 */       return (ActionResult)(canEquip(itemStack, EquipmentSlot.SADDLE) ? itemStack.useOnEntity(player, (LivingEntity)this, hand) : ActionResult.PASS);
/*     */     } 
/* 158 */     return actionResult;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 165 */     return (slot == EquipmentSlot.SADDLE) ? ((isAlive() && !isBaby())) : super.canUseSlot(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 170 */     return (slot == EquipmentSlot.SADDLE || super.canDispenserEquipSlot(slot));
/*     */   }
/*     */ 
/*     */   
/*     */   protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
/* 175 */     return (RegistryEntry<SoundEvent>)((slot == EquipmentSlot.SADDLE) ? SoundEvents.ENTITY_PIG_SADDLE : super.getEquipSound(slot, stack, equippableComponent));
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/* 180 */     Direction direction = getMovementDirection();
/* 181 */     if (direction.getAxis() == Direction.Axis.Y) {
/* 182 */       return super.updatePassengerForDismount(passenger);
/*     */     }
/* 184 */     int[][] is = Dismounting.getDismountOffsets(direction);
/* 185 */     BlockPos blockPos = getBlockPos();
/* 186 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 188 */     for (UnmodifiableIterator<EntityPose> unmodifiableIterator = passenger.getPoses().iterator(); unmodifiableIterator.hasNext(); ) { EntityPose entityPose = unmodifiableIterator.next();
/* 189 */       Box box = passenger.getBoundingBox(entityPose);
/*     */       
/* 191 */       for (int[] js : is) {
/* 192 */         mutable.set(blockPos.getX() + js[0], blockPos.getY(), blockPos.getZ() + js[1]);
/* 193 */         double d = getWorld().getDismountHeight((BlockPos)mutable);
/* 194 */         if (Dismounting.canDismountInBlock(d)) {
/* 195 */           Vec3d vec3d = Vec3d.ofCenter((Vec3i)mutable, d);
/* 196 */           if (Dismounting.canPlaceEntityAt((CollisionView)getWorld(), passenger, box.offset(vec3d))) {
/* 197 */             passenger.setPose(entityPose);
/* 198 */             return vec3d;
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 204 */     return super.updatePassengerForDismount(passenger);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/* 210 */     if (world.getDifficulty() != Difficulty.PEACEFUL) {
/* 211 */       ZombifiedPiglinEntity zombifiedPiglinEntity = (ZombifiedPiglinEntity)convertTo(EntityType.ZOMBIFIED_PIGLIN, EntityConversionContext.create((MobEntity)this, false, true), zombifiedPiglin -> {
/*     */             if (getMainHandStack().isEmpty()) {
/*     */               zombifiedPiglin.equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.GOLDEN_SWORD));
/*     */             }
/*     */ 
/*     */             
/*     */             zombifiedPiglin.setPersistent();
/*     */           });
/*     */       
/* 220 */       if (zombifiedPiglinEntity == null) {
/* 221 */         super.onStruckByLightning(world, lightning);
/*     */       }
/*     */     } else {
/* 224 */       super.onStruckByLightning(world, lightning);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 230 */     super.tickControlled(controllingPlayer, movementInput);
/* 231 */     setRotation(controllingPlayer.getYaw(), controllingPlayer.getPitch() * 0.5F);
/* 232 */     this.lastYaw = this.bodyYaw = this.headYaw = getYaw();
/* 233 */     this.saddledComponent.tickBoost();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 238 */     return new Vec3d(0.0D, 0.0D, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
/* 243 */     return (float)(getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * 0.225D * this.saddledComponent.getMovementSpeedMultiplier());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean consumeOnAStickItem() {
/* 248 */     return this.saddledComponent.boost(getRandom());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PigEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 253 */     PigEntity pigEntity = (PigEntity)EntityType.PIG.create((World)serverWorld, SpawnReason.BREEDING);
/* 254 */     if (pigEntity != null && passiveEntity instanceof PigEntity) { PigEntity pigEntity2 = (PigEntity)passiveEntity;
/* 255 */       pigEntity.setVariant(this.random.nextBoolean() ? getVariant() : pigEntity2.getVariant()); }
/*     */ 
/*     */     
/* 258 */     return pigEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 263 */     return stack.isIn(ItemTags.PIG_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 268 */     return new Vec3d(0.0D, (0.6F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */   
/*     */   private void setVariant(RegistryEntry<PigVariant> variant) {
/* 272 */     this.dataTracker.set(VARIANT, variant);
/*     */   }
/*     */   
/*     */   public RegistryEntry<PigVariant> getVariant() {
/* 276 */     return (RegistryEntry<PigVariant>)this.dataTracker.get(VARIANT);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 282 */     return (T)((type == DataComponentTypes.PIG_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 287 */     copyComponentFrom(from, DataComponentTypes.PIG_VARIANT);
/* 288 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 293 */     if (type == DataComponentTypes.PIG_VARIANT) {
/* 294 */       setVariant((RegistryEntry<PigVariant>)castComponentValue(DataComponentTypes.PIG_VARIANT, value));
/* 295 */       return true;
/*     */     } 
/* 297 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 303 */     Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.PIG_VARIANT).ifPresent(this::setVariant);
/* 304 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\PigEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */