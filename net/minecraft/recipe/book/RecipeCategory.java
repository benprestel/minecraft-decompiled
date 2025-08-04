/*    */ package net.minecraft.recipe.book;
/*    */ 
/*    */ public enum RecipeCategory
/*    */ {
/*    */   BUILDING_BLOCKS("building_blocks"),
/*    */   DECORATIONS("decorations"),
/*    */   REDSTONE("redstone"),
/*    */   TRANSPORTATION("transportation"),
/*    */   TOOLS("tools"),
/*    */   COMBAT("combat"),
/*    */   FOOD("food"),
/*    */   BREWING("brewing"),
/*    */   MISC("misc");
/*    */   private final String name;
/*    */   
/*    */   RecipeCategory(String name) {
/* 17 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 21 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\book\RecipeCategory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */