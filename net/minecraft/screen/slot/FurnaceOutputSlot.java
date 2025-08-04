/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class FurnaceOutputSlot extends Slot {
/*    */   private final PlayerEntity player;
/*    */   private int amount;
/*    */   
/*    */   public FurnaceOutputSlot(PlayerEntity player, Inventory inventory, int index, int x, int y) {
/* 14 */     super(inventory, index, x, y);
/* 15 */     this.player = player;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack takeStack(int amount) {
/* 25 */     if (hasStack()) {
/* 26 */       this.amount += Math.min(amount, getStack().getCount());
/*    */     }
/*    */     
/* 29 */     return super.takeStack(amount);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/* 34 */     onCrafted(stack);
/* 35 */     super.onTakeItem(player, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCrafted(ItemStack stack, int amount) {
/* 40 */     this.amount += amount;
/* 41 */     onCrafted(stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCrafted(ItemStack stack) {
/* 46 */     stack.onCraftByPlayer(this.player, this.amount);
/* 47 */     PlayerEntity playerEntity = this.player; if (playerEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)playerEntity; Inventory inventory = this.inventory; if (inventory instanceof AbstractFurnaceBlockEntity) { AbstractFurnaceBlockEntity abstractFurnaceBlockEntity = (AbstractFurnaceBlockEntity)inventory;
/* 48 */         abstractFurnaceBlockEntity.dropExperienceForRecipesUsed(serverPlayerEntity); }
/*    */        }
/*    */     
/* 51 */     this.amount = 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\FurnaceOutputSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */