/*     */ package net.minecraft.network.handler;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.buffer.ByteBufAllocator;
/*     */ import io.netty.channel.ChannelFutureListener;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelInboundHandlerAdapter;
/*     */ import io.netty.util.concurrent.GenericFutureListener;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.network.QueryableServer;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class LegacyQueryHandler extends ChannelInboundHandlerAdapter {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public LegacyQueryHandler(QueryableServer server) {
/*  19 */     this.server = server;
/*     */   }
/*     */   private final QueryableServer server;
/*     */   
/*     */   public void channelRead(ChannelHandlerContext ctx, Object msg) {
/*  24 */     ByteBuf byteBuf = (ByteBuf)msg;
/*  25 */     byteBuf.markReaderIndex();
/*  26 */     boolean bl = true;
/*     */ 
/*     */     
/*     */     try {
/*  30 */       if (byteBuf.readUnsignedByte() != 254) {
/*     */         return;
/*     */       }
/*     */       
/*  34 */       SocketAddress socketAddress = ctx.channel().remoteAddress();
/*  35 */       int i = byteBuf.readableBytes();
/*  36 */       if (i == 0) {
/*  37 */         LOGGER.debug("Ping: (<1.3.x) from {}", socketAddress);
/*  38 */         String string = getResponseFor1_2(this.server);
/*  39 */         reply(ctx, createBuf(ctx.alloc(), string));
/*     */       } else {
/*  41 */         if (byteBuf.readUnsignedByte() != 1) {
/*     */           return;
/*     */         }
/*     */         
/*  45 */         if (byteBuf.isReadable()) {
/*  46 */           if (!isLegacyQuery(byteBuf)) {
/*     */             return;
/*     */           }
/*     */           
/*  50 */           LOGGER.debug("Ping: (1.6) from {}", socketAddress);
/*     */         } else {
/*  52 */           LOGGER.debug("Ping: (1.4-1.5.x) from {}", socketAddress);
/*     */         } 
/*     */         
/*  55 */         String string = getResponse(this.server);
/*  56 */         reply(ctx, createBuf(ctx.alloc(), string));
/*     */       } 
/*     */       
/*  59 */       byteBuf.release();
/*  60 */       bl = false;
/*  61 */     } catch (RuntimeException runtimeException) {
/*     */     
/*     */     } finally {
/*  64 */       if (bl) {
/*  65 */         byteBuf.resetReaderIndex();
/*  66 */         ctx.channel().pipeline().remove((ChannelHandler)this);
/*  67 */         ctx.fireChannelRead(msg);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isLegacyQuery(ByteBuf buf) {
/*  73 */     short s = buf.readUnsignedByte();
/*  74 */     if (s != 250) {
/*  75 */       return false;
/*     */     }
/*  77 */     String string = LegacyQueries.read(buf);
/*  78 */     if (!"MC|PingHost".equals(string)) {
/*  79 */       return false;
/*     */     }
/*  81 */     int i = buf.readUnsignedShort();
/*  82 */     if (buf.readableBytes() != i) {
/*  83 */       return false;
/*     */     }
/*  85 */     short t = buf.readUnsignedByte();
/*  86 */     if (t < 73) {
/*  87 */       return false;
/*     */     }
/*  89 */     String string2 = LegacyQueries.read(buf);
/*  90 */     int j = buf.readInt();
/*  91 */     return !(j > 65535);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String getResponseFor1_2(QueryableServer server) {
/*  99 */     return String.format(Locale.ROOT, "%s§%d§%d", new Object[] { server.getServerMotd(), Integer.valueOf(server.getCurrentPlayerCount()), Integer.valueOf(server.getMaxPlayerCount()) });
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getResponse(QueryableServer server) {
/* 104 */     return String.format(Locale.ROOT, "§1\000%d\000%s\000%s\000%d\000%d", new Object[] { Integer.valueOf(127), server.getVersion(), server.getServerMotd(), Integer.valueOf(server.getCurrentPlayerCount()), Integer.valueOf(server.getMaxPlayerCount()) });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void reply(ChannelHandlerContext context, ByteBuf buf) {
/* 115 */     context.pipeline().firstContext().writeAndFlush(buf).addListener((GenericFutureListener)ChannelFutureListener.CLOSE);
/*     */   }
/*     */   
/*     */   private static ByteBuf createBuf(ByteBufAllocator allocator, String string) {
/* 119 */     ByteBuf byteBuf = allocator.buffer();
/* 120 */     byteBuf.writeByte(255);
/* 121 */     LegacyQueries.write(byteBuf, string);
/* 122 */     return byteBuf;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\LegacyQueryHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */