/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StructurePiecesCollector
/*    */   implements StructurePiecesHolder
/*    */ {
/*    */   private final List<StructurePiece> pieces = Lists.newArrayList();
/*    */   
/*    */   public void addPiece(StructurePiece piece) {
/* 19 */     this.pieces.add(piece);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public StructurePiece getIntersecting(BlockBox box) {
/* 25 */     return StructurePiece.firstIntersecting(this.pieces, box);
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public void shift(int y) {
/* 30 */     for (StructurePiece structurePiece : this.pieces) {
/* 31 */       structurePiece.translate(0, y, 0);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   public int shiftInto(int topY, int bottomY, Random random, int topPenalty) {
/* 40 */     int i = topY - topPenalty;
/* 41 */     BlockBox blockBox = getBoundingBox();
/* 42 */     int j = blockBox.getBlockCountY() + bottomY + 1;
/* 43 */     if (j < i) {
/* 44 */       j += random.nextInt(i - j);
/*    */     }
/*    */     
/* 47 */     int k = j - blockBox.getMaxY();
/* 48 */     shift(k);
/* 49 */     return k;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void shiftInto(Random random, int baseY, int topY) {
/*    */     int j;
/* 57 */     BlockBox blockBox = getBoundingBox();
/* 58 */     int i = topY - baseY + 1 - blockBox.getBlockCountY();
/*    */     
/* 60 */     if (i > 1) {
/* 61 */       j = baseY + random.nextInt(i);
/*    */     } else {
/* 63 */       j = baseY;
/*    */     } 
/*    */     
/* 66 */     int k = j - blockBox.getMinY();
/* 67 */     shift(k);
/*    */   }
/*    */   
/*    */   public StructurePiecesList toList() {
/* 71 */     return new StructurePiecesList(this.pieces);
/*    */   }
/*    */   
/*    */   public void clear() {
/* 75 */     this.pieces.clear();
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 79 */     return this.pieces.isEmpty();
/*    */   }
/*    */   
/*    */   public BlockBox getBoundingBox() {
/* 83 */     return StructurePiece.boundingBox(this.pieces.stream());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePiecesCollector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */