/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiPredicate;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmadilloScareDetectedSensor<T extends LivingEntity>
/*    */   extends Sensor<T>
/*    */ {
/*    */   private final BiPredicate<T, LivingEntity> threateningEntityPredicate;
/*    */   private final Predicate<T> canRollUpPredicate;
/*    */   private final MemoryModuleType<Boolean> memoryModuleType;
/*    */   private final int expiry;
/*    */   
/*    */   public ArmadilloScareDetectedSensor(int senseInterval, BiPredicate<T, LivingEntity> threateningEntityPredicate, Predicate<T> canRollUpPredicate, MemoryModuleType<Boolean> memoryModuleType, int expiry) {
/* 25 */     super(senseInterval);
/* 26 */     this.threateningEntityPredicate = threateningEntityPredicate;
/* 27 */     this.canRollUpPredicate = canRollUpPredicate;
/* 28 */     this.memoryModuleType = memoryModuleType;
/* 29 */     this.expiry = expiry;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, T entity) {
/* 34 */     if (!this.canRollUpPredicate.test(entity)) {
/* 35 */       clear(entity);
/*    */     } else {
/* 37 */       tryDetectThreat(entity);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 43 */     return Set.of(MemoryModuleType.MOBS);
/*    */   }
/*    */   
/*    */   public void tryDetectThreat(T entity) {
/* 47 */     Optional<List<LivingEntity>> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.MOBS);
/* 48 */     if (optional.isEmpty())
/* 49 */       return;  boolean bl = ((List)optional.get()).stream().anyMatch(threat -> this.threateningEntityPredicate.test((T)livingEntity, threat));
/* 50 */     if (bl) {
/* 51 */       onDetected(entity);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void onDetected(T entity) {
/* 57 */     entity.getBrain().remember(this.memoryModuleType, Boolean.valueOf(true), this.expiry);
/*    */   }
/*    */   
/*    */   public void clear(T entity) {
/* 61 */     entity.getBrain().forget(this.memoryModuleType);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\ArmadilloScareDetectedSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */