/*    */ package net.minecraft.scoreboard.number;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public class StyledNumberFormat implements NumberFormat {
/*    */   public static final NumberFormatType<StyledNumberFormat> TYPE = new NumberFormatType<StyledNumberFormat>() {
/*    */       static {
/* 13 */         CODEC = Style.Codecs.MAP_CODEC.xmap(StyledNumberFormat::new, format -> format.style); PACKET_CODEC = PacketCodec.tuple(Style.Codecs.PACKET_CODEC, format -> format.style, StyledNumberFormat::new);
/*    */       }
/*    */       
/*    */       private static final MapCodec<StyledNumberFormat> CODEC;
/*    */       private static final PacketCodec<RegistryByteBuf, StyledNumberFormat> PACKET_CODEC;
/*    */       
/*    */       public MapCodec<StyledNumberFormat> getCodec() {
/* 20 */         return CODEC;
/*    */       }
/*    */ 
/*    */       
/*    */       public PacketCodec<RegistryByteBuf, StyledNumberFormat> getPacketCodec() {
/* 25 */         return PACKET_CODEC;
/*    */       }
/*    */     };
/*    */   public static final StyledNumberFormat EMPTY = new StyledNumberFormat(Style.EMPTY);
/*    */   public static final StyledNumberFormat RED = new StyledNumberFormat(Style.EMPTY.withColor(Formatting.RED));
/*    */   public static final StyledNumberFormat YELLOW = new StyledNumberFormat(Style.EMPTY.withColor(Formatting.YELLOW));
/*    */   final Style style;
/*    */   
/*    */   public StyledNumberFormat(Style style) {
/* 34 */     this.style = style;
/*    */   }
/*    */ 
/*    */   
/*    */   public MutableText format(int number) {
/* 39 */     return Text.literal(Integer.toString(number)).fillStyle(this.style);
/*    */   }
/*    */ 
/*    */   
/*    */   public NumberFormatType<StyledNumberFormat> getType() {
/* 44 */     return TYPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\scoreboard\number\StyledNumberFormat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */