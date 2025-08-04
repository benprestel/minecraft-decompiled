/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.google.common.base.Predicates;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.scoreboard.AbstractTeam;
/*    */ import net.minecraft.scoreboard.Team;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class EntityPredicates
/*    */ {
/*    */   public static final Predicate<Entity> VALID_LIVING_ENTITY;
/*    */   public static final Predicate<Entity> NOT_MOUNTED;
/*    */   public static final Predicate<Entity> VALID_INVENTORIES;
/*    */   public static final Predicate<Entity> EXCEPT_CREATIVE_OR_SPECTATOR;
/*    */   public static final Predicate<Entity> EXCEPT_SPECTATOR;
/* 27 */   public static final Predicate<Entity> VALID_ENTITY = Entity::isAlive; public static final Predicate<Entity> CAN_COLLIDE; static { VALID_LIVING_ENTITY = (entity -> (entity.isAlive() && entity instanceof net.minecraft.entity.LivingEntity));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 38 */     NOT_MOUNTED = (entity -> (entity.isAlive() && !entity.hasPassengers() && !entity.hasVehicle()));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 50 */     VALID_INVENTORIES = (entity -> (entity instanceof net.minecraft.inventory.Inventory && entity.isAlive()));
/*    */     
/* 52 */     EXCEPT_CREATIVE_OR_SPECTATOR = (entity -> { if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (!entity.isSpectator() && !playerEntity.isCreative()); return false; }
/*    */       
/* 54 */       }); EXCEPT_SPECTATOR = (entity -> !entity.isSpectator());
/* 55 */     CAN_COLLIDE = EXCEPT_SPECTATOR.and(entity -> entity.isCollidable(null)); } public static final Predicate<Entity> CAN_HIT = EXCEPT_SPECTATOR.and(Entity::canHit);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Predicate<Entity> maxDistance(double x, double y, double z, double max) {
/* 62 */     double d = max * max;
/* 63 */     return entity -> (entity != null && entity.squaredDistanceTo(d, e, f) <= g);
/*    */   }
/*    */   
/*    */   public static Predicate<Entity> canBePushedBy(Entity entity) {
/* 67 */     Team team = entity.getScoreboardTeam();
/* 68 */     AbstractTeam.CollisionRule collisionRule = (team == null) ? AbstractTeam.CollisionRule.ALWAYS : team.getCollisionRule();
/* 69 */     if (collisionRule == AbstractTeam.CollisionRule.NEVER)
/* 70 */       return (Predicate<Entity>)Predicates.alwaysFalse(); 
/* 71 */     return EXCEPT_SPECTATOR.and(entityx -> {
/*    */           if (!entityx.isPushable())
/*    */             return false;  if ((entity.getWorld()).isClient)
/*    */             if (entityx instanceof PlayerEntity) {
/*    */               PlayerEntity playerEntity = (PlayerEntity)entityx; if (!playerEntity.isMainPlayer())
/*    */                 return false; 
/*    */             } else {
/*    */               return false;
/*    */             }   Team team = entityx.getScoreboardTeam(); AbstractTeam.CollisionRule collisionRule2 = (team == null) ? AbstractTeam.CollisionRule.ALWAYS : team.getCollisionRule(); if (collisionRule2 == AbstractTeam.CollisionRule.NEVER)
/*    */             return false; 
/* 81 */           boolean bl = (abstractTeam != null && abstractTeam.isEqual((AbstractTeam)team));
/* 82 */           return ((collisionRule == AbstractTeam.CollisionRule.PUSH_OWN_TEAM || collisionRule2 == AbstractTeam.CollisionRule.PUSH_OWN_TEAM) && bl) ? false : (
/*    */             
/* 84 */             !((collisionRule == AbstractTeam.CollisionRule.PUSH_OTHER_TEAMS || collisionRule2 == AbstractTeam.CollisionRule.PUSH_OTHER_TEAMS) && !bl));
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Predicate<Entity> rides(Entity entity) {
/* 94 */     return testedEntity -> {
/*    */         while (testedEntity.hasVehicle()) {
/*    */           testedEntity = testedEntity.getVehicle();
/*    */           if (testedEntity == entity)
/*    */             return false; 
/*    */         } 
/*    */         return true;
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityPredicates.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */