/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DoubleInventory
/*    */   implements Inventory
/*    */ {
/*    */   private final Inventory first;
/*    */   private final Inventory second;
/*    */   
/*    */   public DoubleInventory(Inventory first, Inventory second) {
/* 18 */     this.first = first;
/* 19 */     this.second = second;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 24 */     return this.first.size() + this.second.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 29 */     return (this.first.isEmpty() && this.second.isEmpty());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isPart(Inventory inventory) {
/* 36 */     return (this.first == inventory || this.second == inventory);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getStack(int slot) {
/* 41 */     return (slot >= this.first.size()) ? this.second.getStack(slot - this.first.size()) : this.first.getStack(slot);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot, int amount) {
/* 46 */     return (slot >= this.first.size()) ? this.second.removeStack(slot - this.first.size(), amount) : this.first.removeStack(slot, amount);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack removeStack(int slot) {
/* 51 */     return (slot >= this.first.size()) ? this.second.removeStack(slot - this.first.size()) : this.first.removeStack(slot);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setStack(int slot, ItemStack stack) {
/* 56 */     if (slot >= this.first.size()) {
/* 57 */       this.second.setStack(slot - this.first.size(), stack);
/*    */     } else {
/* 59 */       this.first.setStack(slot, stack);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxCountPerStack() {
/* 65 */     return this.first.getMaxCountPerStack();
/*    */   }
/*    */ 
/*    */   
/*    */   public void markDirty() {
/* 70 */     this.first.markDirty();
/* 71 */     this.second.markDirty();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canPlayerUse(PlayerEntity player) {
/* 76 */     return (this.first.canPlayerUse(player) && this.second.canPlayerUse(player));
/*    */   }
/*    */ 
/*    */   
/*    */   public void onOpen(PlayerEntity player) {
/* 81 */     this.first.onOpen(player);
/* 82 */     this.second.onOpen(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClose(PlayerEntity player) {
/* 87 */     this.first.onClose(player);
/* 88 */     this.second.onClose(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isValid(int slot, ItemStack stack) {
/* 93 */     return (slot >= this.first.size()) ? this.second.isValid(slot - this.first.size(), stack) : this.first.isValid(slot, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 98 */     this.first.clear();
/* 99 */     this.second.clear();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\DoubleInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */