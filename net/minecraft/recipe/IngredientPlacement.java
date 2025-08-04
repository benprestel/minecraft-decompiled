/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ import it.unimi.dsi.fastutil.ints.IntList;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ 
/*    */ public class IngredientPlacement {
/*    */   public static final int field_55495 = -1;
/*    */   public static final IngredientPlacement NONE = new IngredientPlacement(List.of(), IntList.of());
/*    */   private final List<Ingredient> ingredients;
/*    */   private final IntList placementSlots;
/*    */   
/*    */   private IngredientPlacement(List<Ingredient> ingredients, IntList placementSlots) {
/* 16 */     this.ingredients = ingredients;
/* 17 */     this.placementSlots = placementSlots;
/*    */   }
/*    */   
/*    */   public static IngredientPlacement forSingleSlot(Ingredient ingredient) {
/* 21 */     return ingredient.isEmpty() ? NONE : new IngredientPlacement(List.of(ingredient), IntList.of(0));
/*    */   }
/*    */   
/*    */   public static IngredientPlacement forMultipleSlots(List<Optional<Ingredient>> ingredients) {
/* 25 */     int i = ingredients.size();
/* 26 */     List<Ingredient> list = new ArrayList<>(i);
/* 27 */     IntArrayList intArrayList = new IntArrayList(i);
/* 28 */     int j = 0;
/*    */     
/* 30 */     for (Optional<Ingredient> optional : ingredients) {
/* 31 */       if (optional.isPresent()) {
/* 32 */         Ingredient ingredient = optional.get();
/* 33 */         if (ingredient.isEmpty()) {
/* 34 */           return NONE;
/*    */         }
/*    */         
/* 37 */         list.add(ingredient);
/* 38 */         intArrayList.add(j++); continue;
/*    */       } 
/* 40 */       intArrayList.add(-1);
/*    */     } 
/*    */ 
/*    */     
/* 44 */     return new IngredientPlacement(list, (IntList)intArrayList);
/*    */   }
/*    */   
/*    */   public static IngredientPlacement forShapeless(List<Ingredient> ingredients) {
/* 48 */     int i = ingredients.size();
/* 49 */     IntArrayList intArrayList = new IntArrayList(i);
/*    */     
/* 51 */     for (int j = 0; j < i; j++) {
/* 52 */       Ingredient ingredient = ingredients.get(j);
/* 53 */       if (ingredient.isEmpty()) {
/* 54 */         return NONE;
/*    */       }
/*    */       
/* 57 */       intArrayList.add(j);
/*    */     } 
/*    */     
/* 60 */     return new IngredientPlacement(ingredients, (IntList)intArrayList);
/*    */   }
/*    */   
/*    */   public IntList getPlacementSlots() {
/* 64 */     return this.placementSlots;
/*    */   }
/*    */   
/*    */   public List<Ingredient> getIngredients() {
/* 68 */     return this.ingredients;
/*    */   }
/*    */   
/*    */   public boolean hasNoPlacement() {
/* 72 */     return this.placementSlots.isEmpty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\IngredientPlacement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */