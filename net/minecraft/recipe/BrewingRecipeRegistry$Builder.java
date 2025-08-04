/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */   implements FabricBrewingRecipeRegistryBuilder
/*     */ {
/*     */   private final List<Ingredient> potionTypes;
/*     */   private final List<BrewingRecipeRegistry.Recipe<Potion>> potionRecipes;
/*     */   private final List<BrewingRecipeRegistry.Recipe<Item>> itemRecipes;
/*     */   private final FeatureSet enabledFeatures;
/*     */   
/*     */   public Builder(FeatureSet enabledFeatures) {
/* 205 */     this.potionTypes = new ArrayList<>(); this.potionRecipes = new ArrayList<>(); this.itemRecipes = new ArrayList<>(); this.enabledFeatures = enabledFeatures;
/*     */   }
/*     */   
/*     */   private static void assertPotion(Item potionType) {
/* 209 */     if (!(potionType instanceof net.minecraft.item.PotionItem)) {
/* 210 */       throw new IllegalArgumentException("Expected a potion, got: " + String.valueOf(Registries.ITEM.getId(potionType)));
/*     */     }
/*     */   }
/*     */   
/*     */   public void registerItemRecipe(Item input, Item ingredient, Item output) {
/* 215 */     if (!input.isEnabled(this.enabledFeatures) || !ingredient.isEnabled(this.enabledFeatures) || !output.isEnabled(this.enabledFeatures))
/* 216 */       return;  assertPotion(input);
/* 217 */     assertPotion(output);
/* 218 */     this.itemRecipes.add(new BrewingRecipeRegistry.Recipe<>((RegistryEntry<Item>)input.getRegistryEntry(), Ingredient.ofItem((ItemConvertible)ingredient), (RegistryEntry<Item>)output.getRegistryEntry()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerPotionType(Item item) {
/* 223 */     if (!item.isEnabled(this.enabledFeatures))
/* 224 */       return;  assertPotion(item);
/* 225 */     this.potionTypes.add(Ingredient.ofItem((ItemConvertible)item));
/*     */   }
/*     */ 
/*     */   
/*     */   public void registerPotionRecipe(RegistryEntry<Potion> input, Item ingredient, RegistryEntry<Potion> output) {
/* 230 */     if (((Potion)input.value()).isEnabled(this.enabledFeatures) && ingredient.isEnabled(this.enabledFeatures) && ((Potion)output.value()).isEnabled(this.enabledFeatures)) {
/* 231 */       this.potionRecipes.add(new BrewingRecipeRegistry.Recipe<>(input, Ingredient.ofItem((ItemConvertible)ingredient), output));
/*     */     }
/*     */   }
/*     */   
/*     */   public void registerRecipes(Item ingredient, RegistryEntry<Potion> potion) {
/* 236 */     if (((Potion)potion.value()).isEnabled(this.enabledFeatures)) {
/* 237 */       registerPotionRecipe(Potions.WATER, ingredient, Potions.MUNDANE);
/* 238 */       registerPotionRecipe(Potions.AWKWARD, ingredient, potion);
/*     */     } 
/*     */   }
/*     */   
/*     */   public BrewingRecipeRegistry build() {
/* 243 */     return new BrewingRecipeRegistry(List.copyOf(this.potionTypes), List.copyOf(this.potionRecipes), List.copyOf(this.itemRecipes));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\BrewingRecipeRegistry$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */