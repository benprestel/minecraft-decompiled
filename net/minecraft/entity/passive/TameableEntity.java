/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Tameable;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TameableEntity
/*     */   extends AnimalEntity
/*     */   implements Tameable
/*     */ {
/*     */   public static final int field_52002 = 144;
/*     */   private static final int field_52003 = 2;
/*     */   private static final int field_52004 = 3;
/*     */   private static final int field_52005 = 1;
/*     */   private static final boolean DEFAULT_SITTING = false;
/*     */   protected static final TrackedData<Byte> TAMEABLE_FLAGS = DataTracker.registerData(TameableEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   protected static final TrackedData<Optional<LazyEntityReference<LivingEntity>>> OWNER_UUID = DataTracker.registerData(TameableEntity.class, TrackedDataHandlerRegistry.LAZY_ENTITY_REFERENCE);
/*     */   private boolean sitting;
/*     */   
/*     */   protected TameableEntity(EntityType<? extends TameableEntity> entityType, World world) {
/*  53 */     super((EntityType)entityType, world); this.sitting = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  58 */     super.initDataTracker(builder);
/*  59 */     builder.add(TAMEABLE_FLAGS, Byte.valueOf((byte)0));
/*  60 */     builder.add(OWNER_UUID, Optional.empty());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  65 */     super.writeCustomData(view);
/*  66 */     LazyEntityReference<LivingEntity> lazyEntityReference = getOwnerReference();
/*  67 */     LazyEntityReference.writeData(lazyEntityReference, view, "Owner");
/*  68 */     view.putBoolean("Sitting", this.sitting);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  73 */     super.readCustomData(view);
/*  74 */     LazyEntityReference<LivingEntity> lazyEntityReference = LazyEntityReference.fromDataOrPlayerName(view, "Owner", getWorld());
/*  75 */     if (lazyEntityReference != null) {
/*     */       try {
/*  77 */         this.dataTracker.set(OWNER_UUID, Optional.of(lazyEntityReference));
/*  78 */         setTamed(true, false);
/*  79 */       } catch (Throwable throwable) {
/*  80 */         setTamed(false, true);
/*     */       } 
/*     */     } else {
/*  83 */       this.dataTracker.set(OWNER_UUID, Optional.empty());
/*  84 */       setTamed(false, true);
/*     */     } 
/*     */     
/*  87 */     this.sitting = view.getBoolean("Sitting", false);
/*  88 */     setInSittingPose(this.sitting);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/*  93 */     return true;
/*     */   }
/*     */   
/*     */   protected void showEmoteParticle(boolean positive) {
/*  97 */     SimpleParticleType simpleParticleType = ParticleTypes.HEART;
/*  98 */     if (!positive) {
/*  99 */       simpleParticleType = ParticleTypes.SMOKE;
/*     */     }
/*     */     
/* 102 */     for (int i = 0; i < 7; i++) {
/* 103 */       double d = this.random.nextGaussian() * 0.02D;
/* 104 */       double e = this.random.nextGaussian() * 0.02D;
/* 105 */       double f = this.random.nextGaussian() * 0.02D;
/* 106 */       getWorld().addParticleClient((ParticleEffect)simpleParticleType, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 112 */     if (status == 7) {
/* 113 */       showEmoteParticle(true);
/* 114 */     } else if (status == 6) {
/* 115 */       showEmoteParticle(false);
/*     */     } else {
/* 117 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isTamed() {
/* 122 */     return ((((Byte)this.dataTracker.get(TAMEABLE_FLAGS)).byteValue() & 0x4) != 0);
/*     */   }
/*     */   
/*     */   public void setTamed(boolean tamed, boolean updateAttributes) {
/* 126 */     byte b = ((Byte)this.dataTracker.get(TAMEABLE_FLAGS)).byteValue();
/* 127 */     if (tamed) {
/* 128 */       this.dataTracker.set(TAMEABLE_FLAGS, Byte.valueOf((byte)(b | 0x4)));
/*     */     } else {
/* 130 */       this.dataTracker.set(TAMEABLE_FLAGS, Byte.valueOf((byte)(b & 0xFFFFFFFB)));
/*     */     } 
/*     */     
/* 133 */     if (updateAttributes) {
/* 134 */       updateAttributesForTamed();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateAttributesForTamed() {}
/*     */   
/*     */   public boolean isInSittingPose() {
/* 142 */     return ((((Byte)this.dataTracker.get(TAMEABLE_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public void setInSittingPose(boolean inSittingPose) {
/* 146 */     byte b = ((Byte)this.dataTracker.get(TAMEABLE_FLAGS)).byteValue();
/* 147 */     if (inSittingPose) {
/* 148 */       this.dataTracker.set(TAMEABLE_FLAGS, Byte.valueOf((byte)(b | 0x1)));
/*     */     } else {
/* 150 */       this.dataTracker.set(TAMEABLE_FLAGS, Byte.valueOf((byte)(b & 0xFFFFFFFE)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LazyEntityReference<LivingEntity> getOwnerReference() {
/* 157 */     return ((Optional<LazyEntityReference<LivingEntity>>)this.dataTracker.get(OWNER_UUID)).orElse(null);
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable LivingEntity owner) {
/* 161 */     this.dataTracker.set(OWNER_UUID, Optional.<LivingEntity>ofNullable(owner).map(LazyEntityReference::new));
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable LazyEntityReference<LivingEntity> owner) {
/* 165 */     this.dataTracker.set(OWNER_UUID, Optional.ofNullable(owner));
/*     */   }
/*     */   
/*     */   public void setTamedBy(PlayerEntity player) {
/* 169 */     setTamed(true, true);
/* 170 */     setOwner((LivingEntity)player);
/* 171 */     if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/* 172 */       Criteria.TAME_ANIMAL.trigger(serverPlayerEntity, this); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(LivingEntity target) {
/* 178 */     return isOwner(target) ? false : super.canTarget(target);
/*     */   }
/*     */   
/*     */   public boolean isOwner(LivingEntity entity) {
/* 182 */     return (entity == getOwner());
/*     */   }
/*     */   
/*     */   public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) {
/* 186 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Team getScoreboardTeam() {
/* 192 */     Team team = super.getScoreboardTeam();
/* 193 */     if (team != null) {
/* 194 */       return team;
/*     */     }
/* 196 */     if (isTamed()) {
/* 197 */       LivingEntity livingEntity = getTopLevelOwner();
/* 198 */       if (livingEntity != null) {
/* 199 */         return livingEntity.getScoreboardTeam();
/*     */       }
/*     */     } 
/*     */     
/* 203 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isInSameTeam(Entity other) {
/* 209 */     if (isTamed()) {
/* 210 */       LivingEntity livingEntity = getTopLevelOwner();
/* 211 */       if (other == livingEntity) {
/* 212 */         return true;
/*     */       }
/*     */       
/* 215 */       if (livingEntity != null) {
/* 216 */         return livingEntity.isInSameTeam(other);
/*     */       }
/*     */     } 
/*     */     
/* 220 */     return super.isInSameTeam(other);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 225 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (serverWorld.getGameRules().getBoolean(GameRules.SHOW_DEATH_MESSAGES)) {
/*     */         
/* 227 */         LivingEntity livingEntity = getOwner(); if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/* 228 */           serverPlayerEntity.sendMessage(getDamageTracker().getDeathMessage()); }
/*     */       
/*     */       }  }
/* 231 */      super.onDeath(damageSource);
/*     */   }
/*     */   
/*     */   public boolean isSitting() {
/* 235 */     return this.sitting;
/*     */   }
/*     */   
/*     */   public void setSitting(boolean sitting) {
/* 239 */     this.sitting = sitting;
/*     */   }
/*     */   
/*     */   public void tryTeleportToOwner() {
/* 243 */     LivingEntity livingEntity = getOwner();
/* 244 */     if (livingEntity != null) {
/* 245 */       tryTeleportNear(livingEntity.getBlockPos());
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean shouldTryTeleportToOwner() {
/* 250 */     LivingEntity livingEntity = getOwner();
/* 251 */     return (livingEntity != null && squaredDistanceTo((Entity)getOwner()) >= 144.0D);
/*     */   }
/*     */   
/*     */   private void tryTeleportNear(BlockPos pos) {
/* 255 */     for (int i = 0; i < 10; i++) {
/* 256 */       int j = this.random.nextBetween(-3, 3);
/* 257 */       int k = this.random.nextBetween(-3, 3);
/* 258 */       if (Math.abs(j) >= 2 || Math.abs(k) >= 2) {
/* 259 */         int l = this.random.nextBetween(-1, 1);
/* 260 */         if (tryTeleportTo(pos.getX() + j, pos.getY() + l, pos.getZ() + k)) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean tryTeleportTo(int x, int y, int z) {
/* 268 */     if (!canTeleportTo(new BlockPos(x, y, z))) {
/* 269 */       return false;
/*     */     }
/* 271 */     refreshPositionAndAngles(x + 0.5D, y, z + 0.5D, getYaw(), getPitch());
/* 272 */     this.navigation.stop();
/* 273 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canTeleportTo(BlockPos pos) {
/* 278 */     PathNodeType pathNodeType = LandPathNodeMaker.getLandNodeType((MobEntity)this, pos);
/* 279 */     if (pathNodeType != PathNodeType.WALKABLE) {
/* 280 */       return false;
/*     */     }
/* 282 */     BlockState blockState = getWorld().getBlockState(pos.down());
/* 283 */     if (!canTeleportOntoLeaves() && blockState.getBlock() instanceof net.minecraft.block.LeavesBlock) {
/* 284 */       return false;
/*     */     }
/* 286 */     BlockPos blockPos = pos.subtract((Vec3i)getBlockPos());
/* 287 */     return getWorld().isSpaceEmpty((Entity)this, getBoundingBox().offset(blockPos));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean cannotFollowOwner() {
/* 293 */     return (isSitting() || hasVehicle() || mightBeLeashed() || (getOwner() != null && getOwner().isSpectator()));
/*     */   }
/*     */   
/*     */   protected boolean canTeleportOntoLeaves() {
/* 297 */     return false;
/*     */   }
/*     */   
/*     */   public class TameableEscapeDangerGoal extends EscapeDangerGoal {
/*     */     public TameableEscapeDangerGoal(TameableEntity tameableEntity, double speed, TagKey<DamageType> dangerousDamageTypes) {
/* 302 */       super(tameableEntity, speed, dangerousDamageTypes);
/*     */     }
/*     */     
/*     */     public TameableEscapeDangerGoal(TameableEntity tameableEntity, double speed) {
/* 306 */       super(tameableEntity, speed);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 311 */       if (!this.field_52006.cannotFollowOwner() && this.field_52006.shouldTryTeleportToOwner()) {
/* 312 */         this.field_52006.tryTeleportToOwner();
/*     */       }
/*     */       
/* 315 */       super.tick();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TameableEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */