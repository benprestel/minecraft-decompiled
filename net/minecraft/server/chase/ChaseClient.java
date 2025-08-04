/*     */ package net.minecraft.server.chase;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.StringReader;
/*     */ import java.net.Socket;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Optional;
/*     */ import java.util.Scanner;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.ChaseCommand;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChaseClient {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int CONNECTION_RETRY_INTERVAL = 5;
/*     */   private final String ip;
/*     */   private final int port;
/*     */   private final MinecraftServer minecraftServer;
/*     */   private volatile boolean running;
/*     */   @Nullable
/*     */   private Socket socket;
/*     */   @Nullable
/*     */   private Thread thread;
/*     */   
/*     */   public ChaseClient(String ip, int port, MinecraftServer minecraftServer) {
/*  43 */     this.ip = ip;
/*  44 */     this.port = port;
/*  45 */     this.minecraftServer = minecraftServer;
/*     */   }
/*     */   
/*     */   public void start() {
/*  49 */     if (this.thread != null && this.thread.isAlive()) {
/*  50 */       LOGGER.warn("Remote control client was asked to start, but it is already running. Will ignore.");
/*     */     }
/*     */     
/*  53 */     this.running = true;
/*  54 */     this.thread = new Thread(this::run, "chase-client");
/*  55 */     this.thread.setDaemon(true);
/*  56 */     this.thread.start();
/*     */   }
/*     */   
/*     */   public void stop() {
/*  60 */     this.running = false;
/*  61 */     IOUtils.closeQuietly(this.socket);
/*  62 */     this.socket = null;
/*  63 */     this.thread = null;
/*     */   }
/*     */   
/*     */   public void run() {
/*  67 */     String string = this.ip + ":" + this.ip;
/*     */     
/*  69 */     while (this.running) {
/*     */       try {
/*  71 */         LOGGER.info("Connecting to remote control server {}", string);
/*  72 */         this.socket = new Socket(this.ip, this.port);
/*  73 */         LOGGER.info("Connected to remote control server! Will continuously execute the command broadcasted by that server.");
/*     */ 
/*     */         
/*  76 */         try { BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.socket.getInputStream(), Charsets.US_ASCII));
/*     */ 
/*     */           
/*  79 */           try { while (this.running) {
/*  80 */               String string2 = bufferedReader.readLine();
/*  81 */               if (string2 == null) {
/*  82 */                 LOGGER.warn("Lost connection to remote control server {}. Will retry in {}s.", string, Integer.valueOf(5));
/*     */                 
/*     */                 break;
/*     */               } 
/*  86 */               parseMessage(string2);
/*     */             } 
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
/*  99 */             bufferedReader.close(); } catch (Throwable throwable) { try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException iOException)
/* 100 */         { LOGGER.warn("Lost connection to remote control server {}. Will retry in {}s.", string, Integer.valueOf(5)); }
/*     */       
/* 102 */       } catch (IOException iOException) {
/* 103 */         LOGGER.warn("Failed to connect to remote control server {}. Will retry in {}s.", string, Integer.valueOf(5));
/*     */       } 
/*     */       
/* 106 */       if (this.running) {
/*     */         try {
/* 108 */           Thread.sleep(5000L);
/* 109 */         } catch (InterruptedException interruptedException) {}
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void parseMessage(String message) {
/*     */     
/* 117 */     try { Scanner scanner = new Scanner(new StringReader(message));
/*     */ 
/*     */       
/* 120 */       try { scanner.useLocale(Locale.ROOT);
/* 121 */         String string = scanner.next();
/* 122 */         if ("t".equals(string)) {
/* 123 */           executeTeleportCommand(scanner);
/*     */         } else {
/* 125 */           LOGGER.warn("Unknown message type '{}'", string);
/*     */         } 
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
/* 138 */         scanner.close(); } catch (Throwable throwable) { try { scanner.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (NoSuchElementException noSuchElementException)
/* 139 */     { LOGGER.warn("Could not parse message '{}', ignoring", message); }
/*     */   
/*     */   }
/*     */   
/*     */   private void executeTeleportCommand(Scanner scanner) {
/* 144 */     getTeleportPos(scanner).ifPresent(pos -> executeCommand(String.format(Locale.ROOT, "execute in %s run tp @s %.3f %.3f %.3f %.3f %.3f", new Object[] { pos.dimension.getValue(), Double.valueOf(pos.pos.x), Double.valueOf(pos.pos.y), Double.valueOf(pos.pos.z), Float.valueOf(pos.rot.y), Float.valueOf(pos.rot.x) })));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Optional<TeleportPos> getTeleportPos(Scanner scanner) {
/* 155 */     RegistryKey<World> registryKey = (RegistryKey<World>)ChaseCommand.DIMENSIONS.get(scanner.next());
/* 156 */     if (registryKey == null) {
/* 157 */       return Optional.empty();
/*     */     }
/* 159 */     float f = scanner.nextFloat();
/* 160 */     float g = scanner.nextFloat();
/* 161 */     float h = scanner.nextFloat();
/* 162 */     float i = scanner.nextFloat();
/* 163 */     float j = scanner.nextFloat();
/* 164 */     return Optional.of(new TeleportPos(registryKey, new Vec3d(f, g, h), new Vec2f(j, i)));
/*     */   }
/*     */ 
/*     */   
/*     */   private void executeCommand(String command) {
/* 169 */     this.minecraftServer.execute(() -> {
/*     */           List<ServerPlayerEntity> list = this.minecraftServer.getPlayerManager().getPlayerList();
/*     */           if (list.isEmpty())
/*     */             return; 
/*     */           ServerPlayerEntity serverPlayerEntity = list.get(0);
/*     */           ServerWorld serverWorld = this.minecraftServer.getOverworld();
/*     */           ServerCommandSource serverCommandSource = new ServerCommandSource(serverPlayerEntity.getCommandOutput(), Vec3d.of((Vec3i)serverWorld.getSpawnPos()), Vec2f.ZERO, serverWorld, 4, "", ScreenTexts.EMPTY, this.minecraftServer, (Entity)serverPlayerEntity);
/*     */           CommandManager commandManager = this.minecraftServer.getCommandManager();
/*     */           commandManager.executeWithPrefix(serverCommandSource, string);
/*     */         });
/*     */   }
/*     */   
/*     */   static final class TeleportPos extends Record {
/*     */     final RegistryKey<World> dimension;
/*     */     final Vec3d pos;
/*     */     final Vec2f rot;
/*     */     
/*     */     TeleportPos(RegistryKey<World> dimension, Vec3d pos, Vec2f rot) {
/*     */       this.dimension = dimension;
/*     */       this.pos = pos;
/*     */       this.rot = rot;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryKey<World> dimension() {
/*     */       return this.dimension;
/*     */     }
/*     */     
/*     */     public Vec3d pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public Vec2f rot() {
/*     */       return this.rot;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\chase\ChaseClient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */