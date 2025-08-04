/*    */ package net.minecraft.scoreboard.number;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class BlankNumberFormat
/*    */   implements NumberFormat {
/*    */   public static final BlankNumberFormat INSTANCE = new BlankNumberFormat();
/*    */   public static final NumberFormatType<BlankNumberFormat> TYPE = new NumberFormatType<BlankNumberFormat>() {
/*    */       private static final MapCodec<BlankNumberFormat> CODEC = MapCodec.unit(BlankNumberFormat.INSTANCE);
/*    */       private static final PacketCodec<RegistryByteBuf, BlankNumberFormat> PACKET_CODEC = PacketCodec.unit(BlankNumberFormat.INSTANCE);
/*    */       
/*    */       public MapCodec<BlankNumberFormat> getCodec() {
/* 17 */         return CODEC;
/*    */       }
/*    */ 
/*    */       
/*    */       public PacketCodec<RegistryByteBuf, BlankNumberFormat> getPacketCodec() {
/* 22 */         return PACKET_CODEC;
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public MutableText format(int number) {
/* 28 */     return Text.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public NumberFormatType<BlankNumberFormat> getType() {
/* 33 */     return TYPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\BlankNumberFormat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */