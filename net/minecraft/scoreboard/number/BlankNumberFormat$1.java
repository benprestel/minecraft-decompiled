/*    */ package net.minecraft.scoreboard.number;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements NumberFormatType<BlankNumberFormat>
/*    */ {
/*    */   private static final MapCodec<BlankNumberFormat> CODEC = MapCodec.unit(BlankNumberFormat.INSTANCE);
/*    */   private static final PacketCodec<RegistryByteBuf, BlankNumberFormat> PACKET_CODEC = PacketCodec.unit(BlankNumberFormat.INSTANCE);
/*    */   
/*    */   public MapCodec<BlankNumberFormat> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketCodec<RegistryByteBuf, BlankNumberFormat> getPacketCodec() {
/* 22 */     return PACKET_CODEC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\BlankNumberFormat$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */