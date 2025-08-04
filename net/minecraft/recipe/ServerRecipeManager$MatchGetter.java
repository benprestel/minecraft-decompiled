package net.minecraft.recipe;

import java.util.Optional;
import net.minecraft.server.world.ServerWorld;

public interface MatchGetter<I extends net.minecraft.recipe.input.RecipeInput, T extends Recipe<I>> {
  Optional<RecipeEntry<T>> getFirstMatch(I paramI, ServerWorld paramServerWorld);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ServerRecipeManager$MatchGetter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */