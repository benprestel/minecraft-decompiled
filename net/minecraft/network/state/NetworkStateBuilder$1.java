/*    */ package net.minecraft.network.state;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.NetworkSide;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements NetworkState.Unbound
/*    */ {
/*    */   null(NetworkPhase networkPhase, NetworkSide networkSide, List list) {}
/*    */   
/*    */   public NetworkPhase phase() {
/* 71 */     return this.field_58187;
/*    */   }
/*    */ 
/*    */   
/*    */   public NetworkSide side() {
/* 76 */     return this.field_58188;
/*    */   }
/*    */ 
/*    */   
/*    */   public void forEachPacketType(NetworkState.Unbound.PacketTypeConsumer callback) {
/* 81 */     for (int i = 0; i < this.field_52285.size(); i++) {
/* 82 */       NetworkStateBuilder.PacketType<?, ?, ?, ?> packetType = this.field_52285.get(i);
/* 83 */       callback.accept(packetType.type, i);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\NetworkStateBuilder$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */