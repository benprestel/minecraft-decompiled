/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class RecipeDisplayBootstrap {
/*    */   public static RecipeDisplay.Serializer<?> registerAndGetDefault(Registry<RecipeDisplay.Serializer<?>> registry) {
/*  7 */     Registry.register(registry, "crafting_shapeless", ShapelessCraftingRecipeDisplay.SERIALIZER);
/*  8 */     Registry.register(registry, "crafting_shaped", ShapedCraftingRecipeDisplay.SERIALIZER);
/*  9 */     Registry.register(registry, "furnace", FurnaceRecipeDisplay.SERIALIZER);
/* 10 */     Registry.register(registry, "stonecutter", StonecutterRecipeDisplay.SERIALIZER);
/* 11 */     return (RecipeDisplay.Serializer)Registry.register(registry, "smithing", SmithingRecipeDisplay.SERIALIZER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\RecipeDisplayBootstrap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */