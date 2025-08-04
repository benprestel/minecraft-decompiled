/*    */ package net.minecraft.world.storage;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public class ChunkDataList<T> {
/*    */   private final ChunkPos pos;
/*    */   private final List<T> backingList;
/*    */   
/*    */   public ChunkDataList(ChunkPos pos, List<T> list) {
/* 12 */     this.pos = pos;
/* 13 */     this.backingList = list;
/*    */   }
/*    */   
/*    */   public ChunkPos getChunkPos() {
/* 17 */     return this.pos;
/*    */   }
/*    */   
/*    */   public Stream<T> stream() {
/* 21 */     return this.backingList.stream();
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 25 */     return this.backingList.isEmpty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\ChunkDataList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */