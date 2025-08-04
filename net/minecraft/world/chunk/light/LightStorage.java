/*     */ package net.minecraft.world.chunk.light;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import net.minecraft.world.chunk.ChunkToNibbleArrayMap;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public abstract class LightStorage<M extends ChunkToNibbleArrayMap<M>>
/*     */ {
/*     */   private final LightType lightType;
/*     */   protected final ChunkProvider chunkProvider;
/*     */   protected final Long2ByteMap sectionPropagations;
/*     */   private final LongSet enabledColumns;
/*     */   protected volatile M uncachedStorage;
/*     */   protected final M storage;
/*     */   protected final LongSet dirtySections;
/*     */   protected final LongSet notifySections;
/*     */   protected final Long2ObjectMap<ChunkNibbleArray> queuedSections;
/*     */   private final LongSet columnsToRetain;
/*     */   private final LongSet sectionsToRemove;
/*     */   protected volatile boolean hasLightUpdates;
/*     */   
/*     */   protected LightStorage(LightType lightType, ChunkProvider chunkProvider, M lightData) {
/*  49 */     this.sectionPropagations = (Long2ByteMap)new Long2ByteOpenHashMap(); this.enabledColumns = (LongSet)new LongOpenHashSet(); this.dirtySections = (LongSet)new LongOpenHashSet(); this.notifySections = (LongSet)new LongOpenHashSet(); this.queuedSections = Long2ObjectMaps.synchronize((Long2ObjectMap)new Long2ObjectOpenHashMap()); this.columnsToRetain = (LongSet)new LongOpenHashSet(); this.sectionsToRemove = (LongSet)new LongOpenHashSet(); this.lightType = lightType;
/*  50 */     this.chunkProvider = chunkProvider;
/*  51 */     this.storage = lightData;
/*  52 */     this.uncachedStorage = (M)lightData.copy();
/*  53 */     this.uncachedStorage.disableCache();
/*  54 */     this.sectionPropagations.defaultReturnValue((byte)0);
/*     */   }
/*     */   
/*     */   protected boolean hasSection(long sectionPos) {
/*  58 */     return (getLightSection(sectionPos, true) != null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected ChunkNibbleArray getLightSection(long sectionPos, boolean cached) {
/*  63 */     return getLightSection(cached ? this.storage : this.uncachedStorage, sectionPos);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected ChunkNibbleArray getLightSection(M storage, long sectionPos) {
/*  68 */     return storage.get(sectionPos);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected ChunkNibbleArray method_51547(long sectionPos) {
/*  73 */     ChunkNibbleArray chunkNibbleArray = this.storage.get(sectionPos);
/*  74 */     if (chunkNibbleArray == null) {
/*  75 */       return null;
/*     */     }
/*  77 */     if (this.dirtySections.add(sectionPos)) {
/*  78 */       chunkNibbleArray = chunkNibbleArray.copy();
/*  79 */       this.storage.put(sectionPos, chunkNibbleArray);
/*  80 */       this.storage.clearCache();
/*     */     } 
/*     */     
/*  83 */     return chunkNibbleArray;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ChunkNibbleArray getLightSection(long sectionPos) {
/*  89 */     ChunkNibbleArray chunkNibbleArray = (ChunkNibbleArray)this.queuedSections.get(sectionPos);
/*  90 */     return (chunkNibbleArray != null) ? chunkNibbleArray : getLightSection(sectionPos, false);
/*     */   }
/*     */   
/*     */   protected abstract int getLight(long paramLong);
/*     */   
/*     */   protected int get(long blockPos) {
/*  96 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/*  97 */     ChunkNibbleArray chunkNibbleArray = getLightSection(l, true);
/*  98 */     return chunkNibbleArray.get(
/*  99 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongX(blockPos)), 
/* 100 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongY(blockPos)), 
/* 101 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongZ(blockPos)));
/*     */   }
/*     */   
/*     */   protected void set(long blockPos, int value) {
/*     */     ChunkNibbleArray chunkNibbleArray;
/* 106 */     long l = ChunkSectionPos.fromBlockPos(blockPos);
/*     */     
/* 108 */     if (this.dirtySections.add(l)) {
/* 109 */       chunkNibbleArray = this.storage.replaceWithCopy(l);
/*     */     } else {
/* 111 */       chunkNibbleArray = getLightSection(l, true);
/*     */     } 
/*     */     
/* 114 */     chunkNibbleArray.set(
/* 115 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongX(blockPos)), 
/* 116 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongY(blockPos)), 
/* 117 */         ChunkSectionPos.getLocalCoord(BlockPos.unpackLongZ(blockPos)), value);
/*     */ 
/*     */     
/* 120 */     Objects.requireNonNull(this.notifySections); ChunkSectionPos.forEachChunkSectionAround(blockPos, this.notifySections::add);
/*     */   }
/*     */   
/*     */   protected void addNotifySections(long id) {
/* 124 */     int i = ChunkSectionPos.unpackX(id);
/* 125 */     int j = ChunkSectionPos.unpackY(id);
/* 126 */     int k = ChunkSectionPos.unpackZ(id);
/*     */     
/* 128 */     for (int l = -1; l <= 1; l++) {
/* 129 */       for (int m = -1; m <= 1; m++) {
/* 130 */         for (int n = -1; n <= 1; n++) {
/* 131 */           this.notifySections.add(ChunkSectionPos.asLong(i + m, j + n, k + l));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected ChunkNibbleArray createSection(long sectionPos) {
/* 138 */     ChunkNibbleArray chunkNibbleArray = (ChunkNibbleArray)this.queuedSections.get(sectionPos);
/* 139 */     return (chunkNibbleArray != null) ? chunkNibbleArray : new ChunkNibbleArray();
/*     */   }
/*     */   
/*     */   protected boolean hasLightUpdates() {
/* 143 */     return this.hasLightUpdates;
/*     */   }
/*     */   
/*     */   protected void updateLight(ChunkLightProvider<M, ?> lightProvider) {
/* 147 */     if (!this.hasLightUpdates)
/* 148 */       return;  this.hasLightUpdates = false; LongIterator<Long> longIterator;
/* 149 */     for (longIterator = this.sectionsToRemove.iterator(); longIterator.hasNext(); ) { long l = ((Long)longIterator.next()).longValue();
/*     */ 
/*     */ 
/*     */       
/* 153 */       ChunkNibbleArray chunkNibbleArray = (ChunkNibbleArray)this.queuedSections.remove(l);
/* 154 */       ChunkNibbleArray chunkNibbleArray2 = this.storage.removeChunk(l);
/* 155 */       if (this.columnsToRetain.contains(ChunkSectionPos.withZeroY(l))) {
/* 156 */         if (chunkNibbleArray != null) {
/* 157 */           this.queuedSections.put(l, chunkNibbleArray); continue;
/* 158 */         }  if (chunkNibbleArray2 != null) {
/* 159 */           this.queuedSections.put(l, chunkNibbleArray2);
/*     */         }
/*     */       }  }
/*     */ 
/*     */     
/* 164 */     this.storage.clearCache();
/* 165 */     for (longIterator = this.sectionsToRemove.iterator(); longIterator.hasNext(); ) { long l = ((Long)longIterator.next()).longValue();
/*     */ 
/*     */ 
/*     */       
/* 169 */       onUnloadSection(l);
/* 170 */       this.dirtySections.add(l); }
/*     */ 
/*     */     
/* 173 */     this.sectionsToRemove.clear();
/* 174 */     ObjectIterator<Long2ObjectMap.Entry<ChunkNibbleArray>> objectIterator = Long2ObjectMaps.fastIterator(this.queuedSections);
/*     */     
/* 176 */     while (objectIterator.hasNext()) {
/* 177 */       Long2ObjectMap.Entry<ChunkNibbleArray> entry = (Long2ObjectMap.Entry<ChunkNibbleArray>)objectIterator.next();
/* 178 */       long m = entry.getLongKey();
/* 179 */       if (!hasSection(m))
/* 180 */         continue;  ChunkNibbleArray chunkNibbleArray2 = (ChunkNibbleArray)entry.getValue();
/* 181 */       if (this.storage.get(m) != chunkNibbleArray2) {
/* 182 */         this.storage.put(m, chunkNibbleArray2);
/* 183 */         this.dirtySections.add(m);
/*     */       } 
/*     */       
/* 186 */       objectIterator.remove();
/*     */     } 
/*     */ 
/*     */     
/* 190 */     this.storage.clearCache();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onLoadSection(long sectionPos) {}
/*     */ 
/*     */   
/*     */   protected void onUnloadSection(long sectionPos) {}
/*     */ 
/*     */   
/*     */   protected void setColumnEnabled(long columnPos, boolean enabled) {
/* 201 */     if (enabled) {
/* 202 */       this.enabledColumns.add(columnPos);
/*     */     } else {
/* 204 */       this.enabledColumns.remove(columnPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean isSectionInEnabledColumn(long sectionPos) {
/* 209 */     long l = ChunkSectionPos.withZeroY(sectionPos);
/* 210 */     return this.enabledColumns.contains(l);
/*     */   }
/*     */   
/*     */   protected boolean isColumnEnabled(long columnPos) {
/* 214 */     return this.enabledColumns.contains(columnPos);
/*     */   }
/*     */   
/*     */   public void setRetainColumn(long sectionPos, boolean retain) {
/* 218 */     if (retain) {
/* 219 */       this.columnsToRetain.add(sectionPos);
/*     */     } else {
/* 221 */       this.columnsToRetain.remove(sectionPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void enqueueSectionData(long sectionPos, @Nullable ChunkNibbleArray array) {
/* 226 */     if (array != null) {
/* 227 */       this.queuedSections.put(sectionPos, array);
/* 228 */       this.hasLightUpdates = true;
/*     */     } else {
/* 230 */       this.queuedSections.remove(sectionPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void setSectionStatus(long sectionPos, boolean notReady) {
/* 235 */     byte b = this.sectionPropagations.get(sectionPos);
/* 236 */     byte c = PropagationFlags.setReady(b, !notReady);
/* 237 */     if (b == c)
/* 238 */       return;  setSectionPropagation(sectionPos, c);
/* 239 */     int i = notReady ? -1 : 1;
/*     */     
/* 241 */     for (int j = -1; j <= 1; j++) {
/* 242 */       for (int k = -1; k <= 1; k++) {
/* 243 */         for (int l = -1; l <= 1; l++) {
/* 244 */           if (j != 0 || k != 0 || l != 0) {
/* 245 */             long m = ChunkSectionPos.offset(sectionPos, j, k, l);
/* 246 */             byte d = this.sectionPropagations.get(m);
/* 247 */             setSectionPropagation(m, PropagationFlags.withNeighborCount(d, PropagationFlags.getNeighborCount(d) + i));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setSectionPropagation(long sectionPos, byte flags) {
/* 256 */     if (flags != 0) {
/* 257 */       if (this.sectionPropagations.put(sectionPos, flags) == 0) {
/* 258 */         queueForUpdate(sectionPos);
/*     */       }
/* 260 */     } else if (this.sectionPropagations.remove(sectionPos) != 0) {
/* 261 */       queueForRemoval(sectionPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void queueForUpdate(long sectionPos) {
/* 266 */     if (!this.sectionsToRemove.remove(sectionPos)) {
/* 267 */       this.storage.put(sectionPos, createSection(sectionPos));
/* 268 */       this.dirtySections.add(sectionPos);
/* 269 */       onLoadSection(sectionPos);
/* 270 */       addNotifySections(sectionPos);
/* 271 */       this.hasLightUpdates = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void queueForRemoval(long sectionPos) {
/* 276 */     this.sectionsToRemove.add(sectionPos);
/* 277 */     this.hasLightUpdates = true;
/*     */   }
/*     */   
/*     */   protected void notifyChanges() {
/* 281 */     if (!this.dirtySections.isEmpty()) {
/* 282 */       ChunkToNibbleArrayMap chunkToNibbleArrayMap = this.storage.copy();
/* 283 */       chunkToNibbleArrayMap.disableCache();
/* 284 */       this.uncachedStorage = (M)chunkToNibbleArrayMap;
/* 285 */       this.dirtySections.clear();
/*     */     } 
/*     */     
/* 288 */     if (!this.notifySections.isEmpty()) {
/* 289 */       LongIterator longIterator = this.notifySections.iterator();
/*     */       
/* 291 */       while (longIterator.hasNext()) {
/* 292 */         long l = longIterator.nextLong();
/* 293 */         this.chunkProvider.onLightUpdate(this.lightType, ChunkSectionPos.from(l));
/*     */       } 
/*     */       
/* 296 */       this.notifySections.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public Status getStatus(long sectionPos) {
/* 301 */     return PropagationFlags.getStatus(this.sectionPropagations.get(sectionPos));
/*     */   }
/*     */   
/*     */   protected static class PropagationFlags {
/*     */     public static final byte field_44719 = 0;
/*     */     private static final int MIN_NEIGHBOR_COUNT = 0;
/*     */     private static final int MAX_NEIGHBOR_COUNT = 26;
/*     */     private static final byte field_44722 = 32;
/*     */     private static final byte NEIGHBOR_COUNT_MASK = 31;
/*     */     
/*     */     public static byte setReady(byte packed, boolean ready) {
/* 312 */       return (byte)(ready ? (packed | 0x20) : (packed & 0xFFFFFFDF));
/*     */     }
/*     */     
/*     */     public static byte withNeighborCount(byte packed, int neighborCount) {
/* 316 */       if (neighborCount < 0 || neighborCount > 26)
/*     */       {
/*     */         
/* 319 */         throw new IllegalArgumentException("Neighbor count was not within range [0; 26]"); } 
/*     */       return (byte)(packed & 0xFFFFFFE0 | neighborCount & 0x1F);
/*     */     }
/*     */     
/*     */     public static boolean isReady(byte packed) {
/* 324 */       return ((packed & 0x20) != 0);
/*     */     }
/*     */     
/*     */     public static int getNeighborCount(byte packed) {
/* 328 */       return packed & 0x1F;
/*     */     }
/*     */     
/*     */     public static LightStorage.Status getStatus(byte packed) {
/* 332 */       if (packed == 0) {
/* 333 */         return LightStorage.Status.EMPTY;
/*     */       }
/* 335 */       return isReady(packed) ? LightStorage.Status.LIGHT_AND_DATA : LightStorage.Status.LIGHT_ONLY;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Status
/*     */   {
/*     */     EMPTY("2"),
/*     */     LIGHT_ONLY("1"),
/*     */     LIGHT_AND_DATA("0");
/*     */     private final String sigil;
/*     */     
/*     */     Status(String sigil) {
/* 348 */       this.sigil = sigil;
/*     */     }
/*     */     
/*     */     public String getSigil() {
/* 352 */       return this.sigil;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LightStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */