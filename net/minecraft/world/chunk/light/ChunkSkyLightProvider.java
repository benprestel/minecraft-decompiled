/*     */ package net.minecraft.world.chunk.light;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.jetbrains.annotations.VisibleForTesting;
/*     */ 
/*     */ public final class ChunkSkyLightProvider extends ChunkLightProvider<SkyLightStorage.Data, SkyLightStorage> {
/*     */   private static final long field_44743 = ChunkLightProvider.class_8531.packWithAllDirectionsSet(15);
/*     */   private static final long field_44744 = ChunkLightProvider.class_8531.packWithOneDirectionCleared(15, Direction.UP);
/*     */   private static final long field_44745 = ChunkLightProvider.class_8531.packWithOneDirectionCleared(15, false, Direction.UP);
/*     */   private final BlockPos.Mutable field_44746;
/*     */   private final ChunkSkyLight defaultSkyLight;
/*     */   
/*     */   public ChunkSkyLightProvider(ChunkProvider chunkProvider) {
/*  23 */     this(chunkProvider, new SkyLightStorage(chunkProvider));
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   protected ChunkSkyLightProvider(ChunkProvider chunkProvider, SkyLightStorage lightStorage) {
/*  28 */     super(chunkProvider, lightStorage); this.field_44746 = new BlockPos.Mutable();
/*  29 */     this.defaultSkyLight = new ChunkSkyLight((HeightLimitView)chunkProvider.getWorld());
/*     */   }
/*     */   
/*     */   private static boolean isMaxLightLevel(int lightLevel) {
/*  33 */     return (lightLevel == 15);
/*     */   }
/*     */   
/*     */   private int getSkyLightOrDefault(int x, int z, int defaultValue) {
/*  37 */     ChunkSkyLight chunkSkyLight = getSkyLight(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z));
/*  38 */     return (chunkSkyLight == null) ? defaultValue : chunkSkyLight.get(ChunkSectionPos.getLocalCoord(x), ChunkSectionPos.getLocalCoord(z));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private ChunkSkyLight getSkyLight(int chunkX, int chunkZ) {
/*  43 */     LightSourceView lightSourceView = this.chunkProvider.getChunk(chunkX, chunkZ);
/*  44 */     return (lightSourceView != null) ? lightSourceView.getChunkSkyLight() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_51529(long blockPos) {
/*  49 */     int i = BlockPos.unpackLongX(blockPos);
/*  50 */     int j = BlockPos.unpackLongY(blockPos);
/*  51 */     int k = BlockPos.unpackLongZ(blockPos);
/*  52 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/*  53 */     int m = this.lightStorage.isSectionInEnabledColumn(l) ? getSkyLightOrDefault(i, k, 2147483647) : Integer.MAX_VALUE;
/*  54 */     if (m != Integer.MAX_VALUE) {
/*  55 */       method_51590(i, k, m);
/*     */     }
/*     */     
/*  58 */     if (!this.lightStorage.hasSection(l))
/*  59 */       return;  boolean bl = (j >= m);
/*  60 */     if (bl) {
/*  61 */       method_51565(blockPos, field_44744);
/*  62 */       method_51566(blockPos, field_44745);
/*     */     } else {
/*  64 */       int n = this.lightStorage.get(blockPos);
/*  65 */       if (n > 0) {
/*  66 */         this.lightStorage.set(blockPos, 0);
/*  67 */         method_51565(blockPos, ChunkLightProvider.class_8531.packWithAllDirectionsSet(n));
/*     */       } else {
/*  69 */         method_51565(blockPos, field_44731);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void method_51590(int i, int j, int k) {
/*  76 */     int l = ChunkSectionPos.getBlockCoord(this.lightStorage.getMinSectionY());
/*  77 */     method_51586(i, j, k, l);
/*  78 */     method_51591(i, j, k, l);
/*     */   }
/*     */   
/*     */   private void method_51586(int x, int z, int i, int j) {
/*  82 */     if (i <= j)
/*  83 */       return;  int k = ChunkSectionPos.getSectionCoord(x);
/*  84 */     int l = ChunkSectionPos.getSectionCoord(z);
/*  85 */     int m = i - 1;
/*     */     
/*  87 */     for (int n = ChunkSectionPos.getSectionCoord(m); this.lightStorage.isAboveMinHeight(n); n--) {
/*  88 */       if (this.lightStorage.hasSection(ChunkSectionPos.asLong(k, n, l))) {
/*  89 */         int o = ChunkSectionPos.getBlockCoord(n);
/*  90 */         int p = o + 15;
/*     */         
/*  92 */         for (int q = Math.min(p, m); q >= o; q--) {
/*  93 */           long r = BlockPos.asLong(x, q, z);
/*  94 */           if (!isMaxLightLevel(this.lightStorage.get(r))) {
/*     */             return;
/*     */           }
/*     */           
/*  98 */           this.lightStorage.set(r, 0);
/*  99 */           method_51565(r, (q == i - 1) ? field_44743 : field_44744);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void method_51591(int x, int z, int i, int j) {
/* 107 */     int k = ChunkSectionPos.getSectionCoord(x);
/* 108 */     int l = ChunkSectionPos.getSectionCoord(z);
/* 109 */     int m = Math.max(
/* 110 */         Math.max(getSkyLightOrDefault(x - 1, z, -2147483648), getSkyLightOrDefault(x + 1, z, -2147483648)), 
/* 111 */         Math.max(getSkyLightOrDefault(x, z - 1, -2147483648), getSkyLightOrDefault(x, z + 1, -2147483648)));
/*     */     
/* 113 */     int n = Math.max(i, j);
/*     */     
/* 115 */     long o = ChunkSectionPos.asLong(k, ChunkSectionPos.getSectionCoord(n), l);
/* 116 */     for (; !this.lightStorage.isAtOrAboveTopmostSection(o); 
/* 117 */       o = ChunkSectionPos.offset(o, Direction.UP)) {
/*     */       
/* 119 */       if (this.lightStorage.hasSection(o)) {
/* 120 */         int p = ChunkSectionPos.getBlockCoord(ChunkSectionPos.unpackY(o));
/* 121 */         int q = p + 15;
/*     */         
/* 123 */         for (int r = Math.max(p, n); r <= q; r++) {
/* 124 */           long s = BlockPos.asLong(x, r, z);
/* 125 */           if (isMaxLightLevel(this.lightStorage.get(s))) {
/*     */             return;
/*     */           }
/*     */           
/* 129 */           this.lightStorage.set(s, 15);
/* 130 */           if (r < m || r == i) {
/* 131 */             method_51566(s, field_44745);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_51531(long blockPos, long packed, int lightLevel) {
/* 140 */     BlockState blockState = null;
/* 141 */     int i = getNumberOfSectionsBelowPos(blockPos);
/*     */     
/* 143 */     for (Direction direction : DIRECTIONS) {
/* 144 */       if (ChunkLightProvider.class_8531.isDirectionBitSet(packed, direction)) {
/* 145 */         long l = BlockPos.offset(blockPos, direction);
/* 146 */         if (this.lightStorage.hasSection(ChunkSectionPos.fromBlockPos(l))) {
/* 147 */           int j = this.lightStorage.get(l);
/* 148 */           int k = lightLevel - 1;
/* 149 */           if (k > j) {
/* 150 */             this.field_44746.set(l);
/* 151 */             BlockState blockState2 = getStateForLighting((BlockPos)this.field_44746);
/* 152 */             int m = lightLevel - getOpacity(blockState2);
/* 153 */             if (m > j) {
/* 154 */               if (blockState == null) {
/* 155 */                 blockState = ChunkLightProvider.class_8531.isTrivial(packed) ? Blocks.AIR.getDefaultState() : getStateForLighting((BlockPos)this.field_44746.set(blockPos));
/*     */               }
/*     */               
/* 158 */               if (!shapesCoverFullCube(blockState, blockState2, direction)) {
/* 159 */                 this.lightStorage.set(l, m);
/* 160 */                 if (m > 1) {
/* 161 */                   method_51566(l, ChunkLightProvider.class_8531.packWithOneDirectionCleared(m, isTrivialForLighting(blockState2), direction.getOpposite()));
/*     */                 }
/*     */                 
/* 164 */                 method_51587(l, direction, m, true, i);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_51530(long blockPos, long packed) {
/* 175 */     int i = getNumberOfSectionsBelowPos(blockPos);
/* 176 */     int j = ChunkLightProvider.class_8531.getLightLevel(packed);
/*     */     
/* 178 */     for (Direction direction : DIRECTIONS) {
/* 179 */       if (ChunkLightProvider.class_8531.isDirectionBitSet(packed, direction)) {
/* 180 */         long l = BlockPos.offset(blockPos, direction);
/* 181 */         if (this.lightStorage.hasSection(ChunkSectionPos.fromBlockPos(l))) {
/* 182 */           int k = this.lightStorage.get(l);
/* 183 */           if (k != 0) {
/* 184 */             if (k <= j - 1) {
/* 185 */               this.lightStorage.set(l, 0);
/* 186 */               method_51565(l, ChunkLightProvider.class_8531.packWithOneDirectionCleared(k, direction.getOpposite()));
/* 187 */               method_51587(l, direction, k, false, i);
/*     */             } else {
/* 189 */               method_51566(l, ChunkLightProvider.class_8531.method_51579(k, false, direction.getOpposite()));
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getNumberOfSectionsBelowPos(long blockPos) {
/* 198 */     int i = BlockPos.unpackLongY(blockPos);
/* 199 */     int j = ChunkSectionPos.getLocalCoord(i);
/* 200 */     if (j != 0) {
/* 201 */       return 0;
/*     */     }
/* 203 */     int k = BlockPos.unpackLongX(blockPos);
/* 204 */     int l = BlockPos.unpackLongZ(blockPos);
/* 205 */     int m = ChunkSectionPos.getLocalCoord(k);
/* 206 */     int n = ChunkSectionPos.getLocalCoord(l);
/* 207 */     if (m == 0 || m == 15 || n == 0 || n == 15) {
/*     */ 
/*     */       
/* 210 */       int o = ChunkSectionPos.getSectionCoord(k);
/* 211 */       int p = ChunkSectionPos.getSectionCoord(i);
/* 212 */       int q = ChunkSectionPos.getSectionCoord(l);
/* 213 */       int r = 0;
/*     */       
/* 215 */       while (!this.lightStorage.hasSection(ChunkSectionPos.asLong(o, p - r - 1, q)) && this.lightStorage.isAboveMinHeight(p - r - 1)) {
/* 216 */         r++;
/*     */       }
/*     */       
/* 219 */       return r;
/*     */     } 
/*     */     return 0;
/*     */   }
/*     */   
/*     */   private void method_51587(long blockPos, Direction direction, int lightLevel, boolean bl, int i) {
/* 225 */     if (i == 0)
/* 226 */       return;  int j = BlockPos.unpackLongX(blockPos);
/* 227 */     int k = BlockPos.unpackLongZ(blockPos);
/* 228 */     if (!exitsChunkXZ(direction, ChunkSectionPos.getLocalCoord(j), ChunkSectionPos.getLocalCoord(k)))
/* 229 */       return;  int l = BlockPos.unpackLongY(blockPos);
/* 230 */     int m = ChunkSectionPos.getSectionCoord(j);
/* 231 */     int n = ChunkSectionPos.getSectionCoord(k);
/* 232 */     int o = ChunkSectionPos.getSectionCoord(l) - 1;
/* 233 */     int p = o - i + 1;
/*     */     
/* 235 */     while (o >= p) {
/* 236 */       if (!this.lightStorage.hasSection(ChunkSectionPos.asLong(m, o, n))) {
/* 237 */         o--; continue;
/*     */       } 
/* 239 */       int q = ChunkSectionPos.getBlockCoord(o);
/*     */       
/* 241 */       for (int r = 15; r >= 0; r--) {
/* 242 */         long s = BlockPos.asLong(j, q + r, k);
/* 243 */         if (bl) {
/* 244 */           this.lightStorage.set(s, lightLevel);
/* 245 */           if (lightLevel > 1) {
/* 246 */             method_51566(s, ChunkLightProvider.class_8531.packWithOneDirectionCleared(lightLevel, true, direction.getOpposite()));
/*     */           }
/*     */         } else {
/* 249 */           this.lightStorage.set(s, 0);
/* 250 */           method_51565(s, ChunkLightProvider.class_8531.packWithOneDirectionCleared(lightLevel, direction.getOpposite()));
/*     */         } 
/*     */       } 
/*     */       
/* 254 */       o--;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean exitsChunkXZ(Direction direction, int localX, int localZ) {
/* 262 */     switch (null.field_15809[direction.ordinal()]) { case 1: return 
/* 263 */           (localZ == 15);
/* 264 */       case 2: return (localZ == 0);
/* 265 */       case 3: return (localX == 15);
/* 266 */       case 4: return (localX == 0); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColumnEnabled(ChunkPos pos, boolean retainData) {
/* 273 */     super.setColumnEnabled(pos, retainData);
/* 274 */     if (retainData) {
/* 275 */       ChunkSkyLight chunkSkyLight = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(pos.x, pos.z), this.defaultSkyLight);
/* 276 */       int i = chunkSkyLight.getMaxSurfaceY() - 1;
/* 277 */       int j = ChunkSectionPos.getSectionCoord(i) + 1;
/* 278 */       long l = ChunkSectionPos.withZeroY(pos.x, pos.z);
/* 279 */       int k = this.lightStorage.getTopSectionForColumn(l);
/* 280 */       int m = Math.max(this.lightStorage.getMinSectionY(), j);
/*     */       
/* 282 */       for (int n = k - 1; n >= m; n--) {
/* 283 */         ChunkNibbleArray chunkNibbleArray = this.lightStorage.method_51547(ChunkSectionPos.asLong(pos.x, n, pos.z));
/* 284 */         if (chunkNibbleArray != null && chunkNibbleArray.isUninitialized()) {
/* 285 */           chunkNibbleArray.clear(15);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void propagateLight(ChunkPos chunkPos) {
/* 293 */     long l = ChunkSectionPos.withZeroY(chunkPos.x, chunkPos.z);
/* 294 */     this.lightStorage.setColumnEnabled(l, true);
/* 295 */     ChunkSkyLight chunkSkyLight = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(chunkPos.x, chunkPos.z), this.defaultSkyLight);
/* 296 */     ChunkSkyLight chunkSkyLight2 = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(chunkPos.x, chunkPos.z - 1), this.defaultSkyLight);
/* 297 */     ChunkSkyLight chunkSkyLight3 = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(chunkPos.x, chunkPos.z + 1), this.defaultSkyLight);
/* 298 */     ChunkSkyLight chunkSkyLight4 = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(chunkPos.x - 1, chunkPos.z), this.defaultSkyLight);
/* 299 */     ChunkSkyLight chunkSkyLight5 = Objects.<ChunkSkyLight>requireNonNullElse(getSkyLight(chunkPos.x + 1, chunkPos.z), this.defaultSkyLight);
/* 300 */     int i = this.lightStorage.getTopSectionForColumn(l);
/* 301 */     int j = this.lightStorage.getMinSectionY();
/* 302 */     int k = ChunkSectionPos.getBlockCoord(chunkPos.x);
/* 303 */     int m = ChunkSectionPos.getBlockCoord(chunkPos.z);
/*     */     
/* 305 */     for (int n = i - 1; n >= j; n--) {
/* 306 */       long o = ChunkSectionPos.asLong(chunkPos.x, n, chunkPos.z);
/* 307 */       ChunkNibbleArray chunkNibbleArray = this.lightStorage.method_51547(o);
/* 308 */       if (chunkNibbleArray != null) {
/* 309 */         int p = ChunkSectionPos.getBlockCoord(n);
/* 310 */         int q = p + 15;
/* 311 */         boolean bl = false;
/*     */         
/* 313 */         for (int r = 0; r < 16; r++) {
/* 314 */           for (int s = 0; s < 16; s++) {
/* 315 */             int t = chunkSkyLight.get(s, r);
/* 316 */             if (t <= q) {
/* 317 */               int u = (r == 0) ? chunkSkyLight2.get(s, 15) : chunkSkyLight.get(s, r - 1);
/* 318 */               int v = (r == 15) ? chunkSkyLight3.get(s, 0) : chunkSkyLight.get(s, r + 1);
/* 319 */               int w = (s == 0) ? chunkSkyLight4.get(15, r) : chunkSkyLight.get(s - 1, r);
/* 320 */               int x = (s == 15) ? chunkSkyLight5.get(0, r) : chunkSkyLight.get(s + 1, r);
/* 321 */               int y = Math.max(Math.max(u, v), Math.max(w, x));
/*     */               
/* 323 */               for (int z = q; z >= Math.max(p, t); z--) {
/* 324 */                 chunkNibbleArray.set(s, ChunkSectionPos.getLocalCoord(z), r, 15);
/* 325 */                 if (z == t || z < y) {
/* 326 */                   long aa = BlockPos.asLong(k + s, z, m + r);
/* 327 */                   method_51566(aa, ChunkLightProvider.class_8531.method_51578((z == t), (z < u), (z < v), (z < w), (z < x)));
/*     */                 } 
/*     */               } 
/*     */               
/* 331 */               if (t < p) {
/* 332 */                 bl = true;
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 338 */         if (!bl)
/*     */           break; 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkSkyLightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */