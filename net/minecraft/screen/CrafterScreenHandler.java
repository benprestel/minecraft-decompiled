/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.block.CrafterBlock;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.screen.slot.CrafterInputSlot;
/*     */ import net.minecraft.screen.slot.CrafterOutputSlot;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ public class CrafterScreenHandler
/*     */   extends ScreenHandler
/*     */   implements ScreenHandlerListener {
/*     */   protected static final int field_46781 = 9;
/*     */   private static final int field_46782 = 9;
/*     */   private static final int field_46783 = 36;
/*     */   private static final int field_46784 = 36;
/*     */   
/*     */   public CrafterScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  31 */     super(ScreenHandlerType.CRAFTER_3X3, syncId); this.resultInventory = new CraftingResultInventory();
/*  32 */     this.player = playerInventory.player;
/*  33 */     this.propertyDelegate = new ArrayPropertyDelegate(10);
/*  34 */     this.inputInventory = (RecipeInputInventory)new CraftingInventory(this, 3, 3);
/*  35 */     addSlots(playerInventory);
/*     */   }
/*     */   private static final int field_46785 = 45; private final CraftingResultInventory resultInventory; private final PropertyDelegate propertyDelegate; private final PlayerEntity player; private final RecipeInputInventory inputInventory;
/*     */   public CrafterScreenHandler(int syncId, PlayerInventory playerInventory, RecipeInputInventory inputInventory, PropertyDelegate propertyDelegate) {
/*  39 */     super(ScreenHandlerType.CRAFTER_3X3, syncId); this.resultInventory = new CraftingResultInventory();
/*  40 */     this.player = playerInventory.player;
/*  41 */     this.propertyDelegate = propertyDelegate;
/*  42 */     this.inputInventory = inputInventory;
/*  43 */     checkSize((Inventory)inputInventory, 9);
/*  44 */     inputInventory.onOpen(playerInventory.player);
/*  45 */     addSlots(playerInventory);
/*  46 */     addListener(this);
/*     */   }
/*     */   
/*     */   private void addSlots(PlayerInventory playerInventory) {
/*  50 */     for (int i = 0; i < 3; i++) {
/*  51 */       for (int j = 0; j < 3; j++) {
/*  52 */         int k = j + i * 3;
/*  53 */         addSlot((Slot)new CrafterInputSlot((Inventory)this.inputInventory, k, 26 + j * 18, 17 + i * 18, this));
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*  58 */     addSlot((Slot)new CrafterOutputSlot((Inventory)this.resultInventory, 0, 134, 35));
/*  59 */     addProperties(this.propertyDelegate);
/*  60 */     updateResult();
/*     */   }
/*     */   
/*     */   public void setSlotEnabled(int slot, boolean enabled) {
/*  64 */     CrafterInputSlot crafterInputSlot = (CrafterInputSlot)getSlot(slot);
/*  65 */     this.propertyDelegate.set(crafterInputSlot.id, enabled ? 0 : 1);
/*  66 */     sendContentUpdates();
/*     */   }
/*     */   
/*     */   public boolean isSlotDisabled(int slot) {
/*  70 */     return (slot > -1 && slot < 9) ? ((this.propertyDelegate.get(slot) == 1)) : false;
/*     */   }
/*     */   
/*     */   public boolean isTriggered() {
/*  74 */     return (this.propertyDelegate.get(9) == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  79 */     ItemStack itemStack = ItemStack.EMPTY;
/*  80 */     Slot slot2 = (Slot)this.slots.get(slot);
/*  81 */     if (slot2 != null && slot2.hasStack()) {
/*  82 */       ItemStack itemStack2 = slot2.getStack();
/*  83 */       itemStack = itemStack2.copy();
/*  84 */       if (slot < 9) {
/*  85 */         if (!insertItem(itemStack2, 9, 45, true)) {
/*  86 */           return ItemStack.EMPTY;
/*     */         }
/*  88 */       } else if (!insertItem(itemStack2, 0, 9, false)) {
/*  89 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/*  92 */       if (itemStack2.isEmpty()) {
/*  93 */         slot2.setStackNoCallbacks(ItemStack.EMPTY);
/*     */       } else {
/*  95 */         slot2.markDirty();
/*     */       } 
/*     */       
/*  98 */       if (itemStack2.getCount() == itemStack.getCount()) {
/*  99 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 102 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 105 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 110 */     return this.inputInventory.canPlayerUse(player);
/*     */   }
/*     */   
/*     */   private void updateResult() {
/* 114 */     PlayerEntity playerEntity = this.player; if (playerEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)playerEntity;
/* 115 */       ServerWorld serverWorld = serverPlayerEntity.getWorld();
/* 116 */       CraftingRecipeInput craftingRecipeInput = this.inputInventory.createRecipeInput();
/*     */ 
/*     */       
/* 119 */       ItemStack itemStack = CrafterBlock.getCraftingRecipe(serverWorld, craftingRecipeInput).map(recipeEntry -> ((CraftingRecipe)recipeEntry.value()).craft((RecipeInput)craftingRecipeInput, (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager())).orElse(ItemStack.EMPTY);
/* 120 */       this.resultInventory.setStack(0, itemStack); }
/*     */   
/*     */   }
/*     */   
/*     */   public Inventory getInputInventory() {
/* 125 */     return (Inventory)this.inputInventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) {
/* 130 */     updateResult();
/*     */   }
/*     */   
/*     */   public void onPropertyUpdate(ScreenHandler handler, int property, int value) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\CrafterScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */