/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ public class PufferfishEntity
/*     */   extends FishEntity
/*     */ {
/*     */   private static final TrackedData<Integer> PUFF_STATE = DataTracker.registerData(PufferfishEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   int inflateTicks;
/*     */   int deflateTicks;
/*     */   private static final TargetPredicate.EntityPredicate BLOW_UP_FILTER;
/*     */   static final TargetPredicate BLOW_UP_TARGET_PREDICATE = TargetPredicate.createNonAttackable().ignoreDistanceScalingFactor().ignoreVisibility().setPredicate(BLOW_UP_FILTER);
/*     */   public static final int NOT_PUFFED = 0;
/*     */   public static final int SEMI_PUFFED = 1;
/*     */   public static final int FULLY_PUFFED = 2;
/*     */   private static final int DEFAULT_PUFF_STATE = 0;
/*     */   
/*     */   public PufferfishEntity(EntityType<? extends PufferfishEntity> entityType, World world) {
/*  48 */     super((EntityType)entityType, world);
/*  49 */     calculateDimensions();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  54 */     super.initDataTracker(builder);
/*  55 */     builder.add(PUFF_STATE, Integer.valueOf(0));
/*     */   }
/*     */   
/*     */   public int getPuffState() {
/*  59 */     return ((Integer)this.dataTracker.get(PUFF_STATE)).intValue();
/*     */   }
/*     */   
/*     */   public void setPuffState(int puffState) {
/*  63 */     this.dataTracker.set(PUFF_STATE, Integer.valueOf(puffState));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  68 */     if (PUFF_STATE.equals(data)) {
/*  69 */       calculateDimensions();
/*     */     }
/*     */     
/*  72 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  77 */     super.writeCustomData(view);
/*  78 */     view.putInt("PuffState", getPuffState());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  83 */     super.readCustomData(view);
/*  84 */     setPuffState(Math.min(view.getInt("PuffState", 0), 2));
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getBucketItem() {
/*  89 */     return new ItemStack((ItemConvertible)Items.PUFFERFISH_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  94 */     super.initGoals();
/*  95 */     this.goalSelector.add(1, new InflateGoal(this));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 100 */     if (!(getWorld()).isClient && isAlive() && canActVoluntarily()) {
/* 101 */       if (this.inflateTicks > 0) {
/* 102 */         if (getPuffState() == 0) {
/* 103 */           playSound(SoundEvents.ENTITY_PUFFER_FISH_BLOW_UP);
/* 104 */           setPuffState(1);
/* 105 */         } else if (this.inflateTicks > 40 && getPuffState() == 1) {
/* 106 */           playSound(SoundEvents.ENTITY_PUFFER_FISH_BLOW_UP);
/* 107 */           setPuffState(2);
/*     */         } 
/*     */         
/* 110 */         this.inflateTicks++;
/* 111 */       } else if (getPuffState() != 0) {
/* 112 */         if (this.deflateTicks > 60 && getPuffState() == 2) {
/* 113 */           playSound(SoundEvents.ENTITY_PUFFER_FISH_BLOW_OUT);
/* 114 */           setPuffState(1);
/* 115 */         } else if (this.deflateTicks > 100 && getPuffState() == 1) {
/* 116 */           playSound(SoundEvents.ENTITY_PUFFER_FISH_BLOW_OUT);
/* 117 */           setPuffState(0);
/*     */         } 
/*     */         
/* 120 */         this.deflateTicks++;
/*     */       } 
/*     */     }
/*     */     
/* 124 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 129 */     super.tickMovement();
/* 130 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive() && getPuffState() > 0) {
/*     */         
/* 132 */         List<MobEntity> list = getWorld().getEntitiesByClass(MobEntity.class, getBoundingBox().expand(0.3D), mobEntity -> BLOW_UP_TARGET_PREDICATE.test(serverWorld, (LivingEntity)this, (LivingEntity)mobEntity)); for (MobEntity mobEntity : list) {
/* 133 */           if (mobEntity.isAlive())
/* 134 */             sting(serverWorld, mobEntity); 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   private void sting(ServerWorld world, MobEntity target) {
/* 141 */     int i = getPuffState();
/* 142 */     if (target.damage(world, getDamageSources().mobAttack((LivingEntity)this), (1 + i))) {
/* 143 */       target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 60 * i, 0), (Entity)this);
/* 144 */       playSound(SoundEvents.ENTITY_PUFFER_FISH_STING, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/* 150 */     int i = getPuffState();
/* 151 */     if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player; if (i > 0)
/*     */       {
/* 153 */         if (player.damage(serverPlayerEntity.getWorld(), getDamageSources().mobAttack((LivingEntity)this), (1 + i))) {
/* 154 */           if (!isSilent()) {
/* 155 */             serverPlayerEntity.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.PUFFERFISH_STING, 0.0F));
/*     */           }
/*     */ 
/*     */           
/* 159 */           player.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 60 * i, 0), (Entity)this);
/*     */         }  }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 165 */     return SoundEvents.ENTITY_PUFFER_FISH_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 170 */     return SoundEvents.ENTITY_PUFFER_FISH_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getFlopSound() {
/* 175 */     return SoundEvents.ENTITY_PUFFER_FISH_FLOP;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 180 */     return super.getBaseDimensions(pose).scaled(getScaleForPuffState(getPuffState())); }
/*     */   static { BLOW_UP_FILTER = ((entity, world) -> { if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (playerEntity.isCreative())
/*     */             return false;  }
/*     */          return !entity.getType().isIn(EntityTypeTags.NOT_SCARY_FOR_PUFFERFISH);
/* 184 */       }); } private static float getScaleForPuffState(int puffState) { switch (puffState)
/*     */     
/*     */     { 
/*     */       case 1:
/* 188 */         return 0.7F;
/*     */       case 0:
/* 190 */         return 0.5F; }  return 1.0F; }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class InflateGoal
/*     */     extends Goal
/*     */   {
/*     */     public InflateGoal(PufferfishEntity pufferfish) {
/* 198 */       this.pufferfish = pufferfish;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private final PufferfishEntity pufferfish;
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 208 */       List<LivingEntity> list = this.pufferfish.getWorld().getEntitiesByClass(LivingEntity.class, this.pufferfish.getBoundingBox().expand(2.0D), livingEntity -> PufferfishEntity.BLOW_UP_TARGET_PREDICATE.test(getServerWorld((Entity)this.pufferfish), (LivingEntity)this.pufferfish, livingEntity));
/*     */       
/* 210 */       return !list.isEmpty();
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 215 */       this.pufferfish.inflateTicks = 1;
/* 216 */       this.pufferfish.deflateTicks = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 221 */       this.pufferfish.inflateTicks = 0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\PufferfishEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */