/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.item.DyeItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FireworkStarFadeRecipe extends SpecialCraftingRecipe {
/*    */   public FireworkStarFadeRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 19 */     super(craftingRecipeCategory);
/*    */   }
/*    */   private static final Ingredient INPUT_STAR = Ingredient.ofItem((ItemConvertible)Items.FIREWORK_STAR);
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 23 */     if (craftingRecipeInput.getStackCount() < 2) {
/* 24 */       return false;
/*    */     }
/* 26 */     boolean bl = false;
/* 27 */     boolean bl2 = false;
/*    */     
/* 29 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 30 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/* 31 */       if (!itemStack.isEmpty())
/* 32 */         if (itemStack.getItem() instanceof DyeItem) {
/* 33 */           bl = true;
/*    */         }
/* 35 */         else if (INPUT_STAR.test(itemStack)) {
/*    */ 
/*    */ 
/*    */           
/* 39 */           if (bl2) {
/* 40 */             return false;
/*    */           }
/*    */           
/* 43 */           bl2 = true;
/*    */         } else {
/*    */           return false;
/*    */         }  
/*    */     } 
/* 48 */     return (bl2 && bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 53 */     IntArrayList intArrayList = new IntArrayList();
/* 54 */     ItemStack itemStack = null;
/*    */     
/* 56 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 57 */       ItemStack itemStack2 = craftingRecipeInput.getStackInSlot(i);
/* 58 */       Item item = itemStack2.getItem(); if (item instanceof DyeItem) { DyeItem dyeItem = (DyeItem)item;
/* 59 */         intArrayList.add(dyeItem.getColor().getFireworkColor()); }
/* 60 */       else if (INPUT_STAR.test(itemStack2))
/* 61 */       { itemStack = itemStack2.copyWithCount(1); }
/*    */     
/*    */     } 
/*    */     
/* 65 */     if (itemStack == null || intArrayList.isEmpty())
/*    */     {
/*    */ 
/*    */       
/* 69 */       return ItemStack.EMPTY; } 
/*    */     itemStack.apply(DataComponentTypes.FIREWORK_EXPLOSION, FireworkExplosionComponent.DEFAULT, intArrayList, FireworkExplosionComponent::withFadeColors);
/*    */     return itemStack;
/*    */   }
/*    */   
/*    */   public RecipeSerializer<FireworkStarFadeRecipe> getSerializer() {
/* 75 */     return RecipeSerializer.FIREWORK_STAR_FADE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\FireworkStarFadeRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */