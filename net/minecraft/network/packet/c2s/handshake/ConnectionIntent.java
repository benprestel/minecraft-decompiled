/*    */ package net.minecraft.network.packet.c2s.handshake;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ConnectionIntent
/*    */ {
/*    */   STATUS, LOGIN, TRANSFER;
/*    */   private static final int STATUS_ID = 1;
/*    */   private static final int LOGIN_ID = 2;
/*    */   private static final int TRANSFER_ID = 3;
/*    */   
/*    */   public static ConnectionIntent byId(int id) {
/* 13 */     switch (id) { case 1: 
/*    */       case 2:
/*    */       
/*    */       case 3:
/* 17 */        }  throw new IllegalArgumentException("Unknown connection intent: " + id);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getId() {
/* 22 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: break; }  return 
/*    */ 
/*    */       
/* 25 */       3;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\handshake\ConnectionIntent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */