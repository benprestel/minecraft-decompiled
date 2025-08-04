/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Pair;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements EndCityGenerator.Part
/*     */ {
/*     */   public void init() {}
/*     */   
/*     */   public boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random) {
/*  70 */     BlockRotation blockRotation = root.getPlacementData().getRotation();
/*     */     
/*  72 */     EndCityGenerator.Piece piece = root; piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(3 + random.nextInt(2), -3, 3 + random.nextInt(2)), "tower_base", blockRotation, true));
/*     */     
/*  74 */     piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 7, 0), "tower_piece", blockRotation, true));
/*  75 */     EndCityGenerator.Piece piece2 = (random.nextInt(3) == 0) ? piece : null;
/*  76 */     int i = 1 + random.nextInt(3);
/*     */     
/*  78 */     for (int j = 0; j < i; j++) {
/*  79 */       piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(0, 4, 0), "tower_piece", blockRotation, true));
/*  80 */       if (j < i - 1 && random.nextBoolean()) {
/*  81 */         piece2 = piece;
/*     */       }
/*     */     } 
/*     */     
/*  85 */     if (piece2 != null) {
/*  86 */       for (Pair<BlockRotation, BlockPos> pair : EndCityGenerator.SMALL_TOWER_BRIDGE_ATTACHMENTS) {
/*  87 */         if (random.nextBoolean()) {
/*     */           
/*  89 */           EndCityGenerator.Piece piece3 = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece2, (BlockPos)pair.getRight(), "bridge_end", blockRotation.rotate((BlockRotation)pair.getLeft()), true));
/*     */           
/*  91 */           EndCityGenerator.createPart(manager, EndCityGenerator.BRIDGE_PIECE, depth + 1, piece3, null, pieces, random);
/*     */         } 
/*     */       } 
/*     */       
/*  95 */       piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "tower_top", blockRotation, true));
/*     */     }
/*  97 */     else if (depth == 7) {
/*     */ 
/*     */ 
/*     */       
/* 101 */       piece = EndCityGenerator.addPiece(pieces, EndCityGenerator.createPiece(manager, piece, new BlockPos(-1, 4, -1), "tower_top", blockRotation, true));
/*     */     } else {
/*     */       return EndCityGenerator.createPart(manager, EndCityGenerator.FAT_TOWER, depth + 1, piece, null, pieces, random);
/* 104 */     }  return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\EndCityGenerator$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */