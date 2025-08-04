/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ 
/*    */ public class HopperScreenHandler extends ScreenHandler {
/*    */   public static final int SLOT_COUNT = 5;
/*    */   private final Inventory inventory;
/*    */   
/*    */   public HopperScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 15 */     this(syncId, playerInventory, (Inventory)new SimpleInventory(5));
/*    */   }
/*    */   
/*    */   public HopperScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
/* 19 */     super(ScreenHandlerType.HOPPER, syncId);
/* 20 */     this.inventory = inventory;
/* 21 */     checkSize(inventory, 5);
/* 22 */     inventory.onOpen(playerInventory.player);
/*    */     
/* 24 */     for (int i = 0; i < 5; i++) {
/* 25 */       addSlot(new Slot(inventory, i, 44 + i * 18, 20));
/*    */     }
/*    */     
/* 28 */     addPlayerSlots((Inventory)playerInventory, 8, 51);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canUse(PlayerEntity player) {
/* 33 */     return this.inventory.canPlayerUse(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 38 */     ItemStack itemStack = ItemStack.EMPTY;
/* 39 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 40 */     if (slot2 != null && slot2.hasStack()) {
/* 41 */       ItemStack itemStack2 = slot2.getStack();
/* 42 */       itemStack = itemStack2.copy();
/* 43 */       if (slot < this.inventory.size()) {
/* 44 */         if (!insertItem(itemStack2, this.inventory.size(), this.slots.size(), true)) {
/* 45 */           return ItemStack.EMPTY;
/*    */         }
/* 47 */       } else if (!insertItem(itemStack2, 0, this.inventory.size(), false)) {
/* 48 */         return ItemStack.EMPTY;
/*    */       } 
/*    */       
/* 51 */       if (itemStack2.isEmpty()) {
/* 52 */         slot2.setStack(ItemStack.EMPTY);
/*    */       } else {
/* 54 */         slot2.markDirty();
/*    */       } 
/*    */     } 
/*    */     
/* 58 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClosed(PlayerEntity player) {
/* 63 */     super.onClosed(player);
/* 64 */     this.inventory.onClose(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\HopperScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */