/*    */ package net.minecraft.world.biome.source;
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
/*    */ public final class BiomeCoords
/*    */ {
/*    */   public static final int field_33089 = 2;
/*    */   public static final int field_33090 = 4;
/*    */   public static final int field_34830 = 3;
/*    */   private static final int field_33091 = 2;
/*    */   
/*    */   public static int fromBlock(int blockCoord) {
/* 31 */     return blockCoord >> 2;
/*    */   }
/*    */   
/*    */   public static int method_39920(int i) {
/* 35 */     return i & 0x3;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int toBlock(int biomeCoord) {
/* 46 */     return biomeCoord << 2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int fromChunk(int chunkCoord) {
/* 57 */     return chunkCoord << 2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int toChunk(int biomeCoord) {
/* 68 */     return biomeCoord >> 2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\BiomeCoords.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */