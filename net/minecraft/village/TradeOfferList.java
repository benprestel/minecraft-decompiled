/*    */ package net.minecraft.village;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TradeOfferList
/*    */   extends ArrayList<TradeOffer>
/*    */ {
/*    */   public static final Codec<TradeOfferList> CODEC = TradeOffer.CODEC.listOf().optionalFieldOf("Recipes", List.of()).xmap(TradeOfferList::new, Function.identity()).codec();
/*    */   public static final PacketCodec<RegistryByteBuf, TradeOfferList> PACKET_CODEC = TradeOffer.PACKET_CODEC.collect(PacketCodecs.toCollection(TradeOfferList::new));
/*    */   
/*    */   public TradeOfferList() {}
/*    */   
/*    */   private TradeOfferList(int size) {
/* 27 */     super(size);
/*    */   }
/*    */   
/*    */   private TradeOfferList(Collection<TradeOffer> tradeOffers) {
/* 31 */     super(tradeOffers);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public TradeOffer getValidOffer(ItemStack firstBuyItem, ItemStack secondBuyItem, int index) {
/* 36 */     if (index > 0 && index < size()) {
/* 37 */       TradeOffer tradeOffer = get(index);
/* 38 */       return tradeOffer.matchesBuyItems(firstBuyItem, secondBuyItem) ? tradeOffer : null;
/*    */     } 
/* 40 */     for (int i = 0; i < size(); i++) {
/* 41 */       TradeOffer tradeOffer2 = get(i);
/* 42 */       if (tradeOffer2.matchesBuyItems(firstBuyItem, secondBuyItem)) {
/* 43 */         return tradeOffer2;
/*    */       }
/*    */     } 
/*    */     
/* 47 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public TradeOfferList copy() {
/* 52 */     TradeOfferList tradeOfferList = new TradeOfferList(size());
/*    */     
/* 54 */     for (TradeOffer tradeOffer : this) {
/* 55 */       tradeOfferList.add(tradeOffer.copy());
/*    */     }
/*    */     
/* 58 */     return tradeOfferList;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\TradeOfferList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */