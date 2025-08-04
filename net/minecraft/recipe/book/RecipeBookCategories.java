/*    */ package net.minecraft.recipe.book;
/*    */ 
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class RecipeBookCategories {
/*    */   public static final RecipeBookCategory CRAFTING_BUILDING_BLOCKS = register("crafting_building_blocks");
/*    */   public static final RecipeBookCategory CRAFTING_REDSTONE = register("crafting_redstone");
/*    */   public static final RecipeBookCategory CRAFTING_EQUIPMENT = register("crafting_equipment");
/*    */   public static final RecipeBookCategory CRAFTING_MISC = register("crafting_misc");
/*    */   public static final RecipeBookCategory FURNACE_FOOD = register("furnace_food");
/*    */   public static final RecipeBookCategory FURNACE_BLOCKS = register("furnace_blocks");
/*    */   public static final RecipeBookCategory FURNACE_MISC = register("furnace_misc");
/*    */   public static final RecipeBookCategory BLAST_FURNACE_BLOCKS = register("blast_furnace_blocks");
/*    */   public static final RecipeBookCategory BLAST_FURNACE_MISC = register("blast_furnace_misc");
/*    */   public static final RecipeBookCategory SMOKER_FOOD = register("smoker_food");
/*    */   public static final RecipeBookCategory STONECUTTER = register("stonecutter");
/*    */   public static final RecipeBookCategory SMITHING = register("smithing");
/*    */   public static final RecipeBookCategory CAMPFIRE = register("campfire");
/*    */   
/*    */   private static RecipeBookCategory register(String id) {
/* 22 */     return (RecipeBookCategory)Registry.register(Registries.RECIPE_BOOK_CATEGORY, id, new RecipeBookCategory());
/*    */   }
/*    */   
/*    */   public static RecipeBookCategory registerAndGetDefault(Registry<RecipeBookCategory> registry) {
/* 26 */     return CAMPFIRE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\RecipeBookCategories.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */