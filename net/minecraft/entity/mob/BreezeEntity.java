/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockRenderType;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ProjectileDeflection;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BreezeEntity
/*     */   extends HostileEntity {
/*     */   private static final int field_47271 = 20;
/*     */   private static final int field_47272 = 1;
/*     */   private static final int field_47273 = 20;
/*     */   private static final int field_47274 = 3;
/*     */   private static final int field_47275 = 5;
/*     */   private static final int field_47276 = 10;
/*     */   private static final float field_47278 = 3.0F;
/*     */   private static final int field_47813 = 1;
/*     */   private static final int field_47814 = 80;
/*     */   public AnimationState idleAnimationState;
/*     */   public AnimationState slidingAnimationState;
/*     */   public AnimationState slidingBackAnimationState;
/*     */   public AnimationState longJumpingAnimationState;
/*     */   public AnimationState shootingAnimationState;
/*     */   public AnimationState inhalingAnimationState;
/*     */   private int longJumpingParticleAddCount;
/*     */   private int ticksUntilWhirlSound;
/*     */   private static final ProjectileDeflection PROJECTILE_DEFLECTOR;
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createBreezeAttributes() {
/*  59 */     return MobEntity.createMobAttributes()
/*  60 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.6299999952316284D)
/*  61 */       .add(EntityAttributes.MAX_HEALTH, 30.0D)
/*  62 */       .add(EntityAttributes.FOLLOW_RANGE, 24.0D)
/*  63 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */   
/*     */   public BreezeEntity(EntityType<? extends HostileEntity> entityType, World world) {
/*  67 */     super(entityType, world); this.idleAnimationState = new AnimationState(); this.slidingAnimationState = new AnimationState(); this.slidingBackAnimationState = new AnimationState(); this.longJumpingAnimationState = new AnimationState(); this.shootingAnimationState = new AnimationState(); this.inhalingAnimationState = new AnimationState(); this.longJumpingParticleAddCount = 0; this.ticksUntilWhirlSound = 0;
/*  68 */     setPathfindingPenalty(PathNodeType.DANGER_TRAPDOOR, -1.0F);
/*  69 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0F);
/*  70 */     this.experiencePoints = 10;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/*  75 */     return BreezeBrain.create(this, createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<BreezeEntity> getBrain() {
/*  80 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<BreezeEntity> createBrainProfile() {
/*  85 */     return Brain.createProfile(BreezeBrain.MEMORY_MODULES, BreezeBrain.SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  90 */     if (getWorld().isClient() && POSE.equals(data)) {
/*  91 */       stopAnimations();
/*  92 */       EntityPose entityPose = getPose();
/*  93 */       switch (null.field_47282[entityPose.ordinal()]) {
/*     */         case 1:
/*  95 */           this.shootingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */         case 2:
/*  98 */           this.inhalingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */         case 3:
/* 101 */           this.slidingAnimationState.startIfNotRunning(this.age);
/*     */           break;
/*     */       } 
/*     */     } 
/* 105 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   private void stopAnimations() {
/* 109 */     this.shootingAnimationState.stop();
/* 110 */     this.idleAnimationState.stop();
/* 111 */     this.inhalingAnimationState.stop();
/* 112 */     this.longJumpingAnimationState.stop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 117 */     EntityPose entityPose = getPose();
/* 118 */     switch (null.field_47282[entityPose.ordinal()]) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 125 */         addBlockParticles(20); break;
/*     */       case 1: case 2: case 4: resetLongJumpingParticleAddCount().addBlockParticles(1 + getRandom().nextInt(1)); break;
/*     */       case 5:
/* 128 */         this.longJumpingAnimationState.startIfNotRunning(this.age);
/* 129 */         addLongJumpingParticles();
/*     */         break;
/*     */     } 
/* 132 */     this.idleAnimationState.startIfNotRunning(this.age);
/* 133 */     if (entityPose != EntityPose.SLIDING && this.slidingAnimationState.isRunning()) {
/* 134 */       this.slidingBackAnimationState.start(this.age);
/* 135 */       this.slidingAnimationState.stop();
/*     */     } 
/*     */     
/* 138 */     this.ticksUntilWhirlSound = (this.ticksUntilWhirlSound == 0) ? this.random.nextBetween(1, 80) : (this.ticksUntilWhirlSound - 1);
/* 139 */     if (this.ticksUntilWhirlSound == 0) {
/* 140 */       playWhirlSound();
/*     */     }
/*     */     
/* 143 */     super.tick();
/*     */   }
/*     */   
/*     */   public BreezeEntity resetLongJumpingParticleAddCount() {
/* 147 */     this.longJumpingParticleAddCount = 0;
/* 148 */     return this;
/*     */   }
/*     */   
/*     */   public void addLongJumpingParticles() {
/* 152 */     if (++this.longJumpingParticleAddCount > 5)
/* 153 */       return;  BlockState blockState = !getBlockStateAtPos().isAir() ? getBlockStateAtPos() : getSteppingBlockState();
/* 154 */     Vec3d vec3d = getVelocity();
/* 155 */     Vec3d vec3d2 = getPos().add(vec3d).add(0.0D, 0.10000000149011612D, 0.0D);
/*     */     
/* 157 */     for (int i = 0; i < 3; i++) {
/* 158 */       getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), vec3d2.x, vec3d2.y, vec3d2.z, 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBlockParticles(int count) {
/* 164 */     if (hasVehicle())
/* 165 */       return;  Vec3d vec3d = getBoundingBox().getCenter();
/* 166 */     Vec3d vec3d2 = new Vec3d(vec3d.x, (getPos()).y, vec3d.z);
/* 167 */     BlockState blockState = !getBlockStateAtPos().isAir() ? getBlockStateAtPos() : getSteppingBlockState();
/* 168 */     if (blockState.getRenderType() == BlockRenderType.INVISIBLE)
/* 169 */       return;  for (int i = 0; i < count; i++) {
/* 170 */       getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), vec3d2.x, vec3d2.y, vec3d2.z, 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void playAmbientSound() {
/* 178 */     if (getTarget() != null && isOnGround())
/* 179 */       return;  getWorld().playSoundFromEntityClient((Entity)this, getAmbientSound(), getSoundCategory(), 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void playWhirlSound() {
/* 184 */     float f = 0.7F + 0.4F * this.random.nextFloat();
/* 185 */     float g = 0.8F + 0.2F * this.random.nextFloat();
/* 186 */     getWorld().playSoundFromEntityClient((Entity)this, SoundEvents.ENTITY_BREEZE_WHIRL, getSoundCategory(), g, f);
/*     */   }
/*     */ 
/*     */   
/*     */   public ProjectileDeflection getProjectileDeflection(ProjectileEntity projectile) {
/* 191 */     if (projectile.getType() == EntityType.BREEZE_WIND_CHARGE || projectile.getType() == EntityType.WIND_CHARGE)
/*     */     {
/*     */       
/* 194 */       return ProjectileDeflection.NONE;
/*     */     }
/*     */     return getType().isIn(EntityTypeTags.DEFLECTS_PROJECTILES) ? PROJECTILE_DEFLECTOR : ProjectileDeflection.NONE;
/*     */   }
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 200 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 205 */     return SoundEvents.ENTITY_BREEZE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 210 */     return SoundEvents.ENTITY_BREEZE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 215 */     return isOnGround() ? SoundEvents.ENTITY_BREEZE_IDLE_GROUND : SoundEvents.ENTITY_BREEZE_IDLE_AIR;
/*     */   }
/*     */   
/*     */   public Optional<LivingEntity> getHurtBy() {
/* 219 */     return getBrain().getOptionalRegisteredMemory(MemoryModuleType.HURT_BY)
/*     */       
/* 221 */       .map(DamageSource::getAttacker)
/* 222 */       .filter(attacker -> attacker instanceof LivingEntity)
/* 223 */       .map(livingAttacker -> (LivingEntity)livingAttacker);
/*     */   }
/*     */   
/*     */   public boolean isWithinShortRange(Vec3d pos) {
/* 227 */     Vec3d vec3d = getBlockPos().toCenterPos();
/* 228 */     return pos.isWithinRangeOf(vec3d, 4.0D, 10.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 233 */     Profiler profiler = Profilers.get();
/* 234 */     profiler.push("breezeBrain");
/* 235 */     getBrain().tick(world, this);
/* 236 */     profiler.swap("breezeActivityUpdate");
/* 237 */     BreezeBrain.updateActivities(this);
/* 238 */     profiler.pop();
/* 239 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 244 */     super.sendAiDebugData();
/* 245 */     DebugInfoSender.sendBrainDebugData(this);
/* 246 */     DebugInfoSender.sendBreezeDebugData(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(EntityType<?> type) {
/* 251 */     return (type == EntityType.PLAYER || type == EntityType.IRON_GOLEM);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 256 */     return 30;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookYawChange() {
/* 261 */     return 25;
/*     */   }
/*     */   
/*     */   public double getChargeY() {
/* 265 */     return getY() + (getHeight() / 2.0F) + 0.30000001192092896D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/* 270 */     return (source.getAttacker() instanceof BreezeEntity || super.isInvulnerableTo(world, source));
/*     */   }
/*     */ 
/*     */   
/*     */   public double getSwimHeight() {
/* 275 */     return getStandingEyeHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 280 */     if (fallDistance > 3.0D) {
/* 281 */       playSound(SoundEvents.ENTITY_BREEZE_LAND, 1.0F, 1.0F);
/*     */     }
/*     */     
/* 284 */     return super.handleFallDamage(fallDistance, damagePerDistance, damageSource);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 289 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 295 */     return getTargetInBrain();
/*     */   }
/*     */   
/*     */   static {
/*     */     PROJECTILE_DEFLECTOR = ((projectile, hitEntity, random) -> {
/*     */         hitEntity.getWorld().playSoundFromEntity(null, hitEntity, SoundEvents.ENTITY_BREEZE_DEFLECT, hitEntity.getSoundCategory(), 1.0F, 1.0F);
/*     */         ProjectileDeflection.SIMPLE.deflect(projectile, hitEntity, random);
/*     */       });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\BreezeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */