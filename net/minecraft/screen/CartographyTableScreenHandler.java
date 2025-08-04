/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.MapPostProcessingComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.FilledMapItem;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.map.MapState;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CartographyTableScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   public static final int MAP_SLOT_INDEX = 0;
/*     */   public static final int MATERIAL_SLOT_INDEX = 1;
/*     */   public static final int RESULT_SLOT_INDEX = 2;
/*     */   private static final int INVENTORY_START = 3;
/*     */   private static final int INVENTORY_END = 30;
/*     */   private static final int HOTBAR_START = 30;
/*     */   private static final int HOTBAR_END = 39;
/*     */   private final ScreenHandlerContext context;
/*     */   long lastTakeResultTime;
/*     */   public final Inventory inventory;
/*     */   private final CraftingResultInventory resultInventory;
/*     */   
/*     */   public CartographyTableScreenHandler(int syncId, PlayerInventory inventory) {
/*  45 */     this(syncId, inventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public CartographyTableScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) {
/*  49 */     super(ScreenHandlerType.CARTOGRAPHY_TABLE, syncId); this.inventory = (Inventory)new SimpleInventory(this, 2) { public void markDirty() { this.field_17298.onContentChanged((Inventory)this); super.markDirty(); } }; this.resultInventory = new CraftingResultInventory(this) { public void markDirty() { this.field_19273.onContentChanged((Inventory)this); super.markDirty(); } }
/*  50 */       ; this.context = context;
/*  51 */     addSlot(new Slot(this, this.inventory, 0, 15, 15)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  54 */             return stack.contains(DataComponentTypes.MAP_ID);
/*     */           }
/*     */         });
/*  57 */     addSlot(new Slot(this, this.inventory, 1, 15, 52)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  60 */             return (stack.isOf(Items.PAPER) || stack.isOf(Items.MAP) || stack.isOf(Items.GLASS_PANE));
/*     */           }
/*     */         });
/*  63 */     addSlot(new Slot(this, (Inventory)this.resultInventory, 2, 145, 39, context)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  66 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  71 */             ((Slot)this.field_17303.slots.get(0)).takeStack(1);
/*  72 */             ((Slot)this.field_17303.slots.get(1)).takeStack(1);
/*  73 */             stack.getItem().onCraftByPlayer(stack, player);
/*  74 */             this.field_17301.run((world, pos) -> {
/*     */                   long l = world.getTime();
/*     */                   if (this.field_17303.lastTakeResultTime != l) {
/*     */                     world.playSound(null, pos, SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */                     this.field_17303.lastTakeResultTime = l;
/*     */                   } 
/*     */                 });
/*  81 */             super.onTakeItem(player, stack);
/*     */           }
/*     */         });
/*  84 */     addPlayerSlots((Inventory)inventory, 8, 84);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  89 */     return canUse(this.context, player, Blocks.CARTOGRAPHY_TABLE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  94 */     ItemStack itemStack = this.inventory.getStack(0);
/*  95 */     ItemStack itemStack2 = this.inventory.getStack(1);
/*  96 */     ItemStack itemStack3 = this.resultInventory.getStack(2);
/*  97 */     if (!itemStack3.isEmpty() && (itemStack.isEmpty() || itemStack2.isEmpty())) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       this.resultInventory.removeStack(2);
/*     */     } else if (!itemStack.isEmpty() && !itemStack2.isEmpty()) {
/*     */       updateResult(itemStack, itemStack2, itemStack3);
/*     */     } 
/*     */   } private void updateResult(ItemStack map, ItemStack item, ItemStack oldResult) {
/* 107 */     this.context.run((world, pos) -> {
/*     */           ItemStack itemStack4;
/*     */           MapState mapState = FilledMapItem.getMapState(itemStack, world);
/*     */           if (mapState == null) {
/*     */             return;
/*     */           }
/*     */           if (itemStack2.isOf(Items.PAPER) && !mapState.locked && mapState.scale < 4) {
/*     */             itemStack4 = itemStack.copyWithCount(1);
/*     */             itemStack4.set(DataComponentTypes.MAP_POST_PROCESSING, MapPostProcessingComponent.SCALE);
/*     */             sendContentUpdates();
/*     */           } else if (itemStack2.isOf(Items.GLASS_PANE) && !mapState.locked) {
/*     */             itemStack4 = itemStack.copyWithCount(1);
/*     */             itemStack4.set(DataComponentTypes.MAP_POST_PROCESSING, MapPostProcessingComponent.LOCK);
/*     */             sendContentUpdates();
/*     */           } else if (itemStack2.isOf(Items.MAP)) {
/*     */             itemStack4 = itemStack.copyWithCount(2);
/*     */             sendContentUpdates();
/*     */           } else {
/*     */             this.resultInventory.removeStack(2);
/*     */             sendContentUpdates();
/*     */             return;
/*     */           } 
/*     */           if (!ItemStack.areEqual(itemStack4, itemStack3)) {
/*     */             this.resultInventory.setStack(2, itemStack4);
/*     */             sendContentUpdates();
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 140 */     return (slot.inventory != this.resultInventory && super.canInsertIntoSlot(stack, slot));
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 145 */     ItemStack itemStack = ItemStack.EMPTY;
/* 146 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 147 */     if (slot2 != null && slot2.hasStack()) {
/* 148 */       ItemStack itemStack2 = slot2.getStack();
/* 149 */       itemStack = itemStack2.copy();
/* 150 */       if (slot == 2)
/* 151 */       { itemStack2.getItem().onCraftByPlayer(itemStack2, player);
/* 152 */         if (!insertItem(itemStack2, 3, 39, true)) {
/* 153 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 156 */         slot2.onQuickTransfer(itemStack2, itemStack); }
/* 157 */       else if (slot == 1 || slot == 0)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 173 */         if (!insertItem(itemStack2, 3, 39, false))
/* 174 */           return ItemStack.EMPTY;  } else if (itemStack2.contains(DataComponentTypes.MAP_ID)) { if (!insertItem(itemStack2, 0, 1, false))
/*     */           return ItemStack.EMPTY;  } else if (itemStack2.isOf(Items.PAPER) || itemStack2.isOf(Items.MAP) || itemStack2.isOf(Items.GLASS_PANE)) { if (!insertItem(itemStack2, 1, 2, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 3 && slot < 30) { if (!insertItem(itemStack2, 30, 39, false))
/* 177 */           return ItemStack.EMPTY;  } else if (slot >= 30 && slot < 39 && !insertItem(itemStack2, 3, 30, false)) { return ItemStack.EMPTY; }  if (itemStack2.isEmpty()) {
/* 178 */         slot2.setStack(ItemStack.EMPTY);
/*     */       }
/*     */       
/* 181 */       slot2.markDirty();
/* 182 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 183 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 186 */       slot2.onTakeItem(player, itemStack2);
/* 187 */       sendContentUpdates();
/*     */     } 
/*     */     
/* 190 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 195 */     super.onClosed(player);
/* 196 */     this.resultInventory.removeStack(2);
/* 197 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.inventory));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\CartographyTableScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */