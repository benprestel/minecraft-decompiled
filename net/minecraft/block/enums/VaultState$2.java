/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.block.entity.VaultBlockEntity;
/*    */ import net.minecraft.block.vault.VaultConfig;
/*    */ import net.minecraft.block.vault.VaultSharedData;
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
/*    */ enum null
/*    */ {
/*    */   protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/* 29 */     if (!sharedData.hasDisplayItem()) {
/* 30 */       VaultBlockEntity.Server.updateDisplayItem(world, this, config, sharedData, pos);
/*    */     }
/*    */     
/* 33 */     world.syncWorldEvent(3015, pos, ominous ? 1 : 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\VaultState$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */