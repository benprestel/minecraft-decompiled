/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.LightType;
/*    */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*    */ import net.minecraft.world.chunk.ChunkProvider;
/*    */ import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
/*    */ 
/*    */ public class BlockLightStorage extends LightStorage<BlockLightStorage.Data> {
/*    */   protected BlockLightStorage(ChunkProvider chunkProvider) {
/* 13 */     super(LightType.BLOCK, chunkProvider, new Data(new Long2ObjectOpenHashMap()));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getLight(long blockPos) {
/* 18 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/* 19 */     ChunkNibbleArray chunkNibbleArray = getLightSection(l, false);
/* 20 */     if (chunkNibbleArray == null)
/* 21 */       return 0; 
/* 22 */     return chunkNibbleArray.get(
/* 23 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongX(blockPos)), 
/* 24 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongY(blockPos)), 
/* 25 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongZ(blockPos)));
/*    */   }
/*    */   
/*    */   protected static final class Data
/*    */     extends ChunkToNibbleArrayMap<Data> {
/*    */     public Data(Long2ObjectOpenHashMap<ChunkNibbleArray> long2ObjectOpenHashMap) {
/* 31 */       super(long2ObjectOpenHashMap);
/*    */     }
/*    */     
/*    */     public Data copy() {
/* 35 */       return new Data(this.arrays.clone());
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\BlockLightStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */