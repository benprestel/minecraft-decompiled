/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.channel.ChannelOutboundHandlerAdapter;
/*    */ import io.netty.channel.ChannelPromise;
/*    */ import net.minecraft.network.OpaqueByteBufHolder;
/*    */ 
/*    */ public class LocalBufPacker
/*    */   extends ChannelOutboundHandlerAdapter {
/*    */   public void write(ChannelHandlerContext context, Object buf, ChannelPromise channelPromise) {
/* 11 */     context.write(OpaqueByteBufHolder.pack(buf), channelPromise);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\LocalBufPacker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */