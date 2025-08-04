/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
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
/*    */   implements Inventory
/*    */ {
/*    */   null(LecternBlockEntity lecternBlockEntity) {}
/*    */   
/*    */   public int size() {
/* 39 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 44 */     return this.field_17391.book.isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getStack(int slot) {
/* 49 */     return (slot == 0) ? this.field_17391.book : ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot, int amount) {
/* 54 */     if (slot == 0) {
/* 55 */       ItemStack itemStack = this.field_17391.book.split(amount);
/* 56 */       if (this.field_17391.book.isEmpty()) {
/* 57 */         this.field_17391.onBookRemoved();
/*    */       }
/*    */       
/* 60 */       return itemStack;
/*    */     } 
/* 62 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot) {
/* 68 */     if (slot == 0) {
/* 69 */       ItemStack itemStack = this.field_17391.book;
/* 70 */       this.field_17391.book = ItemStack.EMPTY;
/* 71 */       this.field_17391.onBookRemoved();
/* 72 */       return itemStack;
/*    */     } 
/* 74 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setStack(int slot, ItemStack stack) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public int getMaxCountPerStack() {
/* 84 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public void markDirty() {
/* 89 */     this.field_17391.markDirty();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canPlayerUse(PlayerEntity player) {
/* 94 */     return (Inventory.canPlayerUse(this.field_17391, player) && this.field_17391.hasBook());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isValid(int slot, ItemStack stack) {
/* 99 */     return false;
/*    */   }
/*    */   
/*    */   public void clear() {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\LecternBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */