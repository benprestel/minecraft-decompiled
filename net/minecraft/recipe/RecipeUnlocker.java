/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.world.GameRules;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface RecipeUnlocker {
/*    */   void setLastRecipe(@Nullable RecipeEntry<?> paramRecipeEntry);
/*    */   
/*    */   @Nullable
/*    */   RecipeEntry<?> getLastRecipe();
/*    */   
/*    */   default void unlockLastRecipe(PlayerEntity player, List<ItemStack> ingredients) {
/* 18 */     RecipeEntry<?> recipeEntry = getLastRecipe();
/* 19 */     if (recipeEntry != null) {
/* 20 */       player.onRecipeCrafted(recipeEntry, ingredients);
/* 21 */       if (!recipeEntry.value().isIgnoredInRecipeBook()) {
/* 22 */         player.unlockRecipes(Collections.singleton(recipeEntry));
/* 23 */         setLastRecipe(null);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   default boolean shouldCraftRecipe(ServerPlayerEntity player, RecipeEntry<?> recipe) {
/* 29 */     if (recipe.value().isIgnoredInRecipeBook() || !player.getWorld().getGameRules().getBoolean(GameRules.DO_LIMITED_CRAFTING) || player.getRecipeBook().isUnlocked(recipe.id()))
/*    */     
/*    */     { 
/*    */ 
/*    */       
/* 34 */       setLastRecipe(recipe);
/* 35 */       return true; }  return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeUnlocker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */