/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ 
/*     */ public class GenericContainerScreenHandler extends ScreenHandler {
/*     */   private final Inventory inventory;
/*     */   private final int rows;
/*     */   
/*     */   private GenericContainerScreenHandler(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, int rows) {
/*  15 */     this(type, syncId, playerInventory, (Inventory)new SimpleInventory(9 * rows), rows);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x1(int syncId, PlayerInventory playerInventory) {
/*  19 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X1, syncId, playerInventory, 1);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x2(int syncId, PlayerInventory playerInventory) {
/*  23 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X2, syncId, playerInventory, 2);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x3(int syncId, PlayerInventory playerInventory) {
/*  27 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X3, syncId, playerInventory, 3);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x4(int syncId, PlayerInventory playerInventory) {
/*  31 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X4, syncId, playerInventory, 4);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x5(int syncId, PlayerInventory playerInventory) {
/*  35 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X5, syncId, playerInventory, 5);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x6(int syncId, PlayerInventory playerInventory) {
/*  39 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X6, syncId, playerInventory, 6);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x3(int syncId, PlayerInventory playerInventory, Inventory inventory) {
/*  43 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X3, syncId, playerInventory, inventory, 3);
/*     */   }
/*     */   
/*     */   public static GenericContainerScreenHandler createGeneric9x6(int syncId, PlayerInventory playerInventory, Inventory inventory) {
/*  47 */     return new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X6, syncId, playerInventory, inventory, 6);
/*     */   }
/*     */   
/*     */   public GenericContainerScreenHandler(ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, Inventory inventory, int rows) {
/*  51 */     super(type, syncId);
/*  52 */     checkSize(inventory, rows * 9);
/*  53 */     this.inventory = inventory;
/*  54 */     this.rows = rows;
/*  55 */     inventory.onOpen(playerInventory.player);
/*  56 */     int i = 18;
/*  57 */     addInventorySlots(inventory, 8, 18);
/*  58 */     int j = 18 + this.rows * 18 + 13;
/*  59 */     addPlayerSlots((Inventory)playerInventory, 8, j);
/*     */   }
/*     */   
/*     */   private void addInventorySlots(Inventory inventory, int left, int top) {
/*  63 */     for (int i = 0; i < this.rows; i++) {
/*  64 */       for (int j = 0; j < 9; j++) {
/*  65 */         addSlot(new Slot(inventory, j + i * 9, left + j * 18, top + i * 18));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  72 */     return this.inventory.canPlayerUse(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  77 */     ItemStack itemStack = ItemStack.EMPTY;
/*  78 */     Slot slot2 = (Slot)this.slots.get(slot);
/*  79 */     if (slot2 != null && slot2.hasStack()) {
/*  80 */       ItemStack itemStack2 = slot2.getStack();
/*  81 */       itemStack = itemStack2.copy();
/*  82 */       if (slot < this.rows * 9) {
/*  83 */         if (!insertItem(itemStack2, this.rows * 9, this.slots.size(), true)) {
/*  84 */           return ItemStack.EMPTY;
/*     */         }
/*  86 */       } else if (!insertItem(itemStack2, 0, this.rows * 9, false)) {
/*  87 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/*  90 */       if (itemStack2.isEmpty()) {
/*  91 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/*  93 */         slot2.markDirty();
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 102 */     super.onClosed(player);
/* 103 */     this.inventory.onClose(player);
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/* 107 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public int getRows() {
/* 111 */     return this.rows;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\GenericContainerScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */