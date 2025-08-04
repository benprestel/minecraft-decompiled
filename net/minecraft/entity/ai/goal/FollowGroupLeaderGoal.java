/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.passive.SchoolingFishEntity;
/*    */ 
/*    */ public class FollowGroupLeaderGoal extends Goal {
/*    */   private static final int MIN_SEARCH_DELAY = 200;
/*    */   private final SchoolingFishEntity fish;
/*    */   private int moveDelay;
/*    */   private int checkSurroundingDelay;
/*    */   
/*    */   public FollowGroupLeaderGoal(SchoolingFishEntity fish) {
/* 15 */     this.fish = fish;
/* 16 */     this.checkSurroundingDelay = getSurroundingSearchDelay(fish);
/*    */   }
/*    */   
/*    */   protected int getSurroundingSearchDelay(SchoolingFishEntity fish) {
/* 20 */     return toGoalTicks(200 + fish.getRandom().nextInt(200) % 20);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 25 */     if (this.fish.hasOtherFishInGroup())
/* 26 */       return false; 
/* 27 */     if (this.fish.hasLeader())
/* 28 */       return true; 
/* 29 */     if (this.checkSurroundingDelay > 0) {
/* 30 */       this.checkSurroundingDelay--;
/* 31 */       return false;
/*    */     } 
/* 33 */     this.checkSurroundingDelay = getSurroundingSearchDelay(this.fish);
/* 34 */     Predicate<SchoolingFishEntity> predicate = fish -> (fish.canHaveMoreFishInGroup() || !fish.hasLeader());
/* 35 */     List<? extends SchoolingFishEntity> list = this.fish.getWorld().getEntitiesByClass(this.fish.getClass(), this.fish.getBoundingBox().expand(8.0D, 8.0D, 8.0D), predicate);
/*    */ 
/*    */     
/* 38 */     SchoolingFishEntity schoolingFishEntity = (SchoolingFishEntity)DataFixUtils.orElse(list.stream().filter(SchoolingFishEntity::canHaveMoreFishInGroup).findAny(), this.fish);
/* 39 */     schoolingFishEntity.pullInOtherFish(list.stream().filter(fish -> !fish.hasLeader()));
/* 40 */     return this.fish.hasLeader();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 46 */     return (this.fish.hasLeader() && this.fish.isCloseEnoughToLeader());
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 51 */     this.moveDelay = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 56 */     this.fish.leaveGroup();
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 61 */     if (--this.moveDelay > 0)
/* 62 */       return;  this.moveDelay = getTickCount(10);
/* 63 */     this.fish.moveTowardLeader();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FollowGroupLeaderGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */