/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import it.unimi.dsi.fastutil.longs.Long2LongMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.task.FindPointOfInterestTask;
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.poi.PointOfInterestStorage;
/*    */ import net.minecraft.world.poi.PointOfInterestType;
/*    */ import net.minecraft.world.poi.PointOfInterestTypes;
/*    */ 
/*    */ public class NearestBedSensor
/*    */   extends Sensor<MobEntity>
/*    */ {
/*    */   private static final int REMEMBER_TIME = 40;
/*    */   private static final int MAX_TRIES = 5;
/*    */   private static final int MAX_EXPIRY_TIME = 20;
/*    */   
/*    */   public NearestBedSensor() {
/* 31 */     super(20); this.positionToExpiryTime = (Long2LongMap)new Long2LongOpenHashMap();
/*    */   }
/*    */   private final Long2LongMap positionToExpiryTime; private int tries; private long expiryTime;
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 36 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.NEAREST_BED);
/*    */   }
/*    */   
/*    */   protected void sense(ServerWorld serverWorld, MobEntity mobEntity) {
/* 40 */     if (!mobEntity.isBaby())
/* 41 */       return;  this.tries = 0;
/* 42 */     this.expiryTime = serverWorld.getTime() + serverWorld.getRandom().nextInt(20);
/* 43 */     PointOfInterestStorage pointOfInterestStorage = serverWorld.getPointOfInterestStorage();
/* 44 */     Predicate<BlockPos> predicate = pos -> {
/*    */         long l = pos.asLong();
/*    */         
/*    */         if (this.positionToExpiryTime.containsKey(l)) {
/*    */           return false;
/*    */         }
/*    */         if (++this.tries >= 5) {
/*    */           return false;
/*    */         }
/*    */         this.positionToExpiryTime.put(l, this.expiryTime + 40L);
/*    */         return true;
/*    */       };
/* 56 */     Set<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> set = (Set<Pair<RegistryEntry<PointOfInterestType>, BlockPos>>)pointOfInterestStorage.getTypesAndPositions(registryEntry -> registryEntry.matchesKey(PointOfInterestTypes.HOME), predicate, mobEntity.getBlockPos(), 48, PointOfInterestStorage.OccupationStatus.ANY).collect(Collectors.toSet());
/*    */ 
/*    */     
/* 59 */     Path path = FindPointOfInterestTask.findPathToPoi(mobEntity, set);
/* 60 */     if (path != null && path.reachesTarget()) {
/* 61 */       BlockPos blockPos = path.getTarget();
/* 62 */       Optional<RegistryEntry<PointOfInterestType>> optional = pointOfInterestStorage.getType(blockPos);
/* 63 */       if (optional.isPresent()) {
/* 64 */         mobEntity.getBrain().remember(MemoryModuleType.NEAREST_BED, blockPos);
/*    */       }
/* 66 */     } else if (this.tries < 5) {
/* 67 */       this.positionToExpiryTime.long2LongEntrySet().removeIf(entry -> (entry.getLongValue() < this.expiryTime));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestBedSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */