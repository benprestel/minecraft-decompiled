/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.CraftingResultInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.StonecuttingRecipe;
/*     */ import net.minecraft.recipe.display.CuttingRecipeDisplay;
/*     */ import net.minecraft.recipe.input.SingleStackRecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StonecutterScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   public static final int INPUT_ID = 0;
/*     */   public static final int OUTPUT_ID = 1;
/*     */   private static final int INVENTORY_START = 2;
/*     */   private static final int INVENTORY_END = 29;
/*     */   private static final int OUTPUT_START = 29;
/*     */   private static final int OUTPUT_END = 38;
/*     */   private final ScreenHandlerContext context;
/*     */   final Property selectedRecipe;
/*     */   private final World world;
/*     */   private CuttingRecipeDisplay.Grouping<StonecuttingRecipe> availableRecipes;
/*     */   private ItemStack inputStack;
/*     */   long lastTakeTime;
/*     */   final Slot inputSlot;
/*     */   final Slot outputSlot;
/*     */   Runnable contentsChangedListener;
/*     */   public final Inventory input;
/*     */   final CraftingResultInventory output;
/*     */   
/*     */   public StonecutterScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  49 */     this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public StonecutterScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
/*  53 */     super(ScreenHandlerType.STONECUTTER, syncId); this.selectedRecipe = Property.create(); this.availableRecipes = CuttingRecipeDisplay.Grouping.empty(); this.inputStack = ItemStack.EMPTY; this.contentsChangedListener = (() -> {  }); this.input = (Inventory)new SimpleInventory(this, 1) { public void markDirty() { super.markDirty(); this.field_17637.onContentChanged((Inventory)this); this.field_17637.contentsChangedListener.run(); } }; this.output = new CraftingResultInventory();
/*  54 */     this.context = context;
/*  55 */     this.world = playerInventory.player.getWorld();
/*  56 */     this.inputSlot = addSlot(new Slot(this.input, 0, 20, 33));
/*  57 */     this.outputSlot = addSlot(new Slot(this, (Inventory)this.output, 1, 143, 33, context)
/*     */         {
/*     */           public boolean canInsert(ItemStack stack) {
/*  60 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  65 */             stack.onCraftByPlayer(player, stack.getCount());
/*  66 */             this.field_17639.output.unlockLastRecipe(player, getInputStacks());
/*  67 */             ItemStack itemStack = this.field_17639.inputSlot.takeStack(1);
/*  68 */             if (!itemStack.isEmpty()) {
/*  69 */               this.field_17639.populateResult(this.field_17639.selectedRecipe.get());
/*     */             }
/*     */             
/*  72 */             this.field_17638.run((world, pos) -> {
/*     */                   long l = world.getTime();
/*     */                   if (this.field_17639.lastTakeTime != l) {
/*     */                     world.playSound(null, pos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */                     this.field_17639.lastTakeTime = l;
/*     */                   } 
/*     */                 });
/*  79 */             super.onTakeItem(player, stack);
/*     */           }
/*     */           
/*     */           private List<ItemStack> getInputStacks() {
/*  83 */             return List.of(this.field_17639.inputSlot.getStack());
/*     */           }
/*     */         });
/*  86 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*  87 */     addProperty(this.selectedRecipe);
/*     */   }
/*     */   
/*     */   public int getSelectedRecipe() {
/*  91 */     return this.selectedRecipe.get();
/*     */   }
/*     */   
/*     */   public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getAvailableRecipes() {
/*  95 */     return this.availableRecipes;
/*     */   }
/*     */   
/*     */   public int getAvailableRecipeCount() {
/*  99 */     return this.availableRecipes.size();
/*     */   }
/*     */   
/*     */   public boolean canCraft() {
/* 103 */     return (this.inputSlot.hasStack() && !this.availableRecipes.isEmpty());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/* 108 */     return canUse(this.context, player, Blocks.STONECUTTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onButtonClick(PlayerEntity player, int id) {
/* 113 */     if (this.selectedRecipe.get() == id) {
/* 114 */       return false;
/*     */     }
/* 116 */     if (isInBounds(id)) {
/* 117 */       this.selectedRecipe.set(id);
/* 118 */       populateResult(id);
/*     */     } 
/*     */     
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isInBounds(int id) {
/* 126 */     return (id >= 0 && id < this.availableRecipes.size());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/* 131 */     ItemStack itemStack = this.inputSlot.getStack();
/* 132 */     if (!itemStack.isOf(this.inputStack.getItem())) {
/* 133 */       this.inputStack = itemStack.copy();
/* 134 */       updateInput(itemStack);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateInput(ItemStack stack) {
/* 139 */     this.selectedRecipe.set(-1);
/* 140 */     this.outputSlot.setStackNoCallbacks(ItemStack.EMPTY);
/* 141 */     if (!stack.isEmpty()) {
/* 142 */       this.availableRecipes = this.world.getRecipeManager().getStonecutterRecipes().filter(stack);
/*     */     } else {
/* 144 */       this.availableRecipes = CuttingRecipeDisplay.Grouping.empty();
/*     */     } 
/*     */   }
/*     */   
/*     */   void populateResult(int selectedId) {
/*     */     Optional<RecipeEntry<StonecuttingRecipe>> optional;
/* 150 */     if (!this.availableRecipes.isEmpty() && isInBounds(selectedId)) {
/* 151 */       CuttingRecipeDisplay.GroupEntry<StonecuttingRecipe> groupEntry = this.availableRecipes.entries().get(selectedId);
/*     */ 
/*     */       
/* 154 */       optional = groupEntry.recipe().recipe();
/*     */     } else {
/* 156 */       optional = Optional.empty();
/*     */     } 
/*     */     
/* 159 */     optional.ifPresentOrElse(recipe -> {
/*     */           this.output.setLastRecipe(recipe);
/*     */ 
/*     */           
/*     */           this.outputSlot.setStackNoCallbacks(((StonecuttingRecipe)recipe.value()).craft(new SingleStackRecipeInput(this.input.getStack(0)), (RegistryWrapper.WrapperLookup)this.world.getRegistryManager()));
/*     */         }() -> {
/*     */           this.outputSlot.setStackNoCallbacks(ItemStack.EMPTY);
/*     */           
/*     */           this.output.setLastRecipe(null);
/*     */         });
/*     */     
/* 170 */     sendContentUpdates();
/*     */   }
/*     */ 
/*     */   
/*     */   public ScreenHandlerType<?> getType() {
/* 175 */     return ScreenHandlerType.STONECUTTER;
/*     */   }
/*     */   
/*     */   public void setContentsChangedListener(Runnable contentsChangedListener) {
/* 179 */     this.contentsChangedListener = contentsChangedListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 184 */     return (slot.inventory != this.output && super.canInsertIntoSlot(stack, slot));
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 189 */     ItemStack itemStack = ItemStack.EMPTY;
/* 190 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 191 */     if (slot2 != null && slot2.hasStack()) {
/* 192 */       ItemStack itemStack2 = slot2.getStack();
/* 193 */       Item item = itemStack2.getItem();
/* 194 */       itemStack = itemStack2.copy();
/* 195 */       if (slot == 1) {
/* 196 */         item.onCraftByPlayer(itemStack2, player);
/* 197 */         if (!insertItem(itemStack2, 2, 38, true)) {
/* 198 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 201 */         slot2.onQuickTransfer(itemStack2, itemStack);
/* 202 */       } else if (slot == 0) {
/* 203 */         if (!insertItem(itemStack2, 2, 38, false)) {
/* 204 */           return ItemStack.EMPTY;
/*     */         }
/* 206 */       } else if (this.world.getRecipeManager().getStonecutterRecipes().contains(itemStack2)) {
/* 207 */         if (!insertItem(itemStack2, 0, 1, false)) {
/* 208 */           return ItemStack.EMPTY;
/*     */         }
/* 210 */       } else if (slot >= 2 && slot < 29) {
/* 211 */         if (!insertItem(itemStack2, 29, 38, false)) {
/* 212 */           return ItemStack.EMPTY;
/*     */         }
/* 214 */       } else if (slot >= 29 && slot < 38 && !insertItem(itemStack2, 2, 29, false)) {
/* 215 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/* 218 */       if (itemStack2.isEmpty()) {
/* 219 */         slot2.setStack(ItemStack.EMPTY);
/*     */       }
/*     */       
/* 222 */       slot2.markDirty();
/* 223 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 224 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 227 */       slot2.onTakeItem(player, itemStack2);
/* 228 */       if (slot == 1) {
/* 229 */         player.dropItem(itemStack2, false);
/*     */       }
/*     */       
/* 232 */       sendContentUpdates();
/*     */     } 
/*     */     
/* 235 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 240 */     super.onClosed(player);
/* 241 */     this.output.removeStack(1);
/* 242 */     this.context.run((world, pos) -> dropInventory(playerEntity, this.input));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\StonecutterScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */