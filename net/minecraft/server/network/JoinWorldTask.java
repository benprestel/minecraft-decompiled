/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.config.ReadyS2CPacket;
/*    */ 
/*    */ public class JoinWorldTask
/*    */   implements ServerPlayerConfigurationTask {
/*    */   public static final ServerPlayerConfigurationTask.Key KEY = new ServerPlayerConfigurationTask.Key("join_world");
/*    */   
/*    */   public void sendPacket(Consumer<Packet<?>> sender) {
/* 12 */     sender.accept(ReadyS2CPacket.INSTANCE);
/*    */   }
/*    */ 
/*    */   
/*    */   public ServerPlayerConfigurationTask.Key getKey() {
/* 17 */     return KEY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\JoinWorldTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */