/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class AreaEffectCloudEntity
/*     */   extends Entity
/*     */   implements Ownable
/*     */ {
/*     */   private static final int field_29972 = 5;
/*     */   private static final TrackedData<Float> RADIUS = DataTracker.registerData(AreaEffectCloudEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Boolean> WAITING = DataTracker.registerData(AreaEffectCloudEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<ParticleEffect> PARTICLE = DataTracker.registerData(AreaEffectCloudEntity.class, TrackedDataHandlerRegistry.PARTICLE);
/*     */   private static final float MAX_RADIUS = 32.0F;
/*     */   private static final int field_57566 = 0;
/*     */   private static final int field_57567 = 0;
/*     */   private static final float DEFAULT_RADIUS_ON_USE = 0.0F;
/*     */   private static final float DEFAULT_RADIUS_GROWTH = 0.0F;
/*     */   private static final float field_57570 = 1.0F;
/*     */   private static final float field_40730 = 0.5F;
/*     */   private static final float DEFAULT_RADIUS = 3.0F;
/*     */   public static final float field_40732 = 6.0F;
/*     */   public static final float field_40733 = 0.5F;
/*     */   public static final int DEFAULT_DURATION = -1;
/*     */   
/*     */   public AreaEffectCloudEntity(EntityType<? extends AreaEffectCloudEntity> entityType, World world) {
/*  63 */     super(entityType, world); this.potionContentsComponent = PotionContentsComponent.DEFAULT; this.potionDurationScale = 1.0F; this.affectedEntities = Maps.newHashMap(); this.duration = -1; this.waitTime = 20; this.reapplicationDelay = 20; this.durationOnUse = 0; this.radiusOnUse = 0.0F; this.radiusGrowth = 0.0F;
/*  64 */     this.noClip = true;
/*     */   } public static final int field_57565 = 600; private static final int DEFAULT_WAIT_TIME = 20; private static final int DEFAULT_REAPPLICATION_DELAY = 20; private static final TintedParticleEffect DEFAULT_PARTICLE_EFFECT = TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, -1); @Nullable
/*     */   private ParticleEffect customParticle; private PotionContentsComponent potionContentsComponent; private float potionDurationScale; private final Map<Entity, Integer> affectedEntities; private int duration; private int waitTime; private int reapplicationDelay; private int durationOnUse; private float radiusOnUse; private float radiusGrowth; @Nullable
/*     */   private LazyEntityReference<LivingEntity> owner; public AreaEffectCloudEntity(World world, double x, double y, double z) {
/*  68 */     this(EntityType.AREA_EFFECT_CLOUD, world);
/*  69 */     setPosition(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  74 */     builder.add(RADIUS, Float.valueOf(3.0F));
/*  75 */     builder.add(WAITING, Boolean.valueOf(false));
/*  76 */     builder.add(PARTICLE, DEFAULT_PARTICLE_EFFECT);
/*     */   }
/*     */   
/*     */   public void setRadius(float radius) {
/*  80 */     if (!(getWorld()).isClient) {
/*  81 */       getDataTracker().set(RADIUS, Float.valueOf(MathHelper.clamp(radius, 0.0F, 32.0F)));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateDimensions() {
/*  87 */     double d = getX();
/*  88 */     double e = getY();
/*  89 */     double f = getZ();
/*  90 */     super.calculateDimensions();
/*  91 */     setPosition(d, e, f);
/*     */   }
/*     */   
/*     */   public float getRadius() {
/*  95 */     return ((Float)getDataTracker().get(RADIUS)).floatValue();
/*     */   }
/*     */   
/*     */   public void setPotionContents(PotionContentsComponent potionContentsComponent) {
/*  99 */     this.potionContentsComponent = potionContentsComponent;
/* 100 */     updateParticle();
/*     */   }
/*     */   
/*     */   public void setParticleType(@Nullable ParticleEffect customParticle) {
/* 104 */     this.customParticle = customParticle;
/* 105 */     updateParticle();
/*     */   }
/*     */   
/*     */   public void setPotionDurationScale(float potionDurationScale) {
/* 109 */     this.potionDurationScale = potionDurationScale;
/*     */   }
/*     */   
/*     */   private void updateParticle() {
/* 113 */     if (this.customParticle != null) {
/* 114 */       this.dataTracker.set(PARTICLE, this.customParticle);
/*     */     } else {
/* 116 */       int i = ColorHelper.fullAlpha(this.potionContentsComponent.getColor());
/* 117 */       this.dataTracker.set(PARTICLE, TintedParticleEffect.create(DEFAULT_PARTICLE_EFFECT.getType(), i));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addEffect(StatusEffectInstance effect) {
/* 122 */     setPotionContents(this.potionContentsComponent.with(effect));
/*     */   }
/*     */   
/*     */   public ParticleEffect getParticleType() {
/* 126 */     return (ParticleEffect)getDataTracker().get(PARTICLE);
/*     */   }
/*     */   
/*     */   protected void setWaiting(boolean waiting) {
/* 130 */     getDataTracker().set(WAITING, Boolean.valueOf(waiting));
/*     */   }
/*     */   
/*     */   public boolean isWaiting() {
/* 134 */     return ((Boolean)getDataTracker().get(WAITING)).booleanValue();
/*     */   }
/*     */   
/*     */   public int getDuration() {
/* 138 */     return this.duration;
/*     */   }
/*     */   
/*     */   public void setDuration(int duration) {
/* 142 */     this.duration = duration;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 147 */     super.tick();
/* 148 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 149 */       serverTick(serverWorld); }
/*     */     else
/* 151 */     { clientTick(); }
/*     */   
/*     */   } private void clientTick() {
/*     */     int i;
/*     */     float g;
/* 156 */     boolean bl = isWaiting();
/* 157 */     float f = getRadius();
/* 158 */     if (bl && this.random.nextBoolean())
/* 159 */       return;  ParticleEffect particleEffect = getParticleType();
/*     */ 
/*     */     
/* 162 */     if (bl) {
/* 163 */       i = 2;
/* 164 */       g = 0.2F;
/*     */     } else {
/* 166 */       i = MathHelper.ceil(3.1415927F * f * f);
/* 167 */       g = f;
/*     */     } 
/*     */     
/* 170 */     for (int j = 0; j < i; j++) {
/* 171 */       float h = this.random.nextFloat() * 6.2831855F;
/* 172 */       float k = MathHelper.sqrt(this.random.nextFloat()) * g;
/* 173 */       double d = getX() + (MathHelper.cos(h) * k);
/* 174 */       double e = getY();
/* 175 */       double l = getZ() + (MathHelper.sin(h) * k);
/* 176 */       if (particleEffect.getType() == ParticleTypes.ENTITY_EFFECT) {
/* 177 */         if (bl && this.random.nextBoolean()) {
/* 178 */           getWorld().addImportantParticleClient((ParticleEffect)DEFAULT_PARTICLE_EFFECT, d, e, l, 0.0D, 0.0D, 0.0D);
/*     */         } else {
/* 180 */           getWorld().addImportantParticleClient(particleEffect, d, e, l, 0.0D, 0.0D, 0.0D);
/*     */         } 
/* 182 */       } else if (bl) {
/* 183 */         getWorld().addImportantParticleClient(particleEffect, d, e, l, 0.0D, 0.0D, 0.0D);
/*     */       } else {
/* 185 */         getWorld().addImportantParticleClient(particleEffect, d, e, l, (0.5D - this.random.nextDouble()) * 0.15D, 0.009999999776482582D, (0.5D - this.random.nextDouble()) * 0.15D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void serverTick(ServerWorld world) {
/* 193 */     if (this.duration != -1 && this.age - this.waitTime >= this.duration) {
/* 194 */       discard(); return;
/*     */     } 
/* 196 */     boolean bl = isWaiting();
/* 197 */     boolean bl2 = (this.age < this.waitTime);
/* 198 */     if (bl != bl2) {
/* 199 */       setWaiting(bl2);
/*     */     }
/*     */     
/* 202 */     if (bl2)
/* 203 */       return;  float f = getRadius();
/* 204 */     if (this.radiusGrowth != 0.0F) {
/* 205 */       f += this.radiusGrowth;
/* 206 */       if (f < 0.5F) {
/* 207 */         discard();
/*     */         
/*     */         return;
/*     */       } 
/* 211 */       setRadius(f);
/*     */     } 
/*     */     
/* 214 */     if (this.age % 5 == 0) {
/* 215 */       this.affectedEntities.entrySet().removeIf(entity -> (this.age >= ((Integer)entity.getValue()).intValue()));
/* 216 */       if (!this.potionContentsComponent.hasEffects()) {
/* 217 */         this.affectedEntities.clear();
/*     */       } else {
/* 219 */         List<StatusEffectInstance> list = new ArrayList<>();
/* 220 */         Objects.requireNonNull(list); this.potionContentsComponent.forEachEffect(list::add, this.potionDurationScale);
/* 221 */         List<LivingEntity> list2 = getWorld().getNonSpectatingEntities(LivingEntity.class, getBoundingBox());
/* 222 */         if (!list2.isEmpty()) {
/* 223 */           for (LivingEntity livingEntity : list2) {
/* 224 */             Objects.requireNonNull(livingEntity); if (this.affectedEntities.containsKey(livingEntity) || !livingEntity.isAffectedBySplashPotions() || list.stream().noneMatch(livingEntity::canHaveStatusEffect)) {
/*     */               continue;
/*     */             }
/* 227 */             double d = livingEntity.getX() - getX();
/* 228 */             double e = livingEntity.getZ() - getZ();
/* 229 */             double g = d * d + e * e;
/* 230 */             if (g <= (f * f)) {
/* 231 */               this.affectedEntities.put(livingEntity, Integer.valueOf(this.age + this.reapplicationDelay));
/*     */               
/* 233 */               for (StatusEffectInstance statusEffectInstance : list) {
/* 234 */                 if (((StatusEffect)statusEffectInstance.getEffectType().value()).isInstant()) {
/* 235 */                   ((StatusEffect)statusEffectInstance.getEffectType().value()).applyInstantEffect(world, this, getOwner(), livingEntity, statusEffectInstance.getAmplifier(), 0.5D);
/*     */                   
/*     */                   continue;
/*     */                 } 
/* 239 */                 livingEntity.addStatusEffect(new StatusEffectInstance(statusEffectInstance), this);
/*     */               } 
/*     */ 
/*     */               
/* 243 */               if (this.radiusOnUse != 0.0F) {
/* 244 */                 f += this.radiusOnUse;
/* 245 */                 if (f < 0.5F) {
/* 246 */                   discard();
/*     */                   
/*     */                   return;
/*     */                 } 
/* 250 */                 setRadius(f);
/*     */               } 
/*     */               
/* 253 */               if (this.durationOnUse != 0 && this.duration != -1) {
/* 254 */                 this.duration += this.durationOnUse;
/* 255 */                 if (this.duration <= 0) {
/* 256 */                   discard();
/*     */                   return;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getRadiusOnUse() {
/* 271 */     return this.radiusOnUse;
/*     */   }
/*     */   
/*     */   public void setRadiusOnUse(float radiusOnUse) {
/* 275 */     this.radiusOnUse = radiusOnUse;
/*     */   }
/*     */   
/*     */   public float getRadiusGrowth() {
/* 279 */     return this.radiusGrowth;
/*     */   }
/*     */   
/*     */   public void setRadiusGrowth(float radiusGrowth) {
/* 283 */     this.radiusGrowth = radiusGrowth;
/*     */   }
/*     */   
/*     */   public int getDurationOnUse() {
/* 287 */     return this.durationOnUse;
/*     */   }
/*     */   
/*     */   public void setDurationOnUse(int durationOnUse) {
/* 291 */     this.durationOnUse = durationOnUse;
/*     */   }
/*     */   
/*     */   public int getWaitTime() {
/* 295 */     return this.waitTime;
/*     */   }
/*     */   
/*     */   public void setWaitTime(int waitTime) {
/* 299 */     this.waitTime = waitTime;
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable LivingEntity owner) {
/* 303 */     this.owner = (owner != null) ? new LazyEntityReference<>(owner) : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getOwner() {
/* 308 */     return LazyEntityReference.<LivingEntity>resolve(this.owner, (EntityQueriable<? super LivingEntity>)getWorld(), LivingEntity.class);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 313 */     this.age = view.getInt("Age", 0);
/* 314 */     this.duration = view.getInt("Duration", -1);
/* 315 */     this.waitTime = view.getInt("WaitTime", 20);
/* 316 */     this.reapplicationDelay = view.getInt("ReapplicationDelay", 20);
/* 317 */     this.durationOnUse = view.getInt("DurationOnUse", 0);
/* 318 */     this.radiusOnUse = view.getFloat("RadiusOnUse", 0.0F);
/* 319 */     this.radiusGrowth = view.getFloat("RadiusPerTick", 0.0F);
/* 320 */     setRadius(view.getFloat("Radius", 3.0F));
/* 321 */     this.owner = LazyEntityReference.fromData(view, "Owner");
/* 322 */     setParticleType(view.read("custom_particle", ParticleTypes.TYPE_CODEC).orElse(null));
/* 323 */     setPotionContents(view.read("potion_contents", PotionContentsComponent.CODEC).orElse(PotionContentsComponent.DEFAULT));
/* 324 */     this.potionDurationScale = view.getFloat("potion_duration_scale", 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 329 */     view.putInt("Age", this.age);
/* 330 */     view.putInt("Duration", this.duration);
/* 331 */     view.putInt("WaitTime", this.waitTime);
/* 332 */     view.putInt("ReapplicationDelay", this.reapplicationDelay);
/* 333 */     view.putInt("DurationOnUse", this.durationOnUse);
/* 334 */     view.putFloat("RadiusOnUse", this.radiusOnUse);
/* 335 */     view.putFloat("RadiusPerTick", this.radiusGrowth);
/* 336 */     view.putFloat("Radius", getRadius());
/* 337 */     view.putNullable("custom_particle", ParticleTypes.TYPE_CODEC, this.customParticle);
/* 338 */     LazyEntityReference.writeData(this.owner, view, "Owner");
/* 339 */     if (!this.potionContentsComponent.equals(PotionContentsComponent.DEFAULT)) {
/* 340 */       view.put("potion_contents", PotionContentsComponent.CODEC, this.potionContentsComponent);
/*     */     }
/*     */     
/* 343 */     if (this.potionDurationScale != 1.0F) {
/* 344 */       view.putFloat("potion_duration_scale", this.potionDurationScale);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 350 */     if (RADIUS.equals(data)) {
/* 351 */       calculateDimensions();
/*     */     }
/*     */     
/* 354 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public PistonBehavior getPistonBehavior() {
/* 359 */     return PistonBehavior.IGNORE;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getDimensions(EntityPose pose) {
/* 364 */     return EntityDimensions.changing(getRadius() * 2.0F, 0.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 369 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 375 */     if (type == DataComponentTypes.POTION_CONTENTS) {
/* 376 */       return castComponentValue((ComponentType)type, this.potionContentsComponent);
/*     */     }
/* 378 */     return (type == DataComponentTypes.POTION_DURATION_SCALE) ? castComponentValue((ComponentType)type, Float.valueOf(this.potionDurationScale)) : super.get(type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 384 */     copyComponentFrom(from, DataComponentTypes.POTION_CONTENTS);
/* 385 */     copyComponentFrom(from, DataComponentTypes.POTION_DURATION_SCALE);
/* 386 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 391 */     if (type == DataComponentTypes.POTION_CONTENTS) {
/* 392 */       setPotionContents(castComponentValue(DataComponentTypes.POTION_CONTENTS, value));
/* 393 */       return true;
/* 394 */     }  if (type == DataComponentTypes.POTION_DURATION_SCALE) {
/* 395 */       setPotionDurationScale(((Float)castComponentValue(DataComponentTypes.POTION_DURATION_SCALE, value)).floatValue());
/* 396 */       return true;
/*     */     } 
/* 398 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\AreaEffectCloudEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */