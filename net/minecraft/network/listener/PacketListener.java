/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.DisconnectionInfo;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.NetworkThreadUtils;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import net.minecraft.util.crash.CrashReport;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface PacketListener
/*    */ {
/*    */   default void onPacketException(Packet packet, Exception exception) throws CrashException {
/* 33 */     throw NetworkThreadUtils.createCrashException(exception, packet, this);
/*    */   }
/*    */   
/*    */   default DisconnectionInfo createDisconnectionInfo(Text reason, Throwable exception) {
/* 37 */     return new DisconnectionInfo(reason);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean accepts(Packet<?> packet) {
/* 43 */     return isConnectionOpen();
/*    */   }
/*    */   
/*    */   default void fillCrashReport(CrashReport report) {
/* 47 */     CrashReportSection crashReportSection = report.addElement("Connection");
/* 48 */     crashReportSection.add("Protocol", () -> getPhase().getId());
/* 49 */     crashReportSection.add("Flow", () -> getSide().toString());
/* 50 */     addCustomCrashReportInfo(report, crashReportSection);
/*    */   }
/*    */   
/*    */   default void addCustomCrashReportInfo(CrashReport report, CrashReportSection section) {}
/*    */   
/*    */   NetworkSide getSide();
/*    */   
/*    */   NetworkPhase getPhase();
/*    */   
/*    */   void onDisconnected(DisconnectionInfo paramDisconnectionInfo);
/*    */   
/*    */   boolean isConnectionOpen();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\PacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */