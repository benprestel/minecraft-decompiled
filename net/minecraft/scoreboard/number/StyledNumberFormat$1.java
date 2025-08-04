/*    */ package net.minecraft.scoreboard.number;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.text.Style;
/*    */ 
/*    */ class null implements NumberFormatType<StyledNumberFormat> {
/*    */   private static final MapCodec<StyledNumberFormat> CODEC;
/*    */   
/*    */   static {
/* 13 */     CODEC = Style.Codecs.MAP_CODEC.xmap(StyledNumberFormat::new, format -> format.style); PACKET_CODEC = PacketCodec.tuple(Style.Codecs.PACKET_CODEC, format -> format.style, StyledNumberFormat::new);
/*    */   }
/*    */ 
/*    */   
/*    */   private static final PacketCodec<RegistryByteBuf, StyledNumberFormat> PACKET_CODEC;
/*    */   
/*    */   public MapCodec<StyledNumberFormat> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketCodec<RegistryByteBuf, StyledNumberFormat> getPacketCodec() {
/* 25 */     return PACKET_CODEC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\StyledNumberFormat$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */