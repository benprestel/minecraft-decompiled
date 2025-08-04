/*    */ package net.minecraft.recipe;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class TippedArrowRecipe extends SpecialCraftingRecipe {
/*    */   public TippedArrowRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 13 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 17 */     if (craftingRecipeInput.getWidth() != 3 || craftingRecipeInput.getHeight() != 3 || craftingRecipeInput.getStackCount() != 9)
/*    */     {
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
/* 37 */       return false; }  for (int i = 0; i < craftingRecipeInput.getHeight(); i++) { for (int j = 0; j < craftingRecipeInput.getWidth(); j++) { ItemStack itemStack = craftingRecipeInput.getStackInSlot(j, i); if (itemStack.isEmpty())
/*    */           return false;  if (j == 1 && i == 1) { if (!itemStack.isOf(Items.LINGERING_POTION))
/*    */             return false;  } else if (!itemStack.isOf(Items.ARROW)) { return false; }
/*    */          }
/*    */        }
/* 42 */      return true; } public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) { ItemStack itemStack = craftingRecipeInput.getStackInSlot(1, 1);
/* 43 */     if (!itemStack.isOf(Items.LINGERING_POTION)) {
/* 44 */       return ItemStack.EMPTY;
/*    */     }
/* 46 */     ItemStack itemStack2 = new ItemStack((ItemConvertible)Items.TIPPED_ARROW, 8);
/* 47 */     itemStack2.set(DataComponentTypes.POTION_CONTENTS, itemStack.get(DataComponentTypes.POTION_CONTENTS));
/* 48 */     return itemStack2; }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeSerializer<TippedArrowRecipe> getSerializer() {
/* 54 */     return RecipeSerializer.TIPPED_ARROW;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\TippedArrowRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */