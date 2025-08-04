/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.recipe.CraftingRecipe;
/*    */ import net.minecraft.recipe.InputSlotFiller;
/*    */ import net.minecraft.recipe.RecipeEntry;
/*    */ import net.minecraft.recipe.RecipeFinder;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements InputSlotFiller.Handler<CraftingRecipe>
/*    */ {
/*    */   null(AbstractCraftingScreenHandler abstractCraftingScreenHandler) {}
/*    */   
/*    */   public void populateRecipeFinder(RecipeFinder finder) {
/* 56 */     this.field_52563.populateRecipeFinder(finder);
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 61 */     this.field_52563.craftingResultInventory.clear();
/* 62 */     this.field_52563.craftingInventory.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(RecipeEntry<CraftingRecipe> entry) {
/* 67 */     return ((CraftingRecipe)entry.value()).matches((RecipeInput)this.field_52563.craftingInventory.createRecipeInput(), this.field_52563.getPlayer().getWorld());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\AbstractCraftingScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */