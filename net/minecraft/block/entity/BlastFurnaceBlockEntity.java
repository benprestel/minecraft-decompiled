/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.item.FuelRegistry;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.RecipeType;
/*    */ import net.minecraft.screen.BlastFurnaceScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BlastFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
/*    */   public BlastFurnaceBlockEntity(BlockPos pos, BlockState state) {
/* 15 */     super(BlockEntityType.BLAST_FURNACE, pos, state, RecipeType.BLASTING);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Text getContainerName() {
/* 20 */     return (Text)Text.translatable("container.blast_furnace");
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getFuelTime(FuelRegistry fuelRegistry, ItemStack stack) {
/* 25 */     return super.getFuelTime(fuelRegistry, stack) / 2;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 30 */     return (ScreenHandler)new BlastFurnaceScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BlastFurnaceBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */