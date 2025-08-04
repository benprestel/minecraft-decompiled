/*    */ package net.minecraft.world.gen.carver;
/*    */ import java.util.BitSet;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public class CarvingMask {
/*    */   private final int bottomY;
/*    */   private final BitSet mask;
/*    */   private MaskPredicate maskPredicate;
/*    */   
/*    */   public CarvingMask(int height, int bottomY) {
/* 11 */     this.maskPredicate = ((offsetX, y, offsetZ) -> false);
/*    */ 
/*    */     
/* 14 */     this.bottomY = bottomY;
/* 15 */     this.mask = new BitSet(256 * height);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CarvingMask(long[] mask, int bottomY) {
/*    */     this.maskPredicate = ((offsetX, y, offsetZ) -> false);
/* 23 */     this.bottomY = bottomY;
/* 24 */     this.mask = BitSet.valueOf(mask);
/*    */   }
/*    */   
/*    */   private int getIndex(int offsetX, int y, int offsetZ) {
/* 28 */     return offsetX & 0xF | (offsetZ & 0xF) << 4 | y - this.bottomY << 8;
/*    */   } public void setMaskPredicate(MaskPredicate maskPredicate) {
/*    */     this.maskPredicate = maskPredicate;
/*    */   } public void set(int offsetX, int y, int offsetZ) {
/* 32 */     this.mask.set(getIndex(offsetX, y, offsetZ));
/*    */   }
/*    */   
/*    */   public boolean get(int offsetX, int y, int offsetZ) {
/* 36 */     return (this.maskPredicate.test(offsetX, y, offsetZ) || this.mask.get(getIndex(offsetX, y, offsetZ)));
/*    */   }
/*    */   
/*    */   public Stream<BlockPos> streamBlockPos(ChunkPos chunkPos) {
/* 40 */     return this.mask.stream().mapToObj(mask -> {
/*    */           int i = mask & 0xF;
/*    */           int j = mask >> 4 & 0xF;
/*    */           int k = mask >> 8;
/*    */           return chunkPos.getBlockPos(i, k + this.bottomY, j);
/*    */         });
/*    */   }
/*    */   
/*    */   public long[] getMask() {
/* 49 */     return this.mask.toLongArray();
/*    */   }
/*    */   
/*    */   public static interface MaskPredicate {
/*    */     boolean test(int param1Int1, int param1Int2, int param1Int3);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CarvingMask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */