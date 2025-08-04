/*     */ package net.minecraft.network;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.Queues;
/*     */ import com.google.common.util.concurrent.ThreadFactoryBuilder;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.bootstrap.Bootstrap;
/*     */ import io.netty.channel.Channel;
/*     */ import io.netty.channel.ChannelException;
/*     */ import io.netty.channel.ChannelFuture;
/*     */ import io.netty.channel.ChannelFutureListener;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelInboundHandler;
/*     */ import io.netty.channel.ChannelInitializer;
/*     */ import io.netty.channel.ChannelOption;
/*     */ import io.netty.channel.ChannelOutboundHandler;
/*     */ import io.netty.channel.ChannelOutboundHandlerAdapter;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.channel.ChannelPromise;
/*     */ import io.netty.channel.DefaultEventLoopGroup;
/*     */ import io.netty.channel.EventLoopGroup;
/*     */ import io.netty.channel.SimpleChannelInboundHandler;
/*     */ import io.netty.channel.epoll.Epoll;
/*     */ import io.netty.channel.epoll.EpollEventLoopGroup;
/*     */ import io.netty.channel.epoll.EpollSocketChannel;
/*     */ import io.netty.channel.local.LocalChannel;
/*     */ import io.netty.channel.nio.NioEventLoopGroup;
/*     */ import io.netty.channel.socket.nio.NioSocketChannel;
/*     */ import io.netty.handler.flow.FlowControlHandler;
/*     */ import io.netty.handler.timeout.ReadTimeoutHandler;
/*     */ import io.netty.util.concurrent.GenericFutureListener;
/*     */ import java.net.InetSocketAddress;
/*     */ import java.net.SocketAddress;
/*     */ import java.util.Objects;
/*     */ import java.util.Queue;
/*     */ import java.util.concurrent.RejectedExecutionException;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import javax.crypto.Cipher;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.network.encryption.PacketDecryptor;
/*     */ import net.minecraft.network.encryption.PacketEncryptor;
/*     */ import net.minecraft.network.handler.DecoderHandler;
/*     */ import net.minecraft.network.handler.EncoderHandler;
/*     */ import net.minecraft.network.handler.LocalBufPacker;
/*     */ import net.minecraft.network.handler.LocalBufUnpacker;
/*     */ import net.minecraft.network.handler.NetworkStateTransitions;
/*     */ import net.minecraft.network.handler.PacketBundleHandler;
/*     */ import net.minecraft.network.handler.PacketBundler;
/*     */ import net.minecraft.network.handler.PacketDeflater;
/*     */ import net.minecraft.network.handler.PacketInflater;
/*     */ import net.minecraft.network.handler.PacketSizeLogHandler;
/*     */ import net.minecraft.network.handler.PacketSizeLogger;
/*     */ import net.minecraft.network.handler.PacketUnbundler;
/*     */ import net.minecraft.network.handler.SizePrepender;
/*     */ import net.minecraft.network.handler.SplitterHandler;
/*     */ import net.minecraft.network.listener.ClientLoginPacketListener;
/*     */ import net.minecraft.network.listener.ClientPacketListener;
/*     */ import net.minecraft.network.listener.ClientQueryPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerHandshakePacketListener;
/*     */ import net.minecraft.network.listener.TickablePacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
/*     */ import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
/*     */ import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*     */ import net.minecraft.network.state.HandshakeStates;
/*     */ import net.minecraft.network.state.LoginStates;
/*     */ import net.minecraft.network.state.NetworkState;
/*     */ import net.minecraft.network.state.QueryStates;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ import org.slf4j.Marker;
/*     */ import org.slf4j.MarkerFactory;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClientConnection
/*     */   extends SimpleChannelInboundHandler<Packet<?>>
/*     */ {
/*     */   private static final float CURRENT_PACKET_COUNTER_WEIGHT = 0.75F;
/* 104 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final Marker NETWORK_PACKETS_MARKER; public static final Marker PACKET_RECEIVED_MARKER; public static final Marker NETWORK_MARKER = MarkerFactory.getMarker("NETWORK"); public static final Marker PACKET_SENT_MARKER; static { NETWORK_PACKETS_MARKER = (Marker)Util.make(MarkerFactory.getMarker("NETWORK_PACKETS"), marker -> marker.add(NETWORK_MARKER));
/* 105 */     PACKET_RECEIVED_MARKER = (Marker)Util.make(MarkerFactory.getMarker("PACKET_RECEIVED"), marker -> marker.add(NETWORK_PACKETS_MARKER));
/* 106 */     PACKET_SENT_MARKER = (Marker)Util.make(MarkerFactory.getMarker("PACKET_SENT"), marker -> marker.add(NETWORK_PACKETS_MARKER)); } public static final Supplier<NioEventLoopGroup> CLIENT_IO_GROUP = (Supplier<NioEventLoopGroup>)Suppliers.memoize(() -> new NioEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Client IO #%d").setDaemon(true).build())); public static final Supplier<EpollEventLoopGroup> EPOLL_CLIENT_IO_GROUP = (Supplier<EpollEventLoopGroup>)Suppliers.memoize(() -> new EpollEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build())); public static final Supplier<DefaultEventLoopGroup> LOCAL_CLIENT_IO_GROUP = (Supplier<DefaultEventLoopGroup>)Suppliers.memoize(() -> new DefaultEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Local Client IO #%d").setDaemon(true).build())); private static final NetworkState<ServerHandshakePacketListener> C2S_HANDSHAKE_STATE = HandshakeStates.C2S;
/*     */   
/*     */   private final NetworkSide side;
/*     */   
/*     */   private volatile boolean duringLogin;
/*     */   
/*     */   private final Queue<Consumer<ClientConnection>> queuedTasks;
/*     */   
/*     */   private Channel channel;
/*     */   
/*     */   private SocketAddress address;
/*     */   
/*     */   @Nullable
/*     */   private volatile PacketListener prePlayStateListener;
/*     */   
/*     */   @Nullable
/*     */   private volatile PacketListener packetListener;
/*     */   
/*     */   @Nullable
/*     */   private DisconnectionInfo disconnectionInfo;
/*     */   
/*     */   private boolean encrypted;
/*     */   
/*     */   private boolean disconnected;
/*     */   
/*     */   private int packetsReceivedCounter;
/*     */   
/*     */   private int packetsSentCounter;
/*     */   
/*     */   private float averagePacketsReceived;
/*     */   private float averagePacketsSent;
/*     */   private int ticks;
/*     */   private boolean errored;
/*     */   @Nullable
/*     */   private volatile DisconnectionInfo pendingDisconnectionInfo;
/*     */   @Nullable
/*     */   PacketSizeLogger packetSizeLogger;
/*     */   
/*     */   public ClientConnection(NetworkSide side) {
/* 145 */     this.duringLogin = true; this.queuedTasks = Queues.newConcurrentLinkedQueue(); this.side = side;
/*     */   }
/*     */ 
/*     */   
/*     */   public void channelActive(ChannelHandlerContext context) throws Exception {
/* 150 */     super.channelActive(context);
/* 151 */     this.channel = context.channel();
/* 152 */     this.address = this.channel.remoteAddress();
/* 153 */     if (this.pendingDisconnectionInfo != null) {
/* 154 */       disconnect(this.pendingDisconnectionInfo);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void channelInactive(ChannelHandlerContext context) {
/* 160 */     disconnect((Text)Text.translatable("disconnect.endOfStream"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void exceptionCaught(ChannelHandlerContext context, Throwable ex) {
/* 165 */     if (ex instanceof net.minecraft.network.handler.PacketException) {
/* 166 */       LOGGER.debug("Skipping packet due to errors", ex.getCause()); return;
/*     */     } 
/* 168 */     boolean bl = !this.errored;
/* 169 */     this.errored = true;
/* 170 */     if (!this.channel.isOpen())
/* 171 */       return;  if (ex instanceof io.netty.handler.timeout.TimeoutException) {
/* 172 */       LOGGER.debug("Timeout", ex);
/* 173 */       disconnect((Text)Text.translatable("disconnect.timeout"));
/*     */     } else {
/* 175 */       DisconnectionInfo disconnectionInfo; MutableText mutableText = Text.translatable("disconnect.genericReason", new Object[] { "Internal Exception: " + String.valueOf(ex) });
/* 176 */       PacketListener packetListener = this.packetListener;
/*     */       
/* 178 */       if (packetListener != null) {
/* 179 */         disconnectionInfo = packetListener.createDisconnectionInfo((Text)mutableText, ex);
/*     */       } else {
/* 181 */         disconnectionInfo = new DisconnectionInfo((Text)mutableText);
/*     */       } 
/*     */       
/* 184 */       if (bl) {
/* 185 */         LOGGER.debug("Failed to sent packet", ex);
/* 186 */         if (getOppositeSide() == NetworkSide.CLIENTBOUND) {
/* 187 */           Packet<?> packet = this.duringLogin ? (Packet<?>)new LoginDisconnectS2CPacket((Text)mutableText) : (Packet<?>)new DisconnectS2CPacket((Text)mutableText);
/* 188 */           send(packet, PacketCallbacks.always(() -> disconnect(disconnectionInfo)));
/*     */         } else {
/* 190 */           disconnect(disconnectionInfo);
/*     */         } 
/*     */         
/* 193 */         tryDisableAutoRead();
/*     */       } else {
/* 195 */         LOGGER.debug("Double fault", ex);
/* 196 */         disconnect(disconnectionInfo);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void channelRead0(ChannelHandlerContext channelHandlerContext, Packet<?> packet) {
/* 204 */     if (!this.channel.isOpen())
/* 205 */       return;  PacketListener packetListener = this.packetListener;
/* 206 */     if (packetListener == null) {
/* 207 */       throw new IllegalStateException("Received a packet before the packet listener was initialized");
/*     */     }
/* 209 */     if (packetListener.accepts(packet)) {
/*     */       
/* 211 */       try { handlePacket(packet, packetListener); }
/* 212 */       catch (OffThreadException offThreadException) {  }
/* 213 */       catch (RejectedExecutionException rejectedExecutionException)
/* 214 */       { disconnect((Text)Text.translatable("multiplayer.disconnect.server_shutdown")); }
/* 215 */       catch (ClassCastException classCastException)
/* 216 */       { LOGGER.error("Received {} that couldn't be processed", packet.getClass(), classCastException);
/* 217 */         disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_packet")); }
/*     */ 
/*     */       
/* 220 */       this.packetsReceivedCounter++;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends PacketListener> void handlePacket(Packet<T> packet, PacketListener listener) {
/* 227 */     packet.apply(listener);
/*     */   }
/*     */   
/*     */   private void setPacketListener(NetworkState<?> state, PacketListener listener) {
/* 231 */     Validate.notNull(listener, "packetListener", new Object[0]);
/* 232 */     NetworkSide networkSide = listener.getSide();
/* 233 */     if (networkSide != this.side) {
/* 234 */       throw new IllegalStateException("Trying to set listener for wrong side: connection is " + String.valueOf(this.side) + ", but listener is " + String.valueOf(networkSide));
/*     */     }
/* 236 */     NetworkPhase networkPhase = listener.getPhase();
/* 237 */     if (state.id() != networkPhase) {
/* 238 */       throw new IllegalStateException("Listener protocol (" + String.valueOf(networkPhase) + ") does not match requested one " + String.valueOf(state));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void syncUninterruptibly(ChannelFuture future) {
/*     */     try {
/* 245 */       future.syncUninterruptibly();
/* 246 */     } catch (Exception exception) {
/* 247 */       if (exception instanceof java.nio.channels.ClosedChannelException) {
/* 248 */         LOGGER.info("Connection closed during protocol change"); return;
/*     */       } 
/* 250 */       throw exception;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends PacketListener> void transitionInbound(NetworkState<T> state, T packetListener) {
/* 256 */     setPacketListener(state, (PacketListener)packetListener);
/* 257 */     if (state.side() != getSide()) {
/* 258 */       throw new IllegalStateException("Invalid inbound protocol: " + String.valueOf(state.id()));
/*     */     }
/* 260 */     this.packetListener = (PacketListener)packetListener;
/* 261 */     this.prePlayStateListener = null;
/* 262 */     NetworkStateTransitions.DecoderTransitioner decoderTransitioner = NetworkStateTransitions.decoderTransitioner(state);
/* 263 */     PacketBundleHandler packetBundleHandler = state.bundleHandler();
/* 264 */     if (packetBundleHandler != null) {
/* 265 */       PacketBundler packetBundler = new PacketBundler(packetBundleHandler);
/* 266 */       decoderTransitioner = decoderTransitioner.andThen(context -> context.pipeline().addAfter("decoder", "bundler", (ChannelHandler)packetBundler));
/*     */     } 
/*     */     
/* 269 */     syncUninterruptibly(this.channel.writeAndFlush(decoderTransitioner));
/*     */   }
/*     */ 
/*     */   
/*     */   public void transitionOutbound(NetworkState<?> newState) {
/* 274 */     if (newState.side() != getOppositeSide()) {
/* 275 */       throw new IllegalStateException("Invalid outbound protocol: " + String.valueOf(newState.id()));
/*     */     }
/* 277 */     NetworkStateTransitions.EncoderTransitioner encoderTransitioner = NetworkStateTransitions.encoderTransitioner(newState);
/* 278 */     PacketBundleHandler packetBundleHandler = newState.bundleHandler();
/* 279 */     if (packetBundleHandler != null) {
/* 280 */       PacketUnbundler packetUnbundler = new PacketUnbundler(packetBundleHandler);
/* 281 */       encoderTransitioner = encoderTransitioner.andThen(context -> context.pipeline().addAfter("encoder", "unbundler", (ChannelHandler)packetUnbundler));
/*     */     } 
/*     */     
/* 284 */     boolean bl = (newState.id() == NetworkPhase.LOGIN);
/* 285 */     syncUninterruptibly(this.channel.writeAndFlush(encoderTransitioner.andThen(context -> this.duringLogin = bl)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialPacketListener(PacketListener packetListener) {
/* 297 */     if (this.packetListener != null)
/* 298 */       throw new IllegalStateException("Listener already set"); 
/* 299 */     if (this.side != NetworkSide.SERVERBOUND || packetListener
/* 300 */       .getSide() != NetworkSide.SERVERBOUND || packetListener
/* 301 */       .getPhase() != C2S_HANDSHAKE_STATE.id())
/*     */     {
/*     */       
/* 304 */       throw new IllegalStateException("Invalid initial listener"); } 
/*     */     this.packetListener = packetListener;
/*     */   }
/*     */   
/*     */   public void connect(String address, int port, ClientQueryPacketListener listener) {
/* 309 */     connect(address, port, QueryStates.C2S, QueryStates.S2C, listener, ConnectionIntent.STATUS);
/*     */   }
/*     */   
/*     */   public void connect(String address, int port, ClientLoginPacketListener listener) {
/* 313 */     connect(address, port, LoginStates.C2S, LoginStates.S2C, listener, ConnectionIntent.LOGIN);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <S extends net.minecraft.network.listener.ServerPacketListener, C extends ClientPacketListener> void connect(String address, int port, NetworkState<S> outboundState, NetworkState<C> inboundState, C prePlayStateListener, boolean transfer) {
/* 319 */     connect(address, port, outboundState, inboundState, prePlayStateListener, transfer ? ConnectionIntent.TRANSFER : ConnectionIntent.LOGIN);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <S extends net.minecraft.network.listener.ServerPacketListener, C extends ClientPacketListener> void connect(String address, int port, NetworkState<S> outboundState, NetworkState<C> inboundState, C prePlayStateListener, ConnectionIntent intent) {
/* 325 */     if (outboundState.id() != inboundState.id()) {
/* 326 */       throw new IllegalStateException("Mismatched initial protocols");
/*     */     }
/* 328 */     this.prePlayStateListener = (PacketListener)prePlayStateListener;
/* 329 */     submit(connection -> {
/*     */           transitionInbound(networkState, clientPacketListener);
/*     */           connection.sendImmediately((Packet<?>)new HandshakeC2SPacket(SharedConstants.getGameVersion().protocolVersion(), string, i, connectionIntent), null, true);
/*     */           transitionOutbound(networkState2);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void send(Packet<?> packet) {
/* 338 */     send(packet, null);
/*     */   }
/*     */   
/*     */   public void send(Packet<?> packet, @Nullable ChannelFutureListener channelFutureListener) {
/* 342 */     send(packet, channelFutureListener, true);
/*     */   }
/*     */   
/*     */   public void send(Packet<?> packet, @Nullable ChannelFutureListener channelFutureListener, boolean flush) {
/* 346 */     if (isOpen()) {
/* 347 */       handleQueuedTasks();
/* 348 */       sendImmediately(packet, channelFutureListener, flush);
/*     */     } else {
/* 350 */       this.queuedTasks.add(connection -> connection.sendImmediately(packet, channelFutureListener, bl));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void submit(Consumer<ClientConnection> task) {
/* 355 */     if (isOpen()) {
/* 356 */       handleQueuedTasks();
/* 357 */       task.accept(this);
/*     */     } else {
/* 359 */       this.queuedTasks.add(task);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendImmediately(Packet<?> packet, @Nullable ChannelFutureListener channelFutureListener, boolean flush) {
/* 364 */     this.packetsSentCounter++;
/* 365 */     if (this.channel.eventLoop().inEventLoop()) {
/* 366 */       sendInternal(packet, channelFutureListener, flush);
/*     */     } else {
/* 368 */       this.channel.eventLoop().execute(() -> sendInternal(packet, channelFutureListener, bl));
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendInternal(Packet<?> packet, @Nullable ChannelFutureListener channelFutureListener, boolean flush) {
/* 373 */     if (channelFutureListener != null) {
/* 374 */       ChannelFuture channelFuture = flush ? this.channel.writeAndFlush(packet) : this.channel.write(packet);
/* 375 */       channelFuture.addListener((GenericFutureListener)channelFutureListener);
/* 376 */     } else if (flush) {
/* 377 */       this.channel.writeAndFlush(packet, this.channel.voidPromise());
/*     */     } else {
/* 379 */       this.channel.write(packet, this.channel.voidPromise());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void flush() {
/* 384 */     if (isOpen()) {
/* 385 */       flushInternal();
/*     */     } else {
/* 387 */       this.queuedTasks.add(ClientConnection::flushInternal);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void flushInternal() {
/* 392 */     if (this.channel.eventLoop().inEventLoop()) {
/* 393 */       this.channel.flush();
/*     */     } else {
/* 395 */       this.channel.eventLoop().execute(() -> this.channel.flush());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void handleQueuedTasks() {
/* 400 */     if (this.channel == null || !this.channel.isOpen())
/* 401 */       return;  synchronized (this.queuedTasks) {
/*     */       Consumer<ClientConnection> consumer;
/* 403 */       while ((consumer = this.queuedTasks.poll()) != null) {
/* 404 */         consumer.accept(this);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 411 */     handleQueuedTasks();
/* 412 */     PacketListener packetListener = this.packetListener; if (packetListener instanceof TickablePacketListener) { TickablePacketListener tickablePacketListener = (TickablePacketListener)packetListener;
/* 413 */       tickablePacketListener.tick(); }
/*     */ 
/*     */     
/* 416 */     if (!isOpen() && !this.disconnected) {
/* 417 */       handleDisconnection();
/*     */     }
/*     */     
/* 420 */     if (this.channel != null) {
/* 421 */       this.channel.flush();
/*     */     }
/*     */     
/* 424 */     if (this.ticks++ % 20 == 0) {
/* 425 */       updateStats();
/*     */     }
/*     */     
/* 428 */     if (this.packetSizeLogger != null) {
/* 429 */       this.packetSizeLogger.push();
/*     */     }
/*     */   }
/*     */   
/*     */   protected void updateStats() {
/* 434 */     this.averagePacketsSent = MathHelper.lerp(0.75F, this.packetsSentCounter, this.averagePacketsSent);
/* 435 */     this.averagePacketsReceived = MathHelper.lerp(0.75F, this.packetsReceivedCounter, this.averagePacketsReceived);
/* 436 */     this.packetsSentCounter = 0;
/* 437 */     this.packetsReceivedCounter = 0;
/*     */   }
/*     */   
/*     */   public SocketAddress getAddress() {
/* 441 */     return this.address;
/*     */   }
/*     */   
/*     */   public String getAddressAsString(boolean logIps) {
/* 445 */     if (this.address == null) {
/* 446 */       return "local";
/*     */     }
/* 448 */     return logIps ? this.address.toString() : "IP hidden";
/*     */   }
/*     */ 
/*     */   
/*     */   public void disconnect(Text disconnectReason) {
/* 453 */     disconnect(new DisconnectionInfo(disconnectReason));
/*     */   }
/*     */   
/*     */   public void disconnect(DisconnectionInfo disconnectionInfo) {
/* 457 */     if (this.channel == null) {
/* 458 */       this.pendingDisconnectionInfo = disconnectionInfo;
/*     */     }
/*     */     
/* 461 */     if (isOpen()) {
/* 462 */       this.channel.close().awaitUninterruptibly();
/* 463 */       this.disconnectionInfo = disconnectionInfo;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isLocal() {
/* 468 */     return (this.channel instanceof LocalChannel || this.channel instanceof io.netty.channel.local.LocalServerChannel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NetworkSide getSide() {
/* 476 */     return this.side;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NetworkSide getOppositeSide() {
/* 484 */     return this.side.getOpposite();
/*     */   }
/*     */   
/*     */   public static ClientConnection connect(InetSocketAddress address, boolean useEpoll, @Nullable MultiValueDebugSampleLogImpl packetSizeLog) {
/* 488 */     ClientConnection clientConnection = new ClientConnection(NetworkSide.CLIENTBOUND);
/* 489 */     if (packetSizeLog != null) {
/* 490 */       clientConnection.resetPacketSizeLog(packetSizeLog);
/*     */     }
/*     */     
/* 493 */     ChannelFuture channelFuture = connect(address, useEpoll, clientConnection);
/* 494 */     channelFuture.syncUninterruptibly();
/* 495 */     return clientConnection;
/*     */   }
/*     */   
/*     */   public static ChannelFuture connect(InetSocketAddress address, boolean useEpoll, ClientConnection connection) {
/*     */     Class<NioSocketChannel> clazz;
/*     */     EventLoopGroup eventLoopGroup;
/* 501 */     if (Epoll.isAvailable() && useEpoll) {
/* 502 */       Class<EpollSocketChannel> clazz1 = EpollSocketChannel.class;
/* 503 */       eventLoopGroup = (EventLoopGroup)EPOLL_CLIENT_IO_GROUP.get();
/*     */     } else {
/* 505 */       clazz = NioSocketChannel.class;
/* 506 */       eventLoopGroup = (EventLoopGroup)CLIENT_IO_GROUP.get();
/*     */     } 
/*     */     
/* 509 */     return ((Bootstrap)((Bootstrap)((Bootstrap)(new Bootstrap()).group(eventLoopGroup)).handler((ChannelHandler)new ChannelInitializer<Channel>(connection)
/*     */         {
/*     */           protected void initChannel(Channel channel) {
/*     */             try {
/* 513 */               channel.config().setOption(ChannelOption.TCP_NODELAY, Boolean.valueOf(true));
/* 514 */             } catch (ChannelException channelException) {}
/*     */ 
/*     */             
/* 517 */             ChannelPipeline channelPipeline = channel.pipeline().addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(30));
/* 518 */             ClientConnection.addHandlers(channelPipeline, NetworkSide.CLIENTBOUND, false, this.field_11663.packetSizeLogger);
/* 519 */             this.field_11663.addFlowControlHandler(channelPipeline);
/*     */           }
/* 521 */         })).channel(clazz)).connect(address.getAddress(), address.getPort());
/*     */   }
/*     */   
/*     */   private static String getOutboundHandlerName(boolean sendingSide) {
/* 525 */     return sendingSide ? "encoder" : "outbound_config";
/*     */   }
/*     */   
/*     */   private static String getInboundHandlerName(boolean receivingSide) {
/* 529 */     return receivingSide ? "decoder" : "inbound_config";
/*     */   }
/*     */   
/*     */   public void addFlowControlHandler(ChannelPipeline pipeline) {
/* 533 */     pipeline.addLast("hackfix", (ChannelHandler)new ChannelOutboundHandlerAdapter(this)
/*     */         {
/*     */           public void write(ChannelHandlerContext context, Object value, ChannelPromise promise) throws Exception {
/* 536 */             super.write(context, value, promise);
/*     */           }
/* 538 */         }).addLast("packet_handler", (ChannelHandler)this);
/*     */   }
/*     */   
/*     */   public static void addHandlers(ChannelPipeline pipeline, NetworkSide side, boolean local, @Nullable PacketSizeLogger packetSizeLogger) {
/* 542 */     NetworkSide networkSide = side.getOpposite();
/* 543 */     boolean bl = (side == NetworkSide.SERVERBOUND);
/* 544 */     boolean bl2 = (networkSide == NetworkSide.SERVERBOUND);
/* 545 */     pipeline.addLast("splitter", (ChannelHandler)getSplitter(packetSizeLogger, local))
/* 546 */       .addLast(new ChannelHandler[] { (ChannelHandler)new FlowControlHandler()
/* 547 */         }).addLast(getInboundHandlerName(bl), bl ? (ChannelHandler)new DecoderHandler(C2S_HANDSHAKE_STATE) : (ChannelHandler)new NetworkStateTransitions.InboundConfigurer())
/* 548 */       .addLast("prepender", (ChannelHandler)getPrepender(local))
/* 549 */       .addLast(getOutboundHandlerName(bl2), bl2 ? (ChannelHandler)new EncoderHandler(C2S_HANDSHAKE_STATE) : (ChannelHandler)new NetworkStateTransitions.OutboundConfigurer());
/*     */   }
/*     */   
/*     */   private static ChannelOutboundHandler getPrepender(boolean local) {
/* 553 */     return local ? (ChannelOutboundHandler)new LocalBufPacker() : (ChannelOutboundHandler)new SizePrepender();
/*     */   }
/*     */   
/*     */   private static ChannelInboundHandler getSplitter(@Nullable PacketSizeLogger packetSizeLogger, boolean local) {
/* 557 */     if (!local) {
/* 558 */       return (ChannelInboundHandler)new SplitterHandler(packetSizeLogger);
/*     */     }
/* 560 */     return (ChannelInboundHandler)((packetSizeLogger != null) ? new PacketSizeLogHandler(packetSizeLogger) : new LocalBufUnpacker());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void addLocalValidator(ChannelPipeline pipeline, NetworkSide side) {
/* 565 */     addHandlers(pipeline, side, true, null);
/*     */   }
/*     */   
/*     */   public static ClientConnection connectLocal(SocketAddress address) {
/* 569 */     ClientConnection clientConnection = new ClientConnection(NetworkSide.CLIENTBOUND);
/* 570 */     ((Bootstrap)((Bootstrap)((Bootstrap)(new Bootstrap()).group((EventLoopGroup)LOCAL_CLIENT_IO_GROUP.get())).handler((ChannelHandler)new ChannelInitializer<Channel>(clientConnection)
/*     */         {
/*     */           protected void initChannel(Channel channel) {
/* 573 */             ChannelPipeline channelPipeline = channel.pipeline();
/* 574 */             ClientConnection.addLocalValidator(channelPipeline, NetworkSide.CLIENTBOUND);
/* 575 */             this.field_48517.addFlowControlHandler(channelPipeline);
/*     */           }
/* 577 */         })).channel(LocalChannel.class)).connect(address).syncUninterruptibly();
/* 578 */     return clientConnection;
/*     */   }
/*     */   
/*     */   public void setupEncryption(Cipher decryptionCipher, Cipher encryptionCipher) {
/* 582 */     this.encrypted = true;
/* 583 */     this.channel.pipeline().addBefore("splitter", "decrypt", (ChannelHandler)new PacketDecryptor(decryptionCipher));
/* 584 */     this.channel.pipeline().addBefore("prepender", "encrypt", (ChannelHandler)new PacketEncryptor(encryptionCipher));
/*     */   }
/*     */   
/*     */   public boolean isEncrypted() {
/* 588 */     return this.encrypted;
/*     */   }
/*     */   
/*     */   public boolean isOpen() {
/* 592 */     return (this.channel != null && this.channel.isOpen());
/*     */   }
/*     */   
/*     */   public boolean isChannelAbsent() {
/* 596 */     return (this.channel == null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PacketListener getPacketListener() {
/* 601 */     return this.packetListener;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DisconnectionInfo getDisconnectionInfo() {
/* 606 */     return this.disconnectionInfo;
/*     */   }
/*     */   
/*     */   public void tryDisableAutoRead() {
/* 610 */     if (this.channel != null) {
/* 611 */       this.channel.config().setAutoRead(false);
/*     */     }
/*     */   }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCompressionThreshold(int compressionThreshold, boolean rejectsBadPackets) {
/* 629 */     if (compressionThreshold >= 0) {
/* 630 */       ChannelHandler channelHandler = this.channel.pipeline().get("decompress"); if (channelHandler instanceof PacketInflater) { PacketInflater packetInflater = (PacketInflater)channelHandler;
/* 631 */         packetInflater.setCompressionThreshold(compressionThreshold, rejectsBadPackets); }
/*     */       else
/* 633 */       { this.channel.pipeline().addAfter("splitter", "decompress", (ChannelHandler)new PacketInflater(compressionThreshold, rejectsBadPackets)); }
/*     */ 
/*     */       
/* 636 */       channelHandler = this.channel.pipeline().get("compress"); if (channelHandler instanceof PacketDeflater) { PacketDeflater packetDeflater = (PacketDeflater)channelHandler;
/* 637 */         packetDeflater.setCompressionThreshold(compressionThreshold); }
/*     */       else
/* 639 */       { this.channel.pipeline().addAfter("prepender", "compress", (ChannelHandler)new PacketDeflater(compressionThreshold)); }
/*     */     
/*     */     } else {
/* 642 */       if (this.channel.pipeline().get("decompress") instanceof PacketInflater) {
/* 643 */         this.channel.pipeline().remove("decompress");
/*     */       }
/*     */       
/* 646 */       if (this.channel.pipeline().get("compress") instanceof PacketDeflater) {
/* 647 */         this.channel.pipeline().remove("compress");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void handleDisconnection() {
/* 653 */     if (this.channel == null || this.channel.isOpen())
/* 654 */       return;  if (this.disconnected) {
/* 655 */       LOGGER.warn("handleDisconnection() called twice"); return;
/*     */     } 
/* 657 */     this.disconnected = true;
/* 658 */     PacketListener packetListener = getPacketListener();
/* 659 */     PacketListener packetListener2 = (packetListener != null) ? packetListener : this.prePlayStateListener;
/* 660 */     if (packetListener2 != null) {
/*     */       
/* 662 */       DisconnectionInfo disconnectionInfo = Objects.<DisconnectionInfo>requireNonNullElseGet(getDisconnectionInfo(), () -> new DisconnectionInfo((Text)Text.translatable("multiplayer.disconnect.generic")));
/*     */       
/* 664 */       packetListener2.onDisconnected(disconnectionInfo);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAveragePacketsReceived() {
/* 671 */     return this.averagePacketsReceived;
/*     */   }
/*     */   
/*     */   public float getAveragePacketsSent() {
/* 675 */     return this.averagePacketsSent;
/*     */   }
/*     */   
/*     */   public void resetPacketSizeLog(MultiValueDebugSampleLogImpl log) {
/* 679 */     this.packetSizeLogger = new PacketSizeLogger(log);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\ClientConnection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */