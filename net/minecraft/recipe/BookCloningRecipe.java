/*     */ package net.minecraft.recipe;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.WrittenBookContentComponent;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.recipe.input.RecipeInput;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class BookCloningRecipe extends SpecialCraftingRecipe {
/*     */   public BookCloningRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/*  15 */     super(craftingRecipeCategory);
/*     */   }
/*     */   
/*     */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/*  19 */     if (craftingRecipeInput.getStackCount() < 2) {
/*  20 */       return false;
/*     */     }
/*  22 */     boolean bl = false;
/*  23 */     boolean bl2 = false;
/*     */     
/*  25 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/*  26 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(i);
/*  27 */       if (!itemStack.isEmpty())
/*  28 */         if (itemStack.contains(DataComponentTypes.WRITTEN_BOOK_CONTENT)) {
/*  29 */           if (bl2) {
/*  30 */             return false;
/*     */           }
/*     */           
/*  33 */           bl2 = true;
/*     */         }
/*  35 */         else if (itemStack.isIn(ItemTags.BOOK_CLONING_TARGET)) {
/*     */ 
/*     */ 
/*     */           
/*  39 */           bl = true;
/*     */         } else {
/*     */           return false;
/*     */         }  
/*     */     } 
/*  44 */     return (bl2 && bl);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/*  49 */     int i = 0;
/*  50 */     ItemStack itemStack = ItemStack.EMPTY;
/*     */     
/*  52 */     for (int j = 0; j < craftingRecipeInput.size(); j++) {
/*  53 */       ItemStack itemStack2 = craftingRecipeInput.getStackInSlot(j);
/*  54 */       if (!itemStack2.isEmpty())
/*  55 */         if (itemStack2.contains(DataComponentTypes.WRITTEN_BOOK_CONTENT)) {
/*  56 */           if (!itemStack.isEmpty()) {
/*  57 */             return ItemStack.EMPTY;
/*     */           }
/*     */           
/*  60 */           itemStack = itemStack2;
/*     */         }
/*  62 */         else if (itemStack2.isIn(ItemTags.BOOK_CLONING_TARGET)) {
/*     */ 
/*     */ 
/*     */           
/*  66 */           i++;
/*     */         } else {
/*     */           return ItemStack.EMPTY;
/*     */         }  
/*     */     } 
/*  71 */     WrittenBookContentComponent writtenBookContentComponent = (WrittenBookContentComponent)itemStack.get(DataComponentTypes.WRITTEN_BOOK_CONTENT);
/*  72 */     if (itemStack.isEmpty() || i < 1 || writtenBookContentComponent == null)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  82 */       return ItemStack.EMPTY; } 
/*     */     WrittenBookContentComponent writtenBookContentComponent2 = writtenBookContentComponent.copy();
/*     */     if (writtenBookContentComponent2 == null)
/*     */       return ItemStack.EMPTY; 
/*     */     ItemStack itemStack3 = itemStack.copyWithCount(i);
/*     */     itemStack3.set(DataComponentTypes.WRITTEN_BOOK_CONTENT, writtenBookContentComponent2);
/*  88 */     return itemStack3; } public DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input) { DefaultedList<ItemStack> defaultedList = DefaultedList.ofSize(input.size(), ItemStack.EMPTY);
/*     */     
/*  90 */     for (int i = 0; i < defaultedList.size(); i++) {
/*  91 */       ItemStack itemStack = input.getStackInSlot(i);
/*  92 */       ItemStack itemStack2 = itemStack.getItem().getRecipeRemainder();
/*  93 */       if (!itemStack2.isEmpty()) {
/*  94 */         defaultedList.set(i, itemStack2);
/*  95 */       } else if (itemStack.contains(DataComponentTypes.WRITTEN_BOOK_CONTENT)) {
/*  96 */         defaultedList.set(i, itemStack.copyWithCount(1));
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 101 */     return defaultedList; }
/*     */ 
/*     */ 
/*     */   
/*     */   public RecipeSerializer<BookCloningRecipe> getSerializer() {
/* 106 */     return RecipeSerializer.BOOK_CLONING;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\BookCloningRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */