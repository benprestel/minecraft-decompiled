/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.FireworkExplosionComponent;
/*    */ import net.minecraft.component.type.FireworksComponent;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FireworkRocketRecipe extends SpecialCraftingRecipe {
/*    */   private static final Ingredient PAPER = Ingredient.ofItem((ItemConvertible)Items.PAPER);
/*    */   
/*    */   public FireworkRocketRecipe(CraftingRecipeCategory craftingRecipeCategory) {
/* 21 */     super(craftingRecipeCategory);
/*    */   }
/*    */   private static final Ingredient DURATION_MODIFIER = Ingredient.ofItem((ItemConvertible)Items.GUNPOWDER); private static final Ingredient FIREWORK_STAR = Ingredient.ofItem((ItemConvertible)Items.FIREWORK_STAR);
/*    */   public boolean matches(CraftingRecipeInput craftingRecipeInput, World world) {
/* 25 */     if (craftingRecipeInput.getStackCount() < 2) {
/* 26 */       return false;
/*    */     }
/* 28 */     boolean bl = false;
/* 29 */     int i = 0;
/*    */     
/* 31 */     for (int j = 0; j < craftingRecipeInput.size(); j++) {
/* 32 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(j);
/* 33 */       if (!itemStack.isEmpty()) {
/* 34 */         if (PAPER.test(itemStack)) {
/* 35 */           if (bl) {
/* 36 */             return false;
/*    */           }
/*    */           
/* 39 */           bl = true;
/* 40 */         } else if (DURATION_MODIFIER.test(itemStack)) {
/* 41 */           if (++i > 3) {
/* 42 */             return false;
/*    */           }
/* 44 */         } else if (!FIREWORK_STAR.test(itemStack)) {
/* 45 */           return false;
/*    */         } 
/*    */       }
/*    */     } 
/*    */     
/* 50 */     return (bl && i >= 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack craft(CraftingRecipeInput craftingRecipeInput, RegistryWrapper.WrapperLookup wrapperLookup) {
/* 55 */     List<FireworkExplosionComponent> list = new ArrayList<>();
/* 56 */     int i = 0;
/*    */     
/* 58 */     for (int j = 0; j < craftingRecipeInput.size(); j++) {
/* 59 */       ItemStack itemStack = craftingRecipeInput.getStackInSlot(j);
/* 60 */       if (!itemStack.isEmpty()) {
/* 61 */         if (DURATION_MODIFIER.test(itemStack)) {
/* 62 */           i++;
/* 63 */         } else if (FIREWORK_STAR.test(itemStack)) {
/* 64 */           FireworkExplosionComponent fireworkExplosionComponent = (FireworkExplosionComponent)itemStack.get(DataComponentTypes.FIREWORK_EXPLOSION);
/* 65 */           if (fireworkExplosionComponent != null) {
/* 66 */             list.add(fireworkExplosionComponent);
/*    */           }
/*    */         } 
/*    */       }
/*    */     } 
/*    */     
/* 72 */     ItemStack itemStack2 = new ItemStack((ItemConvertible)Items.FIREWORK_ROCKET, 3);
/* 73 */     itemStack2.set(DataComponentTypes.FIREWORKS, new FireworksComponent(i, list));
/* 74 */     return itemStack2;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<FireworkRocketRecipe> getSerializer() {
/* 79 */     return RecipeSerializer.FIREWORK_ROCKET;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\FireworkRocketRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */