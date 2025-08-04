/*     */ package net.minecraft.world.gen;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import net.minecraft.structure.JigsawJunction;
/*     */ import net.minecraft.structure.PoolStructurePiece;
/*     */ import net.minecraft.structure.StructurePiece;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureWeightSampler
/*     */   implements DensityFunctionTypes.Beardifying
/*     */ {
/*     */   public static final int INDEX_OFFSET = 12;
/*     */   private static final int EDGE_LENGTH = 24;
/*     */   private static final float[] STRUCTURE_WEIGHT_TABLE;
/*     */   private final ObjectListIterator<Piece> pieceIterator;
/*     */   private final ObjectListIterator<JigsawJunction> junctionIterator;
/*     */   
/*     */   public static StructureWeightSampler createStructureWeightSampler(StructureAccessor world, ChunkPos pos) {
/*  37 */     int i = pos.getStartX();
/*  38 */     int j = pos.getStartZ();
/*  39 */     ObjectArrayList objectArrayList1 = new ObjectArrayList(10);
/*  40 */     ObjectArrayList objectArrayList2 = new ObjectArrayList(32);
/*  41 */     world.getStructureStarts(pos, structure -> (structure.getTerrainAdaptation() != StructureTerrainAdaptation.NONE)).forEach(start -> {
/*     */           StructureTerrainAdaptation structureTerrainAdaptation = start.getStructure().getTerrainAdaptation();
/*     */           
/*     */           for (StructurePiece structurePiece : start.getChildren()) {
/*     */             if (!structurePiece.intersectsChunk(pos, 12)) {
/*     */               continue;
/*     */             }
/*     */             
/*     */             if (structurePiece instanceof PoolStructurePiece) {
/*     */               PoolStructurePiece poolStructurePiece = (PoolStructurePiece)structurePiece;
/*     */               
/*     */               StructurePool.Projection projection = poolStructurePiece.getPoolElement().getProjection();
/*     */               
/*     */               if (projection == StructurePool.Projection.RIGID) {
/*     */                 piecesOut.add(new Piece(poolStructurePiece.getBoundingBox(), structureTerrainAdaptation, poolStructurePiece.getGroundLevelDelta()));
/*     */               }
/*     */               for (JigsawJunction jigsawJunction : poolStructurePiece.getJunctions()) {
/*     */                 int i = jigsawJunction.getSourceX();
/*     */                 int j = jigsawJunction.getSourceZ();
/*     */                 if (i <= startX - 12 || j <= startZ - 12 || i >= startX + 15 + 12 || j >= startZ + 15 + 12) {
/*     */                   continue;
/*     */                 }
/*     */                 jigsawJunctionsOut.add(jigsawJunction);
/*     */               } 
/*     */               continue;
/*     */             } 
/*     */             piecesOut.add(new Piece(structurePiece.getBoundingBox(), structureTerrainAdaptation, 0));
/*     */           } 
/*     */         });
/*  70 */     return new StructureWeightSampler(objectArrayList1.iterator(), objectArrayList2.iterator());
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public StructureWeightSampler(ObjectListIterator<Piece> pieceIterator, ObjectListIterator<JigsawJunction> junctionIterator) {
/*  75 */     this.pieceIterator = pieceIterator;
/*  76 */     this.junctionIterator = junctionIterator;
/*     */   }
/*     */   
/*     */   public double sample(DensityFunction.NoisePos pos)
/*     */   {
/*  81 */     int i = pos.blockX();
/*  82 */     int j = pos.blockY();
/*  83 */     int k = pos.blockZ();
/*  84 */     double d = 0.0D;
/*     */     
/*  86 */     while (this.pieceIterator.hasNext()) {
/*  87 */       Piece piece = (Piece)this.pieceIterator.next();
/*  88 */       BlockBox blockBox = piece.box();
/*  89 */       int l = piece.groundLevelDelta();
/*  90 */       int m = Math.max(0, Math.max(blockBox.getMinX() - i, i - blockBox.getMaxX()));
/*  91 */       int n = Math.max(0, Math.max(blockBox.getMinZ() - k, k - blockBox.getMaxZ()));
/*  92 */       int o = blockBox.getMinY() + l;
/*  93 */       int p = j - o;
/*     */       
/*  95 */       switch (null.field_38426[piece.terrainAdjustment().ordinal()]) { default: throw new MatchException(null, null);
/*     */         case 1: 
/*     */         case 2: case 3: 
/*     */         case 4: 
/*  99 */         case 5: break; }  int q = Math.max(0, Math.max(blockBox.getMinY() - j, j - blockBox.getMaxY()));
/*     */ 
/*     */       
/* 102 */       switch (null.field_38426[piece.terrainAdjustment().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: break; }  d += 
/*     */ 
/*     */ 
/*     */         
/* 106 */         getMagnitudeWeight(m / 2.0D, q / 2.0D, n / 2.0D) * 0.8D;
/*     */     } 
/*     */ 
/*     */     
/* 110 */     this.pieceIterator.back(2147483647);
/*     */     
/* 112 */     while (this.junctionIterator.hasNext()) {
/* 113 */       JigsawJunction jigsawJunction = (JigsawJunction)this.junctionIterator.next();
/* 114 */       int r = i - jigsawJunction.getSourceX();
/* 115 */       int l = j - jigsawJunction.getSourceGroundY();
/* 116 */       int m = k - jigsawJunction.getSourceZ();
/* 117 */       d += getStructureWeight(r, l, m, l) * 0.4D;
/*     */     } 
/*     */     
/* 120 */     this.junctionIterator.back(2147483647);
/* 121 */     return d;
/*     */   }
/*     */   
/*     */   public double minValue()
/*     */   {
/* 126 */     return Double.NEGATIVE_INFINITY;
/*     */   }
/*     */   
/*     */   public double maxValue()
/*     */   {
/* 131 */     return Double.POSITIVE_INFINITY;
/*     */   }
/*     */   @VisibleForTesting public static final class Piece extends Record {
/*     */     private final BlockBox box;
/*     */     private final StructureTerrainAdaptation terrainAdjustment; private final int groundLevelDelta; public Piece(BlockBox blockBox, StructureTerrainAdaptation structureTerrainAdaptation, int i) { this.box = blockBox; this.terrainAdjustment = structureTerrainAdaptation; this.groundLevelDelta = i; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece;
/* 135 */       //   0	8	1	object	Ljava/lang/Object; } public BlockBox box() { return this.box; } public StructureTerrainAdaptation terrainAdjustment() { return this.terrainAdjustment; } public int groundLevelDelta() { return this.groundLevelDelta; } } private static double getMagnitudeWeight(double x, double y, double z) { double d = MathHelper.magnitude(x, y, z);
/* 136 */     return MathHelper.clampedMap(d, 0.0D, 6.0D, 1.0D, 0.0D); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double getStructureWeight(int x, int y, int z, int yy)
/*     */   {
/* 143 */     int i = x + 12;
/* 144 */     int j = y + 12;
/* 145 */     int k = z + 12;
/* 146 */     if (!indexInBounds(i) || !indexInBounds(j) || !indexInBounds(k))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 152 */       return 0.0D; } 
/*     */     double d = yy + 0.5D;
/*     */     double e = MathHelper.squaredMagnitude(x, d, z);
/*     */     double f = -d * MathHelper.fastInverseSqrt(e / 2.0D) / 2.0D;
/*     */     return f * STRUCTURE_WEIGHT_TABLE[k * 24 * 24 + i * 24 + j]; } private static boolean indexInBounds(int i) {
/* 157 */     return (i >= 0 && i < 24);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double calculateStructureWeight(int x, int y, int z) {
/* 165 */     return structureWeight(x, y + 0.5D, z);
/*     */   }
/*     */   
/*     */   private static double structureWeight(int x, double y, int z) {
/* 169 */     double d = MathHelper.squaredMagnitude(x, y, z);
/* 170 */     return Math.pow(Math.E, -d / 16.0D);
/*     */   }
/*     */   
/*     */   static {
/*     */     STRUCTURE_WEIGHT_TABLE = (float[])Util.make(new float[13824], array -> {
/*     */           for (int i = 0; i < 24; i++) {
/*     */             for (int j = 0; j < 24; j++) {
/*     */               for (int k = 0; k < 24; k++)
/*     */                 array[i * 24 * 24 + j * 24 + k] = (float)calculateStructureWeight(j - 12, k - 12, i - 12); 
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\StructureWeightSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */