/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.village.Merchant;
/*    */ import net.minecraft.village.MerchantInventory;
/*    */ import net.minecraft.village.TradeOffer;
/*    */ 
/*    */ public class TradeOutputSlot
/*    */   extends Slot {
/*    */   private final MerchantInventory merchantInventory;
/*    */   private final PlayerEntity player;
/*    */   
/*    */   public TradeOutputSlot(PlayerEntity player, Merchant merchant, MerchantInventory merchantInventory, int index, int x, int y) {
/* 17 */     super((Inventory)merchantInventory, index, x, y);
/* 18 */     this.player = player;
/* 19 */     this.merchant = merchant;
/* 20 */     this.merchantInventory = merchantInventory;
/*    */   }
/*    */   private int amount; private final Merchant merchant;
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack takeStack(int amount) {
/* 30 */     if (hasStack()) {
/* 31 */       this.amount += Math.min(amount, getStack().getCount());
/*    */     }
/*    */     
/* 34 */     return super.takeStack(amount);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCrafted(ItemStack stack, int amount) {
/* 39 */     this.amount += amount;
/* 40 */     onCrafted(stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCrafted(ItemStack stack) {
/* 45 */     stack.onCraftByPlayer(this.player, this.amount);
/* 46 */     this.amount = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/* 51 */     onCrafted(stack);
/* 52 */     TradeOffer tradeOffer = this.merchantInventory.getTradeOffer();
/* 53 */     if (tradeOffer != null) {
/* 54 */       ItemStack itemStack = this.merchantInventory.getStack(0);
/* 55 */       ItemStack itemStack2 = this.merchantInventory.getStack(1);
/* 56 */       if (tradeOffer.depleteBuyItems(itemStack, itemStack2) || tradeOffer.depleteBuyItems(itemStack2, itemStack)) {
/* 57 */         this.merchant.trade(tradeOffer);
/* 58 */         player.incrementStat(Stats.TRADED_WITH_VILLAGER);
/* 59 */         this.merchantInventory.setStack(0, itemStack);
/* 60 */         this.merchantInventory.setStack(1, itemStack2);
/*    */       } 
/*    */       
/* 63 */       this.merchant.setExperienceFromServer(this.merchant.getExperience() + tradeOffer.getMerchantExperience());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\TradeOutputSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */