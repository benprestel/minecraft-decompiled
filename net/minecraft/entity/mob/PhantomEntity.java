/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.Comparator;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.passive.CatEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PhantomEntity extends MobEntity implements Monster {
/*     */   public static final float field_30475 = 7.448451F;
/*     */   public static final int WING_FLAP_TICKS = MathHelper.ceil(24.166098F);
/*     */   private static final TrackedData<Integer> SIZE = DataTracker.registerData(PhantomEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   Vec3d targetPosition;
/*     */   @Nullable
/*     */   BlockPos circlingCenter;
/*     */   PhantomMovementType movementType;
/*     */   
/*     */   public PhantomEntity(EntityType<? extends PhantomEntity> entityType, World world) {
/*  54 */     super((EntityType)entityType, world); this.targetPosition = Vec3d.ZERO; this.movementType = PhantomMovementType.CIRCLE;
/*  55 */     this.experiencePoints = 5;
/*  56 */     this.moveControl = new PhantomMoveControl(this, this);
/*  57 */     this.lookControl = new PhantomLookControl(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlappingWings() {
/*  62 */     return ((getWingFlapTickOffset() + this.age) % WING_FLAP_TICKS == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/*  67 */     return new PhantomBodyControl(this, this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  72 */     this.goalSelector.add(1, new StartAttackGoal(this));
/*  73 */     this.goalSelector.add(2, new SwoopMovementGoal(this));
/*  74 */     this.goalSelector.add(3, new CircleMovementGoal(this));
/*  75 */     this.targetSelector.add(1, new FindTargetGoal(this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  80 */     super.initDataTracker(builder);
/*  81 */     builder.add(SIZE, Integer.valueOf(0));
/*     */   }
/*     */   
/*     */   public void setPhantomSize(int size) {
/*  85 */     this.dataTracker.set(SIZE, Integer.valueOf(MathHelper.clamp(size, 0, 64)));
/*     */   }
/*     */   
/*     */   private void onSizeChanged() {
/*  89 */     calculateDimensions();
/*  90 */     getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue((6 + getPhantomSize()));
/*     */   }
/*     */   
/*     */   public int getPhantomSize() {
/*  94 */     return ((Integer)this.dataTracker.get(SIZE)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  99 */     if (SIZE.equals(data)) {
/* 100 */       onSizeChanged();
/*     */     }
/*     */     
/* 103 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   public int getWingFlapTickOffset() {
/* 107 */     return getId() * 3;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isDisallowedInPeaceful() {
/* 112 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 117 */     super.tick();
/* 118 */     if ((getWorld()).isClient) {
/* 119 */       float f = MathHelper.cos((getWingFlapTickOffset() + this.age) * 7.448451F * 0.017453292F + 3.1415927F);
/* 120 */       float g = MathHelper.cos((getWingFlapTickOffset() + this.age + 1) * 7.448451F * 0.017453292F + 3.1415927F);
/* 121 */       if (f > 0.0F && g <= 0.0F) {
/* 122 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_PHANTOM_FLAP, getSoundCategory(), 0.95F + this.random.nextFloat() * 0.05F, 0.95F + this.random.nextFloat() * 0.05F, false);
/*     */       }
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
/* 135 */       float h = getWidth() * 1.48F;
/* 136 */       float i = MathHelper.cos(getYaw() * 0.017453292F) * h;
/* 137 */       float j = MathHelper.sin(getYaw() * 0.017453292F) * h;
/* 138 */       float k = (0.3F + f * 0.45F) * getHeight() * 2.5F;
/* 139 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.MYCELIUM, getX() + i, getY() + k, getZ() + j, 0.0D, 0.0D, 0.0D);
/* 140 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.MYCELIUM, getX() - i, getY() + k, getZ() - j, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 146 */     if (isAlive() && isAffectedByDaylight()) {
/* 147 */       setOnFireFor(8.0F);
/*     */     }
/*     */     
/* 150 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   public boolean isClimbing() {
/* 159 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 164 */     travelFlying(movementInput, 0.2F);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 169 */     this.circlingCenter = getBlockPos().up(5);
/* 170 */     setPhantomSize(0);
/* 171 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 176 */     super.readCustomData(view);
/* 177 */     this.circlingCenter = view.read("anchor_pos", BlockPos.CODEC).orElse(null);
/* 178 */     setPhantomSize(view.getInt("size", 0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 183 */     super.writeCustomData(view);
/* 184 */     view.putNullable("anchor_pos", BlockPos.CODEC, this.circlingCenter);
/* 185 */     view.putInt("size", getPhantomSize());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 190 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 195 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 200 */     return SoundEvents.ENTITY_PHANTOM_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 205 */     return SoundEvents.ENTITY_PHANTOM_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 210 */     return SoundEvents.ENTITY_PHANTOM_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 215 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(EntityType<?> type) {
/* 220 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 225 */     int i = getPhantomSize();
/* 226 */     EntityDimensions entityDimensions = super.getBaseDimensions(pose);
/* 227 */     return entityDimensions.scaled(1.0F + 0.15F * i);
/*     */   }
/*     */   
/*     */   boolean testTargetPredicate(ServerWorld world, LivingEntity target, TargetPredicate predicate) {
/* 231 */     return predicate.test(world, this, target);
/*     */   }
/*     */ 
/*     */   
/*     */   private class CircleMovementGoal
/*     */     extends MovementGoal
/*     */   {
/*     */     private float angle;
/*     */     private float radius;
/*     */     
/*     */     public boolean canStart() {
/* 242 */       return (this.field_7325.getTarget() == null || this.field_7325.movementType == PhantomEntity.PhantomMovementType.CIRCLE);
/*     */     } private float yOffset; private float circlingDirection; CircleMovementGoal(PhantomEntity phantomEntity) {
/*     */       super(phantomEntity);
/*     */     }
/*     */     public void start() {
/* 247 */       this.radius = 5.0F + PhantomEntity.method_36649(this.field_7325).nextFloat() * 10.0F;
/* 248 */       this.yOffset = -4.0F + PhantomEntity.method_36650(this.field_7325).nextFloat() * 9.0F;
/* 249 */       this.circlingDirection = PhantomEntity.method_36651(this.field_7325).nextBoolean() ? 1.0F : -1.0F;
/* 250 */       adjustDirection();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 255 */       if (PhantomEntity.method_7090(this.field_7325).nextInt(getTickCount(350)) == 0) {
/* 256 */         this.yOffset = -4.0F + PhantomEntity.method_7086(this.field_7325).nextFloat() * 9.0F;
/*     */       }
/*     */       
/* 259 */       if (PhantomEntity.method_36652(this.field_7325).nextInt(getTickCount(250)) == 0) {
/* 260 */         this.radius++;
/* 261 */         if (this.radius > 15.0F) {
/* 262 */           this.radius = 5.0F;
/* 263 */           this.circlingDirection = -this.circlingDirection;
/*     */         } 
/*     */       } 
/*     */       
/* 267 */       if (PhantomEntity.method_7080(this.field_7325).nextInt(getTickCount(450)) == 0) {
/* 268 */         this.angle = PhantomEntity.method_7098(this.field_7325).nextFloat() * 2.0F * 3.1415927F;
/* 269 */         adjustDirection();
/*     */       } 
/*     */       
/* 272 */       if (isNearTarget()) {
/* 273 */         adjustDirection();
/*     */       }
/*     */       
/* 276 */       if (this.field_7325.targetPosition.y < this.field_7325.getY() && !this.field_7325.getWorld().isAir(this.field_7325.getBlockPos().down(1))) {
/* 277 */         this.yOffset = Math.max(1.0F, this.yOffset);
/* 278 */         adjustDirection();
/*     */       } 
/*     */       
/* 281 */       if (this.field_7325.targetPosition.y > this.field_7325.getY() && !this.field_7325.getWorld().isAir(this.field_7325.getBlockPos().up(1))) {
/* 282 */         this.yOffset = Math.min(-1.0F, this.yOffset);
/* 283 */         adjustDirection();
/*     */       } 
/*     */     }
/*     */     
/*     */     private void adjustDirection() {
/* 288 */       if (this.field_7325.circlingCenter == null) {
/* 289 */         this.field_7325.circlingCenter = this.field_7325.getBlockPos();
/*     */       }
/*     */       
/* 292 */       this.angle += this.circlingDirection * 15.0F * 0.017453292F;
/* 293 */       this.field_7325.targetPosition = Vec3d.of((Vec3i)this.field_7325.circlingCenter).add((this.radius * MathHelper.cos(this.angle)), (-4.0F + this.yOffset), (this.radius * MathHelper.sin(this.angle)));
/*     */     }
/*     */   }
/*     */   
/*     */   private class FindTargetGoal extends Goal {
/*     */     private final TargetPredicate PLAYERS_IN_RANGE_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(64.0D);
/*     */     private int delay = toGoalTicks(20);
/*     */     
/*     */     FindTargetGoal(PhantomEntity phantomEntity) {}
/*     */     
/*     */     public boolean canStart() {
/* 304 */       if (this.delay > 0) {
/* 305 */         this.delay--;
/* 306 */         return false;
/*     */       } 
/* 308 */       this.delay = toGoalTicks(60);
/* 309 */       ServerWorld serverWorld = castToServerWorld(this.field_7319.getWorld());
/* 310 */       List<PlayerEntity> list = serverWorld.getPlayers(this.PLAYERS_IN_RANGE_PREDICATE, this.field_7319, this.field_7319.getBoundingBox().expand(16.0D, 64.0D, 16.0D));
/*     */ 
/*     */       
/* 313 */       if (!list.isEmpty()) {
/* 314 */         list.sort(Comparator.<PlayerEntity, Comparable>comparing(Entity::getY).reversed());
/*     */         
/* 316 */         for (PlayerEntity playerEntity : list) {
/* 317 */           if (this.field_7319.testTargetPredicate(serverWorld, (LivingEntity)playerEntity, TargetPredicate.DEFAULT)) {
/* 318 */             this.field_7319.setTarget((LivingEntity)playerEntity);
/* 319 */             return true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 324 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 330 */       LivingEntity livingEntity = this.field_7319.getTarget();
/* 331 */       if (livingEntity != null) {
/* 332 */         return this.field_7319.testTargetPredicate(castToServerWorld(this.field_7319.getWorld()), livingEntity, TargetPredicate.DEFAULT);
/*     */       }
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
/* 540 */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private abstract class MovementGoal extends Goal {
/*     */     public MovementGoal(PhantomEntity phantomEntity) {
/*     */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */     
/*     */     protected boolean isNearTarget() {
/*     */       return (this.field_7332.targetPosition.squaredDistanceTo(this.field_7332.getX(), this.field_7332.getY(), this.field_7332.getZ()) < 4.0D);
/*     */     }
/*     */   }
/*     */   
/*     */   private class PhantomBodyControl extends BodyControl {
/*     */     public PhantomBodyControl(PhantomEntity phantomEntity, MobEntity entity) {
/*     */       super(entity);
/*     */     }
/*     */     
/*     */     public void tick() {
/*     */       this.field_7323.headYaw = this.field_7323.bodyYaw;
/*     */       this.field_7323.bodyYaw = this.field_7323.getYaw();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class PhantomLookControl extends LookControl {
/*     */     public PhantomLookControl(MobEntity mobEntity) {
/*     */       super(mobEntity);
/*     */     }
/*     */     
/*     */     public void tick() {}
/*     */   }
/*     */   
/*     */   private class PhantomMoveControl extends MoveControl {
/*     */     private float targetSpeed;
/*     */     
/*     */     public PhantomMoveControl(PhantomEntity phantomEntity, MobEntity owner) {
/*     */       super(owner);
/*     */       this.targetSpeed = 0.1F;
/*     */     }
/*     */     
/*     */     public void tick() {
/*     */       if (this.field_7330.horizontalCollision) {
/*     */         this.field_7330.setYaw(this.field_7330.getYaw() + 180.0F);
/*     */         this.targetSpeed = 0.1F;
/*     */       } 
/*     */       double d = this.field_7330.targetPosition.x - this.field_7330.getX();
/*     */       double e = this.field_7330.targetPosition.y - this.field_7330.getY();
/*     */       double f = this.field_7330.targetPosition.z - this.field_7330.getZ();
/*     */       double g = Math.sqrt(d * d + f * f);
/*     */       if (Math.abs(g) > 9.999999747378752E-6D) {
/*     */         double h = 1.0D - Math.abs(e * 0.699999988079071D) / g;
/*     */         d *= h;
/*     */         f *= h;
/*     */         g = Math.sqrt(d * d + f * f);
/*     */         double i = Math.sqrt(d * d + f * f + e * e);
/*     */         float j = this.field_7330.getYaw();
/*     */         float k = (float)MathHelper.atan2(f, d);
/*     */         float l = MathHelper.wrapDegrees(this.field_7330.getYaw() + 90.0F);
/*     */         float m = MathHelper.wrapDegrees(k * 57.295776F);
/*     */         this.field_7330.setYaw(MathHelper.stepUnwrappedAngleTowards(l, m, 4.0F) - 90.0F);
/*     */         this.field_7330.bodyYaw = this.field_7330.getYaw();
/*     */         if (MathHelper.angleBetween(j, this.field_7330.getYaw()) < 3.0F) {
/*     */           this.targetSpeed = MathHelper.stepTowards(this.targetSpeed, 1.8F, 0.005F * 1.8F / this.targetSpeed);
/*     */         } else {
/*     */           this.targetSpeed = MathHelper.stepTowards(this.targetSpeed, 0.2F, 0.025F);
/*     */         } 
/*     */         float n = (float)-(MathHelper.atan2(-e, g) * 57.2957763671875D);
/*     */         this.field_7330.setPitch(n);
/*     */         float o = this.field_7330.getYaw() + 90.0F;
/*     */         double p = (this.targetSpeed * MathHelper.cos(o * 0.017453292F)) * Math.abs(d / i);
/*     */         double q = (this.targetSpeed * MathHelper.sin(o * 0.017453292F)) * Math.abs(f / i);
/*     */         double r = (this.targetSpeed * MathHelper.sin(n * 0.017453292F)) * Math.abs(e / i);
/*     */         Vec3d vec3d = this.field_7330.getVelocity();
/*     */         this.field_7330.setVelocity(vec3d.add((new Vec3d(p, r, q)).subtract(vec3d).multiply(0.2D)));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private class StartAttackGoal extends Goal {
/*     */     private int cooldown;
/*     */     
/*     */     StartAttackGoal(PhantomEntity phantomEntity) {}
/*     */     
/*     */     public boolean canStart() {
/*     */       LivingEntity livingEntity = this.field_7321.getTarget();
/*     */       if (livingEntity != null)
/*     */         return this.field_7321.testTargetPredicate(castToServerWorld(this.field_7321.getWorld()), livingEntity, TargetPredicate.DEFAULT); 
/*     */       return false;
/*     */     }
/*     */     
/*     */     public void start() {
/*     */       this.cooldown = getTickCount(10);
/*     */       this.field_7321.movementType = PhantomEntity.PhantomMovementType.CIRCLE;
/*     */       startSwoop();
/*     */     }
/*     */     
/*     */     public void stop() {
/*     */       if (this.field_7321.circlingCenter != null)
/*     */         this.field_7321.circlingCenter = this.field_7321.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING, this.field_7321.circlingCenter).up(10 + PhantomEntity.method_7099(this.field_7321).nextInt(20)); 
/*     */     }
/*     */     
/*     */     public void tick() {
/*     */       if (this.field_7321.movementType == PhantomEntity.PhantomMovementType.CIRCLE) {
/*     */         this.cooldown--;
/*     */         if (this.cooldown <= 0) {
/*     */           this.field_7321.movementType = PhantomEntity.PhantomMovementType.SWOOP;
/*     */           startSwoop();
/*     */           this.cooldown = getTickCount((8 + PhantomEntity.method_7096(this.field_7321).nextInt(4)) * 20);
/*     */           this.field_7321.playSound(SoundEvents.ENTITY_PHANTOM_SWOOP, 10.0F, 0.95F + PhantomEntity.method_7093(this.field_7321).nextFloat() * 0.1F);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     private void startSwoop() {
/*     */       if (this.field_7321.circlingCenter == null)
/*     */         return; 
/*     */       this.field_7321.circlingCenter = this.field_7321.getTarget().getBlockPos().up(20 + PhantomEntity.method_7092(this.field_7321).nextInt(20));
/*     */       if (this.field_7321.circlingCenter.getY() < this.field_7321.getWorld().getSeaLevel())
/*     */         this.field_7321.circlingCenter = new BlockPos(this.field_7321.circlingCenter.getX(), this.field_7321.getWorld().getSeaLevel() + 1, this.field_7321.circlingCenter.getZ()); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class SwoopMovementGoal extends MovementGoal {
/*     */     private static final int CAT_CHECK_INTERVAL = 20;
/*     */     private boolean catsNearby;
/*     */     private int nextCatCheckAge;
/*     */     
/*     */     SwoopMovementGoal(PhantomEntity phantomEntity) {
/*     */       super(phantomEntity);
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/*     */       return (this.field_7333.getTarget() != null && this.field_7333.movementType == PhantomEntity.PhantomMovementType.SWOOP);
/*     */     }
/*     */     
/*     */     public boolean shouldContinue() {
/*     */       LivingEntity livingEntity = this.field_7333.getTarget();
/*     */       if (livingEntity == null)
/*     */         return false; 
/*     */       if (!livingEntity.isAlive())
/*     */         return false; 
/*     */       if (livingEntity instanceof PlayerEntity) {
/*     */         PlayerEntity playerEntity = (PlayerEntity)livingEntity;
/*     */         if (livingEntity.isSpectator() || playerEntity.isCreative())
/*     */           return false; 
/*     */       } 
/*     */       if (!canStart())
/*     */         return false; 
/*     */       if (this.field_7333.age > this.nextCatCheckAge) {
/*     */         this.nextCatCheckAge = this.field_7333.age + 20;
/*     */         List<CatEntity> list = this.field_7333.getWorld().getEntitiesByClass(CatEntity.class, this.field_7333.getBoundingBox().expand(16.0D), EntityPredicates.VALID_ENTITY);
/*     */         for (CatEntity catEntity : list)
/*     */           catEntity.hiss(); 
/*     */         this.catsNearby = !list.isEmpty();
/*     */       } 
/*     */       return !this.catsNearby;
/*     */     }
/*     */     
/*     */     public void start() {}
/*     */     
/*     */     public void stop() {
/*     */       this.field_7333.setTarget((LivingEntity)null);
/*     */       this.field_7333.movementType = PhantomEntity.PhantomMovementType.CIRCLE;
/*     */     }
/*     */     
/*     */     public void tick() {
/*     */       LivingEntity livingEntity = this.field_7333.getTarget();
/*     */       if (livingEntity == null)
/*     */         return; 
/*     */       this.field_7333.targetPosition = new Vec3d(livingEntity.getX(), livingEntity.getBodyY(0.5D), livingEntity.getZ());
/*     */       if (this.field_7333.getBoundingBox().expand(0.20000000298023224D).intersects(livingEntity.getBoundingBox())) {
/*     */         this.field_7333.tryAttack(castToServerWorld(this.field_7333.getWorld()), (Entity)livingEntity);
/*     */         this.field_7333.movementType = PhantomEntity.PhantomMovementType.CIRCLE;
/*     */         if (!this.field_7333.isSilent())
/*     */           this.field_7333.getWorld().syncWorldEvent(1039, this.field_7333.getBlockPos(), 0); 
/*     */       } else if (this.field_7333.horizontalCollision || this.field_7333.hurtTime > 0) {
/*     */         this.field_7333.movementType = PhantomEntity.PhantomMovementType.CIRCLE;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private enum PhantomMovementType {
/*     */     CIRCLE, SWOOP;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PhantomEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */