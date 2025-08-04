/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.book.RecipeBookType;
/*     */ import net.minecraft.screen.slot.ArmorSlot;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerScreenHandler
/*     */   extends AbstractCraftingScreenHandler
/*     */ {
/*     */   public static final int field_30802 = 0;
/*     */   public static final int CRAFTING_RESULT_ID = 0;
/*     */   private static final int field_52570 = 2;
/*     */   private static final int field_52571 = 2;
/*     */   public static final int CRAFTING_INPUT_START = 1;
/*     */   public static final int CRAFTING_INPUT_COUNT = 4;
/*     */   public static final int CRAFTING_INPUT_END = 5;
/*     */   public static final int EQUIPMENT_START = 5;
/*     */   public static final int EQUIPMENT_COUNT = 4;
/*     */   public static final int EQUIPMENT_END = 9;
/*     */   public static final int INVENTORY_START = 9;
/*     */   public static final int INVENTORY_END = 36;
/*     */   public static final int HOTBAR_START = 36;
/*     */   public static final int HOTBAR_END = 45;
/*     */   public static final int OFFHAND_ID = 45;
/*     */   public static final Identifier EMPTY_HELMET_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/helmet");
/*     */   public static final Identifier EMPTY_CHESTPLATE_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/chestplate");
/*     */   public static final Identifier EMPTY_LEGGINGS_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/leggings");
/*     */   public static final Identifier EMPTY_BOOTS_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/boots");
/*     */   public static final Identifier EMPTY_OFF_HAND_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/shield");
/*     */   private static final Map<EquipmentSlot, Identifier> EMPTY_ARMOR_SLOT_TEXTURES = Map.of(EquipmentSlot.FEET, EMPTY_BOOTS_SLOT_TEXTURE, EquipmentSlot.LEGS, EMPTY_LEGGINGS_SLOT_TEXTURE, EquipmentSlot.CHEST, EMPTY_CHESTPLATE_SLOT_TEXTURE, EquipmentSlot.HEAD, EMPTY_HELMET_SLOT_TEXTURE);
/*     */   private static final EquipmentSlot[] EQUIPMENT_SLOT_ORDER = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };
/*     */   public final boolean onServer;
/*     */   private final PlayerEntity owner;
/*     */   
/*     */   public PlayerScreenHandler(PlayerInventory inventory, boolean onServer, PlayerEntity owner) {
/*  55 */     super((ScreenHandlerType<?>)null, 0, 2, 2);
/*  56 */     this.onServer = onServer;
/*  57 */     this.owner = owner;
/*  58 */     addResultSlot(owner, 154, 28);
/*  59 */     addInputSlots(98, 18);
/*     */     
/*  61 */     for (int i = 0; i < 4; i++) {
/*  62 */       EquipmentSlot equipmentSlot = EQUIPMENT_SLOT_ORDER[i];
/*  63 */       Identifier identifier = EMPTY_ARMOR_SLOT_TEXTURES.get(equipmentSlot);
/*  64 */       addSlot((Slot)new ArmorSlot((Inventory)inventory, (LivingEntity)owner, equipmentSlot, 39 - i, 8, 8 + i * 18, identifier));
/*     */     } 
/*     */     
/*  67 */     addPlayerSlots((Inventory)inventory, 8, 84);
/*  68 */     addSlot(new Slot(this, (Inventory)inventory, 40, 77, 62, owner)
/*     */         {
/*     */           public void setStack(ItemStack stack, ItemStack previousStack) {
/*  71 */             this.field_39410.onEquipStack(EquipmentSlot.OFFHAND, previousStack, stack);
/*  72 */             super.setStack(stack, previousStack);
/*     */           }
/*     */ 
/*     */           
/*     */           public Identifier getBackgroundSprite() {
/*  77 */             return PlayerScreenHandler.EMPTY_OFF_HAND_SLOT_TEXTURE;
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static boolean isInHotbar(int slot) {
/*  83 */     return ((slot >= 36 && slot < 45) || slot == 45);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  88 */     World world = this.owner.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  89 */       CraftingScreenHandler.updateResult(this, serverWorld, this.owner, this.craftingInventory, this.craftingResultInventory, null); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/*  95 */     super.onClosed(player);
/*  96 */     this.craftingResultInventory.clear();
/*  97 */     if ((player.getWorld()).isClient)
/*  98 */       return;  dropInventory(player, (Inventory)this.craftingInventory);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 104 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 109 */     ItemStack itemStack = ItemStack.EMPTY;
/* 110 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 111 */     if (slot2.hasStack()) {
/* 112 */       ItemStack itemStack2 = slot2.getStack();
/* 113 */       itemStack = itemStack2.copy();
/* 114 */       EquipmentSlot equipmentSlot = player.getPreferredEquipmentSlot(itemStack);
/* 115 */       if (slot == 0) {
/* 116 */         if (!insertItem(itemStack2, 9, 45, true)) {
/* 117 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 120 */         slot2.onQuickTransfer(itemStack2, itemStack);
/* 121 */       } else if (slot >= 1 && slot < 5) {
/* 122 */         if (!insertItem(itemStack2, 9, 45, false)) {
/* 123 */           return ItemStack.EMPTY;
/*     */         }
/* 125 */       } else if (slot >= 5 && slot < 9) {
/* 126 */         if (!insertItem(itemStack2, 9, 45, false)) {
/* 127 */           return ItemStack.EMPTY;
/*     */         }
/* 129 */       } else if (equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !((Slot)this.slots.get(8 - equipmentSlot.getEntitySlotId())).hasStack()) {
/* 130 */         int i = 8 - equipmentSlot.getEntitySlotId();
/* 131 */         if (!insertItem(itemStack2, i, i + 1, false)) {
/* 132 */           return ItemStack.EMPTY;
/*     */         }
/* 134 */       } else if (equipmentSlot == EquipmentSlot.OFFHAND && !((Slot)this.slots.get(45)).hasStack()) {
/* 135 */         if (!insertItem(itemStack2, 45, 46, false)) {
/* 136 */           return ItemStack.EMPTY;
/*     */         }
/* 138 */       } else if (slot >= 9 && slot < 36) {
/* 139 */         if (!insertItem(itemStack2, 36, 45, false)) {
/* 140 */           return ItemStack.EMPTY;
/*     */         }
/* 142 */       } else if (slot >= 36 && slot < 45) {
/* 143 */         if (!insertItem(itemStack2, 9, 36, false)) {
/* 144 */           return ItemStack.EMPTY;
/*     */         }
/* 146 */       } else if (!insertItem(itemStack2, 9, 45, false)) {
/* 147 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/* 150 */       if (itemStack2.isEmpty()) {
/* 151 */         slot2.setStack(ItemStack.EMPTY, itemStack);
/*     */       } else {
/* 153 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 156 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 157 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 160 */       slot2.onTakeItem(player, itemStack2);
/* 161 */       if (slot == 0) {
/* 162 */         player.dropItem(itemStack2, false);
/*     */       }
/*     */     } 
/*     */     
/* 166 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 171 */     return (slot.inventory != this.craftingResultInventory && super.canInsertIntoSlot(stack, slot));
/*     */   }
/*     */ 
/*     */   
/*     */   public Slot getOutputSlot() {
/* 176 */     return (Slot)this.slots.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Slot> getInputSlots() {
/* 181 */     return this.slots.subList(1, 5);
/*     */   }
/*     */   
/*     */   public RecipeInputInventory getCraftingInput() {
/* 185 */     return this.craftingInventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeBookType getCategory() {
/* 190 */     return RecipeBookType.CRAFTING;
/*     */   }
/*     */ 
/*     */   
/*     */   protected PlayerEntity getPlayer() {
/* 195 */     return this.owner;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\PlayerScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */