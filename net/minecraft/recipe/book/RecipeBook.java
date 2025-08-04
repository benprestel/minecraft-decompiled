/*    */ package net.minecraft.recipe.book;
/*    */ 
/*    */ public class RecipeBook {
/*    */   protected final RecipeBookOptions options = new RecipeBookOptions();
/*    */   
/*    */   public boolean isGuiOpen(RecipeBookType category) {
/*  7 */     return this.options.isGuiOpen(category);
/*    */   }
/*    */   
/*    */   public void setGuiOpen(RecipeBookType category, boolean open) {
/* 11 */     this.options.setGuiOpen(category, open);
/*    */   }
/*    */   
/*    */   public boolean isFilteringCraftable(RecipeBookType category) {
/* 15 */     return this.options.isFilteringCraftable(category);
/*    */   }
/*    */   
/*    */   public void setFilteringCraftable(RecipeBookType category, boolean filteringCraftable) {
/* 19 */     this.options.setFilteringCraftable(category, filteringCraftable);
/*    */   }
/*    */   
/*    */   public void setOptions(RecipeBookOptions options) {
/* 23 */     this.options.copyFrom(options);
/*    */   }
/*    */   
/*    */   public RecipeBookOptions getOptions() {
/* 27 */     return this.options;
/*    */   }
/*    */   
/*    */   public void setCategoryOptions(RecipeBookType category, boolean guiOpen, boolean filteringCraftable) {
/* 31 */     this.options.setGuiOpen(category, guiOpen);
/* 32 */     this.options.setFilteringCraftable(category, filteringCraftable);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\RecipeBook.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */