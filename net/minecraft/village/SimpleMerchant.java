/*    */ package net.minecraft.village;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SimpleMerchant implements Merchant {
/*    */   private final PlayerEntity player;
/*    */   private TradeOfferList offers;
/*    */   private int experience;
/*    */   
/*    */   public SimpleMerchant(PlayerEntity player) {
/* 15 */     this.offers = new TradeOfferList(); this.player = player;
/*    */   }
/*    */ 
/*    */   
/*    */   public PlayerEntity getCustomer() {
/* 20 */     return this.player;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCustomer(@Nullable PlayerEntity customer) {}
/*    */ 
/*    */   
/*    */   public TradeOfferList getOffers() {
/* 29 */     return this.offers;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setOffersFromServer(TradeOfferList offers) {
/* 34 */     this.offers = offers;
/*    */   }
/*    */ 
/*    */   
/*    */   public void trade(TradeOffer offer) {
/* 39 */     offer.use();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onSellingItem(ItemStack stack) {}
/*    */ 
/*    */   
/*    */   public boolean isClient() {
/* 48 */     return (this.player.getWorld()).isClient;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInteract(PlayerEntity player) {
/* 53 */     return (this.player == player);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getExperience() {
/* 58 */     return this.experience;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setExperienceFromServer(int experience) {
/* 63 */     this.experience = experience;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isLeveledMerchant() {
/* 68 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public SoundEvent getYesSound() {
/* 73 */     return SoundEvents.ENTITY_VILLAGER_YES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\SimpleMerchant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */