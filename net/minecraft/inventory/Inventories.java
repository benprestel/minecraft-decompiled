/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.collection.DefaultedList;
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
/*     */ public class Inventories
/*     */ {
/*     */   public static final String ITEMS_NBT_KEY = "Items";
/*     */   
/*     */   public static ItemStack splitStack(List<ItemStack> stacks, int slot, int amount) {
/*  29 */     if (slot < 0 || slot >= stacks.size() || ((ItemStack)stacks.get(slot)).isEmpty() || amount <= 0)
/*     */     {
/*  31 */       return ItemStack.EMPTY;
/*     */     }
/*     */     return ((ItemStack)stacks.get(slot)).split(amount);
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
/*     */   public static ItemStack removeStack(List<ItemStack> stacks, int slot) {
/*  45 */     return (slot < 0 || slot >= stacks.size()) ? ItemStack.EMPTY : stacks.set(slot, ItemStack.EMPTY);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeData(WriteView view, DefaultedList<ItemStack> stacks) {
/*  60 */     writeData(view, stacks, true);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void writeData(WriteView view, DefaultedList<ItemStack> stacks, boolean setIfEmpty) {
/*  79 */     WriteView.ListAppender<StackWithSlot> listAppender = view.getListAppender("Items", StackWithSlot.CODEC);
/*     */     
/*  81 */     for (int i = 0; i < stacks.size(); i++) {
/*  82 */       ItemStack itemStack = (ItemStack)stacks.get(i);
/*  83 */       if (!itemStack.isEmpty()) {
/*  84 */         listAppender.add(new StackWithSlot(i, itemStack));
/*     */       }
/*     */     } 
/*     */     
/*  88 */     if (listAppender.isEmpty() && !setIfEmpty) {
/*  89 */       view.remove("Items");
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
/*     */   
/*     */   public static void readData(ReadView view, DefaultedList<ItemStack> stacks) {
/* 103 */     for (StackWithSlot stackWithSlot : view.getTypedListView("Items", StackWithSlot.CODEC)) {
/* 104 */       if (stackWithSlot.isValidSlot(stacks.size())) {
/* 105 */         stacks.set(stackWithSlot.slot(), stackWithSlot.stack());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int remove(Inventory inventory, Predicate<ItemStack> shouldRemove, int maxCount, boolean dryRun) {
/* 117 */     int i = 0;
/*     */     
/* 119 */     for (int j = 0; j < inventory.size(); j++) {
/* 120 */       ItemStack itemStack = inventory.getStack(j);
/* 121 */       int k = remove(itemStack, shouldRemove, maxCount - i, dryRun);
/* 122 */       if (k > 0 && !dryRun && itemStack.isEmpty()) {
/* 123 */         inventory.setStack(j, ItemStack.EMPTY);
/*     */       }
/*     */       
/* 126 */       i += k;
/*     */     } 
/*     */     
/* 129 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int remove(ItemStack stack, Predicate<ItemStack> shouldRemove, int maxCount, boolean dryRun) {
/* 139 */     if (stack.isEmpty() || !shouldRemove.test(stack))
/* 140 */       return 0; 
/* 141 */     if (dryRun) {
/* 142 */       return stack.getCount();
/*     */     }
/* 144 */     int i = (maxCount < 0) ? stack.getCount() : Math.min(maxCount, stack.getCount());
/* 145 */     stack.decrement(i);
/* 146 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\Inventories.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */