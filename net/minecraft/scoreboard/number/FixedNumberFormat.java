/*    */ package net.minecraft.scoreboard.number;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ public class FixedNumberFormat
/*    */   implements NumberFormat
/*    */ {
/*    */   public static final NumberFormatType<FixedNumberFormat> TYPE = new NumberFormatType<FixedNumberFormat>() {
/*    */       private static final MapCodec<FixedNumberFormat> CODEC;
/*    */       private static final PacketCodec<RegistryByteBuf, FixedNumberFormat> PACKET_CODEC;
/*    */       
/*    */       public MapCodec<FixedNumberFormat> getCodec() {
/* 19 */         return CODEC;
/*    */       }
/*    */ 
/*    */       
/*    */       public PacketCodec<RegistryByteBuf, FixedNumberFormat> getPacketCodec() {
/* 24 */         return PACKET_CODEC;
/*    */       } static {
/*    */         CODEC = TextCodecs.CODEC.fieldOf("value").xmap(FixedNumberFormat::new, format -> format.text);
/*    */         PACKET_CODEC = PacketCodec.tuple(TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC, format -> format.text, FixedNumberFormat::new);
/*    */       }
/*    */     }; public FixedNumberFormat(Text text) {
/* 30 */     this.text = text;
/*    */   }
/*    */   final Text text;
/*    */   
/*    */   public MutableText format(int number) {
/* 35 */     return this.text.copy();
/*    */   }
/*    */ 
/*    */   
/*    */   public NumberFormatType<FixedNumberFormat> getType() {
/* 40 */     return TYPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\FixedNumberFormat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */