/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class GolemLastSeenSensor extends Sensor<LivingEntity> {
/*    */   private static final int RUN_TIME = 200;
/*    */   private static final int GOLEM_DETECTED_WARMUP = 599;
/*    */   
/*    */   public GolemLastSeenSensor() {
/* 17 */     this(200);
/*    */   }
/*    */   
/*    */   public GolemLastSeenSensor(int i) {
/* 21 */     super(i);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 26 */     senseIronGolem(entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 31 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.MOBS);
/*    */   }
/*    */   
/*    */   public static void senseIronGolem(LivingEntity entity) {
/* 35 */     Optional<List<LivingEntity>> optional = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.MOBS);
/* 36 */     if (optional.isEmpty())
/* 37 */       return;  boolean bl = ((List)optional.get()).stream().anyMatch(seenEntity -> seenEntity.getType().equals(EntityType.IRON_GOLEM));
/* 38 */     if (bl) {
/* 39 */       rememberIronGolem(entity);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static void rememberIronGolem(LivingEntity entity) {
/* 45 */     entity.getBrain().remember(MemoryModuleType.GOLEM_DETECTED_RECENTLY, Boolean.valueOf(true), 599L);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\GolemLastSeenSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */