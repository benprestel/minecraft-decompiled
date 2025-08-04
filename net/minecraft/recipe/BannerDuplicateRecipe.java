/*     */ package net.minecraft.recipe;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BannerPatternsComponent;
/*     */ import net.minecraft.item.BannerItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class BannerDuplicateRecipe extends SpecialCraftingRecipe {
/*     */   public BannerDuplicateRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/*  16 */     super(craftingRecipeCategory);
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  20 */     if (craftingRecipeInput.getStackCount() != 2) {
/*  21 */       return false;
/*     */     }
/*  23 */     DyeColor dyeColor = null;
/*  24 */     boolean bl = false;
/*  25 */     boolean bl2 = false;
/*     */     
/*  27 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  28 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  29 */       if (!itemStack.isEmpty()) {
/*  30 */         Item item = itemStack.getItem(); if (item instanceof BannerItem) { BannerItem bannerItem = (BannerItem)item;
/*     */ 
/*     */ 
/*     */           
/*  34 */           if (dyeColor == null) {
/*  35 */             dyeColor = bannerItem.getColor();
/*  36 */           } else if (dyeColor != bannerItem.getColor()) {
/*  37 */             return false;
/*     */           }  }
/*     */         else { return false; }
/*  40 */          int j = ((BannerPatternsComponent)itemStack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT)).layers().size();
/*  41 */         if (j > 6) {
/*  42 */           return false;
/*     */         }
/*     */         
/*  45 */         if (j > 0) {
/*  46 */           if (bl2) {
/*  47 */             return false;
/*     */           }
/*     */           
/*  50 */           bl2 = true;
/*     */         } else {
/*  52 */           if (bl) {
/*  53 */             return false;
/*     */           }
/*     */           
/*  56 */           bl = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  61 */     return (bl2 && bl);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  66 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  67 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  68 */       if (!itemStack.isEmpty()) {
/*  69 */         int j = ((BannerPatternsComponent)itemStack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT)).layers().size();
/*  70 */         if (j > 0 && j <= 6) {
/*  71 */           return itemStack.copyWithCount(1);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  76 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input) {
/*  81 */     DefaultedList<ItemStack> defaultedList = DefaultedList.ofSize(input.size(), ItemStack.EMPTY);
/*     */     
/*  83 */     for (int i = 0; i < defaultedList.size(); i++) {
/*  84 */       ItemStack itemStack = input.getStackInSlot(i);
/*  85 */       if (!itemStack.isEmpty()) {
/*  86 */         ItemStack itemStack2 = itemStack.getItem().getRecipeRemainder();
/*  87 */         if (!itemStack2.isEmpty()) {
/*  88 */           defaultedList.set(i, itemStack2);
/*  89 */         } else if (!((BannerPatternsComponent)itemStack.getOrDefault(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT)).layers().isEmpty()) {
/*  90 */           defaultedList.set(i, itemStack.copyWithCount(1));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  95 */     return defaultedList;
/*     */   }
/*     */ 
/*     */   
/*     */   public RecipeSerializer<BannerDuplicateRecipe> getSerializer() {
/* 100 */     return RecipeSerializer.BANNER_DUPLICATE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\BannerDuplicateRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */