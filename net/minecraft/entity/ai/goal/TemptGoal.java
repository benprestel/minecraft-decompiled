/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TemptGoal
/*     */   extends Goal
/*     */ {
/*     */   private static final TargetPredicate TEMPTING_ENTITY_PREDICATE = TargetPredicate.createNonAttackable().ignoreVisibility();
/*     */   private static final double DEFAULT_RANGE = 2.5D;
/*     */   private final TargetPredicate predicate;
/*     */   protected final MobEntity mob;
/*     */   protected final double speed;
/*     */   private double lastPlayerX;
/*     */   private double lastPlayerY;
/*     */   private double lastPlayerZ;
/*     */   
/*     */   public TemptGoal(PathAwareEntity entity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared) {
/*  35 */     this((MobEntity)entity, speed, temptItemPredicate, canBeScared, 2.5D);
/*     */   } private double lastPlayerPitch; private double lastPlayerYaw; @Nullable
/*     */   protected PlayerEntity closestPlayer; private int cooldown; private boolean active; private final Predicate<ItemStack> temptItemPredicate; private final boolean canBeScared; private final double range;
/*     */   public TemptGoal(PathAwareEntity entity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared, double range) {
/*  39 */     this((MobEntity)entity, speed, temptItemPredicate, canBeScared, range);
/*     */   }
/*     */   
/*     */   TemptGoal(MobEntity entity, double speed, Predicate<ItemStack> temptItemPredicate, boolean canBeScared, double range) {
/*  43 */     this.mob = entity;
/*  44 */     this.speed = speed;
/*  45 */     this.temptItemPredicate = temptItemPredicate;
/*  46 */     this.canBeScared = canBeScared;
/*  47 */     this.range = range;
/*  48 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*  49 */     this.predicate = TEMPTING_ENTITY_PREDICATE.copy().setPredicate((entityx, world) -> isTemptedBy(entityx));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  54 */     if (this.cooldown > 0) {
/*  55 */       this.cooldown--;
/*  56 */       return false;
/*     */     } 
/*  58 */     this.closestPlayer = getServerWorld((Entity)this.mob).getClosestPlayer(this.predicate.setBaseMaxDistance(this.mob.getAttributeValue(EntityAttributes.TEMPT_RANGE)), (LivingEntity)this.mob);
/*     */     
/*  60 */     return (this.closestPlayer != null);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isTemptedBy(LivingEntity entity) {
/*  65 */     return (this.temptItemPredicate.test(entity.getMainHandStack()) || this.temptItemPredicate.test(entity.getOffHandStack()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  70 */     if (canBeScared()) {
/*  71 */       if (this.mob.squaredDistanceTo((Entity)this.closestPlayer) < 36.0D) {
/*  72 */         if (this.closestPlayer.squaredDistanceTo(this.lastPlayerX, this.lastPlayerY, this.lastPlayerZ) > 0.010000000000000002D) {
/*  73 */           return false;
/*     */         }
/*     */         
/*  76 */         if (Math.abs(this.closestPlayer.getPitch() - this.lastPlayerPitch) > 5.0D || Math.abs(this.closestPlayer.getYaw() - this.lastPlayerYaw) > 5.0D) {
/*  77 */           return false;
/*     */         }
/*     */       } else {
/*  80 */         this.lastPlayerX = this.closestPlayer.getX();
/*  81 */         this.lastPlayerY = this.closestPlayer.getY();
/*  82 */         this.lastPlayerZ = this.closestPlayer.getZ();
/*     */       } 
/*     */       
/*  85 */       this.lastPlayerPitch = this.closestPlayer.getPitch();
/*  86 */       this.lastPlayerYaw = this.closestPlayer.getYaw();
/*     */     } 
/*     */     
/*  89 */     return canStart();
/*     */   }
/*     */   
/*     */   protected boolean canBeScared() {
/*  93 */     return this.canBeScared;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  98 */     this.lastPlayerX = this.closestPlayer.getX();
/*  99 */     this.lastPlayerY = this.closestPlayer.getY();
/* 100 */     this.lastPlayerZ = this.closestPlayer.getZ();
/* 101 */     this.active = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 106 */     this.closestPlayer = null;
/* 107 */     stopMoving();
/* 108 */     this.cooldown = toGoalTicks(100);
/* 109 */     this.active = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 114 */     this.mob.getLookControl().lookAt((Entity)this.closestPlayer, (this.mob.getMaxHeadRotation() + 20), this.mob.getMaxLookPitchChange());
/* 115 */     if (this.mob.squaredDistanceTo((Entity)this.closestPlayer) < this.range * this.range) {
/* 116 */       stopMoving();
/*     */     } else {
/* 118 */       startMovingTo(this.closestPlayer);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void stopMoving() {
/* 123 */     this.mob.getNavigation().stop();
/*     */   }
/*     */   
/*     */   protected void startMovingTo(PlayerEntity player) {
/* 127 */     this.mob.getNavigation().startMovingTo((Entity)player, this.speed);
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 131 */     return this.active;
/*     */   }
/*     */   
/*     */   public static class HappyGhastTemptGoal extends TemptGoal {
/*     */     public HappyGhastTemptGoal(MobEntity mobEntity, double d, Predicate<ItemStack> predicate, boolean bl, double e) {
/* 136 */       super(mobEntity, d, predicate, bl, e);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void stopMoving() {
/* 141 */       this.mob.getMoveControl().setWaiting();
/*     */     }
/*     */ 
/*     */     
/*     */     protected void startMovingTo(PlayerEntity player) {
/* 146 */       Vec3d vec3d = player.getEyePos().subtract(this.mob.getPos()).multiply(this.mob.getRandom().nextDouble()).add(this.mob.getPos());
/* 147 */       this.mob.getMoveControl().moveTo(vec3d.x, vec3d.y, vec3d.z, this.speed);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\TemptGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */