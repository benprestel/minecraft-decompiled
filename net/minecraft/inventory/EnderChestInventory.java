/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import net.minecraft.block.entity.EnderChestBlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnderChestInventory
/*    */   extends SimpleInventory
/*    */ {
/*    */   @Nullable
/*    */   private EnderChestBlockEntity activeBlockEntity;
/*    */   
/*    */   public EnderChestInventory() {
/* 19 */     super(27);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setActiveBlockEntity(EnderChestBlockEntity blockEntity) {
/* 28 */     this.activeBlockEntity = blockEntity;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isActiveBlockEntity(EnderChestBlockEntity blockEntity) {
/* 35 */     return (this.activeBlockEntity == blockEntity);
/*    */   }
/*    */   
/*    */   public void readData(ReadView.TypedListReadView<StackWithSlot> list) {
/* 39 */     for (int i = 0; i < size(); i++) {
/* 40 */       setStack(i, ItemStack.EMPTY);
/*    */     }
/*    */     
/* 43 */     for (StackWithSlot stackWithSlot : list) {
/* 44 */       if (stackWithSlot.isValidSlot(size())) {
/* 45 */         setStack(stackWithSlot.slot(), stackWithSlot.stack());
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public void writeData(WriteView.ListAppender<StackWithSlot> list) {
/* 51 */     for (int i = 0; i < size(); i++) {
/* 52 */       ItemStack itemStack = getStack(i);
/* 53 */       if (!itemStack.isEmpty()) {
/* 54 */         list.add(new StackWithSlot(i, itemStack));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canPlayerUse(PlayerEntity player) {
/* 61 */     return (this.activeBlockEntity != null && !this.activeBlockEntity.canPlayerUse(player)) ? false : super.canPlayerUse(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onOpen(PlayerEntity player) {
/* 66 */     if (this.activeBlockEntity != null) {
/* 67 */       this.activeBlockEntity.onOpen(player);
/*    */     }
/*    */     
/* 70 */     super.onOpen(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClose(PlayerEntity player) {
/* 75 */     if (this.activeBlockEntity != null) {
/* 76 */       this.activeBlockEntity.onClose(player);
/*    */     }
/*    */     
/* 79 */     super.onClose(player);
/* 80 */     this.activeBlockEntity = null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\EnderChestInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */