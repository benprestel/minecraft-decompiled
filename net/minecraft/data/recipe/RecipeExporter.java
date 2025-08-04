package net.minecraft.data.recipe;

import net.fabricmc.fabric.api.datagen.v1.recipe.FabricRecipeExporter;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.RegistryKey;
import org.jetbrains.annotations.Nullable;

public interface RecipeExporter extends FabricRecipeExporter {
  void accept(RegistryKey<Recipe<?>> paramRegistryKey, Recipe<?> paramRecipe, @Nullable AdvancementEntry paramAdvancementEntry);
  
  Advancement.Builder getAdvancementBuilder();
  
  void addRootAdvancement();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\RecipeExporter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */