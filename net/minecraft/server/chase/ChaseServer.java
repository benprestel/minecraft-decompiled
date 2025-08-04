/*     */ package net.minecraft.server.chase;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.net.InetAddress;
/*     */ import java.net.ServerSocket;
/*     */ import java.net.Socket;
/*     */ import java.nio.channels.ClosedByInterruptException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.CopyOnWriteArrayList;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.command.ChaseCommand;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChaseServer {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final String ip;
/*     */   private final int port;
/*     */   private final PlayerManager playerManager;
/*     */   private final int interval;
/*     */   private volatile boolean running;
/*     */   @Nullable
/*     */   private ServerSocket socket;
/*     */   private final CopyOnWriteArrayList<Socket> clientSockets;
/*     */   
/*     */   public ChaseServer(String ip, int port, PlayerManager playerManager, int interval) {
/*  35 */     this.clientSockets = new CopyOnWriteArrayList<>(); this.ip = ip;
/*  36 */     this.port = port;
/*  37 */     this.playerManager = playerManager;
/*  38 */     this.interval = interval;
/*     */   }
/*     */   
/*     */   public void start() throws IOException {
/*  42 */     if (this.socket != null && !this.socket.isClosed()) {
/*  43 */       LOGGER.warn("Remote control server was asked to start, but it is already running. Will ignore."); return;
/*     */     } 
/*  45 */     this.running = true;
/*  46 */     this.socket = new ServerSocket(this.port, 50, InetAddress.getByName(this.ip));
/*  47 */     Thread thread = new Thread(this::runAcceptor, "chase-server-acceptor");
/*  48 */     thread.setDaemon(true);
/*  49 */     thread.start();
/*  50 */     Thread thread2 = new Thread(this::runSender, "chase-server-sender");
/*  51 */     thread2.setDaemon(true);
/*  52 */     thread2.start();
/*     */   }
/*     */ 
/*     */   
/*     */   private void runSender() {
/*  57 */     TeleportPos teleportPos = null;
/*     */     
/*  59 */     while (this.running) {
/*  60 */       if (!this.clientSockets.isEmpty()) {
/*  61 */         TeleportPos teleportPos2 = getTeleportPosition();
/*  62 */         if (teleportPos2 != null && !teleportPos2.equals(teleportPos)) {
/*  63 */           teleportPos = teleportPos2;
/*  64 */           byte[] bs = teleportPos2.getTeleportCommand().getBytes(StandardCharsets.US_ASCII);
/*     */           
/*  66 */           for (Socket socket : this.clientSockets) {
/*  67 */             if (socket.isClosed())
/*  68 */               continue;  Util.getIoWorkerExecutor().execute(() -> {
/*     */                   try {
/*     */                     OutputStream outputStream = socket.getOutputStream();
/*     */                     outputStream.write(bs);
/*     */                     outputStream.flush();
/*  73 */                   } catch (IOException iOException) {
/*     */                     LOGGER.info("Remote control client socket got an IO exception and will be closed", iOException);
/*     */                     
/*     */                     IOUtils.closeQuietly(socket);
/*     */                   } 
/*     */                 });
/*     */           } 
/*     */         } 
/*     */         
/*  82 */         List<Socket> list = (List<Socket>)this.clientSockets.stream().filter(Socket::isClosed).collect(Collectors.toList());
/*  83 */         this.clientSockets.removeAll(list);
/*     */       } 
/*     */       
/*  86 */       if (this.running) {
/*     */         try {
/*  88 */           Thread.sleep(this.interval);
/*  89 */         } catch (InterruptedException interruptedException) {}
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  96 */     this.running = false;
/*  97 */     IOUtils.closeQuietly(this.socket);
/*  98 */     this.socket = null;
/*     */   }
/*     */   
/*     */   private void runAcceptor() {
/*     */     try {
/* 103 */       while (this.running) {
/* 104 */         if (this.socket != null) {
/* 105 */           LOGGER.info("Remote control server is listening for connections on port {}", Integer.valueOf(this.port));
/* 106 */           Socket socket = this.socket.accept();
/* 107 */           LOGGER.info("Remote control server received client connection on port {}", Integer.valueOf(socket.getPort()));
/* 108 */           this.clientSockets.add(socket);
/*     */         } 
/*     */       } 
/* 111 */     } catch (ClosedByInterruptException closedByInterruptException) {
/* 112 */       if (this.running) {
/* 113 */         LOGGER.info("Remote control server closed by interrupt");
/*     */       }
/* 115 */     } catch (IOException iOException) {
/* 116 */       if (this.running) {
/* 117 */         LOGGER.error("Remote control server closed because of an IO exception", iOException);
/*     */       }
/*     */     } finally {
/* 120 */       IOUtils.closeQuietly(this.socket);
/*     */     } 
/*     */     
/* 123 */     LOGGER.info("Remote control server is now stopped");
/* 124 */     this.running = false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private TeleportPos getTeleportPosition() {
/* 129 */     List<ServerPlayerEntity> list = this.playerManager.getPlayerList();
/* 130 */     if (list.isEmpty()) {
/* 131 */       return null;
/*     */     }
/* 133 */     ServerPlayerEntity serverPlayerEntity = list.get(0);
/* 134 */     String string = (String)ChaseCommand.DIMENSIONS.inverse().get(serverPlayerEntity.getWorld().getRegistryKey());
/* 135 */     if (string == null) {
/* 136 */       return null;
/*     */     }
/* 138 */     return new TeleportPos(string, serverPlayerEntity.getX(), serverPlayerEntity.getY(), serverPlayerEntity.getZ(), serverPlayerEntity.getYaw(), serverPlayerEntity.getPitch());
/*     */   }
/*     */   
/*     */   private static final class TeleportPos extends Record {
/*     */     private final String dimensionName;
/*     */     
/*     */     String getTeleportCommand() {
/* 145 */       return String.format(Locale.ROOT, "t %s %.2f %.2f %.2f %.2f %.2f\n", new Object[] { this.dimensionName, Double.valueOf(this.x), Double.valueOf(this.y), Double.valueOf(this.z), Float.valueOf(this.yaw), Float.valueOf(this.pitch) });
/*     */     }
/*     */     
/*     */     private final double x;
/*     */     private final double y;
/*     */     private final double z;
/*     */     private final float yaw;
/*     */     private final float pitch;
/*     */     
/*     */     TeleportPos(String string, double d, double e, double f, float g, float h) {
/*     */       this.dimensionName = string;
/*     */       this.x = d;
/*     */       this.y = e;
/*     */       this.z = f;
/*     */       this.yaw = g;
/*     */       this.pitch = h;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/chase/ChaseServer$TeleportPos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/chase/ChaseServer$TeleportPos;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/chase/ChaseServer$TeleportPos;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/chase/ChaseServer$TeleportPos;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/chase/ChaseServer$TeleportPos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/chase/ChaseServer$TeleportPos;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String dimensionName() {
/*     */       return this.dimensionName;
/*     */     }
/*     */     
/*     */     public double x() {
/*     */       return this.x;
/*     */     }
/*     */     
/*     */     public double y() {
/*     */       return this.y;
/*     */     }
/*     */     
/*     */     public double z() {
/*     */       return this.z;
/*     */     }
/*     */     
/*     */     public float yaw() {
/*     */       return this.yaw;
/*     */     }
/*     */     
/*     */     public float pitch() {
/*     */       return this.pitch;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\chase\ChaseServer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */