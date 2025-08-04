/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ 
/*    */ public class Generic3x3ContainerScreenHandler extends ScreenHandler {
/*    */   private static final int CONTAINER_SIZE = 9;
/*    */   private static final int INVENTORY_START = 9;
/*    */   private static final int INVENTORY_END = 36;
/*    */   private static final int HOTBAR_START = 36;
/*    */   private static final int HOTBAR_END = 45;
/*    */   private final Inventory inventory;
/*    */   
/*    */   public Generic3x3ContainerScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 19 */     this(syncId, playerInventory, (Inventory)new SimpleInventory(9));
/*    */   }
/*    */   
/*    */   public Generic3x3ContainerScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
/* 23 */     super(ScreenHandlerType.GENERIC_3X3, syncId);
/* 24 */     checkSize(inventory, 9);
/* 25 */     this.inventory = inventory;
/* 26 */     inventory.onOpen(playerInventory.player);
/* 27 */     add3x3Slots(inventory, 62, 17);
/* 28 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*    */   }
/*    */   
/*    */   protected void add3x3Slots(Inventory inventory, int x, int y) {
/* 32 */     for (int i = 0; i < 3; i++) {
/* 33 */       for (int j = 0; j < 3; j++) {
/* 34 */         int k = j + i * 3;
/* 35 */         addSlot(new Slot(inventory, k, x + j * 18, y + i * 18));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canUse(PlayerEntity player) {
/* 42 */     return this.inventory.canPlayerUse(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 47 */     ItemStack itemStack = ItemStack.EMPTY;
/* 48 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 49 */     if (slot2 != null && slot2.hasStack()) {
/* 50 */       ItemStack itemStack2 = slot2.getStack();
/* 51 */       itemStack = itemStack2.copy();
/* 52 */       if (slot < 9) {
/* 53 */         if (!insertItem(itemStack2, 9, 45, true)) {
/* 54 */           return ItemStack.EMPTY;
/*    */         }
/* 56 */       } else if (!insertItem(itemStack2, 0, 9, false)) {
/* 57 */         return ItemStack.EMPTY;
/*    */       } 
/*    */       
/* 60 */       if (itemStack2.isEmpty()) {
/* 61 */         slot2.setStack(ItemStack.EMPTY);
/*    */       } else {
/* 63 */         slot2.markDirty();
/*    */       } 
/*    */       
/* 66 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 67 */         return ItemStack.EMPTY;
/*    */       }
/*    */       
/* 70 */       slot2.onTakeItem(player, itemStack2);
/*    */     } 
/*    */     
/* 73 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClosed(PlayerEntity player) {
/* 78 */     super.onClosed(player);
/* 79 */     this.inventory.onClose(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\Generic3x3ContainerScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */