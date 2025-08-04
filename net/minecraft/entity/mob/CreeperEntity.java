/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import net.minecraft.entity.AreaEffectCloudEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.CreeperIgniteGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.passive.CatEntity;
/*     */ import net.minecraft.entity.passive.OcelotEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreeperEntity
/*     */   extends HostileEntity
/*     */ {
/*     */   private static final TrackedData<Integer> FUSE_SPEED = DataTracker.registerData(CreeperEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Boolean> CHARGED = DataTracker.registerData(CreeperEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> IGNITED = DataTracker.registerData(CreeperEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_CHARGED = false;
/*     */   private static final boolean DEFAULT_IGNITED = false;
/*     */   private static final short DEFAULT_FUSE = 30;
/*     */   
/*     */   public CreeperEntity(EntityType<? extends CreeperEntity> entityType, World world) {
/*  59 */     super((EntityType)entityType, world); this.fuseTime = 30; this.explosionRadius = 3;
/*     */   }
/*     */   private static final byte DEFAULT_EXPLOSION_RADIUS = 3; private int lastFuseTime; private int currentFuseTime; private int fuseTime; private int explosionRadius; private int headsDropped;
/*     */   
/*     */   protected void initGoals() {
/*  64 */     this.goalSelector.add(1, (Goal)new SwimGoal(this));
/*  65 */     this.goalSelector.add(2, (Goal)new CreeperIgniteGoal(this));
/*  66 */     this.goalSelector.add(3, (Goal)new FleeEntityGoal(this, OcelotEntity.class, 6.0F, 1.0D, 1.2D));
/*  67 */     this.goalSelector.add(3, (Goal)new FleeEntityGoal(this, CatEntity.class, 6.0F, 1.0D, 1.2D));
/*  68 */     this.goalSelector.add(4, (Goal)new MeleeAttackGoal(this, 1.0D, false));
/*  69 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal(this, 0.8D));
/*  70 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  71 */     this.goalSelector.add(6, (Goal)new LookAroundGoal(this));
/*  72 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*  73 */     this.targetSelector.add(2, (Goal)new RevengeGoal(this, new Class[0]));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createCreeperAttributes() {
/*  77 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSafeFallDistance() {
/*  82 */     return (getTarget() == null) ? getSafeFallDistance(0.0F) : getSafeFallDistance(getHealth() - 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/*  87 */     boolean bl = super.handleFallDamage(fallDistance, damagePerDistance, damageSource);
/*  88 */     this.currentFuseTime += (int)(fallDistance * 1.5D);
/*  89 */     if (this.currentFuseTime > this.fuseTime - 5) {
/*  90 */       this.currentFuseTime = this.fuseTime - 5;
/*     */     }
/*     */     
/*  93 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  98 */     super.initDataTracker(builder);
/*  99 */     builder.add(FUSE_SPEED, Integer.valueOf(-1));
/* 100 */     builder.add(CHARGED, Boolean.valueOf(false));
/* 101 */     builder.add(IGNITED, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 106 */     super.writeCustomData(view);
/* 107 */     view.putBoolean("powered", isCharged());
/* 108 */     view.putShort("Fuse", (short)this.fuseTime);
/* 109 */     view.putByte("ExplosionRadius", (byte)this.explosionRadius);
/* 110 */     view.putBoolean("ignited", isIgnited());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 115 */     super.readCustomData(view);
/* 116 */     this.dataTracker.set(CHARGED, Boolean.valueOf(view.getBoolean("powered", false)));
/* 117 */     this.fuseTime = view.getShort("Fuse", (short)30);
/* 118 */     this.explosionRadius = view.getByte("ExplosionRadius", (byte)3);
/* 119 */     if (view.getBoolean("ignited", false)) {
/* 120 */       ignite();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 126 */     if (isAlive()) {
/* 127 */       this.lastFuseTime = this.currentFuseTime;
/* 128 */       if (isIgnited()) {
/* 129 */         setFuseSpeed(1);
/*     */       }
/*     */       
/* 132 */       int i = getFuseSpeed();
/* 133 */       if (i > 0 && this.currentFuseTime == 0) {
/* 134 */         playSound(SoundEvents.ENTITY_CREEPER_PRIMED, 1.0F, 0.5F);
/* 135 */         emitGameEvent((RegistryEntry)GameEvent.PRIME_FUSE);
/*     */       } 
/*     */       
/* 138 */       this.currentFuseTime += i;
/* 139 */       if (this.currentFuseTime < 0) {
/* 140 */         this.currentFuseTime = 0;
/*     */       }
/*     */       
/* 143 */       if (this.currentFuseTime >= this.fuseTime) {
/* 144 */         this.currentFuseTime = this.fuseTime;
/* 145 */         explode();
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTarget(@Nullable LivingEntity target) {
/* 154 */     if (target instanceof net.minecraft.entity.passive.GoatEntity)
/* 155 */       return;  super.setTarget(target);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 161 */     return SoundEvents.ENTITY_CREEPER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 166 */     return SoundEvents.ENTITY_CREEPER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 171 */     super.dropEquipment(world, source, causedByPlayer);
/* 172 */     Entity entity = source.getAttacker();
/* 173 */     if (entity != this && entity instanceof CreeperEntity) { CreeperEntity creeperEntity = (CreeperEntity)entity; if (creeperEntity.shouldDropHead()) {
/* 174 */         creeperEntity.onHeadDropped();
/* 175 */         dropItem(world, (ItemConvertible)Items.CREEPER_HEAD);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 181 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isCharged() {
/* 185 */     return ((Boolean)this.dataTracker.get(CHARGED)).booleanValue();
/*     */   }
/*     */   
/*     */   public float getLerpedFuseTime(float tickProgress) {
/* 189 */     return MathHelper.lerp(tickProgress, this.lastFuseTime, this.currentFuseTime) / (this.fuseTime - 2);
/*     */   }
/*     */   
/*     */   public int getFuseSpeed() {
/* 193 */     return ((Integer)this.dataTracker.get(FUSE_SPEED)).intValue();
/*     */   }
/*     */   
/*     */   public void setFuseSpeed(int fuseSpeed) {
/* 197 */     this.dataTracker.set(FUSE_SPEED, Integer.valueOf(fuseSpeed));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/* 202 */     super.onStruckByLightning(world, lightning);
/* 203 */     this.dataTracker.set(CHARGED, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 208 */     ItemStack itemStack = player.getStackInHand(hand);
/* 209 */     if (itemStack.isIn(ItemTags.CREEPER_IGNITERS)) {
/* 210 */       SoundEvent soundEvent = itemStack.isOf(Items.FIRE_CHARGE) ? SoundEvents.ITEM_FIRECHARGE_USE : SoundEvents.ITEM_FLINTANDSTEEL_USE;
/* 211 */       getWorld().playSound((Entity)player, getX(), getY(), getZ(), soundEvent, getSoundCategory(), 1.0F, this.random.nextFloat() * 0.4F + 0.8F);
/* 212 */       if (!(getWorld()).isClient) {
/* 213 */         ignite();
/* 214 */         if (!itemStack.isDamageable()) {
/* 215 */           itemStack.decrement(1);
/*     */         } else {
/* 217 */           itemStack.damage(1, (LivingEntity)player, getSlotForHand(hand));
/*     */         } 
/*     */       } 
/*     */       
/* 221 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 223 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */   
/*     */   private void explode() {
/* 228 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 229 */       float f = isCharged() ? 2.0F : 1.0F;
/* 230 */       this.dead = true;
/* 231 */       serverWorld.createExplosion((Entity)this, getX(), getY(), getZ(), this.explosionRadius * f, World.ExplosionSourceType.MOB);
/* 232 */       spawnEffectsCloud();
/* 233 */       onRemoval(serverWorld, Entity.RemovalReason.KILLED);
/* 234 */       discard(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void spawnEffectsCloud() {
/* 239 */     Collection<StatusEffectInstance> collection = getStatusEffects();
/* 240 */     if (!collection.isEmpty()) {
/* 241 */       AreaEffectCloudEntity areaEffectCloudEntity = new AreaEffectCloudEntity(getWorld(), getX(), getY(), getZ());
/* 242 */       areaEffectCloudEntity.setRadius(2.5F);
/* 243 */       areaEffectCloudEntity.setRadiusOnUse(-0.5F);
/* 244 */       areaEffectCloudEntity.setWaitTime(10);
/* 245 */       areaEffectCloudEntity.setDuration(300);
/* 246 */       areaEffectCloudEntity.setPotionDurationScale(0.25F);
/* 247 */       areaEffectCloudEntity.setRadiusGrowth(-areaEffectCloudEntity.getRadius() / areaEffectCloudEntity.getDuration());
/*     */       
/* 249 */       for (StatusEffectInstance statusEffectInstance : collection) {
/* 250 */         areaEffectCloudEntity.addEffect(new StatusEffectInstance(statusEffectInstance));
/*     */       }
/*     */       
/* 253 */       getWorld().spawnEntity((Entity)areaEffectCloudEntity);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isIgnited() {
/* 258 */     return ((Boolean)this.dataTracker.get(IGNITED)).booleanValue();
/*     */   }
/*     */   
/*     */   public void ignite() {
/* 262 */     this.dataTracker.set(IGNITED, Boolean.valueOf(true));
/*     */   }
/*     */   
/*     */   public boolean shouldDropHead() {
/* 266 */     return (isCharged() && this.headsDropped < 1);
/*     */   }
/*     */   
/*     */   public void onHeadDropped() {
/* 270 */     this.headsDropped++;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\CreeperEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */