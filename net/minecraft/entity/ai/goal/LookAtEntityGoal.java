/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LookAtEntityGoal extends Goal {
/*     */   public static final float DEFAULT_CHANCE = 0.02F;
/*     */   protected final MobEntity mob;
/*     */   @Nullable
/*     */   protected Entity target;
/*     */   protected final float range;
/*     */   private int lookTime;
/*     */   protected final float chance;
/*     */   private final boolean lookForward;
/*     */   protected final Class<? extends LivingEntity> targetType;
/*     */   protected final TargetPredicate targetPredicate;
/*     */   
/*     */   public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range) {
/*  27 */     this(mob, targetType, range, 0.02F);
/*     */   }
/*     */   
/*     */   public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range, float chance) {
/*  31 */     this(mob, targetType, range, chance, false);
/*     */   }
/*     */   
/*     */   public LookAtEntityGoal(MobEntity mob, Class<? extends LivingEntity> targetType, float range, float chance, boolean lookForward) {
/*  35 */     this.mob = mob;
/*  36 */     this.targetType = targetType;
/*  37 */     this.range = range;
/*  38 */     this.chance = chance;
/*  39 */     this.lookForward = lookForward;
/*  40 */     setControls(EnumSet.of(Goal.Control.LOOK));
/*  41 */     if (targetType == PlayerEntity.class) {
/*  42 */       Predicate<Entity> predicate = EntityPredicates.rides((Entity)mob);
/*  43 */       this.targetPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(range).setPredicate((entity, world) -> predicate.test(entity));
/*     */     } else {
/*  45 */       this.targetPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(range);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  51 */     if (this.mob.getRandom().nextFloat() >= this.chance) {
/*  52 */       return false;
/*     */     }
/*  54 */     if (this.mob.getTarget() != null) {
/*  55 */       this.target = (Entity)this.mob.getTarget();
/*     */     }
/*     */     
/*  58 */     ServerWorld serverWorld = getServerWorld((Entity)this.mob);
/*  59 */     if (this.targetType == PlayerEntity.class) {
/*  60 */       this.target = (Entity)serverWorld.getClosestPlayer(this.targetPredicate, (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*     */     } else {
/*     */       
/*  63 */       this.target = (Entity)serverWorld.getClosestEntity(this.mob.getWorld().getEntitiesByClass(this.targetType, this.mob.getBoundingBox().expand(this.range, 3.0D, this.range), livingEntity -> true), this.targetPredicate, (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  72 */     return (this.target != null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  78 */     if (!this.target.isAlive()) {
/*  79 */       return false;
/*     */     }
/*  81 */     return (this.mob.squaredDistanceTo(this.target) > (this.range * this.range)) ? false : ((this.lookTime > 0));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  87 */     this.lookTime = getTickCount(40 + this.mob.getRandom().nextInt(40));
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  92 */     this.target = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  97 */     if (!this.target.isAlive())
/*  98 */       return;  double d = this.lookForward ? this.mob.getEyeY() : this.target.getEyeY();
/*  99 */     this.mob.getLookControl().lookAt(this.target.getX(), d, this.target.getZ());
/* 100 */     this.lookTime--;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\LookAtEntityGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */