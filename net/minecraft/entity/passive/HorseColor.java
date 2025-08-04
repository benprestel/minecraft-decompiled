/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum HorseColor
/*    */   implements StringIdentifiable
/*    */ {
/*    */   WHITE(0, "white"),
/*    */   CREAMY(1, "creamy"),
/*    */   CHESTNUT(2, "chestnut"),
/*    */   BROWN(3, "brown"),
/*    */   BLACK(4, "black"),
/*    */   GRAY(5, "gray"),
/*    */   DARK_BROWN(6, "dark_brown");
/*    */   public static final Codec<HorseColor> CODEC;
/*    */   private static final IntFunction<HorseColor> INDEX_MAPPER;
/*    */   public static final PacketCodec<ByteBuf, HorseColor> PACKET_CODEC;
/*    */   private final int index;
/*    */   private final String id;
/*    */   
/*    */   HorseColor(int index, String id) {
/* 29 */     this.index = index;
/* 30 */     this.id = id;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 34 */     return this.index;
/*    */   }
/*    */   
/*    */   public static HorseColor byIndex(int index) {
/* 38 */     return INDEX_MAPPER.apply(index);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 43 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<HorseColor>)StringIdentifiable.createCodec(HorseColor::values);
/*    */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(HorseColor::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, HorseColor::getIndex);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\HorseColor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */