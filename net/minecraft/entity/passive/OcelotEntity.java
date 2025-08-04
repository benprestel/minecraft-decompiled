/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.AttackGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.PounceAtTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class OcelotEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   public static final double CROUCHING_SPEED = 0.6D;
/*     */   public static final double NORMAL_SPEED = 0.8D;
/*     */   public static final double SPRINTING_SPEED = 1.33D;
/*     */   
/*     */   public OcelotEntity(EntityType<? extends OcelotEntity> entityType, World world) {
/*  63 */     super((EntityType)entityType, world);
/*  64 */     updateFleeing();
/*     */   } private static final TrackedData<Boolean> TRUSTING = DataTracker.registerData(OcelotEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final boolean DEFAULT_TRUSTING = false; @Nullable
/*     */   private FleeGoal<PlayerEntity> fleeGoal; @Nullable
/*     */   private OcelotTemptGoal temptGoal; boolean isTrusting() {
/*  68 */     return ((Boolean)this.dataTracker.get(TRUSTING)).booleanValue();
/*     */   }
/*     */   
/*     */   private void setTrusting(boolean trusting) {
/*  72 */     this.dataTracker.set(TRUSTING, Boolean.valueOf(trusting));
/*  73 */     updateFleeing();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  78 */     super.writeCustomData(view);
/*  79 */     view.putBoolean("Trusting", isTrusting());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  84 */     super.readCustomData(view);
/*  85 */     setTrusting(view.getBoolean("Trusting", false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  90 */     super.initDataTracker(builder);
/*  91 */     builder.add(TRUSTING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  96 */     this.temptGoal = new OcelotTemptGoal(this, 0.6D, stack -> stack.isIn(ItemTags.OCELOT_FOOD), true);
/*  97 */     this.goalSelector.add(1, (Goal)new SwimGoal((MobEntity)this));
/*  98 */     this.goalSelector.add(3, (Goal)this.temptGoal);
/*  99 */     this.goalSelector.add(7, (Goal)new PounceAtTargetGoal((MobEntity)this, 0.3F));
/* 100 */     this.goalSelector.add(8, (Goal)new AttackGoal((MobEntity)this));
/* 101 */     this.goalSelector.add(9, (Goal)new AnimalMateGoal(this, 0.8D));
/* 102 */     this.goalSelector.add(10, (Goal)new WanderAroundFarGoal(this, 0.8D, 1.0000001E-5F));
/* 103 */     this.goalSelector.add(11, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 10.0F));
/* 104 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal((MobEntity)this, ChickenEntity.class, false));
/* 105 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal((MobEntity)this, TurtleEntity.class, 10, false, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/*     */   }
/*     */ 
/*     */   
/*     */   public void mobTick(ServerWorld world) {
/* 110 */     if (getMoveControl().isMoving()) {
/* 111 */       double d = getMoveControl().getSpeed();
/* 112 */       if (d == 0.6D) {
/* 113 */         setPose(EntityPose.CROUCHING);
/* 114 */         setSprinting(false);
/* 115 */       } else if (d == 1.33D) {
/* 116 */         setPose(EntityPose.STANDING);
/* 117 */         setSprinting(true);
/*     */       } else {
/* 119 */         setPose(EntityPose.STANDING);
/* 120 */         setSprinting(false);
/*     */       } 
/*     */     } else {
/* 123 */       setPose(EntityPose.STANDING);
/* 124 */       setSprinting(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 130 */     return (!isTrusting() && this.age > 2400);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createOcelotAttributes() {
/* 134 */     return AnimalEntity.createAnimalAttributes()
/* 135 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 136 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 137 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 143 */     return SoundEvents.ENTITY_OCELOT_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 148 */     return 900;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 153 */     return SoundEvents.ENTITY_OCELOT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 158 */     return SoundEvents.ENTITY_OCELOT_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 163 */     ItemStack itemStack = player.getStackInHand(hand);
/* 164 */     if ((this.temptGoal == null || this.temptGoal.isActive()) && !isTrusting() && isBreedingItem(itemStack) && player.squaredDistanceTo((Entity)this) < 9.0D) {
/* 165 */       eat(player, hand, itemStack);
/* 166 */       if (!(getWorld()).isClient) {
/* 167 */         if (this.random.nextInt(3) == 0) {
/* 168 */           setTrusting(true);
/* 169 */           showEmoteParticle(true);
/* 170 */           getWorld().sendEntityStatus((Entity)this, (byte)41);
/*     */         } else {
/* 172 */           showEmoteParticle(false);
/* 173 */           getWorld().sendEntityStatus((Entity)this, (byte)40);
/*     */         } 
/*     */       }
/*     */       
/* 177 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 179 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 185 */     if (status == 41) {
/* 186 */       showEmoteParticle(true);
/* 187 */     } else if (status == 40) {
/* 188 */       showEmoteParticle(false);
/*     */     } else {
/* 190 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void showEmoteParticle(boolean positive) {
/* 195 */     SimpleParticleType simpleParticleType = ParticleTypes.HEART;
/* 196 */     if (!positive) {
/* 197 */       simpleParticleType = ParticleTypes.SMOKE;
/*     */     }
/*     */     
/* 200 */     for (int i = 0; i < 7; i++) {
/* 201 */       double d = this.random.nextGaussian() * 0.02D;
/* 202 */       double e = this.random.nextGaussian() * 0.02D;
/* 203 */       double f = this.random.nextGaussian() * 0.02D;
/* 204 */       getWorld().addParticleClient((ParticleEffect)simpleParticleType, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void updateFleeing() {
/* 209 */     if (this.fleeGoal == null) {
/* 210 */       this.fleeGoal = new FleeGoal<>(this, PlayerEntity.class, 16.0F, 0.8D, 1.33D);
/*     */     }
/*     */     
/* 213 */     this.goalSelector.remove((Goal)this.fleeGoal);
/* 214 */     if (!isTrusting()) {
/* 215 */       this.goalSelector.add(4, (Goal)this.fleeGoal);
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public OcelotEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 221 */     return (OcelotEntity)EntityType.OCELOT.create((World)serverWorld, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 226 */     return stack.isIn(ItemTags.OCELOT_FOOD);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<OcelotEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 230 */     return (random.nextInt(3) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 235 */     if (world.doesNotIntersectEntities((Entity)this) && !world.containsFluid(getBoundingBox())) {
/* 236 */       BlockPos blockPos = getBlockPos();
/* 237 */       if (blockPos.getY() < world.getSeaLevel()) {
/* 238 */         return false;
/*     */       }
/*     */       
/* 241 */       BlockState blockState = world.getBlockState(blockPos.down());
/* 242 */       if (blockState.isOf(Blocks.GRASS_BLOCK) || blockState.isIn(BlockTags.LEAVES)) {
/* 243 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 247 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 253 */     if (entityData == null) {
/* 254 */       entityData = new PassiveEntity.PassiveData(1.0F);
/*     */     }
/*     */     
/* 257 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 262 */     return new Vec3d(0.0D, (0.5F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean bypassesSteppingEffects() {
/* 267 */     return (isInSneakingPose() || super.bypassesSteppingEffects());
/*     */   }
/*     */   
/*     */   private static class FleeGoal<T extends LivingEntity> extends FleeEntityGoal<T> {
/*     */     private final OcelotEntity ocelot;
/*     */     
/*     */     public FleeGoal(OcelotEntity ocelot, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/* 274 */       super(ocelot, fleeFromType, distance, slowSpeed, fastSpeed, EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR::test);
/* 275 */       this.ocelot = ocelot;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 280 */       return (!this.ocelot.isTrusting() && super.canStart());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 285 */       return (!this.ocelot.isTrusting() && super.shouldContinue());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class OcelotTemptGoal extends TemptGoal {
/*     */     private final OcelotEntity ocelot;
/*     */     
/*     */     public OcelotTemptGoal(OcelotEntity ocelot, double speed, Predicate<ItemStack> foodPredicate, boolean canBeScared) {
/* 293 */       super(ocelot, speed, foodPredicate, canBeScared);
/* 294 */       this.ocelot = ocelot;
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canBeScared() {
/* 299 */       return (super.canBeScared() && !this.ocelot.isTrusting());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\OcelotEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */