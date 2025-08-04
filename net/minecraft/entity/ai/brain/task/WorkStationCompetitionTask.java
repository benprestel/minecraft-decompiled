/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.village.VillagerProfession;
/*    */ import net.minecraft.world.poi.PointOfInterestType;
/*    */ 
/*    */ public class WorkStationCompetitionTask {
/*    */   public static Task<VillagerEntity> create() {
/* 16 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.JOB_SITE), context.queryMemoryValue(MemoryModuleType.MOBS)).apply(context, ()));
/*    */   }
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
/*    */   private static VillagerEntity keepJobSiteForMoreExperiencedVillager(VillagerEntity first, VillagerEntity second) {
/*    */     VillagerEntity villagerEntity, villagerEntity2;
/* 41 */     if (first.getExperience() > second.getExperience()) {
/* 42 */       villagerEntity = first;
/* 43 */       villagerEntity2 = second;
/*    */     } else {
/* 45 */       villagerEntity = second;
/* 46 */       villagerEntity2 = first;
/*    */     } 
/*    */     
/* 49 */     villagerEntity2.getBrain().forget(MemoryModuleType.JOB_SITE);
/* 50 */     return villagerEntity;
/*    */   }
/*    */   
/*    */   private static boolean isUsingWorkStationAt(GlobalPos pos, RegistryEntry<PointOfInterestType> poiType, VillagerEntity villager) {
/* 54 */     Optional<GlobalPos> optional = villager.getBrain().getOptionalRegisteredMemory(MemoryModuleType.JOB_SITE);
/* 55 */     return (optional.isPresent() && pos.equals(optional.get()) && isCompletedWorkStation(poiType, villager.getVillagerData().profession()));
/*    */   }
/*    */   
/*    */   private static boolean isCompletedWorkStation(RegistryEntry<PointOfInterestType> poiType, RegistryEntry<VillagerProfession> profession) {
/* 59 */     return ((VillagerProfession)profession.value()).heldWorkstation().test(poiType);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WorkStationCompetitionTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */