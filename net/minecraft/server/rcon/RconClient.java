/*     */ package net.minecraft.server.rcon;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.net.Socket;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.server.dedicated.DedicatedServer;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class RconClient extends RconBase {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_29799 = 3;
/*     */   private static final int field_29800 = 2;
/*     */   private static final int field_29801 = 0;
/*     */   private static final int field_29802 = 2;
/*     */   private static final int field_29803 = -1;
/*     */   private boolean authenticated;
/*     */   private final Socket socket;
/*     */   private final byte[] packetBuffer;
/*     */   private final String password;
/*     */   private final DedicatedServer server;
/*     */   
/*     */   RconClient(DedicatedServer server, String password, Socket socket) {
/*  28 */     super("RCON Client " + String.valueOf(socket.getInetAddress())); this.packetBuffer = new byte[1460];
/*  29 */     this.server = server;
/*  30 */     this.socket = socket;
/*     */     
/*     */     try {
/*  33 */       this.socket.setSoTimeout(0);
/*  34 */     } catch (Exception exception) {
/*  35 */       this.running = false;
/*     */     } 
/*     */     
/*  38 */     this.password = password;
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     
/*  44 */     try { while (this.running) {
/*  45 */         String string; BufferedInputStream bufferedInputStream = new BufferedInputStream(this.socket.getInputStream());
/*  46 */         int i = bufferedInputStream.read(this.packetBuffer, 0, 1460);
/*  47 */         if (10 > i) {
/*     */           return;
/*     */         }
/*     */         
/*  51 */         int j = 0;
/*  52 */         int k = BufferHelper.getIntLE(this.packetBuffer, 0, i);
/*  53 */         if (k != i - 4) {
/*     */           return;
/*     */         }
/*     */         
/*  57 */         j += 4;
/*  58 */         int l = BufferHelper.getIntLE(this.packetBuffer, j, i);
/*  59 */         j += 4;
/*  60 */         int m = BufferHelper.getIntLE(this.packetBuffer, j);
/*  61 */         j += 4;
/*  62 */         switch (m) {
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
/*     */           case 3:
/*  78 */             string = BufferHelper.getString(this.packetBuffer, j, i);
/*  79 */             j += string.length();
/*  80 */             if (!string.isEmpty() && string.equals(this.password)) {
/*  81 */               this.authenticated = true;
/*  82 */               respond(l, 2, "");
/*     */               
/*     */               continue;
/*     */             } 
/*  86 */             this.authenticated = false;
/*  87 */             fail(); continue;
/*     */           case 2:
/*     */             if (this.authenticated) { String string2 = BufferHelper.getString(this.packetBuffer, j, i); try { respond(l, this.server.executeRconCommand(string2)); } catch (Exception exception) { respond(l, "Error executing: " + string2 + " (" + exception.getMessage() + ")"); }  continue; }  fail(); continue;
/*  90 */         }  respond(l, String.format(Locale.ROOT, "Unknown request %s", new Object[] { Integer.toHexString(m) }));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/* 102 */     catch (IOException iOException) {  } catch (Exception exception2) { LOGGER.error("Exception whilst parsing RCON input", exception2); } finally { close(); LOGGER.info("Thread {} shutting down", this.description); this.running = false; }
/*     */   
/*     */   }
/*     */   
/*     */   private void respond(int sessionToken, int responseType, String message) throws IOException {
/* 107 */     ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1248);
/* 108 */     DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
/* 109 */     byte[] bs = message.getBytes(StandardCharsets.UTF_8);
/* 110 */     dataOutputStream.writeInt(Integer.reverseBytes(bs.length + 10));
/* 111 */     dataOutputStream.writeInt(Integer.reverseBytes(sessionToken));
/* 112 */     dataOutputStream.writeInt(Integer.reverseBytes(responseType));
/* 113 */     dataOutputStream.write(bs);
/* 114 */     dataOutputStream.write(0);
/* 115 */     dataOutputStream.write(0);
/* 116 */     this.socket.getOutputStream().write(byteArrayOutputStream.toByteArray());
/*     */   }
/*     */   
/*     */   private void fail() throws IOException {
/* 120 */     respond(-1, 2, "");
/*     */   }
/*     */   
/*     */   private void respond(int sessionToken, String message) throws IOException {
/* 124 */     int i = message.length();
/*     */     
/*     */     do {
/* 127 */       int j = (4096 <= i) ? 4096 : i;
/* 128 */       respond(sessionToken, 0, message.substring(0, j));
/* 129 */       message = message.substring(j);
/* 130 */       i = message.length();
/* 131 */     } while (0 != i);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 136 */     this.running = false;
/* 137 */     close();
/* 138 */     super.stop();
/*     */   }
/*     */   
/*     */   private void close() {
/*     */     try {
/* 143 */       this.socket.close();
/* 144 */     } catch (IOException iOException) {
/* 145 */       LOGGER.warn("Failed to close socket", iOException);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\RconClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */