/*     */ package net.minecraft.entity.passive;
/*     */ import net.minecraft.entity.Bucketable;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.SwimNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.mob.WaterCreatureEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public abstract class FishEntity extends WaterCreatureEntity implements Bucketable {
/*     */   private static final TrackedData<Boolean> FROM_BUCKET = DataTracker.registerData(FishEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_FROM_BUCKET = false;
/*     */   
/*     */   public FishEntity(EntityType<? extends FishEntity> entityType, World world) {
/*  41 */     super(entityType, world);
/*  42 */     this.moveControl = new FishMoveControl(this);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createFishAttributes() {
/*  46 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean cannotDespawn() {
/*  51 */     return (super.cannotDespawn() || isFromBucket());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/*  56 */     return (!isFromBucket() && !hasCustomName());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/*  61 */     return 8;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  66 */     super.initDataTracker(builder);
/*  67 */     builder.add(FROM_BUCKET, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFromBucket() {
/*  72 */     return ((Boolean)this.dataTracker.get(FROM_BUCKET)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFromBucket(boolean fromBucket) {
/*  77 */     this.dataTracker.set(FROM_BUCKET, Boolean.valueOf(fromBucket));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  82 */     super.writeCustomData(view);
/*  83 */     view.putBoolean("FromBucket", isFromBucket());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  88 */     super.readCustomData(view);
/*  89 */     setFromBucket(view.getBoolean("FromBucket", false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  94 */     super.initGoals();
/*  95 */     this.goalSelector.add(0, (Goal)new EscapeDangerGoal((PathAwareEntity)this, 1.25D));
/*  96 */     Objects.requireNonNull(EntityPredicates.EXCEPT_SPECTATOR); this.goalSelector.add(2, (Goal)new FleeEntityGoal((PathAwareEntity)this, PlayerEntity.class, 8.0F, 1.6D, 1.4D, EntityPredicates.EXCEPT_SPECTATOR::test));
/*  97 */     this.goalSelector.add(4, (Goal)new SwimToRandomPlaceGoal(this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 102 */     return (EntityNavigation)new SwimNavigation((MobEntity)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 107 */     if (isTouchingWater()) {
/* 108 */       updateVelocity(0.01F, movementInput);
/* 109 */       move(MovementType.SELF, getVelocity());
/* 110 */       setVelocity(getVelocity().multiply(0.9D));
/* 111 */       if (getTarget() == null) {
/* 112 */         setVelocity(getVelocity().add(0.0D, -0.005D, 0.0D));
/*     */       }
/*     */     } else {
/* 115 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 121 */     if (!isTouchingWater() && isOnGround() && this.verticalCollision) {
/* 122 */       setVelocity(getVelocity().add(((this.random.nextFloat() * 2.0F - 1.0F) * 0.05F), 0.4000000059604645D, ((this.random.nextFloat() * 2.0F - 1.0F) * 0.05F)));
/* 123 */       setOnGround(false);
/* 124 */       this.velocityDirty = true;
/* 125 */       playSound(getFlopSound());
/*     */     } 
/*     */     
/* 128 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 133 */     return Bucketable.tryBucket(player, hand, (LivingEntity)this).orElse(super.interactMob(player, hand));
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataToStack(ItemStack stack) {
/* 138 */     Bucketable.copyDataToStack((MobEntity)this, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataFromNbt(NbtCompound nbt) {
/* 143 */     Bucketable.copyDataFromNbt((MobEntity)this, nbt);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getBucketFillSound() {
/* 148 */     return SoundEvents.ITEM_BUCKET_FILL_FISH;
/*     */   }
/*     */   
/*     */   protected boolean hasSelfControl() {
/* 152 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract SoundEvent getFlopSound();
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 159 */     return SoundEvents.ENTITY_FISH_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   private static class FishMoveControl
/*     */     extends MoveControl
/*     */   {
/*     */     private final FishEntity fish;
/*     */ 
/*     */     
/*     */     FishMoveControl(FishEntity owner) {
/* 170 */       super((MobEntity)owner);
/* 171 */       this.fish = owner;
/*     */     }
/*     */     
/*     */     public void tick()
/*     */     {
/* 176 */       if (this.fish.isSubmergedIn(FluidTags.WATER)) {
/* 177 */         this.fish.setVelocity(this.fish.getVelocity().add(0.0D, 0.005D, 0.0D));
/*     */       }
/*     */       
/* 180 */       if (this.state != MoveControl.State.MOVE_TO || this.fish.getNavigation().isIdle()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 197 */         this.fish.setMovementSpeed(0.0F); return;
/*     */       }  float f = (float)(this.speed * this.fish.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)); this.fish.setMovementSpeed(MathHelper.lerp(0.125F, this.fish.getMovementSpeed(), f)); double d = this.targetX - this.fish.getX(); double e = this.targetY - this.fish.getY(); double g = this.targetZ - this.fish.getZ(); if (e != 0.0D) {
/*     */         double h = Math.sqrt(d * d + e * e + g * g);
/*     */         this.fish.setVelocity(this.fish.getVelocity().add(0.0D, this.fish.getMovementSpeed() * e / h * 0.1D, 0.0D));
/*     */       } 
/*     */       if (d != 0.0D || g != 0.0D) {
/*     */         float i = (float)(MathHelper.atan2(g, d) * 57.2957763671875D) - 90.0F;
/*     */         this.fish.setYaw(wrapDegrees(this.fish.getYaw(), i, 90.0F));
/*     */         this.fish.bodyYaw = this.fish.getYaw();
/* 206 */       }  } } private static class SwimToRandomPlaceGoal extends SwimAroundGoal { public SwimToRandomPlaceGoal(FishEntity fish) { super((PathAwareEntity)fish, 1.0D, 40);
/* 207 */       this.fish = fish; }
/*     */     
/*     */     private final FishEntity fish;
/*     */     
/*     */     public boolean canStart() {
/* 212 */       return (this.fish.hasSelfControl() && super.canStart());
/*     */     } }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FishEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */