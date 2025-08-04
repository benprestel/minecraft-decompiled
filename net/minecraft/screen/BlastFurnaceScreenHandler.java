/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.recipe.RecipePropertySet;
/*    */ import net.minecraft.recipe.RecipeType;
/*    */ import net.minecraft.recipe.book.RecipeBookType;
/*    */ 
/*    */ public class BlastFurnaceScreenHandler extends AbstractFurnaceScreenHandler {
/*    */   public BlastFurnaceScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 11 */     super(ScreenHandlerType.BLAST_FURNACE, RecipeType.BLASTING, RecipePropertySet.BLAST_FURNACE_INPUT, RecipeBookType.BLAST_FURNACE, syncId, playerInventory);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlastFurnaceScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) {
/* 16 */     super(ScreenHandlerType.BLAST_FURNACE, RecipeType.BLASTING, RecipePropertySet.BLAST_FURNACE_INPUT, RecipeBookType.BLAST_FURNACE, syncId, playerInventory, inventory, propertyDelegate);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\BlastFurnaceScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */