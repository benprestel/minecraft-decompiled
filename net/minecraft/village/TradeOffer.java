/*     */ package net.minecraft.village;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.util.Function10;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class TradeOffer {
/*  13 */   public static final PacketCodec<RegistryByteBuf, TradeOffer> PACKET_CODEC = PacketCodec.ofStatic(TradeOffer::write, TradeOffer::read); public static final Codec<TradeOffer> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TradedItem.CODEC.fieldOf("buy").forGetter(()), (App)TradedItem.CODEC.lenientOptionalFieldOf("buyB").forGetter(()), (App)ItemStack.CODEC.fieldOf("sell").forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("uses", Integer.valueOf(0)).forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("maxUses", Integer.valueOf(4)).forGetter(()), (App)Codec.BOOL.lenientOptionalFieldOf("rewardExp", Boolean.valueOf(true)).forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("specialPrice", Integer.valueOf(0)).forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("demand", Integer.valueOf(0)).forGetter(()), (App)Codec.FLOAT.lenientOptionalFieldOf("priceMultiplier", Float.valueOf(0.0F)).forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("xp", Integer.valueOf(1)).forGetter(())).apply((Applicative)instance, TradeOffer::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final TradedItem firstBuyItem;
/*     */ 
/*     */   
/*     */   private final Optional<TradedItem> secondBuyItem;
/*     */ 
/*     */   
/*     */   private final ItemStack sellItem;
/*     */ 
/*     */   
/*     */   private int uses;
/*     */ 
/*     */   
/*     */   private final int maxUses;
/*     */ 
/*     */   
/*     */   private final boolean rewardingPlayerExperience;
/*     */ 
/*     */   
/*     */   private int specialPrice;
/*     */ 
/*     */   
/*     */   private int demandBonus;
/*     */ 
/*     */   
/*     */   private final float priceMultiplier;
/*     */ 
/*     */   
/*     */   private final int merchantExperience;
/*     */ 
/*     */ 
/*     */   
/*     */   private TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, boolean rewardingPlayerExperience, int specialPrice, int demandBonus, float priceMultiplier, int merchantExperience) {
/*  51 */     this.firstBuyItem = firstBuyItem;
/*  52 */     this.secondBuyItem = secondBuyItem;
/*  53 */     this.sellItem = sellItem;
/*  54 */     this.uses = uses;
/*  55 */     this.maxUses = maxUses;
/*  56 */     this.rewardingPlayerExperience = rewardingPlayerExperience;
/*  57 */     this.specialPrice = specialPrice;
/*  58 */     this.demandBonus = demandBonus;
/*  59 */     this.priceMultiplier = priceMultiplier;
/*  60 */     this.merchantExperience = merchantExperience;
/*     */   }
/*     */   
/*     */   public TradeOffer(TradedItem buyItem, ItemStack sellItem, int maxUses, int merchantExperience, float priceMultiplier) {
/*  64 */     this(buyItem, Optional.empty(), sellItem, maxUses, merchantExperience, priceMultiplier);
/*     */   }
/*     */   
/*     */   public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int maxUses, int merchantExperience, float priceMultiplier) {
/*  68 */     this(firstBuyItem, secondBuyItem, sellItem, 0, maxUses, merchantExperience, priceMultiplier);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, int merchantExperience, float priceMultiplier) {
/*  74 */     this(firstBuyItem, secondBuyItem, sellItem, uses, maxUses, merchantExperience, priceMultiplier, 0);
/*     */   }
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
/*     */   public TradeOffer(TradedItem firstBuyItem, Optional<TradedItem> secondBuyItem, ItemStack sellItem, int uses, int maxUses, int merchantExperience, float priceMultiplier, int demandBonus) {
/*  87 */     this(firstBuyItem, secondBuyItem, sellItem, uses, maxUses, true, 0, demandBonus, priceMultiplier, merchantExperience);
/*     */   }
/*     */   
/*     */   private TradeOffer(TradeOffer offer) {
/*  91 */     this(offer.firstBuyItem, offer.secondBuyItem, offer.sellItem
/*     */ 
/*     */         
/*  94 */         .copy(), offer.uses, offer.maxUses, offer.rewardingPlayerExperience, offer.specialPrice, offer.demandBonus, offer.priceMultiplier, offer.merchantExperience);
/*     */   }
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
/*     */   public ItemStack getOriginalFirstBuyItem() {
/* 109 */     return this.firstBuyItem.itemStack();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getDisplayedFirstBuyItem() {
/* 118 */     return this.firstBuyItem.itemStack().copyWithCount(getFirstBuyItemCount(this.firstBuyItem));
/*     */   }
/*     */   
/*     */   private int getFirstBuyItemCount(TradedItem firstBuyItem) {
/* 122 */     int i = firstBuyItem.count();
/* 123 */     int j = Math.max(0, MathHelper.floor((i * this.demandBonus) * this.priceMultiplier));
/* 124 */     return MathHelper.clamp(i + j + this.specialPrice, 1, firstBuyItem.itemStack().getMaxCount());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getDisplayedSecondBuyItem() {
/* 134 */     return this.secondBuyItem.<ItemStack>map(TradedItem::itemStack).orElse(ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   public TradedItem getFirstBuyItem() {
/* 138 */     return this.firstBuyItem;
/*     */   }
/*     */   
/*     */   public Optional<TradedItem> getSecondBuyItem() {
/* 142 */     return this.secondBuyItem;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getSellItem() {
/* 149 */     return this.sellItem;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateDemandBonus() {
/* 158 */     this.demandBonus = this.demandBonus + this.uses - this.maxUses - this.uses;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack copySellItem() {
/* 165 */     return this.sellItem.copy();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUses() {
/* 172 */     return this.uses;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resetUses() {
/* 179 */     this.uses = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxUses() {
/* 186 */     return this.maxUses;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void use() {
/* 193 */     this.uses++;
/*     */   }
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
/*     */   public int getDemandBonus() {
/* 207 */     return this.demandBonus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void increaseSpecialPrice(int increment) {
/* 216 */     this.specialPrice += increment;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearSpecialPrice() {
/* 223 */     this.specialPrice = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSpecialPrice() {
/* 233 */     return this.specialPrice;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSpecialPrice(int specialPrice) {
/* 240 */     this.specialPrice = specialPrice;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPriceMultiplier() {
/* 248 */     return this.priceMultiplier;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMerchantExperience() {
/* 256 */     return this.merchantExperience;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDisabled() {
/* 266 */     return (this.uses >= this.maxUses);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disable() {
/* 274 */     this.uses = this.maxUses;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasBeenUsed() {
/* 284 */     return (this.uses > 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldRewardPlayerExperience() {
/* 292 */     return this.rewardingPlayerExperience;
/*     */   }
/*     */   
/*     */   public boolean matchesBuyItems(ItemStack stack, ItemStack buyItem) {
/* 296 */     if (!this.firstBuyItem.matches(stack) || stack.getCount() < getFirstBuyItemCount(this.firstBuyItem)) {
/* 297 */       return false;
/*     */     }
/* 299 */     if (this.secondBuyItem.isPresent())
/*     */     {
/* 301 */       return (((TradedItem)this.secondBuyItem.get()).matches(buyItem) && buyItem.getCount() >= ((TradedItem)this.secondBuyItem.get()).count()); } 
/*     */     return buyItem.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean depleteBuyItems(ItemStack firstBuyStack, ItemStack secondBuyStack) {
/* 306 */     if (!matchesBuyItems(firstBuyStack, secondBuyStack)) {
/* 307 */       return false;
/*     */     }
/* 309 */     firstBuyStack.decrement(getDisplayedFirstBuyItem().getCount());
/* 310 */     if (!getDisplayedSecondBuyItem().isEmpty()) {
/* 311 */       secondBuyStack.decrement(getDisplayedSecondBuyItem().getCount());
/*     */     }
/*     */     
/* 314 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public TradeOffer copy() {
/* 319 */     return new TradeOffer(this);
/*     */   }
/*     */   
/*     */   private static void write(RegistryByteBuf buf, TradeOffer offer) {
/* 323 */     TradedItem.PACKET_CODEC.encode(buf, offer.getFirstBuyItem());
/* 324 */     ItemStack.PACKET_CODEC.encode(buf, offer.getSellItem());
/* 325 */     TradedItem.OPTIONAL_PACKET_CODEC.encode(buf, offer.getSecondBuyItem());
/* 326 */     buf.writeBoolean(offer.isDisabled());
/* 327 */     buf.writeInt(offer.getUses());
/* 328 */     buf.writeInt(offer.getMaxUses());
/* 329 */     buf.writeInt(offer.getMerchantExperience());
/* 330 */     buf.writeInt(offer.getSpecialPrice());
/* 331 */     buf.writeFloat(offer.getPriceMultiplier());
/* 332 */     buf.writeInt(offer.getDemandBonus());
/*     */   }
/*     */   
/*     */   public static TradeOffer read(RegistryByteBuf buf) {
/* 336 */     TradedItem tradedItem = (TradedItem)TradedItem.PACKET_CODEC.decode(buf);
/* 337 */     ItemStack itemStack = (ItemStack)ItemStack.PACKET_CODEC.decode(buf);
/* 338 */     Optional<TradedItem> optional = (Optional<TradedItem>)TradedItem.OPTIONAL_PACKET_CODEC.decode(buf);
/* 339 */     boolean bl = buf.readBoolean();
/* 340 */     int i = buf.readInt();
/* 341 */     int j = buf.readInt();
/* 342 */     int k = buf.readInt();
/* 343 */     int l = buf.readInt();
/* 344 */     float f = buf.readFloat();
/* 345 */     int m = buf.readInt();
/* 346 */     TradeOffer tradeOffer = new TradeOffer(tradedItem, optional, itemStack, i, j, k, f, m);
/* 347 */     if (bl) {
/* 348 */       tradeOffer.disable();
/*     */     }
/*     */     
/* 351 */     tradeOffer.setSpecialPrice(l);
/* 352 */     return tradeOffer;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\TradeOffer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */