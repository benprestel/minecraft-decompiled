/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ServerCrashSafePacketListener
/*    */   extends ServerPacketListener
/*    */ {
/*    */   public static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   default void onPacketException(Packet packet, Exception exception) throws CrashException {
/* 19 */     LOGGER.error("Failed to handle packet {}, suppressing error", packet, exception);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ServerCrashSafePacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */