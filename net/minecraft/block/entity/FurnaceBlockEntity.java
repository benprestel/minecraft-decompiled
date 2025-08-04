/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.recipe.RecipeType;
/*    */ import net.minecraft.screen.FurnaceScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class FurnaceBlockEntity extends AbstractFurnaceBlockEntity {
/*    */   public FurnaceBlockEntity(BlockPos pos, BlockState state) {
/* 13 */     super(BlockEntityType.FURNACE, pos, state, RecipeType.SMELTING);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Text getContainerName() {
/* 18 */     return (Text)Text.translatable("container.furnace");
/*    */   }
/*    */ 
/*    */   
/*    */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 23 */     return (ScreenHandler)new FurnaceScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\FurnaceBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */