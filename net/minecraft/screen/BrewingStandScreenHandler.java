/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.recipe.BrewingRecipeRegistry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class BrewingStandScreenHandler extends ScreenHandler {
/*     */   static final Identifier EMPTY_BREWING_FUEL_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/brewing_fuel");
/*     */   static final Identifier EMPTY_POTION_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/potion");
/*     */   private static final int field_30763 = 0;
/*     */   private static final int field_30764 = 2;
/*     */   private static final int INGREDIENT_SLOT_ID = 3;
/*     */   private static final int FUEL_SLOT_ID = 4;
/*     */   private static final int BREWING_STAND_INVENTORY_SIZE = 5;
/*     */   private static final int PROPERTY_COUNT = 2;
/*     */   private static final int INVENTORY_START = 5;
/*     */   private static final int INVENTORY_END = 32;
/*     */   private static final int HOTBAR_START = 32;
/*     */   private static final int HOTBAR_END = 41;
/*     */   private final Inventory inventory;
/*     */   private final PropertyDelegate propertyDelegate;
/*     */   private final Slot ingredientSlot;
/*     */   
/*     */   public BrewingStandScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  39 */     this(syncId, playerInventory, (Inventory)new SimpleInventory(5), new ArrayPropertyDelegate(2));
/*     */   }
/*     */   
/*     */   public BrewingStandScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
/*  43 */     super(ScreenHandlerType.BREWING_STAND, syncId);
/*  44 */     checkSize(inventory, 5);
/*  45 */     checkDataCount(propertyDelegate, 2);
/*  46 */     this.inventory = inventory;
/*  47 */     this.propertyDelegate = propertyDelegate;
/*  48 */     BrewingRecipeRegistry brewingRecipeRegistry = playerInventory.player.getWorld().getBrewingRecipeRegistry();
/*  49 */     addSlot(new PotionSlot(inventory, 0, 56, 51));
/*  50 */     addSlot(new PotionSlot(inventory, 1, 79, 58));
/*  51 */     addSlot(new PotionSlot(inventory, 2, 102, 51));
/*  52 */     this.ingredientSlot = addSlot(new IngredientSlot(brewingRecipeRegistry, inventory, 3, 79, 17));
/*  53 */     addSlot(new FuelSlot(inventory, 4, 17, 17));
/*  54 */     addProperties(propertyDelegate);
/*  55 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  60 */     return this.inventory.canPlayerUse(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  65 */     ItemStack itemStack = ItemStack.EMPTY;
/*  66 */     Slot slot2 = (Slot)this.slots.get(slot);
/*  67 */     if (slot2 != null && slot2.hasStack()) {
/*  68 */       ItemStack itemStack2 = slot2.getStack();
/*  69 */       itemStack = itemStack2.copy();
/*  70 */       if ((slot >= 0 && slot <= 2) || slot == 3 || slot == 4)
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  95 */         if (!insertItem(itemStack2, 5, 41, true)) {
/*  96 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/*  99 */         slot2.onQuickTransfer(itemStack2, itemStack); } else if (FuelSlot.matches(itemStack)) { if (insertItem(itemStack2, 4, 5, false) || (this.ingredientSlot.canInsert(itemStack2) && !insertItem(itemStack2, 3, 4, false))) return ItemStack.EMPTY;  } else if (this.ingredientSlot.canInsert(itemStack2)) { if (!insertItem(itemStack2, 3, 4, false)) return ItemStack.EMPTY;  } else if (PotionSlot.matches(itemStack)) { if (!insertItem(itemStack2, 0, 3, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 5 && slot < 32) { if (!insertItem(itemStack2, 32, 41, false))
/*     */           return ItemStack.EMPTY;  } else if (slot >= 32 && slot < 41) { if (!insertItem(itemStack2, 5, 32, false))
/* 102 */           return ItemStack.EMPTY;  } else if (!insertItem(itemStack2, 5, 41, false)) { return ItemStack.EMPTY; }  if (itemStack2.isEmpty()) {
/* 103 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 105 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 108 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 109 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 112 */       slot2.onTakeItem(player, itemStack);
/*     */     } 
/*     */     
/* 115 */     return itemStack;
/*     */   }
/*     */   
/*     */   public int getFuel() {
/* 119 */     return this.propertyDelegate.get(1);
/*     */   }
/*     */   
/*     */   public int getBrewTime() {
/* 123 */     return this.propertyDelegate.get(0);
/*     */   }
/*     */   
/*     */   private static class FuelSlot extends Slot {
/*     */     public FuelSlot(Inventory inventory, int i, int j, int k) {
/* 128 */       super(inventory, i, j, k);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canInsert(ItemStack stack) {
/* 133 */       return matches(stack);
/*     */     }
/*     */     
/*     */     public static boolean matches(ItemStack stack) {
/* 137 */       return stack.isIn(ItemTags.BREWING_FUEL);
/*     */     }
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
/*     */     public Identifier getBackgroundSprite()
/*     */     {
/* 191 */       return BrewingStandScreenHandler.EMPTY_BREWING_FUEL_SLOT_TEXTURE; } } private static class IngredientSlot extends Slot { private final BrewingRecipeRegistry brewingRecipeRegistry; public IngredientSlot(BrewingRecipeRegistry brewingRecipeRegistry, Inventory inventory, int index, int x, int y) { super(inventory, index, x, y); this.brewingRecipeRegistry = brewingRecipeRegistry; } public boolean canInsert(ItemStack stack) { return this.brewingRecipeRegistry.isValidIngredient(stack); } } private static class PotionSlot extends Slot { public Identifier getBackgroundSprite() { return BrewingStandScreenHandler.EMPTY_POTION_SLOT_TEXTURE; }
/*     */ 
/*     */     
/*     */     public PotionSlot(Inventory inventory, int i, int j, int k) {
/*     */       super(inventory, i, j, k);
/*     */     }
/*     */     
/*     */     public boolean canInsert(ItemStack stack) {
/*     */       return matches(stack);
/*     */     }
/*     */     
/*     */     public int getMaxItemCount() {
/*     */       return 1;
/*     */     }
/*     */     
/*     */     public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*     */       Optional<RegistryEntry<Potion>> optional = ((PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).potion();
/*     */       if (optional.isPresent() && player instanceof ServerPlayerEntity) {
/*     */         ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/*     */         Criteria.BREWED_POTION.trigger(serverPlayerEntity, optional.get());
/*     */       } 
/*     */       super.onTakeItem(player, stack);
/*     */     }
/*     */     
/*     */     public static boolean matches(ItemStack stack) {
/*     */       return (stack.isOf(Items.POTION) || stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION) || stack.isOf(Items.GLASS_BOTTLE));
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\BrewingStandScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */