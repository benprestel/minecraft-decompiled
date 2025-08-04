/*    */ package net.minecraft.village;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum VillagerGossipType
/*    */   implements StringIdentifiable {
/*    */   MAJOR_NEGATIVE("major_negative", -5, 100, 10, 10),
/*    */   MINOR_NEGATIVE("minor_negative", -1, 200, 20, 20),
/*    */   MINOR_POSITIVE("minor_positive", 1, 25, 1, 5),
/*    */   MAJOR_POSITIVE("major_positive", 5, 20, 0, 20),
/*    */   TRADING("trading", 1, 25, 2, 20);
/*    */   public static final int MAX_TRADING_REPUTATION = 25;
/*    */   public static final int TRADING_GOSSIP_SHARE_DECREMENT = 20;
/*    */   public static final int TRADING_GOSSIP_DECAY = 2;
/*    */   public final String id;
/*    */   public final int multiplier;
/*    */   public final int maxValue;
/*    */   public final int decay;
/*    */   public final int shareDecrement;
/*    */   public static final Codec<VillagerGossipType> CODEC;
/*    */   
/*    */   VillagerGossipType(String id, int multiplier, int maxReputation, int decay, int shareDecrement) {
/* 24 */     this.id = id;
/* 25 */     this.multiplier = multiplier;
/* 26 */     this.maxValue = maxReputation;
/* 27 */     this.decay = decay;
/* 28 */     this.shareDecrement = shareDecrement;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 33 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<VillagerGossipType>)StringIdentifiable.createCodec(VillagerGossipType::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerGossipType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */