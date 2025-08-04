/*    */ package net.minecraft.world;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Box;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface EntityLookupView
/*    */   extends EntityView
/*    */ {
/*    */   @Nullable
/*    */   default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, LivingEntity entity) {
/* 17 */     return getClosestEntity(getPlayers(), targetPredicate, entity, entity.getX(), entity.getY(), entity.getZ());
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, LivingEntity entity, double x, double y, double z) {
/* 22 */     return getClosestEntity(getPlayers(), targetPredicate, entity, x, y, z);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default PlayerEntity getClosestPlayer(TargetPredicate targetPredicate, double x, double y, double z) {
/* 27 */     return getClosestEntity(getPlayers(), targetPredicate, (LivingEntity)null, x, y, z);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   default <T extends LivingEntity> T getClosestEntity(Class<? extends T> clazz, TargetPredicate targetPredicate, @Nullable LivingEntity entity, double x, double y, double z, Box box) {
/* 34 */     return getClosestEntity(getEntitiesByClass(clazz, box, potentialEntity -> true), targetPredicate, entity, x, y, z);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   default <T extends LivingEntity> T getClosestEntity(List<? extends T> entities, TargetPredicate targetPredicate, @Nullable LivingEntity entity, double x, double y, double z) {
/*    */     LivingEntity livingEntity1;
/* 41 */     double d = -1.0D;
/* 42 */     T livingEntity = null;
/*    */     
/* 44 */     for (LivingEntity livingEntity2 : entities) {
/* 45 */       if (!targetPredicate.test(toServerWorld(), entity, livingEntity2))
/* 46 */         continue;  double e = livingEntity2.squaredDistanceTo(x, y, z);
/* 47 */       if (d == -1.0D || e < d) {
/* 48 */         d = e;
/* 49 */         livingEntity1 = livingEntity2;
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 54 */     return (T)livingEntity1;
/*    */   }
/*    */   
/*    */   default List<PlayerEntity> getPlayers(TargetPredicate targetPredicate, LivingEntity entity, Box box) {
/* 58 */     List<PlayerEntity> list = new ArrayList<>();
/*    */     
/* 60 */     for (PlayerEntity playerEntity : getPlayers()) {
/* 61 */       if (box.contains(playerEntity.getX(), playerEntity.getY(), playerEntity.getZ()) && targetPredicate.test(toServerWorld(), entity, (LivingEntity)playerEntity)) {
/* 62 */         list.add(playerEntity);
/*    */       }
/*    */     } 
/*    */     
/* 66 */     return list;
/*    */   }
/*    */   
/*    */   default <T extends LivingEntity> List<T> getTargets(Class<T> clazz, TargetPredicate targetPredicate, LivingEntity entity, Box box) {
/* 70 */     List<T> list = (List)getEntitiesByClass((Class)clazz, box, entity -> true);
/* 71 */     List<T> list2 = new ArrayList<>();
/*    */     
/* 73 */     for (LivingEntity livingEntity : list) {
/* 74 */       if (targetPredicate.test(toServerWorld(), entity, livingEntity)) {
/* 75 */         list2.add((T)livingEntity);
/*    */       }
/*    */     } 
/*    */     
/* 79 */     return list2;
/*    */   }
/*    */   
/*    */   ServerWorld toServerWorld();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\EntityLookupView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */