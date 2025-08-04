/*    */ package net.minecraft.recipe;
/*    */ import net.minecraft.block.entity.DecoratedPotBlockEntity;
/*    */ import net.minecraft.block.entity.Sherds;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.ItemTags;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class CraftingDecoratedPotRecipe extends SpecialCraftingRecipe {
/*    */   public CraftingDecoratedPotRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 14 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   private static ItemStack getBack(CraftingRecipeInput input) {
/* 18 */     return input.getStackInSlot(1, 0);
/*    */   }
/*    */   
/*    */   private static ItemStack getLeft(CraftingRecipeInput input) {
/* 22 */     return input.getStackInSlot(0, 1);
/*    */   }
/*    */   
/*    */   private static ItemStack getRight(CraftingRecipeInput input) {
/* 26 */     return input.getStackInSlot(2, 1);
/*    */   }
/*    */   
/*    */   private static ItemStack getFront(CraftingRecipeInput input) {
/* 30 */     return input.getStackInSlot(1, 2);
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 34 */     if (craftingRecipeInput.getWidth() != 3 || craftingRecipeInput.getHeight() != 3 || craftingRecipeInput.getStackCount() != 4)
/*    */     {
/*    */ 
/*    */ 
/*    */       
/* 39 */       return false;
/*    */     }
/*    */     return (getBack(craftingRecipeInput).isIn(ItemTags.DECORATED_POT_INGREDIENTS) && getLeft(craftingRecipeInput).isIn(ItemTags.DECORATED_POT_INGREDIENTS) && getRight(craftingRecipeInput).isIn(ItemTags.DECORATED_POT_INGREDIENTS) && getFront(craftingRecipeInput).isIn(ItemTags.DECORATED_POT_INGREDIENTS));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 47 */     Sherds sherds = new Sherds(getBack(craftingRecipeInput).getItem(), getLeft(craftingRecipeInput).getItem(), getRight(craftingRecipeInput).getItem(), getFront(craftingRecipeInput).getItem());
/*    */     
/* 49 */     return DecoratedPotBlockEntity.getStackWith(sherds);
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<CraftingDecoratedPotRecipe> getSerializer() {
/* 54 */     return RecipeSerializer.CRAFTING_DECORATED_POT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\CraftingDecoratedPotRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */