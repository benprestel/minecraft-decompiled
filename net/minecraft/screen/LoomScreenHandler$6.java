/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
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
/*     */   extends Slot
/*     */ {
/*     */   null(LoomScreenHandler loomScreenHandler, Inventory inventory, int i, int j, int k, ScreenHandlerContext screenHandlerContext) {
/*  83 */     super(inventory, i, j, k);
/*     */   }
/*     */   public boolean canInsert(ItemStack stack) {
/*  86 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/*  91 */     this.field_7855.bannerSlot.takeStack(1);
/*  92 */     this.field_7855.dyeSlot.takeStack(1);
/*  93 */     if (!this.field_7855.bannerSlot.hasStack() || !this.field_7855.dyeSlot.hasStack()) {
/*  94 */       this.field_7855.selectedPattern.set(-1);
/*     */     }
/*     */     
/*  97 */     this.field_17325.run((world, pos) -> {
/*     */           long l = world.getTime();
/*     */           if (this.field_7855.lastTakeResultTime != l) {
/*     */             world.playSound(null, pos, SoundEvents.UI_LOOM_TAKE_RESULT, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */             this.field_7855.lastTakeResultTime = l;
/*     */           } 
/*     */         });
/* 104 */     super.onTakeItem(player, stack);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\LoomScreenHandler$6.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */