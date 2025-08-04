/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.Angerable;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.predicate.entity.EntityPredicates;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ public class UniversalAngerGoal<T extends MobEntity & Angerable>
/*    */   extends Goal {
/*    */   private static final int BOX_VERTICAL_EXPANSION = 10;
/*    */   private final T mob;
/*    */   
/*    */   public UniversalAngerGoal(T mob, boolean triggerOthers) {
/* 19 */     this.mob = mob;
/* 20 */     this.triggerOthers = triggerOthers;
/*    */   }
/*    */   private final boolean triggerOthers; private int lastAttackedTime;
/*    */   
/*    */   public boolean canStart() {
/* 25 */     return (getServerWorld((Entity)this.mob).getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER) && canStartUniversalAnger());
/*    */   }
/*    */   
/*    */   private boolean canStartUniversalAnger() {
/* 29 */     return (this.mob.getAttacker() != null && this.mob.getAttacker().getType() == EntityType.PLAYER && this.mob.getLastAttackedTime() > this.lastAttackedTime);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 34 */     this.lastAttackedTime = this.mob.getLastAttackedTime();
/* 35 */     ((Angerable)this.mob).universallyAnger();
/* 36 */     if (this.triggerOthers) {
/* 37 */       getOthersInRange().stream().filter(entity -> (entity != this.mob)).map(entity -> (Angerable)entity).forEach(Angerable::universallyAnger);
/*    */     }
/*    */     
/* 40 */     super.start();
/*    */   }
/*    */   
/*    */   private List<? extends MobEntity> getOthersInRange() {
/* 44 */     double d = this.mob.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/* 45 */     Box box = Box.from(this.mob.getPos()).expand(d, 10.0D, d);
/* 46 */     return this.mob.getWorld().getEntitiesByClass(this.mob.getClass(), box, EntityPredicates.EXCEPT_SPECTATOR);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\UniversalAngerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */