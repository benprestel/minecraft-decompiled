/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.MessageToMessageDecoder;
/*    */ import java.util.List;
/*    */ import javax.crypto.Cipher;
/*    */ 
/*    */ public class PacketDecryptor extends MessageToMessageDecoder<ByteBuf> {
/*    */   private final PacketEncryptionManager manager;
/*    */   
/*    */   public PacketDecryptor(Cipher cipher) {
/* 13 */     this.manager = new PacketEncryptionManager(cipher);
/*    */   }
/*    */   
/*    */   protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
/* 17 */     list.add(this.manager.decrypt(channelHandlerContext, byteBuf));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PacketDecryptor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */