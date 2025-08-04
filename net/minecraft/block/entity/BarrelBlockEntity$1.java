/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.player.PlayerEntity;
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
/*    */ class null
/*    */   extends ViewerCountManager
/*    */ {
/*    */   null(BarrelBlockEntity barrelBlockEntity) {}
/*    */   
/*    */   protected void onContainerOpen(World world, BlockPos pos, BlockState state) {
/* 30 */     this.field_27208.playSound(state, SoundEvents.BLOCK_BARREL_OPEN);
/* 31 */     this.field_27208.setOpen(state, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onContainerClose(World world, BlockPos pos, BlockState state) {
/* 36 */     this.field_27208.playSound(state, SoundEvents.BLOCK_BARREL_CLOSE);
/* 37 */     this.field_27208.setOpen(state, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) {}
/*    */ 
/*    */   
/*    */   protected boolean isPlayerViewing(PlayerEntity player) {
/* 46 */     if (player.currentScreenHandler instanceof GenericContainerScreenHandler) {
/* 47 */       Inventory inventory = ((GenericContainerScreenHandler)player.currentScreenHandler).getInventory();
/* 48 */       return (inventory == this.field_27208);
/*    */     } 
/* 50 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BarrelBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */