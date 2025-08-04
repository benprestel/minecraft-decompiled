/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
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
/*    */ 
/*    */ class null
/*    */   extends Slot
/*    */ {
/*    */   null(StonecutterScreenHandler stonecutterScreenHandler, Inventory inventory, int i, int j, int k, ScreenHandlerContext screenHandlerContext) {
/* 57 */     super(inventory, i, j, k);
/*    */   }
/*    */   public boolean canInsert(ItemStack stack) {
/* 60 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/* 65 */     stack.onCraftByPlayer(player, stack.getCount());
/* 66 */     this.field_17639.output.unlockLastRecipe(player, getInputStacks());
/* 67 */     ItemStack itemStack = this.field_17639.inputSlot.takeStack(1);
/* 68 */     if (!itemStack.isEmpty()) {
/* 69 */       this.field_17639.populateResult(this.field_17639.selectedRecipe.get());
/*    */     }
/*    */     
/* 72 */     this.field_17638.run((world, pos) -> {
/*    */           long l = world.getTime();
/*    */           if (this.field_17639.lastTakeTime != l) {
/*    */             world.playSound(null, pos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*    */             this.field_17639.lastTakeTime = l;
/*    */           } 
/*    */         });
/* 79 */     super.onTakeItem(player, stack);
/*    */   }
/*    */   
/*    */   private List<ItemStack> getInputStacks() {
/* 83 */     return List.of(this.field_17639.inputSlot.getStack());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\StonecutterScreenHandler$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */