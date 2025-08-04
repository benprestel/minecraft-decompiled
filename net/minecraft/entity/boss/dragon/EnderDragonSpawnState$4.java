/*    */ package net.minecraft.entity.boss.dragon;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum null
/*    */ {
/*    */   public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) {
/* 81 */     if (tick >= 100) {
/* 82 */       fight.setSpawnState(END);
/* 83 */       fight.resetEndCrystals();
/*    */       
/* 85 */       for (EndCrystalEntity endCrystalEntity : crystals) {
/* 86 */         endCrystalEntity.setBeamTarget(null);
/* 87 */         world.createExplosion((Entity)endCrystalEntity, endCrystalEntity.getX(), endCrystalEntity.getY(), endCrystalEntity.getZ(), 6.0F, World.ExplosionSourceType.NONE);
/* 88 */         endCrystalEntity.discard();
/*    */       } 
/* 90 */     } else if (tick >= 80) {
/* 91 */       world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/* 92 */     } else if (tick == 0) {
/* 93 */       for (EndCrystalEntity endCrystalEntity : crystals) {
/* 94 */         endCrystalEntity.setBeamTarget(new BlockPos(0, 128, 0));
/*    */       }
/* 96 */     } else if (tick < 5) {
/* 97 */       world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonSpawnState$4.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */