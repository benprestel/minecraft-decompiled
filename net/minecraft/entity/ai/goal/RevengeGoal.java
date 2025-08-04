/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.passive.TameableEntity;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.world.GameRules;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RevengeGoal extends TrackTargetGoal {
/*     */   private static final TargetPredicate VALID_AVOIDABLES_PREDICATE = TargetPredicate.createAttackable().ignoreVisibility().ignoreDistanceScalingFactor();
/*     */   private static final int BOX_VERTICAL_EXPANSION = 10;
/*     */   private boolean groupRevenge;
/*     */   private int lastAttackedTime;
/*     */   private final Class<?>[] noRevengeTypes;
/*     */   @Nullable
/*     */   private Class<?>[] noHelpTypes;
/*     */   
/*     */   public RevengeGoal(PathAwareEntity mob, Class<?>... noRevengeTypes) {
/*  27 */     super((MobEntity)mob, true);
/*  28 */     this.noRevengeTypes = noRevengeTypes;
/*  29 */     setControls(EnumSet.of(Goal.Control.TARGET));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  34 */     int i = this.mob.getLastAttackedTime();
/*  35 */     LivingEntity livingEntity = this.mob.getAttacker();
/*  36 */     if (i == this.lastAttackedTime || livingEntity == null)
/*     */     {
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
/*  49 */       return false; }  if (livingEntity.getType() == EntityType.PLAYER && getServerWorld((Entity)this.mob).getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER))
/*     */       return false;  for (Class<?> class_ : this.noRevengeTypes) {
/*     */       if (class_.isAssignableFrom(livingEntity.getClass()))
/*     */         return false; 
/*     */     } 
/*  54 */     return canTrack(livingEntity, VALID_AVOIDABLES_PREDICATE); } public RevengeGoal setGroupRevenge(Class<?>... noHelpTypes) { this.groupRevenge = true;
/*  55 */     this.noHelpTypes = noHelpTypes;
/*  56 */     return this; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  61 */     this.mob.setTarget(this.mob.getAttacker());
/*  62 */     this.target = this.mob.getTarget();
/*  63 */     this.lastAttackedTime = this.mob.getLastAttackedTime();
/*  64 */     this.maxTimeWithoutVisibility = 300;
/*  65 */     if (this.groupRevenge) {
/*  66 */       callSameTypeForRevenge();
/*     */     }
/*     */     
/*  69 */     super.start();
/*     */   }
/*     */   
/*     */   protected void callSameTypeForRevenge() {
/*  73 */     double d = getFollowRange();
/*  74 */     Box box = Box.from(this.mob.getPos()).expand(d, 10.0D, d);
/*  75 */     List<? extends MobEntity> list = this.mob.getWorld().getEntitiesByClass(this.mob.getClass(), box, EntityPredicates.EXCEPT_SPECTATOR);
/*  76 */     for (MobEntity mobEntity : list) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       if (this.mob == mobEntity || 
/*  87 */         mobEntity.getTarget() != null || (
/*  88 */         this.mob instanceof TameableEntity && ((TameableEntity)this.mob).getOwner() != ((TameableEntity)mobEntity).getOwner()) || 
/*  89 */         mobEntity.isTeammate((Entity)this.mob.getAttacker()))
/*  90 */         continue;  if (this.noHelpTypes != null) {
/*     */ 
/*     */ 
/*     */         
/*  94 */         boolean bl = false;
/*     */         
/*  96 */         for (Class<?> class_ : this.noHelpTypes) {
/*  97 */           if (mobEntity.getClass() == class_) {
/*  98 */             bl = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 103 */         if (bl) {
/*     */           continue;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 109 */       setMobEntityTarget(mobEntity, this.mob.getAttacker());
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void setMobEntityTarget(MobEntity mob, LivingEntity target) {
/* 114 */     mob.setTarget(target);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\RevengeGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */