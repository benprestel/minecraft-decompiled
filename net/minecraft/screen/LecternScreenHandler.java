/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ 
/*    */ public class LecternScreenHandler extends ScreenHandler {
/*    */   private static final int field_30824 = 1;
/*    */   private static final int field_30825 = 1;
/*    */   public static final int PREVIOUS_PAGE_BUTTON_ID = 1;
/*    */   public static final int NEXT_PAGE_BUTTON_ID = 2;
/*    */   public static final int TAKE_BOOK_BUTTON_ID = 3;
/*    */   public static final int BASE_JUMP_TO_PAGE_BUTTON_ID = 100;
/*    */   private final Inventory inventory;
/*    */   private final PropertyDelegate propertyDelegate;
/*    */   
/*    */   public LecternScreenHandler(int syncId) {
/* 20 */     this(syncId, (Inventory)new SimpleInventory(1), new ArrayPropertyDelegate(1));
/*    */   }
/*    */   
/*    */   public LecternScreenHandler(int syncId, Inventory inventory, PropertyDelegate propertyDelegate) {
/* 24 */     super(ScreenHandlerType.LECTERN, syncId);
/* 25 */     checkSize(inventory, 1);
/* 26 */     checkDataCount(propertyDelegate, 1);
/* 27 */     this.inventory = inventory;
/* 28 */     this.propertyDelegate = propertyDelegate;
/* 29 */     addSlot(new Slot(this, inventory, 0, 0, 0)
/*    */         {
/*    */           public void markDirty() {
/* 32 */             super.markDirty();
/* 33 */             this.field_17315.onContentChanged(this.inventory);
/*    */           }
/*    */         });
/* 36 */     addProperties(propertyDelegate);
/*    */   }
/*    */   public boolean onButtonClick(PlayerEntity player, int id) {
/*    */     int i;
/*    */     ItemStack itemStack;
/* 41 */     if (id >= 100) {
/* 42 */       int j = id - 100;
/* 43 */       setProperty(0, j);
/* 44 */       return true;
/*    */     } 
/* 46 */     switch (id) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       case 2:
/* 53 */         i = this.propertyDelegate.get(0);
/* 54 */         setProperty(0, i + 1);
/* 55 */         return true;
/*    */       case 1: i = this.propertyDelegate.get(0); setProperty(0, i - 1); return true;
/*    */       case 3:
/* 58 */         if (!player.canModifyBlocks()) {
/* 59 */           return false;
/*    */         }
/*    */         
/* 62 */         itemStack = this.inventory.removeStack(0);
/* 63 */         this.inventory.markDirty();
/* 64 */         if (!player.getInventory().insertStack(itemStack)) {
/* 65 */           player.dropItem(itemStack, false);
/*    */         }
/*    */         
/* 68 */         return true;
/*    */     } 
/* 70 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 77 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setProperty(int id, int value) {
/* 82 */     super.setProperty(id, value);
/* 83 */     sendContentUpdates();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canUse(PlayerEntity player) {
/* 88 */     return this.inventory.canPlayerUse(player);
/*    */   }
/*    */   
/*    */   public ItemStack getBookItem() {
/* 92 */     return this.inventory.getStack(0);
/*    */   }
/*    */   
/*    */   public int getPage() {
/* 96 */     return this.propertyDelegate.get(0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\LecternScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */