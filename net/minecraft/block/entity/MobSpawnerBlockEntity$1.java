/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.spawner.MobSpawnerEntry;
/*    */ import net.minecraft.block.spawner.MobSpawnerLogic;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */   null(MobSpawnerBlockEntity mobSpawnerBlockEntity) {}
/*    */   
/*    */   public void sendStatus(World world, BlockPos pos, int status) {
/* 24 */     world.addSyncedBlockEvent(pos, Blocks.SPAWNER, status, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSpawnEntry(@Nullable World world, BlockPos pos, MobSpawnerEntry spawnEntry) {
/* 29 */     super.setSpawnEntry(world, pos, spawnEntry);
/* 30 */     if (world != null) {
/* 31 */       BlockState blockState = world.getBlockState(pos);
/* 32 */       world.updateListeners(pos, blockState, blockState, 260);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\MobSpawnerBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */