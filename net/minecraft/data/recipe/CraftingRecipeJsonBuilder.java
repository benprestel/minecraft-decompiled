/*    */ package net.minecraft.data.recipe;
/*    */ 
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.book.RecipeCategory;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface CraftingRecipeJsonBuilder {
/*    */   public static final Identifier ROOT = Identifier.ofVanilla("recipes/root");
/*    */   
/*    */   CraftingRecipeJsonBuilder criterion(String paramString, AdvancementCriterion<?> paramAdvancementCriterion);
/*    */   
/*    */   CraftingRecipeJsonBuilder group(@Nullable String paramString);
/*    */   
/*    */   Item getOutputItem();
/*    */   
/*    */   void offerTo(RecipeExporter paramRecipeExporter, RegistryKey<Recipe<?>> paramRegistryKey);
/*    */   
/*    */   default void offerTo(RecipeExporter exporter) {
/* 27 */     offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, getItemId((ItemConvertible)getOutputItem())));
/*    */   }
/*    */   
/*    */   default void offerTo(RecipeExporter exporter, String recipePath) {
/* 31 */     Identifier identifier = getItemId((ItemConvertible)getOutputItem());
/* 32 */     Identifier identifier2 = Identifier.of(recipePath);
/* 33 */     if (identifier2.equals(identifier)) {
/* 34 */       throw new IllegalStateException("Recipe " + recipePath + " should remove its 'save' argument as it is equal to default one");
/*    */     }
/* 36 */     offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, identifier2));
/*    */   }
/*    */ 
/*    */   
/*    */   static Identifier getItemId(ItemConvertible item) {
/* 41 */     return Registries.ITEM.getId(item.asItem());
/*    */   }
/*    */   
/*    */   static CraftingRecipeCategory toCraftingCategory(RecipeCategory category) {
/* 45 */     switch (null.field_47503[category.ordinal()]) { case 1: case 2: case 3: case 4:  }  return 
/*    */ 
/*    */ 
/*    */       
/* 49 */       CraftingRecipeCategory.MISC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\CraftingRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */