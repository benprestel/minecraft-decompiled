/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.PounceAtTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.SpiderNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.ArmadilloEntity;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class SpiderEntity
/*     */   extends HostileEntity
/*     */ {
/*     */   private static final TrackedData<Byte> SPIDER_FLAGS = DataTracker.registerData(SpiderEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final float field_30498 = 0.1F;
/*     */   
/*     */   public SpiderEntity(EntityType<? extends SpiderEntity> entityType, World world) {
/*  54 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  59 */     this.goalSelector.add(1, (Goal)new SwimGoal(this));
/*  60 */     this.goalSelector.add(2, (Goal)new FleeEntityGoal(this, ArmadilloEntity.class, 6.0F, 1.0D, 1.2D, entity -> !((ArmadilloEntity)entity).isNotIdle()));
/*  61 */     this.goalSelector.add(3, (Goal)new PounceAtTargetGoal(this, 0.4F));
/*  62 */     this.goalSelector.add(4, (Goal)new AttackGoal(this));
/*  63 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal(this, 0.8D));
/*  64 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  65 */     this.goalSelector.add(6, (Goal)new LookAroundGoal(this));
/*  66 */     this.targetSelector.add(1, (Goal)new RevengeGoal(this, new Class[0]));
/*  67 */     this.targetSelector.add(2, (Goal)new TargetGoal<>(this, PlayerEntity.class));
/*  68 */     this.targetSelector.add(3, (Goal)new TargetGoal<>(this, IronGolemEntity.class));
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/*  73 */     return (EntityNavigation)new SpiderNavigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  78 */     super.initDataTracker(builder);
/*  79 */     builder.add(SPIDER_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  84 */     super.tick();
/*  85 */     if (!(getWorld()).isClient) {
/*  86 */       setClimbingWall(this.horizontalCollision);
/*     */     }
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSpiderAttributes() {
/*  91 */     return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 16.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  96 */     return SoundEvents.ENTITY_SPIDER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 101 */     return SoundEvents.ENTITY_SPIDER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 106 */     return SoundEvents.ENTITY_SPIDER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 111 */     playSound(SoundEvents.ENTITY_SPIDER_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isClimbing() {
/* 116 */     return isClimbingWall();
/*     */   }
/*     */ 
/*     */   
/*     */   public void slowMovement(BlockState state, Vec3d multiplier) {
/* 121 */     if (!state.isOf(Blocks.COBWEB)) {
/* 122 */       super.slowMovement(state, multiplier);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHaveStatusEffect(StatusEffectInstance effect) {
/* 128 */     return effect.equals(StatusEffects.POISON) ? false : super.canHaveStatusEffect(effect);
/*     */   }
/*     */   
/*     */   public boolean isClimbingWall() {
/* 132 */     return ((((Byte)this.dataTracker.get(SPIDER_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public void setClimbingWall(boolean climbing) {
/* 136 */     byte b = ((Byte)this.dataTracker.get(SPIDER_FLAGS)).byteValue();
/* 137 */     if (climbing) {
/* 138 */       b = (byte)(b | 0x1);
/*     */     } else {
/* 140 */       b = (byte)(b & 0xFFFFFFFE);
/*     */     } 
/*     */     
/* 143 */     this.dataTracker.set(SPIDER_FLAGS, Byte.valueOf(b));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 149 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/* 150 */     Random random = world.getRandom();
/* 151 */     if (random.nextInt(100) == 0) {
/* 152 */       SkeletonEntity skeletonEntity = (SkeletonEntity)EntityType.SKELETON.create(getWorld(), SpawnReason.JOCKEY);
/* 153 */       if (skeletonEntity != null) {
/* 154 */         skeletonEntity.refreshPositionAndAngles(getX(), getY(), getZ(), getYaw(), 0.0F);
/* 155 */         skeletonEntity.initialize(world, difficulty, spawnReason, (EntityData)null);
/* 156 */         skeletonEntity.startRiding((Entity)this);
/*     */       } 
/*     */     } 
/*     */     
/* 160 */     if (entityData == null) {
/* 161 */       entityData = new SpiderData();
/* 162 */       if (world.getDifficulty() == Difficulty.HARD && random.nextFloat() < 0.1F * difficulty.getClampedLocalDifficulty()) {
/* 163 */         ((SpiderData)entityData).setEffect(random);
/*     */       }
/*     */     } 
/*     */     
/* 167 */     if (entityData instanceof SpiderData) { SpiderData spiderData = (SpiderData)entityData;
/* 168 */       RegistryEntry<StatusEffect> registryEntry = spiderData.effect;
/* 169 */       if (registryEntry != null) {
/* 170 */         addStatusEffect(new StatusEffectInstance(registryEntry, -1));
/*     */       } }
/*     */ 
/*     */     
/* 174 */     return entityData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getVehicleAttachmentPos(Entity vehicle) {
/* 179 */     return (vehicle.getWidth() <= getWidth()) ? new Vec3d(0.0D, 0.3125D * getScale(), 0.0D) : super.getVehicleAttachmentPos(vehicle);
/*     */   }
/*     */   
/*     */   private static class AttackGoal extends MeleeAttackGoal {
/*     */     public AttackGoal(SpiderEntity spider) {
/* 184 */       super(spider, 1.0D, true);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 189 */       return (super.canStart() && !this.mob.hasPassengers());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 194 */       float f = this.mob.getBrightnessAtEyes();
/* 195 */       if (f >= 0.5F && this.mob.getRandom().nextInt(100) == 0) {
/* 196 */         this.mob.setTarget((LivingEntity)null);
/* 197 */         return false;
/*     */       } 
/* 199 */       return super.shouldContinue();
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SpiderData
/*     */     implements EntityData {
/*     */     @Nullable
/*     */     public RegistryEntry<StatusEffect> effect;
/*     */     
/*     */     public void setEffect(Random random) {
/* 209 */       int i = random.nextInt(5);
/* 210 */       if (i <= 1) {
/* 211 */         this.effect = StatusEffects.SPEED;
/* 212 */       } else if (i <= 2) {
/* 213 */         this.effect = StatusEffects.STRENGTH;
/* 214 */       } else if (i <= 3) {
/* 215 */         this.effect = StatusEffects.REGENERATION;
/* 216 */       } else if (i <= 4) {
/* 217 */         this.effect = StatusEffects.INVISIBILITY;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TargetGoal<T extends LivingEntity> extends ActiveTargetGoal<T> {
/*     */     public TargetGoal(SpiderEntity spider, Class<T> targetEntityClass) {
/* 224 */       super(spider, targetEntityClass, true);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 229 */       float f = this.mob.getBrightnessAtEyes();
/* 230 */       return (f >= 0.5F) ? false : super.canStart();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SpiderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */