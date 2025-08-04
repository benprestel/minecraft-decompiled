/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.RecipeEntry;
/*    */ import net.minecraft.recipe.RecipeUnlocker;
/*    */ import net.minecraft.util.collection.DefaultedList;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class CraftingResultInventory
/*    */   implements Inventory, RecipeUnlocker
/*    */ {
/*    */   private final DefaultedList<ItemStack> stacks = DefaultedList.ofSize(1, ItemStack.EMPTY);
/*    */   @Nullable
/*    */   private RecipeEntry<?> lastRecipe;
/*    */   
/*    */   public int size() {
/* 20 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 25 */     for (ItemStack itemStack : this.stacks) {
/* 26 */       if (!itemStack.isEmpty()) {
/* 27 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 31 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getStack(int slot) {
/* 36 */     return (ItemStack)this.stacks.get(0);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot, int amount) {
/* 41 */     return Inventories.removeStack((List<ItemStack>)this.stacks, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot) {
/* 46 */     return Inventories.removeStack((List<ItemStack>)this.stacks, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setStack(int slot, ItemStack stack) {
/* 51 */     this.stacks.set(0, stack);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void markDirty() {}
/*    */ 
/*    */   
/*    */   public boolean canPlayerUse(PlayerEntity player) {
/* 60 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 65 */     this.stacks.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setLastRecipe(@Nullable RecipeEntry<?> recipe) {
/* 70 */     this.lastRecipe = recipe;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public RecipeEntry<?> getLastRecipe() {
/* 76 */     return this.lastRecipe;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\CraftingResultInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */