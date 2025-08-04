/*    */ package net.minecraft.recipe;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class RepairItemRecipe extends SpecialCraftingRecipe {
/*    */   public RepairItemRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 18 */     super(craftingRecipeCategory);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static Pair<ItemStack, ItemStack> findPair(CraftingRecipeInput craftingRecipeInput) {
/* 23 */     if (craftingRecipeInput.getStackCount() != 2) {
/* 24 */       return null;
/*    */     }
/* 26 */     ItemStack itemStack = null;
/*    */     
/* 28 */     for (int i = 0; i < craftingRecipeInput.size(); i++) {
/* 29 */       ItemStack itemStack2 = craftingRecipeInput.getStackInSlot(i);
/* 30 */       if (!itemStack2.isEmpty())
/* 31 */         if (itemStack == null) {
/*    */ 
/*    */ 
/*    */           
/* 35 */           itemStack = itemStack2;
/*    */         } else {
/*    */           return canCombineStacks(itemStack, itemStack2) ? Pair.of(itemStack, itemStack2) : null;
/*    */         }  
/* 39 */     }  return null;
/*    */   }
/*    */ 
/*    */   
/*    */   private static boolean canCombineStacks(ItemStack first, ItemStack second) {
/* 44 */     return (second.isOf(first.getItem()) && first
/* 45 */       .getCount() == 1 && second.getCount() == 1 && first
/*    */       
/* 47 */       .contains(DataComponentTypes.MAX_DAMAGE) && second.contains(DataComponentTypes.MAX_DAMAGE) && first
/*    */       
/* 49 */       .contains(DataComponentTypes.DAMAGE) && second.contains(DataComponentTypes.DAMAGE));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 54 */     return (findPair(craftingRecipeInput) != null);
/*    */   }
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 58 */     Pair<ItemStack, ItemStack> pair = findPair(craftingRecipeInput);
/* 59 */     if (pair == null) {
/* 60 */       return ItemStack.EMPTY;
/*    */     }
/* 62 */     ItemStack itemStack = (ItemStack)pair.getFirst();
/* 63 */     ItemStack itemStack2 = (ItemStack)pair.getSecond();
/* 64 */     int i = Math.max(itemStack.getMaxDamage(), itemStack2.getMaxDamage());
/* 65 */     int j = itemStack.getMaxDamage() - itemStack.getDamage();
/* 66 */     int k = itemStack2.getMaxDamage() - itemStack2.getDamage();
/* 67 */     int l = j + k + i * 5 / 100;
/* 68 */     ItemStack itemStack3 = new ItemStack((ItemConvertible)itemStack.getItem());
/* 69 */     itemStack3.set(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(i));
/* 70 */     itemStack3.setDamage(Math.max(i - l, 0));
/* 71 */     ItemEnchantmentsComponent itemEnchantmentsComponent = EnchantmentHelper.getEnchantments(itemStack);
/* 72 */     ItemEnchantmentsComponent itemEnchantmentsComponent2 = EnchantmentHelper.getEnchantments(itemStack2);
/*    */     
/* 74 */     EnchantmentHelper.apply(itemStack3, builder -> wrapperLookup.getOrThrow(RegistryKeys.ENCHANTMENT).streamEntries().filter(()).forEach(()));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 85 */     return itemStack3;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public RecipeSerializer<RepairItemRecipe> getSerializer() {
/* 91 */     return RecipeSerializer.REPAIR_ITEM;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RepairItemRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */