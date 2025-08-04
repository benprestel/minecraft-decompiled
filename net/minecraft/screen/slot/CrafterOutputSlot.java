/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public class CrafterOutputSlot extends Slot {
/*    */   public CrafterOutputSlot(Inventory inventory, int i, int j, int k) {
/* 10 */     super(inventory, i, j, k);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onQuickTransfer(ItemStack newItem, ItemStack original) {}
/*    */ 
/*    */   
/*    */   public boolean canTakeItems(PlayerEntity playerEntity) {
/* 19 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<ItemStack> tryTakeStackRange(int min, int max, PlayerEntity player) {
/* 24 */     return Optional.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack takeStackRange(int min, int max, PlayerEntity player) {
/* 29 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack insertStack(ItemStack stack) {
/* 34 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack insertStack(ItemStack stack, int count) {
/* 39 */     return insertStack(stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canTakePartial(PlayerEntity player) {
/* 44 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 49 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack takeStack(int amount) {
/* 54 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onTakeItem(PlayerEntity player, ItemStack stack) {}
/*    */ 
/*    */   
/*    */   public boolean canBeHighlighted() {
/* 63 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean disablesDynamicDisplay() {
/* 68 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\CrafterOutputSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */