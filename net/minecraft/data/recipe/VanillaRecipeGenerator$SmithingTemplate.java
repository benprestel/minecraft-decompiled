package net.minecraft.data.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.recipe.Recipe;
import net.minecraft.registry.RegistryKey;

public final class SmithingTemplate extends Record {
  private final Item template;
  
  private final RegistryKey<ArmorTrimPattern> patternId;
  
  private final RegistryKey<Recipe<?>> recipeId;
  
  public SmithingTemplate(Item item, RegistryKey<ArmorTrimPattern> registryKey, RegistryKey<Recipe<?>> registryKey2) {
    this.template = item;
    this.patternId = registryKey;
    this.recipeId = registryKey2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Item template() {
    return this.template;
  }
  
  public RegistryKey<ArmorTrimPattern> patternId() {
    return this.patternId;
  }
  
  public RegistryKey<Recipe<?>> recipeId() {
    return this.recipeId;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\VanillaRecipeGenerator$SmithingTemplate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */