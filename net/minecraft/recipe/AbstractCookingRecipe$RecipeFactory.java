package net.minecraft.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.CookingRecipeCategory;

@FunctionalInterface
public interface RecipeFactory<T extends AbstractCookingRecipe> {
  T create(String paramString, CookingRecipeCategory paramCookingRecipeCategory, Ingredient paramIngredient, ItemStack paramItemStack, float paramFloat, int paramInt);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\AbstractCookingRecipe$RecipeFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */