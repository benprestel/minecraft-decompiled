/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.AbstractRecipeScreenHandler;
/*     */ import net.minecraft.screen.slot.Slot;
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
/*     */ public class InputSlotFiller<R extends Recipe<?>>
/*     */ {
/*     */   private static final int field_51523 = -1;
/*     */   private final PlayerInventory inventory;
/*     */   private final Handler<R> handler;
/*     */   private final boolean craftAll;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final List<Slot> inputSlots;
/*     */   private final List<Slot> slotsToReturn;
/*     */   
/*     */   public static <I extends net.minecraft.recipe.input.RecipeInput, R extends Recipe<I>> AbstractRecipeScreenHandler.PostFillAction fill(Handler<R> handler, int width, int height, List<Slot> inputSlots, List<Slot> slotsToReturn, PlayerInventory inventory, RecipeEntry<R> recipe, boolean craftAll, boolean creative) {
/*  35 */     InputSlotFiller<R> inputSlotFiller = (InputSlotFiller)new InputSlotFiller<>(handler, inventory, craftAll, width, height, inputSlots, slotsToReturn);
/*  36 */     if (!creative && !inputSlotFiller.canReturnInputs()) {
/*  37 */       return AbstractRecipeScreenHandler.PostFillAction.NOTHING;
/*     */     }
/*  39 */     RecipeFinder recipeFinder = new RecipeFinder();
/*  40 */     inventory.populateRecipeFinder(recipeFinder);
/*  41 */     handler.populateRecipeFinder(recipeFinder);
/*  42 */     return inputSlotFiller.tryFill(recipe, recipeFinder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private InputSlotFiller(Handler<R> handler, PlayerInventory inventory, boolean craftAll, int width, int height, List<Slot> inputSlots, List<Slot> slotsToReturn) {
/*  49 */     this.handler = handler;
/*  50 */     this.inventory = inventory;
/*  51 */     this.craftAll = craftAll;
/*  52 */     this.width = width;
/*  53 */     this.height = height;
/*  54 */     this.inputSlots = inputSlots;
/*  55 */     this.slotsToReturn = slotsToReturn;
/*     */   }
/*     */   
/*     */   private AbstractRecipeScreenHandler.PostFillAction tryFill(RecipeEntry<R> recipe, RecipeFinder finder) {
/*  59 */     if (finder.isCraftable((Recipe<?>)recipe.value(), (RecipeMatcher.ItemCallback<RegistryEntry<Item>>)null)) {
/*  60 */       fill(recipe, finder);
/*  61 */       this.inventory.markDirty();
/*  62 */       return AbstractRecipeScreenHandler.PostFillAction.NOTHING;
/*     */     } 
/*  64 */     returnInputs();
/*  65 */     this.inventory.markDirty();
/*  66 */     return AbstractRecipeScreenHandler.PostFillAction.PLACE_GHOST_RECIPE;
/*     */   }
/*     */ 
/*     */   
/*     */   private void returnInputs() {
/*  71 */     for (Slot slot : this.slotsToReturn) {
/*  72 */       ItemStack itemStack = slot.getStack().copy();
/*  73 */       this.inventory.offer(itemStack, false);
/*  74 */       slot.setStackNoCallbacks(itemStack);
/*     */     } 
/*     */     
/*  77 */     this.handler.clear();
/*     */   }
/*     */   
/*     */   private void fill(RecipeEntry<R> recipe, RecipeFinder finder) {
/*  81 */     boolean bl = this.handler.matches(recipe);
/*  82 */     int i = finder.countCrafts((Recipe<?>)recipe.value(), null);
/*  83 */     if (bl) {
/*  84 */       for (Slot slot : this.inputSlots) {
/*  85 */         ItemStack itemStack = slot.getStack();
/*  86 */         if (!itemStack.isEmpty() && Math.min(i, itemStack.getMaxCount()) < itemStack.getCount() + 1) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  92 */     int j = calculateCraftAmount(i, bl);
/*  93 */     List<RegistryEntry<Item>> list = new ArrayList<>();
/*  94 */     Objects.requireNonNull(list); if (!finder.isCraftable((Recipe<?>)recipe.value(), j, list::add))
/*  95 */       return;  int k = clampToMaxCount(j, list);
/*     */     
/*  97 */     list.clear();
/*  98 */     Objects.requireNonNull(list); if (k != j && !finder.isCraftable((Recipe<?>)recipe.value(), k, list::add)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 103 */     returnInputs();
/*     */     
/* 105 */     RecipeGridAligner.alignRecipeToGrid(this.width, this.height, (Recipe<?>)recipe.value(), (Iterable<?>)recipe.value().getIngredientPlacement().getPlacementSlots(), (slot, index, x, y) -> {
/*     */           if (slot.intValue() == -1) {
/*     */             return;
/*     */           }
/*     */           Slot slot2 = this.inputSlots.get(index);
/*     */           RegistryEntry<Item> registryEntry = list.get(slot.intValue());
/*     */           int j = i;
/*     */           while (j > 0) {
/*     */             j = fillInputSlot(slot2, registryEntry, j);
/*     */             if (j == -1) {
/*     */               return;
/*     */             }
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int clampToMaxCount(int count, List<RegistryEntry<Item>> entries) {
/* 124 */     for (RegistryEntry<Item> registryEntry : entries) {
/* 125 */       count = Math.min(count, ((Item)registryEntry.value()).getMaxCount());
/*     */     }
/*     */     
/* 128 */     return count;
/*     */   }
/*     */   
/*     */   private int calculateCraftAmount(int forCraftAll, boolean match) {
/* 132 */     if (this.craftAll)
/* 133 */       return forCraftAll; 
/* 134 */     if (match) {
/* 135 */       int i = Integer.MAX_VALUE;
/*     */       
/* 137 */       for (Slot slot : this.inputSlots) {
/* 138 */         ItemStack itemStack = slot.getStack();
/* 139 */         if (!itemStack.isEmpty() && i > itemStack.getCount()) {
/* 140 */           i = itemStack.getCount();
/*     */         }
/*     */       } 
/*     */       
/* 144 */       if (i != Integer.MAX_VALUE) {
/* 145 */         i++;
/*     */       }
/*     */       
/* 148 */       return i;
/*     */     } 
/* 150 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private int fillInputSlot(Slot slot, RegistryEntry<Item> item, int count) {
/* 155 */     ItemStack itemStack3, itemStack = slot.getStack();
/* 156 */     int i = this.inventory.getMatchingSlot(item, itemStack);
/* 157 */     if (i == -1) {
/* 158 */       return -1;
/*     */     }
/* 160 */     ItemStack itemStack2 = this.inventory.getStack(i);
/*     */     
/* 162 */     if (count < itemStack2.getCount()) {
/* 163 */       itemStack3 = this.inventory.removeStack(i, count);
/*     */     } else {
/* 165 */       itemStack3 = this.inventory.removeStack(i);
/*     */     } 
/*     */     
/* 168 */     int j = itemStack3.getCount();
/* 169 */     if (itemStack.isEmpty()) {
/* 170 */       slot.setStackNoCallbacks(itemStack3);
/*     */     } else {
/* 172 */       itemStack.increment(j);
/*     */     } 
/*     */     
/* 175 */     return count - j;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canReturnInputs() {
/* 180 */     List<ItemStack> list = Lists.newArrayList();
/* 181 */     int i = getFreeInventorySlots();
/*     */     
/* 183 */     for (Slot slot : this.inputSlots) {
/* 184 */       ItemStack itemStack = slot.getStack().copy();
/* 185 */       if (itemStack.isEmpty())
/* 186 */         continue;  int j = this.inventory.getOccupiedSlotWithRoomForStack(itemStack);
/* 187 */       if (j == -1 && list.size() <= i) {
/* 188 */         for (ItemStack itemStack2 : list) {
/* 189 */           if (ItemStack.areItemsEqual(itemStack2, itemStack) && itemStack2.getCount() != itemStack2.getMaxCount() && itemStack2.getCount() + itemStack.getCount() <= itemStack2.getMaxCount()) {
/*     */ 
/*     */             
/* 192 */             itemStack2.increment(itemStack.getCount());
/* 193 */             itemStack.setCount(0);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 198 */         if (!itemStack.isEmpty()) {
/* 199 */           if (list.size() < i)
/*     */           
/*     */           { 
/*     */             
/* 203 */             list.add(itemStack); continue; }  return false;
/*     */         }  continue;
/* 205 */       }  if (j == -1) {
/* 206 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 211 */     return true;
/*     */   }
/*     */   
/*     */   private int getFreeInventorySlots() {
/* 215 */     int i = 0;
/*     */     
/* 217 */     for (ItemStack itemStack : this.inventory.getMainStacks()) {
/* 218 */       if (itemStack.isEmpty()) {
/* 219 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 223 */     return i;
/*     */   }
/*     */   
/*     */   public static interface Handler<T extends Recipe<?>> {
/*     */     void populateRecipeFinder(RecipeFinder param1RecipeFinder);
/*     */     
/*     */     void clear();
/*     */     
/*     */     boolean matches(RecipeEntry<T> param1RecipeEntry);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\InputSlotFiller.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */