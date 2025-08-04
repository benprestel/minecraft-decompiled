/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.RegistryByteBuf;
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
/*    */ class null
/*    */   implements BossBarS2CPacket.Action
/*    */ {
/*    */   public BossBarS2CPacket.Type getType() {
/* 25 */     return BossBarS2CPacket.Type.REMOVE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void accept(UUID uuid, BossBarS2CPacket.Consumer consumer) {
/* 30 */     consumer.remove(uuid);
/*    */   }
/*    */   
/*    */   public void toPacket(RegistryByteBuf buf) {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BossBarS2CPacket$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */