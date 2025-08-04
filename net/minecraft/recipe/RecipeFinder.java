/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RecipeFinder {
/*    */   private final RecipeMatcher<RegistryEntry<Item>> recipeMatcher = new RecipeMatcher<>();
/*    */   
/*    */   public void addInputIfUsable(ItemStack item) {
/* 14 */     if (PlayerInventory.usableWhenFillingSlot(item)) {
/* 15 */       addInput(item);
/*    */     }
/*    */   }
/*    */   
/*    */   public void addInput(ItemStack item) {
/* 20 */     addInput(item, item.getMaxCount());
/*    */   }
/*    */   
/*    */   public void addInput(ItemStack item, int maxCount) {
/* 24 */     if (!item.isEmpty()) {
/* 25 */       int i = Math.min(maxCount, item.getCount());
/* 26 */       this.recipeMatcher.add(item.getRegistryEntry(), i);
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isCraftable(Recipe<?> recipe, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 31 */     return isCraftable(recipe, 1, itemCallback);
/*    */   }
/*    */   
/*    */   public boolean isCraftable(Recipe<?> recipe, int quantity, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 35 */     IngredientPlacement ingredientPlacement = recipe.getIngredientPlacement();
/* 36 */     return ingredientPlacement.hasNoPlacement() ? false : isCraftable((List)ingredientPlacement.getIngredients(), quantity, itemCallback);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isCraftable(List<? extends RecipeMatcher.RawIngredient<RegistryEntry<Item>>> rawIngredients, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 42 */     return isCraftable(rawIngredients, 1, itemCallback);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean isCraftable(List<? extends RecipeMatcher.RawIngredient<RegistryEntry<Item>>> rawIngredients, int quantity, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 50 */     return this.recipeMatcher.match(rawIngredients, quantity, itemCallback);
/*    */   }
/*    */   
/*    */   public int countCrafts(Recipe<?> recipe, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 54 */     return countCrafts(recipe, 2147483647, itemCallback);
/*    */   }
/*    */   
/*    */   public int countCrafts(Recipe<?> recipe, int max, @Nullable RecipeMatcher.ItemCallback<RegistryEntry<Item>> itemCallback) {
/* 58 */     return this.recipeMatcher.countCrafts((List)recipe.getIngredientPlacement().getIngredients(), max, itemCallback);
/*    */   }
/*    */   
/*    */   public void clear() {
/* 62 */     this.recipeMatcher.clear();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */