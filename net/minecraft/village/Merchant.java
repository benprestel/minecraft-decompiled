/*    */ package net.minecraft.village;
/*    */ 
/*    */ import java.util.OptionalInt;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.MerchantScreenHandler;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Merchant
/*    */ {
/*    */   void setCustomer(@Nullable PlayerEntity paramPlayerEntity);
/*    */   
/*    */   @Nullable
/*    */   PlayerEntity getCustomer();
/*    */   
/*    */   TradeOfferList getOffers();
/*    */   
/*    */   void setOffersFromServer(TradeOfferList paramTradeOfferList);
/*    */   
/*    */   void trade(TradeOffer paramTradeOffer);
/*    */   
/*    */   default boolean canRefreshTrades() {
/* 35 */     return false;
/*    */   } void onSellingItem(ItemStack paramItemStack); int getExperience(); void setExperienceFromServer(int paramInt);
/*    */   boolean isLeveledMerchant();
/*    */   SoundEvent getYesSound();
/*    */   default void sendOffers(PlayerEntity player, Text name, int levelProgress) {
/* 40 */     OptionalInt optionalInt = player.openHandledScreen((NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, playerInventory, playerx) -> new MerchantScreenHandler(syncId, playerInventory, this), name));
/*    */     
/* 42 */     if (optionalInt.isPresent()) {
/* 43 */       TradeOfferList tradeOfferList = getOffers();
/* 44 */       if (!tradeOfferList.isEmpty())
/* 45 */         player.sendTradeOffers(optionalInt.getAsInt(), tradeOfferList, levelProgress, getExperience(), isLeveledMerchant(), canRefreshTrades()); 
/*    */     } 
/*    */   }
/*    */   
/*    */   boolean isClient();
/*    */   
/*    */   boolean canInteract(PlayerEntity paramPlayerEntity);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\Merchant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */