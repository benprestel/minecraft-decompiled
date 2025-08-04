/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityAttachmentType;
/*     */ import net.minecraft.entity.EntityAttachments;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.FormCaravanGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.HorseBondWithPlayerGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.LlamaSpitEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LlamaEntity extends AbstractDonkeyEntity implements RangedAttackMob {
/*     */   private static final int MAX_STRENGTH = 5;
/*     */   private static final TrackedData<Integer> STRENGTH = DataTracker.registerData(LlamaEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(LlamaEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.LLAMA.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, EntityType.LLAMA.getHeight() - 0.8125F, -0.3F)).scaled(0.5F);
/*     */   boolean spit;
/*     */   @Nullable
/*     */   private LlamaEntity following;
/*     */   @Nullable
/*     */   private LlamaEntity follower;
/*     */   
/*     */   public LlamaEntity(EntityType<? extends LlamaEntity> entityType, World world) {
/*  80 */     super((EntityType)entityType, world);
/*  81 */     getNavigation().setMaxFollowRange(40.0F);
/*     */   }
/*     */   
/*     */   public boolean isTrader() {
/*  85 */     return false;
/*     */   }
/*     */   
/*     */   private void setStrength(int strength) {
/*  89 */     this.dataTracker.set(STRENGTH, Integer.valueOf(Math.max(1, Math.min(5, strength))));
/*     */   }
/*     */   
/*     */   private void initializeStrength(Random random) {
/*  93 */     int i = (random.nextFloat() < 0.04F) ? 5 : 3;
/*  94 */     setStrength(1 + random.nextInt(i));
/*     */   }
/*     */   
/*     */   public int getStrength() {
/*  98 */     return ((Integer)this.dataTracker.get(STRENGTH)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 103 */     super.writeCustomData(view);
/* 104 */     view.put("Variant", Variant.INDEX_CODEC, getVariant());
/* 105 */     view.putInt("Strength", getStrength());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 110 */     setStrength(view.getInt("Strength", 0));
/* 111 */     super.readCustomData(view);
/* 112 */     setVariant(view.read("Variant", Variant.INDEX_CODEC).orElse(Variant.DEFAULT));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 117 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/* 118 */     this.goalSelector.add(1, (Goal)new HorseBondWithPlayerGoal(this, 1.2D));
/* 119 */     this.goalSelector.add(2, (Goal)new FormCaravanGoal(this, 2.0999999046325684D));
/* 120 */     this.goalSelector.add(3, (Goal)new ProjectileAttackGoal(this, 1.25D, 40, 20.0F));
/* 121 */     this.goalSelector.add(3, (Goal)new EscapeDangerGoal(this, 1.2D));
/* 122 */     this.goalSelector.add(4, (Goal)new AnimalMateGoal(this, 1.0D));
/* 123 */     this.goalSelector.add(5, (Goal)new TemptGoal(this, 1.25D, stack -> stack.isIn(ItemTags.LLAMA_TEMPT_ITEMS), false));
/* 124 */     this.goalSelector.add(6, (Goal)new FollowParentGoal(this, 1.0D));
/* 125 */     this.goalSelector.add(7, (Goal)new WanderAroundFarGoal(this, 0.7D));
/* 126 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/* 127 */     this.goalSelector.add(9, (Goal)new LookAroundGoal((MobEntity)this));
/* 128 */     this.targetSelector.add(1, (Goal)new SpitRevengeGoal(this));
/* 129 */     this.targetSelector.add(2, (Goal)new ChaseWolvesGoal(this));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createLlamaAttributes() {
/* 133 */     return createAbstractDonkeyAttributes();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 138 */     super.initDataTracker(builder);
/* 139 */     builder.add(STRENGTH, Integer.valueOf(0));
/* 140 */     builder.add(VARIANT, Integer.valueOf(0));
/*     */   }
/*     */   
/*     */   public Variant getVariant() {
/* 144 */     return Variant.byIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 148 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.index));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 154 */     return (T)((type == DataComponentTypes.LLAMA_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 159 */     copyComponentFrom(from, DataComponentTypes.LLAMA_VARIANT);
/* 160 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 165 */     if (type == DataComponentTypes.LLAMA_VARIANT) {
/* 166 */       setVariant((Variant)castComponentValue(DataComponentTypes.LLAMA_VARIANT, value));
/* 167 */       return true;
/*     */     } 
/* 169 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 175 */     return stack.isIn(ItemTags.LLAMA_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean receiveFood(PlayerEntity player, ItemStack item) {
/* 180 */     int i = 0;
/* 181 */     int j = 0;
/* 182 */     float f = 0.0F;
/* 183 */     boolean bl = false;
/* 184 */     if (item.isOf(Items.WHEAT)) {
/* 185 */       i = 10;
/* 186 */       j = 3;
/* 187 */       f = 2.0F;
/* 188 */     } else if (item.isOf(Blocks.HAY_BLOCK.asItem())) {
/* 189 */       i = 90;
/* 190 */       j = 6;
/* 191 */       f = 10.0F;
/* 192 */       if (isTame() && getBreedingAge() == 0 && canEat()) {
/* 193 */         bl = true;
/* 194 */         lovePlayer(player);
/*     */       } 
/*     */     } 
/*     */     
/* 198 */     if (getHealth() < getMaxHealth() && f > 0.0F) {
/* 199 */       heal(f);
/* 200 */       bl = true;
/*     */     } 
/*     */     
/* 203 */     if (isBaby() && i > 0) {
/* 204 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), 0.0D, 0.0D, 0.0D);
/* 205 */       if (!(getWorld()).isClient) {
/* 206 */         growUp(i);
/* 207 */         bl = true;
/*     */       } 
/*     */     } 
/*     */     
/* 211 */     if (j > 0 && (bl || !isTame()) && getTemper() < getMaxTemper() && !(getWorld()).isClient) {
/* 212 */       addTemper(j);
/* 213 */       bl = true;
/*     */     } 
/*     */     
/* 216 */     if (bl && !isSilent()) {
/* 217 */       SoundEvent soundEvent = getEatSound();
/* 218 */       if (soundEvent != null) {
/* 219 */         getWorld().playSound(null, getX(), getY(), getZ(), getEatSound(), getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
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
/*     */     
/* 233 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isImmobile() {
/* 238 */     return (isDead() || isEatingGrass());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*     */     Variant variant;
/* 244 */     Random random = world.getRandom();
/* 245 */     initializeStrength(random);
/*     */     
/* 247 */     if (entityData instanceof LlamaData) {
/* 248 */       variant = ((LlamaData)entityData).variant;
/*     */     } else {
/* 250 */       variant = (Variant)Util.getRandom((Object[])Variant.values(), random);
/* 251 */       entityData = new LlamaData(variant);
/*     */     } 
/*     */     
/* 254 */     setVariant(variant);
/* 255 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldAmbientStand() {
/* 260 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAngrySound() {
/* 265 */     return SoundEvents.ENTITY_LLAMA_ANGRY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 270 */     return SoundEvents.ENTITY_LLAMA_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 275 */     return SoundEvents.ENTITY_LLAMA_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 280 */     return SoundEvents.ENTITY_LLAMA_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getEatSound() {
/* 286 */     return SoundEvents.ENTITY_LLAMA_EAT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 291 */     playSound(SoundEvents.ENTITY_LLAMA_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playAddChestSound() {
/* 296 */     playSound(SoundEvents.ENTITY_LLAMA_CHEST, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInventoryColumns() {
/* 301 */     return hasChest() ? getStrength() : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 306 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxTemper() {
/* 311 */     return 30;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/* 316 */     return (other != this && other instanceof LlamaEntity && canBreed() && ((LlamaEntity)other).canBreed());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LlamaEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 321 */     LlamaEntity llamaEntity = createChild();
/* 322 */     if (llamaEntity != null) {
/* 323 */       setChildAttributes(passiveEntity, llamaEntity);
/* 324 */       LlamaEntity llamaEntity2 = (LlamaEntity)passiveEntity;
/* 325 */       int i = this.random.nextInt(Math.max(getStrength(), llamaEntity2.getStrength())) + 1;
/* 326 */       if (this.random.nextFloat() < 0.03F) {
/* 327 */         i++;
/*     */       }
/*     */       
/* 330 */       llamaEntity.setStrength(i);
/* 331 */       llamaEntity.setVariant(this.random.nextBoolean() ? getVariant() : llamaEntity2.getVariant());
/*     */     } 
/*     */     
/* 334 */     return llamaEntity;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected LlamaEntity createChild() {
/* 339 */     return (LlamaEntity)EntityType.LLAMA.create(getWorld(), SpawnReason.BREEDING);
/*     */   }
/*     */   
/*     */   private void spitAt(LivingEntity target) {
/* 343 */     LlamaSpitEntity llamaSpitEntity = new LlamaSpitEntity(getWorld(), this);
/* 344 */     double d = target.getX() - getX();
/* 345 */     double e = target.getBodyY(0.3333333333333333D) - llamaSpitEntity.getY();
/* 346 */     double f = target.getZ() - getZ();
/* 347 */     double g = Math.sqrt(d * d + f * f) * 0.20000000298023224D;
/* 348 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 349 */       ProjectileEntity.spawnWithVelocity((ProjectileEntity)llamaSpitEntity, serverWorld, ItemStack.EMPTY, d, e + g, f, 1.5F, 10.0F); }
/*     */ 
/*     */     
/* 352 */     if (!isSilent()) {
/* 353 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_LLAMA_SPIT, getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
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
/* 366 */     this.spit = true;
/*     */   }
/*     */   
/*     */   void setSpit(boolean spit) {
/* 370 */     this.spit = spit;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 375 */     int i = computeFallDamage(fallDistance, damagePerDistance);
/* 376 */     if (i <= 0) {
/* 377 */       return false;
/*     */     }
/* 379 */     if (fallDistance >= 6.0D) {
/* 380 */       serverDamage(damageSource, i);
/* 381 */       handleFallDamageForPassengers(fallDistance, damagePerDistance, damageSource);
/*     */     } 
/*     */     
/* 384 */     playBlockFallSound();
/* 385 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stopFollowing() {
/* 390 */     if (this.following != null) {
/* 391 */       this.following.follower = null;
/*     */     }
/*     */     
/* 394 */     this.following = null;
/*     */   }
/*     */   
/*     */   public void follow(LlamaEntity llama) {
/* 398 */     this.following = llama;
/* 399 */     this.following.follower = this;
/*     */   }
/*     */   
/*     */   public boolean hasFollower() {
/* 403 */     return (this.follower != null);
/*     */   }
/*     */   
/*     */   public boolean isFollowing() {
/* 407 */     return (this.following != null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LlamaEntity getFollowing() {
/* 412 */     return this.following;
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getFollowLeashSpeed() {
/* 417 */     return 2.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseQuadLeashAttachmentPoint() {
/* 422 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void walkToParent(ServerWorld world) {
/* 427 */     if (!isFollowing() && isBaby()) {
/* 428 */       super.walkToParent(world);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean eatsGrass() {
/* 434 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 439 */     spitAt(target);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 444 */     return new Vec3d(0.0D, 0.75D * getStandingEyeHeight(), getWidth() * 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 449 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 454 */     return getPassengerAttachmentPos((Entity)this, passenger, dimensions.attachments());
/*     */   }
/*     */   
/*     */   private static class ChaseWolvesGoal extends ActiveTargetGoal<WolfEntity> {
/*     */     public ChaseWolvesGoal(LlamaEntity llama) {
/* 459 */       super((MobEntity)llama, WolfEntity.class, 16, false, true, (wolf, world) -> !((WolfEntity)wolf).isTamed());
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
/*     */     protected double getFollowRange()
/*     */     {
/* 525 */       return super.getFollowRange() * 0.25D; } } private static class LlamaData extends PassiveEntity.PassiveData { public final LlamaEntity.Variant variant; LlamaData(LlamaEntity.Variant variant) { super(true); this.variant = variant; } } private static class SpitRevengeGoal extends RevengeGoal { public SpitRevengeGoal(LlamaEntity llama) { super(llama, new Class[0]); } public boolean shouldContinue() { MobEntity mobEntity = this.mob; if (mobEntity instanceof LlamaEntity) { LlamaEntity llamaEntity = (LlamaEntity)mobEntity; if (llamaEntity.spit) { llamaEntity.setSpit(false); return false; }  }  return super.shouldContinue(); } } public enum Variant implements StringIdentifiable { public String asString() { return this.id; }
/*     */ 
/*     */     
/*     */     CREAMY(0, "creamy"),
/*     */     WHITE(1, "white"),
/*     */     BROWN(2, "brown"),
/*     */     GRAY(3, "gray");
/*     */     public static final Variant DEFAULT = CREAMY;
/*     */     private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.CLAMP);
/*     */     public static final Codec<Variant> CODEC = (Codec<Variant>)StringIdentifiable.createCodec(Variant::values);
/*     */     @Deprecated
/*     */     public static final Codec<Variant> INDEX_CODEC = Codec.INT.xmap(INDEX_MAPPER::apply, Variant::getIndex);
/*     */     public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex);
/*     */     final int index;
/*     */     private final String id;
/*     */     
/*     */     Variant(int index, String id) {
/*     */       this.index = index;
/*     */       this.id = id;
/*     */     }
/*     */     
/*     */     public int getIndex() {
/*     */       return this.index;
/*     */     }
/*     */     
/*     */     public static Variant byIndex(int index) {
/*     */       return INDEX_MAPPER.apply(index);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\LlamaEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */