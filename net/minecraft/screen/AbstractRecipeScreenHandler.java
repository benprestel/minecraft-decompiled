/*    */ package net.minecraft.screen;
/*    */ import net.minecraft.recipe.book.RecipeBookType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public abstract class AbstractRecipeScreenHandler extends ScreenHandler {
/*    */   public abstract PostFillAction fillInputSlots(boolean paramBoolean1, boolean paramBoolean2, RecipeEntry<?> paramRecipeEntry, ServerWorld paramServerWorld, PlayerInventory paramPlayerInventory);
/*    */   
/*    */   public abstract void populateRecipeFinder(RecipeFinder paramRecipeFinder);
/*    */   
/*    */   public AbstractRecipeScreenHandler(ScreenHandlerType<?> screenHandlerType, int i) {
/* 11 */     super(screenHandlerType, i);
/* 12 */   } public abstract RecipeBookType getCategory(); public enum PostFillAction { NOTHING, PLACE_GHOST_RECIPE; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\AbstractRecipeScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */