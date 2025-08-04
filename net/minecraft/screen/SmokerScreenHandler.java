/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.recipe.RecipePropertySet;
/*    */ import net.minecraft.recipe.RecipeType;
/*    */ import net.minecraft.recipe.book.RecipeBookType;
/*    */ 
/*    */ public class SmokerScreenHandler extends AbstractFurnaceScreenHandler {
/*    */   public SmokerScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 11 */     super(ScreenHandlerType.SMOKER, RecipeType.SMOKING, RecipePropertySet.SMOKER_INPUT, RecipeBookType.SMOKER, syncId, playerInventory);
/*    */   }
/*    */ 
/*    */   
/*    */   public SmokerScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
/* 16 */     super(ScreenHandlerType.SMOKER, RecipeType.SMOKING, RecipePropertySet.SMOKER_INPUT, RecipeBookType.SMOKER, syncId, playerInventory, inventory, propertyDelegate);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\SmokerScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */