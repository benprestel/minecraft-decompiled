/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class ChunkLightProvider<M extends ChunkToNibbleArrayMap<M>, S extends LightStorage<M>> implements ChunkLightingView {
/*     */   public static final int field_44729 = 15;
/*     */   protected static final int field_44730 = 1;
/*     */   protected static final long field_44731 = class_8531.packWithAllDirectionsSet(1);
/*     */   private static final int field_44732 = 512;
/*     */   protected static final Direction[] DIRECTIONS = Direction.values();
/*     */   protected final ChunkProvider chunkProvider;
/*     */   protected final S lightStorage;
/*     */   private final LongOpenHashSet blockPositionsToCheck;
/*     */   private final LongArrayFIFOQueue field_44734;
/*     */   private final LongArrayFIFOQueue field_44735;
/*     */   private static final int field_31709 = 2;
/*     */   private final long[] cachedChunkPositions;
/*     */   private final LightSourceView[] cachedChunks;
/*     */   
/*     */   protected ChunkLightProvider(ChunkProvider chunkProvider, S lightStorage) {
/*  36 */     this.blockPositionsToCheck = new LongOpenHashSet(512, 0.5F); this.field_44734 = new LongArrayFIFOQueue(); this.field_44735 = new LongArrayFIFOQueue(); this.cachedChunkPositions = new long[2]; this.cachedChunks = new LightSourceView[2]; this.chunkProvider = chunkProvider;
/*  37 */     this.lightStorage = lightStorage;
/*  38 */     clearChunkCache();
/*     */   }
/*     */   
/*     */   public static boolean needsLightUpdate(BlockState oldState, BlockState newState) {
/*  42 */     if (newState == oldState)
/*  43 */       return false; 
/*  44 */     return (newState.getOpacity() != oldState.getOpacity() || newState
/*  45 */       .getLuminance() != oldState.getLuminance() || newState
/*  46 */       .hasSidedTransparency() || oldState
/*  47 */       .hasSidedTransparency());
/*     */   }
/*     */   
/*     */   public static int getRealisticOpacity(BlockState state1, BlockState state2, Direction direction, int opacity2) {
/*  51 */     boolean bl = isTrivialForLighting(state1);
/*  52 */     boolean bl2 = isTrivialForLighting(state2);
/*  53 */     if (bl && bl2) {
/*  54 */       return opacity2;
/*     */     }
/*  56 */     VoxelShape voxelShape = bl ? VoxelShapes.empty() : state1.getCullingShape();
/*  57 */     VoxelShape voxelShape2 = bl2 ? VoxelShapes.empty() : state2.getCullingShape();
/*  58 */     return VoxelShapes.adjacentSidesCoverSquare(voxelShape, voxelShape2, direction) ? 16 : opacity2;
/*     */   }
/*     */ 
/*     */   
/*     */   public static VoxelShape getOpaqueShape(BlockState state, Direction direction) {
/*  63 */     return isTrivialForLighting(state) ? VoxelShapes.empty() : state.getCullingFace(direction);
/*     */   }
/*     */   
/*     */   protected static boolean isTrivialForLighting(BlockState blockState) {
/*  67 */     return (!blockState.isOpaque() || !blockState.hasSidedTransparency());
/*     */   }
/*     */   
/*     */   protected BlockState getStateForLighting(BlockPos pos) {
/*  71 */     int i = ChunkSectionPos.getSectionCoord(pos.getX());
/*  72 */     int j = ChunkSectionPos.getSectionCoord(pos.getZ());
/*  73 */     LightSourceView lightSourceView = getChunk(i, j);
/*  74 */     return (lightSourceView == null) ? Blocks.BEDROCK.getDefaultState() : lightSourceView.getBlockState(pos);
/*     */   }
/*     */   
/*     */   protected int getOpacity(BlockState state) {
/*  78 */     return Math.max(1, state.getOpacity());
/*     */   }
/*     */   
/*     */   protected boolean shapesCoverFullCube(BlockState source, BlockState target, Direction direction) {
/*  82 */     VoxelShape voxelShape = getOpaqueShape(source, direction);
/*  83 */     VoxelShape voxelShape2 = getOpaqueShape(target, direction.getOpposite());
/*  84 */     return VoxelShapes.unionCoversFullCube(voxelShape, voxelShape2);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected LightSourceView getChunk(int chunkX, int chunkZ) {
/*  89 */     long l = ChunkPos.toLong(chunkX, chunkZ);
/*     */     
/*  91 */     for (int i = 0; i < 2; i++) {
/*  92 */       if (l == this.cachedChunkPositions[i]) {
/*  93 */         return this.cachedChunks[i];
/*     */       }
/*     */     } 
/*     */     
/*  97 */     LightSourceView lightSourceView = this.chunkProvider.getChunk(chunkX, chunkZ);
/*     */     
/*  99 */     for (int j = 1; j > 0; j--) {
/* 100 */       this.cachedChunkPositions[j] = this.cachedChunkPositions[j - 1];
/* 101 */       this.cachedChunks[j] = this.cachedChunks[j - 1];
/*     */     } 
/*     */     
/* 104 */     this.cachedChunkPositions[0] = l;
/* 105 */     this.cachedChunks[0] = lightSourceView;
/* 106 */     return lightSourceView;
/*     */   }
/*     */   
/*     */   private void clearChunkCache() {
/* 110 */     Arrays.fill(this.cachedChunkPositions, ChunkPos.MARKER);
/* 111 */     Arrays.fill((Object[])this.cachedChunks, (Object)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkBlock(BlockPos pos) {
/* 116 */     this.blockPositionsToCheck.add(pos.asLong());
/*     */   }
/*     */   
/*     */   public void enqueueSectionData(long sectionPos, @Nullable ChunkNibbleArray lightArray) {
/* 120 */     this.lightStorage.enqueueSectionData(sectionPos, lightArray);
/*     */   }
/*     */   
/*     */   public void setRetainColumn(ChunkPos pos, boolean retainData) {
/* 124 */     this.lightStorage.setRetainColumn(ChunkSectionPos.withZeroY(pos.x, pos.z), retainData);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSectionStatus(ChunkSectionPos pos, boolean notReady) {
/* 129 */     this.lightStorage.setSectionStatus(pos.asLong(), notReady);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColumnEnabled(ChunkPos pos, boolean retainData) {
/* 134 */     this.lightStorage.setColumnEnabled(ChunkSectionPos.withZeroY(pos.x, pos.z), retainData);
/*     */   }
/*     */ 
/*     */   
/*     */   public int doLightUpdates() {
/* 139 */     LongIterator longIterator = this.blockPositionsToCheck.iterator();
/*     */     
/* 141 */     while (longIterator.hasNext()) {
/* 142 */       method_51529(longIterator.nextLong());
/*     */     }
/*     */     
/* 145 */     this.blockPositionsToCheck.clear();
/* 146 */     this.blockPositionsToCheck.trim(512);
/* 147 */     int i = 0;
/* 148 */     i += method_51570();
/* 149 */     i += method_51567();
/* 150 */     clearChunkCache();
/* 151 */     this.lightStorage.updateLight(this);
/* 152 */     this.lightStorage.notifyChanges();
/* 153 */     return i;
/*     */   }
/*     */   
/*     */   private int method_51567() {
/*     */     int i;
/* 158 */     for (i = 0; !this.field_44735.isEmpty(); i++) {
/* 159 */       long l = this.field_44735.dequeueLong();
/* 160 */       long m = this.field_44735.dequeueLong();
/* 161 */       int j = this.lightStorage.get(l);
/* 162 */       int k = class_8531.getLightLevel(m);
/* 163 */       if (class_8531.method_51582(m) && j < k) {
/* 164 */         this.lightStorage.set(l, k);
/* 165 */         j = k;
/*     */       } 
/*     */       
/* 168 */       if (j == k) {
/* 169 */         method_51531(l, m, j);
/*     */       }
/*     */     } 
/*     */     
/* 173 */     return i;
/*     */   }
/*     */   
/*     */   private int method_51570() {
/*     */     int i;
/* 178 */     for (i = 0; !this.field_44734.isEmpty(); i++) {
/* 179 */       long l = this.field_44734.dequeueLong();
/* 180 */       long m = this.field_44734.dequeueLong();
/* 181 */       method_51530(l, m);
/*     */     } 
/*     */     
/* 184 */     return i;
/*     */   }
/*     */   
/*     */   protected void method_51565(long blockPos, long flags) {
/* 188 */     this.field_44734.enqueue(blockPos);
/* 189 */     this.field_44734.enqueue(flags);
/*     */   }
/*     */   
/*     */   protected void method_51566(long blockPos, long flags) {
/* 193 */     this.field_44735.enqueue(blockPos);
/* 194 */     this.field_44735.enqueue(flags);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasUpdates() {
/* 199 */     return (this.lightStorage.hasLightUpdates() || !this.blockPositionsToCheck.isEmpty() || !this.field_44734.isEmpty() || !this.field_44735.isEmpty());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ChunkNibbleArray getLightSection(ChunkSectionPos pos) {
/* 205 */     return this.lightStorage.getLightSection(pos.asLong());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLightLevel(BlockPos pos) {
/* 210 */     return this.lightStorage.getLight(pos.asLong());
/*     */   }
/*     */   
/*     */   public String displaySectionLevel(long sectionPos) {
/* 214 */     return getStatus(sectionPos).getSigil();
/*     */   }
/*     */   
/*     */   public LightStorage.Status getStatus(long sectionPos) {
/* 218 */     return this.lightStorage.getStatus(sectionPos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void method_51529(long paramLong);
/*     */ 
/*     */   
/*     */   protected abstract void method_51531(long paramLong1, long paramLong2, int paramInt);
/*     */ 
/*     */   
/*     */   protected abstract void method_51530(long paramLong1, long paramLong2);
/*     */ 
/*     */   
/*     */   public static class class_8531
/*     */   {
/*     */     private static final int DIRECTION_BIT_OFFSET = 4;
/*     */     
/*     */     private static final int field_44738 = 6;
/*     */     
/*     */     private static final long field_44739 = 15L;
/*     */     
/*     */     private static final long DIRECTION_BIT_MASK = 1008L;
/*     */     
/*     */     private static final long field_44741 = 1024L;
/*     */     
/*     */     private static final long field_44742 = 2048L;
/*     */     
/*     */     public static long packWithOneDirectionCleared(int lightLevel, Direction direction) {
/* 246 */       long l = clearDirectionBit(1008L, direction);
/* 247 */       return withLightLevel(l, lightLevel);
/*     */     }
/*     */     
/*     */     public static long packWithAllDirectionsSet(int lightLevel) {
/* 251 */       return withLightLevel(1008L, lightLevel);
/*     */     }
/*     */     
/*     */     public static long method_51573(int lightLevel, boolean trivial) {
/* 255 */       long l = 1008L;
/* 256 */       l |= 0x800L;
/* 257 */       if (trivial) {
/* 258 */         l |= 0x400L;
/*     */       }
/*     */       
/* 261 */       return withLightLevel(l, lightLevel);
/*     */     }
/*     */     
/*     */     public static long packWithOneDirectionCleared(int lightLevel, boolean trivial, Direction direction) {
/* 265 */       long l = clearDirectionBit(1008L, direction);
/* 266 */       if (trivial) {
/* 267 */         l |= 0x400L;
/*     */       }
/*     */       
/* 270 */       return withLightLevel(l, lightLevel);
/*     */     }
/*     */     
/*     */     public static long method_51579(int lightLevel, boolean trivial, Direction direction) {
/* 274 */       long l = 0L;
/* 275 */       if (trivial) {
/* 276 */         l |= 0x400L;
/*     */       }
/*     */       
/* 279 */       l = setDirectionBit(l, direction);
/* 280 */       return withLightLevel(l, lightLevel);
/*     */     }
/*     */     
/*     */     public static long method_51578(boolean down, boolean north, boolean south, boolean west, boolean east) {
/* 284 */       long l = withLightLevel(0L, 15);
/* 285 */       if (down) {
/* 286 */         l = setDirectionBit(l, Direction.DOWN);
/*     */       }
/*     */       
/* 289 */       if (north) {
/* 290 */         l = setDirectionBit(l, Direction.NORTH);
/*     */       }
/*     */       
/* 293 */       if (south) {
/* 294 */         l = setDirectionBit(l, Direction.SOUTH);
/*     */       }
/*     */       
/* 297 */       if (west) {
/* 298 */         l = setDirectionBit(l, Direction.WEST);
/*     */       }
/*     */       
/* 301 */       if (east) {
/* 302 */         l = setDirectionBit(l, Direction.EAST);
/*     */       }
/*     */       
/* 305 */       return l;
/*     */     }
/*     */     
/*     */     public static int getLightLevel(long packed) {
/* 309 */       return (int)(packed & 0xFL);
/*     */     }
/*     */     
/*     */     public static boolean isTrivial(long packed) {
/* 313 */       return ((packed & 0x400L) != 0L);
/*     */     }
/*     */     
/*     */     public static boolean method_51582(long packed) {
/* 317 */       return ((packed & 0x800L) != 0L);
/*     */     }
/*     */     
/*     */     public static boolean isDirectionBitSet(long packed, Direction direction) {
/* 321 */       return ((packed & 1L << direction.ordinal() + 4) != 0L);
/*     */     }
/*     */     
/*     */     private static long withLightLevel(long packed, int lightLevel) {
/* 325 */       return packed & 0xFFFFFFFFFFFFFFF0L | lightLevel & 0xFL;
/*     */     }
/*     */     
/*     */     private static long setDirectionBit(long packed, Direction direction) {
/* 329 */       return packed | 1L << direction.ordinal() + 4;
/*     */     }
/*     */     
/*     */     private static long clearDirectionBit(long packed, Direction direction) {
/* 333 */       return packed & (1L << direction.ordinal() + 4 ^ 0xFFFFFFFFFFFFFFFFL);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkLightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */