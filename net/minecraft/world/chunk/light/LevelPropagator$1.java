/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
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
/*    */   extends Long2ByteOpenHashMap
/*    */ {
/*    */   null(LevelPropagator levelPropagator, int i, float f, int j) {
/* 24 */     super(i, f);
/*    */   }
/*    */   protected void rehash(int newN) {
/* 27 */     if (newN > this.field_43398)
/* 28 */       super.rehash(newN); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LevelPropagator$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */