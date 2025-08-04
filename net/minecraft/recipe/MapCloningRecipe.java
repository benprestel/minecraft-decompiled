/*    */ package net.minecraft.recipe;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MapCloningRecipe extends SpecialCraftingRecipe {
/*    */   public MapCloningRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 13 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 17 */     if (craftingRecipeInput.getStackCount() < 2) {
/* 18 */       return false;
/*    */     }
/* 20 */     boolean bl = false;
/* 21 */     boolean bl2 = false;
/*    */     
/* 23 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 24 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/* 25 */       if (!itemStack.isEmpty())
/* 26 */         if (itemStack.contains(DataComponentTypes.MAP_ID)) {
/* 27 */           if (bl2) {
/* 28 */             return false;
/*    */           }
/*    */           
/* 31 */           bl2 = true;
/*    */         }
/* 33 */         else if (itemStack.isOf(Items.MAP)) {
/*    */ 
/*    */ 
/*    */           
/* 37 */           bl = true;
/*    */         } else {
/*    */           return false;
/*    */         }  
/*    */     } 
/* 42 */     return (bl2 && bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 47 */     int i = 0;
/* 48 */     ItemStack itemStack = ItemStack.EMPTY;
/*    */     
/* 50 */     for (int j = 0; j < craftingRecipeInput.size(); j++) {
/* 51 */       ItemStack itemStack2 = craftingRecipeInput.getStackInSlot(j);
/* 52 */       if (!itemStack2.isEmpty())
/* 53 */         if (itemStack2.contains(DataComponentTypes.MAP_ID)) {
/* 54 */           if (!itemStack.isEmpty()) {
/* 55 */             return ItemStack.EMPTY;
/*    */           }
/*    */           
/* 58 */           itemStack = itemStack2;
/*    */         }
/* 60 */         else if (itemStack2.isOf(Items.MAP)) {
/*    */ 
/*    */ 
/*    */           
/* 64 */           i++;
/*    */         } else {
/*    */           return ItemStack.EMPTY;
/*    */         }  
/*    */     } 
/* 69 */     return (itemStack.isEmpty() || i < 1) ? ItemStack.EMPTY : itemStack.copyWithCount(i + 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<MapCloningRecipe> getSerializer() {
/* 74 */     return RecipeSerializer.MAP_CLONING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\MapCloningRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */