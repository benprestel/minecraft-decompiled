/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.RecipeBookCategories;
/*    */ import net.minecraft.recipe.book.RecipeBookCategory;
/*    */ import net.minecraft.recipe.display.RecipeDisplay;
/*    */ import net.minecraft.recipe.display.SlotDisplay;
/*    */ import net.minecraft.recipe.display.StonecutterRecipeDisplay;
/*    */ 
/*    */ public class StonecuttingRecipe extends SingleStackRecipe {
/*    */   public StonecuttingRecipe(String group, Ingredient ingredient, ItemStack result) {
/* 14 */     super(group, ingredient, result);
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeType<StonecuttingRecipe> getType() {
/* 19 */     return RecipeType.STONECUTTING;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<StonecuttingRecipe> getSerializer() {
/* 24 */     return RecipeSerializer.STONECUTTING;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<RecipeDisplay> getDisplays() {
/* 29 */     return (List)List.of(new StonecutterRecipeDisplay(ingredient().toDisplay(), createResultDisplay(), (SlotDisplay)new SlotDisplay.ItemSlotDisplay(Items.STONECUTTER)));
/*    */   }
/*    */   
/*    */   public SlotDisplay createResultDisplay() {
/* 33 */     return (SlotDisplay)new SlotDisplay.StackSlotDisplay(result());
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeBookCategory getRecipeBookCategory() {
/* 38 */     return RecipeBookCategories.STONECUTTER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\StonecuttingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */