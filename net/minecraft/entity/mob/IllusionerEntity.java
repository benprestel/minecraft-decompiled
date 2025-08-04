/*     */ package net.minecraft.entity.mob;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.BowAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.entity.raid.RaiderEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class IllusionerEntity extends SpellcastingIllagerEntity implements RangedAttackMob {
/*     */   private static final int field_30473 = 4;
/*     */   private static final int field_30471 = 3;
/*     */   public static final int field_30472 = 3;
/*     */   private int mirrorSpellTimer;
/*     */   private final Vec3d[][] mirrorCopyOffsets;
/*     */   
/*     */   public IllusionerEntity(EntityType<? extends IllusionerEntity> entityType, World world) {
/*  49 */     super((EntityType)entityType, world);
/*  50 */     this.experiencePoints = 5;
/*  51 */     this.mirrorCopyOffsets = new Vec3d[2][4];
/*     */     
/*  53 */     for (int i = 0; i < 4; i++) {
/*  54 */       this.mirrorCopyOffsets[0][i] = Vec3d.ZERO;
/*  55 */       this.mirrorCopyOffsets[1][i] = Vec3d.ZERO;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  61 */     super.initGoals();
/*  62 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  63 */     this.goalSelector.add(1, new SpellcastingIllagerEntity.LookAtTargetGoal(this));
/*  64 */     this.goalSelector.add(3, (Goal)new FleeEntityGoal((PathAwareEntity)this, CreakingEntity.class, 8.0F, 1.0D, 1.2D));
/*  65 */     this.goalSelector.add(4, new GiveInvisibilityGoal(this));
/*  66 */     this.goalSelector.add(5, new BlindTargetGoal(this));
/*  67 */     this.goalSelector.add(6, (Goal)new BowAttackGoal((HostileEntity)this, 0.5D, 20, 15.0F));
/*  68 */     this.goalSelector.add(8, (Goal)new WanderAroundGoal((PathAwareEntity)this, 0.6D));
/*  69 */     this.goalSelector.add(9, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 3.0F, 1.0F));
/*  70 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 8.0F));
/*  71 */     this.targetSelector.add(1, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { RaiderEntity.class })).setGroupRevenge(new Class[0]));
/*  72 */     this.targetSelector.add(2, (Goal)(new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true)).setMaxTimeWithoutVisibility(300));
/*  73 */     this.targetSelector.add(3, (Goal)(new ActiveTargetGoal((MobEntity)this, MerchantEntity.class, false)).setMaxTimeWithoutVisibility(300));
/*  74 */     this.targetSelector.add(3, (Goal)(new ActiveTargetGoal((MobEntity)this, IronGolemEntity.class, false)).setMaxTimeWithoutVisibility(300));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createIllusionerAttributes() {
/*  78 */     return HostileEntity.createHostileAttributes()
/*  79 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.5D)
/*  80 */       .add(EntityAttributes.FOLLOW_RANGE, 18.0D)
/*  81 */       .add(EntityAttributes.MAX_HEALTH, 32.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  86 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.BOW));
/*  87 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  92 */     super.tickMovement();
/*  93 */     if ((getWorld()).isClient && isInvisible()) {
/*  94 */       this.mirrorSpellTimer--;
/*  95 */       if (this.mirrorSpellTimer < 0) {
/*  96 */         this.mirrorSpellTimer = 0;
/*     */       }
/*     */       
/*  99 */       if (this.hurtTime == 1 || this.age % 1200 == 0) {
/* 100 */         this.mirrorSpellTimer = 3;
/* 101 */         float f = -6.0F;
/* 102 */         int i = 13;
/*     */         int j;
/* 104 */         for (j = 0; j < 4; j++) {
/* 105 */           this.mirrorCopyOffsets[0][j] = this.mirrorCopyOffsets[1][j];
/* 106 */           this.mirrorCopyOffsets[1][j] = new Vec3d((-6.0F + this.random.nextInt(13)) * 0.5D, Math.max(0, this.random.nextInt(6) - 4), (-6.0F + this.random.nextInt(13)) * 0.5D);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 111 */         for (j = 0; j < 16; j++) {
/* 112 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.CLOUD, getParticleX(0.5D), getRandomBodyY(), getBodyZ(0.5D), 0.0D, 0.0D, 0.0D);
/*     */         }
/*     */         
/* 115 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_ILLUSIONER_MIRROR_MOVE, getSoundCategory(), 1.0F, 1.0F, false);
/*     */       }
/* 117 */       else if (this.hurtTime == this.maxHurtTime - 1) {
/* 118 */         this.mirrorSpellTimer = 3;
/*     */         
/* 120 */         for (int k = 0; k < 4; k++) {
/* 121 */           this.mirrorCopyOffsets[0][k] = this.mirrorCopyOffsets[1][k];
/* 122 */           this.mirrorCopyOffsets[1][k] = new Vec3d(0.0D, 0.0D, 0.0D);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getCelebratingSound() {
/* 130 */     return SoundEvents.ENTITY_ILLUSIONER_AMBIENT;
/*     */   }
/*     */   
/*     */   public Vec3d[] getMirrorCopyOffsets(float tickProgress) {
/* 134 */     if (this.mirrorSpellTimer <= 0) {
/* 135 */       return this.mirrorCopyOffsets[1];
/*     */     }
/* 137 */     double d = ((this.mirrorSpellTimer - tickProgress) / 3.0F);
/* 138 */     d = Math.pow(d, 0.25D);
/* 139 */     Vec3d[] vec3ds = new Vec3d[4];
/*     */     
/* 141 */     for (int i = 0; i < 4; i++) {
/* 142 */       vec3ds[i] = this.mirrorCopyOffsets[1][i].multiply(1.0D - d).add(this.mirrorCopyOffsets[0][i].multiply(d));
/*     */     }
/*     */     
/* 145 */     return vec3ds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 151 */     return SoundEvents.ENTITY_ILLUSIONER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 156 */     return SoundEvents.ENTITY_ILLUSIONER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 161 */     return SoundEvents.ENTITY_ILLUSIONER_HURT;
/*     */   }
/*     */   
/*     */   protected SoundEvent getCastSpellSound()
/*     */   {
/* 166 */     return SoundEvents.ENTITY_ILLUSIONER_CAST_SPELL;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addBonusForWave(ServerWorld world, int wave, boolean unused) {}
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 175 */     ItemStack itemStack = getStackInHand(ProjectileUtil.getHandPossiblyHolding((LivingEntity)this, Items.BOW));
/* 176 */     ItemStack itemStack2 = getProjectileType(itemStack);
/* 177 */     PersistentProjectileEntity persistentProjectileEntity = ProjectileUtil.createArrowProjectile((LivingEntity)this, itemStack2, pullProgress, itemStack);
/* 178 */     double d = target.getX() - getX();
/* 179 */     double e = target.getBodyY(0.3333333333333333D) - persistentProjectileEntity.getY();
/* 180 */     double f = target.getZ() - getZ();
/* 181 */     double g = Math.sqrt(d * d + f * f);
/* 182 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 183 */       ProjectileEntity.spawnWithVelocity((ProjectileEntity)persistentProjectileEntity, serverWorld, itemStack2, d, e + g * 0.20000000298023224D, f, 1.6F, (14 - serverWorld
/* 184 */           .getDifficulty().getId() * 4)); }
/*     */ 
/*     */ 
/*     */     
/* 188 */     playSound(SoundEvents.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (getRandom().nextFloat() * 0.4F + 0.8F));
/*     */   }
/*     */   private class BlindTargetGoal extends SpellcastingIllagerEntity.CastSpellGoal {
/*     */     private int targetId;
/*     */     BlindTargetGoal(IllusionerEntity illusionerEntity) { super(illusionerEntity); }
/* 193 */     public boolean canStart() { if (!super.canStart()) return false;  if (this.field_7299.getTarget() == null) return false;  if (this.field_7299.getTarget().getId() == this.targetId) return false;  return !!this.field_7299.getWorld().getLocalDifficulty(this.field_7299.getBlockPos()).isHarderThan(Difficulty.NORMAL.ordinal()); } public void start() { super.start(); LivingEntity livingEntity = this.field_7299.getTarget(); if (livingEntity != null) this.targetId = livingEntity.getId();  } protected int getSpellTicks() { return 20; } protected int startTimeDelay() { return 180; } protected void castSpell() { this.field_7299.getTarget().addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 400), (Entity)this.field_7299); } protected SoundEvent getSoundPrepare() { return SoundEvents.ENTITY_ILLUSIONER_PREPARE_BLINDNESS; } protected SpellcastingIllagerEntity.Spell getSpell() { return SpellcastingIllagerEntity.Spell.BLINDNESS; } } public IllagerEntity.State getState() { if (isSpellcasting()) {
/* 194 */       return IllagerEntity.State.SPELLCASTING;
/*     */     }
/* 196 */     if (isAttacking()) return IllagerEntity.State.BOW_AND_ARROW;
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
/* 280 */     return IllagerEntity.State.CROSSED; } private class GiveInvisibilityGoal extends SpellcastingIllagerEntity.CastSpellGoal { protected SpellcastingIllagerEntity.Spell getSpell() { return SpellcastingIllagerEntity.Spell.DISAPPEAR; }
/*     */ 
/*     */     
/*     */     GiveInvisibilityGoal(IllusionerEntity illusionerEntity) {
/*     */       super(illusionerEntity);
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/*     */       return !super.canStart() ? false : (!this.field_7300.hasStatusEffect(StatusEffects.INVISIBILITY));
/*     */     }
/*     */     
/*     */     protected int getSpellTicks() {
/*     */       return 20;
/*     */     }
/*     */     
/*     */     protected int startTimeDelay() {
/*     */       return 340;
/*     */     }
/*     */     
/*     */     protected void castSpell() {
/*     */       this.field_7300.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 1200));
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     protected SoundEvent getSoundPrepare() {
/*     */       return SoundEvents.ENTITY_ILLUSIONER_PREPARE_MIRROR;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\IllusionerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */