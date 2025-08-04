/*     */ package net.minecraft.entity.passive;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.TrackTargetGoal;
/*     */ import net.minecraft.entity.mob.IllagerEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.ZombieEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TraderLlamaEntity extends LlamaEntity {
/*     */   private static final int DEFAULT_DESPAWN_DELAY = 47999;
/*     */   
/*     */   public TraderLlamaEntity(EntityType<? extends TraderLlamaEntity> entityType, World world) {
/*  29 */     super((EntityType)entityType, world); this.despawnDelay = 47999;
/*     */   }
/*     */   private int despawnDelay;
/*     */   
/*     */   public boolean isTrader() {
/*  34 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected LlamaEntity createChild() {
/*  40 */     return (LlamaEntity)EntityType.TRADER_LLAMA.create(getWorld(), SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  45 */     super.writeCustomData(view);
/*  46 */     view.putInt("DespawnDelay", this.despawnDelay);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  51 */     super.readCustomData(view);
/*  52 */     this.despawnDelay = view.getInt("DespawnDelay", 47999);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  57 */     super.initGoals();
/*  58 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 2.0D));
/*  59 */     this.targetSelector.add(1, (Goal)new DefendTraderGoal(this));
/*  60 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, ZombieEntity.class, true, (entity, serverWorld) -> (entity.getType() != EntityType.ZOMBIFIED_PIGLIN)));
/*  61 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, IllagerEntity.class, true));
/*     */   }
/*     */   
/*     */   public void setDespawnDelay(int despawnDelay) {
/*  65 */     this.despawnDelay = despawnDelay;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void putPlayerOnBack(PlayerEntity player) {
/*  70 */     Entity entity = getLeashHolder();
/*  71 */     if (entity instanceof WanderingTraderEntity)
/*  72 */       return;  super.putPlayerOnBack(player);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  78 */     super.tickMovement();
/*  79 */     if (!(getWorld()).isClient) {
/*  80 */       tryDespawn();
/*     */     }
/*     */   }
/*     */   
/*     */   private void tryDespawn() {
/*  85 */     if (!canDespawn())
/*  86 */       return;  this.despawnDelay = heldByTrader() ? (((WanderingTraderEntity)getLeashHolder()).getDespawnDelay() - 1) : (this.despawnDelay - 1);
/*  87 */     if (this.despawnDelay <= 0) {
/*  88 */       detachLeashWithoutDrop();
/*  89 */       discard();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canDespawn() {
/*  95 */     return (!isTame() && !leashedByPlayer() && !hasPlayerRider());
/*     */   }
/*     */   
/*     */   private boolean heldByTrader() {
/*  99 */     return getLeashHolder() instanceof WanderingTraderEntity;
/*     */   }
/*     */   
/*     */   private boolean leashedByPlayer() {
/* 103 */     return (isLeashed() && !heldByTrader());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 109 */     if (spawnReason == SpawnReason.EVENT) {
/* 110 */       setBreedingAge(0);
/*     */     }
/*     */     
/* 113 */     if (entityData == null) {
/* 114 */       entityData = new PassiveEntity.PassiveData(false);
/*     */     }
/*     */     
/* 117 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   protected static class DefendTraderGoal extends TrackTargetGoal {
/*     */     private final LlamaEntity llama;
/*     */     private LivingEntity offender;
/*     */     private int traderLastAttackedTime;
/*     */     
/*     */     public DefendTraderGoal(LlamaEntity llama) {
/* 126 */       super((MobEntity)llama, false);
/* 127 */       this.llama = llama;
/* 128 */       setControls(EnumSet.of(Goal.Control.TARGET));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 133 */       if (!this.llama.isLeashed())
/* 134 */         return false; 
/* 135 */       Entity entity = this.llama.getLeashHolder(); if (!(entity instanceof WanderingTraderEntity))
/* 136 */         return false; 
/*     */       WanderingTraderEntity wanderingTraderEntity = (WanderingTraderEntity)entity;
/* 138 */       this.offender = wanderingTraderEntity.getAttacker();
/* 139 */       int i = wanderingTraderEntity.getLastAttackedTime();
/* 140 */       return (i != this.traderLastAttackedTime && canTrack(this.offender, TargetPredicate.DEFAULT));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 146 */       this.mob.setTarget(this.offender);
/* 147 */       Entity entity = this.llama.getLeashHolder();
/* 148 */       if (entity instanceof WanderingTraderEntity) {
/* 149 */         this.traderLastAttackedTime = ((WanderingTraderEntity)entity).getLastAttackedTime();
/*     */       }
/*     */       
/* 152 */       super.start();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TraderLlamaEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */