/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.util.math.random.Random;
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
/*    */ class FirstFloorRoomPool
/*    */   extends WoodlandMansionGenerator.RoomPool
/*    */ {
/*    */   public String getSmallRoom(Random random) {
/* 51 */     return "1x1_a" + random.nextInt(5) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getSmallSecretRoom(Random random) {
/* 56 */     return "1x1_as" + random.nextInt(4) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMediumFunctionalRoom(Random random, boolean staircase) {
/* 61 */     return "1x2_a" + random.nextInt(9) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMediumGenericRoom(Random random, boolean staircase) {
/* 66 */     return "1x2_b" + random.nextInt(5) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getMediumSecretRoom(Random random) {
/* 71 */     return "1x2_s" + random.nextInt(2) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getBigRoom(Random random) {
/* 76 */     return "2x2_a" + random.nextInt(4) + 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getBigSecretRoom(Random random) {
/* 81 */     return "2x2_s1";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator$FirstFloorRoomPool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */