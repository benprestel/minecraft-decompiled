/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements StackReference
/*     */ {
/*     */   null(AbstractDonkeyEntity abstractDonkeyEntity) {}
/*     */   
/*     */   public ItemStack get() {
/* 115 */     return this.field_27867.hasChest() ? new ItemStack((ItemConvertible)Items.CHEST) : ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean set(ItemStack stack) {
/* 120 */     if (stack.isEmpty()) {
/* 121 */       if (this.field_27867.hasChest()) {
/* 122 */         this.field_27867.setHasChest(false);
/* 123 */         this.field_27867.onChestedStatusChanged();
/*     */       } 
/*     */       
/* 126 */       return true;
/* 127 */     }  if (stack.isOf(Items.CHEST)) {
/* 128 */       if (!this.field_27867.hasChest()) {
/* 129 */         this.field_27867.setHasChest(true);
/* 130 */         this.field_27867.onChestedStatusChanged();
/*     */       } 
/*     */       
/* 133 */       return true;
/*     */     } 
/* 135 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AbstractDonkeyEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */