/*    */ package net.minecraft.recipe;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.type.DyedColorComponent;
/*    */ import net.minecraft.item.DyeItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.tag.ItemTags;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ArmorDyeRecipe extends SpecialCraftingRecipe {
/*    */   public ArmorDyeRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 16 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 20 */     if (craftingRecipeInput.getStackCount() < 2) {
/* 21 */       return false;
/*    */     }
/* 23 */     boolean bl = false;
/* 24 */     boolean bl2 = false;
/*    */     
/* 26 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 27 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/* 28 */       if (!itemStack.isEmpty())
/* 29 */         if (itemStack.isIn(ItemTags.DYEABLE)) {
/* 30 */           if (bl) {
/* 31 */             return false;
/*    */           }
/*    */           
/* 34 */           bl = true;
/*    */         }
/* 36 */         else if (itemStack.getItem() instanceof DyeItem) {
/*    */ 
/*    */ 
/*    */           
/* 40 */           bl2 = true;
/*    */         } else {
/*    */           return false;
/*    */         }  
/*    */     } 
/* 45 */     return (bl2 && bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 50 */     List<DyeItem> list = new ArrayList<>();
/* 51 */     ItemStack itemStack = ItemStack.EMPTY;
/*    */     
/* 53 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 54 */       ItemStack itemStack2 = craftingRecipeInput.getStackInSlot(i);
/* 55 */       if (!itemStack2.isEmpty())
/* 56 */         if (itemStack2.isIn(ItemTags.DYEABLE)) {
/* 57 */           if (!itemStack.isEmpty()) {
/* 58 */             return ItemStack.EMPTY;
/*    */           }
/*    */           
/* 61 */           itemStack = itemStack2.copy();
/*    */         } else {
/* 63 */           Item item = itemStack2.getItem(); if (item instanceof DyeItem) { DyeItem dyeItem = (DyeItem)item;
/*    */ 
/*    */ 
/*    */             
/* 67 */             list.add(dyeItem); }
/*    */           else
/*    */           { return ItemStack.EMPTY; }
/*    */         
/*    */         }  
/* 72 */     }  return (itemStack.isEmpty() || list.isEmpty()) ? ItemStack.EMPTY : DyedColorComponent.setColor(itemStack, list);
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<ArmorDyeRecipe> getSerializer() {
/* 77 */     return RecipeSerializer.ARMOR_DYE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ArmorDyeRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */