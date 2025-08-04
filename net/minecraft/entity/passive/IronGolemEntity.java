/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.IronGolemLookGoal;
/*     */ import net.minecraft.entity.ai.goal.IronGolemWanderAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.TrackIronGolemTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundPointOfInterestGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderNearTargetGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.Angerable;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.SpawnHelper;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IronGolemEntity
/*     */   extends GolemEntity
/*     */   implements Angerable
/*     */ {
/*     */   protected static final TrackedData<Byte> IRON_GOLEM_FLAGS = DataTracker.registerData(IronGolemEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final int HEALTH_PER_INGOT = 25;
/*     */   private static final boolean DEFAULT_PLAYER_CREATED = false;
/*     */   private int attackTicksLeft;
/*     */   private int lookingAtVillagerTicksLeft;
/*     */   private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
/*     */   private int angerTime;
/*     */   @Nullable
/*     */   private UUID angryAt;
/*     */   
/*     */   public IronGolemEntity(EntityType<? extends IronGolemEntity> entityType, World world) {
/*  67 */     super((EntityType)entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  72 */     this.goalSelector.add(1, (Goal)new MeleeAttackGoal(this, 1.0D, true));
/*  73 */     this.goalSelector.add(2, (Goal)new WanderNearTargetGoal(this, 0.9D, 32.0F));
/*  74 */     this.goalSelector.add(2, (Goal)new WanderAroundPointOfInterestGoal(this, 0.6D, false));
/*  75 */     this.goalSelector.add(4, (Goal)new IronGolemWanderAroundGoal(this, 0.6D));
/*  76 */     this.goalSelector.add(5, (Goal)new IronGolemLookGoal(this));
/*  77 */     this.goalSelector.add(7, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  78 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/*  79 */     this.targetSelector.add(1, (Goal)new TrackIronGolemTargetGoal(this));
/*  80 */     this.targetSelector.add(2, (Goal)new RevengeGoal(this, new Class[0]));
/*  81 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
/*     */     
/*  83 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, MobEntity.class, 5, false, false, (entity, world) -> (entity instanceof net.minecraft.entity.mob.Monster && !(entity instanceof net.minecraft.entity.mob.CreeperEntity))));
/*  84 */     this.targetSelector.add(4, (Goal)new UniversalAngerGoal((MobEntity)this, false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  89 */     super.initDataTracker(builder);
/*  90 */     builder.add(IRON_GOLEM_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createIronGolemAttributes() {
/*  94 */     return MobEntity.createMobAttributes()
/*  95 */       .add(EntityAttributes.MAX_HEALTH, 100.0D)
/*  96 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.25D)
/*  97 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0D)
/*  98 */       .add(EntityAttributes.ATTACK_DAMAGE, 15.0D)
/*  99 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getNextAirUnderwater(int air) {
/* 104 */     return air;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void pushAway(Entity entity) {
/* 109 */     if (entity instanceof net.minecraft.entity.mob.Monster && !(entity instanceof net.minecraft.entity.mob.CreeperEntity) && getRandom().nextInt(20) == 0) {
/* 110 */       setTarget((LivingEntity)entity);
/*     */     }
/*     */     
/* 113 */     super.pushAway(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 118 */     super.tickMovement();
/* 119 */     if (this.attackTicksLeft > 0) {
/* 120 */       this.attackTicksLeft--;
/*     */     }
/*     */     
/* 123 */     if (this.lookingAtVillagerTicksLeft > 0) {
/* 124 */       this.lookingAtVillagerTicksLeft--;
/*     */     }
/*     */     
/* 127 */     if (!(getWorld()).isClient) {
/* 128 */       tickAngerLogic((ServerWorld)getWorld(), true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldSpawnSprintingParticles() {
/* 134 */     return (getVelocity().horizontalLengthSquared() > 2.500000277905201E-7D && this.random.nextInt(5) == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(EntityType<?> type) {
/* 139 */     if (isPlayerCreated() && type == EntityType.PLAYER) {
/* 140 */       return false;
/*     */     }
/* 142 */     return (type == EntityType.CREEPER) ? false : super.canTarget(type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 148 */     super.writeCustomData(view);
/* 149 */     view.putBoolean("PlayerCreated", isPlayerCreated());
/* 150 */     writeAngerToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 155 */     super.readCustomData(view);
/* 156 */     setPlayerCreated(view.getBoolean("PlayerCreated", false));
/* 157 */     readAngerFromData(getWorld(), view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void chooseRandomAngerTime() {
/* 162 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngerTime(int angerTime) {
/* 167 */     this.angerTime = angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAngerTime() {
/* 172 */     return this.angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngryAt(@Nullable UUID angryAt) {
/* 177 */     this.angryAt = angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getAngryAt() {
/* 183 */     return this.angryAt;
/*     */   }
/*     */   
/*     */   private float getAttackDamage() {
/* 187 */     return (float)getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 192 */     this.attackTicksLeft = 10;
/* 193 */     world.sendEntityStatus((Entity)this, (byte)4);
/* 194 */     float f = getAttackDamage();
/* 195 */     float g = ((int)f > 0) ? (f / 2.0F + this.random.nextInt((int)f)) : f;
/* 196 */     DamageSource damageSource = getDamageSources().mobAttack((LivingEntity)this);
/* 197 */     boolean bl = target.damage(world, damageSource, g);
/* 198 */     if (bl) {
/* 199 */       LivingEntity livingEntity = (LivingEntity)target; double d = (target instanceof LivingEntity) ? livingEntity.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE) : 0.0D;
/* 200 */       double e = Math.max(0.0D, 1.0D - d);
/* 201 */       target.setVelocity(target.getVelocity().add(0.0D, 0.4000000059604645D * e, 0.0D));
/* 202 */       EnchantmentHelper.onTargetDamaged(world, target, damageSource);
/*     */     } 
/*     */     
/* 205 */     playSound(SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 1.0F, 1.0F);
/* 206 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 211 */     Cracks.CrackLevel crackLevel = getCrackLevel();
/* 212 */     boolean bl = super.damage(world, source, amount);
/* 213 */     if (bl && getCrackLevel() != crackLevel) {
/* 214 */       playSound(SoundEvents.ENTITY_IRON_GOLEM_DAMAGE, 1.0F, 1.0F);
/*     */     }
/*     */     
/* 217 */     return bl;
/*     */   }
/*     */   
/*     */   public Cracks.CrackLevel getCrackLevel() {
/* 221 */     return Cracks.IRON_GOLEM.getCrackLevel(getHealth() / getMaxHealth());
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 226 */     if (status == 4) {
/* 227 */       this.attackTicksLeft = 10;
/* 228 */       playSound(SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 1.0F, 1.0F);
/* 229 */     } else if (status == 11) {
/* 230 */       this.lookingAtVillagerTicksLeft = 400;
/* 231 */     } else if (status == 34) {
/* 232 */       this.lookingAtVillagerTicksLeft = 0;
/*     */     } else {
/* 234 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getAttackTicksLeft() {
/* 239 */     return this.attackTicksLeft;
/*     */   }
/*     */   
/*     */   public void setLookingAtVillager(boolean lookingAtVillager) {
/* 243 */     if (lookingAtVillager) {
/* 244 */       this.lookingAtVillagerTicksLeft = 400;
/* 245 */       getWorld().sendEntityStatus((Entity)this, (byte)11);
/*     */     } else {
/* 247 */       this.lookingAtVillagerTicksLeft = 0;
/* 248 */       getWorld().sendEntityStatus((Entity)this, (byte)34);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 254 */     return SoundEvents.ENTITY_IRON_GOLEM_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 259 */     return SoundEvents.ENTITY_IRON_GOLEM_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 264 */     ItemStack itemStack = player.getStackInHand(hand);
/* 265 */     if (!itemStack.isOf(Items.IRON_INGOT)) {
/* 266 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 268 */     float f = getHealth();
/* 269 */     heal(25.0F);
/* 270 */     if (getHealth() == f) {
/* 271 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 273 */     float g = 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F;
/* 274 */     playSound(SoundEvents.ENTITY_IRON_GOLEM_REPAIR, 1.0F, g);
/* 275 */     itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 276 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 283 */     playSound(SoundEvents.ENTITY_IRON_GOLEM_STEP, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public int getLookingAtVillagerTicks() {
/* 287 */     return this.lookingAtVillagerTicksLeft;
/*     */   }
/*     */   
/*     */   public boolean isPlayerCreated() {
/* 291 */     return ((((Byte)this.dataTracker.get(IRON_GOLEM_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public void setPlayerCreated(boolean playerCreated) {
/* 295 */     byte b = ((Byte)this.dataTracker.get(IRON_GOLEM_FLAGS)).byteValue();
/* 296 */     if (playerCreated) {
/* 297 */       this.dataTracker.set(IRON_GOLEM_FLAGS, Byte.valueOf((byte)(b | 0x1)));
/*     */     } else {
/* 299 */       this.dataTracker.set(IRON_GOLEM_FLAGS, Byte.valueOf((byte)(b & 0xFFFFFFFE)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 305 */     super.onDeath(damageSource);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 310 */     BlockPos blockPos = getBlockPos();
/* 311 */     BlockPos blockPos2 = blockPos.down();
/* 312 */     BlockState blockState = world.getBlockState(blockPos2);
/* 313 */     if (blockState.hasSolidTopSurface((BlockView)world, blockPos2, (Entity)this)) {
/*     */ 
/*     */       
/* 316 */       for (int i = 1; i < 3; i++) {
/* 317 */         BlockPos blockPos3 = blockPos.up(i);
/* 318 */         BlockState blockState2 = world.getBlockState(blockPos3);
/* 319 */         if (!SpawnHelper.isClearForSpawn((BlockView)world, blockPos3, blockState2, blockState2.getFluidState(), EntityType.IRON_GOLEM)) {
/* 320 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 324 */       return (SpawnHelper.isClearForSpawn((BlockView)world, blockPos, world.getBlockState(blockPos), Fluids.EMPTY.getDefaultState(), EntityType.IRON_GOLEM) && world
/* 325 */         .doesNotIntersectEntities((Entity)this));
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 331 */     return new Vec3d(0.0D, (0.875F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\IronGolemEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */