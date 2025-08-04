/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import net.minecraft.entity.player.ItemCooldownManager;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.CooldownUpdateS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ServerItemCooldownManager
/*    */   extends ItemCooldownManager {
/*    */   public ServerItemCooldownManager(ServerPlayerEntity player) {
/* 11 */     this.player = player;
/*    */   }
/*    */   private final ServerPlayerEntity player;
/*    */   
/*    */   protected void onCooldownUpdate(Identifier groupId, int duration) {
/* 16 */     super.onCooldownUpdate(groupId, duration);
/* 17 */     this.player.networkHandler.sendPacket((Packet<?>)new CooldownUpdateS2CPacket(groupId, duration));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCooldownUpdate(Identifier groupId) {
/* 22 */     super.onCooldownUpdate(groupId);
/* 23 */     this.player.networkHandler.sendPacket((Packet<?>)new CooldownUpdateS2CPacket(groupId, 0));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerItemCooldownManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */