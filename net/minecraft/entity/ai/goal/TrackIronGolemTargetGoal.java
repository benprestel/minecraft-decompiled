/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.passive.IronGolemEntity;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Box;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TrackIronGolemTargetGoal
/*    */   extends TrackTargetGoal {
/*    */   private final IronGolemEntity golem;
/*    */   
/*    */   public TrackIronGolemTargetGoal(IronGolemEntity golem) {
/* 21 */     super((MobEntity)golem, false, true); this.targetPredicate = TargetPredicate.createAttackable().setBaseMaxDistance(64.0D);
/* 22 */     this.golem = golem;
/* 23 */     setControls(EnumSet.of(Goal.Control.TARGET));
/*    */   }
/*    */   @Nullable
/*    */   private LivingEntity target; private final TargetPredicate targetPredicate;
/*    */   public boolean canStart() {
/* 28 */     Box box = this.golem.getBoundingBox().expand(10.0D, 8.0D, 10.0D);
/* 29 */     ServerWorld serverWorld = getServerWorld((Entity)this.golem);
/* 30 */     List<? extends LivingEntity> list = serverWorld.getTargets(VillagerEntity.class, this.targetPredicate, (LivingEntity)this.golem, box);
/* 31 */     List<PlayerEntity> list2 = serverWorld.getPlayers(this.targetPredicate, (LivingEntity)this.golem, box);
/*    */     
/* 33 */     for (LivingEntity livingEntity1 : list) {
/* 34 */       VillagerEntity villagerEntity = (VillagerEntity)livingEntity1;
/*    */       
/* 36 */       for (PlayerEntity playerEntity : list2) {
/* 37 */         int i = villagerEntity.getReputation(playerEntity);
/* 38 */         if (i <= -100) {
/* 39 */           this.target = (LivingEntity)playerEntity;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     if (this.target == null) return false;  LivingEntity livingEntity = this.target; if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity2 = (PlayerEntity)livingEntity; if (playerEntity2.isSpectator() || playerEntity2.isCreative()) return false;  }  return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 49 */     this.golem.setTarget(this.target);
/* 50 */     super.start();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\TrackIronGolemTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */