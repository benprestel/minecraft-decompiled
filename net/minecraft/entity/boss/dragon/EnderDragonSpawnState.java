/*    */ package net.minecraft.entity.boss.dragon;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.gen.feature.EndSpikeFeature;
/*    */ import net.minecraft.world.gen.feature.EndSpikeFeatureConfig;
/*    */ import net.minecraft.world.gen.feature.Feature;
/*    */ import net.minecraft.world.gen.feature.FeatureConfig;
/*    */ 
/*    */ public enum EnderDragonSpawnState {
/*    */   START {
/*    */     public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {
/* 19 */       BlockPos blockPos = new BlockPos(0, 128, 0);
/*    */       
/* 21 */       for (EndCrystalEntity endCrystalEntity : crystals) {
/* 22 */         endCrystalEntity.setBeamTarget(blockPos);
/*    */       }
/*    */       
/* 25 */       fight.setSpawnState(PREPARING_TO_SUMMON_PILLARS);
/*    */     }
/*    */   },
/*    */   PREPARING_TO_SUMMON_PILLARS
/*    */   {
/*    */     public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {
/* 31 */       if (tick < 100) {
/* 32 */         if (tick == 0 || tick == 50 || tick == 51 || tick == 52 || tick >= 95) {
/* 33 */           world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/*    */         }
/*    */       } else {
/* 36 */         fight.setSpawnState(SUMMONING_PILLARS);
/*    */       } 
/*    */     }
/*    */   },
/*    */   SUMMONING_PILLARS
/*    */   {
/*    */     public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {
/* 43 */       int i = 40;
/* 44 */       boolean bl = (tick % 40 == 0);
/* 45 */       boolean bl2 = (tick % 40 == 39);
/* 46 */       if (bl || bl2) {
/* 47 */         List<EndSpikeFeature.Spike> list = EndSpikeFeature.getSpikes((StructureWorldAccess)world);
/* 48 */         int j = tick / 40;
/* 49 */         if (j < list.size()) {
/* 50 */           EndSpikeFeature.Spike spike = list.get(j);
/* 51 */           if (bl) {
/* 52 */             for (EndCrystalEntity endCrystalEntity : crystals) {
/* 53 */               endCrystalEntity.setBeamTarget(new BlockPos(spike.getCenterX(), spike.getHeight() + 1, spike.getCenterZ()));
/*    */             }
/*    */           } else {
/* 56 */             int k = 10;
/*    */             
/* 58 */             for (BlockPos blockPos : BlockPos.iterate(new BlockPos(spike.getCenterX() - 10, spike.getHeight() - 10, spike.getCenterZ() - 10), new BlockPos(spike.getCenterX() + 10, spike.getHeight() + 10, spike.getCenterZ() + 10)))
/*    */             {
/*    */ 
/*    */               
/* 62 */               world.removeBlock(blockPos, false);
/*    */             }
/*    */             
/* 65 */             world.createExplosion(null, (spike.getCenterX() + 0.5F), spike.getHeight(), (spike.getCenterZ() + 0.5F), 5.0F, World.ExplosionSourceType.BLOCK);
/* 66 */             EndSpikeFeatureConfig endSpikeFeatureConfig = new EndSpikeFeatureConfig(true, (List)ImmutableList.of(spike), new BlockPos(0, 128, 0));
/* 67 */             Feature.END_SPIKE.generateIfValid((FeatureConfig)endSpikeFeatureConfig, (StructureWorldAccess)world, world.getChunkManager().getChunkGenerator(), Random.create(), new BlockPos(spike.getCenterX(), 45, spike.getCenterZ()));
/*    */           
/*    */           }
/*    */         
/*    */         }
/* 72 */         else if (bl) {
/* 73 */           fight.setSpawnState(SUMMONING_DRAGON);
/*    */         } 
/*    */       } 
/*    */     }
/*    */   },
/*    */   SUMMONING_DRAGON
/*    */   {
/*    */     public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {
/* 81 */       if (tick >= 100) {
/* 82 */         fight.setSpawnState(END);
/* 83 */         fight.resetEndCrystals();
/*    */         
/* 85 */         for (EndCrystalEntity endCrystalEntity : crystals) {
/* 86 */           endCrystalEntity.setBeamTarget(null);
/* 87 */           world.createExplosion((Entity)endCrystalEntity, endCrystalEntity.getX(), endCrystalEntity.getY(), endCrystalEntity.getZ(), 6.0F, World.ExplosionSourceType.NONE);
/* 88 */           endCrystalEntity.discard();
/*    */         } 
/* 90 */       } else if (tick >= 80) {
/* 91 */         world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/* 92 */       } else if (tick == 0) {
/* 93 */         for (EndCrystalEntity endCrystalEntity : crystals) {
/* 94 */           endCrystalEntity.setBeamTarget(new BlockPos(0, 128, 0));
/*    */         }
/* 96 */       } else if (tick < 5) {
/* 97 */         world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/*    */       } 
/*    */     }
/*    */   },
/*    */   END {
/*    */     public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {}
/*    */   };
/*    */   
/*    */   public abstract void run(ServerWorld paramServerWorld, EnderDragonFight paramEnderDragonFight, List<EndCrystalEntity> paramList, int paramInt, BlockPos paramBlockPos);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonSpawnState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */