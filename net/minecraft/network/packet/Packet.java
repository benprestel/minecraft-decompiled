/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.ValueFirstEncoder;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Packet<T extends net.minecraft.network.listener.PacketListener>
/*    */ {
/*    */   PacketType<? extends Packet<T>> getPacketType();
/*    */   
/*    */   void apply(T paramT);
/*    */   
/*    */   default boolean isWritingErrorSkippable() {
/* 19 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean transitionsNetworkState() {
/* 29 */     return false;
/*    */   }
/*    */   
/*    */   static <B extends io.netty.buffer.ByteBuf, T extends Packet<?>> PacketCodec<B, T> createCodec(ValueFirstEncoder<B, T> encoder, PacketDecoder<B, T> decoder) {
/* 33 */     return PacketCodec.of(encoder, decoder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\Packet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */