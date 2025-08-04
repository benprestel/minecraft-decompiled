/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.goal.DisableableFollowTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RaidGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class WitchEntity
/*     */   extends RaiderEntity implements RangedAttackMob {
/*     */   private static final Identifier DRINKING_SPEED_PENALTY_MODIFIER_ID = Identifier.ofVanilla("drinking");
/*     */   private static final EntityAttributeModifier DRINKING_SPEED_PENALTY_MODIFIER = new EntityAttributeModifier(DRINKING_SPEED_PENALTY_MODIFIER_ID, -0.25D, EntityAttributeModifier.Operation.ADD_VALUE);
/*     */   private static final TrackedData<Boolean> DRINKING = DataTracker.registerData(WitchEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private int drinkTimeLeft;
/*     */   private RaidGoal<RaiderEntity> raidGoal;
/*     */   private DisableableFollowTargetGoal<PlayerEntity> attackPlayerGoal;
/*     */   
/*     */   public WitchEntity(EntityType<? extends WitchEntity> entityType, World world) {
/*  58 */     super(entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  63 */     super.initGoals();
/*  64 */     this.raidGoal = new RaidGoal(this, RaiderEntity.class, true, (target, world) -> (hasActiveRaid() && target.getType() != EntityType.WITCH));
/*  65 */     this.attackPlayerGoal = new DisableableFollowTargetGoal(this, PlayerEntity.class, 10, true, false, null);
/*  66 */     this.goalSelector.add(1, (Goal)new SwimGoal((MobEntity)this));
/*  67 */     this.goalSelector.add(2, (Goal)new ProjectileAttackGoal(this, 1.0D, 60, 10.0F));
/*  68 */     this.goalSelector.add(2, (Goal)new WanderAroundFarGoal((PathAwareEntity)this, 1.0D));
/*  69 */     this.goalSelector.add(3, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/*  70 */     this.goalSelector.add(3, (Goal)new LookAroundGoal((MobEntity)this));
/*  71 */     this.targetSelector.add(1, (Goal)new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class }));
/*  72 */     this.targetSelector.add(2, (Goal)this.raidGoal);
/*  73 */     this.targetSelector.add(3, (Goal)this.attackPlayerGoal);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  78 */     super.initDataTracker(builder);
/*  79 */     builder.add(DRINKING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  84 */     return SoundEvents.ENTITY_WITCH_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  89 */     return SoundEvents.ENTITY_WITCH_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  94 */     return SoundEvents.ENTITY_WITCH_DEATH;
/*     */   }
/*     */   
/*     */   public void setDrinking(boolean drinking) {
/*  98 */     getDataTracker().set(DRINKING, Boolean.valueOf(drinking));
/*     */   }
/*     */   
/*     */   public boolean isDrinking() {
/* 102 */     return ((Boolean)getDataTracker().get(DRINKING)).booleanValue();
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createWitchAttributes() {
/* 106 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 26.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 111 */     if (!(getWorld()).isClient && isAlive()) {
/* 112 */       this.raidGoal.decreaseCooldown();
/* 113 */       if (this.raidGoal.getCooldown() <= 0) {
/* 114 */         this.attackPlayerGoal.setEnabled(true);
/*     */       } else {
/* 116 */         this.attackPlayerGoal.setEnabled(false);
/*     */       } 
/*     */       
/* 119 */       if (isDrinking()) {
/* 120 */         if (this.drinkTimeLeft-- <= 0) {
/* 121 */           setDrinking(false);
/* 122 */           ItemStack itemStack = getMainHandStack();
/* 123 */           equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 124 */           PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
/* 125 */           if (itemStack.isOf(Items.POTION) && potionContentsComponent != null) {
/* 126 */             potionContentsComponent.forEachEffect(this::addStatusEffect, ((Float)itemStack.getOrDefault(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(1.0F))).floatValue());
/*     */           }
/*     */           
/* 129 */           emitGameEvent((RegistryEntry)GameEvent.DRINK);
/* 130 */           getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).removeModifier(DRINKING_SPEED_PENALTY_MODIFIER.id());
/*     */         } 
/*     */       } else {
/* 133 */         RegistryEntry<Potion> registryEntry = null;
/* 134 */         if (this.random.nextFloat() < 0.15F && isSubmergedIn(FluidTags.WATER) && !hasStatusEffect(StatusEffects.WATER_BREATHING)) {
/* 135 */           registryEntry = Potions.WATER_BREATHING;
/* 136 */         } else if (this.random.nextFloat() < 0.15F && (isOnFire() || (getRecentDamageSource() != null && getRecentDamageSource().isIn(DamageTypeTags.IS_FIRE))) && !hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) {
/*     */ 
/*     */           
/* 139 */           registryEntry = Potions.FIRE_RESISTANCE;
/* 140 */         } else if (this.random.nextFloat() < 0.05F && getHealth() < getMaxHealth()) {
/* 141 */           registryEntry = Potions.HEALING;
/* 142 */         } else if (this.random.nextFloat() < 0.5F && getTarget() != null && !hasStatusEffect(StatusEffects.SPEED) && getTarget().squaredDistanceTo((Entity)this) > 121.0D) {
/*     */ 
/*     */ 
/*     */           
/* 146 */           registryEntry = Potions.SWIFTNESS;
/*     */         } 
/*     */         
/* 149 */         if (registryEntry != null) {
/* 150 */           equipStack(EquipmentSlot.MAINHAND, PotionContentsComponent.createStack(Items.POTION, registryEntry));
/* 151 */           this.drinkTimeLeft = getMainHandStack().getMaxUseTime((LivingEntity)this);
/* 152 */           setDrinking(true);
/* 153 */           if (!isSilent()) {
/* 154 */             getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_WITCH_DRINK, getSoundCategory(), 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 160 */           EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 161 */           entityAttributeInstance.removeModifier(DRINKING_SPEED_PENALTY_MODIFIER_ID);
/* 162 */           entityAttributeInstance.addTemporaryModifier(DRINKING_SPEED_PENALTY_MODIFIER);
/*     */         } 
/*     */       } 
/*     */       
/* 166 */       if (this.random.nextFloat() < 7.5E-4F) {
/* 167 */         getWorld().sendEntityStatus((Entity)this, (byte)15);
/*     */       }
/*     */     } 
/*     */     
/* 171 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/* 176 */     return SoundEvents.ENTITY_WITCH_CELEBRATE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 181 */     if (status == 15) {
/* 182 */       for (int i = 0; i < this.random.nextInt(35) + 10; i++) {
/* 183 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.WITCH, getX() + this.random.nextGaussian() * 0.12999999523162842D, (getBoundingBox()).maxY + 0.5D + this.random.nextGaussian() * 0.12999999523162842D, getZ() + this.random.nextGaussian() * 0.12999999523162842D, 0.0D, 0.0D, 0.0D);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 195 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected float modifyAppliedDamage(DamageSource source, float amount) {
/* 201 */     amount = super.modifyAppliedDamage(source, amount);
/* 202 */     if (source.getAttacker() == this) {
/* 203 */       amount = 0.0F;
/*     */     }
/*     */     
/* 206 */     if (source.isIn(DamageTypeTags.WITCH_RESISTANT_TO)) {
/* 207 */       amount *= 0.15F;
/*     */     }
/*     */     
/* 210 */     return amount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 215 */     if (isDrinking())
/* 216 */       return;  Vec3d vec3d = target.getVelocity();
/* 217 */     double d = target.getX() + vec3d.x - getX();
/* 218 */     double e = target.getEyeY() - 1.100000023841858D - getY();
/* 219 */     double f = target.getZ() + vec3d.z - getZ();
/* 220 */     double g = Math.sqrt(d * d + f * f);
/* 221 */     RegistryEntry<Potion> registryEntry = Potions.HARMING;
/* 222 */     if (target instanceof RaiderEntity) {
/* 223 */       if (target.getHealth() <= 4.0F) {
/* 224 */         registryEntry = Potions.HEALING;
/*     */       } else {
/* 226 */         registryEntry = Potions.REGENERATION;
/*     */       } 
/*     */       
/* 229 */       setTarget(null);
/* 230 */     } else if (g >= 8.0D && !target.hasStatusEffect(StatusEffects.SLOWNESS)) {
/* 231 */       registryEntry = Potions.SLOWNESS;
/* 232 */     } else if (target.getHealth() >= 8.0F && !target.hasStatusEffect(StatusEffects.POISON)) {
/* 233 */       registryEntry = Potions.POISON;
/* 234 */     } else if (g <= 3.0D && !target.hasStatusEffect(StatusEffects.WEAKNESS) && this.random.nextFloat() < 0.25F) {
/* 235 */       registryEntry = Potions.WEAKNESS;
/*     */     } 
/*     */     
/* 238 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 239 */       ItemStack itemStack = PotionContentsComponent.createStack(Items.SPLASH_POTION, registryEntry);
/* 240 */       ProjectileEntity.spawnWithVelocity(net.minecraft.entity.projectile.thrown.SplashPotionEntity::new, serverWorld, itemStack, (LivingEntity)this, d, e + g * 0.2D, f, 0.75F, 8.0F); }
/*     */ 
/*     */     
/* 243 */     if (!isSilent()) {
/* 244 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_WITCH_THROW, getSoundCategory(), 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canLead() {
/* 258 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\WitchEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */