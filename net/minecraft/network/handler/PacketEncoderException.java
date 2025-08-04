/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.handler.codec.EncoderException;
/*    */ 
/*    */ public class PacketEncoderException extends EncoderException implements PacketException, PacketCodecDispatcher.UndecoratedException {
/*    */   public PacketEncoderException(String message) {
/*  7 */     super(message);
/*    */   }
/*    */   
/*    */   public PacketEncoderException(Throwable cause) {
/* 11 */     super(cause);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketEncoderException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */