/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.slot.ForgingSlotsManager;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public abstract class ForgingScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   private static final int field_41901 = 9;
/*     */   private static final int field_41902 = 3;
/*     */   private static final int field_54595 = 0;
/*     */   protected final ScreenHandlerContext context;
/*     */   protected final PlayerEntity player;
/*     */   protected final Inventory input;
/*     */   protected final CraftingResultInventory output;
/*     */   private final int resultSlotIndex;
/*     */   
/*     */   protected boolean canTakeOutput(PlayerEntity player, boolean present) {
/*  30 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ForgingScreenHandler(@Nullable ScreenHandlerType<?> type, int syncId, PlayerInventory playerInventory, ScreenHandlerContext context, ForgingSlotsManager forgingSlotsManager) {
/*  40 */     super(type, syncId); this.output = new CraftingResultInventory(this) { public void markDirty() { this.field_54949.onContentChanged((Inventory)this); } }
/*  41 */       ; this.context = context;
/*  42 */     this.player = playerInventory.player;
/*  43 */     this.input = (Inventory)createInputInventory(forgingSlotsManager.getInputSlotCount());
/*  44 */     this.resultSlotIndex = forgingSlotsManager.getResultSlotIndex();
/*  45 */     addInputSlots(forgingSlotsManager);
/*  46 */     addResultSlot(forgingSlotsManager);
/*  47 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*     */   }
/*     */   
/*     */   private void addInputSlots(ForgingSlotsManager forgingSlotsManager) {
/*  51 */     for (ForgingSlotsManager.ForgingSlot forgingSlot : forgingSlotsManager.getInputSlots()) {
/*  52 */       addSlot(new Slot(this, this.input, forgingSlot.slotId(), forgingSlot.x(), forgingSlot.y(), forgingSlot)
/*     */           {
/*     */             public boolean canInsert(ItemStack stack) {
/*  55 */               return this.field_54950.mayPlace().test(stack);
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addResultSlot(ForgingSlotsManager forgingSlotsManager) {
/*  62 */     addSlot(new Slot(this, (Inventory)this.output, forgingSlotsManager.getResultSlot().slotId(), forgingSlotsManager.getResultSlot().x(), forgingSlotsManager.getResultSlot().y())
/*     */         {
/*     */           public boolean canInsert(ItemStack stack)
/*     */           {
/*  66 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean canTakeItems(PlayerEntity playerEntity) {
/*  71 */             return this.field_54951.canTakeOutput(playerEntity, hasStack());
/*     */           }
/*     */ 
/*     */           
/*     */           public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  76 */             this.field_54951.onTakeOutput(player, stack);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private SimpleInventory createInputInventory(int size) {
/*  85 */     return new SimpleInventory(this, size)
/*     */       {
/*     */         public void markDirty() {
/*  88 */           super.markDirty();
/*  89 */           this.field_7778.onContentChanged((Inventory)this);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  96 */     super.onContentChanged(inventory);
/*  97 */     if (inventory == this.input) {
/*  98 */       updateResult();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 104 */     super.onClosed(player);
/* 105 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.input));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 110 */     return ((Boolean)this.context.<Boolean>get((world, pos) -> !canUse(world.getBlockState(pos)) ? Boolean.valueOf(false) : Boolean.valueOf(playerEntity.canInteractWithBlockAt(pos, 4.0D)), Boolean.valueOf(true))).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 115 */     ItemStack itemStack = ItemStack.EMPTY;
/* 116 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 117 */     if (slot2 != null && slot2.hasStack()) {
/* 118 */       ItemStack itemStack2 = slot2.getStack();
/* 119 */       itemStack = itemStack2.copy();
/* 120 */       int i = getPlayerInventoryStartIndex();
/* 121 */       int j = getPlayerHotbarEndIndex();
/* 122 */       if (slot == getResultSlotIndex()) {
/* 123 */         if (!insertItem(itemStack2, i, j, true)) {
/* 124 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 127 */         slot2.onQuickTransfer(itemStack2, itemStack);
/* 128 */       } else if (slot >= 0 && slot < getResultSlotIndex()) {
/* 129 */         if (!insertItem(itemStack2, i, j, false)) {
/* 130 */           return ItemStack.EMPTY;
/*     */         }
/* 132 */       } else if (isValidIngredient(itemStack2) && slot >= getPlayerInventoryStartIndex() && slot < getPlayerHotbarEndIndex()) {
/* 133 */         if (!insertItem(itemStack2, 0, getResultSlotIndex(), false)) {
/* 134 */           return ItemStack.EMPTY;
/*     */         }
/* 136 */       } else if (slot >= getPlayerInventoryStartIndex() && slot < getPlayerInventoryEndIndex()) {
/* 137 */         if (!insertItem(itemStack2, getPlayerHotbarStartIndex(), getPlayerHotbarEndIndex(), false)) {
/* 138 */           return ItemStack.EMPTY;
/*     */         }
/* 140 */       } else if (slot >= getPlayerHotbarStartIndex() && slot < getPlayerHotbarEndIndex()) {
/*     */         
/* 142 */         if (!insertItem(itemStack2, getPlayerInventoryStartIndex(), getPlayerInventoryEndIndex(), false)) {
/* 143 */           return ItemStack.EMPTY;
/*     */         }
/*     */       } 
/* 146 */       if (itemStack2.isEmpty()) {
/* 147 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 149 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 152 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 153 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 156 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 159 */     return itemStack;
/*     */   }
/*     */   
/*     */   protected boolean isValidIngredient(ItemStack stack) {
/* 163 */     return true;
/*     */   }
/*     */   
/*     */   public int getResultSlotIndex() {
/* 167 */     return this.resultSlotIndex;
/*     */   }
/*     */   
/*     */   private int getPlayerInventoryStartIndex() {
/* 171 */     return getResultSlotIndex() + 1;
/*     */   }
/*     */   
/*     */   private int getPlayerInventoryEndIndex() {
/* 175 */     return getPlayerInventoryStartIndex() + 27;
/*     */   }
/*     */   
/*     */   private int getPlayerHotbarStartIndex() {
/* 179 */     return getPlayerInventoryEndIndex();
/*     */   }
/*     */   
/*     */   private int getPlayerHotbarEndIndex() {
/* 183 */     return getPlayerHotbarStartIndex() + 9;
/*     */   }
/*     */   
/*     */   protected abstract void onTakeOutput(PlayerEntity paramPlayerEntity, ItemStack paramItemStack);
/*     */   
/*     */   protected abstract boolean canUse(BlockState paramBlockState);
/*     */   
/*     */   public abstract void updateResult();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ForgingScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */