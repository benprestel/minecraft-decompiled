/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface EntityView
/*     */ {
/*     */   List<Entity> getOtherEntities(@Nullable Entity paramEntity, Box paramBox, Predicate<? super Entity> paramPredicate);
/*     */   
/*     */   <T extends Entity> List<T> getEntitiesByType(TypeFilter<Entity, T> paramTypeFilter, Box paramBox, Predicate<? super T> paramPredicate);
/*     */   
/*     */   default <T extends Entity> List<T> getEntitiesByClass(Class<T> entityClass, Box box, Predicate<? super T> predicate) {
/*  43 */     return getEntitiesByType(TypeFilter.instanceOf(entityClass), box, predicate);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   List<? extends PlayerEntity> getPlayers();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default List<Entity> getOtherEntities(@Nullable Entity except, Box box) {
/*  59 */     return getOtherEntities(except, box, EntityPredicates.EXCEPT_SPECTATOR);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean doesNotIntersectEntities(@Nullable Entity except, VoxelShape shape) {
/*  69 */     if (shape.isEmpty()) {
/*  70 */       return true;
/*     */     }
/*  72 */     for (Entity entity : getOtherEntities(except, shape.getBoundingBox())) {
/*  73 */       if (!entity.isRemoved() && entity.intersectionChecked && (except == null || !entity.isConnectedThroughVehicle(except)))
/*     */       {
/*     */         
/*  76 */         if (VoxelShapes.matchesAnywhere(shape, VoxelShapes.cuboid(entity.getBoundingBox()), BooleanBiFunction.AND)) {
/*  77 */           return false;
/*     */         }
/*     */       }
/*     */     } 
/*  81 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   default <T extends Entity> List<T> getNonSpectatingEntities(Class<T> entityClass, Box box) {
/*  86 */     return getEntitiesByClass(entityClass, box, EntityPredicates.EXCEPT_SPECTATOR);
/*     */   }
/*     */   
/*     */   default List<VoxelShape> getEntityCollisions(@Nullable Entity entity, Box box) {
/*  90 */     if (box.getAverageSideLength() < 1.0E-7D) {
/*  91 */       return List.of();
/*     */     }
/*  93 */     Objects.requireNonNull(entity); Predicate<Entity> predicate = (entity == null) ? EntityPredicates.CAN_COLLIDE : EntityPredicates.EXCEPT_SPECTATOR.and(entity::collidesWith);
/*  94 */     List<Entity> list = getOtherEntities(entity, box.expand(1.0E-7D), predicate);
/*  95 */     if (list.isEmpty()) {
/*  96 */       return List.of();
/*     */     }
/*  98 */     ImmutableList.Builder<VoxelShape> builder = ImmutableList.builderWithExpectedSize(list.size());
/*     */     
/* 100 */     for (Entity entity2 : list) {
/* 101 */       builder.add(VoxelShapes.cuboid(entity2.getBoundingBox()));
/*     */     }
/*     */     
/* 104 */     return (List<VoxelShape>)builder.build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   default PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, @Nullable Predicate<Entity> targetPredicate) {
/* 111 */     double d = -1.0D;
/* 112 */     PlayerEntity playerEntity = null;
/*     */     
/* 114 */     for (PlayerEntity playerEntity2 : getPlayers()) {
/* 115 */       if (targetPredicate != null && !targetPredicate.test(playerEntity2))
/* 116 */         continue;  double e = playerEntity2.squaredDistanceTo(x, y, z);
/* 117 */       if ((maxDistance < 0.0D || e < maxDistance * maxDistance) && (d == -1.0D || e < d)) {
/* 118 */         d = e;
/* 119 */         playerEntity = playerEntity2;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 124 */     return playerEntity;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   default PlayerEntity getClosestPlayer(Entity entity, double maxDistance) {
/* 129 */     return getClosestPlayer(entity.getX(), entity.getY(), entity.getZ(), maxDistance, false);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   default PlayerEntity getClosestPlayer(double x, double y, double z, double maxDistance, boolean ignoreCreative) {
/* 134 */     Predicate<Entity> predicate = ignoreCreative ? EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR : EntityPredicates.EXCEPT_SPECTATOR;
/* 135 */     return getClosestPlayer(x, y, z, maxDistance, predicate);
/*     */   }
/*     */   
/*     */   default boolean isPlayerInRange(double x, double y, double z, double range) {
/* 139 */     for (PlayerEntity playerEntity : getPlayers()) {
/* 140 */       if (!EntityPredicates.EXCEPT_SPECTATOR.test(playerEntity) || !EntityPredicates.VALID_LIVING_ENTITY.test(playerEntity))
/* 141 */         continue;  double d = playerEntity.squaredDistanceTo(x, y, z);
/* 142 */       if (range < 0.0D || d < range * range) {
/* 143 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 148 */     return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   default PlayerEntity getPlayerByUuid(UUID uuid) {
/* 153 */     for (int i = 0; i < getPlayers().size(); i++) {
/* 154 */       PlayerEntity playerEntity = getPlayers().get(i);
/* 155 */       if (uuid.equals(playerEntity.getUuid())) {
/* 156 */         return playerEntity;
/*     */       }
/*     */     } 
/*     */     
/* 160 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\EntityView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */