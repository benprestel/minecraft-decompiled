/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Ownable;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EvokerFangsEntity
/*     */   extends Entity
/*     */   implements Ownable
/*     */ {
/*     */   public static final int field_30662 = 20;
/*     */   public static final int field_30663 = 2;
/*     */   public static final int field_30664 = 14;
/*     */   private static final int DEFAULT_WARMUP = 0;
/*     */   
/*     */   public EvokerFangsEntity(EntityType<? extends EvokerFangsEntity> entityType, World world) {
/*  33 */     super(entityType, world); this.warmup = 0; this.ticksLeft = 22;
/*     */   } private int warmup; private boolean startedAttack; private int ticksLeft; private boolean playingAnimation; @Nullable
/*     */   private LazyEntityReference<LivingEntity> owner;
/*     */   public EvokerFangsEntity(World world, double x, double y, double z, float yaw, int warmup, LivingEntity owner) {
/*  37 */     this(EntityType.EVOKER_FANGS, world);
/*  38 */     this.warmup = warmup;
/*  39 */     setOwner(owner);
/*  40 */     setYaw(yaw * 57.295776F);
/*  41 */     setPosition(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {}
/*     */ 
/*     */   
/*     */   public void setOwner(@Nullable LivingEntity owner) {
/*  49 */     this.owner = (owner != null) ? new LazyEntityReference((UniquelyIdentifiable)owner) : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getOwner() {
/*  54 */     return (LivingEntity)LazyEntityReference.resolve(this.owner, (EntityQueriable)getWorld(), LivingEntity.class);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  59 */     this.warmup = view.getInt("Warmup", 0);
/*  60 */     this.owner = LazyEntityReference.fromData(view, "Owner");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  65 */     view.putInt("Warmup", this.warmup);
/*  66 */     LazyEntityReference.writeData(this.owner, view, "Owner");
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  71 */     super.tick();
/*  72 */     if ((getWorld()).isClient) {
/*  73 */       if (this.playingAnimation) {
/*  74 */         this.ticksLeft--;
/*  75 */         if (this.ticksLeft == 14) {
/*  76 */           for (int i = 0; i < 12; i++) {
/*  77 */             double d = getX() + (this.random.nextDouble() * 2.0D - 1.0D) * getWidth() * 0.5D;
/*  78 */             double e = getY() + 0.05D + this.random.nextDouble();
/*  79 */             double f = getZ() + (this.random.nextDouble() * 2.0D - 1.0D) * getWidth() * 0.5D;
/*  80 */             double g = (this.random.nextDouble() * 2.0D - 1.0D) * 0.3D;
/*  81 */             double h = 0.3D + this.random.nextDouble() * 0.3D;
/*  82 */             double j = (this.random.nextDouble() * 2.0D - 1.0D) * 0.3D;
/*  83 */             getWorld().addParticleClient((ParticleEffect)ParticleTypes.CRIT, d, e + 1.0D, f, g, h, j);
/*     */           } 
/*     */         }
/*     */       } 
/*  87 */     } else if (--this.warmup < 0) {
/*  88 */       if (this.warmup == -8) {
/*  89 */         List<LivingEntity> list = getWorld().getNonSpectatingEntities(LivingEntity.class, getBoundingBox().expand(0.2D, 0.0D, 0.2D)); for (LivingEntity livingEntity : list) {
/*  90 */           damage(livingEntity);
/*     */         }
/*     */       } 
/*     */       
/*  94 */       if (!this.startedAttack) {
/*  95 */         getWorld().sendEntityStatus(this, (byte)4);
/*  96 */         this.startedAttack = true;
/*     */       } 
/*     */       
/*  99 */       if (--this.ticksLeft < 0) {
/* 100 */         discard();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void damage(LivingEntity target) {
/* 106 */     LivingEntity livingEntity = getOwner();
/* 107 */     if (!target.isAlive() || target.isInvulnerable() || target == livingEntity)
/* 108 */       return;  if (livingEntity == null) {
/* 109 */       target.serverDamage(getDamageSources().magic(), 6.0F);
/*     */     } else {
/* 111 */       if (livingEntity.isTeammate((Entity)target)) {
/*     */         return;
/*     */       }
/*     */       
/* 115 */       DamageSource damageSource = getDamageSources().indirectMagic(this, (Entity)livingEntity);
/* 116 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (target.damage(serverWorld, damageSource, 6.0F)) {
/* 117 */           EnchantmentHelper.onTargetDamaged(serverWorld, (Entity)target, damageSource);
/*     */         } }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 125 */     super.handleStatus(status);
/* 126 */     if (status == 4) {
/* 127 */       this.playingAnimation = true;
/* 128 */       if (!isSilent()) {
/* 129 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_EVOKER_FANGS_ATTACK, getSoundCategory(), 1.0F, this.random.nextFloat() * 0.2F + 0.85F, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAnimationProgress(float tickProgress) {
/* 145 */     if (!this.playingAnimation) {
/* 146 */       return 0.0F;
/*     */     }
/* 148 */     int i = this.ticksLeft - 2;
/* 149 */     return (i <= 0) ? 1.0F : (1.0F - (i - tickProgress) / 20.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 155 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EvokerFangsEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */