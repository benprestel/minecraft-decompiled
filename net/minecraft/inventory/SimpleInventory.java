/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.recipe.RecipeInputProvider;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class SimpleInventory
/*     */   implements Inventory, RecipeInputProvider
/*     */ {
/*     */   private final int size;
/*     */   public final DefaultedList<ItemStack> heldStacks;
/*     */   @Nullable
/*     */   private List<InventoryChangedListener> listeners;
/*     */   
/*     */   public SimpleInventory(int size) {
/*  42 */     this.size = size;
/*  43 */     this.heldStacks = DefaultedList.ofSize(size, ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   public SimpleInventory(ItemStack... items) {
/*  47 */     this.size = items.length;
/*  48 */     this.heldStacks = DefaultedList.copyOf(ItemStack.EMPTY, (Object[])items);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addListener(InventoryChangedListener listener) {
/*  56 */     if (this.listeners == null) {
/*  57 */       this.listeners = Lists.newArrayList();
/*     */     }
/*     */     
/*  60 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeListener(InventoryChangedListener listener) {
/*  68 */     if (this.listeners != null) {
/*  69 */       this.listeners.remove(listener);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  75 */     return (slot < 0 || slot >= this.heldStacks.size()) ? ItemStack.EMPTY : (ItemStack)this.heldStacks.get(slot);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ItemStack> clearToList() {
/*  84 */     List<ItemStack> list = (List<ItemStack>)this.heldStacks.stream().filter(stack -> !stack.isEmpty()).collect(Collectors.toList());
/*  85 */     clear();
/*  86 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  91 */     ItemStack itemStack = Inventories.splitStack((List<ItemStack>)this.heldStacks, slot, amount);
/*  92 */     if (!itemStack.isEmpty()) {
/*  93 */       markDirty();
/*     */     }
/*     */     
/*  96 */     return itemStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack removeItem(Item item, int count) {
/* 105 */     ItemStack itemStack = new ItemStack((ItemConvertible)item, 0);
/*     */     
/* 107 */     for (int i = this.size - 1; i >= 0; i--) {
/* 108 */       ItemStack itemStack2 = getStack(i);
/* 109 */       if (itemStack2.getItem().equals(item)) {
/* 110 */         int j = count - itemStack.getCount();
/* 111 */         ItemStack itemStack3 = itemStack2.split(j);
/* 112 */         itemStack.increment(itemStack3.getCount());
/* 113 */         if (itemStack.getCount() == count) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     if (!itemStack.isEmpty()) {
/* 120 */       markDirty();
/*     */     }
/*     */     
/* 123 */     return itemStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack addStack(ItemStack stack) {
/* 135 */     if (stack.isEmpty()) {
/* 136 */       return ItemStack.EMPTY;
/*     */     }
/* 138 */     ItemStack itemStack = stack.copy();
/* 139 */     addToExistingSlot(itemStack);
/* 140 */     if (itemStack.isEmpty()) {
/* 141 */       return ItemStack.EMPTY;
/*     */     }
/* 143 */     addToNewSlot(itemStack);
/* 144 */     return itemStack.isEmpty() ? ItemStack.EMPTY : itemStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canInsert(ItemStack stack) {
/* 153 */     boolean bl = false;
/*     */     
/* 155 */     for (ItemStack itemStack : this.heldStacks) {
/* 156 */       if (itemStack.isEmpty() || (ItemStack.areItemsAndComponentsEqual(itemStack, stack) && itemStack.getCount() < itemStack.getMaxCount())) {
/* 157 */         bl = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 162 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/* 167 */     ItemStack itemStack = (ItemStack)this.heldStacks.get(slot);
/* 168 */     if (itemStack.isEmpty()) {
/* 169 */       return ItemStack.EMPTY;
/*     */     }
/* 171 */     this.heldStacks.set(slot, ItemStack.EMPTY);
/* 172 */     return itemStack;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 178 */     this.heldStacks.set(slot, stack);
/* 179 */     stack.capCount(getMaxCount(stack));
/* 180 */     markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 185 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 190 */     for (ItemStack itemStack : this.heldStacks) {
/* 191 */       if (!itemStack.isEmpty()) {
/* 192 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 196 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/* 201 */     if (this.listeners != null) {
/* 202 */       for (InventoryChangedListener inventoryChangedListener : this.listeners) {
/* 203 */         inventoryChangedListener.onInventoryChanged(this);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 210 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 215 */     this.heldStacks.clear();
/* 216 */     markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public void provideRecipeInputs(RecipeFinder finder) {
/* 221 */     for (ItemStack itemStack : this.heldStacks) {
/* 222 */       finder.addInput(itemStack);
/*     */     }
/*     */   }
/*     */   
/*     */   public String toString() {
/* 227 */     return ((List)this.heldStacks.stream().filter(stack -> !stack.isEmpty()).collect(Collectors.toList())).toString();
/*     */   }
/*     */   
/*     */   private void addToNewSlot(ItemStack stack) {
/* 231 */     for (int i = 0; i < this.size; i++) {
/* 232 */       ItemStack itemStack = getStack(i);
/* 233 */       if (itemStack.isEmpty()) {
/* 234 */         setStack(i, stack.copyAndEmpty());
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addToExistingSlot(ItemStack stack) {
/* 241 */     for (int i = 0; i < this.size; i++) {
/* 242 */       ItemStack itemStack = getStack(i);
/* 243 */       if (ItemStack.areItemsAndComponentsEqual(itemStack, stack)) {
/* 244 */         transfer(stack, itemStack);
/* 245 */         if (stack.isEmpty()) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void transfer(ItemStack source, ItemStack target) {
/* 253 */     int i = getMaxCount(target);
/* 254 */     int j = Math.min(source.getCount(), i - target.getCount());
/* 255 */     if (j > 0) {
/* 256 */       target.increment(j);
/* 257 */       source.decrement(j);
/* 258 */       markDirty();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void readDataList(ReadView.TypedListReadView<ItemStack> list) {
/* 268 */     clear();
/*     */     
/* 270 */     for (ItemStack itemStack : list) {
/* 271 */       addStack(itemStack);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void toDataList(WriteView.ListAppender<ItemStack> list) {
/* 284 */     for (int i = 0; i < size(); i++) {
/* 285 */       ItemStack itemStack = getStack(i);
/* 286 */       if (!itemStack.isEmpty()) {
/* 287 */         list.add(itemStack);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public DefaultedList<ItemStack> getHeldStacks() {
/* 293 */     return this.heldStacks;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\SimpleInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */