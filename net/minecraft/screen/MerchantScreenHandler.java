/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.screen.slot.TradeOutputSlot;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.village.Merchant;
/*     */ import net.minecraft.village.MerchantInventory;
/*     */ import net.minecraft.village.SimpleMerchant;
/*     */ import net.minecraft.village.TradeOffer;
/*     */ import net.minecraft.village.TradeOfferList;
/*     */ import net.minecraft.village.TradedItem;
/*     */ 
/*     */ public class MerchantScreenHandler extends ScreenHandler {
/*     */   protected static final int INPUT_1_ID = 0;
/*     */   protected static final int INPUT_2_ID = 1;
/*     */   protected static final int OUTPUT_ID = 2;
/*     */   private static final int INVENTORY_START = 3;
/*     */   private static final int INVENTORY_END = 30;
/*     */   private static final int HOTBAR_START = 30;
/*     */   private static final int HOTBAR_END = 39;
/*     */   private static final int INPUT_1_X = 136;
/*     */   private static final int INPUT_2_X = 162;
/*     */   private static final int OUTPUT_X = 220;
/*     */   private static final int SLOT_Y = 37;
/*     */   private final Merchant merchant;
/*     */   private final MerchantInventory merchantInventory;
/*     */   private int levelProgress;
/*     */   private boolean leveled;
/*     */   private boolean canRefreshTrades;
/*     */   
/*     */   public MerchantScreenHandler(int syncId, PlayerInventory playerInventory) {
/*  38 */     this(syncId, playerInventory, (Merchant)new SimpleMerchant(playerInventory.player));
/*     */   }
/*     */   
/*     */   public MerchantScreenHandler(int syncId, PlayerInventory playerInventory, Merchant merchant) {
/*  42 */     super(ScreenHandlerType.MERCHANT, syncId);
/*  43 */     this.merchant = merchant;
/*  44 */     this.merchantInventory = new MerchantInventory(merchant);
/*  45 */     addSlot(new Slot((Inventory)this.merchantInventory, 0, 136, 37));
/*  46 */     addSlot(new Slot((Inventory)this.merchantInventory, 1, 162, 37));
/*  47 */     addSlot((Slot)new TradeOutputSlot(playerInventory.player, merchant, this.merchantInventory, 2, 220, 37));
/*  48 */     addPlayerSlots((Inventory)playerInventory, 108, 84);
/*     */   }
/*     */   
/*     */   public void setLeveled(boolean leveled) {
/*  52 */     this.leveled = leveled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onContentChanged(Inventory inventory) {
/*  57 */     this.merchantInventory.updateOffers();
/*  58 */     super.onContentChanged(inventory);
/*     */   }
/*     */   
/*     */   public void setRecipeIndex(int index) {
/*  62 */     this.merchantInventory.setOfferIndex(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  67 */     return this.merchant.canInteract(player);
/*     */   }
/*     */   
/*     */   public int getExperience() {
/*  71 */     return this.merchant.getExperience();
/*     */   }
/*     */   
/*     */   public int getMerchantRewardedExperience() {
/*  75 */     return this.merchantInventory.getMerchantRewardedExperience();
/*     */   }
/*     */   
/*     */   public void setExperienceFromServer(int experience) {
/*  79 */     this.merchant.setExperienceFromServer(experience);
/*     */   }
/*     */   
/*     */   public int getLevelProgress() {
/*  83 */     return this.levelProgress;
/*     */   }
/*     */   
/*     */   public void setLevelProgress(int levelProgress) {
/*  87 */     this.levelProgress = levelProgress;
/*     */   }
/*     */   
/*     */   public void setCanRefreshTrades(boolean canRefreshTrades) {
/*  91 */     this.canRefreshTrades = canRefreshTrades;
/*     */   }
/*     */   
/*     */   public boolean canRefreshTrades() {
/*  95 */     return this.canRefreshTrades;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/* 100 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 105 */     ItemStack itemStack = ItemStack.EMPTY;
/* 106 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 107 */     if (slot2 != null && slot2.hasStack()) {
/* 108 */       ItemStack itemStack2 = slot2.getStack();
/* 109 */       itemStack = itemStack2.copy();
/* 110 */       if (slot == 2)
/* 111 */       { if (!insertItem(itemStack2, 3, 39, true)) {
/* 112 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/* 115 */         slot2.onQuickTransfer(itemStack2, itemStack);
/* 116 */         playYesSound(); }
/* 117 */       else if (slot == 0 || slot == 1)
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 125 */         if (!insertItem(itemStack2, 3, 39, false))
/* 126 */           return ItemStack.EMPTY;  } else if (slot >= 3 && slot < 30) { if (!insertItem(itemStack2, 30, 39, false))
/*     */           return ItemStack.EMPTY;  }
/*     */       else if (slot >= 30 && slot < 39 && !insertItem(itemStack2, 3, 30, false)) { return ItemStack.EMPTY; }
/* 129 */        if (itemStack2.isEmpty()) {
/* 130 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 132 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 135 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 136 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 139 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 142 */     return itemStack;
/*     */   }
/*     */   
/*     */   private void playYesSound() {
/* 146 */     if (!this.merchant.isClient()) {
/* 147 */       Entity entity = (Entity)this.merchant;
/* 148 */       entity.getWorld().playSoundClient(entity.getX(), entity.getY(), entity.getZ(), this.merchant.getYesSound(), SoundCategory.NEUTRAL, 1.0F, 1.0F, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 154 */     super.onClosed(player);
/* 155 */     this.merchant.setCustomer(null);
/* 156 */     if (this.merchant.isClient())
/* 157 */       return;  if (!player.isAlive() || (player instanceof ServerPlayerEntity && ((ServerPlayerEntity)player).isDisconnected())) {
/* 158 */       ItemStack itemStack = this.merchantInventory.removeStack(0);
/* 159 */       if (!itemStack.isEmpty()) {
/* 160 */         player.dropItem(itemStack, false);
/*     */       }
/*     */       
/* 163 */       itemStack = this.merchantInventory.removeStack(1);
/* 164 */       if (!itemStack.isEmpty()) {
/* 165 */         player.dropItem(itemStack, false);
/*     */       }
/* 167 */     } else if (player instanceof ServerPlayerEntity) {
/* 168 */       player.getInventory().offerOrDrop(this.merchantInventory.removeStack(0));
/* 169 */       player.getInventory().offerOrDrop(this.merchantInventory.removeStack(1));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void switchTo(int recipeIndex) {
/* 175 */     if (recipeIndex < 0 || getRecipes().size() <= recipeIndex)
/* 176 */       return;  ItemStack itemStack = this.merchantInventory.getStack(0);
/* 177 */     if (!itemStack.isEmpty()) {
/* 178 */       if (!insertItem(itemStack, 3, 39, true)) {
/*     */         return;
/*     */       }
/*     */       
/* 182 */       this.merchantInventory.setStack(0, itemStack);
/*     */     } 
/*     */     
/* 185 */     ItemStack itemStack2 = this.merchantInventory.getStack(1);
/* 186 */     if (!itemStack2.isEmpty()) {
/* 187 */       if (!insertItem(itemStack2, 3, 39, true)) {
/*     */         return;
/*     */       }
/*     */       
/* 191 */       this.merchantInventory.setStack(1, itemStack2);
/*     */     } 
/*     */     
/* 194 */     if (this.merchantInventory.getStack(0).isEmpty() && this.merchantInventory.getStack(1).isEmpty()) {
/* 195 */       TradeOffer tradeOffer = (TradeOffer)getRecipes().get(recipeIndex);
/* 196 */       autofill(0, tradeOffer.getFirstBuyItem());
/* 197 */       tradeOffer.getSecondBuyItem().ifPresent(item -> autofill(1, item));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void autofill(int slot, TradedItem stack) {
/* 203 */     for (int i = 3; i < 39; i++) {
/* 204 */       ItemStack itemStack = ((Slot)this.slots.get(i)).getStack();
/* 205 */       if (!itemStack.isEmpty() && stack.matches(itemStack)) {
/* 206 */         ItemStack itemStack2 = this.merchantInventory.getStack(slot);
/* 207 */         if (itemStack2.isEmpty() || ItemStack.areItemsAndComponentsEqual(itemStack, itemStack2)) {
/* 208 */           int j = itemStack.getMaxCount();
/* 209 */           int k = Math.min(j - itemStack2.getCount(), itemStack.getCount());
/* 210 */           ItemStack itemStack3 = itemStack.copyWithCount(itemStack2.getCount() + k);
/* 211 */           itemStack.decrement(k);
/* 212 */           this.merchantInventory.setStack(slot, itemStack3);
/* 213 */           if (itemStack3.getCount() >= j) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setOffers(TradeOfferList offers) {
/* 222 */     this.merchant.setOffersFromServer(offers);
/*     */   }
/*     */   
/*     */   public TradeOfferList getRecipes() {
/* 226 */     return this.merchant.getOffers();
/*     */   }
/*     */   
/*     */   public boolean isLeveled() {
/* 230 */     return this.leveled;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\MerchantScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */