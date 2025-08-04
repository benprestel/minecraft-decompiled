/*    */ package net.minecraft.entity.boss.dragon;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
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
/* 19 */     BlockPos blockPos = new BlockPos(0, 128, 0);
/*    */     
/* 21 */     for (EndCrystalEntity endCrystalEntity : crystals) {
/* 22 */       endCrystalEntity.setBeamTarget(blockPos);
/*    */     }
/*    */     
/* 25 */     fight.setSpawnState(PREPARING_TO_SUMMON_PILLARS);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonSpawnState$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */