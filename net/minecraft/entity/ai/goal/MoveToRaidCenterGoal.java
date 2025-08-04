/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.EnumSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.village.raid.Raid;
/*    */ import net.minecraft.village.raid.RaidManager;
/*    */ 
/*    */ public class MoveToRaidCenterGoal<T extends RaiderEntity> extends Goal {
/*    */   private static final int FREE_RAIDER_CHECK_INTERVAL = 20;
/*    */   private static final float WALK_SPEED = 1.0F;
/*    */   
/*    */   public MoveToRaidCenterGoal(T actor) {
/* 21 */     this.actor = actor;
/* 22 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */   private final T actor; private int nextFreeRaiderCheckAge;
/*    */   
/*    */   public boolean canStart() {
/* 27 */     return (this.actor.getTarget() == null && 
/* 28 */       !this.actor.hasControllingPassenger() && this.actor
/* 29 */       .hasActiveRaid() && 
/* 30 */       !this.actor.getRaid().isFinished() && 
/* 31 */       !castToServerWorld(this.actor.getWorld()).isNearOccupiedPointOfInterest(this.actor.getBlockPos()));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 36 */     return (this.actor.hasActiveRaid() && 
/* 37 */       !this.actor.getRaid().isFinished() && 
/* 38 */       !castToServerWorld(this.actor.getWorld()).isNearOccupiedPointOfInterest(this.actor.getBlockPos()));
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 43 */     if (this.actor.hasActiveRaid()) {
/* 44 */       Raid raid = this.actor.getRaid();
/* 45 */       if (((RaiderEntity)this.actor).age > this.nextFreeRaiderCheckAge) {
/* 46 */         this.nextFreeRaiderCheckAge = ((RaiderEntity)this.actor).age + 20;
/* 47 */         includeFreeRaiders(raid);
/*    */       } 
/*    */       
/* 50 */       if (!this.actor.isNavigating()) {
/* 51 */         Vec3d vec3d = NoPenaltyTargeting.findTo((PathAwareEntity)this.actor, 15, 4, Vec3d.ofBottomCenter((Vec3i)raid.getCenter()), 1.5707963705062866D);
/* 52 */         if (vec3d != null) {
/* 53 */           this.actor.getNavigation().startMovingTo(vec3d.x, vec3d.y, vec3d.z, 1.0D);
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private void includeFreeRaiders(Raid raid) {
/* 60 */     if (raid.isActive()) {
/* 61 */       ServerWorld serverWorld = castToServerWorld(this.actor.getWorld());
/* 62 */       Set<RaiderEntity> set = Sets.newHashSet();
/*    */ 
/*    */ 
/*    */       
/* 66 */       List<RaiderEntity> list = serverWorld.getEntitiesByClass(RaiderEntity.class, this.actor.getBoundingBox().expand(16.0D), raiderEntity -> (!raiderEntity.hasActiveRaid() && RaidManager.isValidRaiderFor(raiderEntity)));
/*    */       
/* 68 */       set.addAll(list);
/*    */       
/* 70 */       for (RaiderEntity raiderEntity : set)
/* 71 */         raid.addRaider(serverWorld, raid.getGroupsSpawned(), raiderEntity, null, true); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\MoveToRaidCenterGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */