/*    */ package net.minecraft.network;
/*    */ 
/*    */ public enum NetworkSide
/*    */ {
/*    */   SERVERBOUND("serverbound"),
/*    */   CLIENTBOUND("clientbound");
/*    */   private final String name;
/*    */   
/*    */   NetworkSide(String name) {
/* 10 */     this.name = name;
/*    */   }
/*    */   
/*    */   public NetworkSide getOpposite() {
/* 14 */     return (this == CLIENTBOUND) ? SERVERBOUND : CLIENTBOUND;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 18 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\NetworkSide.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */