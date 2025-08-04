/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.registry.tag.EntityTypeTags;
/*    */ 
/*    */ public class NearestFollowableFriendlyMobSensor
/*    */   extends NearestVisibleAdultSensor {
/*    */   protected void find(LivingEntity entity, LivingTargetCache targetCache) {
/* 13 */     Objects.requireNonNull(LivingEntity.class); Optional<LivingEntity> optional = targetCache.findFirst(potentialFriend -> (potentialFriend.getType().isIn(EntityTypeTags.FOLLOWABLE_FRIENDLY_MOBS) && !potentialFriend.isBaby())).map(LivingEntity.class::cast);
/*    */ 
/*    */     
/* 16 */     entity.getBrain().remember(MemoryModuleType.NEAREST_VISIBLE_ADULT, optional);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestFollowableFriendlyMobSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */