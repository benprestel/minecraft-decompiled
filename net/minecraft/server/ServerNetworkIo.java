/*     */ package net.minecraft.server;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.util.concurrent.ThreadFactoryBuilder;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.bootstrap.ServerBootstrap;
/*     */ import io.netty.channel.Channel;
/*     */ import io.netty.channel.ChannelException;
/*     */ import io.netty.channel.ChannelFuture;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelInboundHandlerAdapter;
/*     */ import io.netty.channel.ChannelInitializer;
/*     */ import io.netty.channel.ChannelOption;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.channel.EventLoopGroup;
/*     */ import io.netty.channel.epoll.Epoll;
/*     */ import io.netty.channel.epoll.EpollEventLoopGroup;
/*     */ import io.netty.channel.epoll.EpollServerSocketChannel;
/*     */ import io.netty.channel.local.LocalAddress;
/*     */ import io.netty.channel.local.LocalServerChannel;
/*     */ import io.netty.channel.nio.NioEventLoopGroup;
/*     */ import io.netty.channel.socket.nio.NioServerSocketChannel;
/*     */ import io.netty.handler.timeout.ReadTimeoutHandler;
/*     */ import io.netty.util.HashedWheelTimer;
/*     */ import io.netty.util.Timeout;
/*     */ import io.netty.util.Timer;
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.Collections;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.NetworkSide;
/*     */ import net.minecraft.network.PacketCallbacks;
/*     */ import net.minecraft.network.RateLimitedConnection;
/*     */ import net.minecraft.network.handler.LegacyQueryHandler;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
/*     */ import net.minecraft.server.network.LocalServerHandshakeNetworkHandler;
/*     */ import net.minecraft.server.network.ServerHandshakeNetworkHandler;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class ServerNetworkIo
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final Supplier<NioEventLoopGroup> DEFAULT_CHANNEL = (Supplier<NioEventLoopGroup>)Suppliers.memoize(() -> new NioEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Server IO #%d").setDaemon(true).build()));
/*     */   public static final Supplier<EpollEventLoopGroup> EPOLL_CHANNEL = (Supplier<EpollEventLoopGroup>)Suppliers.memoize(() -> new EpollEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Epoll Server IO #%d").setDaemon(true).build()));
/*     */   final MinecraftServer server;
/*     */   public volatile boolean active;
/*     */   private final List<ChannelFuture> channels;
/*     */   final List<ClientConnection> connections;
/*     */   
/*     */   public ServerNetworkIo(MinecraftServer server) {
/*  65 */     this.channels = Collections.synchronizedList(Lists.newArrayList()); this.connections = Collections.synchronizedList(Lists.newArrayList()); this.server = server;
/*  66 */     this.active = true;
/*     */   }
/*     */   
/*     */   public void bind(@Nullable InetAddress address, int port) throws IOException {
/*  70 */     synchronized (this.channels) {
/*     */       Class<NioServerSocketChannel> clazz;
/*     */       EventLoopGroup eventLoopGroup;
/*  73 */       if (Epoll.isAvailable() && this.server.isUsingNativeTransport()) {
/*  74 */         Class<EpollServerSocketChannel> clazz1 = EpollServerSocketChannel.class;
/*  75 */         eventLoopGroup = (EventLoopGroup)EPOLL_CHANNEL.get();
/*  76 */         LOGGER.info("Using epoll channel type");
/*     */       } else {
/*  78 */         clazz = NioServerSocketChannel.class;
/*  79 */         eventLoopGroup = (EventLoopGroup)DEFAULT_CHANNEL.get();
/*  80 */         LOGGER.info("Using default channel type");
/*     */       } 
/*     */       
/*  83 */       this.channels.add(((ServerBootstrap)((ServerBootstrap)(new ServerBootstrap()).channel(clazz)).childHandler((ChannelHandler)new ChannelInitializer<Channel>(this)
/*     */             {
/*     */               protected void initChannel(Channel channel) {
/*     */                 try {
/*  87 */                   channel.config().setOption(ChannelOption.TCP_NODELAY, Boolean.valueOf(true));
/*  88 */                 } catch (ChannelException channelException) {}
/*     */ 
/*     */                 
/*  91 */                 ChannelPipeline channelPipeline = channel.pipeline().addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(30));
/*  92 */                 if (this.field_14112.server.acceptsStatusQuery()) {
/*  93 */                   channelPipeline.addLast("legacy_query", (ChannelHandler)new LegacyQueryHandler(this.field_14112.getServer()));
/*     */                 }
/*     */                 
/*  96 */                 ClientConnection.addHandlers(channelPipeline, NetworkSide.SERVERBOUND, false, null);
/*  97 */                 int i = this.field_14112.server.getRateLimit();
/*  98 */                 ClientConnection clientConnection = (i > 0) ? (ClientConnection)new RateLimitedConnection(i) : new ClientConnection(NetworkSide.SERVERBOUND);
/*  99 */                 this.field_14112.connections.add(clientConnection);
/* 100 */                 clientConnection.addFlowControlHandler(channelPipeline);
/* 101 */                 clientConnection.setInitialPacketListener((PacketListener)new ServerHandshakeNetworkHandler(this.field_14112.server, clientConnection));
/*     */               }
/* 103 */             }).group(eventLoopGroup).localAddress(address, port)).bind().syncUninterruptibly());
/*     */     } 
/*     */   }
/*     */   
/*     */   public SocketAddress bindLocal() {
/*     */     ChannelFuture channelFuture;
/* 109 */     synchronized (this.channels) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 120 */       channelFuture = ((ServerBootstrap)((ServerBootstrap)(new ServerBootstrap()).channel(LocalServerChannel.class)).childHandler((ChannelHandler)new ChannelInitializer<Channel>(this) { protected void initChannel(Channel channel) { ClientConnection clientConnection = new ClientConnection(NetworkSide.SERVERBOUND); clientConnection.setInitialPacketListener((PacketListener)new LocalServerHandshakeNetworkHandler(this.field_14113.server, clientConnection)); this.field_14113.connections.add(clientConnection); ChannelPipeline channelPipeline = channel.pipeline(); ClientConnection.addLocalValidator(channelPipeline, NetworkSide.SERVERBOUND); clientConnection.addFlowControlHandler(channelPipeline); } }).group((EventLoopGroup)DEFAULT_CHANNEL.get()).localAddress((SocketAddress)LocalAddress.ANY)).bind().syncUninterruptibly();
/* 121 */       this.channels.add(channelFuture);
/*     */     } 
/*     */     
/* 124 */     return channelFuture.channel().localAddress();
/*     */   }
/*     */   
/*     */   public void stop() {
/* 128 */     this.active = false;
/*     */     
/* 130 */     for (ChannelFuture channelFuture : this.channels) {
/*     */       try {
/* 132 */         channelFuture.channel().close().sync();
/* 133 */       } catch (InterruptedException interruptedException) {
/* 134 */         LOGGER.error("Interrupted whilst closing channel");
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void tick() {
/* 140 */     synchronized (this.connections) {
/* 141 */       Iterator<ClientConnection> iterator = this.connections.iterator();
/*     */       
/* 143 */       while (iterator.hasNext()) {
/* 144 */         ClientConnection clientConnection = iterator.next();
/* 145 */         if (clientConnection.isChannelAbsent())
/* 146 */           continue;  if (clientConnection.isOpen()) {
/*     */           try {
/* 148 */             clientConnection.tick();
/* 149 */           } catch (Exception exception) {
/* 150 */             if (clientConnection.isLocal()) {
/* 151 */               throw new CrashException(CrashReport.create(exception, "Ticking memory connection"));
/*     */             }
/*     */             
/* 154 */             LOGGER.warn("Failed to handle packet for {}", clientConnection.getAddressAsString(this.server.shouldLogIps()), exception);
/* 155 */             MutableText mutableText = Text.literal("Internal server error");
/* 156 */             clientConnection.send((net.minecraft.network.packet.Packet)new DisconnectS2CPacket((Text)mutableText), PacketCallbacks.always(() -> clientConnection.disconnect(text)));
/* 157 */             clientConnection.tryDisableAutoRead();
/*     */           }  continue;
/*     */         } 
/* 160 */         iterator.remove();
/* 161 */         clientConnection.handleDisconnection();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MinecraftServer getServer() {
/* 169 */     return this.server;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class DelayingChannelInboundHandler
/*     */     extends ChannelInboundHandlerAdapter
/*     */   {
/*     */     private static final Timer TIMER = (Timer)new HashedWheelTimer();
/*     */ 
/*     */ 
/*     */     
/*     */     private final int baseDelay;
/*     */ 
/*     */ 
/*     */     
/*     */     private final int extraDelay;
/*     */ 
/*     */ 
/*     */     
/* 190 */     private final List<Packet> packets = Lists.newArrayList(); public DelayingChannelInboundHandler(int baseDelay, int extraDelay) { this.baseDelay = baseDelay;
/* 191 */       this.extraDelay = extraDelay; }
/*     */ 
/*     */ 
/*     */     
/*     */     public void channelRead(ChannelHandlerContext ctx, Object msg) {
/* 196 */       delay(ctx, msg);
/*     */     }
/*     */     
/*     */     private void delay(ChannelHandlerContext ctx, Object msg) {
/* 200 */       int i = this.baseDelay + (int)(Math.random() * this.extraDelay);
/* 201 */       this.packets.add(new Packet(ctx, msg));
/* 202 */       TIMER.newTimeout(this::forward, i, TimeUnit.MILLISECONDS);
/*     */     }
/*     */     
/*     */     private void forward(Timeout timeout) {
/* 206 */       Packet packet = this.packets.remove(0);
/* 207 */       packet.context.fireChannelRead(packet.message);
/*     */     }
/*     */     
/*     */     private static class Packet
/*     */     {
/*     */       public final ChannelHandlerContext context;
/*     */       public final Object message;
/*     */       
/* 215 */       public Packet(ChannelHandlerContext context, Object message) { this.context = context;
/* 216 */         this.message = message; } } } private static class Packet { public final ChannelHandlerContext context; public Packet(ChannelHandlerContext context, Object message) { this.context = context; this.message = message; } public final Object message; } public List<ClientConnection> getConnections() {
/* 217 */     return this.connections;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerNetworkIo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */