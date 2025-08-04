/*     */ package net.minecraft.recipe;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ 
/*     */ 
/*     */ public class BrewingRecipeRegistry
/*     */ {
/*     */   public static final int field_30942 = 20;
/*     */   public static final BrewingRecipeRegistry EMPTY = new BrewingRecipeRegistry(List.of(), List.of(), List.of());
/*     */   private final List<Ingredient> potionTypes;
/*     */   private final List<Recipe<Potion>> potionRecipes;
/*     */   private final List<Recipe<Item>> itemRecipes;
/*     */   
/*     */   BrewingRecipeRegistry(List<Ingredient> potionTypes, List<Recipe<Potion>> potionRecipes, List<Recipe<Item>> itemRecipes) {
/*  29 */     this.potionTypes = potionTypes;
/*  30 */     this.potionRecipes = potionRecipes;
/*  31 */     this.itemRecipes = itemRecipes;
/*     */   }
/*     */   
/*     */   public boolean isValidIngredient(ItemStack stack) {
/*  35 */     return (isItemRecipeIngredient(stack) || isPotionRecipeIngredient(stack));
/*     */   }
/*     */   
/*     */   private boolean isPotionType(ItemStack stack) {
/*  39 */     for (Ingredient ingredient : this.potionTypes) {
/*  40 */       if (ingredient.test(stack)) {
/*  41 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  45 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isItemRecipeIngredient(ItemStack stack) {
/*  49 */     for (Recipe<Item> recipe : this.itemRecipes) {
/*  50 */       if (recipe.ingredient.test(stack)) {
/*  51 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  55 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isPotionRecipeIngredient(ItemStack stack) {
/*  59 */     for (Recipe<Potion> recipe : this.potionRecipes) {
/*  60 */       if (recipe.ingredient.test(stack)) {
/*  61 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  65 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isBrewable(RegistryEntry<Potion> potion) {
/*  69 */     for (Recipe<Potion> recipe : this.potionRecipes) {
/*  70 */       if (recipe.to.matches(potion)) {
/*  71 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  75 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasRecipe(ItemStack input, ItemStack ingredient) {
/*  79 */     return !isPotionType(input) ? false : ((hasItemRecipe(input, ingredient) || hasPotionRecipe(input, ingredient)));
/*     */   }
/*     */   
/*     */   public boolean hasItemRecipe(ItemStack input, ItemStack ingredient) {
/*  83 */     for (Recipe<Item> recipe : this.itemRecipes) {
/*  84 */       if (input.itemMatches(recipe.from) && recipe.ingredient.test(ingredient)) {
/*  85 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  89 */     return false;
/*     */   }
/*     */   
/*     */   public boolean hasPotionRecipe(ItemStack input, ItemStack ingredient) {
/*  93 */     Optional<RegistryEntry<Potion>> optional = ((PotionContentsComponent)input.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).potion();
/*  94 */     if (optional.isEmpty()) {
/*  95 */       return false;
/*     */     }
/*  97 */     for (Recipe<Potion> recipe : this.potionRecipes) {
/*  98 */       if (recipe.from.matches(optional.get()) && recipe.ingredient.test(ingredient)) {
/*  99 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 103 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(ItemStack ingredient, ItemStack input) {
/* 108 */     if (input.isEmpty()) {
/* 109 */       return input;
/*     */     }
/* 111 */     Optional<RegistryEntry<Potion>> optional = ((PotionContentsComponent)input.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).potion();
/* 112 */     if (optional.isEmpty()) {
/* 113 */       return input;
/*     */     }
/* 115 */     for (Recipe<Item> recipe : this.itemRecipes) {
/* 116 */       if (input.itemMatches(recipe.from) && recipe.ingredient.test(ingredient)) {
/* 117 */         return PotionContentsComponent.createStack((Item)recipe.to.value(), optional.get());
/*     */       }
/*     */     } 
/*     */     
/* 121 */     for (Recipe<Potion> recipe : this.potionRecipes) {
/* 122 */       if (recipe.from.matches(optional.get()) && recipe.ingredient.test(ingredient)) {
/* 123 */         return PotionContentsComponent.createStack(input.getItem(), recipe.to);
/*     */       }
/*     */     } 
/*     */     
/* 127 */     return input;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static BrewingRecipeRegistry create(FeatureSet enabledFeatures) {
/* 133 */     Builder builder = new Builder(enabledFeatures);
/* 134 */     registerDefaults(builder);
/* 135 */     return builder.build();
/*     */   }
/*     */   
/*     */   public static void registerDefaults(Builder builder) {
/* 139 */     builder.registerPotionType(Items.POTION);
/* 140 */     builder.registerPotionType(Items.SPLASH_POTION);
/* 141 */     builder.registerPotionType(Items.LINGERING_POTION);
/* 142 */     builder.registerItemRecipe(Items.POTION, Items.GUNPOWDER, Items.SPLASH_POTION);
/* 143 */     builder.registerItemRecipe(Items.SPLASH_POTION, Items.DRAGON_BREATH, Items.LINGERING_POTION);
/* 144 */     builder.registerPotionRecipe(Potions.WATER, Items.GLOWSTONE_DUST, Potions.THICK);
/* 145 */     builder.registerPotionRecipe(Potions.WATER, Items.REDSTONE, Potions.MUNDANE);
/* 146 */     builder.registerPotionRecipe(Potions.WATER, Items.NETHER_WART, Potions.AWKWARD);
/* 147 */     builder.registerRecipes(Items.BREEZE_ROD, Potions.WIND_CHARGED);
/* 148 */     builder.registerRecipes(Items.SLIME_BLOCK, Potions.OOZING);
/* 149 */     builder.registerRecipes(Items.STONE, Potions.INFESTED);
/* 150 */     builder.registerRecipes(Items.COBWEB, Potions.WEAVING);
/* 151 */     builder.registerPotionRecipe(Potions.AWKWARD, Items.GOLDEN_CARROT, Potions.NIGHT_VISION);
/* 152 */     builder.registerPotionRecipe(Potions.NIGHT_VISION, Items.REDSTONE, Potions.LONG_NIGHT_VISION);
/* 153 */     builder.registerPotionRecipe(Potions.NIGHT_VISION, Items.FERMENTED_SPIDER_EYE, Potions.INVISIBILITY);
/* 154 */     builder.registerPotionRecipe(Potions.LONG_NIGHT_VISION, Items.FERMENTED_SPIDER_EYE, Potions.LONG_INVISIBILITY);
/* 155 */     builder.registerPotionRecipe(Potions.INVISIBILITY, Items.REDSTONE, Potions.LONG_INVISIBILITY);
/* 156 */     builder.registerRecipes(Items.MAGMA_CREAM, Potions.FIRE_RESISTANCE);
/* 157 */     builder.registerPotionRecipe(Potions.FIRE_RESISTANCE, Items.REDSTONE, Potions.LONG_FIRE_RESISTANCE);
/* 158 */     builder.registerRecipes(Items.RABBIT_FOOT, Potions.LEAPING);
/* 159 */     builder.registerPotionRecipe(Potions.LEAPING, Items.REDSTONE, Potions.LONG_LEAPING);
/* 160 */     builder.registerPotionRecipe(Potions.LEAPING, Items.GLOWSTONE_DUST, Potions.STRONG_LEAPING);
/* 161 */     builder.registerPotionRecipe(Potions.LEAPING, Items.FERMENTED_SPIDER_EYE, Potions.SLOWNESS);
/* 162 */     builder.registerPotionRecipe(Potions.LONG_LEAPING, Items.FERMENTED_SPIDER_EYE, Potions.LONG_SLOWNESS);
/* 163 */     builder.registerPotionRecipe(Potions.SLOWNESS, Items.REDSTONE, Potions.LONG_SLOWNESS);
/* 164 */     builder.registerPotionRecipe(Potions.SLOWNESS, Items.GLOWSTONE_DUST, Potions.STRONG_SLOWNESS);
/* 165 */     builder.registerPotionRecipe(Potions.AWKWARD, Items.TURTLE_HELMET, Potions.TURTLE_MASTER);
/* 166 */     builder.registerPotionRecipe(Potions.TURTLE_MASTER, Items.REDSTONE, Potions.LONG_TURTLE_MASTER);
/* 167 */     builder.registerPotionRecipe(Potions.TURTLE_MASTER, Items.GLOWSTONE_DUST, Potions.STRONG_TURTLE_MASTER);
/* 168 */     builder.registerPotionRecipe(Potions.SWIFTNESS, Items.FERMENTED_SPIDER_EYE, Potions.SLOWNESS);
/* 169 */     builder.registerPotionRecipe(Potions.LONG_SWIFTNESS, Items.FERMENTED_SPIDER_EYE, Potions.LONG_SLOWNESS);
/* 170 */     builder.registerRecipes(Items.SUGAR, Potions.SWIFTNESS);
/* 171 */     builder.registerPotionRecipe(Potions.SWIFTNESS, Items.REDSTONE, Potions.LONG_SWIFTNESS);
/* 172 */     builder.registerPotionRecipe(Potions.SWIFTNESS, Items.GLOWSTONE_DUST, Potions.STRONG_SWIFTNESS);
/* 173 */     builder.registerPotionRecipe(Potions.AWKWARD, Items.PUFFERFISH, Potions.WATER_BREATHING);
/* 174 */     builder.registerPotionRecipe(Potions.WATER_BREATHING, Items.REDSTONE, Potions.LONG_WATER_BREATHING);
/* 175 */     builder.registerRecipes(Items.GLISTERING_MELON_SLICE, Potions.HEALING);
/* 176 */     builder.registerPotionRecipe(Potions.HEALING, Items.GLOWSTONE_DUST, Potions.STRONG_HEALING);
/* 177 */     builder.registerPotionRecipe(Potions.HEALING, Items.FERMENTED_SPIDER_EYE, Potions.HARMING);
/* 178 */     builder.registerPotionRecipe(Potions.STRONG_HEALING, Items.FERMENTED_SPIDER_EYE, Potions.STRONG_HARMING);
/* 179 */     builder.registerPotionRecipe(Potions.HARMING, Items.GLOWSTONE_DUST, Potions.STRONG_HARMING);
/* 180 */     builder.registerPotionRecipe(Potions.POISON, Items.FERMENTED_SPIDER_EYE, Potions.HARMING);
/* 181 */     builder.registerPotionRecipe(Potions.LONG_POISON, Items.FERMENTED_SPIDER_EYE, Potions.HARMING);
/* 182 */     builder.registerPotionRecipe(Potions.STRONG_POISON, Items.FERMENTED_SPIDER_EYE, Potions.STRONG_HARMING);
/* 183 */     builder.registerRecipes(Items.SPIDER_EYE, Potions.POISON);
/* 184 */     builder.registerPotionRecipe(Potions.POISON, Items.REDSTONE, Potions.LONG_POISON);
/* 185 */     builder.registerPotionRecipe(Potions.POISON, Items.GLOWSTONE_DUST, Potions.STRONG_POISON);
/* 186 */     builder.registerRecipes(Items.GHAST_TEAR, Potions.REGENERATION);
/* 187 */     builder.registerPotionRecipe(Potions.REGENERATION, Items.REDSTONE, Potions.LONG_REGENERATION);
/* 188 */     builder.registerPotionRecipe(Potions.REGENERATION, Items.GLOWSTONE_DUST, Potions.STRONG_REGENERATION);
/* 189 */     builder.registerRecipes(Items.BLAZE_POWDER, Potions.STRENGTH);
/* 190 */     builder.registerPotionRecipe(Potions.STRENGTH, Items.REDSTONE, Potions.LONG_STRENGTH);
/* 191 */     builder.registerPotionRecipe(Potions.STRENGTH, Items.GLOWSTONE_DUST, Potions.STRONG_STRENGTH);
/* 192 */     builder.registerPotionRecipe(Potions.WATER, Items.FERMENTED_SPIDER_EYE, Potions.WEAKNESS);
/* 193 */     builder.registerPotionRecipe(Potions.WEAKNESS, Items.REDSTONE, Potions.LONG_WEAKNESS);
/* 194 */     builder.registerPotionRecipe(Potions.AWKWARD, Items.PHANTOM_MEMBRANE, Potions.SLOW_FALLING);
/* 195 */     builder.registerPotionRecipe(Potions.SLOW_FALLING, Items.REDSTONE, Potions.LONG_SLOW_FALLING);
/*     */   }
/*     */   
/*     */   public static class Builder implements FabricBrewingRecipeRegistryBuilder {
/*     */     private final List<Ingredient> potionTypes;
/*     */     private final List<BrewingRecipeRegistry.Recipe<Potion>> potionRecipes;
/*     */     private final List<BrewingRecipeRegistry.Recipe<Item>> itemRecipes;
/*     */     private final FeatureSet enabledFeatures;
/*     */     
/*     */     public Builder(FeatureSet enabledFeatures) {
/* 205 */       this.potionTypes = new ArrayList<>(); this.potionRecipes = new ArrayList<>(); this.itemRecipes = new ArrayList<>(); this.enabledFeatures = enabledFeatures;
/*     */     }
/*     */     
/*     */     private static void assertPotion(Item potionType) {
/* 209 */       if (!(potionType instanceof net.minecraft.item.PotionItem)) {
/* 210 */         throw new IllegalArgumentException("Expected a potion, got: " + String.valueOf(Registries.ITEM.getId(potionType)));
/*     */       }
/*     */     }
/*     */     
/*     */     public void registerItemRecipe(Item input, Item ingredient, Item output) {
/* 215 */       if (!input.isEnabled(this.enabledFeatures) || !ingredient.isEnabled(this.enabledFeatures) || !output.isEnabled(this.enabledFeatures))
/* 216 */         return;  assertPotion(input);
/* 217 */       assertPotion(output);
/* 218 */       this.itemRecipes.add(new BrewingRecipeRegistry.Recipe<>((RegistryEntry<Item>)input.getRegistryEntry(), Ingredient.ofItem((ItemConvertible)ingredient), (RegistryEntry<Item>)output.getRegistryEntry()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void registerPotionType(Item item) {
/* 223 */       if (!item.isEnabled(this.enabledFeatures))
/* 224 */         return;  assertPotion(item);
/* 225 */       this.potionTypes.add(Ingredient.ofItem((ItemConvertible)item));
/*     */     }
/*     */ 
/*     */     
/*     */     public void registerPotionRecipe(RegistryEntry<Potion> input, Item ingredient, RegistryEntry<Potion> output) {
/* 230 */       if (((Potion)input.value()).isEnabled(this.enabledFeatures) && ingredient.isEnabled(this.enabledFeatures) && ((Potion)output.value()).isEnabled(this.enabledFeatures)) {
/* 231 */         this.potionRecipes.add(new BrewingRecipeRegistry.Recipe<>(input, Ingredient.ofItem((ItemConvertible)ingredient), output));
/*     */       }
/*     */     }
/*     */     
/*     */     public void registerRecipes(Item ingredient, RegistryEntry<Potion> potion) {
/* 236 */       if (((Potion)potion.value()).isEnabled(this.enabledFeatures)) {
/* 237 */         registerPotionRecipe(Potions.WATER, ingredient, Potions.MUNDANE);
/* 238 */         registerPotionRecipe(Potions.AWKWARD, ingredient, potion);
/*     */       } 
/*     */     }
/*     */     
/*     */     public BrewingRecipeRegistry build() {
/* 243 */       return new BrewingRecipeRegistry(List.copyOf(this.potionTypes), List.copyOf(this.potionRecipes), List.copyOf(this.itemRecipes)); } } private static final class Recipe<T> extends Record { final RegistryEntry<T> from; final Ingredient ingredient; final RegistryEntry<T> to; Recipe(RegistryEntry<T> registryEntry, Ingredient ingredient, RegistryEntry<T> registryEntry2) { this.from = registryEntry; this.ingredient = ingredient; this.to = registryEntry2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #243	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 243 */       //   0	7	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe<TT;>; } public RegistryEntry<T> from() { return this.from; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #243	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe<TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #243	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 243 */       //   0	8	0	this	Lnet/minecraft/recipe/BrewingRecipeRegistry$Recipe<TT;>; } public Ingredient ingredient() { return this.ingredient; } public RegistryEntry<T> to() { return this.to; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\BrewingRecipeRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */