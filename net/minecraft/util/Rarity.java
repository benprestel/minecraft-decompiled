/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Rarity
/*    */   implements StringIdentifiable
/*    */ {
/*    */   public static final Codec<Rarity> CODEC;
/*    */   public static final IntFunction<Rarity> ID_TO_VALUE;
/*    */   public static final PacketCodec<ByteBuf, Rarity> PACKET_CODEC;
/* 18 */   COMMON(0, "common", Formatting.WHITE), UNCOMMON(1, "uncommon", Formatting.YELLOW), RARE(2, "rare", Formatting.AQUA), EPIC(3, "epic", Formatting.LIGHT_PURPLE); static { CODEC = StringIdentifiable.createBasicCodec(Rarity::values); ID_TO_VALUE = ValueLists.createIndexToValueFunction(value -> value.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     
/* 20 */     PACKET_CODEC = PacketCodecs.indexed(ID_TO_VALUE, value -> value.index); }
/*    */   
/*    */   private final int index; private final String name;
/*    */   private final Formatting formatting;
/*    */   
/*    */   Rarity(int index, String name, Formatting formatting) {
/* 26 */     this.index = index;
/* 27 */     this.name = name;
/* 28 */     this.formatting = formatting;
/*    */   }
/*    */   
/*    */   public Formatting getFormatting() {
/* 32 */     return this.formatting;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 37 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Rarity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */