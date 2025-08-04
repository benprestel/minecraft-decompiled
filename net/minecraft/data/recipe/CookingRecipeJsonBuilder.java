/*     */ package net.minecraft.data.recipe;
/*     */ 
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.advancement.AdvancementRequirements;
/*     */ import net.minecraft.advancement.AdvancementRewards;
/*     */ import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.AbstractCookingRecipe;
/*     */ import net.minecraft.recipe.Ingredient;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.RecipeSerializer;
/*     */ import net.minecraft.recipe.book.CookingRecipeCategory;
/*     */ import net.minecraft.recipe.book.RecipeCategory;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class CookingRecipeJsonBuilder
/*     */   implements CraftingRecipeJsonBuilder
/*     */ {
/*     */   private final RecipeCategory category;
/*     */   private final CookingRecipeCategory cookingCategory;
/*     */   private final Item output;
/*     */   private final Ingredient input;
/*     */   private final float experience;
/*     */   private final int cookingTime;
/*     */   private final Map<String, AdvancementCriterion<?>> criteria;
/*     */   @Nullable
/*     */   private String group;
/*     */   private final AbstractCookingRecipe.RecipeFactory<?> recipeFactory;
/*     */   
/*     */   private CookingRecipeJsonBuilder(RecipeCategory category, CookingRecipeCategory cookingCategory, ItemConvertible output, Ingredient input, float experience, int cookingTime, AbstractCookingRecipe.RecipeFactory<?> recipeFactory) {
/*  50 */     this.criteria = new LinkedHashMap<>(); this.category = category;
/*  51 */     this.cookingCategory = cookingCategory;
/*  52 */     this.output = output.asItem();
/*  53 */     this.input = input;
/*  54 */     this.experience = experience;
/*  55 */     this.cookingTime = cookingTime;
/*  56 */     this.recipeFactory = recipeFactory;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends AbstractCookingRecipe> CookingRecipeJsonBuilder create(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory) {
/*  68 */     return new CookingRecipeJsonBuilder(category, getCookingRecipeCategory(serializer, output), output, input, experience, cookingTime, recipeFactory);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static CookingRecipeJsonBuilder createCampfireCooking(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) {
/*  74 */     return new CookingRecipeJsonBuilder(category, CookingRecipeCategory.FOOD, output, input, experience, cookingTime, net.minecraft.recipe.CampfireCookingRecipe::new);
/*     */   }
/*     */   
/*     */   public static CookingRecipeJsonBuilder createBlasting(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) {
/*  78 */     return new CookingRecipeJsonBuilder(category, getBlastingRecipeCategory(output), output, input, experience, cookingTime, net.minecraft.recipe.BlastingRecipe::new);
/*     */   }
/*     */   
/*     */   public static CookingRecipeJsonBuilder createSmelting(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) {
/*  82 */     return new CookingRecipeJsonBuilder(category, getSmeltingRecipeCategory(output), output, input, experience, cookingTime, net.minecraft.recipe.SmeltingRecipe::new);
/*     */   }
/*     */   
/*     */   public static CookingRecipeJsonBuilder createSmoking(Ingredient input, RecipeCategory category, ItemConvertible output, float experience, int cookingTime) {
/*  86 */     return new CookingRecipeJsonBuilder(category, CookingRecipeCategory.FOOD, output, input, experience, cookingTime, net.minecraft.recipe.SmokingRecipe::new);
/*     */   }
/*     */   
/*     */   public CookingRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) {
/*  90 */     this.criteria.put(string, advancementCriterion);
/*  91 */     return this;
/*     */   }
/*     */   
/*     */   public CookingRecipeJsonBuilder group(@Nullable String string) {
/*  95 */     this.group = string;
/*  96 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Item getOutputItem() {
/* 101 */     return this.output;
/*     */   }
/*     */ 
/*     */   
/*     */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 106 */     validate(recipeKey);
/*     */ 
/*     */ 
/*     */     
/* 110 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 111 */     Objects.requireNonNull(builder); this.criteria.forEach(builder::criterion);
/*     */     
/* 113 */     AbstractCookingRecipe abstractCookingRecipe = this.recipeFactory.create(Objects.<String>requireNonNullElse(this.group, ""), this.cookingCategory, this.input, new ItemStack((ItemConvertible)this.output), this.experience, this.cookingTime);
/* 114 */     exporter.accept(recipeKey, (Recipe<?>)abstractCookingRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*     */   }
/*     */   
/*     */   private static CookingRecipeCategory getSmeltingRecipeCategory(ItemConvertible output) {
/* 118 */     if (output.asItem().getComponents().contains(DataComponentTypes.FOOD)) {
/* 119 */       return CookingRecipeCategory.FOOD;
/*     */     }
/* 121 */     return (output.asItem() instanceof net.minecraft.item.BlockItem) ? CookingRecipeCategory.BLOCKS : CookingRecipeCategory.MISC;
/*     */   }
/*     */ 
/*     */   
/*     */   private static CookingRecipeCategory getBlastingRecipeCategory(ItemConvertible output) {
/* 126 */     return (output.asItem() instanceof net.minecraft.item.BlockItem) ? CookingRecipeCategory.BLOCKS : CookingRecipeCategory.MISC;
/*     */   }
/*     */   
/*     */   private static CookingRecipeCategory getCookingRecipeCategory(RecipeSerializer<? extends AbstractCookingRecipe> serializer, ItemConvertible output) {
/* 130 */     if (serializer == RecipeSerializer.SMELTING)
/* 131 */       return getSmeltingRecipeCategory(output); 
/* 132 */     if (serializer == RecipeSerializer.BLASTING)
/* 133 */       return getBlastingRecipeCategory(output); 
/* 134 */     if (serializer == RecipeSerializer.SMOKING || serializer == RecipeSerializer.CAMPFIRE_COOKING)
/*     */     {
/*     */       
/* 137 */       return CookingRecipeCategory.FOOD; } 
/*     */     throw new IllegalStateException("Unknown cooking recipe type");
/*     */   }
/*     */   
/*     */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 142 */     if (this.criteria.isEmpty())
/* 143 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\CookingRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */