/*    */ package net.minecraft.recipe;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.BannerPatternsComponent;
/*    */ import net.minecraft.item.BannerItem;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ShieldDecorationRecipe extends SpecialCraftingRecipe {
/*    */   public ShieldDecorationRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 15 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 19 */     if (craftingRecipeInput.getStackCount() != 2) {
/* 20 */       return false;
/*    */     }
/* 22 */     boolean bl = false;
/* 23 */     boolean bl2 = false;
/*    */     
/* 25 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 26 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/* 27 */       if (!itemStack.isEmpty())
/* 28 */         if (itemStack.getItem() instanceof BannerItem) {
/* 29 */           if (bl2) {
/* 30 */             return false;
/*    */           }
/*    */           
/* 33 */           bl2 = true;
/*    */         }
/* 35 */         else if (itemStack.isOf(Items.SHIELD)) {
/*    */ 
/*    */ 
/*    */           
/* 39 */           if (bl) {
/* 40 */             return false;
/*    */           }
/*    */           
/* 43 */           BannerPatternsComponent bannerPatternsComponent = (BannerPatternsComponent)itemStack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT);
/* 44 */           if (!bannerPatternsComponent.layers().isEmpty()) {
/* 45 */             return false;
/*    */           }
/*    */           
/* 48 */           bl = true;
/*    */         } else {
/*    */           return false;
/*    */         }  
/*    */     } 
/* 53 */     return (bl && bl2);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 58 */     ItemStack itemStack = ItemStack.EMPTY;
/* 59 */     ItemStack itemStack2 = ItemStack.EMPTY;
/*    */     
/* 61 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 62 */       ItemStack itemStack3 = craftingRecipeInput.getStackInSlot(i);
/* 63 */       if (!itemStack3.isEmpty()) {
/* 64 */         if (itemStack3.getItem() instanceof BannerItem) {
/* 65 */           itemStack = itemStack3;
/* 66 */         } else if (itemStack3.isOf(Items.SHIELD)) {
/* 67 */           itemStack2 = itemStack3.copy();
/*    */         } 
/*    */       }
/*    */     } 
/*    */     
/* 72 */     if (itemStack2.isEmpty()) {
/* 73 */       return itemStack2;
/*    */     }
/* 75 */     itemStack2.set(DataComponentTypes.BANNER_PATTERNS, itemStack.get(DataComponentTypes.BANNER_PATTERNS));
/* 76 */     itemStack2.set(DataComponentTypes.BASE_COLOR, ((BannerItem)itemStack.getItem()).getColor());
/* 77 */     return itemStack2;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeSerializer<ShieldDecorationRecipe> getSerializer() {
/* 83 */     return RecipeSerializer.SHIELD_DECORATION;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\ShieldDecorationRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */