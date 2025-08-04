/*     */ package net.minecraft.screen.slot;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Slot
/*     */ {
/*     */   private final int index;
/*     */   public final Inventory inventory;
/*     */   public int id;
/*     */   public final int x;
/*     */   public final int y;
/*     */   
/*     */   public Slot(Inventory inventory, int index, int x, int y) {
/*  26 */     this.inventory = inventory;
/*  27 */     this.index = index;
/*  28 */     this.x = x;
/*  29 */     this.y = y;
/*     */   }
/*     */   
/*     */   public void onQuickTransfer(ItemStack newItem, ItemStack original) {
/*  33 */     int i = original.getCount() - newItem.getCount();
/*  34 */     if (i > 0) {
/*  35 */       onCrafted(original, i);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCrafted(ItemStack stack, int amount) {}
/*     */ 
/*     */   
/*     */   protected void onTake(int amount) {}
/*     */ 
/*     */   
/*     */   protected void onCrafted(ItemStack stack) {}
/*     */   
/*     */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  49 */     markDirty();
/*     */   }
/*     */   
/*     */   public boolean canInsert(ItemStack stack) {
/*  53 */     return true;
/*     */   }
/*     */   
/*     */   public ItemStack getStack() {
/*  57 */     return this.inventory.getStack(this.index);
/*     */   }
/*     */   
/*     */   public boolean hasStack() {
/*  61 */     return !getStack().isEmpty();
/*     */   }
/*     */   
/*     */   public void setStack(ItemStack stack) {
/*  65 */     setStack(stack, getStack());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStack(ItemStack stack, ItemStack previousStack) {
/*  73 */     setStackNoCallbacks(stack);
/*     */   }
/*     */   
/*     */   public void setStackNoCallbacks(ItemStack stack) {
/*  77 */     this.inventory.setStack(this.index, stack);
/*  78 */     markDirty();
/*     */   }
/*     */   
/*     */   public void markDirty() {
/*  82 */     this.inventory.markDirty();
/*     */   }
/*     */   
/*     */   public int getMaxItemCount() {
/*  86 */     return this.inventory.getMaxCountPerStack();
/*     */   }
/*     */   
/*     */   public int getMaxItemCount(ItemStack stack) {
/*  90 */     return Math.min(getMaxItemCount(), stack.getMaxCount());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Identifier getBackgroundSprite() {
/*  95 */     return null;
/*     */   }
/*     */   
/*     */   public ItemStack takeStack(int amount) {
/*  99 */     return this.inventory.removeStack(this.index, amount);
/*     */   }
/*     */   
/*     */   public boolean canTakeItems(PlayerEntity playerEntity) {
/* 103 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isEnabled() {
/* 107 */     return true;
/*     */   }
/*     */   
/*     */   public Optional<ItemStack> tryTakeStackRange(int min, int max, PlayerEntity player) {
/* 111 */     if (!canTakeItems(player))
/* 112 */       return Optional.empty(); 
/* 113 */     if (!canTakePartial(player) && max < getStack().getCount()) {
/* 114 */       return Optional.empty();
/*     */     }
/* 116 */     min = Math.min(min, max);
/* 117 */     ItemStack itemStack = takeStack(min);
/* 118 */     if (itemStack.isEmpty()) {
/* 119 */       return Optional.empty();
/*     */     }
/* 121 */     if (getStack().isEmpty()) {
/* 122 */       setStack(ItemStack.EMPTY, itemStack);
/*     */     }
/*     */     
/* 125 */     return Optional.of(itemStack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack takeStackRange(int min, int max, PlayerEntity player) {
/* 131 */     Optional<ItemStack> optional = tryTakeStackRange(min, max, player);
/* 132 */     optional.ifPresent(stack -> onTakeItem(playerEntity, stack));
/* 133 */     return optional.orElse(ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   public ItemStack insertStack(ItemStack stack) {
/* 137 */     return insertStack(stack, stack.getCount());
/*     */   }
/*     */   
/*     */   public ItemStack insertStack(ItemStack stack, int count) {
/* 141 */     if (stack.isEmpty() || !canInsert(stack))
/*     */     {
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
/* 158 */       return stack; }  ItemStack itemStack = getStack(); int i = Math.min(Math.min(count, stack.getCount()), getMaxItemCount(stack) - itemStack.getCount()); if (i <= 0)
/*     */       return stack;  if (itemStack.isEmpty()) {
/*     */       setStack(stack.split(i));
/*     */     } else if (ItemStack.areItemsAndComponentsEqual(itemStack, stack)) {
/*     */       stack.decrement(i); itemStack.increment(i); setStack(itemStack);
/* 163 */     }  return stack; } public boolean canTakePartial(PlayerEntity player) { return (canTakeItems(player) && canInsert(getStack())); }
/*     */ 
/*     */   
/*     */   public int getIndex() {
/* 167 */     return this.index;
/*     */   }
/*     */   
/*     */   public boolean canBeHighlighted() {
/* 171 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean disablesDynamicDisplay() {
/* 178 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\Slot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */