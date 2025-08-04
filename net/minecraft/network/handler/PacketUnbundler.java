/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.MessageToMessageEncoder;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public class PacketUnbundler
/*    */   extends MessageToMessageEncoder<Packet<?>> {
/*    */   public PacketUnbundler(PacketBundleHandler bundleHandler) {
/* 12 */     this.bundleHandler = bundleHandler;
/*    */   }
/*    */   private final PacketBundleHandler bundleHandler;
/*    */   protected void encode(ChannelHandlerContext channelHandlerContext, Packet<?> packet, List<Object> list) throws Exception {
/* 16 */     Objects.requireNonNull(list); this.bundleHandler.forEachPacket(packet, list::add);
/* 17 */     if (packet.transitionsNetworkState())
/* 18 */       channelHandlerContext.pipeline().remove(channelHandlerContext.name()); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketUnbundler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */