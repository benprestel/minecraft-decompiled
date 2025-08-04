/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface RecipeType<T extends Recipe<?>>
/*    */ {
/*    */   public static final RecipeType<CraftingRecipe> CRAFTING = register("crafting");
/*    */   public static final RecipeType<SmeltingRecipe> SMELTING = register("smelting");
/*    */   public static final RecipeType<BlastingRecipe> BLASTING = register("blasting");
/*    */   public static final RecipeType<SmokingRecipe> SMOKING = register("smoking");
/*    */   public static final RecipeType<CampfireCookingRecipe> CAMPFIRE_COOKING = register("campfire_cooking");
/*    */   public static final RecipeType<StonecuttingRecipe> STONECUTTING = register("stonecutting");
/*    */   public static final RecipeType<SmithingRecipe> SMITHING = register("smithing");
/*    */   
/*    */   static <T extends Recipe<?>> RecipeType<T> register(String id) {
/* 23 */     return (RecipeType<T>)Registry.register(Registries.RECIPE_TYPE, Identifier.ofVanilla(id), new RecipeType<T>(id) {
/*    */           public String toString() {
/* 25 */             return this.field_17550;
/*    */           }
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */