/*     */ package net.minecraft.util.shape;
/*     */ 
/*     */ import java.util.BitSet;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.Direction;
/*     */ 
/*     */ public final class BitSetVoxelSet extends VoxelSet {
/*     */   private final BitSet storage;
/*     */   private int minX;
/*     */   private int minY;
/*     */   private int minZ;
/*     */   private int maxX;
/*     */   private int maxY;
/*     */   private int maxZ;
/*     */   
/*     */   public BitSetVoxelSet(int i, int j, int k) {
/*  17 */     super(i, j, k);
/*  18 */     this.storage = new BitSet(i * j * k);
/*  19 */     this.minX = i;
/*  20 */     this.minY = j;
/*  21 */     this.minZ = k;
/*     */   }
/*     */   
/*     */   public static BitSetVoxelSet create(int sizeX, int sizeY, int sizeZ, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/*  25 */     BitSetVoxelSet bitSetVoxelSet = new BitSetVoxelSet(sizeX, sizeY, sizeZ);
/*  26 */     bitSetVoxelSet.minX = minX;
/*  27 */     bitSetVoxelSet.minY = minY;
/*  28 */     bitSetVoxelSet.minZ = minZ;
/*  29 */     bitSetVoxelSet.maxX = maxX;
/*  30 */     bitSetVoxelSet.maxY = maxY;
/*  31 */     bitSetVoxelSet.maxZ = maxZ;
/*     */     
/*  33 */     for (int i = minX; i < maxX; i++) {
/*  34 */       for (int j = minY; j < maxY; j++) {
/*  35 */         for (int k = minZ; k < maxZ; k++) {
/*  36 */           bitSetVoxelSet.set(i, j, k, false);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  41 */     return bitSetVoxelSet;
/*     */   }
/*     */   
/*     */   public BitSetVoxelSet(VoxelSet other) {
/*  45 */     super(other.sizeX, other.sizeY, other.sizeZ);
/*  46 */     if (other instanceof BitSetVoxelSet) {
/*  47 */       this.storage = (BitSet)((BitSetVoxelSet)other).storage.clone();
/*     */     } else {
/*  49 */       this.storage = new BitSet(this.sizeX * this.sizeY * this.sizeZ);
/*     */       
/*  51 */       for (int i = 0; i < this.sizeX; i++) {
/*  52 */         for (int j = 0; j < this.sizeY; j++) {
/*  53 */           for (int k = 0; k < this.sizeZ; k++) {
/*  54 */             if (other.contains(i, j, k)) {
/*  55 */               this.storage.set(getIndex(i, j, k));
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  62 */     this.minX = other.getMin(Direction.Axis.X);
/*  63 */     this.minY = other.getMin(Direction.Axis.Y);
/*  64 */     this.minZ = other.getMin(Direction.Axis.Z);
/*  65 */     this.maxX = other.getMax(Direction.Axis.X);
/*  66 */     this.maxY = other.getMax(Direction.Axis.Y);
/*  67 */     this.maxZ = other.getMax(Direction.Axis.Z);
/*     */   }
/*     */   
/*     */   protected int getIndex(int x, int y, int z) {
/*  71 */     return (x * this.sizeY + y) * this.sizeZ + z;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/*  76 */     return this.storage.get(getIndex(x, y, z));
/*     */   }
/*     */   
/*     */   private void set(int x, int y, int z, boolean updateBounds) {
/*  80 */     this.storage.set(getIndex(x, y, z));
/*  81 */     if (updateBounds) {
/*  82 */       this.minX = Math.min(this.minX, x);
/*  83 */       this.minY = Math.min(this.minY, y);
/*  84 */       this.minZ = Math.min(this.minZ, z);
/*  85 */       this.maxX = Math.max(this.maxX, x + 1);
/*  86 */       this.maxY = Math.max(this.maxY, y + 1);
/*  87 */       this.maxZ = Math.max(this.maxZ, z + 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(int x, int y, int z) {
/*  93 */     set(x, y, z, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  98 */     return this.storage.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMin(Direction.Axis axis) {
/* 103 */     return axis.choose(this.minX, this.minY, this.minZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMax(Direction.Axis axis) {
/* 108 */     return axis.choose(this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */   
/*     */   static BitSetVoxelSet combine(VoxelSet first, VoxelSet second, PairList xPoints, PairList yPoints, PairList zPoints, BooleanBiFunction function) {
/* 112 */     BitSetVoxelSet bitSetVoxelSet = new BitSetVoxelSet(xPoints.size() - 1, yPoints.size() - 1, zPoints.size() - 1);
/* 113 */     int[] is = { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE };
/* 114 */     xPoints.forEachPair((x1, x2, xIndex) -> {
/*     */           boolean[] bls = { false };
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           pairList.forEachPair(());
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (bls[0]) {
/*     */             is[0] = Math.min(is[0], xIndex);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             is[3] = Math.max(is[3], xIndex);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return true;
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 143 */     bitSetVoxelSet.minX = is[0];
/* 144 */     bitSetVoxelSet.minY = is[1];
/* 145 */     bitSetVoxelSet.minZ = is[2];
/* 146 */     bitSetVoxelSet.maxX = is[3] + 1;
/* 147 */     bitSetVoxelSet.maxY = is[4] + 1;
/* 148 */     bitSetVoxelSet.maxZ = is[5] + 1;
/* 149 */     return bitSetVoxelSet;
/*     */   }
/*     */   
/*     */   protected static void forEachBox(VoxelSet voxelSet, VoxelSet.PositionBiConsumer callback, boolean coalesce) {
/* 153 */     BitSetVoxelSet bitSetVoxelSet = new BitSetVoxelSet(voxelSet);
/*     */     
/* 155 */     for (int i = 0; i < bitSetVoxelSet.sizeY; i++) {
/* 156 */       for (int j = 0; j < bitSetVoxelSet.sizeX; j++) {
/* 157 */         int k = -1;
/*     */         
/* 159 */         for (int l = 0; l <= bitSetVoxelSet.sizeZ; l++) {
/* 160 */           if (bitSetVoxelSet.inBoundsAndContains(j, i, l)) {
/* 161 */             if (coalesce) {
/* 162 */               if (k == -1) {
/* 163 */                 k = l;
/*     */               }
/*     */             } else {
/* 166 */               callback.consume(j, i, l, j + 1, i + 1, l + 1);
/*     */             } 
/* 168 */           } else if (k != -1) {
/* 169 */             int m = j;
/* 170 */             int n = i;
/* 171 */             bitSetVoxelSet.clearColumn(k, l, j, i);
/*     */             
/* 173 */             while (bitSetVoxelSet.isColumnFull(k, l, m + 1, i)) {
/* 174 */               bitSetVoxelSet.clearColumn(k, l, m + 1, i);
/* 175 */               m++;
/*     */             } 
/*     */             
/* 178 */             while (bitSetVoxelSet.isXzSquareFull(j, m + 1, k, l, n + 1)) {
/* 179 */               for (int o = j; o <= m; o++) {
/* 180 */                 bitSetVoxelSet.clearColumn(k, l, o, n + 1);
/*     */               }
/*     */               
/* 183 */               n++;
/*     */             } 
/*     */             
/* 186 */             callback.consume(j, i, k, m + 1, n + 1, l);
/* 187 */             k = -1;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isColumnFull(int z1, int z2, int x, int y) {
/* 195 */     return (x >= this.sizeX || y >= this.sizeY) ? false : ((this.storage.nextClearBit(getIndex(x, y, z1)) >= getIndex(x, y, z2)));
/*     */   }
/*     */   
/*     */   private boolean isXzSquareFull(int x1, int x2, int z1, int z2, int y) {
/* 199 */     for (int i = x1; i < x2; i++) {
/* 200 */       if (!isColumnFull(z1, z2, i, y)) {
/* 201 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 205 */     return true;
/*     */   }
/*     */   
/*     */   private void clearColumn(int z1, int z2, int x, int y) {
/* 209 */     this.storage.clear(getIndex(x, y, z1), getIndex(x, y, z2));
/*     */   }
/*     */   
/*     */   public boolean surrounded(int x, int y, int z) {
/* 213 */     boolean bl = (x > 0 && x < this.sizeX - 1 && y > 0 && y < this.sizeY - 1 && z > 0 && z < this.sizeZ - 1);
/* 214 */     return (bl && contains(x, y, z) && 
/*     */       
/* 216 */       contains(x - 1, y, z) && 
/* 217 */       contains(x + 1, y, z) && 
/* 218 */       contains(x, y - 1, z) && 
/* 219 */       contains(x, y + 1, z) && 
/* 220 */       contains(x, y, z - 1) && 
/* 221 */       contains(x, y, z + 1));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\BitSetVoxelSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */