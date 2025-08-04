/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ public class SendResourcePackTask implements ServerPlayerConfigurationTask {
/*    */   public static final ServerPlayerConfigurationTask.Key KEY = new ServerPlayerConfigurationTask.Key("server_resource_pack");
/*    */   private final MinecraftServer.ServerResourcePackProperties packProperties;
/*    */   
/*    */   public SendResourcePackTask(MinecraftServer.ServerResourcePackProperties packProperties) {
/* 14 */     this.packProperties = packProperties;
/*    */   }
/*    */ 
/*    */   
/*    */   public void sendPacket(Consumer<Packet<?>> sender) {
/* 19 */     sender.accept(new ResourcePackSendS2CPacket(this.packProperties.id(), this.packProperties.url(), this.packProperties.hash(), this.packProperties.isRequired(), Optional.ofNullable(this.packProperties.prompt())));
/*    */   }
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
/*    */   public ServerPlayerConfigurationTask.Key getKey() {
/* 32 */     return KEY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\SendResourcePackTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */