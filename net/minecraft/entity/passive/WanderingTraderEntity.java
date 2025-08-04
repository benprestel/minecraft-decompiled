/*     */ package net.minecraft.entity.passive;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.component.type.ConsumableComponent;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.GoToWalkTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.HoldInHandsGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtCustomerGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.StopAndLookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.StopFollowingCustomerGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.EvokerEntity;
/*     */ import net.minecraft.entity.mob.IllusionerEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PillagerEntity;
/*     */ import net.minecraft.entity.mob.VexEntity;
/*     */ import net.minecraft.entity.mob.VindicatorEntity;
/*     */ import net.minecraft.entity.mob.ZoglinEntity;
/*     */ import net.minecraft.entity.mob.ZombieEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.village.TradeOffer;
/*     */ import net.minecraft.village.TradeOfferList;
/*     */ import net.minecraft.village.TradeOffers;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.tuple.Pair;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WanderingTraderEntity extends MerchantEntity implements ConsumableComponent.ConsumableSoundProvider {
/*     */   private static final int DEFAULT_DESPAWN_DELAY = 0;
/*     */   
/*     */   public WanderingTraderEntity(EntityType<? extends WanderingTraderEntity> entityType, World world) {
/*  56 */     super((EntityType)entityType, world); this.despawnDelay = 0;
/*     */   }
/*     */   @Nullable
/*     */   private BlockPos wanderTarget; private int despawnDelay;
/*     */   protected void initGoals() {
/*  61 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     this.goalSelector.add(0, (Goal)new HoldInHandsGoal((MobEntity)this, PotionContentsComponent.createStack(Items.POTION, Potions.INVISIBILITY), SoundEvents.ENTITY_WANDERING_TRADER_DISAPPEARED, wanderingTrader -> (getWorld().isNight() && !wanderingTrader.isInvisible())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     this.goalSelector.add(0, (Goal)new HoldInHandsGoal((MobEntity)this, new ItemStack((ItemConvertible)Items.MILK_BUCKET), SoundEvents.ENTITY_WANDERING_TRADER_REAPPEARED, wanderingTrader -> (getWorld().isDay() && wanderingTrader.isInvisible())));
/*     */ 
/*     */     
/*  82 */     this.goalSelector.add(1, (Goal)new StopFollowingCustomerGoal(this));
/*  83 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, ZombieEntity.class, 8.0F, 0.5D, 0.5D));
/*  84 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, EvokerEntity.class, 12.0F, 0.5D, 0.5D));
/*  85 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, VindicatorEntity.class, 8.0F, 0.5D, 0.5D));
/*  86 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, VexEntity.class, 8.0F, 0.5D, 0.5D));
/*  87 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, PillagerEntity.class, 15.0F, 0.5D, 0.5D));
/*  88 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, IllusionerEntity.class, 12.0F, 0.5D, 0.5D));
/*  89 */     this.goalSelector.add(1, (Goal)new FleeEntityGoal(this, ZoglinEntity.class, 10.0F, 0.5D, 0.5D));
/*  90 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 0.5D));
/*  91 */     this.goalSelector.add(1, (Goal)new LookAtCustomerGoal(this));
/*  92 */     this.goalSelector.add(2, new WanderToTargetGoal(this, this, 2.0D, 0.35D));
/*  93 */     this.goalSelector.add(4, (Goal)new GoToWalkTargetGoal(this, 0.35D));
/*  94 */     this.goalSelector.add(8, (Goal)new WanderAroundFarGoal(this, 0.35D));
/*  95 */     this.goalSelector.add(9, (Goal)new StopAndLookAtEntityGoal((MobEntity)this, PlayerEntity.class, 3.0F, 1.0F));
/*  96 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, MobEntity.class, 8.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 102 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLeveledMerchant() {
/* 107 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 112 */     ItemStack itemStack = player.getStackInHand(hand);
/* 113 */     if (!itemStack.isOf(Items.VILLAGER_SPAWN_EGG) && isAlive() && !hasCustomer() && !isBaby()) {
/* 114 */       if (hand == Hand.MAIN_HAND) {
/* 115 */         player.incrementStat(Stats.TALKED_TO_VILLAGER);
/*     */       }
/*     */       
/* 118 */       if (!(getWorld()).isClient) {
/* 119 */         if (getOffers().isEmpty()) {
/* 120 */           return (ActionResult)ActionResult.CONSUME;
/*     */         }
/*     */         
/* 123 */         setCustomer(player);
/* 124 */         sendOffers(player, getDisplayName(), 1);
/*     */       } 
/*     */       
/* 127 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 129 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillRecipes() {
/* 135 */     TradeOfferList tradeOfferList = getOffers();
/*     */     
/* 137 */     for (Pair<TradeOffers.Factory[], Integer> pair : (Iterable<Pair<TradeOffers.Factory[], Integer>>)TradeOffers.WANDERING_TRADER_TRADES) {
/* 138 */       TradeOffers.Factory[] factorys = (TradeOffers.Factory[])pair.getLeft();
/* 139 */       fillRecipesFromPool(tradeOfferList, factorys, ((Integer)pair.getRight()).intValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 145 */     super.writeCustomData(view);
/* 146 */     view.putInt("DespawnDelay", this.despawnDelay);
/* 147 */     view.putNullable("wander_target", BlockPos.CODEC, this.wanderTarget);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 152 */     super.readCustomData(view);
/* 153 */     this.despawnDelay = view.getInt("DespawnDelay", 0);
/* 154 */     this.wanderTarget = view.read("wander_target", BlockPos.CODEC).orElse(null);
/* 155 */     setBreedingAge(Math.max(0, getBreedingAge()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 160 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void afterUsing(TradeOffer offer) {
/* 165 */     if (offer.shouldRewardPlayerExperience()) {
/* 166 */       int i = 3 + this.random.nextInt(4);
/* 167 */       getWorld().spawnEntity((Entity)new ExperienceOrbEntity(getWorld(), getX(), getY() + 0.5D, getZ(), i));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 173 */     return hasCustomer() ? SoundEvents.ENTITY_WANDERING_TRADER_TRADE : SoundEvents.ENTITY_WANDERING_TRADER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 178 */     return SoundEvents.ENTITY_WANDERING_TRADER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 183 */     return SoundEvents.ENTITY_WANDERING_TRADER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getConsumeSound(ItemStack stack) {
/* 188 */     return stack.isOf(Items.MILK_BUCKET) ? SoundEvents.ENTITY_WANDERING_TRADER_DRINK_MILK : SoundEvents.ENTITY_WANDERING_TRADER_DRINK_POTION;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getTradingSound(boolean sold) {
/* 193 */     return sold ? SoundEvents.ENTITY_WANDERING_TRADER_YES : SoundEvents.ENTITY_WANDERING_TRADER_NO;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getYesSound() {
/* 198 */     return SoundEvents.ENTITY_WANDERING_TRADER_YES;
/*     */   }
/*     */   
/*     */   public void setDespawnDelay(int despawnDelay) {
/* 202 */     this.despawnDelay = despawnDelay;
/*     */   }
/*     */   
/*     */   public int getDespawnDelay() {
/* 206 */     return this.despawnDelay;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 211 */     super.tickMovement();
/* 212 */     if (!(getWorld()).isClient) {
/* 213 */       tickDespawnDelay();
/*     */     }
/*     */   }
/*     */   
/*     */   private void tickDespawnDelay() {
/* 218 */     if (this.despawnDelay > 0 && !hasCustomer() && --this.despawnDelay == 0) {
/* 219 */       discard();
/*     */     }
/*     */   }
/*     */   
/*     */   public void setWanderTarget(@Nullable BlockPos wanderTarget) {
/* 224 */     this.wanderTarget = wanderTarget;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   BlockPos getWanderTarget() {
/* 229 */     return this.wanderTarget;
/*     */   }
/*     */   
/*     */   private class WanderToTargetGoal extends Goal {
/*     */     final WanderingTraderEntity trader;
/*     */     final double proximityDistance;
/*     */     final double speed;
/*     */     
/*     */     WanderToTargetGoal(WanderingTraderEntity wanderingTraderEntity, WanderingTraderEntity trader, double proximityDistance, double speed) {
/* 238 */       this.trader = trader;
/* 239 */       this.proximityDistance = proximityDistance;
/* 240 */       this.speed = speed;
/* 241 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 246 */       this.trader.setWanderTarget((BlockPos)null);
/* 247 */       WanderingTraderEntity.method_18061(this.field_17762).stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 252 */       BlockPos blockPos = this.trader.getWanderTarget();
/* 253 */       return (blockPos != null && isTooFarFrom(blockPos, this.proximityDistance));
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 258 */       BlockPos blockPos = this.trader.getWanderTarget();
/* 259 */       if (blockPos != null && WanderingTraderEntity.method_18066(this.field_17762).isIdle()) {
/* 260 */         if (isTooFarFrom(blockPos, 10.0D)) {
/* 261 */           Vec3d vec3d = (new Vec3d(blockPos.getX() - this.trader.getX(), blockPos.getY() - this.trader.getY(), blockPos.getZ() - this.trader.getZ())).normalize();
/* 262 */           Vec3d vec3d2 = vec3d.multiply(10.0D).add(this.trader.getX(), this.trader.getY(), this.trader.getZ());
/* 263 */           WanderingTraderEntity.method_18063(this.field_17762).startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */         } else {
/* 265 */           WanderingTraderEntity.method_18064(this.field_17762).startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), this.speed);
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/*     */     private boolean isTooFarFrom(BlockPos pos, double proximityDistance) {
/* 271 */       return !pos.isWithinDistance((Position)this.trader.getPos(), proximityDistance);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WanderingTraderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */