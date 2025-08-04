/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RavagerEntity extends RaiderEntity {
/*     */   private static final Predicate<Entity> CAN_KNOCK_BACK_WITH_ROAR;
/*     */   
/*     */   static {
/*  46 */     CAN_KNOCK_BACK_WITH_ROAR = (entity -> (!(entity instanceof RavagerEntity) && entity.isAlive()));
/*  47 */     CAN_KNOCK_BACK_WITH_ROAR_NO_MOB_GRIEFING = (entity -> (CAN_KNOCK_BACK_WITH_ROAR.test(entity) && !entity.getType().equals(EntityType.ARMOR_STAND)));
/*     */     
/*  49 */     CAN_KNOCK_BACK_WITH_ROAR_ON_CLIENT = (entity -> (!(entity instanceof RavagerEntity) && entity.isAlive() && entity.isLogicalSideForUpdatingMovement()));
/*     */   }
/*     */   private static final Predicate<Entity> CAN_KNOCK_BACK_WITH_ROAR_NO_MOB_GRIEFING; private static final Predicate<LivingEntity> CAN_KNOCK_BACK_WITH_ROAR_ON_CLIENT;
/*     */   private static final double field_30480 = 0.3D;
/*     */   private static final double field_30481 = 0.35D;
/*     */   private static final int field_30482 = 8356754;
/*     */   private static final float STUNNED_PARTICLE_BLUE = 0.57254905F;
/*     */   private static final float STUNNED_PARTICLE_GREEN = 0.5137255F;
/*     */   private static final float STUNNED_PARTICLE_RED = 0.49803922F;
/*     */   public static final int field_30486 = 10;
/*     */   public static final int field_30479 = 40;
/*     */   private static final int DEFAULT_ATTACK_TICK = 0;
/*     */   private static final int DEFAULT_STUN_TICK = 0;
/*     */   private static final int DEFAULT_ROAR_TICK = 0;
/*     */   private int attackTick;
/*     */   private int stunTick;
/*     */   private int roarTick;
/*     */   
/*     */   public RavagerEntity(EntityType<? extends RavagerEntity> entityType, World world) {
/*  68 */     super(entityType, world); this.attackTick = 0; this.stunTick = 0; this.roarTick = 0;
/*  69 */     this.experiencePoints = 20;
/*  70 */     setPathfindingPenalty(PathNodeType.LEAVES, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  75 */     super.initGoals();
/*  76 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  77 */     this.goalSelector.add(4, (Goal)new MeleeAttackGoal((PathAwareEntity)this, 1.0D, true));
/*  78 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal((PathAwareEntity)this, 0.4D));
/*  79 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  80 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 8.0F));
/*  81 */     this.targetSelector.add(2, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  82 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true));
/*  83 */     this.targetSelector.add(4, (Goal)new ActiveTargetGoal((MobEntity)this, MerchantEntity.class, true, (entity, world) -> !entity.isBaby()));
/*  84 */     this.targetSelector.add(4, (Goal)new ActiveTargetGoal((MobEntity)this, IronGolemEntity.class, true));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateGoalControls() {
/*  89 */     boolean bl = (!(getControllingPassenger() instanceof MobEntity) || getControllingPassenger().getType().isIn(EntityTypeTags.RAIDERS));
/*  90 */     boolean bl2 = !(getVehicle() instanceof net.minecraft.entity.vehicle.AbstractBoatEntity);
/*  91 */     this.goalSelector.setControlEnabled(Goal.Control.MOVE, bl);
/*  92 */     this.goalSelector.setControlEnabled(Goal.Control.JUMP, (bl && bl2));
/*  93 */     this.goalSelector.setControlEnabled(Goal.Control.LOOK, bl);
/*  94 */     this.goalSelector.setControlEnabled(Goal.Control.TARGET, bl);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createRavagerAttributes() {
/*  98 */     return HostileEntity.createHostileAttributes()
/*  99 */       .add(EntityAttributes.MAX_HEALTH, 100.0D)
/* 100 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.3D)
/* 101 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.75D)
/* 102 */       .add(EntityAttributes.ATTACK_DAMAGE, 12.0D)
/* 103 */       .add(EntityAttributes.ATTACK_KNOCKBACK, 1.5D)
/* 104 */       .add(EntityAttributes.FOLLOW_RANGE, 32.0D)
/* 105 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 110 */     super.writeCustomData(view);
/* 111 */     view.putInt("AttackTick", this.attackTick);
/* 112 */     view.putInt("StunTick", this.stunTick);
/* 113 */     view.putInt("RoarTick", this.roarTick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 118 */     super.readCustomData(view);
/* 119 */     this.attackTick = view.getInt("AttackTick", 0);
/* 120 */     this.stunTick = view.getInt("StunTick", 0);
/* 121 */     this.roarTick = view.getInt("RoarTick", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/* 126 */     return SoundEvents.ENTITY_RAVAGER_CELEBRATE;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 131 */     return 45;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 136 */     super.tickMovement();
/* 137 */     if (!isAlive())
/* 138 */       return;  if (isImmobile()) {
/* 139 */       getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(0.0D);
/*     */     } else {
/* 141 */       double d = (getTarget() != null) ? 0.35D : 0.3D;
/* 142 */       double e = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).getBaseValue();
/* 143 */       getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(MathHelper.lerp(0.1D, e, d));
/*     */     } 
/*     */     
/* 146 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (this.horizontalCollision && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 147 */         boolean bl = false;
/* 148 */         Box box = getBoundingBox().expand(0.2D);
/*     */         
/* 150 */         for (BlockPos blockPos : BlockPos.iterate(MathHelper.floor(box.minX), MathHelper.floor(box.minY), MathHelper.floor(box.minZ), MathHelper.floor(box.maxX), MathHelper.floor(box.maxY), MathHelper.floor(box.maxZ))) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 158 */           BlockState blockState = serverWorld.getBlockState(blockPos);
/* 159 */           Block block = blockState.getBlock();
/* 160 */           if (block instanceof net.minecraft.block.LeavesBlock) {
/* 161 */             bl = (serverWorld.breakBlock(blockPos, true, (Entity)this) || bl);
/*     */           }
/*     */         } 
/*     */         
/* 165 */         if (!bl && isOnGround()) {
/* 166 */           jump();
/*     */         }
/*     */       }  }
/*     */     
/* 170 */     if (this.roarTick > 0) {
/* 171 */       this.roarTick--;
/* 172 */       if (this.roarTick == 10) {
/* 173 */         roar();
/*     */       }
/*     */     } 
/*     */     
/* 177 */     if (this.attackTick > 0) {
/* 178 */       this.attackTick--;
/*     */     }
/*     */     
/* 181 */     if (this.stunTick > 0) {
/* 182 */       this.stunTick--;
/* 183 */       spawnStunnedParticles();
/* 184 */       if (this.stunTick == 0) {
/* 185 */         playSound(SoundEvents.ENTITY_RAVAGER_ROAR, 1.0F, 1.0F);
/* 186 */         this.roarTick = 20;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void spawnStunnedParticles() {
/* 193 */     if (this.random.nextInt(6) == 0) {
/* 194 */       double d = getX() - getWidth() * Math.sin((this.bodyYaw * 0.017453292F)) + this.random.nextDouble() * 0.6D - 0.3D;
/* 195 */       double e = getY() + getHeight() - 0.3D;
/* 196 */       double f = getZ() + getWidth() * Math.cos((this.bodyYaw * 0.017453292F)) + this.random.nextDouble() * 0.6D - 0.3D;
/* 197 */       getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, 0.49803922F, 0.5137255F, 0.57254905F), d, e, f, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isImmobile() {
/* 203 */     return (super.isImmobile() || this.attackTick > 0 || this.stunTick > 0 || this.roarTick > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSee(Entity entity) {
/* 208 */     return (this.stunTick > 0 || this.roarTick > 0) ? false : super.canSee(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void knockback(LivingEntity target) {
/* 213 */     if (this.roarTick == 0) {
/* 214 */       if (this.random.nextDouble() < 0.5D) {
/* 215 */         this.stunTick = 40;
/* 216 */         playSound(SoundEvents.ENTITY_RAVAGER_STUNNED, 1.0F, 1.0F);
/* 217 */         getWorld().sendEntityStatus((Entity)this, (byte)39);
/* 218 */         target.pushAwayFrom((Entity)this);
/*     */       } else {
/* 220 */         knockBack((Entity)target);
/*     */       } 
/*     */       
/* 223 */       target.velocityModified = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void roar() {
/* 228 */     if (isAlive()) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 229 */         Predicate<Entity> predicate = serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) ? CAN_KNOCK_BACK_WITH_ROAR : CAN_KNOCK_BACK_WITH_ROAR_NO_MOB_GRIEFING;
/*     */ 
/*     */ 
/*     */         
/* 233 */         List<? extends LivingEntity> list = getWorld().getEntitiesByClass(LivingEntity.class, getBoundingBox().expand(4.0D), predicate); for (LivingEntity livingEntity : list) {
/* 234 */           if (!(livingEntity instanceof IllagerEntity)) {
/* 235 */             livingEntity.damage(serverWorld, getDamageSources().mobAttack((LivingEntity)this), 6.0F);
/*     */           }
/*     */           
/* 238 */           if (!(livingEntity instanceof PlayerEntity)) {
/* 239 */             knockBack((Entity)livingEntity);
/*     */           }
/*     */         } 
/*     */         
/* 243 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 244 */         serverWorld.sendEntityStatus((Entity)this, (byte)69); }
/*     */        }
/*     */   
/*     */   }
/*     */   private void roarKnockBackOnClient() {
/* 249 */     List<? extends LivingEntity> list = getWorld().getEntitiesByClass(LivingEntity.class, getBoundingBox().expand(4.0D), CAN_KNOCK_BACK_WITH_ROAR_ON_CLIENT);
/* 250 */     for (LivingEntity livingEntity : list) {
/* 251 */       knockBack((Entity)livingEntity);
/*     */     }
/*     */   }
/*     */   
/*     */   private void knockBack(Entity entity) {
/* 256 */     double d = entity.getX() - getX();
/* 257 */     double e = entity.getZ() - getZ();
/* 258 */     double f = Math.max(d * d + e * e, 0.001D);
/* 259 */     entity.addVelocity(d / f * 4.0D, 0.2D, e / f * 4.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 264 */     if (status == 4) {
/* 265 */       this.attackTick = 10;
/* 266 */       playSound(SoundEvents.ENTITY_RAVAGER_ATTACK, 1.0F, 1.0F);
/* 267 */     } else if (status == 39) {
/* 268 */       this.stunTick = 40;
/* 269 */     } else if (status == 69) {
/* 270 */       addRoarParticlesOnClient();
/* 271 */       roarKnockBackOnClient();
/*     */     } 
/*     */     
/* 274 */     super.handleStatus(status);
/*     */   }
/*     */   
/*     */   private void addRoarParticlesOnClient() {
/* 278 */     Vec3d vec3d = getBoundingBox().getCenter();
/*     */     
/* 280 */     for (int i = 0; i < 40; i++) {
/* 281 */       double d = this.random.nextGaussian() * 0.2D;
/* 282 */       double e = this.random.nextGaussian() * 0.2D;
/* 283 */       double f = this.random.nextGaussian() * 0.2D;
/* 284 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.POOF, vec3d.x, vec3d.y, vec3d.z, d, e, f);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getAttackTick() {
/* 289 */     return this.attackTick;
/*     */   }
/*     */   
/*     */   public int getStunTick() {
/* 293 */     return this.stunTick;
/*     */   }
/*     */   
/*     */   public int getRoarTick() {
/* 297 */     return this.roarTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 302 */     this.attackTick = 10;
/* 303 */     world.sendEntityStatus((Entity)this, (byte)4);
/* 304 */     playSound(SoundEvents.ENTITY_RAVAGER_ATTACK, 1.0F, 1.0F);
/* 305 */     return super.tryAttack(world, target);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 311 */     return SoundEvents.ENTITY_RAVAGER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 316 */     return SoundEvents.ENTITY_RAVAGER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 321 */     return SoundEvents.ENTITY_RAVAGER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 326 */     playSound(SoundEvents.ENTITY_RAVAGER_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 331 */     return !world.containsFluid(getBoundingBox());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {}
/*     */ 
/*     */   
/*     */   public boolean canLead() {
/* 340 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box getAttackBox() {
/* 345 */     Box box = super.getAttackBox();
/* 346 */     return box.contract(0.05D, 0.0D, 0.05D);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\RavagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */