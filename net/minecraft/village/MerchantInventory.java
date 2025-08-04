/*     */ package net.minecraft.village;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class MerchantInventory
/*     */   implements Inventory
/*     */ {
/*     */   private final Merchant merchant;
/*     */   private final DefaultedList<ItemStack> inventory;
/*     */   
/*     */   public MerchantInventory(Merchant merchant) {
/*  19 */     this.inventory = DefaultedList.ofSize(3, ItemStack.EMPTY); this.merchant = merchant;
/*     */   }
/*     */   @Nullable
/*     */   private TradeOffer tradeOffer; private int offerIndex; private int merchantRewardedExperience;
/*     */   public int size() {
/*  24 */     return this.inventory.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  29 */     for (ItemStack itemStack : this.inventory) {
/*  30 */       if (!itemStack.isEmpty()) {
/*  31 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  35 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  40 */     return (ItemStack)this.inventory.get(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  45 */     ItemStack itemStack = (ItemStack)this.inventory.get(slot);
/*  46 */     if (slot == 2 && !itemStack.isEmpty()) {
/*  47 */       return Inventories.splitStack((List)this.inventory, slot, itemStack.getCount());
/*     */     }
/*  49 */     ItemStack itemStack2 = Inventories.splitStack((List)this.inventory, slot, amount);
/*  50 */     if (!itemStack2.isEmpty() && needsOfferUpdate(slot)) {
/*  51 */       updateOffers();
/*     */     }
/*     */     
/*  54 */     return itemStack2;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean needsOfferUpdate(int slot) {
/*  59 */     return (slot == 0 || slot == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/*  64 */     return Inventories.removeStack((List)this.inventory, slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/*  69 */     this.inventory.set(slot, stack);
/*  70 */     stack.capCount(getMaxCount(stack));
/*  71 */     if (needsOfferUpdate(slot)) {
/*  72 */       updateOffers();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/*  78 */     return (this.merchant.getCustomer() == player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/*  83 */     updateOffers();
/*     */   }
/*     */   public void updateOffers() {
/*     */     ItemStack itemStack, itemStack2;
/*  87 */     this.tradeOffer = null;
/*     */ 
/*     */     
/*  90 */     if (((ItemStack)this.inventory.get(0)).isEmpty()) {
/*  91 */       itemStack = (ItemStack)this.inventory.get(1);
/*  92 */       itemStack2 = ItemStack.EMPTY;
/*     */     } else {
/*  94 */       itemStack = (ItemStack)this.inventory.get(0);
/*  95 */       itemStack2 = (ItemStack)this.inventory.get(1);
/*     */     } 
/*     */     
/*  98 */     if (itemStack.isEmpty()) {
/*  99 */       setStack(2, ItemStack.EMPTY);
/* 100 */       this.merchantRewardedExperience = 0; return;
/*     */     } 
/* 102 */     TradeOfferList tradeOfferList = this.merchant.getOffers();
/* 103 */     if (!tradeOfferList.isEmpty()) {
/* 104 */       TradeOffer tradeOffer = tradeOfferList.getValidOffer(itemStack, itemStack2, this.offerIndex);
/* 105 */       if (tradeOffer == null || tradeOffer.isDisabled()) {
/* 106 */         this.tradeOffer = tradeOffer;
/* 107 */         tradeOffer = tradeOfferList.getValidOffer(itemStack2, itemStack, this.offerIndex);
/*     */       } 
/*     */       
/* 110 */       if (tradeOffer != null && !tradeOffer.isDisabled()) {
/* 111 */         this.tradeOffer = tradeOffer;
/* 112 */         setStack(2, tradeOffer.copySellItem());
/* 113 */         this.merchantRewardedExperience = tradeOffer.getMerchantExperience();
/*     */       } else {
/* 115 */         setStack(2, ItemStack.EMPTY);
/* 116 */         this.merchantRewardedExperience = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 120 */     this.merchant.onSellingItem(getStack(2));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public TradeOffer getTradeOffer() {
/* 126 */     return this.tradeOffer;
/*     */   }
/*     */   
/*     */   public void setOfferIndex(int index) {
/* 130 */     this.offerIndex = index;
/* 131 */     updateOffers();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 136 */     this.inventory.clear();
/*     */   }
/*     */   
/*     */   public int getMerchantRewardedExperience() {
/* 140 */     return this.merchantRewardedExperience;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\MerchantInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */