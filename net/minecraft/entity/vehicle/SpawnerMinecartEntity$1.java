/*    */ package net.minecraft.entity.vehicle;
/*    */ 
/*    */ import net.minecraft.block.spawner.MobSpawnerLogic;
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
/*    */ class null
/*    */   extends MobSpawnerLogic
/*    */ {
/*    */   null(SpawnerMinecartEntity spawnerMinecartEntity) {}
/*    */   
/*    */   public void sendStatus(World world, BlockPos pos, int status) {
/* 20 */     world.sendEntityStatus(this.field_7747, (byte)status);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\SpawnerMinecartEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */