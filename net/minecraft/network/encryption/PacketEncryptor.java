/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.MessageToByteEncoder;
/*    */ import javax.crypto.Cipher;
/*    */ 
/*    */ public class PacketEncryptor extends MessageToByteEncoder<ByteBuf> {
/*    */   private final PacketEncryptionManager manager;
/*    */   
/*    */   public PacketEncryptor(Cipher cipher) {
/* 12 */     this.manager = new PacketEncryptionManager(cipher);
/*    */   }
/*    */   
/*    */   protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
/* 16 */     this.manager.encrypt(byteBuf, byteBuf2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PacketEncryptor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */