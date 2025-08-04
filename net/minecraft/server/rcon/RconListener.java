/*     */ package net.minecraft.server.rcon;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.ServerSocket;
/*     */ import java.net.Socket;
/*     */ import java.net.SocketTimeoutException;
/*     */ import java.util.List;
/*     */ import net.minecraft.server.dedicated.DedicatedServer;
/*     */ import net.minecraft.server.dedicated.ServerPropertiesHandler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class RconListener extends RconBase {
/*     */   private static final Logger SERVER_LOGGER = LogUtils.getLogger();
/*     */   private final ServerSocket listener;
/*     */   private final String password;
/*     */   private final List<RconClient> clients;
/*     */   private final DedicatedServer server;
/*     */   
/*     */   private RconListener(DedicatedServer server, ServerSocket listener, String password) {
/*  24 */     super("RCON Listener"); this.clients = Lists.newArrayList();
/*  25 */     this.server = server;
/*  26 */     this.listener = listener;
/*  27 */     this.password = password;
/*     */   }
/*     */   
/*     */   private void removeStoppedClients() {
/*  31 */     this.clients.removeIf(client -> !client.isRunning());
/*     */   }
/*     */   
/*     */   public void run() {
/*     */     try {
/*  36 */       while (this.running) {
/*     */         try {
/*  38 */           Socket socket = this.listener.accept();
/*  39 */           RconClient rconClient = new RconClient(this.server, this.password, socket);
/*  40 */           rconClient.start();
/*  41 */           this.clients.add(rconClient);
/*  42 */           removeStoppedClients();
/*  43 */         } catch (SocketTimeoutException socketTimeoutException) {
/*  44 */           removeStoppedClients();
/*  45 */         } catch (IOException iOException) {
/*  46 */           if (this.running) {
/*  47 */             SERVER_LOGGER.info("IO exception: ", iOException);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } finally {
/*  52 */       closeSocket(this.listener);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static RconListener create(DedicatedServer server) {
/*  58 */     ServerPropertiesHandler serverPropertiesHandler = server.getProperties();
/*  59 */     String string = server.getHostname();
/*  60 */     if (string.isEmpty()) {
/*  61 */       string = "0.0.0.0";
/*     */     }
/*     */     
/*  64 */     int i = serverPropertiesHandler.rconPort;
/*  65 */     if (0 >= i || 65535 < i) {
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
/*  87 */       SERVER_LOGGER.warn("Invalid rcon port {} found in server.properties, rcon disabled!", Integer.valueOf(i));
/*  88 */       return null;
/*     */     }  String string2 = serverPropertiesHandler.rconPassword; if (string2.isEmpty()) { SERVER_LOGGER.warn("No rcon password set in server.properties, rcon disabled!"); return null; }
/*     */      try { ServerSocket serverSocket = new ServerSocket(i, 0, InetAddress.getByName(string)); serverSocket.setSoTimeout(500); RconListener rconListener = new RconListener(server, serverSocket, string2); if (!rconListener.start())
/*     */         return null;  SERVER_LOGGER.info("RCON running on {}:{}", string, Integer.valueOf(i)); return rconListener; }
/*     */     catch (IOException iOException)
/*     */     { SERVER_LOGGER.warn("Unable to initialise RCON on {}:{}", new Object[] { string, Integer.valueOf(i), iOException }); return null; }
/*  94 */      } public void stop() { this.running = false;
/*  95 */     closeSocket(this.listener);
/*  96 */     super.stop();
/*     */     
/*  98 */     for (RconClient rconClient : this.clients) {
/*  99 */       if (rconClient.isRunning()) {
/* 100 */         rconClient.stop();
/*     */       }
/*     */     } 
/*     */     
/* 104 */     this.clients.clear(); }
/*     */ 
/*     */   
/*     */   private void closeSocket(ServerSocket socket) {
/* 108 */     SERVER_LOGGER.debug("closeSocket: {}", socket);
/*     */     
/*     */     try {
/* 111 */       socket.close();
/* 112 */     } catch (IOException iOException) {
/* 113 */       SERVER_LOGGER.warn("Failed to close socket", iOException);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\RconListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */