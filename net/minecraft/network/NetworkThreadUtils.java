/*    */ package net.minecraft.network;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import net.minecraft.util.crash.CrashReport;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import net.minecraft.util.thread.ThreadExecutor;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class NetworkThreadUtils
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static <T extends PacketListener> void forceMainThread(Packet<T> packet, T listener, ServerWorld world) throws OffThreadException {
/* 19 */     forceMainThread(packet, listener, (ThreadExecutor<?>)world.getServer());
/*    */   }
/*    */   
/*    */   public static <T extends PacketListener> void forceMainThread(Packet<T> packet, T listener, ThreadExecutor<?> engine) throws OffThreadException {
/* 23 */     if (!engine.isOnThread()) {
/* 24 */       engine.executeSync(() -> {
/*    */             if (packetListener.accepts(packet)) {
/*    */               try {
/*    */                 packet.apply(packetListener);
/* 28 */               } catch (Exception exception) {
/*    */                 if (exception instanceof CrashException) {
/*    */                   CrashException crashException = (CrashException)exception; if (crashException.getCause() instanceof OutOfMemoryError)
/*    */                     throw createCrashException(exception, packet, packetListener); 
/*    */                 } 
/*    */                 packetListener.onPacketException(packet, exception);
/*    */               } 
/*    */             } else {
/*    */               LOGGER.debug("Ignoring packet due to disconnection: {}", packet);
/*    */             } 
/*    */           });
/* 39 */       throw OffThreadException.INSTANCE;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static <T extends PacketListener> CrashException createCrashException(Exception exception, Packet<T> packet, T listener) {
/* 44 */     if (exception instanceof CrashException) { CrashException crashException = (CrashException)exception;
/* 45 */       fillCrashReport(crashException.getReport(), listener, packet);
/* 46 */       return crashException; }
/*    */     
/* 48 */     CrashReport crashReport = CrashReport.create(exception, "Main thread packet handler");
/* 49 */     fillCrashReport(crashReport, listener, packet);
/* 50 */     return new CrashException(crashReport);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T extends PacketListener> void fillCrashReport(CrashReport report, T listener, @Nullable Packet<T> packet) {
/* 55 */     if (packet != null) {
/* 56 */       CrashReportSection crashReportSection = report.addElement("Incoming Packet");
/* 57 */       crashReportSection.add("Type", () -> packet.getPacketType().toString());
/* 58 */       crashReportSection.add("Is Terminal", () -> Boolean.toString(packet.transitionsNetworkState()));
/* 59 */       crashReportSection.add("Is Skippable", () -> Boolean.toString(packet.isWritingErrorSkippable()));
/*    */     } 
/*    */     
/* 62 */     listener.fillCrashReport(report);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\NetworkThreadUtils.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */