package net.minecraft.recipe;

public final class ServerRecipe extends Record {
  final RecipeDisplayEntry display;
  
  final RecipeEntry<?> parent;
  
  public ServerRecipe(RecipeDisplayEntry recipeDisplayEntry, RecipeEntry<?> recipeEntry) {
    this.display = recipeDisplayEntry;
    this.parent = recipeEntry;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/recipe/ServerRecipeManager$ServerRecipe;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RecipeDisplayEntry display() {
    return this.display;
  }
  
  public RecipeEntry<?> parent() {
    return this.parent;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ServerRecipeManager$ServerRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */