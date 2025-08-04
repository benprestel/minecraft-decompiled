/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.google.common.collect.Iterables;
/*    */ import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class LivingTargetCache {
/*    */   private static final LivingTargetCache EMPTY = new LivingTargetCache();
/*    */   private final List<LivingEntity> entities;
/*    */   private final Predicate<LivingEntity> targetPredicate;
/*    */   
/*    */   private LivingTargetCache() {
/* 19 */     this.entities = List.of();
/* 20 */     this.targetPredicate = (entity -> false);
/*    */   }
/*    */   
/*    */   public LivingTargetCache(ServerWorld world, LivingEntity owner, List<LivingEntity> entities) {
/* 24 */     this.entities = entities;
/* 25 */     Object2BooleanOpenHashMap<LivingEntity> object2BooleanOpenHashMap = new Object2BooleanOpenHashMap(entities.size());
/* 26 */     Predicate<LivingEntity> predicate = target -> Sensor.testTargetPredicate(serverWorld, entity, target);
/* 27 */     this.targetPredicate = (entity -> object2BooleanOpenHashMap.computeIfAbsent(entity, predicate));
/*    */   }
/*    */   
/*    */   public static LivingTargetCache empty() {
/* 31 */     return EMPTY;
/*    */   }
/*    */   
/*    */   public Optional<LivingEntity> findFirst(Predicate<LivingEntity> predicate) {
/* 35 */     for (LivingEntity livingEntity : this.entities) {
/* 36 */       if (predicate.test(livingEntity) && this.targetPredicate.test(livingEntity)) {
/* 37 */         return Optional.of(livingEntity);
/*    */       }
/*    */     } 
/*    */     
/* 41 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   public Iterable<LivingEntity> iterate(Predicate<LivingEntity> predicate) {
/* 45 */     return Iterables.filter(this.entities, entity -> (predicate.test(entity) && this.targetPredicate.test(entity)));
/*    */   }
/*    */   
/*    */   public Stream<LivingEntity> stream(Predicate<LivingEntity> predicate) {
/* 49 */     return this.entities.stream().filter(entity -> (predicate.test(entity) && this.targetPredicate.test(entity)));
/*    */   }
/*    */   
/*    */   public boolean contains(LivingEntity entity) {
/* 53 */     return (this.entities.contains(entity) && this.targetPredicate.test(entity));
/*    */   }
/*    */   
/*    */   public boolean anyMatch(Predicate<LivingEntity> predicate) {
/* 57 */     for (LivingEntity livingEntity : this.entities) {
/* 58 */       if (predicate.test(livingEntity) && this.targetPredicate.test(livingEntity)) {
/* 59 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 63 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\LivingTargetCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */