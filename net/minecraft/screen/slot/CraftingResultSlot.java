/*     */ package net.minecraft.screen.slot;
/*     */ 
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.RecipeInputInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.RecipeUnlocker;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class CraftingResultSlot extends Slot {
/*     */   private final RecipeInputInventory input;
/*     */   
/*     */   public CraftingResultSlot(PlayerEntity player, RecipeInputInventory input, Inventory inventory, int index, int x, int y) {
/*  21 */     super(inventory, index, x, y);
/*  22 */     this.player = player;
/*  23 */     this.input = input;
/*     */   }
/*     */   private final PlayerEntity player; private int amount;
/*     */   
/*     */   public boolean canInsert(ItemStack stack) {
/*  28 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack takeStack(int amount) {
/*  33 */     if (hasStack()) {
/*  34 */       this.amount += Math.min(amount, getStack().getCount());
/*     */     }
/*     */     
/*  37 */     return super.takeStack(amount);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCrafted(ItemStack stack, int amount) {
/*  42 */     this.amount += amount;
/*  43 */     onCrafted(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onTake(int amount) {
/*  48 */     this.amount += amount;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCrafted(ItemStack stack) {
/*  53 */     if (this.amount > 0) {
/*  54 */       stack.onCraftByPlayer(this.player, this.amount);
/*     */     }
/*     */     
/*  57 */     Inventory inventory = this.inventory; if (inventory instanceof RecipeUnlocker) { RecipeUnlocker recipeUnlocker = (RecipeUnlocker)inventory;
/*  58 */       recipeUnlocker.unlockLastRecipe(this.player, this.input.getHeldStacks()); }
/*     */ 
/*     */     
/*  61 */     this.amount = 0;
/*     */   }
/*     */   
/*     */   private static DefaultedList<ItemStack> copyInput(CraftingRecipeInput input) {
/*  65 */     DefaultedList<ItemStack> defaultedList = DefaultedList.ofSize(input.size(), ItemStack.EMPTY);
/*     */     
/*  67 */     for (int i = 0; i < defaultedList.size(); i++) {
/*  68 */       defaultedList.set(i, input.getStackInSlot(i));
/*     */     }
/*     */     
/*  71 */     return defaultedList;
/*     */   }
/*     */   
/*     */   private DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input, World world) {
/*  75 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  76 */       return serverWorld.getRecipeManager().getFirstMatch(RecipeType.CRAFTING, (RecipeInput)input, (World)serverWorld)
/*     */         
/*  78 */         .map(recipe -> ((CraftingRecipe)recipe.value()).getRecipeRemainders(craftingRecipeInput))
/*  79 */         .orElseGet(() -> copyInput(craftingRecipeInput)); }
/*  80 */      return CraftingRecipe.collectRecipeRemainders(input);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  85 */     onCrafted(stack);
/*  86 */     CraftingRecipeInput.Positioned positioned = this.input.createPositionedRecipeInput();
/*  87 */     CraftingRecipeInput craftingRecipeInput = positioned.input();
/*  88 */     int i = positioned.left();
/*  89 */     int j = positioned.top();
/*  90 */     DefaultedList<ItemStack> defaultedList = getRecipeRemainders(craftingRecipeInput, player.getWorld());
/*     */     
/*  92 */     for (int k = 0; k < craftingRecipeInput.getHeight(); k++) {
/*  93 */       for (int l = 0; l < craftingRecipeInput.getWidth(); l++) {
/*  94 */         int m = l + i + (k + j) * this.input.getWidth();
/*  95 */         ItemStack itemStack = this.input.getStack(m);
/*  96 */         ItemStack itemStack2 = (ItemStack)defaultedList.get(l + k * craftingRecipeInput.getWidth());
/*  97 */         if (!itemStack.isEmpty()) {
/*  98 */           this.input.removeStack(m, 1);
/*  99 */           itemStack = this.input.getStack(m);
/*     */         } 
/*     */         
/* 102 */         if (!itemStack2.isEmpty()) {
/* 103 */           if (itemStack.isEmpty()) {
/* 104 */             this.input.setStack(m, itemStack2);
/* 105 */           } else if (ItemStack.areItemsAndComponentsEqual(itemStack, itemStack2)) {
/* 106 */             itemStack2.increment(itemStack.getCount());
/* 107 */             this.input.setStack(m, itemStack2);
/* 108 */           } else if (!this.player.getInventory().insertStack(itemStack2)) {
/* 109 */             this.player.dropItem(itemStack2, false);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean disablesDynamicDisplay() {
/* 118 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\CraftingResultSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */