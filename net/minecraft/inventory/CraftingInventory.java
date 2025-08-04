/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ 
/*     */ public class CraftingInventory
/*     */   implements RecipeInputInventory
/*     */ {
/*     */   private final DefaultedList<ItemStack> stacks;
/*     */   private final int width;
/*     */   private final int height;
/*     */   private final ScreenHandler handler;
/*     */   
/*     */   public CraftingInventory(ScreenHandler handler, int width, int height) {
/*  20 */     this(handler, width, height, DefaultedList.ofSize(width * height, ItemStack.EMPTY));
/*     */   }
/*     */   
/*     */   private CraftingInventory(ScreenHandler handler, int width, int height, DefaultedList<ItemStack> stacks) {
/*  24 */     this.stacks = stacks;
/*  25 */     this.handler = handler;
/*  26 */     this.width = width;
/*  27 */     this.height = height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  32 */     return this.stacks.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  37 */     for (ItemStack itemStack : this.stacks) {
/*  38 */       if (!itemStack.isEmpty()) {
/*  39 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  43 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  48 */     return (slot >= size()) ? ItemStack.EMPTY : (ItemStack)this.stacks.get(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/*  53 */     return Inventories.removeStack((List<ItemStack>)this.stacks, slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  58 */     ItemStack itemStack = Inventories.splitStack((List<ItemStack>)this.stacks, slot, amount);
/*  59 */     if (!itemStack.isEmpty()) {
/*  60 */       this.handler.onContentChanged(this);
/*     */     }
/*     */     
/*  63 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/*  68 */     this.stacks.set(slot, stack);
/*  69 */     this.handler.onContentChanged(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void markDirty() {}
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/*  78 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  83 */     this.stacks.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/*  88 */     return this.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  93 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ItemStack> getHeldStacks() {
/*  98 */     return List.copyOf((Collection<? extends ItemStack>)this.stacks);
/*     */   }
/*     */ 
/*     */   
/*     */   public void provideRecipeInputs(RecipeFinder finder) {
/* 103 */     for (ItemStack itemStack : this.stacks)
/* 104 */       finder.addInputIfUsable(itemStack); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\CraftingInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */