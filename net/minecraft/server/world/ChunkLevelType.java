/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ChunkLevelType
/*    */ {
/*    */   INACCESSIBLE, FULL, BLOCK_TICKING, ENTITY_TICKING;
/*    */   
/*    */   public boolean isAfter(ChunkLevelType levelType) {
/* 10 */     return (ordinal() >= levelType.ordinal());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkLevelType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */