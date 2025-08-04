/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.DoubleInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.screen.GenericContainerScreenHandler;
/*    */ import net.minecraft.sound.SoundEvents;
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
/*    */ class null
/*    */   extends ViewerCountManager
/*    */ {
/*    */   null(ChestBlockEntity chestBlockEntity) {}
/*    */   
/*    */   protected void onContainerOpen(World world, BlockPos pos, BlockState state) {
/* 33 */     ChestBlockEntity.playSound(world, pos, state, SoundEvents.BLOCK_CHEST_OPEN);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onContainerClose(World world, BlockPos pos, BlockState state) {
/* 38 */     ChestBlockEntity.playSound(world, pos, state, SoundEvents.BLOCK_CHEST_CLOSE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) {
/* 43 */     this.field_27211.onViewerCountUpdate(world, pos, state, oldViewerCount, newViewerCount);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isPlayerViewing(PlayerEntity player) {
/* 48 */     if (player.currentScreenHandler instanceof GenericContainerScreenHandler) {
/*    */ 
/*    */       
/* 51 */       Inventory inventory = ((GenericContainerScreenHandler)player.currentScreenHandler).getInventory();
/* 52 */       return (inventory == this.field_27211 || (inventory instanceof DoubleInventory && ((DoubleInventory)inventory).isPart(this.field_27211)));
/*    */     } 
/*    */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ChestBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */