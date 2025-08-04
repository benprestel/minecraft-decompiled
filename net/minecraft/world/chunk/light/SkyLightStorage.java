/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
/*     */ 
/*     */ public class SkyLightStorage extends LightStorage<SkyLightStorage.Data> {
/*     */   protected SkyLightStorage(ChunkProvider chunkProvider) {
/*  15 */     super(LightType.SKY, chunkProvider, new Data(new Long2ObjectOpenHashMap(), new Long2IntOpenHashMap(), 2147483647));
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getLight(long blockPos) {
/*  20 */     return getLight(blockPos, false);
/*     */   }
/*     */   
/*     */   protected int getLight(long blockPos, boolean cached) {
/*  24 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/*  25 */     int i = ChunkSectionPos.unpackY(l);
/*  26 */     Data data = cached ? this.storage : this.uncachedStorage;
/*  27 */     int j = data.columnToTopSection.get(ChunkSectionPos.withZeroY(l));
/*  28 */     if (j == data.minSectionY || i >= j)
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
/*  46 */       return (cached && !isSectionInEnabledColumn(l)) ? 0 : 15; }  ChunkNibbleArray chunkNibbleArray = getLightSection(data, l); if (chunkNibbleArray == null)
/*     */       for (blockPos = BlockPos.removeChunkSectionLocalY(blockPos); chunkNibbleArray == null; chunkNibbleArray = getLightSection(data, l)) {
/*     */         if (++i >= j)
/*     */           return 15; 
/*     */         l = ChunkSectionPos.offset(l, Direction.UP);
/*     */       }  
/*  52 */     return chunkNibbleArray.get(ChunkSectionPos.getLocalCoord(BlockPos.unpackLongX(blockPos)), ChunkSectionPos.getLocalCoord(BlockPos.unpackLongY(blockPos)), ChunkSectionPos.getLocalCoord(BlockPos.unpackLongZ(blockPos))); } protected void onLoadSection(long sectionPos) { int i = ChunkSectionPos.unpackY(sectionPos);
/*  53 */     if (this.storage.minSectionY > i) {
/*  54 */       this.storage.minSectionY = i;
/*  55 */       this.storage.columnToTopSection.defaultReturnValue(this.storage.minSectionY);
/*     */     } 
/*     */     
/*  58 */     long l = ChunkSectionPos.withZeroY(sectionPos);
/*  59 */     int j = this.storage.columnToTopSection.get(l);
/*  60 */     if (j < i + 1) {
/*  61 */       this.storage.columnToTopSection.put(l, i + 1);
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onUnloadSection(long sectionPos) {
/*  67 */     long l = ChunkSectionPos.withZeroY(sectionPos);
/*  68 */     int i = ChunkSectionPos.unpackY(sectionPos);
/*  69 */     if (this.storage.columnToTopSection.get(l) == i + 1) {
/*     */       long m;
/*  71 */       for (m = sectionPos; !hasSection(m) && isAboveMinHeight(i); m = ChunkSectionPos.offset(m, Direction.DOWN)) {
/*  72 */         i--;
/*     */       }
/*     */       
/*  75 */       if (hasSection(m)) {
/*  76 */         this.storage.columnToTopSection.put(l, i + 1);
/*     */       } else {
/*  78 */         this.storage.columnToTopSection.remove(l);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected ChunkNibbleArray createSection(long sectionPos) {
/*  85 */     ChunkNibbleArray chunkNibbleArray = (ChunkNibbleArray)this.queuedSections.get(sectionPos);
/*  86 */     if (chunkNibbleArray != null) {
/*  87 */       return chunkNibbleArray;
/*     */     }
/*  89 */     int i = this.storage.columnToTopSection.get(ChunkSectionPos.withZeroY(sectionPos));
/*  90 */     if (i == this.storage.minSectionY || ChunkSectionPos.unpackY(sectionPos) >= i)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 100 */       return isSectionInEnabledColumn(sectionPos) ? new ChunkNibbleArray(15) : new ChunkNibbleArray(); } 
/*     */     long l = ChunkSectionPos.offset(sectionPos, Direction.UP);
/*     */     ChunkNibbleArray chunkNibbleArray2;
/*     */     while ((chunkNibbleArray2 = getLightSection(l, true)) == null)
/*     */       l = ChunkSectionPos.offset(l, Direction.UP); 
/*     */     return copy(chunkNibbleArray2); } private static ChunkNibbleArray copy(ChunkNibbleArray source) {
/* 106 */     if (source.isArrayUninitialized()) {
/* 107 */       return source.copy();
/*     */     }
/* 109 */     byte[] bs = source.asByteArray();
/* 110 */     byte[] cs = new byte[2048];
/*     */     
/* 112 */     for (int i = 0; i < 16; i++) {
/* 113 */       System.arraycopy(bs, 0, cs, i * 128, 128);
/*     */     }
/*     */     
/* 116 */     return new ChunkNibbleArray(cs);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isAboveMinHeight(int sectionY) {
/* 121 */     return (sectionY >= this.storage.minSectionY);
/*     */   }
/*     */   
/*     */   protected boolean isAtOrAboveTopmostSection(long sectionPos) {
/* 125 */     long l = ChunkSectionPos.withZeroY(sectionPos);
/* 126 */     int i = this.storage.columnToTopSection.get(l);
/* 127 */     return (i == this.storage.minSectionY || ChunkSectionPos.unpackY(sectionPos) >= i);
/*     */   }
/*     */   
/*     */   protected int getTopSectionForColumn(long columnPos) {
/* 131 */     return this.storage.columnToTopSection.get(columnPos);
/*     */   }
/*     */   
/*     */   protected int getMinSectionY() {
/* 135 */     return this.storage.minSectionY;
/*     */   }
/*     */   
/*     */   protected static final class Data extends ChunkToNibbleArrayMap<Data> {
/*     */     int minSectionY;
/*     */     final Long2IntOpenHashMap columnToTopSection;
/*     */     
/*     */     public Data(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays, Long2IntOpenHashMap columnToTopSection, int minSectionY) {
/* 143 */       super(arrays);
/* 144 */       this.columnToTopSection = columnToTopSection;
/* 145 */       columnToTopSection.defaultReturnValue(minSectionY);
/* 146 */       this.minSectionY = minSectionY;
/*     */     }
/*     */     
/*     */     public Data copy() {
/* 150 */       return new Data(this.arrays.clone(), this.columnToTopSection.clone(), this.minSectionY);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\SkyLightStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */