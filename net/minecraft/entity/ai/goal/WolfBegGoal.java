/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.passive.WolfEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Hand;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WolfBegGoal
/*    */   extends Goal {
/*    */   private final WolfEntity wolf;
/*    */   @Nullable
/*    */   private PlayerEntity begFrom;
/*    */   private final ServerWorld world;
/*    */   
/*    */   public WolfBegGoal(WolfEntity wolf, float begDistance) {
/* 23 */     this.wolf = wolf;
/* 24 */     this.world = getServerWorld((Entity)wolf);
/* 25 */     this.begDistance = begDistance;
/* 26 */     this.validPlayerPredicate = TargetPredicate.createNonAttackable().setBaseMaxDistance(begDistance);
/* 27 */     setControls(EnumSet.of(Goal.Control.LOOK));
/*    */   }
/*    */   private final float begDistance; private int timer; private final TargetPredicate validPlayerPredicate;
/*    */   
/*    */   public boolean canStart() {
/* 32 */     this.begFrom = this.world.getClosestPlayer(this.validPlayerPredicate, (LivingEntity)this.wolf);
/* 33 */     return (this.begFrom == null) ? false : isAttractive(this.begFrom);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 38 */     if (!this.begFrom.isAlive()) {
/* 39 */       return false;
/*    */     }
/* 41 */     return (this.wolf.squaredDistanceTo((Entity)this.begFrom) > (this.begDistance * this.begDistance)) ? false : ((this.timer > 0 && isAttractive(this.begFrom)));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 47 */     this.wolf.setBegging(true);
/* 48 */     this.timer = getTickCount(40 + this.wolf.getRandom().nextInt(40));
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 53 */     this.wolf.setBegging(false);
/* 54 */     this.begFrom = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 59 */     this.wolf.getLookControl().lookAt(this.begFrom.getX(), this.begFrom.getEyeY(), this.begFrom.getZ(), 10.0F, this.wolf.getMaxLookPitchChange());
/* 60 */     this.timer--;
/*    */   }
/*    */   
/*    */   private boolean isAttractive(PlayerEntity player) {
/* 64 */     for (Hand hand : Hand.values()) {
/* 65 */       ItemStack itemStack = player.getStackInHand(hand);
/* 66 */       if (itemStack.isOf(Items.BONE) || this.wolf.isBreedingItem(itemStack)) {
/* 67 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 71 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\WolfBegGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */