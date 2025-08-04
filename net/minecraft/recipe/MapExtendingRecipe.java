/*    */ package net.minecraft.recipe;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.MapPostProcessingComponent;
/*    */ import net.minecraft.item.FilledMapItem;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.item.map.MapState;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MapExtendingRecipe extends ShapedRecipe {
/*    */   public MapExtendingRecipe(CraftingRecipeCategory category) {
/* 17 */     super("", category, 
/*    */ 
/*    */         
/* 20 */         RawShapedRecipe.create(Map.of(Character.valueOf('#'), Ingredient.ofItem((ItemConvertible)Items.PAPER), Character.valueOf('x'), Ingredient.ofItem((ItemConvertible)Items.FILLED_MAP)), new String[] { "###", "#x#", "###" }), new ItemStack((ItemConvertible)Items.MAP));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 27 */     if (!super.matches(craftingRecipeInput, world)) {
/* 28 */       return false;
/*    */     }
/* 30 */     ItemStack itemStack = findFilledMap(craftingRecipeInput);
/* 31 */     if (itemStack.isEmpty()) {
/* 32 */       return false;
/*    */     }
/* 34 */     MapState mapState = FilledMapItem.getMapState(itemStack, world);
/* 35 */     if (mapState == null) {
/* 36 */       return false;
/*    */     }
/* 38 */     return mapState.hasExplorationMapDecoration() ? false : ((mapState.scale < 4));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 46 */     ItemStack itemStack = findFilledMap(craftingRecipeInput).copyWithCount(1);
/* 47 */     itemStack.set(DataComponentTypes.MAP_POST_PROCESSING, MapPostProcessingComponent.SCALE);
/* 48 */     return itemStack;
/*    */   }
/*    */   
/*    */   private static ItemStack findFilledMap(CraftingRecipeInput input) {
/* 52 */     for (int i = 0; i < input.size(); i++) {
/* 53 */       ItemStack itemStack = input.getStackInSlot(i);
/* 54 */       if (itemStack.contains(DataComponentTypes.MAP_ID)) {
/* 55 */         return itemStack;
/*    */       }
/*    */     } 
/*    */     
/* 59 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isIgnoredInRecipeBook() {
/* 64 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<MapExtendingRecipe> getSerializer() {
/* 69 */     return RecipeSerializer.MAP_EXTENDING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\MapExtendingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */