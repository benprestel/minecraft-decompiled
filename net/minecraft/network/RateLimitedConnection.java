/*    */ package net.minecraft.network;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
/*    */ import net.minecraft.text.Text;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ public class RateLimitedConnection
/*    */   extends ClientConnection
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final Text RATE_LIMIT_EXCEEDED_MESSAGE = (Text)Text.translatable("disconnect.exceeded_packet_rate");
/*    */   private final int rateLimit;
/*    */   
/*    */   public RateLimitedConnection(int rateLimit) {
/* 18 */     super(NetworkSide.SERVERBOUND);
/* 19 */     this.rateLimit = rateLimit;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void updateStats() {
/* 24 */     super.updateStats();
/* 25 */     float f = getAveragePacketsReceived();
/* 26 */     if (f > this.rateLimit) {
/* 27 */       LOGGER.warn("Player exceeded rate-limit (sent {} packets per second)", Float.valueOf(f));
/* 28 */       send((Packet<?>)new DisconnectS2CPacket(RATE_LIMIT_EXCEEDED_MESSAGE), PacketCallbacks.always(() -> disconnect(RATE_LIMIT_EXCEEDED_MESSAGE)));
/* 29 */       tryDisableAutoRead();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\RateLimitedConnection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */