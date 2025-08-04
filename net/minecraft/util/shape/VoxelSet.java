/*     */ package net.minecraft.util.shape;
/*     */ 
/*     */ import net.minecraft.util.math.AxisCycleDirection;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ 
/*     */ public abstract class VoxelSet {
/*     */   private static final Direction.Axis[] AXES = Direction.Axis.values();
/*     */   protected final int sizeX;
/*     */   protected final int sizeY;
/*     */   protected final int sizeZ;
/*     */   
/*     */   protected VoxelSet(int sizeX, int sizeY, int sizeZ) {
/*  14 */     if (sizeX < 0 || sizeY < 0 || sizeZ < 0)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/*  19 */       throw new IllegalArgumentException("Need all positive sizes: x: " + sizeX + ", y: " + sizeY + ", z: " + sizeZ); } 
/*     */     this.sizeX = sizeX;
/*     */     this.sizeY = sizeY;
/*     */     this.sizeZ = sizeZ;
/*     */   } public VoxelSet transform(DirectionTransformation transformation) {
/*  24 */     if (transformation == DirectionTransformation.IDENTITY) {
/*  25 */       return this;
/*     */     }
/*  27 */     Direction.Axis axis = transformation.map(Direction.Axis.X);
/*  28 */     Direction.Axis axis2 = transformation.map(Direction.Axis.Y);
/*  29 */     Direction.Axis axis3 = transformation.map(Direction.Axis.Z);
/*  30 */     int i = axis.choose(this.sizeX, this.sizeY, this.sizeZ);
/*  31 */     int j = axis2.choose(this.sizeX, this.sizeY, this.sizeZ);
/*  32 */     int k = axis3.choose(this.sizeX, this.sizeY, this.sizeZ);
/*  33 */     boolean bl = transformation.shouldFlipDirection(axis);
/*  34 */     boolean bl2 = transformation.shouldFlipDirection(axis2);
/*  35 */     boolean bl3 = transformation.shouldFlipDirection(axis3);
/*  36 */     boolean bl4 = axis.choose(bl, bl2, bl3);
/*  37 */     boolean bl5 = axis2.choose(bl, bl2, bl3);
/*  38 */     boolean bl6 = axis3.choose(bl, bl2, bl3);
/*  39 */     VoxelSet voxelSet = new BitSetVoxelSet(i, j, k);
/*     */     
/*  41 */     for (int l = 0; l < this.sizeX; l++) {
/*  42 */       for (int m = 0; m < this.sizeY; m++) {
/*  43 */         for (int n = 0; n < this.sizeZ; n++) {
/*  44 */           if (contains(l, m, n)) {
/*  45 */             int o = axis.choose(l, m, n);
/*  46 */             int p = axis2.choose(l, m, n);
/*  47 */             int q = axis3.choose(l, m, n);
/*  48 */             voxelSet.set(bl4 ? (i - 1 - o) : o, bl5 ? (j - 1 - p) : p, bl6 ? (k - 1 - q) : q);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  54 */     return voxelSet;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean inBoundsAndContains(AxisCycleDirection cycle, int x, int y, int z) {
/*  59 */     return inBoundsAndContains(cycle.choose(x, y, z, Direction.Axis.X), cycle.choose(x, y, z, Direction.Axis.Y), cycle.choose(x, y, z, Direction.Axis.Z));
/*     */   }
/*     */   
/*     */   public boolean inBoundsAndContains(int x, int y, int z) {
/*  63 */     if (x < 0 || y < 0 || z < 0) {
/*  64 */       return false;
/*     */     }
/*  66 */     return (x >= this.sizeX || y >= this.sizeY || z >= this.sizeZ) ? false : contains(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(AxisCycleDirection cycle, int x, int y, int z) {
/*  71 */     return contains(cycle.choose(x, y, z, Direction.Axis.X), cycle.choose(x, y, z, Direction.Axis.Y), cycle.choose(x, y, z, Direction.Axis.Z));
/*     */   }
/*     */   
/*     */   public abstract boolean contains(int paramInt1, int paramInt2, int paramInt3);
/*     */   
/*     */   public abstract void set(int paramInt1, int paramInt2, int paramInt3);
/*     */   
/*     */   public boolean isEmpty() {
/*  79 */     for (Direction.Axis axis : AXES) {
/*  80 */       if (getMin(axis) >= getMax(axis)) {
/*  81 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  85 */     return false;
/*     */   }
/*     */   
/*     */   public abstract int getMin(Direction.Axis paramAxis);
/*     */   
/*     */   public abstract int getMax(Direction.Axis paramAxis);
/*     */   
/*     */   public int getStartingAxisCoord(Direction.Axis axis, int from, int to) {
/*  93 */     int i = getSize(axis);
/*  94 */     if (from < 0 || to < 0)
/*     */     {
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
/* 111 */       return i; }  Direction.Axis axis2 = AxisCycleDirection.FORWARD.cycle(axis); Direction.Axis axis3 = AxisCycleDirection.BACKWARD.cycle(axis); if (from >= getSize(axis2) || to >= getSize(axis3))
/*     */       return i;  AxisCycleDirection axisCycleDirection = AxisCycleDirection.between(Direction.Axis.X, axis); for (int j = 0; j < i; j++) {
/*     */       if (contains(axisCycleDirection, j, from, to))
/*     */         return j; 
/*     */     } 
/* 116 */     return i; } public int getEndingAxisCoord(Direction.Axis axis, int from, int to) { if (from < 0 || to < 0)
/*     */     {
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
/* 134 */       return 0; }  Direction.Axis axis2 = AxisCycleDirection.FORWARD.cycle(axis); Direction.Axis axis3 = AxisCycleDirection.BACKWARD.cycle(axis); if (from >= getSize(axis2) || to >= getSize(axis3))
/*     */       return 0;  int i = getSize(axis); AxisCycleDirection axisCycleDirection = AxisCycleDirection.between(Direction.Axis.X, axis); for (int j = i - 1; j >= 0; j--) {
/*     */       if (contains(axisCycleDirection, j, from, to))
/*     */         return j + 1; 
/*     */     } 
/* 139 */     return 0; } public int getSize(Direction.Axis axis) { return axis.choose(this.sizeX, this.sizeY, this.sizeZ); }
/*     */ 
/*     */   
/*     */   public int getXSize() {
/* 143 */     return getSize(Direction.Axis.X);
/*     */   }
/*     */   
/*     */   public int getYSize() {
/* 147 */     return getSize(Direction.Axis.Y);
/*     */   }
/*     */   
/*     */   public int getZSize() {
/* 151 */     return getSize(Direction.Axis.Z);
/*     */   }
/*     */   
/*     */   public void forEachEdge(PositionBiConsumer callback, boolean coalesce) {
/* 155 */     forEachEdge(callback, AxisCycleDirection.NONE, coalesce);
/* 156 */     forEachEdge(callback, AxisCycleDirection.FORWARD, coalesce);
/* 157 */     forEachEdge(callback, AxisCycleDirection.BACKWARD, coalesce);
/*     */   }
/*     */   
/*     */   private void forEachEdge(PositionBiConsumer callback, AxisCycleDirection direction, boolean coalesce) {
/* 161 */     AxisCycleDirection axisCycleDirection = direction.opposite();
/* 162 */     int i = getSize(axisCycleDirection.cycle(Direction.Axis.X));
/* 163 */     int j = getSize(axisCycleDirection.cycle(Direction.Axis.Y));
/* 164 */     int k = getSize(axisCycleDirection.cycle(Direction.Axis.Z));
/*     */     
/* 166 */     for (int l = 0; l <= i; l++) {
/* 167 */       for (int m = 0; m <= j; m++) {
/* 168 */         int n = -1;
/*     */         
/* 170 */         for (int o = 0; o <= k; o++) {
/* 171 */           int p = 0;
/* 172 */           int q = 0;
/*     */           
/* 174 */           for (int r = 0; r <= 1; r++) {
/* 175 */             for (int s = 0; s <= 1; s++) {
/* 176 */               if (inBoundsAndContains(axisCycleDirection, l + r - 1, m + s - 1, o)) {
/* 177 */                 p++;
/* 178 */                 q ^= r ^ s;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/* 183 */           if (p == 1 || p == 3 || (p == 2 && (q & 0x1) == 0)) {
/* 184 */             if (coalesce) {
/* 185 */               if (n == -1) {
/* 186 */                 n = o;
/*     */               }
/*     */             } else {
/* 189 */               callback.consume(axisCycleDirection
/* 190 */                   .choose(l, m, o, Direction.Axis.X), axisCycleDirection
/* 191 */                   .choose(l, m, o, Direction.Axis.Y), axisCycleDirection
/* 192 */                   .choose(l, m, o, Direction.Axis.Z), axisCycleDirection
/* 193 */                   .choose(l, m, o + 1, Direction.Axis.X), axisCycleDirection
/* 194 */                   .choose(l, m, o + 1, Direction.Axis.Y), axisCycleDirection
/* 195 */                   .choose(l, m, o + 1, Direction.Axis.Z));
/*     */             }
/*     */           
/* 198 */           } else if (n != -1) {
/* 199 */             callback.consume(axisCycleDirection
/* 200 */                 .choose(l, m, n, Direction.Axis.X), axisCycleDirection
/* 201 */                 .choose(l, m, n, Direction.Axis.Y), axisCycleDirection
/* 202 */                 .choose(l, m, n, Direction.Axis.Z), axisCycleDirection
/* 203 */                 .choose(l, m, o, Direction.Axis.X), axisCycleDirection
/* 204 */                 .choose(l, m, o, Direction.Axis.Y), axisCycleDirection
/* 205 */                 .choose(l, m, o, Direction.Axis.Z));
/*     */             
/* 207 */             n = -1;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void forEachBox(PositionBiConsumer consumer, boolean coalesce) {
/* 215 */     BitSetVoxelSet.forEachBox(this, consumer, coalesce);
/*     */   }
/*     */   
/*     */   public void forEachDirection(PositionConsumer consumer) {
/* 219 */     forEachDirection(consumer, AxisCycleDirection.NONE);
/* 220 */     forEachDirection(consumer, AxisCycleDirection.FORWARD);
/* 221 */     forEachDirection(consumer, AxisCycleDirection.BACKWARD);
/*     */   }
/*     */   
/*     */   private void forEachDirection(PositionConsumer consumer, AxisCycleDirection direction) {
/* 225 */     AxisCycleDirection axisCycleDirection = direction.opposite();
/* 226 */     Direction.Axis axis = axisCycleDirection.cycle(Direction.Axis.Z);
/* 227 */     int i = getSize(axisCycleDirection.cycle(Direction.Axis.X));
/* 228 */     int j = getSize(axisCycleDirection.cycle(Direction.Axis.Y));
/* 229 */     int k = getSize(axis);
/* 230 */     Direction direction2 = Direction.from(axis, Direction.AxisDirection.NEGATIVE);
/* 231 */     Direction direction3 = Direction.from(axis, Direction.AxisDirection.POSITIVE);
/*     */     
/* 233 */     for (int l = 0; l < i; l++) {
/* 234 */       for (int m = 0; m < j; m++) {
/* 235 */         boolean bl = false;
/*     */         
/* 237 */         for (int n = 0; n <= k; n++) {
/* 238 */           boolean bl2 = (n != k && contains(axisCycleDirection, l, m, n));
/* 239 */           if (!bl && bl2) {
/* 240 */             consumer.consume(direction2, axisCycleDirection
/*     */                 
/* 242 */                 .choose(l, m, n, Direction.Axis.X), axisCycleDirection
/* 243 */                 .choose(l, m, n, Direction.Axis.Y), axisCycleDirection
/* 244 */                 .choose(l, m, n, Direction.Axis.Z));
/*     */           }
/*     */ 
/*     */           
/* 248 */           if (bl && !bl2) {
/* 249 */             consumer.consume(direction3, axisCycleDirection
/*     */                 
/* 251 */                 .choose(l, m, n - 1, Direction.Axis.X), axisCycleDirection
/* 252 */                 .choose(l, m, n - 1, Direction.Axis.Y), axisCycleDirection
/* 253 */                 .choose(l, m, n - 1, Direction.Axis.Z));
/*     */           }
/*     */ 
/*     */           
/* 257 */           bl = bl2;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface PositionBiConsumer {
/*     */     void consume(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6);
/*     */   }
/*     */   
/*     */   public static interface PositionConsumer {
/*     */     void consume(Direction param1Direction, int param1Int1, int param1Int2, int param1Int3);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\VoxelSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */