/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*    */ import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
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
/*    */ public final class Data
/*    */   extends ChunkToNibbleArrayMap<BlockLightStorage.Data>
/*    */ {
/*    */   public Data(Long2ObjectOpenHashMap<ChunkNibbleArray> long2ObjectOpenHashMap) {
/* 31 */     super(long2ObjectOpenHashMap);
/*    */   }
/*    */   
/*    */   public Data copy() {
/* 35 */     return new Data(this.arrays.clone());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\BlockLightStorage$Data.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */