/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Ownable;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TrackTargetGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class VexEntity
/*     */   extends HostileEntity
/*     */   implements Ownable
/*     */ {
/*     */   public static final float field_30502 = 45.836624F;
/*     */   public static final int field_28645 = MathHelper.ceil(3.9269907F);
/*     */   protected static final TrackedData<Byte> VEX_FLAGS = DataTracker.registerData(VexEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final int CHARGING_FLAG = 1;
/*     */   
/*     */   public VexEntity(EntityType<? extends VexEntity> entityType, World world) {
/*  56 */     super((EntityType)entityType, world);
/*  57 */     this.moveControl = new VexMoveControl(this, this);
/*  58 */     this.experiencePoints = 3;
/*     */   } @Nullable
/*     */   private LazyEntityReference<MobEntity> owner; @Nullable
/*     */   private BlockPos bounds; private boolean alive; private int lifeTicks;
/*     */   public boolean isFlappingWings() {
/*  63 */     return (this.age % field_28645 == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldTickBlockCollision() {
/*  68 */     return !isRemoved();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  73 */     this.noClip = true;
/*  74 */     super.tick();
/*  75 */     this.noClip = false;
/*  76 */     setNoGravity(true);
/*  77 */     if (this.alive && --this.lifeTicks <= 0) {
/*  78 */       this.lifeTicks = 20;
/*  79 */       serverDamage(getDamageSources().starve(), 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  85 */     super.initGoals();
/*  86 */     this.goalSelector.add(0, (Goal)new SwimGoal(this));
/*  87 */     this.goalSelector.add(4, new ChargeTargetGoal(this));
/*  88 */     this.goalSelector.add(8, new LookAtTargetGoal(this));
/*  89 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 3.0F, 1.0F));
/*  90 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal(this, MobEntity.class, 8.0F));
/*  91 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  92 */     this.targetSelector.add(2, (Goal)new TrackOwnerTargetGoal(this, this));
/*  93 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createVexAttributes() {
/*  97 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 14.0D).add(EntityAttributes.ATTACK_DAMAGE, 4.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 102 */     super.initDataTracker(builder);
/* 103 */     builder.add(VEX_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 108 */     super.readCustomData(view);
/* 109 */     this.bounds = view.read("bound_pos", BlockPos.CODEC).orElse(null);
/* 110 */     view.getOptionalInt("life_ticks").ifPresentOrElse(this::setLifeTicks, () -> this.alive = false);
/* 111 */     this.owner = LazyEntityReference.fromData(view, "owner");
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyFrom(Entity original) {
/* 116 */     super.copyFrom(original);
/* 117 */     if (original instanceof VexEntity) { VexEntity vexEntity = (VexEntity)original;
/* 118 */       this.owner = vexEntity.owner; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 124 */     super.writeCustomData(view);
/* 125 */     view.putNullable("bound_pos", BlockPos.CODEC, this.bounds);
/* 126 */     if (this.alive) {
/* 127 */       view.putInt("life_ticks", this.lifeTicks);
/*     */     }
/*     */     
/* 130 */     LazyEntityReference.writeData(this.owner, view, "owner");
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public MobEntity getOwner() {
/* 135 */     return (MobEntity)LazyEntityReference.resolve(this.owner, (EntityQueriable)getWorld(), MobEntity.class);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPos getBounds() {
/* 140 */     return this.bounds;
/*     */   }
/*     */   
/*     */   public void setBounds(@Nullable BlockPos bounds) {
/* 144 */     this.bounds = bounds;
/*     */   }
/*     */   
/*     */   private boolean areFlagsSet(int mask) {
/* 148 */     int i = ((Byte)this.dataTracker.get(VEX_FLAGS)).byteValue();
/* 149 */     return ((i & mask) != 0);
/*     */   }
/*     */   
/*     */   private void setVexFlag(int mask, boolean value) {
/* 153 */     int i = ((Byte)this.dataTracker.get(VEX_FLAGS)).byteValue();
/* 154 */     if (value) {
/* 155 */       i |= mask;
/*     */     } else {
/* 157 */       i &= mask ^ 0xFFFFFFFF;
/*     */     } 
/*     */     
/* 160 */     this.dataTracker.set(VEX_FLAGS, Byte.valueOf((byte)(i & 0xFF)));
/*     */   }
/*     */   
/*     */   public boolean isCharging() {
/* 164 */     return areFlagsSet(1);
/*     */   }
/*     */   
/*     */   public void setCharging(boolean charging) {
/* 168 */     setVexFlag(1, charging);
/*     */   }
/*     */   
/*     */   public void setOwner(MobEntity owner) {
/* 172 */     this.owner = new LazyEntityReference((UniquelyIdentifiable)owner);
/*     */   }
/*     */   
/*     */   public void setLifeTicks(int lifeTicks) {
/* 176 */     this.alive = true;
/* 177 */     this.lifeTicks = lifeTicks;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 182 */     return SoundEvents.ENTITY_VEX_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 187 */     return SoundEvents.ENTITY_VEX_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 192 */     return SoundEvents.ENTITY_VEX_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/* 197 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 203 */     Random random = world.getRandom();
/* 204 */     initEquipment(random, difficulty);
/* 205 */     updateEnchantments(world, random, difficulty);
/* 206 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 211 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.IRON_SWORD));
/* 212 */     setEquipmentDropChance(EquipmentSlot.MAINHAND, 0.0F);
/*     */   }
/*     */   
/*     */   private class ChargeTargetGoal extends Goal {
/*     */     public ChargeTargetGoal(VexEntity vexEntity) {
/* 217 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 222 */       LivingEntity livingEntity = this.field_7412.getTarget();
/* 223 */       if (livingEntity != null && livingEntity.isAlive() && !this.field_7412.getMoveControl().isMoving() && VexEntity.method_7183(this.field_7412).nextInt(toGoalTicks(7)) == 0)
/* 224 */         return (this.field_7412.squaredDistanceTo((Entity)livingEntity) > 4.0D); 
/* 225 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 230 */       return (this.field_7412.getMoveControl().isMoving() && this.field_7412.isCharging() && this.field_7412.getTarget() != null && this.field_7412.getTarget().isAlive());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 238 */       LivingEntity livingEntity = this.field_7412.getTarget();
/* 239 */       if (livingEntity != null) {
/* 240 */         Vec3d vec3d = livingEntity.getEyePos();
/* 241 */         VexEntity.method_7174(this.field_7412).moveTo(vec3d.x, vec3d.y, vec3d.z, 1.0D);
/*     */       } 
/*     */       
/* 244 */       this.field_7412.setCharging(true);
/* 245 */       this.field_7412.playSound(SoundEvents.ENTITY_VEX_CHARGE, 1.0F, 1.0F);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 250 */       this.field_7412.setCharging(false);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 255 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 260 */       LivingEntity livingEntity = this.field_7412.getTarget();
/* 261 */       if (livingEntity == null)
/* 262 */         return;  if (this.field_7412.getBoundingBox().intersects(livingEntity.getBoundingBox())) {
/* 263 */         this.field_7412.tryAttack(castToServerWorld(this.field_7412.getWorld()), (Entity)livingEntity);
/* 264 */         this.field_7412.setCharging(false);
/*     */       } else {
/* 266 */         double d = this.field_7412.squaredDistanceTo((Entity)livingEntity);
/* 267 */         if (d < 9.0D) {
/* 268 */           Vec3d vec3d = livingEntity.getEyePos();
/* 269 */           VexEntity.method_7175(this.field_7412).moveTo(vec3d.x, vec3d.y, vec3d.z, 1.0D);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private class LookAtTargetGoal
/*     */     extends Goal {
/*     */     public LookAtTargetGoal(VexEntity vexEntity) {
/* 278 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 283 */       return (!this.field_7415.getMoveControl().isMoving() && VexEntity.method_7190(this.field_7415).nextInt(toGoalTicks(7)) == 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 288 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 293 */       BlockPos blockPos = this.field_7415.getBounds();
/* 294 */       if (blockPos == null) {
/* 295 */         blockPos = this.field_7415.getBlockPos();
/*     */       }
/*     */       
/* 298 */       for (int i = 0; i < 3; i++) {
/* 299 */         BlockPos blockPos2 = blockPos.add(VexEntity.method_7187(this.field_7415).nextInt(15) - 7, VexEntity.method_7179(this.field_7415).nextInt(11) - 5, VexEntity.method_7180(this.field_7415).nextInt(15) - 7);
/* 300 */         if (this.field_7415.getWorld().isAir(blockPos2)) {
/* 301 */           VexEntity.method_7191(this.field_7415).moveTo(blockPos2.getX() + 0.5D, blockPos2.getY() + 0.5D, blockPos2.getZ() + 0.5D, 0.25D);
/* 302 */           if (this.field_7415.getTarget() == null)
/* 303 */             this.field_7415.getLookControl().lookAt(blockPos2.getX() + 0.5D, blockPos2.getY() + 0.5D, blockPos2.getZ() + 0.5D, 180.0F, 20.0F); 
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private class TrackOwnerTargetGoal
/*     */     extends TrackTargetGoal {
/*     */     private final TargetPredicate targetPredicate;
/*     */     
/*     */     public TrackOwnerTargetGoal(VexEntity vexEntity, PathAwareEntity mob) {
/* 315 */       super(mob, false); this.targetPredicate = TargetPredicate.createNonAttackable().ignoreVisibility().ignoreDistanceScalingFactor();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 320 */       MobEntity mobEntity = this.field_7413.getOwner();
/* 321 */       return (mobEntity != null && mobEntity.getTarget() != null && canTrack(mobEntity.getTarget(), this.targetPredicate));
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 326 */       MobEntity mobEntity = this.field_7413.getOwner();
/* 327 */       this.field_7413.setTarget((mobEntity != null) ? mobEntity.getTarget() : null);
/* 328 */       super.start();
/*     */     }
/*     */   }
/*     */   
/*     */   private class VexMoveControl extends MoveControl {
/*     */     public VexMoveControl(VexEntity vexEntity, VexEntity owner) {
/* 334 */       super(owner);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 339 */       if (this.state != MoveControl.State.MOVE_TO)
/* 340 */         return;  Vec3d vec3d = new Vec3d(this.targetX - this.field_7414.getX(), this.targetY - this.field_7414.getY(), this.targetZ - this.field_7414.getZ());
/* 341 */       double d = vec3d.length();
/* 342 */       if (d < this.field_7414.getBoundingBox().getAverageSideLength()) {
/* 343 */         this.state = MoveControl.State.WAIT;
/* 344 */         this.field_7414.setVelocity(this.field_7414.getVelocity().multiply(0.5D));
/*     */       } else {
/* 346 */         this.field_7414.setVelocity(this.field_7414.getVelocity().add(vec3d.multiply(this.speed * 0.05D / d)));
/* 347 */         if (this.field_7414.getTarget() == null) {
/* 348 */           Vec3d vec3d2 = this.field_7414.getVelocity();
/* 349 */           this.field_7414.setYaw(-((float)MathHelper.atan2(vec3d2.x, vec3d2.z)) * 57.295776F);
/* 350 */           this.field_7414.bodyYaw = this.field_7414.getYaw();
/*     */         } else {
/* 352 */           double e = this.field_7414.getTarget().getX() - this.field_7414.getX();
/* 353 */           double f = this.field_7414.getTarget().getZ() - this.field_7414.getZ();
/* 354 */           this.field_7414.setYaw(-((float)MathHelper.atan2(e, f)) * 57.295776F);
/* 355 */           this.field_7414.bodyYaw = this.field_7414.getYaw();
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\VexEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */