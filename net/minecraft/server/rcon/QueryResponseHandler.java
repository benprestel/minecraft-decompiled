/*     */ package net.minecraft.server.rcon;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.net.DatagramPacket;
/*     */ import java.net.DatagramSocket;
/*     */ import java.net.InetAddress;
/*     */ import java.net.PortUnreachableException;
/*     */ import java.net.SocketAddress;
/*     */ import java.net.SocketTimeoutException;
/*     */ import java.net.UnknownHostException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Date;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import net.minecraft.server.dedicated.DedicatedServer;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class QueryResponseHandler extends RconBase {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String GAME_TYPE = "SMP";
/*     */   private static final String GAME_ID = "MINECRAFT";
/*     */   private static final long CLEAN_UP_THRESHOLD = 30000L;
/*     */   private static final long field_29798 = 5000L;
/*     */   private long lastQueryTime;
/*     */   private final int queryPort;
/*     */   private final int port;
/*     */   private final int maxPlayerCount;
/*     */   private final String motd;
/*     */   private final String levelName;
/*     */   private DatagramSocket socket;
/*     */   private final byte[] packetBuffer;
/*     */   private String ip;
/*     */   private String hostname;
/*     */   private final Map<SocketAddress, Query> queries;
/*     */   private final DataStreamHelper data;
/*     */   private long lastResponseTime;
/*     */   private final DedicatedServer server;
/*     */   
/*     */   private QueryResponseHandler(DedicatedServer server, int queryPort) {
/*  45 */     super("Query Listener"); this.packetBuffer = new byte[1460];
/*  46 */     this.server = server;
/*  47 */     this.queryPort = queryPort;
/*  48 */     this.hostname = server.getHostname();
/*  49 */     this.port = server.getPort();
/*  50 */     this.motd = server.getMotd();
/*  51 */     this.maxPlayerCount = server.getMaxPlayerCount();
/*  52 */     this.levelName = server.getLevelName();
/*  53 */     this.lastResponseTime = 0L;
/*  54 */     this.ip = "0.0.0.0";
/*  55 */     if (this.hostname.isEmpty() || this.ip.equals(this.hostname)) {
/*     */ 
/*     */       
/*  58 */       this.hostname = "0.0.0.0";
/*     */       
/*     */       try {
/*  61 */         InetAddress inetAddress = InetAddress.getLocalHost();
/*  62 */         this.ip = inetAddress.getHostAddress();
/*  63 */       } catch (UnknownHostException unknownHostException) {
/*  64 */         LOGGER.warn("Unable to determine local host IP, please set server-ip in server.properties", unknownHostException);
/*     */       } 
/*     */     } else {
/*     */       this.ip = this.hostname;
/*  68 */     }  this.data = new DataStreamHelper(1460);
/*  69 */     this.queries = Maps.newHashMap();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static QueryResponseHandler create(DedicatedServer server) {
/*  74 */     int i = (server.getProperties()).queryPort;
/*  75 */     if (0 >= i || 65535 < i) {
/*     */ 
/*     */ 
/*     */       
/*  79 */       LOGGER.warn("Invalid query port {} found in server.properties (queries disabled)", Integer.valueOf(i));
/*  80 */       return null;
/*     */     } 
/*     */     QueryResponseHandler queryResponseHandler = new QueryResponseHandler(server, i);
/*     */     return !queryResponseHandler.start() ? null : queryResponseHandler;
/*     */   } private void reply(byte[] buf, DatagramPacket packet) throws IOException {
/*  85 */     this.socket.send(new DatagramPacket(buf, buf.length, packet.getSocketAddress()));
/*     */   }
/*     */   
/*     */   private boolean handle(DatagramPacket packet) throws IOException { DataStreamHelper dataStreamHelper;
/*  89 */     byte[] bs = packet.getData();
/*  90 */     int i = packet.getLength();
/*  91 */     SocketAddress socketAddress = packet.getSocketAddress();
/*  92 */     LOGGER.debug("Packet len {} [{}]", Integer.valueOf(i), socketAddress);
/*  93 */     if (3 > i || -2 != bs[0] || -3 != bs[1])
/*     */     
/*     */     { 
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
/* 125 */       LOGGER.debug("Invalid packet [{}]", socketAddress);
/* 126 */       return false; }  LOGGER.debug("Packet '{}' [{}]", BufferHelper.toHex(bs[2]), socketAddress); switch (bs[2]) { case 9:
/*     */         createQuery(packet); LOGGER.debug("Challenge [{}]", socketAddress); return true;
/*     */       case 0:
/*     */         if (!isValidQuery(packet).booleanValue()) { LOGGER.debug("Invalid challenge [{}]", socketAddress); return false; }  if (15 == i) { reply(createRulesReply(packet), packet); LOGGER.debug("Rules [{}]", socketAddress); break; }
/*     */          dataStreamHelper = new DataStreamHelper(1460); dataStreamHelper.write(0); dataStreamHelper.write(getMessageBytes(packet.getSocketAddress())); dataStreamHelper.writeBytes(this.motd); dataStreamHelper.writeBytes("SMP"); dataStreamHelper.writeBytes(this.levelName); dataStreamHelper.writeBytes(Integer.toString(this.server.getCurrentPlayerCount())); dataStreamHelper.writeBytes(Integer.toString(this.maxPlayerCount)); dataStreamHelper.writeShort((short)this.port); dataStreamHelper.writeBytes(this.ip); reply(dataStreamHelper.bytes(), packet); LOGGER.debug("Status [{}]", socketAddress); break; }
/* 131 */      return true; } private byte[] createRulesReply(DatagramPacket packet) throws IOException { long l = Util.getMeasuringTimeMs();
/* 132 */     if (l < this.lastResponseTime + 5000L) {
/* 133 */       byte[] bs = this.data.bytes();
/* 134 */       byte[] cs = getMessageBytes(packet.getSocketAddress());
/* 135 */       bs[1] = cs[0];
/* 136 */       bs[2] = cs[1];
/* 137 */       bs[3] = cs[2];
/* 138 */       bs[4] = cs[3];
/* 139 */       return bs;
/*     */     } 
/* 141 */     this.lastResponseTime = l;
/* 142 */     this.data.reset();
/* 143 */     this.data.write(0);
/* 144 */     this.data.write(getMessageBytes(packet.getSocketAddress()));
/* 145 */     this.data.writeBytes("splitnum");
/* 146 */     this.data.write(128);
/* 147 */     this.data.write(0);
/* 148 */     this.data.writeBytes("hostname");
/* 149 */     this.data.writeBytes(this.motd);
/* 150 */     this.data.writeBytes("gametype");
/* 151 */     this.data.writeBytes("SMP");
/* 152 */     this.data.writeBytes("game_id");
/* 153 */     this.data.writeBytes("MINECRAFT");
/* 154 */     this.data.writeBytes("version");
/* 155 */     this.data.writeBytes(this.server.getVersion());
/* 156 */     this.data.writeBytes("plugins");
/* 157 */     this.data.writeBytes(this.server.getPlugins());
/* 158 */     this.data.writeBytes("map");
/* 159 */     this.data.writeBytes(this.levelName);
/* 160 */     this.data.writeBytes("numplayers");
/* 161 */     this.data.writeBytes("" + this.server.getCurrentPlayerCount());
/* 162 */     this.data.writeBytes("maxplayers");
/* 163 */     this.data.writeBytes("" + this.maxPlayerCount);
/* 164 */     this.data.writeBytes("hostport");
/* 165 */     this.data.writeBytes("" + this.port);
/* 166 */     this.data.writeBytes("hostip");
/* 167 */     this.data.writeBytes(this.ip);
/* 168 */     this.data.write(0);
/* 169 */     this.data.write(1);
/* 170 */     this.data.writeBytes("player_");
/* 171 */     this.data.write(0);
/* 172 */     String[] strings = this.server.getPlayerNames();
/*     */     
/* 174 */     for (String string : strings) {
/* 175 */       this.data.writeBytes(string);
/*     */     }
/*     */     
/* 178 */     this.data.write(0);
/* 179 */     return this.data.bytes(); }
/*     */ 
/*     */ 
/*     */   
/*     */   private byte[] getMessageBytes(SocketAddress address) {
/* 184 */     return ((Query)this.queries.get(address)).getMessageBytes();
/*     */   }
/*     */   
/*     */   private Boolean isValidQuery(DatagramPacket packet) {
/* 188 */     SocketAddress socketAddress = packet.getSocketAddress();
/* 189 */     if (!this.queries.containsKey(socketAddress)) {
/* 190 */       return Boolean.valueOf(false);
/*     */     }
/* 192 */     byte[] bs = packet.getData();
/* 193 */     return Boolean.valueOf((((Query)this.queries.get(socketAddress)).getId() == BufferHelper.getIntBE(bs, 7, packet.getLength())));
/*     */   }
/*     */ 
/*     */   
/*     */   private void createQuery(DatagramPacket packet) throws IOException {
/* 198 */     Query query = new Query(packet);
/* 199 */     this.queries.put(packet.getSocketAddress(), query);
/* 200 */     reply(query.getReplyBuf(), packet);
/*     */   }
/*     */   
/*     */   private void cleanUp() {
/* 204 */     if (!this.running)
/* 205 */       return;  long l = Util.getMeasuringTimeMs();
/* 206 */     if (l < this.lastQueryTime + 30000L)
/* 207 */       return;  this.lastQueryTime = l;
/* 208 */     this.queries.values().removeIf(query -> query.startedBefore(l).booleanValue());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 214 */     LOGGER.info("Query running on {}:{}", this.hostname, Integer.valueOf(this.queryPort));
/* 215 */     this.lastQueryTime = Util.getMeasuringTimeMs();
/* 216 */     DatagramPacket datagramPacket = new DatagramPacket(this.packetBuffer, this.packetBuffer.length);
/*     */     
/*     */     try {
/* 219 */       while (this.running) {
/*     */         
/* 221 */         try { this.socket.receive(datagramPacket);
/* 222 */           cleanUp();
/* 223 */           handle(datagramPacket); }
/* 224 */         catch (SocketTimeoutException socketTimeoutException)
/* 225 */         { cleanUp(); }
/* 226 */         catch (PortUnreachableException portUnreachableException) {  }
/* 227 */         catch (IOException iOException)
/* 228 */         { handleIoException(iOException); }
/*     */       
/*     */       } 
/*     */     } finally {
/* 232 */       LOGGER.debug("closeSocket: {}:{}", this.hostname, Integer.valueOf(this.queryPort));
/* 233 */       this.socket.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean start() {
/* 239 */     if (this.running) {
/* 240 */       return true;
/*     */     }
/* 242 */     return !initialize() ? false : super.start();
/*     */   }
/*     */ 
/*     */   
/*     */   private void handleIoException(Exception e) {
/* 247 */     if (!this.running)
/* 248 */       return;  LOGGER.warn("Unexpected exception", e);
/* 249 */     if (!initialize()) {
/* 250 */       LOGGER.error("Failed to recover from exception, shutting down!");
/* 251 */       this.running = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean initialize() {
/*     */     try {
/* 258 */       this.socket = new DatagramSocket(this.queryPort, InetAddress.getByName(this.hostname));
/* 259 */       this.socket.setSoTimeout(500);
/* 260 */       return true;
/* 261 */     } catch (Exception exception) {
/* 262 */       LOGGER.warn("Unable to initialise query system on {}:{}", new Object[] { this.hostname, Integer.valueOf(this.queryPort), exception });
/* 263 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Query
/*     */   {
/* 275 */     private final long startTime = (new Date()).getTime(); private final int id; private final byte[] messageBytes; private final byte[] replyBuf; private final String message; public Query(DatagramPacket packet) { byte[] bs = packet.getData();
/* 276 */       this.messageBytes = new byte[4];
/* 277 */       this.messageBytes[0] = bs[3];
/* 278 */       this.messageBytes[1] = bs[4];
/* 279 */       this.messageBytes[2] = bs[5];
/* 280 */       this.messageBytes[3] = bs[6];
/* 281 */       this.message = new String(this.messageBytes, StandardCharsets.UTF_8);
/* 282 */       this.id = Random.create().nextInt(16777216);
/* 283 */       this.replyBuf = String.format(Locale.ROOT, "\t%s%d\000", new Object[] { this.message, Integer.valueOf(this.id) }).getBytes(StandardCharsets.UTF_8); }
/*     */ 
/*     */     
/*     */     public Boolean startedBefore(long lastQueryTime) {
/* 287 */       return Boolean.valueOf((this.startTime < lastQueryTime));
/*     */     }
/*     */     
/*     */     public int getId() {
/* 291 */       return this.id;
/*     */     }
/*     */     
/*     */     public byte[] getReplyBuf() {
/* 295 */       return this.replyBuf;
/*     */     }
/*     */     
/*     */     public byte[] getMessageBytes() {
/* 299 */       return this.messageBytes;
/*     */     }
/*     */     
/*     */     public String getMessage() {
/* 303 */       return this.message;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\QueryResponseHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */