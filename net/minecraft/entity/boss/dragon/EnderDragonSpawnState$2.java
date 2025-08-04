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
/* 31 */     if (tick < 100) {
/* 32 */       if (tick == 0 || tick == 50 || tick == 51 || tick == 52 || tick >= 95) {
/* 33 */         world.syncWorldEvent(3001, new BlockPos(0, 128, 0), 0);
/*    */       }
/*    */     } else {
/* 36 */       fight.setSpawnState(SUMMONING_PILLARS);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonSpawnState$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */