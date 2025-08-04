/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.village.VillagerProfession;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SecondaryPointsOfInterestSensor extends Sensor<VillagerEntity> {
/*    */   public SecondaryPointsOfInterestSensor() {
/* 20 */     super(40);
/*    */   }
/*    */   private static final int RUN_TIME = 40;
/*    */   protected void sense(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/* 24 */     RegistryKey<World> registryKey = serverWorld.getRegistryKey();
/* 25 */     BlockPos blockPos = villagerEntity.getBlockPos();
/* 26 */     List<GlobalPos> list = Lists.newArrayList();
/* 27 */     int i = 4;
/*    */     
/* 29 */     for (int j = -4; j <= 4; j++) {
/* 30 */       for (int k = -2; k <= 2; k++) {
/* 31 */         for (int l = -4; l <= 4; l++) {
/* 32 */           BlockPos blockPos2 = blockPos.add(j, k, l);
/* 33 */           if (((VillagerProfession)villagerEntity.getVillagerData().profession().value()).secondaryJobSites().contains(serverWorld.getBlockState(blockPos2).getBlock())) {
/* 34 */             list.add(GlobalPos.create(registryKey, blockPos2));
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 40 */     Brain<?> brain = villagerEntity.getBrain();
/* 41 */     if (!list.isEmpty()) {
/* 42 */       brain.remember(MemoryModuleType.SECONDARY_JOB_SITE, list);
/*    */     } else {
/* 44 */       brain.forget(MemoryModuleType.SECONDARY_JOB_SITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 50 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.SECONDARY_JOB_SITE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\SecondaryPointsOfInterestSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */