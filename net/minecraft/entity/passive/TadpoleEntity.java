/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Bucketable;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.control.AquaticMoveControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.control.YawAdjustingLookControl;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.SwimNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TadpoleEntity
/*     */   extends FishEntity
/*     */ {
/*     */   private static final int DEFAULT_TADPOLE_AGE = 0;
/*     */   @VisibleForTesting
/*     */   public static int MAX_TADPOLE_AGE = Math.abs(-24000);
/*     */   public static final float WIDTH = 0.4F;
/*     */   public static final float HEIGHT = 0.3F;
/*     */   private int tadpoleAge;
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super TadpoleEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.HURT_BY, SensorType.FROG_TEMPTATIONS);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.BREED_TARGET, MemoryModuleType.IS_PANICKING);
/*     */   
/*     */   public TadpoleEntity(EntityType<? extends FishEntity> entityType, World world) {
/*  67 */     super(entityType, world); this.tadpoleAge = 0;
/*  68 */     this.moveControl = (MoveControl)new AquaticMoveControl((MobEntity)this, 85, 10, 0.02F, 0.1F, true);
/*  69 */     this.lookControl = (LookControl)new YawAdjustingLookControl((MobEntity)this, 10);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/*  74 */     return (EntityNavigation)new SwimNavigation((MobEntity)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<TadpoleEntity> createBrainProfile() {
/*  79 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/*  84 */     return TadpoleBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<TadpoleEntity> getBrain() {
/*  89 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getFlopSound() {
/*  94 */     return SoundEvents.ENTITY_TADPOLE_FLOP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  99 */     Profiler profiler = Profilers.get();
/* 100 */     profiler.push("tadpoleBrain");
/* 101 */     getBrain().tick(world, (LivingEntity)this);
/* 102 */     profiler.pop();
/* 103 */     profiler.push("tadpoleActivityUpdate");
/* 104 */     TadpoleBrain.updateActivities(this);
/* 105 */     profiler.pop();
/* 106 */     super.mobTick(world);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createTadpoleAttributes() {
/* 110 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MOVEMENT_SPEED, 1.0D).add(EntityAttributes.MAX_HEALTH, 6.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 115 */     super.tickMovement();
/* 116 */     if (!(getWorld()).isClient) {
/* 117 */       setTadpoleAge(this.tadpoleAge + 1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 123 */     super.writeCustomData(view);
/* 124 */     view.putInt("Age", this.tadpoleAge);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 129 */     super.readCustomData(view);
/* 130 */     setTadpoleAge(view.getInt("Age", 0));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 136 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 142 */     return SoundEvents.ENTITY_TADPOLE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 148 */     return SoundEvents.ENTITY_TADPOLE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 153 */     ItemStack itemStack = player.getStackInHand(hand);
/* 154 */     if (isFrogFood(itemStack)) {
/* 155 */       eatSlimeBall(player, itemStack);
/* 156 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 158 */     return Bucketable.tryBucket(player, hand, (LivingEntity)this).orElse(super.interactMob(player, hand));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 164 */     super.sendAiDebugData();
/* 165 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFromBucket() {
/* 170 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFromBucket(boolean fromBucket) {}
/*     */ 
/*     */   
/*     */   public void copyDataToStack(ItemStack stack) {
/* 179 */     Bucketable.copyDataToStack((MobEntity)this, stack);
/* 180 */     NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, nbtCompound -> nbtCompound.putInt("Age", getTadpoleAge()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataFromNbt(NbtCompound nbt) {
/* 185 */     Bucketable.copyDataFromNbt((MobEntity)this, nbt);
/* 186 */     nbt.getInt("Age").ifPresent(this::setTadpoleAge);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getBucketItem() {
/* 191 */     return new ItemStack((ItemConvertible)Items.TADPOLE_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getBucketFillSound() {
/* 196 */     return SoundEvents.ITEM_BUCKET_FILL_TADPOLE;
/*     */   }
/*     */   
/*     */   private boolean isFrogFood(ItemStack stack) {
/* 200 */     return stack.isIn(ItemTags.FROG_FOOD);
/*     */   }
/*     */   
/*     */   private void eatSlimeBall(PlayerEntity player, ItemStack stack) {
/* 204 */     decrementItem(player, stack);
/* 205 */     increaseAge(PassiveEntity.toGrowUpAge(getTicksUntilGrowth()));
/* 206 */     getWorld().addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   private void decrementItem(PlayerEntity player, ItemStack stack) {
/* 210 */     stack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */   }
/*     */   
/*     */   private int getTadpoleAge() {
/* 214 */     return this.tadpoleAge;
/*     */   }
/*     */   
/*     */   private void increaseAge(int seconds) {
/* 218 */     setTadpoleAge(this.tadpoleAge + seconds * 20);
/*     */   }
/*     */   
/*     */   private void setTadpoleAge(int tadpoleAge) {
/* 222 */     this.tadpoleAge = tadpoleAge;
/* 223 */     if (this.tadpoleAge >= MAX_TADPOLE_AGE) {
/* 224 */       growUp();
/*     */     }
/*     */   }
/*     */   
/*     */   private void growUp() {
/* 229 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 230 */       convertTo(EntityType.FROG, EntityConversionContext.create((MobEntity)this, false, false), frog -> {
/*     */             frog.initialize((ServerWorldAccess)serverWorld, getWorld().getLocalDifficulty(frog.getBlockPos()), SpawnReason.CONVERSION, (EntityData)null);
/*     */             frog.setPersistent();
/*     */             frog.recalculateDimensions(getDimensions(getPose()));
/*     */             playSound(SoundEvents.ENTITY_TADPOLE_GROW_UP, 0.15F, 1.0F);
/*     */           }); }
/*     */   
/*     */   }
/*     */   
/*     */   private int getTicksUntilGrowth() {
/* 240 */     return Math.max(0, MAX_TADPOLE_AGE - this.tadpoleAge);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldDropExperience() {
/* 245 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TadpoleEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */