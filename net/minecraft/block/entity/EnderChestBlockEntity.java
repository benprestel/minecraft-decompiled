/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.sound.SoundCategory;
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
/*    */ public class EnderChestBlockEntity
/*    */   extends BlockEntity
/*    */   implements LidOpenable
/*    */ {
/*    */   private final ChestLidAnimator lidAnimator;
/*    */   private final ViewerCountManager stateManager;
/*    */   
/*    */   public EnderChestBlockEntity(BlockPos pos, BlockState state) {
/* 55 */     super(BlockEntityType.ENDER_CHEST, pos, state); this.lidAnimator = new ChestLidAnimator(); this.stateManager = new ViewerCountManager(this) {
/*    */         protected void onContainerOpen(World world, BlockPos pos, BlockState state) { world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_ENDER_CHEST_OPEN, SoundCategory.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F); }
/*    */         protected void onContainerClose(World world, BlockPos pos, BlockState state) { world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_ENDER_CHEST_CLOSE, SoundCategory.BLOCKS, 0.5F, world.random.nextFloat() * 0.1F + 0.9F); } protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) { world.addSyncedBlockEvent(this.field_27218.pos, Blocks.ENDER_CHEST, 1, newViewerCount); } protected boolean isPlayerViewing(PlayerEntity player) { return player.getEnderChestInventory().isActiveBlockEntity(this.field_27218); }
/*    */       };
/* 59 */   } public static void clientTick(World world, BlockPos pos, BlockState state, EnderChestBlockEntity blockEntity) { blockEntity.lidAnimator.step(); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean onSyncedBlockEvent(int type, int data) {
/* 64 */     if (type == 1) {
/* 65 */       this.lidAnimator.setOpen((data > 0));
/* 66 */       return true;
/*    */     } 
/* 68 */     return super.onSyncedBlockEvent(type, data);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onOpen(PlayerEntity player) {
/* 73 */     if (!this.removed && !player.isSpectator()) {
/* 74 */       this.stateManager.openContainer(player, getWorld(), getPos(), getCachedState());
/*    */     }
/*    */   }
/*    */   
/*    */   public void onClose(PlayerEntity player) {
/* 79 */     if (!this.removed && !player.isSpectator()) {
/* 80 */       this.stateManager.closeContainer(player, getWorld(), getPos(), getCachedState());
/*    */     }
/*    */   }
/*    */   
/*    */   public boolean canPlayerUse(PlayerEntity player) {
/* 85 */     return Inventory.canPlayerUse(this, player);
/*    */   }
/*    */   
/*    */   public void onScheduledTick() {
/* 89 */     if (!this.removed) {
/* 90 */       this.stateManager.updateViewerCount(getWorld(), getPos(), getCachedState());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public float getAnimationProgress(float tickProgress) {
/* 96 */     return this.lidAnimator.getProgress(tickProgress);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\EnderChestBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */